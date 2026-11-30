package com.google.common.cache;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
interface q<K, V> {
    long getAccessTime();

    int getHash();

    K getKey();

    q<K, V> getNext();

    q<K, V> getNextInAccessQueue();

    q<K, V> getNextInWriteQueue();

    q<K, V> getPreviousInAccessQueue();

    q<K, V> getPreviousInWriteQueue();

    k.a0<K, V> getValueReference();

    long getWriteTime();

    void setAccessTime(long j);

    void setNextInAccessQueue(q<K, V> qVar);

    void setNextInWriteQueue(q<K, V> qVar);

    void setPreviousInAccessQueue(q<K, V> qVar);

    void setPreviousInWriteQueue(q<K, V> qVar);

    void setValueReference(k.a0<K, V> a0Var);

    void setWriteTime(long j);
}
