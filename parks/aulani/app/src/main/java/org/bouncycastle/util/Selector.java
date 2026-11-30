package org.bouncycastle.util;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface Selector<T> extends Cloneable {
    Object clone();

    boolean match(T t);
}
