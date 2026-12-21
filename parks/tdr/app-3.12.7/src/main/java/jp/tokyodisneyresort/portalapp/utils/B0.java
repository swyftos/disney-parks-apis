package jp.tokyodisneyresort.portalapp.utils;

import Ua.C1878d;
import android.content.Context;
import android.util.Base64;
import java.security.SecureRandom;
import p127j8.Q0;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: RealmInstantiator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010\u000e¨\u0006\u0010"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/B0;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lza/G;", "a", "(Landroid/content/Context;)V", "b", "Lio/realm/M;", "c", "()Lio/realm/M;", "Lio/realm/U;", "Lio/realm/U;", "config", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final B0 f46809a = new B0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static io.realm.U config;

    private B0() {
    }

    private final void a(Context context) {
        p230r7.g gVar = p230r7.g.f51057a;
        if (gVar.l().length() == 0) {
            byte[] bArr = new byte[64];
            new SecureRandom().nextBytes(bArr);
            byte[] bArrEncode = Base64.encode(bArr, 0);
            W w10 = W.f46852a;
            C4448t.c(bArrEncode);
            gVar.E0(w10.e(context, new String(bArrEncode, C1878d.UTF_8)));
        }
    }

    public final void b(Context context) {
        C4448t.f(context, "context");
        a(context);
        config = new io.realm.U.a().c(Base64.decode(W.f46852a.c(p230r7.g.f51057a.l()), 2)).f(74L).e(new Q0()).a(true).b();
    }

    public final io.realm.M c() {
        io.realm.U u10 = config;
        if (u10 == null) {
            C4448t.w("config");
            u10 = null;
        }
        io.realm.M mM1 = io.realm.M.m1(u10);
        C4448t.e(mM1, "getInstance(...)");
        return mM1;
    }
}
