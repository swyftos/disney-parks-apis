package com.disney.hkdlcore.viewmodels;

import androidx.lifecycle.r1;
import androidx.lifecycle.u1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.models.ui.ManualInputTextFieldUiState;
import com.disney.hkdlcore.models.ui.ValidateTextResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchGroup;
import kotlin.text.MatchGroupCollection;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import ln0.d0;
import ln0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001@BW\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u001e\b\u0002\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\u00020\u0002*\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u001aJ\r\u0010\u001f\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010\u001aJ\u0015\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0002¢\u0006\u0004\b!\u0010\"R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R*\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u0016\u0010%\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010'\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010&R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00150(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00150+8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0010008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u001f\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0010038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u0015008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00102R\u001d\u00109\u001a\b\u0012\u0004\u0012\u00020\u0015038\u0006¢\u0006\f\n\u0004\b9\u00105\u001a\u0004\b9\u00107R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020:008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u00102R\u001d\u0010<\u001a\b\u0012\u0004\u0012\u00020:038\u0006¢\u0006\f\n\u0004\b<\u00105\u001a\u0004\b=\u00107R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u00102R\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u0002038\u0006¢\u0006\f\n\u0004\b \u00105\u001a\u0004\b?\u00107¨\u0006A"}, d2 = {"Lcom/disney/hkdlcore/viewmodels/ScannerCameraViewModel;", "Landroidx/lifecycle/r1;", C4Constants.LogDomain.DEFAULT, "scannerRegex", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "scannerValidator", "manualInputRegex", "manualInputValidator", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "matchesWithRegex", "(Ljava/lang/String;)Ljava/lang/String;", "qrCode", "validateAndSendQrCodeResult", "(Ljava/lang/String;)Ljava/util/List;", "Lcom/disney/hkdlcore/viewmodels/ScannerCameraState;", "state", C4Constants.LogDomain.DEFAULT, "setCameraState", "(Lcom/disney/hkdlcore/viewmodels/ScannerCameraState;)V", C4Constants.LogDomain.DEFAULT, "isScan", "setIsScanning", "(Z)V", "toggleShowInvalidPrompt", "()V", "Lcom/disney/hkdlcore/models/ui/ValidateTextResult;", "validateText", "()Lcom/disney/hkdlcore/models/ui/ValidateTextResult;", "toggleManualInput", "clearText", "inputText", "onTextChange", "(Ljava/lang/String;)V", "Ljava/lang/String;", "Lkotlin/jvm/functions/Function1;", "isScanning", "Z", "isShowInvalidPrompt", "Lkn0/g;", "_showInvalidPrompt", "Lkn0/g;", "Lln0/i;", "showInvalidPrompt", "Lln0/i;", "getShowInvalidPrompt", "()Lln0/i;", "Lln0/d0;", "_cameraState", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "cameraState", "Lkotlinx/coroutines/flow/StateFlow;", "getCameraState", "()Lkotlinx/coroutines/flow/StateFlow;", "_isShowManualInput", "isShowManualInput", "Lcom/disney/hkdlcore/models/ui/ManualInputTextFieldUiState;", "_inputTextFieldUiState", "inputTextFieldUiState", "getInputTextFieldUiState", "_inputText", "getInputText", "Companion", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ScannerCameraViewModel extends r1 {
    private final d0<ScannerCameraState> _cameraState;
    private final d0<String> _inputText;
    private final d0<ManualInputTextFieldUiState> _inputTextFieldUiState;
    private final d0<Boolean> _isShowManualInput;
    private final kn0.g<Boolean> _showInvalidPrompt;
    private final StateFlow<ScannerCameraState> cameraState;
    private final StateFlow<String> inputText;
    private final StateFlow<ManualInputTextFieldUiState> inputTextFieldUiState;
    private boolean isScanning;
    private boolean isShowInvalidPrompt;
    private final StateFlow<Boolean> isShowManualInput;
    private final String manualInputRegex;
    private final Function1<String, String> manualInputValidator;
    private final String scannerRegex;
    private final Function1<String, List<String>> scannerValidator;
    private final ln0.i<Boolean> showInvalidPrompt;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J]\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u001e\b\u0002\u0010\b\u001a\u0018\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0007\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/hkdlcore/viewmodels/ScannerCameraViewModel$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "scannerRegex", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "scannerValidator", "manualInputRegex", "manualInputValidator", "Landroidx/lifecycle/u1$c;", "Factory", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/u1$c;", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nScannerCameraViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScannerCameraViewModel.kt\ncom/disney/hkdlcore/viewmodels/ScannerCameraViewModel$Companion\n+ 2 InitializerViewModelFactory.kt\nandroidx/lifecycle/viewmodel/InitializerViewModelFactoryKt\n*L\n1#1,174:1\n32#2:175\n69#2,2:176\n*S KotlinDebug\n*F\n+ 1 ScannerCameraViewModel.kt\ncom/disney/hkdlcore/viewmodels/ScannerCameraViewModel$Companion\n*L\n29#1:175\n30#1:176,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ u1.c Factory$default(Companion companion, String str, Function1 function1, String str2, Function1 function2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = null;
            }
            if ((i & 2) != 0) {
                function1 = null;
            }
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                function2 = null;
            }
            return companion.Factory(str, function1, str2, function2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ScannerCameraViewModel Factory$lambda$0$0(String str, Function1 function1, String str2, Function1 function2, t5.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "$this$initializer");
            return new ScannerCameraViewModel(str, function1, str2, function2);
        }

        public final u1.c Factory(final String scannerRegex, final Function1<? super String, ? extends List<String>> scannerValidator, final String manualInputRegex, final Function1<? super String, String> manualInputValidator) {
            t5.c cVar = new t5.c();
            cVar.a(Reflection.getOrCreateKotlinClass(ScannerCameraViewModel.class), new Function1() { // from class: com.disney.hkdlcore.viewmodels.m
                public final Object invoke(Object obj) {
                    return ScannerCameraViewModel.Companion.Factory$lambda$0$0(scannerRegex, scannerValidator, manualInputRegex, manualInputValidator, (t5.a) obj);
                }
            });
            return cVar.b();
        }

        private Companion() {
        }
    }

    public ScannerCameraViewModel() {
        this(null, null, null, null, 15, null);
    }

    private final String matchesWithRegex(String str) {
        Object obj;
        String value;
        String str2 = this.manualInputRegex;
        Object obj2 = C4Constants.LogDomain.DEFAULT;
        if (str2 == null) {
            return C4Constants.LogDomain.DEFAULT;
        }
        try {
            Result.Companion companion = Result.Companion;
            Function1<String, String> function1 = this.manualInputValidator;
            if (function1 == null || (value = (String) function1.invoke(str)) == null) {
                MatchResult matchResultFind$default = Regex.find$default(new Regex(this.manualInputRegex, RegexOption.IGNORE_CASE), str, 0, 2, (Object) null);
                value = matchResultFind$default != null ? matchResultFind$default.getValue() : null;
                if (value == null) {
                    value = C4Constants.LogDomain.DEFAULT;
                }
            }
            obj = Result.constructor-impl(value);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (!Result.isFailure-impl(obj)) {
            obj2 = obj;
        }
        return (String) obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MatchGroupCollection validateAndSendQrCodeResult$lambda$0$0(MatchResult matchResult) {
        Intrinsics.checkNotNullParameter(matchResult, "it");
        return matchResult.getGroups();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String validateAndSendQrCodeResult$lambda$0$1(MatchGroup matchGroup) {
        if (matchGroup != null) {
            return matchGroup.getValue();
        }
        return null;
    }

    public final void clearText() {
        this._inputText.h(C4Constants.LogDomain.DEFAULT);
    }

    public final StateFlow<ScannerCameraState> getCameraState() {
        return this.cameraState;
    }

    public final StateFlow<String> getInputText() {
        return this.inputText;
    }

    public final StateFlow<ManualInputTextFieldUiState> getInputTextFieldUiState() {
        return this.inputTextFieldUiState;
    }

    public final ln0.i<Boolean> getShowInvalidPrompt() {
        return this.showInvalidPrompt;
    }

    public final StateFlow<Boolean> isShowManualInput() {
        return this.isShowManualInput;
    }

    public final void onTextChange(String inputText) {
        Intrinsics.checkNotNullParameter(inputText, "inputText");
        this._inputText.h(inputText);
    }

    public final void setCameraState(ScannerCameraState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this._cameraState.h(state);
    }

    public final void setIsScanning(boolean isScan) {
        this.isScanning = isScan;
    }

    public final void toggleManualInput() {
        d0<Boolean> d0Var = this._isShowManualInput;
        d0Var.h(Boolean.valueOf(!((Boolean) d0Var.getValue()).booleanValue()));
        if (((Boolean) this._isShowManualInput.getValue()).booleanValue()) {
            return;
        }
        clearText();
        this._inputTextFieldUiState.h(new ManualInputTextFieldUiState.NormalState(0, null, 3, null));
    }

    public final void toggleShowInvalidPrompt() {
        this._showInvalidPrompt.d(Boolean.valueOf(!this.isShowInvalidPrompt));
        this.isShowInvalidPrompt = !this.isShowInvalidPrompt;
    }

    public final List<String> validateAndSendQrCodeResult(String qrCode) {
        Object obj;
        List list;
        Intrinsics.checkNotNullParameter(qrCode, "qrCode");
        if (this.isScanning) {
            return CollectionsKt.emptyList();
        }
        this.isScanning = true;
        String str = this.scannerRegex;
        if (str == null || StringsKt.isBlank(str)) {
            this.isScanning = false;
            return CollectionsKt.emptyList();
        }
        try {
            Result.Companion companion = Result.Companion;
            Function1<String, List<String>> function1 = this.scannerValidator;
            if (function1 == null || (list = (List) function1.invoke(qrCode)) == null) {
                list = SequencesKt.toList(SequencesKt.map(SequencesKt.flattenSequenceOfIterable(SequencesKt.map(Regex.findAll$default(new Regex(str, RegexOption.IGNORE_CASE), qrCode, 0, 2, (Object) null), new Function1() { // from class: com.disney.hkdlcore.viewmodels.k
                    public final Object invoke(Object obj2) {
                        return ScannerCameraViewModel.validateAndSendQrCodeResult$lambda$0$0((MatchResult) obj2);
                    }
                })), new Function1() { // from class: com.disney.hkdlcore.viewmodels.l
                    public final Object invoke(Object obj2) {
                        return ScannerCameraViewModel.validateAndSendQrCodeResult$lambda$0$1((MatchGroup) obj2);
                    }
                }));
            }
            obj = Result.constructor-impl(list);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        List list2 = (List) obj;
        List<String> listFilterNotNull = list2 != null ? CollectionsKt.filterNotNull(list2) : null;
        List<String> list3 = listFilterNotNull;
        if (list3 != null && !list3.isEmpty()) {
            return listFilterNotNull;
        }
        toggleShowInvalidPrompt();
        return CollectionsKt.emptyList();
    }

    public final ValidateTextResult validateText() {
        String str;
        String strMatchesWithRegex = matchesWithRegex((String) this._inputText.getValue());
        Object errorState = (((CharSequence) this._inputText.getValue()).length() == 0 || strMatchesWithRegex.length() == 0 || (str = this.manualInputRegex) == null || str.length() == 0) ? new ManualInputTextFieldUiState.ErrorState(false, 0, 3, null) : new ManualInputTextFieldUiState.NormalState(0, strMatchesWithRegex, 1, null);
        this._inputTextFieldUiState.h(errorState);
        return errorState instanceof ManualInputTextFieldUiState.NormalState ? new ValidateTextResult(true, strMatchesWithRegex) : new ValidateTextResult(false, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ScannerCameraViewModel(String str, Function1<? super String, ? extends List<String>> function1, String str2, Function1<? super String, String> function2) {
        this.scannerRegex = str;
        this.scannerValidator = function1;
        this.manualInputRegex = str2;
        this.manualInputValidator = function2;
        kn0.g<Boolean> gVarB = kn0.j.b(-2, (kn0.a) null, (Function1) null, 6, (Object) null);
        this._showInvalidPrompt = gVarB;
        this.showInvalidPrompt = ln0.k.W(gVarB);
        d0<ScannerCameraState> d0VarA = s0.a((Object) null);
        this._cameraState = d0VarA;
        this.cameraState = ln0.k.c(d0VarA);
        d0<Boolean> d0VarA2 = s0.a(Boolean.FALSE);
        this._isShowManualInput = d0VarA2;
        this.isShowManualInput = ln0.k.c(d0VarA2);
        d0<ManualInputTextFieldUiState> d0VarA3 = s0.a(new ManualInputTextFieldUiState.NormalState(0, null, 3, null));
        this._inputTextFieldUiState = d0VarA3;
        this.inputTextFieldUiState = ln0.k.c(d0VarA3);
        d0<String> d0VarA4 = s0.a(C4Constants.LogDomain.DEFAULT);
        this._inputText = d0VarA4;
        this.inputText = ln0.k.c(d0VarA4);
    }

    public /* synthetic */ ScannerCameraViewModel(String str, Function1 function1, String str2, Function1 function2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : function1, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : function2);
    }
}
