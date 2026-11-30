package com.disney.wdpro.photopasslib.ui.view;

import android.content.Context;
import androidx.media3.exoplayer.ExoPlayer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/photopasslib/ui/view/PlayerManager;", "", "<init>", "()V", "getPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "context", "Landroid/content/Context;", "photopass_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PlayerManager {
    public static final int $stable = 0;

    @NotNull
    public static final PlayerManager INSTANCE = new PlayerManager();

    private PlayerManager() {
    }

    @NotNull
    public final ExoPlayer getPlayer(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        androidx.media3.exoplayer.d dVarA = new androidx.media3.exoplayer.d.a().b(15000, 50000, 2500, 5000).a();
        Intrinsics.checkNotNullExpressionValue(dVarA, "build(...)");
        ExoPlayer exoPlayerH = new ExoPlayer.b(context).j(dVarA).h();
        Intrinsics.checkNotNullExpressionValue(exoPlayerH, "build(...)");
        return exoPlayerH;
    }
}
