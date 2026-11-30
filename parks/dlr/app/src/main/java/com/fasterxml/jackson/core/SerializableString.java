package com.fasterxml.jackson.core;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
public interface SerializableString {
    int appendQuotedUTF8(byte[] bArr, int i);

    char[] asQuotedChars();

    byte[] asQuotedUTF8();

    byte[] asUnquotedUTF8();

    String getValue();
}
