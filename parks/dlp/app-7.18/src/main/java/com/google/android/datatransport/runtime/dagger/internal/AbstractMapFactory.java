package com.google.android.datatransport.runtime.dagger.internal;

import com.disney.id.android.crypto.BasicCrypto;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.inject.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes3.dex */
abstract class AbstractMapFactory implements Factory {
    private final Map contributingMap;

    AbstractMapFactory(Map map) {
        this.contributingMap = Collections.unmodifiableMap(map);
    }

    final Map contributingMap() {
        return this.contributingMap;
    }

    public static abstract class Builder<K, V, V2> {
        final LinkedHashMap map;

        Builder(int i) {
            this.map = DaggerCollections.newLinkedHashMapWithExpectedSize(i);
        }

        /* JADX WARN: Multi-variable type inference failed */
        Builder put(Object obj, Provider provider) {
            this.map.put(Preconditions.checkNotNull(obj, BasicCrypto.KEY_STORAGE_KEY), Preconditions.checkNotNull(provider, "provider"));
            return this;
        }

        Builder putAll(Provider provider) {
            if (!(provider instanceof DelegateFactory)) {
                this.map.putAll(((AbstractMapFactory) provider).contributingMap);
                return this;
            }
            return putAll(((DelegateFactory) provider).getDelegate());
        }
    }
}
