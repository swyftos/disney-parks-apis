package com.disney.wdpro.eservices_ui.olci.domain.usecase;

import com.disney.wdpro.eservices_ui.commons.utils.CommonPreferencesUtils;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.olci.data.datasource.local.checkin.CheckInLocalDataSource;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\n\u001a\u00020\u000bH\u0086\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/usecase/ValidateLobbyCheckInUseCase;", "", "preferenceUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;", "dateTimeUtils", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "checkInLocalDataUseCase", "Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;", "<init>", "(Lcom/disney/wdpro/eservices_ui/commons/utils/CommonPreferencesUtils;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;Lcom/disney/wdpro/eservices_ui/olci/data/datasource/local/checkin/CheckInLocalDataSource;)V", "invoke", "", "removeQRTimeFromPreferences", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ValidateLobbyCheckInUseCase {
    public static final int $stable = 8;

    @NotNull
    private final CheckInLocalDataSource checkInLocalDataUseCase;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final CommonPreferencesUtils preferenceUtils;

    @Inject
    public ValidateLobbyCheckInUseCase(@NotNull CommonPreferencesUtils commonPreferencesUtils, @NotNull DateTimeUtils dateTimeUtils, @NotNull CheckInLocalDataSource checkInLocalDataSource) {
        Intrinsics.checkNotNullParameter(commonPreferencesUtils, "preferenceUtils");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(checkInLocalDataSource, "checkInLocalDataUseCase");
        this.preferenceUtils = commonPreferencesUtils;
        this.dateTimeUtils = dateTimeUtils;
        this.checkInLocalDataUseCase = checkInLocalDataSource;
    }

    private final void removeQRTimeFromPreferences() {
        this.preferenceUtils.removeQrTime();
    }

    public final void invoke() {
        long qrTime = this.preferenceUtils.getQrTime();
        if (qrTime != -1) {
            boolean zIsLobbyCheckInValid = this.dateTimeUtils.isLobbyCheckInValid(Long.valueOf(qrTime));
            if (!zIsLobbyCheckInValid) {
                removeQRTimeFromPreferences();
            }
            this.checkInLocalDataUseCase.setLobbyCheckIn(zIsLobbyCheckInValid);
        }
    }
}
