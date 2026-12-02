package jp.tokyodisneyresort.portalapp.utils;

import Ua.C0462d;
import android.content.Context;
import android.util.Base64;
import java.security.SecureRandom;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: RealmInstantiator.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\t\u0010\u000e¨\u0006\u0010"}, d2 = {"Ljp/tokyodisneyresort/portalapp/utils/z0;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lza/G;", "a", "(Landroid/content/Context;)V", "b", "Lio/realm/M;", "c", "()Lio/realm/M;", "Lio/realm/U;", "Lio/realm/U;", "config", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class z0 {
    public static final z0 a = new z0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static io.realm.U config;

    private z0() {
    }

    private final void a(Context context) {
        v7.f fVar = v7.f.a;
        if (fVar.l().length() == 0) {
            byte[] bArr = new byte[64];
            new SecureRandom().nextBytes(bArr);
            byte[] bArrEncode = Base64.encode(bArr, 0);
            U u = U.a;
            C1346t.c(bArrEncode);
            fVar.E0(u.e(context, new String(bArrEncode, C0462d.UTF_8)));
        }
    }

    public final void b(Context context) {
        C1346t.f(context, "context");
        a(context);
        config = new io.realm.U.a().c(Base64.decode(U.a.c(v7.f.a.l()), 2)).f(73L).e(new k8.E0()).a(true).b();
    }

    public final io.realm.M c() {
        io.realm.U u = config;
        if (u == null) {
            C1346t.w("config");
            u = null;
        }
        io.realm.M mM1 = io.realm.M.m1(u);
        C1346t.e(mM1, "getInstance(...)");
        return mM1;
    }
}
