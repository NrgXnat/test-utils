package org.nrg.testing

import com.jayway.restassured.response.Response
import org.apache.commons.io.FileUtils

class HttpUtils {

    static void saveBinaryResponseToFile(Response response, File file) {
        response.then().assertThat().statusCode(200)
        FileUtils.copyInputStreamToFile(response.asInputStream(), file)
    }

}
