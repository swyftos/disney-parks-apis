package com.disney.cruise.disneycruise.feature.dmuster;

import com.go.disney.disneycruise.common.DclViewModelFactory;
import dagger.MembersInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public final class VideoActivity_MembersInjector implements MembersInjector<VideoActivity> {
    public static void injectVideoViewModelFactory(VideoActivity instance, DclViewModelFactory<VideoViewModel> videoViewModelFactory) {
        instance.videoViewModelFactory = videoViewModelFactory;
    }
}
