package com.appdynamics.eumagent.runtime.p000private;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class cp<K, V> {
    private final HashMap<K, LinkedList<V>> a = new HashMap<>();
    private final HashMap<K, Collection<V>> b = new HashMap<>();

    public final synchronized void a() {
        this.a.clear();
    }

    public final synchronized void a(K k, V v) {
        try {
            LinkedList<V> linkedList = this.a.get(k);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
                this.a.put(k, linkedList);
            }
            linkedList.add(v);
            this.b.remove(k);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized Collection<V> a(K k) {
        Collection<V> collectionUnmodifiableCollection;
        LinkedList<V> linkedList;
        collectionUnmodifiableCollection = this.b.get(k);
        if (collectionUnmodifiableCollection == null && (linkedList = this.a.get(k)) != null) {
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(new ArrayList(linkedList));
            this.b.put(k, collectionUnmodifiableCollection);
        }
        return collectionUnmodifiableCollection;
    }
}
