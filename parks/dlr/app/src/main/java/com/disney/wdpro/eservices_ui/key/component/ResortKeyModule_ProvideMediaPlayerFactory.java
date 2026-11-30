package com.disney.wdpro.eservices_ui.key.component;

import android.media.MediaPlayer;
import tk0.e;
import tk0.i;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortKeyModule_ProvideMediaPlayerFactory implements e<MediaPlayer> {
    private final ResortKeyModule module;

    private ResortKeyModule_ProvideMediaPlayerFactory(ResortKeyModule resortKeyModule) {
        this.module = resortKeyModule;
    }

    public static ResortKeyModule_ProvideMediaPlayerFactory create(ResortKeyModule resortKeyModule) {
        return new ResortKeyModule_ProvideMediaPlayerFactory(resortKeyModule);
    }

    public static MediaPlayer provideMediaPlayer(ResortKeyModule resortKeyModule) {
        return (MediaPlayer) i.e(resortKeyModule.provideMediaPlayer());
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MediaPlayer m56get() {
        return provideMediaPlayer(this.module);
    }
}
