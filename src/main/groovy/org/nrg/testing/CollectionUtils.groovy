package org.nrg.testing

class CollectionUtils {

    static <T> Collection<T> ofType(Collection<? super T> superList, Class<T> type) {
        superList.findAll { entry ->
            type.isInstance(entry)
        } as Collection<T>
    }

}
