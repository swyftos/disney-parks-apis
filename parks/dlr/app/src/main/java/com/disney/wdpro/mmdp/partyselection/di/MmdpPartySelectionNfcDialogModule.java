package com.disney.wdpro.mmdp.partyselection.di;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.model.FlowType;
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
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0019\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/di/MmdpPartySelectionNfcDialogModule;", "", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "flowType", "<init>", "(Lcom/disney/wdpro/mmdp/common/model/FlowType;)V", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogAnalyticsHelper;", "provideNfcAnalyticsHelper$mmdp_lib_release", "(Lcom/disney/wdpro/analytics/k;)Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogAnalyticsHelper;", "provideNfcAnalyticsHelper", "Lcom/disney/wdpro/mmdp/domain/repository/MmdpDeviceNfcCharacteristics;", "deviceNfcCharacteristics", "Lcom/disney/wdpro/mmdp/domain/usecase/MmdpGetNfcStateUseCase;", "provideGetNfcStateUseCase$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/domain/repository/MmdpDeviceNfcCharacteristics;)Lcom/disney/wdpro/mmdp/domain/usecase/MmdpGetNfcStateUseCase;", "provideGetNfcStateUseCase", "nfcDialogAnalyticsHelper", "getNfcStateUseCase", "Lcom/disney/wdpro/mmdp/data/repositories/nfc/MmdpNfcDisabledAlertEligibilityRepository;", "nfcDisabledAlertEligibilityRepository", "Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogViewModel;", "provideNfcDisabledDialogViewModel$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogAnalyticsHelper;Lcom/disney/wdpro/mmdp/domain/usecase/MmdpGetNfcStateUseCase;Lcom/disney/wdpro/mmdp/data/repositories/nfc/MmdpNfcDisabledAlertEligibilityRepository;)Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogViewModel;", "provideNfcDisabledDialogViewModel", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpPartySelectionNfcDialogModule {

    @NotNull
    private static final String NFC_OFF_PAGE_SUFFIX = "nfcoff";

    @NotNull
    private final FlowType flowType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlowType.values().length];
            try {
                iArr[FlowType.ENROLLMENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MmdpPartySelectionNfcDialogModule(@NotNull FlowType flowType) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        this.flowType = flowType;
    }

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
        return new MmdpBaseNfcDisabledDialogAnalyticsHelper(analyticsHelper, simpleName, "tools/digitalpass/enrollment/selectguests/nfcoff");
    }

    @Nullable
    public final MmdpNfcDisabledDialogViewModel provideNfcDisabledDialogViewModel$mmdp_lib_release(@NotNull MmdpNfcDisabledDialogAnalyticsHelper nfcDialogAnalyticsHelper, @NotNull MmdpGetNfcStateUseCase getNfcStateUseCase, @NotNull MmdpNfcDisabledAlertEligibilityRepository nfcDisabledAlertEligibilityRepository) {
        Intrinsics.checkNotNullParameter(nfcDialogAnalyticsHelper, "nfcDialogAnalyticsHelper");
        Intrinsics.checkNotNullParameter(getNfcStateUseCase, "getNfcStateUseCase");
        Intrinsics.checkNotNullParameter(nfcDisabledAlertEligibilityRepository, "nfcDisabledAlertEligibilityRepository");
        if (WhenMappings.$EnumSwitchMapping$0[this.flowType.ordinal()] == 1) {
            return new MmdpNfcDisabledDialogViewModel(getNfcStateUseCase, nfcDialogAnalyticsHelper, nfcDisabledAlertEligibilityRepository);
        }
        return null;
    }
}
