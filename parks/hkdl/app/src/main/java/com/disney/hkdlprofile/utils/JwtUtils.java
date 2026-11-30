package com.disney.hkdlprofile.utils;

import android.util.Base64;
import java.nio.charset.Charset;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0018\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¨\u0006\n"}, d2 = {"Lcom/disney/hkdlprofile/utils/JwtUtils;", "", "<init>", "()V", "extractPayload", "Lorg/json/JSONObject;", "jwtToken", "", "getClaim", "key", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JwtUtils {
    public static final JwtUtils INSTANCE = new JwtUtils();

    private JwtUtils() {
    }

    public final JSONObject extractPayload(String jwtToken) {
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        List listSplit$default = StringsKt.split$default(StringsKt.trim(StringsKt.removePrefix(jwtToken, "Bearer ")).toString(), new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            throw new IllegalArgumentException("Invalid JWT token");
        }
        byte[] bArrDecode = Base64.decode((String) listSplit$default.get(1), 10);
        Intrinsics.checkNotNull(bArrDecode);
        Charset charsetForName = Charset.forName("UTF-8");
        Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
        return new JSONObject(new String(bArrDecode, charsetForName));
    }

    public final String getClaim(String jwtToken, String key) {
        Intrinsics.checkNotNullParameter(jwtToken, "jwtToken");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return extractPayload(jwtToken).optString(key, null);
        } catch (Exception unused) {
            return null;
        }
    }
}
