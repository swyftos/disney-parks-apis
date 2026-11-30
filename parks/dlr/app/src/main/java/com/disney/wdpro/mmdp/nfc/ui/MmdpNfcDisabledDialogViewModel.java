package com.disney.wdpro.mmdp.nfc.ui;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpNfcDisabledDialogContent;
import com.disney.wdpro.mmdp.data.repositories.nfc.MmdpNfcDisabledAlertEligibilityRepository;
import com.disney.wdpro.mmdp.domain.MmdpNfcState;
import com.disney.wdpro.mmdp.domain.usecase.MmdpGetNfcStateUseCase;
import com.disney.wdpro.mmdp.nfc.model.MmdpNfcDisabledDialogConfig;
import com.disney.wdpro.mmdp.nfc.model.NfcDisabledDialogAction;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013R \u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001d\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogViewModel;", "", "Lcom/disney/wdpro/mmdp/domain/usecase/MmdpGetNfcStateUseCase;", "getNfcState", "Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/mmdp/data/repositories/nfc/MmdpNfcDisabledAlertEligibilityRepository;", "nfcDisabledAlertEligibility", "<init>", "(Lcom/disney/wdpro/mmdp/domain/usecase/MmdpGetNfcStateUseCase;Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogAnalyticsHelper;Lcom/disney/wdpro/mmdp/data/repositories/nfc/MmdpNfcDisabledAlertEligibilityRepository;)V", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpNfcDisabledDialogContent;", "dialogContent", "", "init", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpNfcDisabledDialogContent;)V", "checkNfcState", "()V", "Lcom/disney/wdpro/mmdp/domain/usecase/MmdpGetNfcStateUseCase;", "Lcom/disney/wdpro/mmdp/nfc/ui/MmdpNfcDisabledDialogAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/data/repositories/nfc/MmdpNfcDisabledAlertEligibilityRepository;", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/mmdp/nfc/model/MmdpNfcDisabledDialogConfig;", "_showNfcOffDialogLiveData", "Landroidx/lifecycle/r0;", "content", "Lcom/disney/wdpro/mmdp/nfc/model/MmdpNfcDisabledDialogConfig;", "Landroidx/lifecycle/m0;", "getShowNfcOffDialogLiveData", "()Landroidx/lifecycle/m0;", "showNfcOffDialogLiveData", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpNfcDisabledDialogViewModel {

    @NotNull
    private final r0<MAConsumeOnceEvent<MmdpNfcDisabledDialogConfig>> _showNfcOffDialogLiveData;

    @NotNull
    private final MmdpNfcDisabledDialogAnalyticsHelper analyticsHelper;
    private MmdpNfcDisabledDialogConfig content;

    @NotNull
    private final MmdpGetNfcStateUseCase getNfcState;

    @NotNull
    private final MmdpNfcDisabledAlertEligibilityRepository nfcDisabledAlertEligibility;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[NfcDisabledDialogAction.values().length];
            try {
                iArr[NfcDisabledDialogAction.SETTINGS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NfcDisabledDialogAction.CLOSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MmdpNfcDisabledDialogViewModel(@NotNull MmdpGetNfcStateUseCase mmdpGetNfcStateUseCase, @NotNull MmdpNfcDisabledDialogAnalyticsHelper mmdpNfcDisabledDialogAnalyticsHelper, @NotNull MmdpNfcDisabledAlertEligibilityRepository mmdpNfcDisabledAlertEligibilityRepository) {
        Intrinsics.checkNotNullParameter(mmdpGetNfcStateUseCase, "getNfcState");
        Intrinsics.checkNotNullParameter(mmdpNfcDisabledDialogAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(mmdpNfcDisabledAlertEligibilityRepository, "nfcDisabledAlertEligibility");
        this.getNfcState = mmdpGetNfcStateUseCase;
        this.analyticsHelper = mmdpNfcDisabledDialogAnalyticsHelper;
        this.nfcDisabledAlertEligibility = mmdpNfcDisabledAlertEligibilityRepository;
        this._showNfcOffDialogLiveData = new r0<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit init$lambda$0(MmdpNfcDisabledDialogViewModel mmdpNfcDisabledDialogViewModel, NfcDisabledDialogAction nfcDisabledDialogAction) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(nfcDisabledDialogAction, "action");
        int i = WhenMappings.$EnumSwitchMapping$0[nfcDisabledDialogAction.ordinal()];
        if (i == 1) {
            mmdpNfcDisabledDialogViewModel.analyticsHelper.trackNfcDialogSettingsAction();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            mmdpNfcDisabledDialogViewModel.analyticsHelper.trackNfcDialogCloseAction();
        }
        return Unit.INSTANCE;
    }

    public final void checkNfcState() {
        if (this.nfcDisabledAlertEligibility.getIsEligible() && this.getNfcState.invoke() == MmdpNfcState.DISABLED) {
            r0<MAConsumeOnceEvent<MmdpNfcDisabledDialogConfig>> r0Var = this._showNfcOffDialogLiveData;
            MmdpNfcDisabledDialogConfig mmdpNfcDisabledDialogConfig = this.content;
            if (mmdpNfcDisabledDialogConfig == null) {
                Intrinsics.throwUninitializedPropertyAccessException("content");
                mmdpNfcDisabledDialogConfig = null;
            }
            r0Var.setValue(new MAConsumeOnceEvent(mmdpNfcDisabledDialogConfig));
            this.analyticsHelper.trackNfcDialogState();
            this.nfcDisabledAlertEligibility.setNfcDialogEligibility(false);
        }
    }

    @NotNull
    public final m0<MAConsumeOnceEvent<MmdpNfcDisabledDialogConfig>> getShowNfcOffDialogLiveData() {
        return this._showNfcOffDialogLiveData;
    }

    public final void init(@NotNull MmdpNfcDisabledDialogContent dialogContent) {
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        this.content = new MmdpNfcDisabledDialogConfig(dialogContent.getTitle(), dialogContent.getMessage(), dialogContent.getSettingsCta(), dialogContent.getCloseCta(), new Function1() { // from class: com.disney.wdpro.mmdp.nfc.ui.a
            public final Object invoke(Object obj) {
                return MmdpNfcDisabledDialogViewModel.init$lambda$0(this.a, (NfcDisabledDialogAction) obj);
            }
        });
    }
}
