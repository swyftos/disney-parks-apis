package com.disney.wdpro.eservices_ui.olci.component;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.domain.usecase.IsAddressCompleteUseCase;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ResortCheckInModule_ProvideCheckInLocalDataSourceFactory implements e<CheckInLocalDataSource> {
    private final j<Context> contextProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<IsAddressCompleteUseCase> isAddressCompleteUseCaseProvider;
    private final ResortCheckInModule module;
    private final j<ProfileLocalDataSource> profileLocalDataSourceProvider;

    private ResortCheckInModule_ProvideCheckInLocalDataSourceFactory(ResortCheckInModule resortCheckInModule, j<Context> jVar, j<DateTimeUtils> jVar2, j<ProfileLocalDataSource> jVar3, j<IsAddressCompleteUseCase> jVar4) {
        this.module = resortCheckInModule;
        this.contextProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.profileLocalDataSourceProvider = jVar3;
        this.isAddressCompleteUseCaseProvider = jVar4;
    }

    public static ResortCheckInModule_ProvideCheckInLocalDataSourceFactory create(ResortCheckInModule resortCheckInModule, j<Context> jVar, j<DateTimeUtils> jVar2, j<ProfileLocalDataSource> jVar3, j<IsAddressCompleteUseCase> jVar4) {
        return new ResortCheckInModule_ProvideCheckInLocalDataSourceFactory(resortCheckInModule, jVar, jVar2, jVar3, jVar4);
    }

    public static CheckInLocalDataSource provideCheckInLocalDataSource(ResortCheckInModule resortCheckInModule, Context context, DateTimeUtils dateTimeUtils, ProfileLocalDataSource profileLocalDataSource, IsAddressCompleteUseCase isAddressCompleteUseCase) {
        return (CheckInLocalDataSource) i.e(resortCheckInModule.provideCheckInLocalDataSource(context, dateTimeUtils, profileLocalDataSource, isAddressCompleteUseCase));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInLocalDataSource m103get() {
        return provideCheckInLocalDataSource(this.module, (Context) this.contextProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (ProfileLocalDataSource) this.profileLocalDataSourceProvider.get(), (IsAddressCompleteUseCase) this.isAddressCompleteUseCaseProvider.get());
    }
}
