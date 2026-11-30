package com.github.mustachejava.util;

/* JADX INFO: compiled from: DecoratedCollection.java */
/* JADX INFO: loaded from: aulani-dex\classes5.dex */
class Element<T> {
    public final boolean first;
    public final int index;
    public final boolean last;
    public final T value;

    public Element(int i, boolean z, boolean z2, T t) {
        this.index = i;
        this.first = z;
        this.last = z2;
        this.value = t;
    }
}
