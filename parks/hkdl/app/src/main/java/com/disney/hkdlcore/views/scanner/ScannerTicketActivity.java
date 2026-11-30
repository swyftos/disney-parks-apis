package com.disney.hkdlcore.views.scanner;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.t1;
import androidx.lifecycle.u1;
import androidx.lifecycle.w1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.databinding.ScannerTicketActivityBinding;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.viewmodels.ScannerCameraViewModel;
import com.disney.hkdlcore.views.bases.HKDLBaseActivity;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0017J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\u0016\u0010\u0014\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u0016H\u0003J\b\u0010\u0017\u001a\u00020\u0012H\u0002J\u0012\u0010\u0018\u001a\u00020\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\f\u0010\u001b\u001a\u00020\u0012*\u00020\u0002H\u0016J\b\u0010\u001c\u001a\u00020\u0012H\u0014J\u0010\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u0014\u0010\u0005\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006!"}, d2 = {"Lcom/disney/hkdlcore/views/scanner/ScannerTicketActivity;", "Lcom/disney/hkdlcore/views/bases/HKDLBaseActivity;", "Lcom/disney/hkdlcore/databinding/ScannerTicketActivityBinding;", "<init>", "()V", "manualInputRegex", C4Constants.LogDomain.DEFAULT, "getManualInputRegex", "()Ljava/lang/String;", "scannerRegex", "getScannerRegex", "scannerCameraViewModel", "Lcom/disney/hkdlcore/viewmodels/ScannerCameraViewModel;", "getScannerCameraViewModel", "()Lcom/disney/hkdlcore/viewmodels/ScannerCameraViewModel;", "scannerCameraViewModel$delegate", "Lkotlin/Lazy;", "onBackPressed", C4Constants.LogDomain.DEFAULT, "onClickCloseButton", "onScanValidQrCode", "qrCodeValues", C4Constants.LogDomain.DEFAULT, "onClickManualInputButton", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "onResume", "createViewBinding", "layoutInflater", "Landroid/view/LayoutInflater;", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nScannerTicketActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScannerTicketActivity.kt\ncom/disney/hkdlcore/views/scanner/ScannerTicketActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,107:1\n70#2,11:108\n1#3:119\n37#4,2:120\n1282#5,6:122\n1282#5,6:128\n1282#5,6:134\n*S KotlinDebug\n*F\n+ 1 ScannerTicketActivity.kt\ncom/disney/hkdlcore/views/scanner/ScannerTicketActivity\n*L\n27#1:108,11\n57#1:120,2\n79#1:122,6\n85#1:128,6\n82#1:134,6\n*E\n"})
public final class ScannerTicketActivity extends HKDLBaseActivity<ScannerTicketActivityBinding> {
    public static final String BUNDLE_KEY_MANUAL_INPUT_REGEX = "BUNDLE_KEY_MANUAL_INPUT_REGEX";
    public static final String BUNDLE_KEY_QR_CODE = "BUNDLE_KEY_QR_CODE";
    public static final String BUNDLE_KEY_REGEX = "BUNDLE_KEY_REGEX";
    public static final int SCANNER_TICKET_RESULT_CODE_ON_CLICK_CLOSE_BUTTON = 10001;
    public static final int SCANNER_TICKET_RESULT_CODE_ON_CLICK_MANUAL_INPUT_BUTTON = 10003;
    public static final int SCANNER_TICKET_RESULT_CODE_ON_SCAN_VALID_QR_CODE = 10002;

    /* JADX INFO: renamed from: scannerCameraViewModel$delegate, reason: from kotlin metadata */
    private final Lazy scannerCameraViewModel;
    public static final int $stable = 8;

    public ScannerTicketActivity() {
        final Function0 function0 = null;
        this.scannerCameraViewModel = new t1(Reflection.getOrCreateKotlinClass(ScannerCameraViewModel.class), new Function0<w1>() { // from class: com.disney.hkdlcore.views.scanner.ScannerTicketActivity$special$$inlined$viewModels$default$2
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final w1 m338invoke() {
                return this.getViewModelStore();
            }
        }, new Function0() { // from class: com.disney.hkdlcore.views.scanner.e1
            public final Object invoke() {
                return ScannerTicketActivity.scannerCameraViewModel_delegate$lambda$0(this.a);
            }
        }, new Function0<t5.a>() { // from class: com.disney.hkdlcore.views.scanner.ScannerTicketActivity$special$$inlined$viewModels$default$3
            public final t5.a invoke() {
                t5.a aVar;
                Function0 function1 = function0;
                return (function1 == null || (aVar = (t5.a) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : aVar;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getManualInputRegex() {
        Bundle extras = getIntent().getExtras();
        String string = extras != null ? extras.getString(BUNDLE_KEY_MANUAL_INPUT_REGEX) : null;
        return string == null ? C4Constants.LogDomain.DEFAULT : string;
    }

    private final ScannerCameraViewModel getScannerCameraViewModel() {
        return (ScannerCameraViewModel) this.scannerCameraViewModel.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final String getScannerRegex() {
        Bundle extras = getIntent().getExtras();
        String string = extras != null ? extras.getString(BUNDLE_KEY_REGEX) : null;
        return string == null ? C4Constants.LogDomain.DEFAULT : string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onClickCloseButton() {
        setResult(10001);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void onClickManualInputButton() {
        setResult(SCANNER_TICKET_RESULT_CODE_ON_CLICK_MANUAL_INPUT_BUTTON);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0(ComposeView composeView, final ScannerTicketActivity scannerTicketActivity, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1617871746, i, -1, "com.disney.hkdlcore.views.scanner.ScannerTicketActivity.onCreate.<anonymous>.<anonymous> (ScannerTicketActivity.kt:74)");
            }
            Context context = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String strLocalize = ViewKt.localize(context, "scanner.title.scanner.text");
            ScannerCameraViewModel scannerCameraViewModel = scannerTicketActivity.getScannerCameraViewModel();
            Context context2 = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            String strLocalize2 = ViewKt.localize(context2, "scanner.btn.manual_input.text");
            boolean zR = composer.R(scannerTicketActivity);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.f1
                    public final Object invoke() {
                        return ScannerTicketActivity.onCreate$lambda$0$0$0$0(this.a);
                    }
                };
                composer.I(objO);
            }
            Function0 function0 = (Function0) objO;
            boolean zR2 = composer.R(scannerTicketActivity);
            Object objO2 = composer.O();
            if (zR2 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.g1
                    public final Object invoke(Object obj) {
                        return ScannerTicketActivity.onCreate$lambda$0$0$1$0(this.a, (List) obj);
                    }
                };
                composer.I(objO2);
            }
            Function1 function1 = (Function1) objO2;
            boolean zR3 = composer.R(scannerTicketActivity);
            Object objO3 = composer.O();
            if (zR3 || objO3 == Composer.a.a()) {
                objO3 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.h1
                    public final Object invoke() {
                        return ScannerTicketActivity.onCreate$lambda$0$0$2$0(this.a);
                    }
                };
                composer.I(objO3);
            }
            ScannerCameraComposableKt.ScannerCameraComposable(strLocalize, scannerCameraViewModel, function0, function1, strLocalize2, (Function0) objO3, null, composer, 0, 64);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$0$0(ScannerTicketActivity scannerTicketActivity) {
        scannerTicketActivity.onClickCloseButton();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0(ScannerTicketActivity scannerTicketActivity, List list) {
        Intrinsics.checkNotNullParameter(list, "validatedList");
        if (!list.isEmpty()) {
            scannerTicketActivity.onScanValidQrCode(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$2$0(ScannerTicketActivity scannerTicketActivity) {
        scannerTicketActivity.onClickManualInputButton();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"UnsafeIntentLaunch"})
    private final void onScanValidQrCode(List<String> qrCodeValues) {
        Intent intent = getIntent();
        intent.putExtra(BUNDLE_KEY_QR_CODE, (String[]) qrCodeValues.toArray(new String[0]));
        Unit unit = Unit.INSTANCE;
        setResult(10002, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1.c scannerCameraViewModel_delegate$lambda$0(final ScannerTicketActivity scannerTicketActivity) {
        return ScannerCameraViewModel.Companion.Factory$default(ScannerCameraViewModel.INSTANCE, scannerTicketActivity.getScannerRegex(), new Function1() { // from class: com.disney.hkdlcore.views.scanner.d1
            public final Object invoke(Object obj) {
                return ScannerTicketActivity.scannerCameraViewModel_delegate$lambda$0$0(this.a, (String) obj);
            }
        }, null, null, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List scannerCameraViewModel_delegate$lambda$0$0(ScannerTicketActivity scannerTicketActivity, String str) {
        Intrinsics.checkNotNullParameter(str, "qrCode");
        String scannerRegex = scannerTicketActivity.getScannerRegex();
        if (scannerRegex == null) {
            scannerRegex = C4Constants.LogDomain.DEFAULT;
        }
        return CollectionsKt.drop(SequencesKt.toList(SequencesKt.map(SequencesKt.flattenSequenceOfIterable(SequencesKt.map(Regex.findAll$default(new Regex(scannerRegex, RegexOption.IGNORE_CASE), str, 0, 2, (Object) null), new Function1() { // from class: com.disney.hkdlcore.views.scanner.b1
            public final Object invoke(Object obj) {
                return ScannerTicketActivity.scannerCameraViewModel_delegate$lambda$0$0$0((MatchResult) obj);
            }
        })), new Function1() { // from class: com.disney.hkdlcore.views.scanner.c1
            public final Object invoke(Object obj) {
                return ScannerTicketActivity.scannerCameraViewModel_delegate$lambda$0$0$1((MatchGroup) obj);
            }
        })), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MatchGroupCollection scannerCameraViewModel_delegate$lambda$0$0$0(MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "it");
        return matchResult.getGroups();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String scannerCameraViewModel_delegate$lambda$0$0$1(MatchGroup matchGroup) {
        if (matchGroup != null) {
            return matchGroup.getValue();
        }
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onBackPressed() {
        super/*androidx.activity.s*/.onBackPressed();
        onClickCloseButton();
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        final ComposeView composeView = getBinding().scannerComposable;
        composeView.setContent(s1.v.c(1617871746, true, new Function2() { // from class: com.disney.hkdlcore.views.scanner.a1
            public final Object invoke(Object obj, Object obj2) {
                return ScannerTicketActivity.onCreate$lambda$0$0(composeView, this, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    protected void onResume() {
        super.onResume();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.hkdlcore.views.interfaces.ViewBindingOwner
    public ScannerTicketActivityBinding createViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        ScannerTicketActivityBinding scannerTicketActivityBindingInflate = ScannerTicketActivityBinding.inflate(LayoutInflater.from(this));
        Intrinsics.checkNotNullExpressionValue(scannerTicketActivityBindingInflate, "inflate(...)");
        return scannerTicketActivityBindingInflate;
    }

    @Override // com.disney.hkdlcore.views.bases.HKDLBaseActivity
    public void onViewCreated(ScannerTicketActivityBinding scannerTicketActivityBinding) {
        Intrinsics.checkNotNullParameter(scannerTicketActivityBinding, "<this>");
        setEdgeToEdgeEnabled(false);
    }
}
