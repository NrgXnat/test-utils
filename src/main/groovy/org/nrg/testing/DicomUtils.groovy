package org.nrg.testing

import org.dcm4che3.data.Attributes
import org.dcm4che3.data.DatasetWithFMI
import org.dcm4che3.io.DicomInputStream
import org.dcm4che3.io.DicomOutputStream

import java.nio.file.Files

class DicomUtils {

    public static final int SMALLEST_DATASET_HEADER = 0x00080000
    public static final String DELIMITER = '\\'

    static int stringHeaderToHexInt(String header) {
        Integer.parseInt(header.replaceAll('[(), ]', ''), 16)
    }

    static String intToSimpleHeaderString(int header) {
        Integer.toHexString(header).toUpperCase().padLeft(8, '0')
    }

    static String intToFullHexString(int header) {
        final String hex = intToSimpleHeaderString(header)
        "(${hex.substring(0, 4)},${hex.substring(4)})"
    }

    static DatasetWithFMI readDicom(File file) {
        readDicomFrom(file)
    }

    static DatasetWithFMI readDicom(InputStream inputStream) {
        readDicomFrom(inputStream)
    }

    static File writeDicomToFile(DatasetWithFMI fullDicom) {
        final File tempDicomFile = Files.createTempFile('dicom', '.dcm').toFile()
        writeDicomToFile(fullDicom, tempDicomFile)
        tempDicomFile
    }

    static void writeDicomToFile(DatasetWithFMI fullDicom, File file) {
        new DicomOutputStream(file).withCloseable { dicomStream ->
            dicomStream.writeDatasetWithFMI(fullDicom)
        }
    }

    static File composeDicomInstanceToZip(List<DatasetWithFMI> dicomInstances, File zipFile = null) {
        final DicomZip dicomZip = new DicomZip(zipFile)
        dicomInstances.each { dicomInstance ->
            dicomZip.addInstance(dicomInstance)
        }
        dicomZip.close()
    }

    static DatasetWithFMI clone(DatasetWithFMI dicom) {
        final Attributes meta = new Attributes()
        final Attributes dataset = new Attributes()
        meta.addAll(dicom.fileMetaInformation)
        dataset.addAll(dicom.dataset)
        new DatasetWithFMI(meta, dataset)
    }

    private static DatasetWithFMI readDicomFrom(Object input) {
        // noinspection GroovyAssignabilityCheck
        new DicomInputStream(input).withCloseable { dicomStream ->
            dicomStream.readDatasetWithFMI()
        }
    }

}
