package com.disney.wdpro.hawkeye.ui.scanner;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.l;
import androidx.fragment.app.r;
import androidx.fragment.app.x;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.hawkeye.ui.link.scan.HawkeyeScanTabFragment;
import com.disney.wdpro.hawkeye.ui.scanner.model.HawkeyeNfcDeviceScanningResult;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import javax.inject.Inject;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u0003R(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001b\u0010)\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/scanner/d;", "Landroidx/fragment/app/l;", "<init>", "()V", "Landroidx/fragment/app/r;", "it", "Lcom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment$NfcDeviceScannerArguments;", "arguments", "Landroidx/appcompat/app/c;", "o0", "(Landroidx/fragment/app/r;Lcom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment$NfcDeviceScannerArguments;)Landroidx/appcompat/app/c;", "", "t0", "initDependencyInjection", "initViewModel", "Lcom/disney/wdpro/hawkeye/ui/scanner/f$a;", "result", "r0", "(Lcom/disney/wdpro/hawkeye/ui/scanner/f$a;)V", "Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult;", "scanResult", "u0", "(Lcom/disney/wdpro/hawkeye/ui/scanner/model/HawkeyeNfcDeviceScanningResult;)V", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "onDestroy", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/hawkeye/ui/scanner/f;", "nfcViewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "m0", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setNfcViewModelFactory$hawkeye_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "nfcScannerViewModel$delegate", "Lkotlin/Lazy;", "l0", "()Lcom/disney/wdpro/hawkeye/ui/scanner/f;", "nfcScannerViewModel", "Companion", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nHawkeyeNfcDeviceScannerDialogFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeNfcDeviceScannerDialogFragment.kt\ncom/disney/wdpro/hawkeye/ui/scanner/HawkeyeNfcDeviceScannerDialogFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,138:1\n10#2,3:139\n13#2:143\n10#3:142\n*S KotlinDebug\n*F\n+ 1 HawkeyeNfcDeviceScannerDialogFragment.kt\ncom/disney/wdpro/hawkeye/ui/scanner/HawkeyeNfcDeviceScannerDialogFragment\n*L\n37#1:139,3\n37#1:143\n37#1:142\n*E\n"})
public final class d extends l implements TraceFieldInterface {

    @NotNull
    private static final String NFC_DEVICE_SCANNER_DIALOG_FRAGMENT_PARAMS_KEY = "NFC_DEVICE_SCANNER_DIALOG_FRAGMENT_PARAMS";

    @NotNull
    public static final String NFC_DEVICE_SCANNER_DIALOG_FRAGMENT_RESULT_KEY = "NFC_DEVICE_SCANNER_DIALOG_FRAGMENT_RESULT_KEY";

    @NotNull
    public static final String NFC_DEVICE_SCANNER_DIALOG_FRAGMENT_RESULT_VALUE = "NFC_DEVICE_SCANNER_DIALOG_FRAGMENT_RESULT_VALUE";
    public Trace _nr_trace;

    /* JADX INFO: renamed from: nfcScannerViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy nfcScannerViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.hawkeye.ui.scanner.b
        public final Object invoke() {
            return d.s0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<f> nfcViewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.scanner.d$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/scanner/d$a;", "", "<init>", "()V", "Lcom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment$NfcDeviceScannerArguments;", "params", "Lcom/disney/wdpro/hawkeye/ui/scanner/d;", "a", "(Lcom/disney/wdpro/hawkeye/ui/link/scan/HawkeyeScanTabFragment$NfcDeviceScannerArguments;)Lcom/disney/wdpro/hawkeye/ui/scanner/d;", "", d.NFC_DEVICE_SCANNER_DIALOG_FRAGMENT_RESULT_KEY, "Ljava/lang/String;", d.NFC_DEVICE_SCANNER_DIALOG_FRAGMENT_RESULT_VALUE, "NFC_DEVICE_SCANNER_DIALOG_FRAGMENT_PARAMS_KEY", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final d a(@NotNull HawkeyeScanTabFragment.NfcDeviceScannerArguments params) {
            Intrinsics.checkNotNullParameter(params, "params");
            d dVar = new d();
            Bundle bundle = new Bundle();
            bundle.putParcelable(d.NFC_DEVICE_SCANNER_DIALOG_FRAGMENT_PARAMS_KEY, params);
            dVar.setArguments(bundle);
            return dVar;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final class b implements s0, FunctionAdapter {
        private final /* synthetic */ Function1 function;

        b(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.function = function1;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof s0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.function;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.function.invoke(obj);
        }
    }

    private final void initDependencyInjection() {
        com.disney.wdpro.hawkeye.ui.di.l application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.hawkeye.ui.di.HawkeyeUiSubComponentProvider");
        ny.c.a aVarL = application.i().l();
        androidx.appcompat.app.d activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        aVarL.a(new wy.a(activity)).build().a(this);
    }

    private final void initViewModel() {
        l0().w().observe(requireActivity(), new b(new Function1() { // from class: com.disney.wdpro.hawkeye.ui.scanner.c
            public final Object invoke(Object obj) {
                return d.q0(this.a, (f.a) obj);
            }
        }));
        l0().x();
    }

    private final f l0() {
        return (f) this.nfcScannerViewModel.getValue();
    }

    private final androidx.appcompat.app.c o0(r it, HawkeyeScanTabFragment.NfcDeviceScannerArguments arguments) {
        androidx.appcompat.app.c cVarCreate = new androidx.appcompat.app.c.a(it).setTitle(arguments != null ? arguments.getTitle() : null).h(arguments != null ? arguments.getMessage() : null).j(arguments != null ? arguments.getCancelText() : null, new DialogInterface.OnClickListener() { // from class: com.disney.wdpro.hawkeye.ui.scanner.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                d.p0(this.a, dialogInterface, i);
            }
        }).create();
        cVarCreate.setCanceledOnTouchOutside(false);
        Intrinsics.checkNotNullExpressionValue(cVarCreate, "apply(...)");
        return cVarCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p0(d dVar, DialogInterface dialogInterface, int i) {
        dVar.t0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit q0(d dVar, f.a aVar) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(aVar);
        dVar.r0(aVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void r0(f.a result) throws NoWhenBranchMatchedException {
        HawkeyeNfcDeviceScanningResult failed;
        HawkeyeNfcDeviceScanningResult failed2;
        if (result instanceof f.a.DeviceScanned) {
            f.a.DeviceScanned deviceScanned = (f.a.DeviceScanned) result;
            fu.a readerResponse = deviceScanned.getReaderResponse();
            if (readerResponse instanceof fu.a.a) {
                failed = HawkeyeNfcDeviceScanningResult.ScanCancelled.INSTANCE;
            } else if (readerResponse instanceof fu.a.c) {
                if (deviceScanned.getReaderResponse().a().length() == 0) {
                    failed = new HawkeyeNfcDeviceScanningResult.Failed(xy.a.UNKNOWN);
                } else {
                    failed2 = new HawkeyeNfcDeviceScanningResult.ScanSuccessful(new HawkeyeNfcDeviceScanningResult.ScanSuccessful.ScanIdValue.Vid(deviceScanned.getReaderResponse().a()));
                    failed = failed2;
                }
            } else {
                if (!(readerResponse instanceof fu.a.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (deviceScanned.getReaderResponse().a().length() == 0) {
                    failed = new HawkeyeNfcDeviceScanningResult.Failed(xy.a.UNKNOWN);
                } else {
                    failed2 = new HawkeyeNfcDeviceScanningResult.ScanSuccessful(new HawkeyeNfcDeviceScanningResult.ScanSuccessful.ScanIdValue.Pid(deviceScanned.getReaderResponse().a()));
                    failed = failed2;
                }
            }
        } else if (result instanceof f.a.NfcError) {
            failed2 = new HawkeyeNfcDeviceScanningResult.Failed(xy.a.values()[((f.a.NfcError) result).getType().ordinal()]);
            failed = failed2;
        } else {
            if (!Intrinsics.areEqual(result, f.a.c.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            failed = HawkeyeNfcDeviceScanningResult.ScanCancelled.INSTANCE;
        }
        u0(failed);
        dismiss();
        l0().y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f s0(d dVar) {
        return (f) v1.d(dVar, dVar.m0()).a(f.class);
    }

    private final void t0() {
        l0().v();
    }

    private final void u0(HawkeyeNfcDeviceScanningResult scanResult) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(NFC_DEVICE_SCANNER_DIALOG_FRAGMENT_RESULT_VALUE, scanResult);
        Unit unit = Unit.INSTANCE;
        x.a(this, NFC_DEVICE_SCANNER_DIALOG_FRAGMENT_RESULT_KEY, bundle);
    }

    @NotNull
    public final MAViewModelFactory<f> m0() {
        MAViewModelFactory<f> mAViewModelFactory = this.nfcViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("nfcViewModelFactory");
        return null;
    }

    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        Object obj = arguments != null ? arguments.get(NFC_DEVICE_SCANNER_DIALOG_FRAGMENT_PARAMS_KEY) : null;
        HawkeyeScanTabFragment.NfcDeviceScannerArguments nfcDeviceScannerArguments = obj instanceof HawkeyeScanTabFragment.NfcDeviceScannerArguments ? (HawkeyeScanTabFragment.NfcDeviceScannerArguments) obj : null;
        r activity = getActivity();
        if (activity != null) {
            initDependencyInjection();
            initViewModel();
            androidx.appcompat.app.c cVarO0 = o0(activity, nfcDeviceScannerArguments);
            if (cVarO0 != null) {
                return cVarO0;
            }
        }
        throw new IllegalStateException("Activity cannot be null");
    }

    public void onDestroy() {
        l0().y();
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }
}
