package com.disney.wdpro.httpclient.authentication;

import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface UserDataProvider<T> {
    T provideUserData(String str, String str2) throws IOException;
}
