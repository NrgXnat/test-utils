package org.nrg.testing

import org.apache.commons.codec.digest.DigestUtils
import org.apache.commons.io.FileUtils
import org.apache.commons.io.filefilter.TrueFileFilter

class FileIOUtils {

    static String readFile(String filePath) {
        new File(filePath).text
    }

    static String readFile(File file) {
        file.text
    }

    static List<File> listFilesRecursively(File directory) {
        FileUtils.listFiles(directory, TrueFileFilter.INSTANCE, TrueFileFilter.INSTANCE)
    }

    static String calculateMD5(File file) {
        DigestUtils.md5Hex(new FileInputStream(file))
    }

    static File loadTestResource(String fileName) {
        new File(getClass().getResource("/${fileName}").toURI())
    }

}
