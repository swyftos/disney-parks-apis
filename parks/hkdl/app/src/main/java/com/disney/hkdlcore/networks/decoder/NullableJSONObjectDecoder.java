package com.disney.hkdlcore.networks.decoder;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.google.common.base.e;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import kb0.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/hkdlcore/networks/decoder/NullableJSONObjectDecoder;", "Lcom/disney/wdpro/httpclient/h;", "<init>", "()V", "Ljava/io/InputStream;", "inputStream", "Ljava/lang/reflect/Type;", "type", C4Constants.LogDomain.DEFAULT, "decode", "(Ljava/io/InputStream;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class NullableJSONObjectDecoder implements h {
    public static final int $stable = 0;

    public Object decode(InputStream inputStream, Type type) {
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, e.c);
        try {
            try {
                String strF = d.f(inputStreamReader);
                Intrinsics.checkNotNull(strF);
                if (StringsKt.isBlank(strF)) {
                    kb0.e.a(inputStreamReader, true);
                    kb0.e.a(inputStreamReader, true);
                    return null;
                }
                l.h().ordinal();
                l.c.FULL.ordinal();
                JSONObject jSONObject = new JSONObject(strF);
                kb0.e.a(inputStreamReader, true);
                return jSONObject;
            } catch (JSONException e) {
                throw new IOException(e);
            }
        } catch (Throwable th) {
            kb0.e.a(inputStreamReader, true);
            throw th;
        }
    }
}
