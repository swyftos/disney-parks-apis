package com.disney.wdpro.sag.manual_enter_barcode;

import androidx.lifecycle.m0;
import androidx.lifecycle.s1;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.sag.ScanAndGoSession;
import com.disney.wdpro.sag.analytics.ScanAndGoAnalyticsHelper;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.analytics.MMCPriceCheckBaseAnalytics;
import com.disney.wdpro.sag.common.domain.usecase.GetItemBySkuUseCases;
import com.disney.wdpro.sag.common.ext.SessionExtKt;
import com.disney.wdpro.sag.common.viewmodel.GetItemBySkuAccessibilityModel;
import com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel;
import com.disney.wdpro.sag.data.copy.ScanAndGoCopyProvider;
import com.disney.wdpro.sag.data.model.BagItem;
import com.disney.wdpro.sag.data.repository.bag.ShoppingBagRepository;
import com.disney.wdpro.sag.manual_enter_barcode.model.ManualEnterCodeContentModel;
import com.disney.wdpro.sag.monitoring.MobileCheckoutEventRecorderResourceWrapper;
import com.disney.wdpro.sag.monitoring.manual_enter_code.MobileCheckoutManualEnterCodeEventRecorder;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckManualEnterCodeEventRecorder;
import com.disney.wdpro.sag.monitoring.price_checker.MobileCheckoutPriceCheckScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.scanner.MobileCheckoutScannerEventRecorder;
import com.disney.wdpro.sag.monitoring.shopping_bag.MobileCheckoutShoppingBagEventRecorder;
import com.disney.wdpro.sag.price_checker.PriceCheckerSession;
import com.disney.wdpro.sag.price_checker.analytics.PriceCheckerAnalyticsHelper;
import com.disney.wdpro.sag.price_checker.data.api.PriceCheckerApiClient;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 F2\u00020\u0001:\u0003FGHBy\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u00020 2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020 2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b'\u0010&J-\u0010-\u001a\u00020,2\u0006\u0010)\u001a\u00020(2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010#¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020 2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020 H\u0016¢\u0006\u0004\b3\u0010\"J\r\u00104\u001a\u00020 ¢\u0006\u0004\b4\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00106R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00107R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00108R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u00109R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010:R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020<0?8F¢\u0006\u0006\u001a\u0004\b@\u0010AR\u0014\u0010E\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006I"}, d2 = {"Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel;", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuParentViewModel;", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "session", "Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;", "shoppingBagRepository", "Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClient;", "priceCheckerApiClient", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "copyProvider", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;", "priceCheckerSession", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "scanAndGoAnalyticsHelper", "Lcom/disney/wdpro/sag/price_checker/analytics/PriceCheckerAnalyticsHelper;", "priceCheckerAnalyticsHelper", "Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;", "bagEventRecorder", "Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;", "scannerEventRecorder", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder;", "priceCheckScannerEventRecorder", "Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;", "eventRecorderResourceWrapper", "Lcom/disney/wdpro/sag/monitoring/manual_enter_code/MobileCheckoutManualEnterCodeEventRecorder;", "manualEnterCodeEventRecorder", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckManualEnterCodeEventRecorder;", "priceCheckManualEnterCodeEventRecorder", "Lcom/disney/wdpro/sag/common/domain/usecase/GetItemBySkuUseCases;", "useCases", "<init>", "(Lcom/disney/wdpro/sag/ScanAndGoSession;Lcom/disney/wdpro/sag/data/repository/bag/ShoppingBagRepository;Lcom/disney/wdpro/sag/price_checker/data/api/PriceCheckerApiClient;Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;Lcom/disney/wdpro/sag/price_checker/analytics/PriceCheckerAnalyticsHelper;Lcom/disney/wdpro/sag/monitoring/shopping_bag/MobileCheckoutShoppingBagEventRecorder;Lcom/disney/wdpro/sag/monitoring/scanner/MobileCheckoutScannerEventRecorder;Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckScannerEventRecorder;Lcom/disney/wdpro/sag/monitoring/MobileCheckoutEventRecorderResourceWrapper;Lcom/disney/wdpro/sag/monitoring/manual_enter_code/MobileCheckoutManualEnterCodeEventRecorder;Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckManualEnterCodeEventRecorder;Lcom/disney/wdpro/sag/common/domain/usecase/GetItemBySkuUseCases;)V", "", "recordDisplayManualEnterCodeEvent", "()V", "", "textBarcode", "validateBarcode", "(Ljava/lang/String;)V", "validateMinLengthBarcode", "Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$AnalyticsStatesAndActions;", "analytic", "barcode", "userAlertMessage", "Lkotlinx/coroutines/f2;", "handleAnalytics", "(Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$AnalyticsStatesAndActions;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/f2;", "Lcom/disney/wdpro/sag/data/model/BagItem;", "bagItem", "recordAnalyticsAddedToCartSuccess", "(Lcom/disney/wdpro/sag/data/model/BagItem;)V", "recordGoToShoppingBag", "recordGoBackToScannerEvent", "Lcom/disney/wdpro/sag/data/copy/ScanAndGoCopyProvider;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerSession;", "Lcom/disney/wdpro/sag/analytics/ScanAndGoAnalyticsHelper;", "Lcom/disney/wdpro/sag/price_checker/analytics/PriceCheckerAnalyticsHelper;", "Lcom/disney/wdpro/sag/monitoring/manual_enter_code/MobileCheckoutManualEnterCodeEventRecorder;", "Lcom/disney/wdpro/sag/monitoring/price_checker/MobileCheckoutPriceCheckManualEnterCodeEventRecorder;", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$ManualEnterCodeStates;", "mutableManualEnterCodeStatesLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Landroidx/lifecycle/m0;", "getManualEnterStatesLiveData", "()Landroidx/lifecycle/m0;", "manualEnterStatesLiveData", "getEventRecorderSection", "()Ljava/lang/String;", "eventRecorderSection", "Companion", "ManualEnterCodeStates", "AnalyticsStatesAndActions", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ManualEnterCodeViewModel extends GetItemBySkuParentViewModel {
    public static final int BARCODE_MAX_CHARS_LENGTH = 20;
    private static final int BARCODE_MIN_CHARS_LENGTH = 5;

    @NotNull
    private static final String REGEX_BARCODE = "^[0-9]{5,20}$";

    @NotNull
    private static final String USER_ALERT_BARCODE_ERROR = "Barcode Error";

    @NotNull
    private final ScanAndGoCopyProvider copyProvider;

    @NotNull
    private final MobileCheckoutManualEnterCodeEventRecorder manualEnterCodeEventRecorder;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<ManualEnterCodeStates> mutableManualEnterCodeStatesLiveData;

    @NotNull
    private final MobileCheckoutPriceCheckManualEnterCodeEventRecorder priceCheckManualEnterCodeEventRecorder;

    @NotNull
    private final PriceCheckerAnalyticsHelper priceCheckerAnalyticsHelper;

    @NotNull
    private final PriceCheckerSession priceCheckerSession;

    @NotNull
    private final ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$AnalyticsStatesAndActions;", "", "<init>", "(Ljava/lang/String;I)V", "EXIT_MANUAL_SEARCH", "MANUAL_SEARCH_STATE", "OPEN_SCANNER", "SCANNED_SUCCESSFUL", "SCANNED_ERROR", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum AnalyticsStatesAndActions {
        EXIT_MANUAL_SEARCH,
        MANUAL_SEARCH_STATE,
        OPEN_SCANNER,
        SCANNED_SUCCESSFUL,
        SCANNED_ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<AnalyticsStatesAndActions> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$ManualEnterCodeStates;", "", "<init>", "()V", "SetUI", "ValidatedLengthBarcodeState", "ErrorBarcodeFormatState", "Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$ManualEnterCodeStates$ErrorBarcodeFormatState;", "Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$ManualEnterCodeStates$SetUI;", "Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$ManualEnterCodeStates$ValidatedLengthBarcodeState;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static abstract class ManualEnterCodeStates {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$ManualEnterCodeStates$ErrorBarcodeFormatState;", "Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$ManualEnterCodeStates;", "errorMessage", "", "<init>", "(Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ErrorBarcodeFormatState extends ManualEnterCodeStates {
            public static final int $stable = 0;

            @NotNull
            private final String errorMessage;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ErrorBarcodeFormatState(@NotNull String str) {
                super(null);
                Intrinsics.checkNotNullParameter(str, "errorMessage");
                this.errorMessage = str;
            }

            @NotNull
            public final String getErrorMessage() {
                return this.errorMessage;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$ManualEnterCodeStates$SetUI;", "Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$ManualEnterCodeStates;", "contentModel", "Lcom/disney/wdpro/sag/manual_enter_barcode/model/ManualEnterCodeContentModel;", "accessibilityModel", "Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuAccessibilityModel;", "<init>", "(Lcom/disney/wdpro/sag/manual_enter_barcode/model/ManualEnterCodeContentModel;Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuAccessibilityModel;)V", "getContentModel", "()Lcom/disney/wdpro/sag/manual_enter_barcode/model/ManualEnterCodeContentModel;", "getAccessibilityModel", "()Lcom/disney/wdpro/sag/common/viewmodel/GetItemBySkuAccessibilityModel;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class SetUI extends ManualEnterCodeStates {
            public static final int $stable = 0;

            @NotNull
            private final GetItemBySkuAccessibilityModel accessibilityModel;

            @NotNull
            private final ManualEnterCodeContentModel contentModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SetUI(@NotNull ManualEnterCodeContentModel manualEnterCodeContentModel, @NotNull GetItemBySkuAccessibilityModel getItemBySkuAccessibilityModel) {
                super(null);
                Intrinsics.checkNotNullParameter(manualEnterCodeContentModel, "contentModel");
                Intrinsics.checkNotNullParameter(getItemBySkuAccessibilityModel, "accessibilityModel");
                this.contentModel = manualEnterCodeContentModel;
                this.accessibilityModel = getItemBySkuAccessibilityModel;
            }

            @NotNull
            public final GetItemBySkuAccessibilityModel getAccessibilityModel() {
                return this.accessibilityModel;
            }

            @NotNull
            public final ManualEnterCodeContentModel getContentModel() {
                return this.contentModel;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$ManualEnterCodeStates$ValidatedLengthBarcodeState;", "Lcom/disney/wdpro/sag/manual_enter_barcode/ManualEnterCodeViewModel$ManualEnterCodeStates;", "hasMinChars", "", "<init>", "(Z)V", "getHasMinChars", "()Z", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class ValidatedLengthBarcodeState extends ManualEnterCodeStates {
            public static final int $stable = 0;
            private final boolean hasMinChars;

            public ValidatedLengthBarcodeState(boolean z) {
                super(null);
                this.hasMinChars = z;
            }

            public final boolean getHasMinChars() {
                return this.hasMinChars;
            }
        }

        public /* synthetic */ ManualEnterCodeStates(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private ManualEnterCodeStates() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.sag.manual_enter_barcode.ManualEnterCodeViewModel$handleAnalytics$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
    @DebugMetadata(c = "com.disney.wdpro.sag.manual_enter_barcode.ManualEnterCodeViewModel$handleAnalytics$1", f = "ManualEnterCodeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ AnalyticsStatesAndActions $analytic;
        final /* synthetic */ String $barcode;
        final /* synthetic */ String $userAlertMessage;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.sag.manual_enter_barcode.ManualEnterCodeViewModel$handleAnalytics$1$WhenMappings */
        @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AnalyticsStatesAndActions.values().length];
                try {
                    iArr[AnalyticsStatesAndActions.SCANNED_SUCCESSFUL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.SCANNED_ERROR.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.OPEN_SCANNER.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.EXIT_MANUAL_SEARCH.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AnalyticsStatesAndActions.MANUAL_SEARCH_STATE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(AnalyticsStatesAndActions analyticsStatesAndActions, String str, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$analytic = analyticsStatesAndActions;
            this.$barcode = str;
            this.$userAlertMessage = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManualEnterCodeViewModel.this.new AnonymousClass1(this.$analytic, this.$barcode, this.$userAlertMessage, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Facility facility = ManualEnterCodeViewModel.this.isPriceChecker$scan_and_go_lib_release() ? ManualEnterCodeViewModel.this.priceCheckerSession.getFacility() : ManualEnterCodeViewModel.this.getSession().getFacility();
            MMCPriceCheckBaseAnalytics mMCPriceCheckBaseAnalytics = ManualEnterCodeViewModel.this.isPriceChecker$scan_and_go_lib_release() ? ManualEnterCodeViewModel.this.priceCheckerAnalyticsHelper : ManualEnterCodeViewModel.this.scanAndGoAnalyticsHelper;
            Integer numBoxInt = ManualEnterCodeViewModel.this.isPriceChecker$scan_and_go_lib_release() ? null : Boxing.boxInt(ManualEnterCodeViewModel.this.getSession().getShoppingBag().totalQuantityOfItems());
            if (facility != null) {
                AnalyticsStatesAndActions analyticsStatesAndActions = this.$analytic;
                String str = this.$barcode;
                String str2 = this.$userAlertMessage;
                int i = WhenMappings.$EnumSwitchMapping$0[analyticsStatesAndActions.ordinal()];
                if (i == 1) {
                    String id = facility.getId();
                    Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                    String name = facility.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    mMCPriceCheckBaseAnalytics.trackActionManualSearch(id, name, str, true);
                } else if (i == 2) {
                    String id2 = facility.getId();
                    Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
                    String name2 = facility.getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    MMCPriceCheckBaseAnalytics.trackActionManualSearch$default(mMCPriceCheckBaseAnalytics, id2, name2, str, false, 8, null);
                    if (str2 != null) {
                        String id3 = facility.getId();
                        Intrinsics.checkNotNullExpressionValue(id3, "getId(...)");
                        String name3 = facility.getName();
                        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                        if (str == null) {
                            str = "";
                        }
                        mMCPriceCheckBaseAnalytics.trackEnterBarcodeUserAlert(id3, name3, ManualEnterCodeViewModel.USER_ALERT_BARCODE_ERROR, str2, str);
                    }
                } else if (i == 3) {
                    String id4 = facility.getId();
                    Intrinsics.checkNotNullExpressionValue(id4, "getId(...)");
                    String name4 = facility.getName();
                    Intrinsics.checkNotNullExpressionValue(name4, "getName(...)");
                    mMCPriceCheckBaseAnalytics.trackActionOnOpenScanner(id4, name4);
                } else if (i == 4) {
                    String id5 = facility.getId();
                    Intrinsics.checkNotNullExpressionValue(id5, "getId(...)");
                    String name5 = facility.getName();
                    Intrinsics.checkNotNullExpressionValue(name5, "getName(...)");
                    mMCPriceCheckBaseAnalytics.trackActionExitManualSearch(id5, name5);
                } else {
                    if (i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    String id6 = facility.getId();
                    Intrinsics.checkNotNullExpressionValue(id6, "getId(...)");
                    String name6 = facility.getName();
                    Intrinsics.checkNotNullExpressionValue(name6, "getName(...)");
                    mMCPriceCheckBaseAnalytics.trackStateManualSearch(id6, name6, numBoxInt);
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ManualEnterCodeViewModel(@NotNull ScanAndGoSession scanAndGoSession, @NotNull ShoppingBagRepository shoppingBagRepository, @NotNull PriceCheckerApiClient priceCheckerApiClient, @NotNull ScanAndGoCopyProvider scanAndGoCopyProvider, @NotNull PriceCheckerSession priceCheckerSession, @NotNull ScanAndGoAnalyticsHelper scanAndGoAnalyticsHelper, @NotNull PriceCheckerAnalyticsHelper priceCheckerAnalyticsHelper, @NotNull MobileCheckoutShoppingBagEventRecorder mobileCheckoutShoppingBagEventRecorder, @NotNull MobileCheckoutScannerEventRecorder mobileCheckoutScannerEventRecorder, @NotNull MobileCheckoutPriceCheckScannerEventRecorder mobileCheckoutPriceCheckScannerEventRecorder, @NotNull MobileCheckoutEventRecorderResourceWrapper mobileCheckoutEventRecorderResourceWrapper, @NotNull MobileCheckoutManualEnterCodeEventRecorder mobileCheckoutManualEnterCodeEventRecorder, @NotNull MobileCheckoutPriceCheckManualEnterCodeEventRecorder mobileCheckoutPriceCheckManualEnterCodeEventRecorder, @NotNull GetItemBySkuUseCases getItemBySkuUseCases) {
        super(scanAndGoSession, shoppingBagRepository, priceCheckerApiClient, scanAndGoCopyProvider, priceCheckerSession, scanAndGoAnalyticsHelper, priceCheckerAnalyticsHelper, mobileCheckoutShoppingBagEventRecorder, mobileCheckoutScannerEventRecorder, mobileCheckoutPriceCheckScannerEventRecorder, mobileCheckoutEventRecorderResourceWrapper, getItemBySkuUseCases);
        Intrinsics.checkNotNullParameter(scanAndGoSession, "session");
        Intrinsics.checkNotNullParameter(shoppingBagRepository, "shoppingBagRepository");
        Intrinsics.checkNotNullParameter(priceCheckerApiClient, "priceCheckerApiClient");
        Intrinsics.checkNotNullParameter(scanAndGoCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(priceCheckerSession, "priceCheckerSession");
        Intrinsics.checkNotNullParameter(scanAndGoAnalyticsHelper, "scanAndGoAnalyticsHelper");
        Intrinsics.checkNotNullParameter(priceCheckerAnalyticsHelper, "priceCheckerAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mobileCheckoutShoppingBagEventRecorder, "bagEventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutScannerEventRecorder, "scannerEventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutPriceCheckScannerEventRecorder, "priceCheckScannerEventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutEventRecorderResourceWrapper, "eventRecorderResourceWrapper");
        Intrinsics.checkNotNullParameter(mobileCheckoutManualEnterCodeEventRecorder, "manualEnterCodeEventRecorder");
        Intrinsics.checkNotNullParameter(mobileCheckoutPriceCheckManualEnterCodeEventRecorder, "priceCheckManualEnterCodeEventRecorder");
        Intrinsics.checkNotNullParameter(getItemBySkuUseCases, "useCases");
        this.copyProvider = scanAndGoCopyProvider;
        this.priceCheckerSession = priceCheckerSession;
        this.scanAndGoAnalyticsHelper = scanAndGoAnalyticsHelper;
        this.priceCheckerAnalyticsHelper = priceCheckerAnalyticsHelper;
        this.manualEnterCodeEventRecorder = mobileCheckoutManualEnterCodeEventRecorder;
        this.priceCheckManualEnterCodeEventRecorder = mobileCheckoutPriceCheckManualEnterCodeEventRecorder;
        com.disney.wdpro.commons.livedata.b<ManualEnterCodeStates> bVar = new com.disney.wdpro.commons.livedata.b<>();
        this.mutableManualEnterCodeStatesLiveData = bVar;
        ManualEnterCodeContentModel manualEnterCodeContentModel = new ManualEnterCodeContentModel(scanAndGoCopyProvider.titleManualEnterCode(isPriceChecker$scan_and_go_lib_release()), scanAndGoCopyProvider.textManualEnterCode(isPriceChecker$scan_and_go_lib_release()), scanAndGoCopyProvider.placeholderManualEnterCode(isPriceChecker$scan_and_go_lib_release()), scanAndGoCopyProvider.barcodeLengthManualEnterCode(isPriceChecker$scan_and_go_lib_release()), scanAndGoCopyProvider.scanBarcodeManualEnterCode(isPriceChecker$scan_and_go_lib_release()), scanAndGoCopyProvider.submitCTAManualEnterCode(isPriceChecker$scan_and_go_lib_release()), isPriceChecker$scan_and_go_lib_release() ? null : Integer.valueOf(scanAndGoSession.getShoppingBag().totalQuantityOfItems()));
        recordDisplayManualEnterCodeEvent();
        String accessibilityBubbleBagIconRole = scanAndGoCopyProvider.getAccessibilityBubbleBagIconRole();
        Integer bubbleNumberOfItems = manualEnterCodeContentModel.getBubbleNumberOfItems();
        bVar.postValue(new ManualEnterCodeStates.SetUI(manualEnterCodeContentModel, new GetItemBySkuAccessibilityModel(accessibilityBubbleBagIconRole, bubbleNumberOfItems != null ? scanAndGoCopyProvider.getAccessibilityBubbleBag(bubbleNumberOfItems.intValue()) : null)));
        checkForValidations();
    }

    public static /* synthetic */ f2 handleAnalytics$default(ManualEnterCodeViewModel manualEnterCodeViewModel, AnalyticsStatesAndActions analyticsStatesAndActions, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return manualEnterCodeViewModel.handleAnalytics(analyticsStatesAndActions, str, str2);
    }

    private final void recordDisplayManualEnterCodeEvent() {
        if (isPriceChecker$scan_and_go_lib_release()) {
            this.priceCheckManualEnterCodeEventRecorder.displayManualEnterCode(new MobileCheckoutPriceCheckManualEnterCodeEventRecorder.DisplayManualEnterCode.Begin(null, null, this.priceCheckerSession.getFacilityId(), this.priceCheckerSession.getFacilityName(), 3, null));
            return;
        }
        MobileCheckoutManualEnterCodeEventRecorder mobileCheckoutManualEnterCodeEventRecorder = this.manualEnterCodeEventRecorder;
        String facilityId = SessionExtKt.getFacilityId(getSession());
        Facility facility = getSession().getFacility();
        mobileCheckoutManualEnterCodeEventRecorder.displayManualEnterCode(new MobileCheckoutManualEnterCodeEventRecorder.DisplayManualEnterCode.Begin(null, null, facilityId, facility != null ? facility.getName() : null, 3, null));
    }

    @Override // com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel
    @NotNull
    public String getEventRecorderSection() {
        return isPriceChecker$scan_and_go_lib_release() ? nq.a.PriceCheckManualEntry.getSection() : nq.a.ManualEntry.getSection();
    }

    @NotNull
    public final m0<ManualEnterCodeStates> getManualEnterStatesLiveData() {
        return this.mutableManualEnterCodeStatesLiveData;
    }

    @NotNull
    public final f2 handleAnalytics(@NotNull AnalyticsStatesAndActions analytic, @Nullable String barcode, @Nullable String userAlertMessage) {
        Intrinsics.checkNotNullParameter(analytic, "analytic");
        return i.d(s1.a(this), (CoroutineContext) null, (r0) null, new AnonymousClass1(analytic, barcode, userAlertMessage, null), 3, (Object) null);
    }

    @Override // com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel
    public void recordAnalyticsAddedToCartSuccess(@NotNull BagItem bagItem) {
        Intrinsics.checkNotNullParameter(bagItem, "bagItem");
        this.scanAndGoAnalyticsHelper.trackActionManualAddCartSuccess(getSession().getFacility(), bagItem);
    }

    public final void recordGoBackToScannerEvent() {
        handleAnalytics$default(this, AnalyticsStatesAndActions.OPEN_SCANNER, null, null, 6, null);
        if (isPriceChecker$scan_and_go_lib_release()) {
            this.priceCheckManualEnterCodeEventRecorder.goBackToScanner(new MobileCheckoutPriceCheckManualEnterCodeEventRecorder.GoBackToScanner.Begin(null, null, this.priceCheckerSession.getFacilityId(), this.priceCheckerSession.getFacilityName(), 3, null));
            return;
        }
        MobileCheckoutManualEnterCodeEventRecorder mobileCheckoutManualEnterCodeEventRecorder = this.manualEnterCodeEventRecorder;
        String facilityId = SessionExtKt.getFacilityId(getSession());
        Facility facility = getSession().getFacility();
        mobileCheckoutManualEnterCodeEventRecorder.goBackToScanner(new MobileCheckoutManualEnterCodeEventRecorder.GoBackToScanner.Begin(null, null, facilityId, facility != null ? facility.getName() : null, 3, null));
    }

    @Override // com.disney.wdpro.sag.common.viewmodel.GetItemBySkuParentViewModel
    public void recordGoToShoppingBag() {
        super.recordGoToShoppingBag();
        if (isPriceChecker$scan_and_go_lib_release()) {
            return;
        }
        this.scanAndGoAnalyticsHelper.trackActionViewCartManual(getSession().getFacility(), getSession().getShoppingBag().totalQuantityOfItems());
    }

    public final void validateBarcode(@NotNull String textBarcode) {
        Intrinsics.checkNotNullParameter(textBarcode, "textBarcode");
        if (new Regex(REGEX_BARCODE).matches(textBarcode)) {
            getItemBySku(textBarcode);
        } else {
            this.mutableManualEnterCodeStatesLiveData.postValue(new ManualEnterCodeStates.ErrorBarcodeFormatState(this.copyProvider.getManualEntryInvalidBarcodeText()));
        }
    }

    public final void validateMinLengthBarcode(@NotNull String textBarcode) {
        Intrinsics.checkNotNullParameter(textBarcode, "textBarcode");
        this.mutableManualEnterCodeStatesLiveData.postValue(new ManualEnterCodeStates.ValidatedLengthBarcodeState(new Regex(REGEX_BARCODE).matches(textBarcode)));
    }
}
