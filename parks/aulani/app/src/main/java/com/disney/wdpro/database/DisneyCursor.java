package com.disney.wdpro.database;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface DisneyCursor {
    void close();

    int getColumnIndex(String str);

    String getString(int i);

    boolean moveToNext();
}
