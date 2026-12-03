package jp.tokyodisneyresort.portalapp.utils;

import U7.l1;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: GlideUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bumptech/glide/k;", "", "url", "Lcom/bumptech/glide/j;", "Landroid/graphics/drawable/Drawable;", "a", "(Lcom/bumptech/glide/k;Ljava/lang/String;)Lcom/bumptech/glide/j;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class Q {
    public static final com.bumptech.glide.j<Drawable> a(com.bumptech.glide.k kVar, String url) {
        C1346t.f(kVar, "<this>");
        C1346t.f(url, "url");
        Uri uri = Uri.parse(url);
        String strB = l1.b(uri);
        if (Ua.s.i0(l1.a(uri))) {
            com.bumptech.glide.j<Drawable> jVarU = kVar.u(strB);
            C1346t.e(jVarU, "load(...)");
            return jVarU;
        }
        com.bumptech.glide.j<Drawable> jVarT = kVar.t(new D3.h(strB, new D3.k.a().b("Authorization", l1.a(uri)).c()));
        C1346t.e(jVarT, "load(...)");
        return jVarT;
    }
}
