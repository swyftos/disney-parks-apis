package com.disney.wdpro.commons.security;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public interface DecryptionHandler {
    String decryptAssetFile(String str);

    default String decryptFile(String str) {
        return "";
    }
}
