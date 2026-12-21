package p299wb;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p314y0.e;

/* JADX INFO: compiled from: HttpMethod.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lwb/f;", "", "<init>", "()V", "", "method", "", "d", "(Ljava/lang/String;)Z", "a", "c", "b", "okhttp"}, k = 1, mv = {1, e.BYTES_FIELD_NUMBER, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f59896a = new f();

    private f() {
    }

    public static final boolean a(String method) {
        C4448t.f(method, "method");
        return (C4448t.a(method, "GET") || C4448t.a(method, "HEAD")) ? false : true;
    }

    public static final boolean d(String method) {
        C4448t.f(method, "method");
        return C4448t.a(method, "POST") || C4448t.a(method, "PUT") || C4448t.a(method, "PATCH") || C4448t.a(method, "PROPPATCH") || C4448t.a(method, "REPORT");
    }

    public final boolean b(String method) {
        C4448t.f(method, "method");
        return !C4448t.a(method, "PROPFIND");
    }

    public final boolean c(String method) {
        C4448t.f(method, "method");
        return C4448t.a(method, "PROPFIND");
    }
}
