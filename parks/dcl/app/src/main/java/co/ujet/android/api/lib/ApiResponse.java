package co.ujet.android.api.lib;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lco/ujet/android/api/lib/ApiResponse;", "T", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class ApiResponse<T> {
    public final int a;
    public final String b;
    public final Object c;
    public final String d;
    public final HttpHeaders e;

    public ApiResponse(int i, String rawBody, Object obj, HttpHeaders httpHeaders) {
        Intrinsics.checkNotNullParameter(rawBody, "rawBody");
        this.a = i;
        this.b = rawBody;
        this.c = obj;
        this.d = null;
        this.e = httpHeaders;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Object getC() {
        return this.c;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getA() {
        return this.a;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getB() {
        return this.b;
    }

    public ApiResponse(int i, String rawBody, String str, HttpHeaders httpHeaders) {
        Intrinsics.checkNotNullParameter(rawBody, "rawBody");
        this.a = i;
        this.b = rawBody;
        this.c = null;
        this.d = str;
        this.e = httpHeaders;
    }
}
