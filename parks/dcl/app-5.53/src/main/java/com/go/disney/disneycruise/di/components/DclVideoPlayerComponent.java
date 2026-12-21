package com.go.disney.disneycruise.di.components;

import com.disney.wdpro.commons.di.CommonsComponent;
import com.go.disney.disneycruise.di.modules.DclVideoPlayerModule;
import com.go.disney.disneycruise.di.video.DclVideoPlayerActivity;
import dagger.Component;
import dagger.android.support.AndroidSupportInjectionModule;
import javax.inject.Singleton;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Component(dependencies = {CommonsComponent.class}, modules = {DclVideoPlayerModule.class, AndroidSupportInjectionModule.class})
@Singleton
public interface DclVideoPlayerComponent {
    void inject(DclVideoPlayerActivity dclVideoPlayerActivity);
}
