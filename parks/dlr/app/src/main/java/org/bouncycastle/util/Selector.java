package org.bouncycastle.util;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public interface Selector<T> extends Cloneable {
    Object clone();

    boolean match(T t);
}
