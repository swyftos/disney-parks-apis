package jp.tokyodisneyresort.portalapp.utils;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.n1;

/* JADX INFO: compiled from: GlideUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bumptech/glide/k;", "", "url", "Lcom/bumptech/glide/j;", "Landroid/graphics/drawable/Drawable;", "a", "(Lcom/bumptech/glide/k;Ljava/lang/String;)Lcom/bumptech/glide/j;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class T {
    public static final com.bumptech.glide.j<Drawable> a(com.bumptech.glide.k kVar, String url) {
        C4448t.f(kVar, "<this>");
        C4448t.f(url, "url");
        Uri uri = Uri.parse(url);
        String strB = n1.b(uri);
        if (Ua.s.i0(n1.a(uri))) {
            com.bumptech.glide.j<Drawable> jVarU = kVar.u(strB);
            C4448t.e(jVarU, "load(...)");
            return jVarU;
        }
        com.bumptech.glide.j<Drawable> jVarT = kVar.t(new C3.h(strB, new C3.k.a().b("Authorization", n1.a(uri)).c()));
        C4448t.e(jVarT, "load(...)");
        return jVarT;
    }
}
