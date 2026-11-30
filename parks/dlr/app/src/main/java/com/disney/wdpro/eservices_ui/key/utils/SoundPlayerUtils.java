package com.disney.wdpro.eservices_ui.key.utils;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.media.MediaPlayer;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0006\u0010\f\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/utils/SoundPlayerUtils;", "", "context", "Landroid/content/Context;", "player", "Landroid/media/MediaPlayer;", "<init>", "(Landroid/content/Context;Landroid/media/MediaPlayer;)V", "playSound", "", "soundFilename", "", "stopSounds", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SoundPlayerUtils {

    @NotNull
    private final Context context;

    @NotNull
    private final MediaPlayer player;

    @Inject
    public SoundPlayerUtils(@NotNull Context context, @NotNull MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mediaPlayer, "player");
        this.context = context;
        this.player = mediaPlayer;
    }

    public final void playSound(@Nullable String soundFilename) {
        try {
            MediaPlayer mediaPlayer = this.player;
            mediaPlayer.reset();
            AssetManager assets = this.context.getResources().getAssets();
            Intrinsics.checkNotNull(soundFilename);
            AssetFileDescriptor assetFileDescriptorOpenFd = assets.openFd(soundFilename);
            Intrinsics.checkNotNullExpressionValue(assetFileDescriptorOpenFd, "openFd(...)");
            mediaPlayer.setDataSource(assetFileDescriptorOpenFd.getFileDescriptor(), assetFileDescriptorOpenFd.getStartOffset(), assetFileDescriptorOpenFd.getLength());
            mediaPlayer.setAudioStreamType(2);
            mediaPlayer.prepare();
            if (mediaPlayer.isPlaying()) {
                return;
            }
            mediaPlayer.start();
        } catch (IOException unused) {
        }
    }

    public final void stopSounds() {
        if (this.player.isPlaying()) {
            this.player.stop();
        }
    }
}
