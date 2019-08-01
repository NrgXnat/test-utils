package org.nrg.testing

import static org.apache.commons.lang3.StringUtils.*

class CommonStringUtils {

    static String formatUrl(Object... components) {
        components.collect { component ->
            strip(component.toString(), '/')
        }.join('/')
    }

    static String replaceEach(String base, Map<String, String> replacements) {
        replaceEach(base, replacements.keySet() as String[], replacements.values() as String[])
    }

    static String replaceRecursively(String base, Map<String, String> replacements) {
        String replaced = base
        replacements.each { key, value ->
            replaced = replaced.replace(key, value)
        }
        replaced
    }

    static String stripEnclosingBrackets(String base) {
        stripEnd(stripStart(base, '['), ']')
    }

}
