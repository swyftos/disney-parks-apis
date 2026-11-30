package com.disney.hkdlcore.extensions;

import com.couchbase.lite.internal.core.C4Constants;
import java.net.URLEncoder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"urlEncoded", C4Constants.LogDomain.DEFAULT, "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PrimitiveKt {
    public static final String urlEncoded(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            String strEncode = URLEncoder.encode(str, Charsets.UTF_8.name());
            Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
            return strEncode;
        } catch (Throwable unused) {
            return str;
        }
    }
}
