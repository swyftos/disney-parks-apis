package com.disney.wdpro.sag.scanner;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.d;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.base.ScanAndGoBaseActivity;
import com.disney.wdpro.sag.manual_enter_barcode.ManualEnterCodeFragment;
import com.disney.wdpro.sag.price_checker.PriceCheckerStartFragment;
import com.disney.wdpro.sag.scanner.view.ScannerFragment;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 #2\u00020\u00012\u00020\u0002:\u0001#B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u0004R(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001b\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006$"}, d2 = {"Lcom/disney/wdpro/sag/scanner/ScannerActivity;", "Lcom/disney/wdpro/sag/base/ScanAndGoBaseActivity;", "Lcom/disney/wdpro/sag/price_checker/PriceCheckerStartFragment$Listener;", "<init>", "()V", "Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel$ScannerActivityEvents;", "event", "", "handleScannerActivityEvents", "(Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel$ScannerActivityEvents;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/sag/scanner/ScannerActivityViewModel;", "viewModel", "", "isPriceChecker", "Z", "Landroid/util/DisplayMetrics;", "getDisplayMetrics", "()Landroid/util/DisplayMetrics;", "displayMetrics", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScannerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScannerActivity.kt\ncom/disney/wdpro/sag/scanner/ScannerActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n*L\n1#1,105:1\n65#2,2:106\n50#2:108\n67#2:109\n*S KotlinDebug\n*F\n+ 1 ScannerActivity.kt\ncom/disney/wdpro/sag/scanner/ScannerActivity\n*L\n47#1:106,2\n47#1:108\n47#1:109\n*E\n"})
public final class ScannerActivity extends ScanAndGoBaseActivity implements PriceCheckerStartFragment.Listener {

    @NotNull
    public static final String KEEP_BAG_WHEN_RETURN = "KEEP_BAG_WHEN_RETURN";

    @NotNull
    private static final String PRICE_CHECKER_FACILITY_ID = "PRICE_CHECKER_FACILITY_ID";

    @NotNull
    public static final String SCAN_RESULT_CART_SESSION_KEY = "SCAN_RESULT_CART_SESSION_KEY";

    @NotNull
    private static final String START_ON_MANUAL_ENTER_CODE = "START_ON_MANUAL_ENTER_CODE";
    private boolean isPriceChecker;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0() { // from class: com.disney.wdpro.sag.scanner.a
        public final Object invoke() {
            return ScannerActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<ScannerActivityViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005J$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/sag/scanner/ScannerActivity$Companion;", "", "<init>", "()V", ScannerActivity.SCAN_RESULT_CART_SESSION_KEY, "", ScannerActivity.START_ON_MANUAL_ENTER_CODE, ScannerActivity.PRICE_CHECKER_FACILITY_ID, ScannerActivity.KEEP_BAG_WHEN_RETURN, "createNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "priceCheckerFacilityId", "createIntent", "Landroid/content/Intent;", "startOnManualEnterCode", "", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent createIntent$default(Companion companion, Context context, boolean z, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            return companion.createIntent(context, z, str);
        }

        public static /* synthetic */ IntentNavigationEntry createNavigationEntry$default(Companion companion, Context context, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            return companion.createNavigationEntry(context, str);
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, boolean startOnManualEnterCode, @Nullable String priceCheckerFacilityId) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ScannerActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) d.STACK);
            intent.putExtra(ScannerActivity.START_ON_MANUAL_ENTER_CODE, startOnManualEnterCode);
            intent.putExtra(ScannerActivity.PRICE_CHECKER_FACILITY_ID, priceCheckerFacilityId);
            return intent;
        }

        @NotNull
        public final IntentNavigationEntry createNavigationEntry(@NotNull Context context, @Nullable String priceCheckerFacilityId) {
            Intrinsics.checkNotNullParameter(context, "context");
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(createIntent$default(this, context, false, priceCheckerFacilityId, 2, null)).m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        private Companion() {
        }
    }

    private final ScannerActivityViewModel getViewModel() {
        return (ScannerActivityViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScannerActivityEvents(ScannerActivityViewModel.ScannerActivityEvents event) {
        if (event instanceof ScannerActivityViewModel.ScannerActivityEvents.NavigateToPriceCheckerStart) {
            ((com.disney.wdpro.commons.d) this).navigator.o(PriceCheckerStartFragment.INSTANCE.createNavigationEntry());
        } else if (event instanceof ScannerActivityViewModel.ScannerActivityEvents.NavigateToManualEnterCode) {
            ((com.disney.wdpro.commons.d) this).navigator.o(ManualEnterCodeFragment.INSTANCE.createNavigationEntry(true));
        } else {
            ((com.disney.wdpro.commons.d) this).navigator.o(ScannerFragment.Companion.createNavigationEntry$default(ScannerFragment.INSTANCE, getDisplayMetrics(), 0L, 2, null));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ScannerActivityViewModel viewModel_delegate$lambda$0(ScannerActivity scannerActivity) {
        return (ScannerActivityViewModel) v1.f(scannerActivity, scannerActivity.getViewModelFactory()).a(ScannerActivityViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.sag.price_checker.PriceCheckerStartFragment.Listener
    @NotNull
    public DisplayMetrics getDisplayMetrics() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics;
    }

    @NotNull
    public final k<ScannerActivityViewModel> getViewModelFactory() {
        k<ScannerActivityViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseActivity
    public void onBackPressed() {
        if (!this.isPriceChecker) {
            setResult(-1);
        }
        super.onBackPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.sag.base.ScanAndGoBaseActivity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        boolean z = extras != null ? extras.getBoolean(START_ON_MANUAL_ENTER_CODE, false) : false;
        Bundle extras2 = getIntent().getExtras();
        String string = extras2 != null ? extras2.getString(PRICE_CHECKER_FACILITY_ID) : null;
        this.isPriceChecker = !(string == null || string.length() == 0);
        getLifecycle().a(getViewModel());
        getViewModel().initFlow(string, z);
        m0<ScannerActivityViewModel.ScannerActivityEvents> scannerActivityEvents = getViewModel().getScannerActivityEvents();
        ViewModelExtKt.a(this, scannerActivityEvents);
        scannerActivityEvents.observe(this, new ScannerActivity$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<ScannerActivityViewModel.ScannerActivityEvents, Unit>() { // from class: com.disney.wdpro.sag.scanner.ScannerActivity$onCreate$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m281invoke((ScannerActivityViewModel.ScannerActivityEvents) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m281invoke(ScannerActivityViewModel.ScannerActivityEvents scannerActivityEvents2) {
                this.$receiver$inlined.handleScannerActivityEvents(scannerActivityEvents2);
            }
        }));
    }

    public final void setViewModelFactory(@NotNull k<ScannerActivityViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
