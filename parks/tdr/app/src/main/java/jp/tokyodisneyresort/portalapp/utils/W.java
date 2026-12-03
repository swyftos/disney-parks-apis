package jp.tokyodisneyresort.portalapp.utils;

import android.animation.Animator;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: LambdaListeners.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 176)
public final class W implements Ka.l<Animator, p079za.G> {
    public static final W a = new W();

    public final void a(Animator it) {
        C1346t.f(it, "it");
    }

    @Override // Ka.l
    public /* bridge */ /* synthetic */ p079za.G invoke(Animator animator) {
        a(animator);
        return p079za.G.a;
    }
}
