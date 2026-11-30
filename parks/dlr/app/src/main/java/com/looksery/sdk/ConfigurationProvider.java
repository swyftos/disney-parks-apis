package com.looksery.sdk;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public interface ConfigurationProvider {
    boolean getBoolean(String str, boolean z);

    byte[] getByteArray(String str);

    float getFloat(String str, float f);

    int getInt(String str, int i);

    long getLong(String str, long j);

    String getString(String str, String str2);

    boolean isCached(String str);
}
