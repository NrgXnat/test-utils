package org.nrg.testing

class CollectionUtils {

    static <T> List<T> ofType(Collection<? super T> superList, Class<T> type) {
        superList.findAll { entry ->
            type.isInstance(entry)
        } as List<T>
    }

    /**
     * If collection is not already a list, it is first converted to one. Duplicates are *NOT* filtered out from the resulting list before building all of the subsets of size 2 from the list [entries in some Tuple2 objects may be equal]
     * @param collection Collection<T> object to build subsets of size 2
     * @return           List<Tuple2<T, T>> object containing list of subsets
     */
    static <T> List<Tuple2<T, T>> subsetsOfSize2(Collection<T> collection) {
        final List<T> asList = (collection instanceof List) ? collection : collection.toList()
        final List<Tuple2<T, T>> subsets = []
        (0 ..< asList.size()).each { i ->
            ((i + 1) ..< asList.size()).each { j ->
                subsets << new Tuple2<>(asList[i], asList[j])
            }
        }
        subsets
    }

}
