package p311xa;

import J0.C0884c;
import android.content.Context;
import androidx.media3.exoplayer.ExoPlayer;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: xa.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExoPlayerExt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroid/content/Context;", "Landroidx/media3/exoplayer/ExoPlayer;", "a", "(Landroid/content/Context;)Landroidx/media3/exoplayer/ExoPlayer;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C5746u {
    public static final ExoPlayer a(Context context) {
        C4448t.f(context, "<this>");
        ExoPlayer exoPlayerE = new ExoPlayer.b(context).f(new C0884c.e().b(3).c(1).a(), false).e();
        C4448t.e(exoPlayerE, "build(...)");
        return exoPlayerE;
    }
}
