package com.disney.wdpro.commons.security;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public interface DecryptionHandler {
    String decryptAssetFile(String str);

    default String decryptFile(String str) {
        return "";
    }
}
