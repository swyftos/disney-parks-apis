package com.go.disney.disneycruise.di.components;

import com.disney.wdpro.commons.di.CommonsComponent;
import com.go.disney.disneycruise.di.modules.DclVideoPlayerModule;
import com.go.disney.disneycruise.di.video.DclVideoPlayerActivity;
import dagger.Component;
import dagger.android.support.AndroidSupportInjectionModule;
import javax.inject.Singleton;

/* JADX INFO: loaded from: classes5.dex */
@Component(dependencies = {CommonsComponent.class}, modules = {DclVideoPlayerModule.class, AndroidSupportInjectionModule.class})
@Singleton
public interface DclVideoPlayerComponent {
    void inject(DclVideoPlayerActivity dclVideoPlayerActivity);
}
