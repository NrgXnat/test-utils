package org.nrg.testing

import org.testng.annotations.Test

import static org.nrg.testing.CollectionUtils.ofType
import static org.testng.AssertJUnit.assertEquals

class TestCollectionUtils {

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
