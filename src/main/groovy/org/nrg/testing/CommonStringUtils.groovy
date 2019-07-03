package org.nrg.testing

import org.apache.commons.lang3.StringUtils

class CommonStringUtils {

    static String formatUrl(Object... components) {
        components.collect { component ->
            StringUtils.strip(component.toString(), '/')
        }.join('/')
    }

    static String replaceEach(String base, Map<String, String> replacements) {
        StringUtils.replaceEach(base, replacements.keySet() as String[], replacements.values() as String[])
    }

    static String replaceRecursively(String base, Map<String, String> replacements) {
        String replaced = base
        replacements.each { key, value ->
            replaced = replaced.replace(key, value)
        }
        replaced
    }

}
