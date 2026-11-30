package org.bouncycastle.util;

/* JADX INFO: loaded from: aulani-dex\classes7.dex */
public interface StringList extends Iterable<String> {
    boolean add(String str);

    String get(int i);

    int size();

    String[] toStringArray();

    String[] toStringArray(int i, int i2);
}
