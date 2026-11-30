package com.disney.wdpro.mmdp.manage.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.repositories.nfc.MmdpNfcDisabledAlertEligibilityRepository;
import com.disney.wdpro.mmdp.domain.repository.MmdpDeviceNfcCharacteristics;
import com.disney.wdpro.mmdp.domain.usecase.MmdpGetNfcStateUseCase;
import com.disney.wdpro.mmdp.nfc.ui.MmdpBaseNfcDisabledDialogAnalyticsHelper;
import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogAnalyticsHelper;
import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialogViewModel;
import com.disney.wdpro.mmdp.partyselection.MmdpPartySelectionFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/di/MmdpManagePassesNfcDisabledDialogModule;", "", "<init>", "()V", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogAnalyticsHelper;", "provideNfcAnalyticsHelper$mmdp_lib_release", "(Lcom/disney/wdpro/analytics/k;)Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogAnalyticsHelper;", "provideNfcAnalyticsHelper", "Lcom/disney/wdpro/mmdp/domain/repository/MmdpDeviceNfcCharacteristics;", "deviceNfcCharacteristics", "Lcom/disney/wdpro/mmdp/domain/usecase/MmdpGetNfcStateUseCase;", "provideGetNfcStateUseCase$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/domain/repository/MmdpDeviceNfcCharacteristics;)Lcom/disney/wdpro/mmdp/domain/usecase/MmdpGetNfcStateUseCase;", "provideGetNfcStateUseCase", "nfcDialogAnalyticsHelper", "getNfcStateUseCase", "Lcom/disney/wdpro/mmdp/data/repositories/nfc/MmdpNfcDisabledAlertEligibilityRepository;", "nfcDisabledAlertEligibilityRepository", "Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogViewModel;", "provideNfcDisabledDialogViewModel$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogAnalyticsHelper;Lcom/disney/wdpro/mmdp/domain/usecase/MmdpGetNfcStateUseCase;Lcom/disney/wdpro/mmdp/data/repositories/nfc/MmdpNfcDisabledAlertEligibilityRepository;)Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogViewModel;", "provideNfcDisabledDialogViewModel", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpManagePassesNfcDisabledDialogModule {

    @NotNull
    public static final String NFC_OFF_DIALOG_PATH_SUFFIX = "nfcoff";

    @NotNull
    public final MmdpGetNfcStateUseCase provideGetNfcStateUseCase$mmdp_lib_release(@NotNull MmdpDeviceNfcCharacteristics deviceNfcCharacteristics) {
        Intrinsics.checkNotNullParameter(deviceNfcCharacteristics, "deviceNfcCharacteristics");
        return new MmdpGetNfcStateUseCase(deviceNfcCharacteristics);
    }

    @NotNull
    public final MmdpNfcDisabledDialogAnalyticsHelper provideNfcAnalyticsHelper$mmdp_lib_release(@NotNull k analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        String simpleName = MmdpPartySelectionFragment.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return new MmdpBaseNfcDisabledDialogAnalyticsHelper(analyticsHelper, simpleName, "tools/digitalpass/guestpasses/nfcoff");
    }

    @NotNull
    public final MmdpNfcDisabledDialogViewModel provideNfcDisabledDialogViewModel$mmdp_lib_release(@NotNull MmdpNfcDisabledDialogAnalyticsHelper nfcDialogAnalyticsHelper, @NotNull MmdpGetNfcStateUseCase getNfcStateUseCase, @NotNull MmdpNfcDisabledAlertEligibilityRepository nfcDisabledAlertEligibilityRepository) {
        Intrinsics.checkNotNullParameter(nfcDialogAnalyticsHelper, "nfcDialogAnalyticsHelper");
        Intrinsics.checkNotNullParameter(getNfcStateUseCase, "getNfcStateUseCase");
        Intrinsics.checkNotNullParameter(nfcDisabledAlertEligibilityRepository, "nfcDisabledAlertEligibilityRepository");
        return new MmdpNfcDisabledDialogViewModel(getNfcStateUseCase, nfcDialogAnalyticsHelper, nfcDisabledAlertEligibilityRepository);
    }
}
