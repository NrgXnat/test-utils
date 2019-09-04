package org.nrg.testing

import com.jayway.restassured.RestAssured
import groovy.util.logging.Log4j

@Log4j
class XnatDownloadServerClient {

    public static final String SERVER_URL = 'https://download.nrg.wustl.edu'

    void downloadToFile(String remoteFileName, File localFile) {
        log.info("Downloading ${remoteFileName} ...")
        HttpUtils.saveBinaryResponseToFile(RestAssured.given().get("${SERVER_URL}/pub/data/${remoteFileName}"), localFile)
    }

}
