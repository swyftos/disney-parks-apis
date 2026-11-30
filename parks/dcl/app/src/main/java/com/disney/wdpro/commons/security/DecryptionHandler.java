package com.disney.wdpro.commons.security;

/* JADX INFO: loaded from: classes3.dex */
public interface DecryptionHandler {
    String decryptAssetFile(String str);

    default String decryptFile(String str) {
        return "";
    }
}
