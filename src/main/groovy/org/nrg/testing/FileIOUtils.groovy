package org.nrg.testing

import org.apache.commons.codec.digest.DigestUtils
import org.apache.commons.io.FileUtils
import org.apache.commons.io.filefilter.TrueFileFilter

class FileIOUtils {

    static String readFile(String filePath) {
        readFile(new File(filePath))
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

}
