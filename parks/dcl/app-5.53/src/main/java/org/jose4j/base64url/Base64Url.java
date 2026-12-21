package org.jose4j.base64url;

import org.jose4j.lang.StringUtil;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class Base64Url {
    private org.jose4j.base64url.internal.apache.commons.codec.binary.Base64 base64urlCodec = new org.jose4j.base64url.internal.apache.commons.codec.binary.Base64(-1, null, true);

    public String base64UrlDecodeToUtf8String(String str) {
        return base64UrlDecodeToString(str, "UTF-8");
    }

    public String base64UrlDecodeToString(String str, String str2) {
        return StringUtil.newString(base64UrlDecode(str), str2);
    }

    public byte[] base64UrlDecode(String str) {
        return this.base64urlCodec.decode(str);
    }

    public String base64UrlEncodeUtf8ByteRepresentation(String str) {
        return base64UrlEncode(str, "UTF-8");
    }

    public String base64UrlEncode(String str, String str2) {
        return base64UrlEncode(StringUtil.getBytesUnchecked(str, str2));
    }

    public String base64UrlEncode(byte[] bArr) {
        return this.base64urlCodec.encodeToString(bArr);
    }

    private static Base64Url getOne() {
        return new Base64Url();
    }

    public static String encode(byte[] bArr) {
        return getOne().base64UrlEncode(bArr);
    }
}
