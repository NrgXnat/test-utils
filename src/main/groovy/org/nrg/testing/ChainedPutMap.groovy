package org.nrg.testing

@Deprecated
class ChainedPutMap<K, V> extends HashMap<K, V> {

    ChainedPutMap() {
        super()
    }

    ChainedPutMap<K, V> chainedPut(K key, V value) {
        put(key, value)
        this
    }

}
