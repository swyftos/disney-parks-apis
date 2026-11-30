package com.disney.wdpro.eservices_ui.key.utils;

import android.content.Context;
import android.media.MediaPlayer;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class SoundPlayerUtils_Factory implements e<SoundPlayerUtils> {
    private final j<Context> contextProvider;
    private final j<MediaPlayer> playerProvider;

    private SoundPlayerUtils_Factory(j<Context> jVar, j<MediaPlayer> jVar2) {
        this.contextProvider = jVar;
        this.playerProvider = jVar2;
    }

    public static SoundPlayerUtils_Factory create(j<Context> jVar, j<MediaPlayer> jVar2) {
        return new SoundPlayerUtils_Factory(jVar, jVar2);
    }

    public static SoundPlayerUtils newInstance(Context context, MediaPlayer mediaPlayer) {
        return new SoundPlayerUtils(context, mediaPlayer);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SoundPlayerUtils m95get() {
        return newInstance((Context) this.contextProvider.get(), (MediaPlayer) this.playerProvider.get());
    }
}
