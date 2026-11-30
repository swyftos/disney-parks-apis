package com.disney.commerce.hkdlcommercelib.domain;

import android.content.Context;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class WebCoordinatorUseCase_Factory implements dl0.e<WebCoordinatorUseCase> {
    private final j<Context> applicationContextProvider;
    private final j<ProfileSessionUseCase> profileSessionUseCaseProvider;

    private WebCoordinatorUseCase_Factory(j<Context> jVar, j<ProfileSessionUseCase> jVar2) {
        this.applicationContextProvider = jVar;
        this.profileSessionUseCaseProvider = jVar2;
    }

    public static WebCoordinatorUseCase_Factory create(j<Context> jVar, j<ProfileSessionUseCase> jVar2) {
        return new WebCoordinatorUseCase_Factory(jVar, jVar2);
    }

    public static WebCoordinatorUseCase newInstance(Context context, ProfileSessionUseCase profileSessionUseCase) {
        return new WebCoordinatorUseCase(context, profileSessionUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WebCoordinatorUseCase m124get() {
        return newInstance((Context) this.applicationContextProvider.get(), (ProfileSessionUseCase) this.profileSessionUseCaseProvider.get());
    }
}
