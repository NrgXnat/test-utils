package org.nrg.testing

import org.testng.annotations.Test

import static org.nrg.testing.CommonUtils.formatUrl
import static org.nrg.testing.CommonUtils.ofType
import static org.testng.AssertJUnit.assertEquals

class TestCommonUtils {

    @Test
    void testFormatUrl() {
        assertEquals(
                'https://xnat.org/projects/XNAT/2016-WORKSHOP',
                formatUrl('https://xnat.org/', '/projects//', '/XNAT', '2016-WORKSHOP/')
        )

        assertEquals(
                'http://wustl.edu/testxnat/data/projects/PROJECT_A/subjects/subject_A',
                formatUrl('http://wustl.edu/testxnat', '/data/projects/PROJECT_A/', '/subjects/subject_A')
        )
    }

    @Test
    void testOfType() {
        assertEquals(
                [1, 2, 3],
                ofType([1, 1.5, 2, 2.5, 3, 3.5], Integer)
        )

        assertEquals(
                ['Claudine', 'Molly', 'Louie'],
                ofType(['Claudine', 'Molly', 128, 'Louie'], String)
        )
    }

}
