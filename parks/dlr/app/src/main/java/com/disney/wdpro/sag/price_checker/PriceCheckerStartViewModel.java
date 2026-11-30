package com.disney.wdpro.sag.price_checker;

import androidx.compose.ui.graphics.i0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.PeptasiaIconsKt;
import com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics;
import com.disney.wdpro.sag.common.ext.FacilityExtensionsKt;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.find_merchandise.hybrid.FindMerchHybridPlugin;
import com.disney.wdpro.sag.price_checker.analytics.PriceCheckerAnalyticsHelper;
import com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClient;
import com.disney.wdpro.sag.price_checker.data.api.model.PriceCheckerSettings;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.sag.util.ScanAndGoUtilsKt;
import com.disney.wdpro.service.model.ProfileEnvironment;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.w;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002;<B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u0017J\r\u0010\u001d\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u0017J\r\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u0017J\r\u0010\u001f\u001a\u00020\u0013¢\u0006\u0004\b\u001f\u0010\u0017J\r\u0010 \u001a\u00020\u0013¢\u0006\u0004\b \u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010%R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010&R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020(0+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001a\u00102\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00105\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u000201078F¢\u0006\u0006\u001a\u0004\b8\u00109¨\u0006="}, d2 = {"Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClient;", "priceCheckerApiClient", "Lyp/b;", "dispatcherProvider", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "copyProvider", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "profileEnvironment", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;", "priceCheckerSession", "Lcom/disney/wdpro/sag/price_checker/analytics/PriceCheckerAnalyticsHelper;", "priceCheckerAnalyticsHelper", "<init>", "(Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClient;Lyp/b;Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;Lcom/disney/wdpro/service/model/ProfileEnvironment;Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;Lcom/disney/wdpro/sag/price_checker/analytics/PriceCheckerAnalyticsHelper;)V", "", "priceCheckerFeatureToggleEnabled", "cameraPermissionEnabled", "", "startPriceCheckerFlow", "(ZZ)V", "showDisabledFeatureScreen", "()V", "requireCameraPermission", "isCameraPermissionGranted", "validatePriceCheckerSettings", "(Z)V", "navigateToScanner", "navigateToManualEnterCode", FindMerchHybridPlugin.KEY_NAME_DISMISS_BUTTON, "close", "showShowDialogOpenSettings", "Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClient;", "Lyp/b;", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "Lcom/disney/wdpro/service/model/ProfileEnvironment;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;", "Lcom/disney/wdpro/sag/price_checker/analytics/PriceCheckerAnalyticsHelper;", "Lzm0/d0;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartState;", "_priceCheckerStartScreenState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "priceCheckerStartScreenState", "Lkotlinx/coroutines/flow/StateFlow;", "getPriceCheckerStartScreenState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent;", "priceCheckerStartEventMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings;", "settings", "Lcom/disney/wdpro/sag/price_checker/data/api/model/PriceCheckerSettings;", "Landroidx/lifecycle/m0;", "getPriceCheckerStartEvents", "()Landroidx/lifecycle/m0;", "priceCheckerStartEvents", "PriceCheckerStartState", "PriceCheckerStartEvent", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPriceCheckerStartViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PriceCheckerStartViewModel.kt\ncom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,233:1\n230#2,5:234\n*S KotlinDebug\n*F\n+ 1 PriceCheckerStartViewModel.kt\ncom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel\n*L\n126#1:234,5\n*E\n"})
public final class PriceCheckerStartViewModel extends r1 {
    public static final int $stable = 8;

    @NotNull
    private final d0<PriceCheckerStartState> _priceCheckerStartScreenState;

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @NotNull
    private final yp.b dispatcherProvider;

    @NotNull
    private final PriceCheckerAnalyticsHelper priceCheckerAnalyticsHelper;

    @NotNull
    private final PriceCheckerApiClient priceCheckerApiClient;

    @NotNull
    private final PriceCheckerSession priceCheckerSession;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<PriceCheckerStartEvent> priceCheckerStartEventMutableLiveData;

    @NotNull
    private final StateFlow<PriceCheckerStartState> priceCheckerStartScreenState;

    @NotNull
    private final ProfileEnvironment profileEnvironment;

    @Nullable
    private PriceCheckerSettings settings;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent;", "", "<init>", "()V", "NavigateToScanner", "NavigateToManualEnterCode", "ErrorGettingSettings", "RequestCameraPermissions", MMCPriceCheckBaseAnalytics.ANALYTICS_ACTION_DISMISS, "ShowDialogOpenSettings", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent$Dismiss;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent$ErrorGettingSettings;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent$NavigateToManualEnterCode;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent$NavigateToScanner;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent$RequestCameraPermissions;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent$ShowDialogOpenSettings;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class PriceCheckerStartEvent {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent$Dismiss;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Dismiss extends PriceCheckerStartEvent {
            public static final int $stable = 0;

            @NotNull
            public static final Dismiss INSTANCE = new Dismiss();

            private Dismiss() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent$ErrorGettingSettings;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent;", "title", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ErrorGettingSettings extends PriceCheckerStartEvent {
            public static final int $stable = 0;

            @NotNull
            private final String message;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorGettingSettings(@NotNull String str, @NotNull String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "message");
                this.title = str;
                this.message = str2;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent$NavigateToManualEnterCode;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class NavigateToManualEnterCode extends PriceCheckerStartEvent {
            public static final int $stable = 0;

            @NotNull
            public static final NavigateToManualEnterCode INSTANCE = new NavigateToManualEnterCode();

            private NavigateToManualEnterCode() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent$NavigateToScanner;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent;", "cooldownMillis", "", "<init>", "(J)V", "getCooldownMillis", "()J", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class NavigateToScanner extends PriceCheckerStartEvent {
            public static final int $stable = 0;
            private final long cooldownMillis;

            public NavigateToScanner(long j) {
                super(null);
                this.cooldownMillis = j;
            }

            public final long getCooldownMillis() {
                return this.cooldownMillis;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent$RequestCameraPermissions;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent;", "<init>", "()V", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class RequestCameraPermissions extends PriceCheckerStartEvent {
            public static final int $stable = 0;

            @NotNull
            public static final RequestCameraPermissions INSTANCE = new RequestCameraPermissions();

            private RequestCameraPermissions() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent$ShowDialogOpenSettings;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartEvent;", "title", "", "message", "dismissCTA", "settingsCTA", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getDismissCTA", "getSettingsCTA", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ShowDialogOpenSettings extends PriceCheckerStartEvent {
            public static final int $stable = 0;

            @NotNull
            private final String dismissCTA;

            @NotNull
            private final String message;

            @NotNull
            private final String settingsCTA;

            @NotNull
            private final String title;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShowDialogOpenSettings(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "title");
                Intrinsics.checkNotNullParameter(str2, "message");
                Intrinsics.checkNotNullParameter(str3, "dismissCTA");
                Intrinsics.checkNotNullParameter(str4, "settingsCTA");
                this.title = str;
                this.message = str2;
                this.dismissCTA = str3;
                this.settingsCTA = str4;
            }

            @NotNull
            public final String getDismissCTA() {
                return this.dismissCTA;
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final String getSettingsCTA() {
                return this.settingsCTA;
            }

            @NotNull
            public final String getTitle() {
                return this.title;
            }
        }

        public /* synthetic */ PriceCheckerStartEvent(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PriceCheckerStartEvent() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.price_checker.PriceCheckerStartViewModel$validatePriceCheckerSettings$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.price_checker.PriceCheckerStartViewModel$validatePriceCheckerSettings$1", f = "PriceCheckerStartViewModel.kt", i = {0, 0, 0}, l = {67}, m = "invokeSuspend", n = {"$this$launch", "it", "$i$a$-let-PriceCheckerStartViewModel$validatePriceCheckerSettings$1$2"}, s = {"L$0", "L$1", "I$0"}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    @SourceDebugExtension({"SMAP\nPriceCheckerStartViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PriceCheckerStartViewModel.kt\ncom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$validatePriceCheckerSettings$1\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,233:1\n230#2,5:234\n230#2,5:239\n*S KotlinDebug\n*F\n+ 1 PriceCheckerStartViewModel.kt\ncom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$validatePriceCheckerSettings$1\n*L\n59#1:234,5\n90#1:239,5\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isCameraPermissionGranted;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isCameraPermissionGranted = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = PriceCheckerStartViewModel.this.new AnonymousClass1(this.$isCameraPermissionGranted, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0091  */
        /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
        public final Object invokeSuspend(Object obj) {
            Object value;
            Facility facility;
            PriceCheckerStartViewModel priceCheckerStartViewModel;
            PriceCheckerStartViewModel priceCheckerStartViewModel2;
            PriceCheckerSettings priceCheckerSettings;
            PriceCheckerSettings priceCheckerSettings2;
            d0 d0Var;
            Object value2;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                d0 d0Var2 = PriceCheckerStartViewModel.this._priceCheckerStartScreenState;
                do {
                    value = d0Var2.getValue();
                } while (!d0Var2.b(value, PriceCheckerStartState.copy$default((PriceCheckerStartState) value, true, null, null, null, 14, null)));
                if (PriceCheckerStartViewModel.this.settings == null && (facility = PriceCheckerStartViewModel.this.priceCheckerSession.getFacility()) != null) {
                    PriceCheckerStartViewModel priceCheckerStartViewModel3 = PriceCheckerStartViewModel.this;
                    try {
                        PriceCheckerApiClient priceCheckerApiClient = priceCheckerStartViewModel3.priceCheckerApiClient;
                        String oneSourceId = FacilityExtensionsKt.getOneSourceId(facility);
                        this.L$0 = p0Var;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(facility);
                        this.L$2 = priceCheckerStartViewModel3;
                        this.L$3 = priceCheckerStartViewModel3;
                        this.I$0 = 0;
                        this.label = 1;
                        obj = priceCheckerApiClient.getPriceCheckerSettings(oneSourceId, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        priceCheckerStartViewModel2 = priceCheckerStartViewModel3;
                        priceCheckerStartViewModel = priceCheckerStartViewModel2;
                    } catch (Exception unused) {
                        priceCheckerStartViewModel = priceCheckerStartViewModel3;
                        priceCheckerSettings = null;
                        priceCheckerStartViewModel2 = priceCheckerStartViewModel;
                    }
                }
                priceCheckerSettings2 = PriceCheckerStartViewModel.this.settings;
                if (priceCheckerSettings2 != null) {
                    PriceCheckerStartViewModel priceCheckerStartViewModel4 = PriceCheckerStartViewModel.this;
                    boolean z = this.$isCameraPermissionGranted;
                    priceCheckerStartViewModel4.priceCheckerSession.setSettings(priceCheckerSettings2);
                    priceCheckerStartViewModel4.startPriceCheckerFlow(priceCheckerSettings2.isEnabled(), z);
                } else {
                    PriceCheckerStartViewModel priceCheckerStartViewModel5 = PriceCheckerStartViewModel.this;
                    priceCheckerStartViewModel5.priceCheckerStartEventMutableLiveData.postValue(new PriceCheckerStartEvent.ErrorGettingSettings(priceCheckerStartViewModel5.copyProvider.getPriceCheckerErrorGettingPriceTitle(), priceCheckerStartViewModel5.copyProvider.getPriceCheckerErrorGettingSettings()));
                }
                d0Var = PriceCheckerStartViewModel.this._priceCheckerStartScreenState;
                do {
                    value2 = d0Var.getValue();
                } while (!d0Var.b(value2, PriceCheckerStartState.copy$default((PriceCheckerStartState) value2, false, null, null, null, 14, null)));
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            priceCheckerStartViewModel2 = (PriceCheckerStartViewModel) this.L$3;
            priceCheckerStartViewModel = (PriceCheckerStartViewModel) this.L$2;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception unused2) {
                priceCheckerSettings = null;
                priceCheckerStartViewModel2 = priceCheckerStartViewModel;
            }
            priceCheckerSettings = (PriceCheckerSettings) obj;
            priceCheckerStartViewModel2.settings = priceCheckerSettings;
            priceCheckerSettings2 = PriceCheckerStartViewModel.this.settings;
            if (priceCheckerSettings2 != null) {
                PriceCheckerStartViewModel priceCheckerStartViewModel6 = PriceCheckerStartViewModel.this;
                boolean z2 = this.$isCameraPermissionGranted;
                priceCheckerStartViewModel6.priceCheckerSession.setSettings(priceCheckerSettings2);
                priceCheckerStartViewModel6.startPriceCheckerFlow(priceCheckerSettings2.isEnabled(), z2);
            } else {
                PriceCheckerStartViewModel priceCheckerStartViewModel7 = PriceCheckerStartViewModel.this;
                priceCheckerStartViewModel7.priceCheckerStartEventMutableLiveData.postValue(new PriceCheckerStartEvent.ErrorGettingSettings(priceCheckerStartViewModel7.copyProvider.getPriceCheckerErrorGettingPriceTitle(), priceCheckerStartViewModel7.copyProvider.getPriceCheckerErrorGettingSettings()));
            }
            d0Var = PriceCheckerStartViewModel.this._priceCheckerStartScreenState;
            do {
                value2 = d0Var.getValue();
            } while (!d0Var.b(value2, PriceCheckerStartState.copy$default((PriceCheckerStartState) value2, false, null, null, null, 14, null)));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public PriceCheckerStartViewModel(@NotNull PriceCheckerApiClient priceCheckerApiClient, @NotNull yp.b bVar, @NotNull ScanAndGoCopyProvider scanAndGoCopyProvider, @NotNull ProfileEnvironment profileEnvironment, @NotNull PriceCheckerSession priceCheckerSession, @NotNull PriceCheckerAnalyticsHelper priceCheckerAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(priceCheckerApiClient, "priceCheckerApiClient");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(profileEnvironment, "profileEnvironment");
        Intrinsics.checkNotNullParameter(priceCheckerSession, "priceCheckerSession");
        Intrinsics.checkNotNullParameter(priceCheckerAnalyticsHelper, "priceCheckerAnalyticsHelper");
        this.priceCheckerApiClient = priceCheckerApiClient;
        this.dispatcherProvider = bVar;
        this.copyProvider = scanAndGoCopyProvider;
        this.profileEnvironment = profileEnvironment;
        this.priceCheckerSession = priceCheckerSession;
        this.priceCheckerAnalyticsHelper = priceCheckerAnalyticsHelper;
        d0<PriceCheckerStartState> d0VarA = s0.a(new PriceCheckerStartState(false, null, scanAndGoCopyProvider.getPriceCheckerFeatureDisabledScreenHeader(), null, 11, null));
        this._priceCheckerStartScreenState = d0VarA;
        this.priceCheckerStartScreenState = k.c(d0VarA);
        this.priceCheckerStartEventMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    private final void requireCameraPermission() {
        this.priceCheckerStartEventMutableLiveData.postValue(PriceCheckerStartEvent.RequestCameraPermissions.INSTANCE);
    }

    private final void showDisabledFeatureScreen() {
        Object value;
        String priceCheckerFeatureDisabledScreenTitle = this.copyProvider.getPriceCheckerFeatureDisabledScreenTitle();
        String priceCheckerFeatureDisabledScreenCopy = this.copyProvider.getPriceCheckerFeatureDisabledScreenCopy();
        Facility facility = this.priceCheckerSession.getFacility();
        if (facility != null) {
            PriceCheckerAnalyticsHelper priceCheckerAnalyticsHelper = this.priceCheckerAnalyticsHelper;
            String id = facility.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            String name = facility.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            priceCheckerAnalyticsHelper.trackStateErrorPriceCheckUnavailable(id, name, priceCheckerFeatureDisabledScreenTitle, priceCheckerFeatureDisabledScreenCopy);
            String id2 = facility.getId();
            Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
            String name2 = facility.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            priceCheckerAnalyticsHelper.trackActionErrorPriceCheckUnavailable(id2, name2, priceCheckerFeatureDisabledScreenTitle, priceCheckerFeatureDisabledScreenCopy);
        }
        d0<PriceCheckerStartState> d0Var = this._priceCheckerStartScreenState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, PriceCheckerStartState.copy$default((PriceCheckerStartState) value, false, new rp.e(y.n(PeptasiaIconsKt.WARNING_ICON, PeptasiaIconsKt.DEFAULT_ICON), xp.a.o(), w.i(30), i0.b.k(), priceCheckerFeatureDisabledScreenTitle, 0L, w.i(20), priceCheckerFeatureDisabledScreenCopy, xp.a.C(), w.i(16), this.copyProvider.getPriceCheckerFeatureDisabledScreenCta(), true, new Function0() { // from class: com.disney.wdpro.sag.price_checker.h
            public final Object invoke() {
                return PriceCheckerStartViewModel.showDisabledFeatureScreen$lambda$1$0(this.a);
            }
        }, 32, (DefaultConstructorMarker) null), this.copyProvider.getPriceCheckerFeatureDisabledScreenHeader(), new Function0() { // from class: com.disney.wdpro.sag.price_checker.i
            public final Object invoke() {
                return PriceCheckerStartViewModel.showDisabledFeatureScreen$lambda$1$1(this.a);
            }
        }, 1, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDisabledFeatureScreen$lambda$1$0(PriceCheckerStartViewModel priceCheckerStartViewModel) {
        priceCheckerStartViewModel.close();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDisabledFeatureScreen$lambda$1$1(PriceCheckerStartViewModel priceCheckerStartViewModel) {
        priceCheckerStartViewModel.dismiss();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startPriceCheckerFlow(boolean priceCheckerFeatureToggleEnabled, boolean cameraPermissionEnabled) {
        if (!priceCheckerFeatureToggleEnabled) {
            showDisabledFeatureScreen();
        } else if (cameraPermissionEnabled) {
            navigateToScanner();
        } else {
            requireCameraPermission();
        }
    }

    public final void close() {
        Facility facility = this.priceCheckerSession.getFacility();
        if (facility != null) {
            PriceCheckerAnalyticsHelper priceCheckerAnalyticsHelper = this.priceCheckerAnalyticsHelper;
            String id = facility.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            String name = facility.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            priceCheckerAnalyticsHelper.trackActionClosePriceCheckUnavailable(id, name);
        }
        this.priceCheckerStartEventMutableLiveData.postValue(PriceCheckerStartEvent.Dismiss.INSTANCE);
    }

    public final void dismiss() {
        Facility facility = this.priceCheckerSession.getFacility();
        if (facility != null) {
            PriceCheckerAnalyticsHelper priceCheckerAnalyticsHelper = this.priceCheckerAnalyticsHelper;
            String id = facility.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            String name = facility.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            priceCheckerAnalyticsHelper.trackActionDismissPriceCheckUnavailable(id, name);
        }
        this.priceCheckerStartEventMutableLiveData.postValue(PriceCheckerStartEvent.Dismiss.INSTANCE);
    }

    @NotNull
    public final m0<PriceCheckerStartEvent> getPriceCheckerStartEvents() {
        return this.priceCheckerStartEventMutableLiveData;
    }

    @NotNull
    public final StateFlow<PriceCheckerStartState> getPriceCheckerStartScreenState() {
        return this.priceCheckerStartScreenState;
    }

    public final void navigateToManualEnterCode() {
        this.priceCheckerStartEventMutableLiveData.postValue(PriceCheckerStartEvent.NavigateToManualEnterCode.INSTANCE);
    }

    public final void navigateToScanner() {
        PriceCheckerSettings priceCheckerSettings = this.settings;
        if (priceCheckerSettings != null) {
            this.priceCheckerStartEventMutableLiveData.postValue(new PriceCheckerStartEvent.NavigateToScanner(priceCheckerSettings.getScannerCoolDownInMillis()));
        }
    }

    public final void showShowDialogOpenSettings() {
        com.disney.wdpro.commons.livedata.b<PriceCheckerStartEvent> bVar = this.priceCheckerStartEventMutableLiveData;
        String priceCheckerDialogCameraSettingsTitle = this.copyProvider.getPriceCheckerDialogCameraSettingsTitle();
        ScanAndGoCopyProvider scanAndGoCopyProvider = this.copyProvider;
        String upperCase = ScanAndGoUtilsKt.getSiteOrEmpty(this.profileEnvironment).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        bVar.postValue(new PriceCheckerStartEvent.ShowDialogOpenSettings(priceCheckerDialogCameraSettingsTitle, scanAndGoCopyProvider.priceCheckerDialogCameraSettingsMessage(upperCase), this.copyProvider.getPriceCheckerDialogCameraSettingsDismissCTA(), this.copyProvider.getPriceCheckerDialogCameraSettingsSettingsCTA()));
    }

    public final void validatePriceCheckerSettings(boolean isCameraPermissionGranted) {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (r0) null, new AnonymousClass1(isCameraPermissionGranted, null), 2, (Object) null);
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JB\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0012R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010$\u001a\u0004\b%\u0010\u0014¨\u0006&"}, d2 = {"Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartState;", "", "", "loading", "Lrp/e;", "errorScreenModel", "", "headerTitle", "Lkotlin/Function0;", "", "onCloseToolbar", "<init>", "(ZLrp/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "component1", "()Z", "component2", "()Lrp/e;", "component3", "()Ljava/lang/String;", "component4", "()Lkotlin/jvm/functions/Function0;", "copy", "(ZLrp/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartViewModel$PriceCheckerStartState;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getLoading", "Lrp/e;", "getErrorScreenModel", "Ljava/lang/String;", "getHeaderTitle", "Lkotlin/jvm/functions/Function0;", "getOnCloseToolbar", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* data */ class PriceCheckerStartState {
        public static final int $stable = rp.e.$stable;

        @Nullable
        private final rp.e errorScreenModel;

        @NotNull
        private final String headerTitle;
        private final boolean loading;

        @Nullable
        private final Function0<Unit> onCloseToolbar;

        public PriceCheckerStartState(boolean z, @Nullable rp.e eVar, @NotNull String str, @Nullable Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(str, "headerTitle");
            this.loading = z;
            this.errorScreenModel = eVar;
            this.headerTitle = str;
            this.onCloseToolbar = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PriceCheckerStartState copy$default(PriceCheckerStartState priceCheckerStartState, boolean z, rp.e eVar, String str, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                z = priceCheckerStartState.loading;
            }
            if ((i & 2) != 0) {
                eVar = priceCheckerStartState.errorScreenModel;
            }
            if ((i & 4) != 0) {
                str = priceCheckerStartState.headerTitle;
            }
            if ((i & 8) != 0) {
                function0 = priceCheckerStartState.onCloseToolbar;
            }
            return priceCheckerStartState.copy(z, eVar, str, function0);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getLoading() {
            return this.loading;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final rp.e getErrorScreenModel() {
            return this.errorScreenModel;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHeaderTitle() {
            return this.headerTitle;
        }

        @Nullable
        public final Function0<Unit> component4() {
            return this.onCloseToolbar;
        }

        @NotNull
        public final PriceCheckerStartState copy(boolean loading, @Nullable rp.e errorScreenModel, @NotNull String headerTitle, @Nullable Function0<Unit> onCloseToolbar) {
            Intrinsics.checkNotNullParameter(headerTitle, "headerTitle");
            return new PriceCheckerStartState(loading, errorScreenModel, headerTitle, onCloseToolbar);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceCheckerStartState)) {
                return false;
            }
            PriceCheckerStartState priceCheckerStartState = (PriceCheckerStartState) other;
            return this.loading == priceCheckerStartState.loading && Intrinsics.areEqual(this.errorScreenModel, priceCheckerStartState.errorScreenModel) && Intrinsics.areEqual(this.headerTitle, priceCheckerStartState.headerTitle) && Intrinsics.areEqual(this.onCloseToolbar, priceCheckerStartState.onCloseToolbar);
        }

        @Nullable
        public final rp.e getErrorScreenModel() {
            return this.errorScreenModel;
        }

        @NotNull
        public final String getHeaderTitle() {
            return this.headerTitle;
        }

        public final boolean getLoading() {
            return this.loading;
        }

        @Nullable
        public final Function0<Unit> getOnCloseToolbar() {
            return this.onCloseToolbar;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.loading) * 31;
            rp.e eVar = this.errorScreenModel;
            int iHashCode2 = (((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31) + this.headerTitle.hashCode()) * 31;
            Function0<Unit> function0 = this.onCloseToolbar;
            return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PriceCheckerStartState(loading=" + this.loading + ", errorScreenModel=" + this.errorScreenModel + ", headerTitle=" + this.headerTitle + ", onCloseToolbar=" + this.onCloseToolbar + ")";
        }

        public /* synthetic */ PriceCheckerStartState(boolean z, rp.e eVar, String str, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z, (i & 2) != 0 ? null : eVar, str, (i & 8) != 0 ? null : function0);
        }
    }
}
