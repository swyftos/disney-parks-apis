package org.jivesoftware.smack.util;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public class UTF8 {
    public static final String UTF8_CHARSET_NAME = "UTF-8";
    private static final Charset utf8Charset = Charset.forName("UTF-8");

    public static ByteBuffer encode(CharSequence charSequence) {
        return encode(charSequence.toString());
    }

    public static ByteBuffer encode(String str) {
        return utf8Charset.encode(str);
    }
}
