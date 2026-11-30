package com.disney.wdpro.park.manager;

import android.content.Context;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.park.model.SplashAnimationEntry;
import com.disney.wdpro.profile_ui.manager.ResponseEvent;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public interface SplashAnimationManager {

    public static class SplashAnimationEvent extends ResponseEvent<SplashAnimationEntry> {
    }

    @UIEvent
    SplashAnimationEvent fetchSplashAnimationResources(Context context);
}
