package org.nrg.testing

import groovy.util.logging.Log4j
import org.apache.commons.net.ftp.FTPClient
import org.apache.commons.net.ftp.FTPReply

@Log4j
class XnatFtpServerClient {

    private FTPClient ftpClient
    private final String email

    XnatFtpServerClient(String email) throws FtpException {
        this.email = email
        connectToFTP()
    }

    void connectToFTP() throws FtpException {
        ftpClient = new FTPClient()
        ftpClient.connect('ftp.nrg.wustl.edu')
        ftpClient.login('anonymous', email)
        if (!FTPReply.isPositiveCompletion(ftpClient.replyCode)) {
            ftpClient.disconnect()
            throw new FtpException('Could not log in to XNAT FTP server')
        }
        ftpClient.enterLocalPassiveMode()
        ftpClient.setFileTransferMode(FTPClient.BLOCK_TRANSFER_MODE)
        ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE)
    }

    void downloadFile(String ftpFilePath, File localFile) {
        log.info("Downloading ${ftpFilePath} ...")
        final OutputStream output = new FileOutputStream(localFile)
        ftpClient.retrieveFile(ftpFilePath, output)
        output.close()
        if (ftpClient.replyCode != 550) {
            closeFTP()
            throw new FtpException("Failed to download ${ftpFilePath} from XNAT's FTP server.")
        }
    }

    void closeFTP() {
        try {
            ftpClient.logout()
            ftpClient.disconnect()
        } catch (IOException ignored) {}
    }

}
