package com.disney.wdpro.mmdp.landing.ui;

import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.mmdp.common.adapter.MmdpCtaDA;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.navigation.MmdpNavigationEventListener;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import com.disney.wdpro.mmdp.data.dynamic_data.MmdpDynamicData;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDocument;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import com.disney.wdpro.mmdp.data.model.content.MmdpAccessibilityText;
import com.disney.wdpro.mmdp.data.repositories.content.landing.MmdpLandingContentRepository;
import com.disney.wdpro.mmdp.data.repositories.content.landing.MmdpLandingScreenContent;
import com.disney.wdpro.mmdp.data.use_case.configuration.MmdpIsDigitalPassEnabledForAppVersionUseCase;
import com.disney.wdpro.mmdp.domain.MmdpNfcState;
import com.disney.wdpro.mmdp.domain.usecase.MmdpGetNfcStateUseCase;
import com.disney.wdpro.mmdp.errors.DigitalPassContentValidationException;
import com.disney.wdpro.mmdp.errors.DigitalPassDisabledException;
import com.disney.wdpro.mmdp.errors.DigitalPassNoContentException;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.landing.LandingNavigator;
import com.disney.wdpro.mmdp.landing.adapter.MmdpLandingViewTypeFactory;
import com.disney.wdpro.mmdp.landing.analytics.MmdpLandingAnalyticsHelper;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0002OPB[\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0010\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0019H\u0002¢\u0006\u0004\b%\u0010$J\u0015\u0010(\u001a\u00020\u00192\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0019¢\u0006\u0004\b*\u0010$J\u0015\u0010-\u001a\u00020\u00192\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00103R\u001e\u0010\u000f\u001a\f\u0012\u0004\u0012\u00020\r0\fj\u0002`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00104R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00105R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00106R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00107R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u001c088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R \u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0;088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010:R\"\u0010>\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010)R\u0018\u0010C\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR \u0010G\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\u00190E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0017\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001c0I8F¢\u0006\u0006\u001a\u0004\bJ\u0010KR\u001d\u0010N\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0;0I8F¢\u0006\u0006\u001a\u0004\bM\u0010K¨\u0006Q"}, d2 = {"Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingContentRepository;", "landingContentRepository", "Lcom/disney/wdpro/mmdp/landing/LandingNavigator;", "navigateActions", "Lcom/disney/wdpro/mmdp/landing/adapter/MmdpLandingViewTypeFactory;", "landingViewTypeFactory", "Lcom/disney/wdpro/mmdp/landing/analytics/MmdpLandingAnalyticsHelper;", "analyticsHelper", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "navigationHelper", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDocument;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpCMSDynamicData;", "cmsDynamicData", "Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsDigitalPassEnabledForAppVersionUseCase;", "getDigitalPassEnabledForAppVersion", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/mmdp/domain/usecase/MmdpGetNfcStateUseCase;", "getNfcState", "<init>", "(Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingContentRepository;Lcom/disney/wdpro/mmdp/landing/LandingNavigator;Lcom/disney/wdpro/mmdp/landing/adapter/MmdpLandingViewTypeFactory;Lcom/disney/wdpro/mmdp/landing/analytics/MmdpLandingAnalyticsHelper;Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsDigitalPassEnabledForAppVersionUseCase;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/mmdp/domain/usecase/MmdpGetNfcStateUseCase;)V", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "checkPreconditions", "()Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$UiState;", "loadLandingContent", "()Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$UiState;", "Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingScreenContent;", "content", "checkNfcState", "(Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingScreenContent;)V", "onSetupButtonClicked", "()V", "trackAnalyticsScreenLoadState", "", "runFlowGatingValidations", "startFlow", "(Z)V", "onNoNfcDismissed", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;", "event", "onBackNavigationEvent", "(Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;)V", "Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingContentRepository;", "Lcom/disney/wdpro/mmdp/landing/LandingNavigator;", "Lcom/disney/wdpro/mmdp/landing/adapter/MmdpLandingViewTypeFactory;", "Lcom/disney/wdpro/mmdp/landing/analytics/MmdpLandingAnalyticsHelper;", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "Lcom/disney/wdpro/mmdp/data/dynamic_data/MmdpDynamicData;", "Lcom/disney/wdpro/mmdp/data/use_case/configuration/MmdpIsDigitalPassEnabledForAppVersionUseCase;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/mmdp/domain/usecase/MmdpGetNfcStateUseCase;", "Landroidx/lifecycle/r0;", "_uiState", "Landroidx/lifecycle/r0;", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$NfcNotSupportedDialog;", "_nfcNotSupportedEvent", "startedAsStackFlow", "Z", "getStartedAsStackFlow", "()Z", "setStartedAsStackFlow", "screenContent", "Lcom/disney/wdpro/mmdp/data/repositories/content/landing/MmdpLandingScreenContent;", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "bannerActionDismiss", "Lkotlin/jvm/functions/Function1;", "Landroidx/lifecycle/m0;", "getUiState", "()Landroidx/lifecycle/m0;", "uiState", "getNfcNotSupportedEvent", "nfcNotSupportedEvent", "UiState", "NfcNotSupportedDialog", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class MmdpLandingViewModel extends r1 {

    @NotNull
    private final r0<MAConsumeOnceEvent<NfcNotSupportedDialog>> _nfcNotSupportedEvent;

    @NotNull
    private final r0<UiState> _uiState;

    @NotNull
    private final MmdpLandingAnalyticsHelper analyticsHelper;

    @NotNull
    private final Function1<BannerAction, Unit> bannerActionDismiss;

    @NotNull
    private final MmdpDynamicData<MmdpCMSDocument> cmsDynamicData;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final MmdpIsDigitalPassEnabledForAppVersionUseCase getDigitalPassEnabledForAppVersion;

    @NotNull
    private final MmdpGetNfcStateUseCase getNfcState;

    @NotNull
    private final MmdpLandingContentRepository landingContentRepository;

    @NotNull
    private final MmdpLandingViewTypeFactory landingViewTypeFactory;

    @NotNull
    private final LandingNavigator navigateActions;

    @NotNull
    private final ScreenNavigationHelper navigationHelper;

    @Nullable
    private MmdpLandingScreenContent screenContent;
    private boolean startedAsStackFlow;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$NfcNotSupportedDialog;", "", "message", "", "closeCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getCloseCta", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "hashCode", "", "toString", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NfcNotSupportedDialog {

        @NotNull
        private final String closeCta;

        @NotNull
        private final String message;

        public NfcNotSupportedDialog(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "message");
            Intrinsics.checkNotNullParameter(str2, "closeCta");
            this.message = str;
            this.closeCta = str2;
        }

        public static /* synthetic */ NfcNotSupportedDialog copy$default(NfcNotSupportedDialog nfcNotSupportedDialog, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = nfcNotSupportedDialog.message;
            }
            if ((i & 2) != 0) {
                str2 = nfcNotSupportedDialog.closeCta;
            }
            return nfcNotSupportedDialog.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCloseCta() {
            return this.closeCta;
        }

        @NotNull
        public final NfcNotSupportedDialog copy(@NotNull String message, @NotNull String closeCta) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(closeCta, "closeCta");
            return new NfcNotSupportedDialog(message, closeCta);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NfcNotSupportedDialog)) {
                return false;
            }
            NfcNotSupportedDialog nfcNotSupportedDialog = (NfcNotSupportedDialog) other;
            return Intrinsics.areEqual(this.message, nfcNotSupportedDialog.message) && Intrinsics.areEqual(this.closeCta, nfcNotSupportedDialog.closeCta);
        }

        @NotNull
        public final String getCloseCta() {
            return this.closeCta;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            return (this.message.hashCode() * 31) + this.closeCta.hashCode();
        }

        @NotNull
        public String toString() {
            return "NfcNotSupportedDialog(message=" + this.message + ", closeCta=" + this.closeCta + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$UiState;", "", "<init>", "()V", "ScreenInfoRetrieved", "ErrorRetrievingCMS", "DigitalPassDisabled", "Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$UiState$DigitalPassDisabled;", "Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$UiState$ErrorRetrievingCMS;", "Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$UiState$ScreenInfoRetrieved;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static abstract class UiState {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$UiState$DigitalPassDisabled;", "Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$UiState;", "<init>", "()V", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final class DigitalPassDisabled extends UiState {

            @NotNull
            public static final DigitalPassDisabled INSTANCE = new DigitalPassDisabled();

            private DigitalPassDisabled() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$UiState$ErrorRetrievingCMS;", "Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$UiState;", "errorType", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "dismissListener", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/support/banner/BannerAction;", "", "<init>", "(Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;Lkotlin/jvm/functions/Function1;)V", "getErrorType", "()Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "getDismissListener", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ErrorRetrievingCMS extends UiState {

            @NotNull
            private final Function1<BannerAction, Unit> dismissListener;

            @NotNull
            private final MmdpUiErrors errorType;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorRetrievingCMS(@NotNull MmdpUiErrors mmdpUiErrors, @NotNull Function1<? super BannerAction, Unit> function1) {
                super(null);
                Intrinsics.checkNotNullParameter(mmdpUiErrors, "errorType");
                Intrinsics.checkNotNullParameter(function1, "dismissListener");
                this.errorType = mmdpUiErrors;
                this.dismissListener = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ErrorRetrievingCMS copy$default(ErrorRetrievingCMS errorRetrievingCMS, MmdpUiErrors mmdpUiErrors, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    mmdpUiErrors = errorRetrievingCMS.errorType;
                }
                if ((i & 2) != 0) {
                    function1 = errorRetrievingCMS.dismissListener;
                }
                return errorRetrievingCMS.copy(mmdpUiErrors, function1);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MmdpUiErrors getErrorType() {
                return this.errorType;
            }

            @NotNull
            public final Function1<BannerAction, Unit> component2() {
                return this.dismissListener;
            }

            @NotNull
            public final ErrorRetrievingCMS copy(@NotNull MmdpUiErrors errorType, @NotNull Function1<? super BannerAction, Unit> dismissListener) {
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
                return new ErrorRetrievingCMS(errorType, dismissListener);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ErrorRetrievingCMS)) {
                    return false;
                }
                ErrorRetrievingCMS errorRetrievingCMS = (ErrorRetrievingCMS) other;
                return Intrinsics.areEqual(this.errorType, errorRetrievingCMS.errorType) && Intrinsics.areEqual(this.dismissListener, errorRetrievingCMS.dismissListener);
            }

            @NotNull
            public final Function1<BannerAction, Unit> getDismissListener() {
                return this.dismissListener;
            }

            @NotNull
            public final MmdpUiErrors getErrorType() {
                return this.errorType;
            }

            public int hashCode() {
                return (this.errorType.hashCode() * 31) + this.dismissListener.hashCode();
            }

            @NotNull
            public String toString() {
                return "ErrorRetrievingCMS(errorType=" + this.errorType + ", dismissListener=" + this.dismissListener + ")";
            }
        }

        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J>\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0010¨\u0006$"}, d2 = {"Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$UiState$ScreenInfoRetrieved;", "Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$UiState;", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "title", "subTitle", "setUpDigitalPassCta", "", "Lcom/disney/wdpro/commons/adapter/g;", "viewTypes", "<init>", "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Ljava/util/List;)V", "component1", "()Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "component2", "component3", "component4", "()Ljava/util/List;", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "(Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;Ljava/util/List;)Lcom/disney/wdpro/mmdp/landing/ui/MmdpLandingViewModel$UiState$ScreenInfoRetrieved;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/mmdp/data/model/content/MmdpAccessibilityText;", "getTitle", "getSubTitle", "getSetUpDigitalPassCta", "Ljava/util/List;", "getViewTypes", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class ScreenInfoRetrieved extends UiState {

            @NotNull
            private final MmdpAccessibilityText setUpDigitalPassCta;

            @NotNull
            private final MmdpAccessibilityText subTitle;

            @NotNull
            private final MmdpAccessibilityText title;

            @NotNull
            private final List<g> viewTypes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ScreenInfoRetrieved(@NotNull MmdpAccessibilityText mmdpAccessibilityText, @NotNull MmdpAccessibilityText mmdpAccessibilityText2, @NotNull MmdpAccessibilityText mmdpAccessibilityText3, @NotNull List<? extends g> list) {
                super(null);
                Intrinsics.checkNotNullParameter(mmdpAccessibilityText, "title");
                Intrinsics.checkNotNullParameter(mmdpAccessibilityText2, "subTitle");
                Intrinsics.checkNotNullParameter(mmdpAccessibilityText3, "setUpDigitalPassCta");
                Intrinsics.checkNotNullParameter(list, "viewTypes");
                this.title = mmdpAccessibilityText;
                this.subTitle = mmdpAccessibilityText2;
                this.setUpDigitalPassCta = mmdpAccessibilityText3;
                this.viewTypes = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ScreenInfoRetrieved copy$default(ScreenInfoRetrieved screenInfoRetrieved, MmdpAccessibilityText mmdpAccessibilityText, MmdpAccessibilityText mmdpAccessibilityText2, MmdpAccessibilityText mmdpAccessibilityText3, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    mmdpAccessibilityText = screenInfoRetrieved.title;
                }
                if ((i & 2) != 0) {
                    mmdpAccessibilityText2 = screenInfoRetrieved.subTitle;
                }
                if ((i & 4) != 0) {
                    mmdpAccessibilityText3 = screenInfoRetrieved.setUpDigitalPassCta;
                }
                if ((i & 8) != 0) {
                    list = screenInfoRetrieved.viewTypes;
                }
                return screenInfoRetrieved.copy(mmdpAccessibilityText, mmdpAccessibilityText2, mmdpAccessibilityText3, list);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final MmdpAccessibilityText getTitle() {
                return this.title;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final MmdpAccessibilityText getSubTitle() {
                return this.subTitle;
            }

            @NotNull
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final MmdpAccessibilityText getSetUpDigitalPassCta() {
                return this.setUpDigitalPassCta;
            }

            @NotNull
            public final List<g> component4() {
                return this.viewTypes;
            }

            @NotNull
            public final ScreenInfoRetrieved copy(@NotNull MmdpAccessibilityText title, @NotNull MmdpAccessibilityText subTitle, @NotNull MmdpAccessibilityText setUpDigitalPassCta, @NotNull List<? extends g> viewTypes) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(subTitle, "subTitle");
                Intrinsics.checkNotNullParameter(setUpDigitalPassCta, "setUpDigitalPassCta");
                Intrinsics.checkNotNullParameter(viewTypes, "viewTypes");
                return new ScreenInfoRetrieved(title, subTitle, setUpDigitalPassCta, viewTypes);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ScreenInfoRetrieved)) {
                    return false;
                }
                ScreenInfoRetrieved screenInfoRetrieved = (ScreenInfoRetrieved) other;
                return Intrinsics.areEqual(this.title, screenInfoRetrieved.title) && Intrinsics.areEqual(this.subTitle, screenInfoRetrieved.subTitle) && Intrinsics.areEqual(this.setUpDigitalPassCta, screenInfoRetrieved.setUpDigitalPassCta) && Intrinsics.areEqual(this.viewTypes, screenInfoRetrieved.viewTypes);
            }

            @NotNull
            public final MmdpAccessibilityText getSetUpDigitalPassCta() {
                return this.setUpDigitalPassCta;
            }

            @NotNull
            public final MmdpAccessibilityText getSubTitle() {
                return this.subTitle;
            }

            @NotNull
            public final MmdpAccessibilityText getTitle() {
                return this.title;
            }

            @NotNull
            public final List<g> getViewTypes() {
                return this.viewTypes;
            }

            public int hashCode() {
                return (((((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.setUpDigitalPassCta.hashCode()) * 31) + this.viewTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "ScreenInfoRetrieved(title=" + this.title + ", subTitle=" + this.subTitle + ", setUpDigitalPassCta=" + this.setUpDigitalPassCta + ", viewTypes=" + this.viewTypes + ")";
            }
        }

        public /* synthetic */ UiState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private UiState() {
        }
    }

    @Inject
    public MmdpLandingViewModel(@NotNull MmdpLandingContentRepository mmdpLandingContentRepository, @NotNull LandingNavigator landingNavigator, @NotNull MmdpLandingViewTypeFactory mmdpLandingViewTypeFactory, @NotNull MmdpLandingAnalyticsHelper mmdpLandingAnalyticsHelper, @NotNull ScreenNavigationHelper screenNavigationHelper, @NotNull MmdpDynamicData<MmdpCMSDocument> mmdpDynamicData, @NotNull MmdpIsDigitalPassEnabledForAppVersionUseCase mmdpIsDigitalPassEnabledForAppVersionUseCase, @NotNull o oVar, @NotNull MmdpGetNfcStateUseCase mmdpGetNfcStateUseCase) {
        Intrinsics.checkNotNullParameter(mmdpLandingContentRepository, "landingContentRepository");
        Intrinsics.checkNotNullParameter(landingNavigator, "navigateActions");
        Intrinsics.checkNotNullParameter(mmdpLandingViewTypeFactory, "landingViewTypeFactory");
        Intrinsics.checkNotNullParameter(mmdpLandingAnalyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "navigationHelper");
        Intrinsics.checkNotNullParameter(mmdpDynamicData, "cmsDynamicData");
        Intrinsics.checkNotNullParameter(mmdpIsDigitalPassEnabledForAppVersionUseCase, "getDigitalPassEnabledForAppVersion");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mmdpGetNfcStateUseCase, "getNfcState");
        this.landingContentRepository = mmdpLandingContentRepository;
        this.navigateActions = landingNavigator;
        this.landingViewTypeFactory = mmdpLandingViewTypeFactory;
        this.analyticsHelper = mmdpLandingAnalyticsHelper;
        this.navigationHelper = screenNavigationHelper;
        this.cmsDynamicData = mmdpDynamicData;
        this.getDigitalPassEnabledForAppVersion = mmdpIsDigitalPassEnabledForAppVersionUseCase;
        this.crashHelper = oVar;
        this.getNfcState = mmdpGetNfcStateUseCase;
        this._uiState = new r0<>();
        this._nfcNotSupportedEvent = new r0<>();
        this.bannerActionDismiss = new Function1() { // from class: com.disney.wdpro.mmdp.landing.ui.e
            public final Object invoke(Object obj) {
                return MmdpLandingViewModel.bannerActionDismiss$lambda$0(this.a, (BannerAction) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bannerActionDismiss$lambda$0(MmdpLandingViewModel mmdpLandingViewModel, BannerAction bannerAction) {
        Intrinsics.checkNotNullParameter(bannerAction, "it");
        if (bannerAction instanceof BannerAction.Dismiss) {
            mmdpLandingViewModel.navigationHelper.finishContainingActivity();
        }
        return Unit.INSTANCE;
    }

    private final void checkNfcState(MmdpLandingScreenContent content) {
        if (this.getNfcState.invoke() == MmdpNfcState.NOT_SUPPORTED && this._nfcNotSupportedEvent.getValue() == null) {
            this._nfcNotSupportedEvent.setValue(new MAConsumeOnceEvent(new NfcNotSupportedDialog(content.getNoNfcDialogContent().getMessage(), content.getNoNfcDialogContent().getCtaText())));
            this.analyticsHelper.trackNoNfcDialogState();
        }
    }

    private final Result<Unit> checkPreconditions() {
        MmdpDocumentValidation.ValidationResult validationResultIsValid;
        if (!this.getDigitalPassEnabledForAppVersion.invoke()) {
            return new Result.Failure(new DigitalPassDisabledException());
        }
        MmdpCMSDocument document = this.cmsDynamicData.getDocument();
        if (document == null || (validationResultIsValid = document.isValid()) == null) {
            return new Result.Failure(new DigitalPassNoContentException());
        }
        return validationResultIsValid instanceof MmdpDocumentValidation.ValidationResult.Failed ? new Result.Failure(new DigitalPassContentValidationException(((MmdpDocumentValidation.ValidationResult.Failed) validationResultIsValid).getMissingFields().toString())) : new Result.Success(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final UiState loadLandingContent() throws NoWhenBranchMatchedException {
        Result.Success screenContent = this.landingContentRepository.getScreenContent();
        if (!(screenContent instanceof Result.Success)) {
            if (screenContent instanceof Result.Failure) {
                return new UiState.ErrorRetrievingCMS(new MmdpUiErrors.General(false, 1, null), this.bannerActionDismiss);
            }
            throw new NoWhenBranchMatchedException();
        }
        Result.Success success = screenContent;
        this.screenContent = (MmdpLandingScreenContent) success.getData();
        trackAnalyticsScreenLoadState();
        return new UiState.ScreenInfoRetrieved(((MmdpLandingScreenContent) success.getData()).getTitle(), ((MmdpLandingScreenContent) success.getData()).getSubtitle(), ((MmdpLandingScreenContent) success.getData()).getCtaButton(), this.landingViewTypeFactory.getViewTypes$mmdp_lib_release((MmdpLandingScreenContent) success.getData(), new Function1() { // from class: com.disney.wdpro.mmdp.landing.ui.f
            public final Object invoke(Object obj) {
                return MmdpLandingViewModel.loadLandingContent$lambda$0(this.a, (MmdpCtaDA.Model) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadLandingContent$lambda$0(MmdpLandingViewModel mmdpLandingViewModel, MmdpCtaDA.Model model) {
        Intrinsics.checkNotNullParameter(model, "it");
        mmdpLandingViewModel.onSetupButtonClicked();
        return Unit.INSTANCE;
    }

    private final void onSetupButtonClicked() {
        this.analyticsHelper.trackActionContinueSetUpDigitalPass();
        if (this.startedAsStackFlow) {
            this.navigateActions.toPartySelectionScreenAsNext();
        } else {
            this.navigateActions.toPartySelectionScreenAsStack();
        }
    }

    private final void trackAnalyticsScreenLoadState() {
        this.analyticsHelper.trackStateLandingScreenLoad();
    }

    @NotNull
    public final m0<MAConsumeOnceEvent<NfcNotSupportedDialog>> getNfcNotSupportedEvent() {
        return this._nfcNotSupportedEvent;
    }

    public final boolean getStartedAsStackFlow() {
        return this.startedAsStackFlow;
    }

    @NotNull
    public final m0<UiState> getUiState() {
        return this._uiState;
    }

    public final void onBackNavigationEvent(@NotNull MmdpNavigationEventListener.NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.analyticsHelper.trackBackAction(event);
    }

    public final void onNoNfcDismissed() {
        this.analyticsHelper.trackDismissNoNfcDialog();
    }

    public final void setStartedAsStackFlow(boolean z) {
        this.startedAsStackFlow = z;
    }

    public final void startFlow(boolean runFlowGatingValidations) {
        UiState uiStateLoadLandingContent;
        r0<UiState> r0Var = this._uiState;
        if (runFlowGatingValidations) {
            Result.Failure failureCheckPreconditions = checkPreconditions();
            if (failureCheckPreconditions instanceof Result.Success) {
                uiStateLoadLandingContent = loadLandingContent();
            } else {
                if (!(failureCheckPreconditions instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Failure failure = failureCheckPreconditions;
                this.crashHelper.recordHandledException(failure.getException());
                uiStateLoadLandingContent = failure.getException() instanceof DigitalPassDisabledException ? UiState.DigitalPassDisabled.INSTANCE : new UiState.ErrorRetrievingCMS(new MmdpUiErrors.General(false, 1, null), this.bannerActionDismiss);
            }
        } else {
            uiStateLoadLandingContent = loadLandingContent();
        }
        r0Var.setValue(uiStateLoadLandingContent);
        MmdpLandingScreenContent mmdpLandingScreenContent = this.screenContent;
        if (mmdpLandingScreenContent != null) {
            checkNfcState(mmdpLandingScreenContent);
        }
    }
}
