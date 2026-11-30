package com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin;

import android.content.Context;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.profile.ProfileLocalDataSource;
import com.disney.wdpro.eservices_ui.olci.domain.usecase.IsAddressCompleteUseCase;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class CheckInLocalDataSourceImpl_Factory implements e<CheckInLocalDataSourceImpl> {
    private final j<Context> contextProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<IsAddressCompleteUseCase> isAddressCompleteUseCaseProvider;
    private final j<ProfileLocalDataSource> profileLocalDataSourceProvider;

    private CheckInLocalDataSourceImpl_Factory(j<Context> jVar, j<DateTimeUtils> jVar2, j<ProfileLocalDataSource> jVar3, j<IsAddressCompleteUseCase> jVar4) {
        this.contextProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.profileLocalDataSourceProvider = jVar3;
        this.isAddressCompleteUseCaseProvider = jVar4;
    }

    public static CheckInLocalDataSourceImpl_Factory create(j<Context> jVar, j<DateTimeUtils> jVar2, j<ProfileLocalDataSource> jVar3, j<IsAddressCompleteUseCase> jVar4) {
        return new CheckInLocalDataSourceImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static CheckInLocalDataSourceImpl newInstance(Context context, DateTimeUtils dateTimeUtils, ProfileLocalDataSource profileLocalDataSource, IsAddressCompleteUseCase isAddressCompleteUseCase) {
        return new CheckInLocalDataSourceImpl(context, dateTimeUtils, profileLocalDataSource, isAddressCompleteUseCase);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public CheckInLocalDataSourceImpl m146get() {
        return newInstance((Context) this.contextProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (ProfileLocalDataSource) this.profileLocalDataSourceProvider.get(), (IsAddressCompleteUseCase) this.isAddressCompleteUseCaseProvider.get());
    }
}
