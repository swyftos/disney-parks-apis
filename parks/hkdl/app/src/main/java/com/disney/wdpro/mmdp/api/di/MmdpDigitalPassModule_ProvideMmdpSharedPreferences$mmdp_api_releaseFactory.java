package com.disney.wdpro.mmdp.api.di;

import android.content.Context;
import android.content.SharedPreferences;
import dl0.e;
import dl0.i;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class MmdpDigitalPassModule_ProvideMmdpSharedPreferences$mmdp_api_releaseFactory implements e<SharedPreferences> {
    private final j<Context> contextProvider;
    private final MmdpDigitalPassModule module;

    private MmdpDigitalPassModule_ProvideMmdpSharedPreferences$mmdp_api_releaseFactory(MmdpDigitalPassModule mmdpDigitalPassModule, j<Context> jVar) {
        this.module = mmdpDigitalPassModule;
        this.contextProvider = jVar;
    }

    public static MmdpDigitalPassModule_ProvideMmdpSharedPreferences$mmdp_api_releaseFactory create(MmdpDigitalPassModule mmdpDigitalPassModule, j<Context> jVar) {
        return new MmdpDigitalPassModule_ProvideMmdpSharedPreferences$mmdp_api_releaseFactory(mmdpDigitalPassModule, jVar);
    }

    public static SharedPreferences provideMmdpSharedPreferences$mmdp_api_release(MmdpDigitalPassModule mmdpDigitalPassModule, Context context) {
        return (SharedPreferences) i.e(mmdpDigitalPassModule.provideMmdpSharedPreferences$mmdp_api_release(context));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public SharedPreferences m14get() {
        return provideMmdpSharedPreferences$mmdp_api_release(this.module, (Context) this.contextProvider.get());
    }
}
