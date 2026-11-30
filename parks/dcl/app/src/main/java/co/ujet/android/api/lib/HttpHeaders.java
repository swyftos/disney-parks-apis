package co.ujet.android.api.lib;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lco/ujet/android/api/lib/HttpHeaders;", "", "<init>", "()V", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class HttpHeaders {
    public final Map a;

    public HttpHeaders() {
        this.a = new HashMap();
    }

    public final List a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (List) this.a.get(key);
    }

    public final String b(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(key, "key");
        List list = (List) this.a.get(key);
        if (list == null) {
            return null;
        }
        return (String) list.get(0);
    }

    public HttpHeaders(Map headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.a = headers;
    }
}
