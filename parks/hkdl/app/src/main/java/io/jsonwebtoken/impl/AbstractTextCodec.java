package io.jsonwebtoken.impl;

import com.wdpr.ee.ra.rahybrid.util.Constants;
import io.jsonwebtoken.lang.Assert;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Deprecated
public abstract class AbstractTextCodec implements TextCodec {
    protected static final Charset UTF8 = Charset.forName(Constants.UTF_8);
    protected static final Charset US_ASCII = Charset.forName("US-ASCII");

    @Override // io.jsonwebtoken.impl.TextCodec
    public String decodeToString(String str) {
        return new String(decode(str), UTF8);
    }

    @Override // io.jsonwebtoken.impl.TextCodec
    public String encode(String str) {
        Assert.hasText(str, "String argument to encode cannot be null or empty.");
        return encode(str.getBytes(UTF8));
    }
}
