package com.disney.wdpro.eservices_ui.olci.domain.usecase;

import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public final class ValidateLobbyCheckInUseCase_Factory implements e<ValidateLobbyCheckInUseCase> {
    private final j<CheckInLocalDataSource> checkInLocalDataUseCaseProvider;
    private final j<DateTimeUtils> dateTimeUtilsProvider;
    private final j<CommonPreferencesUtils> preferenceUtilsProvider;

    private ValidateLobbyCheckInUseCase_Factory(j<CommonPreferencesUtils> jVar, j<DateTimeUtils> jVar2, j<CheckInLocalDataSource> jVar3) {
        this.preferenceUtilsProvider = jVar;
        this.dateTimeUtilsProvider = jVar2;
        this.checkInLocalDataUseCaseProvider = jVar3;
    }

    public static ValidateLobbyCheckInUseCase_Factory create(j<CommonPreferencesUtils> jVar, j<DateTimeUtils> jVar2, j<CheckInLocalDataSource> jVar3) {
        return new ValidateLobbyCheckInUseCase_Factory(jVar, jVar2, jVar3);
    }

    public static ValidateLobbyCheckInUseCase newInstance(CommonPreferencesUtils commonPreferencesUtils, DateTimeUtils dateTimeUtils, CheckInLocalDataSource checkInLocalDataSource) {
        return new ValidateLobbyCheckInUseCase(commonPreferencesUtils, dateTimeUtils, checkInLocalDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ValidateLobbyCheckInUseCase m245get() {
        return newInstance((CommonPreferencesUtils) this.preferenceUtilsProvider.get(), (DateTimeUtils) this.dateTimeUtilsProvider.get(), (CheckInLocalDataSource) this.checkInLocalDataUseCaseProvider.get());
    }
}
