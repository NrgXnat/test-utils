package org.nrg.testing;

import java.util.HashMap;

public class ChainedPutMap<K, V> extends HashMap<K, V> {

    public ChainedPutMap() {
        super();
    }

    public ChainedPutMap<K, V> chainedPut(K key, V value) {
        put(key, value);
        return this;
    }

}
