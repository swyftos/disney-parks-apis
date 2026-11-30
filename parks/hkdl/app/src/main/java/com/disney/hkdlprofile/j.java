package com.disney.hkdlprofile;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final /* synthetic */ class j {
    public static /* synthetic */ boolean a(String str) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (!Character.isWhitespace(iCodePointAt)) {
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return true;
    }
}
