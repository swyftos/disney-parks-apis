package U7;

import K0.c;
import android.content.Context;
import androidx.media3.exoplayer.ExoPlayer;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: ya.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExoPlayerExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroid/content/Context;", "Landroidx/media3/exoplayer/ExoPlayer;", "a", "(Landroid/content/Context;)Landroidx/media3/exoplayer/ExoPlayer;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C1948t {
    public static final ExoPlayer a(Context context) {
        C1346t.f(context, "<this>");
        ExoPlayer exoPlayerE = new ExoPlayer.b(context).f(new c.e().b(3).c(1).a(), false).e();
        C1346t.e(exoPlayerE, "build(...)");
        return exoPlayerE;
    }
}
