package com.disney.hkdlcore.views.scanner;

import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.layout.y3;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.databinding.HyperionTextFieldBinding;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.ManualInputAccessibility;
import com.disney.hkdlcore.models.ui.ManualInputDisplayModel;
import com.disney.hkdlcore.models.ui.ManualInputTextFieldUiState;
import com.disney.hkdlcore.models.ui.ValidateTextResult;
import com.disney.hkdlcore.viewmodels.ScannerCameraViewModel;
import com.disney.hkdlcore.views.components.HyperionTextField;
import com.disney.wdpro.support.views.HyperionButton;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.textfield.TextInputEditText;
import g1.a9;
import g1.af;
import g1.j9;
import g1.mc;
import g3.z2;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.n3;
import k1.o1;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aW\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0002\u0010\f\u001aa\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010\u0013\u001a1\u0010\u0014\u001a\u00020\u00012\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00112\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0018\u001a_\u0010\u0019\u001a\u00020\u0001*\u00020\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u00112\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00010\nH\u0003¢\u0006\u0002\u0010 \u001a\r\u0010!\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\"¨\u0006#²\u0006\n\u0010$\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002"}, d2 = {"ManualInputBottomSheet", C4Constants.LogDomain.DEFAULT, "viewModel", "Lcom/disney/hkdlcore/viewmodels/ScannerCameraViewModel;", "displayModel", "Lcom/disney/hkdlcore/models/ui/ManualInputDisplayModel;", "onClickInfoText", "Lkotlin/Function0;", "onDismissRequest", "onClickApplyButton", "Lkotlin/Function1;", "Lcom/disney/hkdlcore/models/ui/ValidateTextResult;", "(Lcom/disney/hkdlcore/viewmodels/ScannerCameraViewModel;Lcom/disney/hkdlcore/models/ui/ManualInputDisplayModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ManualInputBottomSheetContent", "inputTextFieldUiState", "Lcom/disney/hkdlcore/models/ui/ManualInputTextFieldUiState;", "inputText", C4Constants.LogDomain.DEFAULT, "onTextChange", "(Lcom/disney/hkdlcore/models/ui/ManualInputTextFieldUiState;Lcom/disney/hkdlcore/models/ui/ManualInputDisplayModel;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "InfoSession", "modifier", "Landroidx/compose/ui/Modifier;", "infoText", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Composable", "inputType", C4Constants.LogDomain.DEFAULT, "textFieldLabel", "textFieldInvalidText", "accessibility", "Lcom/disney/hkdlcore/models/ui/ManualInputAccessibility;", "(Lcom/disney/hkdlcore/models/ui/ManualInputTextFieldUiState;Landroidx/compose/ui/Modifier;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/disney/hkdlcore/models/ui/ManualInputAccessibility;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PreviewManualInputBottomSheet", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-core-lib_release", "inputTextState"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nManualInputBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManualInputBottomSheet.kt\ncom/disney/hkdlcore/views/scanner/ManualInputBottomSheetKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 11 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,319:1\n1282#2,6:320\n1282#2,6:326\n1282#2,6:332\n1282#2,6:338\n1282#2,6:382\n1282#2,6:390\n1282#2,6:400\n1282#2,6:449\n1282#2,6:455\n1282#2,6:461\n1282#2,6:467\n1282#2,6:473\n1282#2,6:479\n1282#2,6:487\n1282#2,6:493\n1282#2,6:500\n1282#2,6:508\n87#3:344\n84#3,9:345\n94#3:399\n80#4,6:354\n87#4,3:369\n90#4,2:378\n94#4:398\n80#4,6:416\n87#4,3:431\n90#4,2:440\n94#4:447\n391#5,9:360\n400#5:380\n401#5,2:396\n391#5,9:422\n400#5:442\n401#5,2:445\n4360#6,6:372\n4360#6,6:434\n113#7:381\n113#7:388\n113#7:389\n118#7:443\n113#7:444\n113#7:506\n113#7:507\n113#7:514\n99#8:406\n96#8,9:407\n106#8:448\n85#9:485\n85#9:486\n1#10:499\n48#11,19:515\n84#11,3:534\n*S KotlinDebug\n*F\n+ 1 ManualInputBottomSheet.kt\ncom/disney/hkdlcore/views/scanner/ManualInputBottomSheetKt\n*L\n68#1:320,6\n78#1:326,6\n103#1:332,6\n104#1:338,6\n114#1:382,6\n192#1:390,6\n216#1:400,6\n247#1:449,6\n250#1:455,6\n251#1:461,6\n253#1:467,6\n263#1:473,6\n279#1:479,6\n88#1:487,6\n92#1:493,6\n118#1:500,6\n136#1:508,6\n106#1:344\n106#1:345,9\n106#1:399\n106#1:354,6\n106#1:369,3\n106#1:378,2\n106#1:398\n213#1:416,6\n213#1:431,3\n213#1:440,2\n213#1:447\n106#1:360,9\n106#1:380\n106#1:396,2\n213#1:422,9\n213#1:442\n213#1:445,2\n106#1:372,6\n213#1:434,6\n113#1:381\n185#1:388\n186#1:389\n221#1:443\n225#1:444\n134#1:506\n135#1:507\n171#1:514\n213#1:406\n213#1:407,9\n213#1:448\n70#1:485\n71#1:486\n295#1:515,19\n295#1:534,3\n*E\n"})
public final class ManualInputBottomSheetKt {
    /* JADX WARN: Code duplicated, block: B:100:0x0126  */
    /* JADX WARN: Code duplicated, block: B:103:0x013a  */
    /* JADX WARN: Code duplicated, block: B:106:0x0150  */
    /* JADX WARN: Code duplicated, block: B:107:0x015a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0174  */
    /* JADX WARN: Code duplicated, block: B:111:0x0177  */
    /* JADX WARN: Code duplicated, block: B:114:0x017e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0181  */
    /* JADX WARN: Code duplicated, block: B:118:0x018a  */
    /* JADX WARN: Code duplicated, block: B:119:0x018d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0195  */
    /* JADX WARN: Code duplicated, block: B:124:0x019b  */
    /* JADX WARN: Code duplicated, block: B:127:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:128:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:136:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:140:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:145:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:148:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:150:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:153:0x020d  */
    /* JADX WARN: Code duplicated, block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0042  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x0076  */
    /* JADX WARN: Code duplicated, block: B:48:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:94:0x0109  */
    /* JADX WARN: Code duplicated, block: B:97:0x0111  */
    private static final void Composable(final ManualInputTextFieldUiState manualInputTextFieldUiState, Modifier modifier, String str, final int i, final String str2, final String str3, ManualInputAccessibility manualInputAccessibility, Function1<? super String, Unit> function1, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        String str4;
        int i6;
        int i7;
        ManualInputAccessibility manualInputAccessibility2;
        int i8;
        int i9;
        int i10;
        boolean z;
        final Function1<? super String, Unit> function2;
        final Modifier modifier3;
        final ManualInputAccessibility manualInputAccessibility3;
        final String str5;
        d3 d3VarF;
        Modifier modifier4;
        final String str6;
        final ManualInputAccessibility manualInputAccessibility4;
        final Function1<? super String, Unit> function3;
        Object objO;
        Composer.a aVar;
        final o1 o1Var;
        Object objO2;
        androidx.compose.ui.focus.k kVar;
        Object objO3;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objO4;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objO5;
        Object objO6;
        int i11;
        int i12;
        int i13;
        Composer composerD = composer.D(208915086);
        if ((i2 & 6) == 0) {
            i4 = (composerD.changed(manualInputTextFieldUiState) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i14 = i3 & 1;
        if (i14 == 0) {
            if ((i2 & 48) == 0) {
                modifier2 = modifier;
                i4 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i5 = i3 & 2;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    str4 = str;
                    if (composerD.changed(str4)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                if ((i2 & 3072) == 0) {
                    if (composerD.z(i)) {
                        i13 = 2048;
                    } else {
                        i13 = 1024;
                    }
                    i4 |= i13;
                }
                if ((i2 & 24576) == 0) {
                    if (composerD.changed(str2)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i4 |= i12;
                }
                if ((196608 & i2) == 0) {
                    if (composerD.changed(str3)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i4 |= i11;
                }
                i7 = i3 & 32;
                if (i7 != 0) {
                    i4 |= 1572864;
                    manualInputAccessibility2 = manualInputAccessibility;
                } else {
                    manualInputAccessibility2 = manualInputAccessibility;
                    if ((i2 & 1572864) == 0) {
                        if (composerD.changed(manualInputAccessibility2)) {
                            i8 = 1048576;
                        } else {
                            i8 = 524288;
                        }
                        i4 |= i8;
                    }
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerD.R(function1)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
                if ((i4 & 4793491) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i4 & 1)) {
                    if (i14 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i5 != 0) {
                        str6 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str6 = str4;
                    }
                    if (i7 != 0) {
                        manualInputAccessibility4 = null;
                    } else {
                        manualInputAccessibility4 = manualInputAccessibility2;
                    }
                    if (i9 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.a.a()) {
                            objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.t
                                public final Object invoke(Object obj) {
                                    return ManualInputBottomSheetKt.Composable$lambda$0$0((String) obj);
                                }
                            };
                            composerD.I(objO6);
                        }
                        function3 = (Function1) objO6;
                    } else {
                        function3 = function1;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(208915086, i4, -1, "com.disney.hkdlcore.views.scanner.Composable (ManualInputBottomSheet.kt:247)");
                    }
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = androidx.compose.runtime.d0.i((Object) null, (l3) null, 2, (Object) null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = new androidx.compose.ui.focus.k();
                        composerD.I(objO2);
                    }
                    kVar = (androidx.compose.ui.focus.k) objO2;
                    Unit unit = Unit.INSTANCE;
                    objO3 = composerD.O();
                    if (objO3 == aVar.a()) {
                        objO3 = new ManualInputBottomSheetKt$Composable$2$1(o1Var, kVar, null);
                        composerD.I(objO3);
                    }
                    k1.q0.g(unit, (Function2) objO3, composerD, 6);
                    Modifier modifierA = androidx.compose.ui.focus.l.a(androidx.compose.foundation.q0.b(modifier4, false, (e0.m) null, 3, (Object) null), kVar);
                    if ((57344 & i4) == 16384) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if ((i4 & 7168) == 2048) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z10 = z3 | z2;
                    if ((3670016 & i4) == 1048576) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z5 = z10 | z4;
                    objO4 = composerD.O();
                    if (z5 || objO4 == aVar.a()) {
                        objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.Composable$lambda$4$0(o1Var, str2, i, manualInputAccessibility4, (Context) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function1 function4 = (Function1) objO4;
                    if ((i4 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if ((458752 & i4) == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z11 = z6 | z7;
                    if ((i4 & 896) == 256) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z11 | z8 | ((i4 & 29360128) == 8388608);
                    objO5 = composerD.O();
                    if (z9 || objO5 == aVar.a()) {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.v
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.Composable$lambda$5$0(manualInputTextFieldUiState, str3, str6, function3, (HyperionTextField) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Function1 function5 = (Function1) objO5;
                    ManualInputAccessibility manualInputAccessibility5 = manualInputAccessibility4;
                    Function1<? super String, Unit> function6 = function3;
                    androidx.compose.ui.viewinterop.d.a(function4, modifierA, function5, composerD, 0, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str5 = str6;
                    manualInputAccessibility3 = manualInputAccessibility5;
                    function2 = function6;
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    function2 = function1;
                    modifier3 = modifier2;
                    manualInputAccessibility3 = manualInputAccessibility2;
                    str5 = str4;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.w
                        public final Object invoke(Object obj, Object obj2) {
                            return ManualInputBottomSheetKt.Composable$lambda$6(manualInputTextFieldUiState, modifier3, str5, i, str2, str3, manualInputAccessibility3, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 384;
            str4 = str;
            if ((i2 & 3072) == 0) {
                if (composerD.z(i)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i4 |= i13;
            }
            if ((i2 & 24576) == 0) {
                if (composerD.changed(str2)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i4 |= i12;
            }
            if ((196608 & i2) == 0) {
                if (composerD.changed(str3)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                i4 |= 1572864;
                manualInputAccessibility2 = manualInputAccessibility;
            } else {
                manualInputAccessibility2 = manualInputAccessibility;
                if ((i2 & 1572864) == 0) {
                    if (composerD.changed(manualInputAccessibility2)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i4 |= i8;
                }
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerD.R(function1)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
            if ((i4 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i4 & 1)) {
                if (i14 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i5 != 0) {
                    str6 = C4Constants.LogDomain.DEFAULT;
                } else {
                    str6 = str4;
                }
                if (i7 != 0) {
                    manualInputAccessibility4 = null;
                } else {
                    manualInputAccessibility4 = manualInputAccessibility2;
                }
                if (i9 != 0) {
                    objO6 = composerD.O();
                    if (objO6 == Composer.a.a()) {
                        objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.t
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.Composable$lambda$0$0((String) obj);
                            }
                        };
                        composerD.I(objO6);
                    }
                    function3 = (Function1) objO6;
                } else {
                    function3 = function1;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(208915086, i4, -1, "com.disney.hkdlcore.views.scanner.Composable (ManualInputBottomSheet.kt:247)");
                }
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = androidx.compose.runtime.d0.i((Object) null, (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new androidx.compose.ui.focus.k();
                    composerD.I(objO2);
                }
                kVar = (androidx.compose.ui.focus.k) objO2;
                Unit unit2 = Unit.INSTANCE;
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    objO3 = new ManualInputBottomSheetKt$Composable$2$1(o1Var, kVar, null);
                    composerD.I(objO3);
                }
                k1.q0.g(unit2, (Function2) objO3, composerD, 6);
                Modifier modifierA2 = androidx.compose.ui.focus.l.a(androidx.compose.foundation.q0.b(modifier4, false, (e0.m) null, 3, (Object) null), kVar);
                if ((57344 & i4) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i4 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z12 = z3 | z2;
                if ((3670016 & i4) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z12 | z4;
                objO4 = composerD.O();
                if (z5) {
                    objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.Composable$lambda$4$0(o1Var, str2, i, manualInputAccessibility4, (Context) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.Composable$lambda$4$0(o1Var, str2, i, manualInputAccessibility4, (Context) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                Function1 function7 = (Function1) objO4;
                if ((i4 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((458752 & i4) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z13 = z6 | z7;
                if ((i4 & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z13 | z8 | ((i4 & 29360128) == 8388608);
                objO5 = composerD.O();
                if (z9) {
                    objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.v
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.Composable$lambda$5$0(manualInputTextFieldUiState, str3, str6, function3, (HyperionTextField) obj);
                        }
                    };
                    composerD.I(objO5);
                } else {
                    objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.v
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.Composable$lambda$5$0(manualInputTextFieldUiState, str3, str6, function3, (HyperionTextField) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                Function1 function8 = (Function1) objO5;
                ManualInputAccessibility manualInputAccessibility6 = manualInputAccessibility4;
                Function1<? super String, Unit> function9 = function3;
                androidx.compose.ui.viewinterop.d.a(function7, modifierA2, function8, composerD, 0, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str5 = str6;
                manualInputAccessibility3 = manualInputAccessibility6;
                function2 = function9;
                modifier3 = modifier4;
            } else {
                composerD.r();
                function2 = function1;
                modifier3 = modifier2;
                manualInputAccessibility3 = manualInputAccessibility2;
                str5 = str4;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.w
                    public final Object invoke(Object obj, Object obj2) {
                        return ManualInputBottomSheetKt.Composable$lambda$6(manualInputTextFieldUiState, modifier3, str5, i, str2, str3, manualInputAccessibility3, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 48;
        modifier2 = modifier;
        i5 = i3 & 2;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                str4 = str;
                if (composerD.changed(str4)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            if ((i2 & 3072) == 0) {
                if (composerD.z(i)) {
                    i13 = 2048;
                } else {
                    i13 = 1024;
                }
                i4 |= i13;
            }
            if ((i2 & 24576) == 0) {
                if (composerD.changed(str2)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i4 |= i12;
            }
            if ((196608 & i2) == 0) {
                if (composerD.changed(str3)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i4 |= i11;
            }
            i7 = i3 & 32;
            if (i7 != 0) {
                i4 |= 1572864;
                manualInputAccessibility2 = manualInputAccessibility;
            } else {
                manualInputAccessibility2 = manualInputAccessibility;
                if ((i2 & 1572864) == 0) {
                    if (composerD.changed(manualInputAccessibility2)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i4 |= i8;
                }
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerD.R(function1)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
            if ((i4 & 4793491) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i4 & 1)) {
                if (i14 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i5 != 0) {
                    str6 = C4Constants.LogDomain.DEFAULT;
                } else {
                    str6 = str4;
                }
                if (i7 != 0) {
                    manualInputAccessibility4 = null;
                } else {
                    manualInputAccessibility4 = manualInputAccessibility2;
                }
                if (i9 != 0) {
                    objO6 = composerD.O();
                    if (objO6 == Composer.a.a()) {
                        objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.t
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.Composable$lambda$0$0((String) obj);
                            }
                        };
                        composerD.I(objO6);
                    }
                    function3 = (Function1) objO6;
                } else {
                    function3 = function1;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(208915086, i4, -1, "com.disney.hkdlcore.views.scanner.Composable (ManualInputBottomSheet.kt:247)");
                }
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = androidx.compose.runtime.d0.i((Object) null, (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new androidx.compose.ui.focus.k();
                    composerD.I(objO2);
                }
                kVar = (androidx.compose.ui.focus.k) objO2;
                Unit unit3 = Unit.INSTANCE;
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    objO3 = new ManualInputBottomSheetKt$Composable$2$1(o1Var, kVar, null);
                    composerD.I(objO3);
                }
                k1.q0.g(unit3, (Function2) objO3, composerD, 6);
                Modifier modifierA3 = androidx.compose.ui.focus.l.a(androidx.compose.foundation.q0.b(modifier4, false, (e0.m) null, 3, (Object) null), kVar);
                if ((57344 & i4) == 16384) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((i4 & 7168) == 2048) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z14 = z3 | z2;
                if ((3670016 & i4) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z14 | z4;
                objO4 = composerD.O();
                if (z5) {
                    objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.Composable$lambda$4$0(o1Var, str2, i, manualInputAccessibility4, (Context) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.Composable$lambda$4$0(o1Var, str2, i, manualInputAccessibility4, (Context) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                Function1 function10 = (Function1) objO4;
                if ((i4 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if ((458752 & i4) == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z15 = z6 | z7;
                if ((i4 & 896) == 256) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z15 | z8 | ((i4 & 29360128) == 8388608);
                objO5 = composerD.O();
                if (z9) {
                    objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.v
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.Composable$lambda$5$0(manualInputTextFieldUiState, str3, str6, function3, (HyperionTextField) obj);
                        }
                    };
                    composerD.I(objO5);
                } else {
                    objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.v
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.Composable$lambda$5$0(manualInputTextFieldUiState, str3, str6, function3, (HyperionTextField) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                Function1 function11 = (Function1) objO5;
                ManualInputAccessibility manualInputAccessibility7 = manualInputAccessibility4;
                Function1<? super String, Unit> function12 = function3;
                androidx.compose.ui.viewinterop.d.a(function10, modifierA3, function11, composerD, 0, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str5 = str6;
                manualInputAccessibility3 = manualInputAccessibility7;
                function2 = function12;
                modifier3 = modifier4;
            } else {
                composerD.r();
                function2 = function1;
                modifier3 = modifier2;
                manualInputAccessibility3 = manualInputAccessibility2;
                str5 = str4;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.w
                    public final Object invoke(Object obj, Object obj2) {
                        return ManualInputBottomSheetKt.Composable$lambda$6(manualInputTextFieldUiState, modifier3, str5, i, str2, str3, manualInputAccessibility3, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        str4 = str;
        if ((i2 & 3072) == 0) {
            if (composerD.z(i)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i4 |= i13;
        }
        if ((i2 & 24576) == 0) {
            if (composerD.changed(str2)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i4 |= i12;
        }
        if ((196608 & i2) == 0) {
            if (composerD.changed(str3)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i4 |= i11;
        }
        i7 = i3 & 32;
        if (i7 != 0) {
            i4 |= 1572864;
            manualInputAccessibility2 = manualInputAccessibility;
        } else {
            manualInputAccessibility2 = manualInputAccessibility;
            if ((i2 & 1572864) == 0) {
                if (composerD.changed(manualInputAccessibility2)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i4 |= i8;
            }
        }
        i9 = i3 & 64;
        if (i9 != 0) {
            i4 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (composerD.R(function1)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i4 |= i10;
        }
        if ((i4 & 4793491) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i4 & 1)) {
            if (i14 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (i5 != 0) {
                str6 = C4Constants.LogDomain.DEFAULT;
            } else {
                str6 = str4;
            }
            if (i7 != 0) {
                manualInputAccessibility4 = null;
            } else {
                manualInputAccessibility4 = manualInputAccessibility2;
            }
            if (i9 != 0) {
                objO6 = composerD.O();
                if (objO6 == Composer.a.a()) {
                    objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.t
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.Composable$lambda$0$0((String) obj);
                        }
                    };
                    composerD.I(objO6);
                }
                function3 = (Function1) objO6;
            } else {
                function3 = function1;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(208915086, i4, -1, "com.disney.hkdlcore.views.scanner.Composable (ManualInputBottomSheet.kt:247)");
            }
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = androidx.compose.runtime.d0.i((Object) null, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            o1Var = (o1) objO;
            objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new androidx.compose.ui.focus.k();
                composerD.I(objO2);
            }
            kVar = (androidx.compose.ui.focus.k) objO2;
            Unit unit4 = Unit.INSTANCE;
            objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = new ManualInputBottomSheetKt$Composable$2$1(o1Var, kVar, null);
                composerD.I(objO3);
            }
            k1.q0.g(unit4, (Function2) objO3, composerD, 6);
            Modifier modifierA4 = androidx.compose.ui.focus.l.a(androidx.compose.foundation.q0.b(modifier4, false, (e0.m) null, 3, (Object) null), kVar);
            if ((57344 & i4) == 16384) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i4 & 7168) == 2048) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z16 = z3 | z2;
            if ((3670016 & i4) == 1048576) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z16 | z4;
            objO4 = composerD.O();
            if (z5) {
                objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u
                    public final Object invoke(Object obj) {
                        return ManualInputBottomSheetKt.Composable$lambda$4$0(o1Var, str2, i, manualInputAccessibility4, (Context) obj);
                    }
                };
                composerD.I(objO4);
            } else {
                objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u
                    public final Object invoke(Object obj) {
                        return ManualInputBottomSheetKt.Composable$lambda$4$0(o1Var, str2, i, manualInputAccessibility4, (Context) obj);
                    }
                };
                composerD.I(objO4);
            }
            Function1 function13 = (Function1) objO4;
            if ((i4 & 14) == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            if ((458752 & i4) == 131072) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z17 = z6 | z7;
            if ((i4 & 896) == 256) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = z17 | z8 | ((i4 & 29360128) == 8388608);
            objO5 = composerD.O();
            if (z9) {
                objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.v
                    public final Object invoke(Object obj) {
                        return ManualInputBottomSheetKt.Composable$lambda$5$0(manualInputTextFieldUiState, str3, str6, function3, (HyperionTextField) obj);
                    }
                };
                composerD.I(objO5);
            } else {
                objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.v
                    public final Object invoke(Object obj) {
                        return ManualInputBottomSheetKt.Composable$lambda$5$0(manualInputTextFieldUiState, str3, str6, function3, (HyperionTextField) obj);
                    }
                };
                composerD.I(objO5);
            }
            Function1 function14 = (Function1) objO5;
            ManualInputAccessibility manualInputAccessibility8 = manualInputAccessibility4;
            Function1<? super String, Unit> function15 = function3;
            androidx.compose.ui.viewinterop.d.a(function13, modifierA4, function14, composerD, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            str5 = str6;
            manualInputAccessibility3 = manualInputAccessibility8;
            function2 = function15;
            modifier3 = modifier4;
        } else {
            composerD.r();
            function2 = function1;
            modifier3 = modifier2;
            manualInputAccessibility3 = manualInputAccessibility2;
            str5 = str4;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.w
                public final Object invoke(Object obj, Object obj2) {
                    return ManualInputBottomSheetKt.Composable$lambda$6(manualInputTextFieldUiState, modifier3, str5, i, str2, str3, manualInputAccessibility3, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composable$lambda$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HyperionTextField Composable$lambda$4$0(o1 o1Var, String str, int i, ManualInputAccessibility manualInputAccessibility, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HyperionTextField hyperionTextField = new HyperionTextField(context, null, 0, 6, null);
        hyperionTextField.setHints(str);
        hyperionTextField.setLayoutType(HyperionTextField.LayoutType.NORMAL);
        HyperionTextFieldBinding binding = hyperionTextField.getBinding();
        binding.etContent.setInputType(i);
        binding.layoutAlert.setContentDescription(manualInputAccessibility != null ? manualInputAccessibility.getInputBoxErrorContentDescription() : null);
        binding.etContent.setContentDescription(manualInputAccessibility != null ? manualInputAccessibility.getInputBoxInputContentDescription() : null);
        TextInputEditText textInputEditText = binding.etContent;
        Intrinsics.checkNotNullExpressionValue(textInputEditText, "etContent");
        ViewKt.focusAndShowKeyboard(textInputEditText);
        o1Var.setValue(hyperionTextField);
        return hyperionTextField;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composable$lambda$5$0(ManualInputTextFieldUiState manualInputTextFieldUiState, String str, String str2, final Function1 function1, HyperionTextField hyperionTextField) {
        Intrinsics.checkNotNullParameter(hyperionTextField, "view");
        HyperionTextFieldBinding binding = hyperionTextField.getBinding();
        binding.stateIndicator.setBackgroundColor(androidx.core.content.a.getColor(hyperionTextField.getContext(), manualInputTextFieldUiState.getIndicatorColorId()));
        binding.layoutAlert.setVisibility(manualInputTextFieldUiState.getIsVisibleAlert() ? 0 : 8);
        if (manualInputTextFieldUiState instanceof ManualInputTextFieldUiState.ErrorState) {
            binding.tvError.setText(str);
        }
        TextInputEditText textInputEditText = hyperionTextField.getBinding().etContent;
        textInputEditText.setText(str2);
        textInputEditText.setSelection(str2.length());
        Intrinsics.checkNotNull(textInputEditText);
        textInputEditText.addTextChangedListener(new TextWatcher() { // from class: com.disney.hkdlcore.views.scanner.ManualInputBottomSheetKt$Composable$lambda$5$0$1$$inlined$doAfterTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                function1.invoke(StringsKt.trim(String.valueOf(s)).toString());
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composable$lambda$6(ManualInputTextFieldUiState manualInputTextFieldUiState, Modifier modifier, String str, int i, String str2, String str3, ManualInputAccessibility manualInputAccessibility, Function1 function1, int i2, int i3, Composer composer, int i4) {
        Composable(manualInputTextFieldUiState, modifier, str, i, str2, str3, manualInputAccessibility, function1, composer, k2.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:67:0x0125  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:78:? A[RETURN, SYNTHETIC] */
    private static final void InfoSession(Modifier modifier, final String str, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function0<Unit> function1;
        boolean z;
        Composer composer2;
        final Function0<Unit> function2;
        final Modifier modifier3;
        d3 d3VarF;
        Modifier modifier4;
        final Function0<Unit> function3;
        boolean z2;
        Object objO;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Composer composerD = composer.D(-46551675);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                function1 = function0;
                i3 |= composerD.R(function1) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i4 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i5 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-46551675, i3, -1, "com.disney.hkdlcore.views.scanner.InfoSession (ManualInputBottomSheet.kt:211)");
                }
                if ((i3 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO = composerD.O();
                if (z2 || objO == Composer.a.a()) {
                    objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.o
                        public final Object invoke() {
                            return ManualInputBottomSheetKt.InfoSession$lambda$0$0(function3);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierJ = androidx.compose.foundation.z.j(modifier4, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO, 15, (Object) null);
                modifier2 = modifier4;
                u2.d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.j(), y1.e.a.i(), composerD, 48);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierJ);
                w2.g.a aVar = w2.g.y0;
                function0A = aVar.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarB, aVar.e());
                q3.b(composerA, c0VarI, aVar.g());
                function2B = aVar.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar.f());
                f3 f3Var = f3.a;
                Modifier.a aVar2 = Modifier.a;
                androidx.compose.foundation.d1.c(b3.d.c(R.drawable.ic_det_info_blue, composerD, 0), (String) null, g3.r(aVar2, u3.h.h((float) 17.6d)), (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (androidx.compose.ui.graphics.j0) null, composerD, 432, 120);
                j3.a(g3.w(aVar2, u3.h.h(8)), composerD, 6);
                composer2 = composerD;
                af.g(str, (Modifier) null, b3.a.a(j70.c.hyperion_slate_700, composerD, 0), (i3) null, u3.w.f(16), (k3.y) null, (k3.d0) null, k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, 0L, r3.v.a.b(), false, 1, 0, (Function1) null, (z2) null, composer2, ((i3 >> 3) & 14) | 24576, 24960, 241514);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function2 = function3;
            } else {
                composer2 = composerD;
                composer2.r();
                function2 = function1;
            }
            modifier3 = modifier2;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.p
                    public final Object invoke(Object obj, Object obj2) {
                        return ManualInputBottomSheetKt.InfoSession$lambda$2(modifier3, str, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function1 = function0;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i4 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (i5 != 0) {
                function3 = null;
            } else {
                function3 = function1;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-46551675, i3, -1, "com.disney.hkdlcore.views.scanner.InfoSession (ManualInputBottomSheet.kt:211)");
            }
            if ((i3 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO = composerD.O();
            if (z2) {
                objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.o
                    public final Object invoke() {
                        return ManualInputBottomSheetKt.InfoSession$lambda$0$0(function3);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.o
                    public final Object invoke() {
                        return ManualInputBottomSheetKt.InfoSession$lambda$0$0(function3);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierJ2 = androidx.compose.foundation.z.j(modifier4, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO, 15, (Object) null);
            modifier2 = modifier4;
            u2.d0 d0VarB2 = b3.b(androidx.compose.foundation.layout.i.a.j(), y1.e.a.i(), composerD, 48);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierJ2);
            w2.g.a aVar3 = w2.g.y0;
            function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarB2, aVar3.e());
            q3.b(composerA, c0VarI2, aVar3.g());
            function2B = aVar3.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar3.f());
            f3 f3Var2 = f3.a;
            Modifier.a aVar4 = Modifier.a;
            androidx.compose.foundation.d1.c(b3.d.c(R.drawable.ic_det_info_blue, composerD, 0), (String) null, g3.r(aVar4, u3.h.h((float) 17.6d)), (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (androidx.compose.ui.graphics.j0) null, composerD, 432, 120);
            j3.a(g3.w(aVar4, u3.h.h(8)), composerD, 6);
            composer2 = composerD;
            af.g(str, (Modifier) null, b3.a.a(j70.c.hyperion_slate_700, composerD, 0), (i3) null, u3.w.f(16), (k3.y) null, (k3.d0) null, k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, 0L, r3.v.a.b(), false, 1, 0, (Function1) null, (z2) null, composer2, ((i3 >> 3) & 14) | 24576, 24960, 241514);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function2 = function3;
        } else {
            composer2 = composerD;
            composer2.r();
            function2 = function1;
        }
        modifier3 = modifier2;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.p
                public final Object invoke(Object obj, Object obj2) {
                    return ManualInputBottomSheetKt.InfoSession$lambda$2(modifier3, str, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSession$lambda$0$0(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit InfoSession$lambda$2(Modifier modifier, String str, Function0 function0, int i, int i2, Composer composer, int i3) {
        InfoSession(modifier, str, function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:34:0x0061  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:76:0x0101  */
    /* JADX WARN: Code duplicated, block: B:78:0x0109  */
    /* JADX WARN: Code duplicated, block: B:81:0x014a  */
    /* JADX WARN: Code duplicated, block: B:83:0x0151  */
    /* JADX WARN: Code duplicated, block: B:86:0x015f  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final void ManualInputBottomSheet(final ScannerCameraViewModel scannerCameraViewModel, final ManualInputDisplayModel manualInputDisplayModel, Function0<Unit> function0, Function0<Unit> function1, Function1<? super ValidateTextResult, Unit> function2, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function3;
        int i4;
        Function0<Unit> function4;
        int i5;
        int i6;
        Function1<? super ValidateTextResult, Unit> function5;
        int i7;
        boolean z;
        Composer composer2;
        final Function0<Unit> function6;
        final Function0<Unit> function7;
        final Function1<? super ValidateTextResult, Unit> function8;
        d3 d3VarF;
        final Function0<Unit> function9;
        final Function0<Unit> function10;
        boolean zR;
        Object objO;
        Object objO2;
        Intrinsics.checkNotNullParameter(scannerCameraViewModel, "viewModel");
        Intrinsics.checkNotNullParameter(manualInputDisplayModel, "displayModel");
        Composer composerD = composer.D(1072243088);
        if ((i & 6) == 0) {
            i3 = (composerD.R(scannerCameraViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(manualInputDisplayModel) ? 32 : 16;
        }
        int i8 = i2 & 4;
        if (i8 == 0) {
            if ((i & 384) == 0) {
                function3 = function0;
                i3 |= composerD.R(function3) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function4 = function1;
                    if (composerD.R(function4)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        function5 = function2;
                        if (composerD.R(function5)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 9363) != 9362) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerD.g(z, i3 & 1)) {
                        if (i8 != 0) {
                            function9 = null;
                        } else {
                            function9 = function3;
                        }
                        if (i4 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i6 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.x
                                    public final Object invoke(Object obj) {
                                        return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$0$0((ValidateTextResult) obj);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function5 = (Function1) objO2;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1072243088, i3, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheet (ManualInputBottomSheet.kt:68)");
                        }
                        final n3 n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputTextFieldUiState(), (CoroutineContext) null, composerD, 0, 1);
                        final n3 n3VarA2 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputText(), (CoroutineContext) null, composerD, 0, 1);
                        mc mcVarT = a9.T(true, (Function1) null, composerD, 6, 2);
                        long jA = b3.a.a(R.color.white, composerD, 0);
                        long jA2 = b3.a.a(R.color.white, composerD, 0);
                        zR = composerD.R(scannerCameraViewModel) | ((i3 & 7168) == 2048);
                        objO = composerD.O();
                        if (zR || objO == Composer.a.a()) {
                            objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.y
                                public final Object invoke() {
                                    return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$3$0(function10, scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO);
                        }
                        final Function1<? super ValidateTextResult, Unit> function11 = function5;
                        Function0<Unit> function12 = function10;
                        composer2 = composerD;
                        a9.s((Function0) objO, (Modifier) null, mcVarT, BitmapDescriptorFactory.HUE_RED, false, (x1) null, jA, jA2, BitmapDescriptorFactory.HUE_RED, 0L, (Function2) null, (Function2) null, (j9) null, s1.v.e(27038190, true, new Function3() { // from class: com.disney.hkdlcore.views.scanner.b
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$4(manualInputDisplayModel, function9, scannerCameraViewModel, function11, n3VarA, n3VarA2, (androidx.compose.foundation.layout.e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composer2, 0, 3072, 7994);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function6 = function9;
                        function8 = function11;
                        function7 = function12;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        function6 = function3;
                        function7 = function4;
                        function8 = function5;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.c
                            public final Object invoke(Object obj, Object obj2) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$5(scannerCameraViewModel, manualInputDisplayModel, function6, function7, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                function5 = function2;
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i8 != 0) {
                        function9 = null;
                    } else {
                        function9 = function3;
                    }
                    if (i4 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i6 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.x
                                public final Object invoke(Object obj) {
                                    return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$0$0((ValidateTextResult) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1072243088, i3, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheet (ManualInputBottomSheet.kt:68)");
                    }
                    final n3 n3VarA3 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputTextFieldUiState(), (CoroutineContext) null, composerD, 0, 1);
                    final n3 n3VarA4 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputText(), (CoroutineContext) null, composerD, 0, 1);
                    mc mcVarT2 = a9.T(true, (Function1) null, composerD, 6, 2);
                    long jA3 = b3.a.a(R.color.white, composerD, 0);
                    long jA4 = b3.a.a(R.color.white, composerD, 0);
                    zR = composerD.R(scannerCameraViewModel) | ((i3 & 7168) == 2048);
                    objO = composerD.O();
                    if (zR) {
                        objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.y
                            public final Object invoke() {
                                return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$3$0(function10, scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.y
                            public final Object invoke() {
                                return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$3$0(function10, scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO);
                    }
                    final Function1 function13 = function5;
                    Function0<Unit> function14 = function10;
                    composer2 = composerD;
                    a9.s((Function0) objO, (Modifier) null, mcVarT2, BitmapDescriptorFactory.HUE_RED, false, (x1) null, jA3, jA4, BitmapDescriptorFactory.HUE_RED, 0L, (Function2) null, (Function2) null, (j9) null, s1.v.e(27038190, true, new Function3() { // from class: com.disney.hkdlcore.views.scanner.b
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$4(manualInputDisplayModel, function9, scannerCameraViewModel, function13, n3VarA3, n3VarA4, (androidx.compose.foundation.layout.e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composer2, 0, 3072, 7994);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function9;
                    function8 = function13;
                    function7 = function14;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function6 = function3;
                    function7 = function4;
                    function8 = function5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.c
                        public final Object invoke(Object obj, Object obj2) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$5(scannerCameraViewModel, manualInputDisplayModel, function6, function7, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function4 = function1;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function5 = function2;
                    if (composerD.R(function5)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i8 != 0) {
                        function9 = null;
                    } else {
                        function9 = function3;
                    }
                    if (i4 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i6 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.x
                                public final Object invoke(Object obj) {
                                    return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$0$0((ValidateTextResult) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1072243088, i3, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheet (ManualInputBottomSheet.kt:68)");
                    }
                    final n3 n3VarA5 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputTextFieldUiState(), (CoroutineContext) null, composerD, 0, 1);
                    final n3 n3VarA6 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputText(), (CoroutineContext) null, composerD, 0, 1);
                    mc mcVarT3 = a9.T(true, (Function1) null, composerD, 6, 2);
                    long jA5 = b3.a.a(R.color.white, composerD, 0);
                    long jA6 = b3.a.a(R.color.white, composerD, 0);
                    zR = composerD.R(scannerCameraViewModel) | ((i3 & 7168) == 2048);
                    objO = composerD.O();
                    if (zR) {
                        objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.y
                            public final Object invoke() {
                                return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$3$0(function10, scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.y
                            public final Object invoke() {
                                return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$3$0(function10, scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO);
                    }
                    final Function1 function15 = function5;
                    Function0<Unit> function16 = function10;
                    composer2 = composerD;
                    a9.s((Function0) objO, (Modifier) null, mcVarT3, BitmapDescriptorFactory.HUE_RED, false, (x1) null, jA5, jA6, BitmapDescriptorFactory.HUE_RED, 0L, (Function2) null, (Function2) null, (j9) null, s1.v.e(27038190, true, new Function3() { // from class: com.disney.hkdlcore.views.scanner.b
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$4(manualInputDisplayModel, function9, scannerCameraViewModel, function15, n3VarA5, n3VarA6, (androidx.compose.foundation.layout.e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composer2, 0, 3072, 7994);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function9;
                    function8 = function15;
                    function7 = function16;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function6 = function3;
                    function7 = function4;
                    function8 = function5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.c
                        public final Object invoke(Object obj, Object obj2) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$5(scannerCameraViewModel, manualInputDisplayModel, function6, function7, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function5 = function2;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i8 != 0) {
                    function9 = null;
                } else {
                    function9 = function3;
                }
                if (i4 != 0) {
                    function10 = null;
                } else {
                    function10 = function4;
                }
                if (i6 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.x
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$0$0((ValidateTextResult) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function1) objO2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1072243088, i3, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheet (ManualInputBottomSheet.kt:68)");
                }
                final n3 n3VarA7 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputTextFieldUiState(), (CoroutineContext) null, composerD, 0, 1);
                final n3 n3VarA8 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputText(), (CoroutineContext) null, composerD, 0, 1);
                mc mcVarT4 = a9.T(true, (Function1) null, composerD, 6, 2);
                long jA7 = b3.a.a(R.color.white, composerD, 0);
                long jA8 = b3.a.a(R.color.white, composerD, 0);
                zR = composerD.R(scannerCameraViewModel) | ((i3 & 7168) == 2048);
                objO = composerD.O();
                if (zR) {
                    objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.y
                        public final Object invoke() {
                            return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$3$0(function10, scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.y
                        public final Object invoke() {
                            return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$3$0(function10, scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO);
                }
                final Function1 function17 = function5;
                Function0<Unit> function18 = function10;
                composer2 = composerD;
                a9.s((Function0) objO, (Modifier) null, mcVarT4, BitmapDescriptorFactory.HUE_RED, false, (x1) null, jA7, jA8, BitmapDescriptorFactory.HUE_RED, 0L, (Function2) null, (Function2) null, (j9) null, s1.v.e(27038190, true, new Function3() { // from class: com.disney.hkdlcore.views.scanner.b
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$4(manualInputDisplayModel, function9, scannerCameraViewModel, function17, n3VarA7, n3VarA8, (androidx.compose.foundation.layout.e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composer2, 0, 3072, 7994);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function9;
                function8 = function17;
                function7 = function18;
            } else {
                composer2 = composerD;
                composer2.r();
                function6 = function3;
                function7 = function4;
                function8 = function5;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.c
                    public final Object invoke(Object obj, Object obj2) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$5(scannerCameraViewModel, manualInputDisplayModel, function6, function7, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function3 = function0;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function4 = function1;
                if (composerD.R(function4)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    function5 = function2;
                    if (composerD.R(function5)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i8 != 0) {
                        function9 = null;
                    } else {
                        function9 = function3;
                    }
                    if (i4 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i6 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.x
                                public final Object invoke(Object obj) {
                                    return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$0$0((ValidateTextResult) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        function5 = (Function1) objO2;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1072243088, i3, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheet (ManualInputBottomSheet.kt:68)");
                    }
                    final n3 n3VarA9 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputTextFieldUiState(), (CoroutineContext) null, composerD, 0, 1);
                    final n3 n3VarA10 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputText(), (CoroutineContext) null, composerD, 0, 1);
                    mc mcVarT5 = a9.T(true, (Function1) null, composerD, 6, 2);
                    long jA9 = b3.a.a(R.color.white, composerD, 0);
                    long jA10 = b3.a.a(R.color.white, composerD, 0);
                    zR = composerD.R(scannerCameraViewModel) | ((i3 & 7168) == 2048);
                    objO = composerD.O();
                    if (zR) {
                        objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.y
                            public final Object invoke() {
                                return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$3$0(function10, scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.y
                            public final Object invoke() {
                                return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$3$0(function10, scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO);
                    }
                    final Function1 function19 = function5;
                    Function0<Unit> function110 = function10;
                    composer2 = composerD;
                    a9.s((Function0) objO, (Modifier) null, mcVarT5, BitmapDescriptorFactory.HUE_RED, false, (x1) null, jA9, jA10, BitmapDescriptorFactory.HUE_RED, 0L, (Function2) null, (Function2) null, (j9) null, s1.v.e(27038190, true, new Function3() { // from class: com.disney.hkdlcore.views.scanner.b
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$4(manualInputDisplayModel, function9, scannerCameraViewModel, function19, n3VarA9, n3VarA10, (androidx.compose.foundation.layout.e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composer2, 0, 3072, 7994);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function6 = function9;
                    function8 = function19;
                    function7 = function110;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    function6 = function3;
                    function7 = function4;
                    function8 = function5;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.c
                        public final Object invoke(Object obj, Object obj2) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$5(scannerCameraViewModel, manualInputDisplayModel, function6, function7, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            function5 = function2;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i8 != 0) {
                    function9 = null;
                } else {
                    function9 = function3;
                }
                if (i4 != 0) {
                    function10 = null;
                } else {
                    function10 = function4;
                }
                if (i6 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.x
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$0$0((ValidateTextResult) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function1) objO2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1072243088, i3, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheet (ManualInputBottomSheet.kt:68)");
                }
                final n3 n3VarA11 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputTextFieldUiState(), (CoroutineContext) null, composerD, 0, 1);
                final n3 n3VarA12 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputText(), (CoroutineContext) null, composerD, 0, 1);
                mc mcVarT6 = a9.T(true, (Function1) null, composerD, 6, 2);
                long jA11 = b3.a.a(R.color.white, composerD, 0);
                long jA12 = b3.a.a(R.color.white, composerD, 0);
                zR = composerD.R(scannerCameraViewModel) | ((i3 & 7168) == 2048);
                objO = composerD.O();
                if (zR) {
                    objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.y
                        public final Object invoke() {
                            return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$3$0(function10, scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.y
                        public final Object invoke() {
                            return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$3$0(function10, scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO);
                }
                final Function1 function111 = function5;
                Function0<Unit> function112 = function10;
                composer2 = composerD;
                a9.s((Function0) objO, (Modifier) null, mcVarT6, BitmapDescriptorFactory.HUE_RED, false, (x1) null, jA11, jA12, BitmapDescriptorFactory.HUE_RED, 0L, (Function2) null, (Function2) null, (j9) null, s1.v.e(27038190, true, new Function3() { // from class: com.disney.hkdlcore.views.scanner.b
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$4(manualInputDisplayModel, function9, scannerCameraViewModel, function111, n3VarA11, n3VarA12, (androidx.compose.foundation.layout.e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composer2, 0, 3072, 7994);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function9;
                function8 = function111;
                function7 = function112;
            } else {
                composer2 = composerD;
                composer2.r();
                function6 = function3;
                function7 = function4;
                function8 = function5;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.c
                    public final Object invoke(Object obj, Object obj2) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$5(scannerCameraViewModel, manualInputDisplayModel, function6, function7, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function4 = function1;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                function5 = function2;
                if (composerD.R(function5)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i8 != 0) {
                    function9 = null;
                } else {
                    function9 = function3;
                }
                if (i4 != 0) {
                    function10 = null;
                } else {
                    function10 = function4;
                }
                if (i6 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.x
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$0$0((ValidateTextResult) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    function5 = (Function1) objO2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1072243088, i3, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheet (ManualInputBottomSheet.kt:68)");
                }
                final n3 n3VarA13 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputTextFieldUiState(), (CoroutineContext) null, composerD, 0, 1);
                final n3 n3VarA14 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputText(), (CoroutineContext) null, composerD, 0, 1);
                mc mcVarT7 = a9.T(true, (Function1) null, composerD, 6, 2);
                long jA13 = b3.a.a(R.color.white, composerD, 0);
                long jA14 = b3.a.a(R.color.white, composerD, 0);
                zR = composerD.R(scannerCameraViewModel) | ((i3 & 7168) == 2048);
                objO = composerD.O();
                if (zR) {
                    objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.y
                        public final Object invoke() {
                            return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$3$0(function10, scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.y
                        public final Object invoke() {
                            return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$3$0(function10, scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO);
                }
                final Function1 function113 = function5;
                Function0<Unit> function114 = function10;
                composer2 = composerD;
                a9.s((Function0) objO, (Modifier) null, mcVarT7, BitmapDescriptorFactory.HUE_RED, false, (x1) null, jA13, jA14, BitmapDescriptorFactory.HUE_RED, 0L, (Function2) null, (Function2) null, (j9) null, s1.v.e(27038190, true, new Function3() { // from class: com.disney.hkdlcore.views.scanner.b
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$4(manualInputDisplayModel, function9, scannerCameraViewModel, function113, n3VarA13, n3VarA14, (androidx.compose.foundation.layout.e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composer2, 0, 3072, 7994);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function6 = function9;
                function8 = function113;
                function7 = function114;
            } else {
                composer2 = composerD;
                composer2.r();
                function6 = function3;
                function7 = function4;
                function8 = function5;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.c
                    public final Object invoke(Object obj, Object obj2) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$5(scannerCameraViewModel, manualInputDisplayModel, function6, function7, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        function5 = function2;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i8 != 0) {
                function9 = null;
            } else {
                function9 = function3;
            }
            if (i4 != 0) {
                function10 = null;
            } else {
                function10 = function4;
            }
            if (i6 != 0) {
                objO2 = composerD.O();
                if (objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.x
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$0$0((ValidateTextResult) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                function5 = (Function1) objO2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1072243088, i3, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheet (ManualInputBottomSheet.kt:68)");
            }
            final n3 n3VarA15 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputTextFieldUiState(), (CoroutineContext) null, composerD, 0, 1);
            final n3 n3VarA16 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getInputText(), (CoroutineContext) null, composerD, 0, 1);
            mc mcVarT8 = a9.T(true, (Function1) null, composerD, 6, 2);
            long jA15 = b3.a.a(R.color.white, composerD, 0);
            long jA16 = b3.a.a(R.color.white, composerD, 0);
            zR = composerD.R(scannerCameraViewModel) | ((i3 & 7168) == 2048);
            objO = composerD.O();
            if (zR) {
                objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.y
                    public final Object invoke() {
                        return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$3$0(function10, scannerCameraViewModel);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.y
                    public final Object invoke() {
                        return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$3$0(function10, scannerCameraViewModel);
                    }
                };
                composerD.I(objO);
            }
            final Function1 function115 = function5;
            Function0<Unit> function116 = function10;
            composer2 = composerD;
            a9.s((Function0) objO, (Modifier) null, mcVarT8, BitmapDescriptorFactory.HUE_RED, false, (x1) null, jA15, jA16, BitmapDescriptorFactory.HUE_RED, 0L, (Function2) null, (Function2) null, (j9) null, s1.v.e(27038190, true, new Function3() { // from class: com.disney.hkdlcore.views.scanner.b
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$4(manualInputDisplayModel, function9, scannerCameraViewModel, function115, n3VarA15, n3VarA16, (androidx.compose.foundation.layout.e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composer2, 0, 3072, 7994);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function6 = function9;
            function8 = function115;
            function7 = function116;
        } else {
            composer2 = composerD;
            composer2.r();
            function6 = function3;
            function7 = function4;
            function8 = function5;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.c
                public final Object invoke(Object obj, Object obj2) {
                    return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$5(scannerCameraViewModel, manualInputDisplayModel, function6, function7, function8, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualInputBottomSheet$lambda$0$0(ValidateTextResult validateTextResult) {
        Intrinsics.checkNotNullParameter(validateTextResult, "it");
        return Unit.INSTANCE;
    }

    private static final ManualInputTextFieldUiState ManualInputBottomSheet$lambda$1(n3<? extends ManualInputTextFieldUiState> n3Var) {
        return (ManualInputTextFieldUiState) n3Var.getValue();
    }

    private static final String ManualInputBottomSheet$lambda$2(n3<String> n3Var) {
        return (String) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualInputBottomSheet$lambda$3$0(Function0 function0, ScannerCameraViewModel scannerCameraViewModel) {
        if (function0 != null) {
            function0.invoke();
        }
        scannerCameraViewModel.toggleManualInput();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualInputBottomSheet$lambda$4(ManualInputDisplayModel manualInputDisplayModel, Function0 function0, final ScannerCameraViewModel scannerCameraViewModel, final Function1 function1, n3 n3Var, n3 n3Var2, androidx.compose.foundation.layout.e0 e0Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e0Var, "$this$ModalBottomSheet");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(27038190, i, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheet.<anonymous> (ManualInputBottomSheet.kt:82)");
            }
            ManualInputTextFieldUiState manualInputTextFieldUiStateManualInputBottomSheet$lambda$1 = ManualInputBottomSheet$lambda$1(n3Var);
            String strManualInputBottomSheet$lambda$2 = ManualInputBottomSheet$lambda$2(n3Var2);
            boolean zR = composer.R(scannerCameraViewModel) | composer.changed(function1);
            Object objO = composer.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.hkdlcore.views.scanner.g
                    public final Object invoke() {
                        return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$4$0$0(scannerCameraViewModel, function1);
                    }
                };
                composer.I(objO);
            }
            Function0 function2 = (Function0) objO;
            boolean zR2 = composer.R(scannerCameraViewModel);
            Object objO2 = composer.O();
            if (zR2 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.h
                    public final Object invoke(Object obj) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheet$lambda$4$1$0(scannerCameraViewModel, (String) obj);
                    }
                };
                composer.I(objO2);
            }
            ManualInputBottomSheetContent(manualInputTextFieldUiStateManualInputBottomSheet$lambda$1, manualInputDisplayModel, strManualInputBottomSheet$lambda$2, function0, function2, (Function1) objO2, composer, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualInputBottomSheet$lambda$4$0$0(ScannerCameraViewModel scannerCameraViewModel, Function1 function1) {
        function1.invoke(scannerCameraViewModel.validateText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualInputBottomSheet$lambda$4$1$0(ScannerCameraViewModel scannerCameraViewModel, String str) {
        Intrinsics.checkNotNullParameter(str, "inputText");
        scannerCameraViewModel.onTextChange(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualInputBottomSheet$lambda$5(ScannerCameraViewModel scannerCameraViewModel, ManualInputDisplayModel manualInputDisplayModel, Function0 function0, Function0 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        ManualInputBottomSheet(scannerCameraViewModel, manualInputDisplayModel, function0, function1, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0137  */
    /* JADX WARN: Code duplicated, block: B:105:0x016f  */
    /* JADX WARN: Code duplicated, block: B:108:0x017b  */
    /* JADX WARN: Code duplicated, block: B:109:0x017f  */
    /* JADX WARN: Code duplicated, block: B:112:0x019e  */
    /* JADX WARN: Code duplicated, block: B:114:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:117:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:118:0x01df  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:123:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:129:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:130:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:133:0x0208  */
    /* JADX WARN: Code duplicated, block: B:134:0x020a  */
    /* JADX WARN: Code duplicated, block: B:137:0x0212  */
    /* JADX WARN: Code duplicated, block: B:138:0x0214  */
    /* JADX WARN: Code duplicated, block: B:141:0x021c  */
    /* JADX WARN: Code duplicated, block: B:143:0x0224  */
    /* JADX WARN: Code duplicated, block: B:148:0x029e  */
    /* JADX WARN: Code duplicated, block: B:151:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:152:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:156:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:161:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:164:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:166:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:169:0x0302  */
    /* JADX WARN: Code duplicated, block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:46:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x009b  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00df  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:90:0x0103  */
    /* JADX WARN: Code duplicated, block: B:92:0x010e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0112  */
    /* JADX WARN: Code duplicated, block: B:96:0x011e  */
    /* JADX WARN: Code duplicated, block: B:99:0x012c  */
    private static final void ManualInputBottomSheetContent(ManualInputTextFieldUiState manualInputTextFieldUiState, final ManualInputDisplayModel manualInputDisplayModel, String str, Function0<Unit> function0, Function0<Unit> function1, Function1<? super String, Unit> function2, Composer composer, final int i, final int i2) {
        final ManualInputTextFieldUiState normalState;
        int i3;
        int i4;
        Function0<Unit> function3;
        int i5;
        int i6;
        int i7;
        int i8;
        Function1<? super String, Unit> function4;
        int i9;
        boolean z;
        Composer composer2;
        final String str2;
        final Function0<Unit> function5;
        final ManualInputTextFieldUiState manualInputTextFieldUiState2;
        final Function1<? super String, Unit> function6;
        final Function0<Unit> function7;
        d3 d3VarF;
        final String str3;
        Function0<Unit> function8;
        Function1<? super String, Unit> function9;
        int i10;
        final Function1<? super String, Unit> function10;
        Function0<Unit> function11;
        Object objO;
        Object objO2;
        final Function0<Unit> function12;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int i11;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objO3;
        final Function0<Unit> function13;
        boolean z7;
        boolean z8;
        Object objO4;
        Composer composerD = composer.D(1819002621);
        if ((i & 6) == 0) {
            if ((i2 & 1) == 0) {
                normalState = manualInputTextFieldUiState;
                int i12 = composerD.changed(normalState) ? 4 : 2;
                i3 = i12 | i;
            } else {
                normalState = manualInputTextFieldUiState;
            }
            i3 = i12 | i;
        } else {
            normalState = manualInputTextFieldUiState;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(manualInputDisplayModel) ? 32 : 16;
        }
        int i13 = i2 & 4;
        if (i13 == 0) {
            if ((i & 384) == 0) {
                i3 |= composerD.changed(str) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function3 = function0;
                    if (composerD.R(function3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        if (composerD.R(function1)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        i3 |= 196608;
                        function4 = function2;
                    } else {
                        function4 = function2;
                        if ((i & 196608) == 0) {
                            if (composerD.R(function4)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                            i3 |= i9;
                        }
                    }
                    if ((i3 & 74899) != 74898) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerD.g(z, i3 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0 || composerD.s()) {
                            if ((i2 & 1) != 0) {
                                normalState = new ManualInputTextFieldUiState.NormalState(0, null, 3, null);
                                i3 &= -15;
                            }
                            if (i13 != 0) {
                                str3 = C4Constants.LogDomain.DEFAULT;
                            } else {
                                str3 = str;
                            }
                            if (i4 != 0) {
                                function3 = null;
                            }
                            if (i6 != 0) {
                                objO2 = composerD.O();
                                if (objO2 == Composer.a.a()) {
                                    objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.i
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    composerD.I(objO2);
                                }
                                function8 = (Function0) objO2;
                            } else {
                                function8 = function1;
                            }
                            if (i8 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.j
                                        public final Object invoke(Object obj) {
                                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$1$0((String) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function9 = (Function1) objO;
                            } else {
                                function9 = function4;
                            }
                            i10 = i3;
                            function10 = function9;
                            function11 = function8;
                        } else {
                            composerD.r();
                            if ((i2 & 1) != 0) {
                                i3 &= -15;
                            }
                            Function1<? super String, Unit> function14 = function4;
                            i10 = i3;
                            function10 = function14;
                            str3 = str;
                            function11 = function1;
                        }
                        function12 = function3;
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1819002621, i10, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheetContent (ManualInputBottomSheet.kt:104)");
                        }
                        Modifier.a aVar = Modifier.a;
                        Modifier modifierA = y3.a(aVar);
                        u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                        iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                        k1.c0 c0VarI = composerD.i();
                        Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierA);
                        w2.g.a aVar2 = w2.g.y0;
                        function0A = aVar2.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarA, aVar2.e());
                        q3.b(composerA, c0VarI, aVar2.g());
                        function2B = aVar2.b();
                        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE, aVar2.f());
                        androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                        float f = 24;
                        Modifier modifierP = o2.p(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                        i11 = i10 & 112;
                        if (i11 == 32) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        boolean z9 = z2 | ((((i10 & 14) ^ 6) <= 4 && composerD.changed(normalState)) || (i10 & 6) == 4);
                        if ((i10 & 896) == 256) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        boolean z10 = z9 | z3;
                        if ((458752 & i10) == 131072) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        boolean z11 = z10 | z4;
                        if ((i10 & 7168) == 2048) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        z6 = z11 | z5;
                        objO3 = composerD.O();
                        if (z6 || objO3 == Composer.a.a()) {
                            Function1 function15 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.k
                                public final Object invoke(Object obj) {
                                    return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0(manualInputDisplayModel, normalState, str3, function10, function12, (LazyListScope) obj);
                                }
                            };
                            composerD.I(function15);
                            objO3 = function15;
                        }
                        function13 = function11;
                        int i14 = i10;
                        LazyDslKt.LazyColumn(modifierP, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (c0.w0) null, false, (OverscrollEffect) null, (Function1) objO3, composerD, 6, 510);
                        composer2 = composerD;
                        Modifier modifierH = g3.h(y3.b(o2.p(o2.r(aVar, BitmapDescriptorFactory.HUE_RED, u3.h.h(f), BitmapDescriptorFactory.HUE_RED, u3.h.h(16), 5, (Object) null), u3.h.h(f), BitmapDescriptorFactory.HUE_RED, 2, (Object) null)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                        ManualInputAccessibility accessibility = manualInputDisplayModel.getAccessibility();
                        Modifier semanticsDescription = ViewKt.setSemanticsDescription(modifierH, accessibility != null ? accessibility.getSubmitBtnContentDescription() : null);
                        if (i11 == 32) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z7 | ((i14 & 57344) == 16384);
                        objO4 = composer2.O();
                        if (z8 || objO4 == Composer.a.a()) {
                            objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.m
                                public final Object invoke(Object obj) {
                                    return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$1$0(manualInputDisplayModel, function13, (Context) obj);
                                }
                            };
                            composer2.I(objO4);
                        }
                        androidx.compose.ui.viewinterop.d.a((Function1) objO4, semanticsDescription, (Function1) null, composer2, 0, 4);
                        composer2.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function5 = function13;
                        manualInputTextFieldUiState2 = normalState;
                        str2 = str3;
                        function7 = function12;
                        function6 = function10;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        str2 = str;
                        function5 = function1;
                        manualInputTextFieldUiState2 = normalState;
                        function6 = function4;
                        function7 = function3;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.n
                            public final Object invoke(Object obj, Object obj2) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$3(manualInputTextFieldUiState2, manualInputDisplayModel, str2, function7, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                    function4 = function2;
                } else {
                    function4 = function2;
                    if ((i & 196608) == 0) {
                        if (composerD.R(function4)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if ((i2 & 1) != 0) {
                            normalState = new ManualInputTextFieldUiState.NormalState(0, null, 3, null);
                            i3 &= -15;
                        }
                        if (i13 != 0) {
                            str3 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str3 = str;
                        }
                        if (i4 != 0) {
                            function3 = null;
                        }
                        if (i6 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.i
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function8 = (Function0) objO2;
                        } else {
                            function8 = function1;
                        }
                        if (i8 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.j
                                    public final Object invoke(Object obj) {
                                        return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$1$0((String) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function9 = (Function1) objO;
                        } else {
                            function9 = function4;
                        }
                        i10 = i3;
                        function10 = function9;
                        function11 = function8;
                    } else {
                        if ((i2 & 1) != 0) {
                            normalState = new ManualInputTextFieldUiState.NormalState(0, null, 3, null);
                            i3 &= -15;
                        }
                        if (i13 != 0) {
                            str3 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str3 = str;
                        }
                        if (i4 != 0) {
                            function3 = null;
                        }
                        if (i6 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.i
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function8 = (Function0) objO2;
                        } else {
                            function8 = function1;
                        }
                        if (i8 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.j
                                    public final Object invoke(Object obj) {
                                        return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$1$0((String) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function9 = (Function1) objO;
                        } else {
                            function9 = function4;
                        }
                        i10 = i3;
                        function10 = function9;
                        function11 = function8;
                    }
                    function12 = function3;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1819002621, i10, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheetContent (ManualInputBottomSheet.kt:104)");
                    }
                    Modifier.a aVar3 = Modifier.a;
                    Modifier modifierA2 = y3.a(aVar3);
                    u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI2 = composerD.i();
                    Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierA2);
                    w2.g.a aVar4 = w2.g.y0;
                    function0A = aVar4.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarA2, aVar4.e());
                    q3.b(composerA, c0VarI2, aVar4.g());
                    function2B = aVar4.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE2, aVar4.f());
                    androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                    float f2 = 24;
                    Modifier modifierP2 = o2.p(g3.h(aVar3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f2), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                    i11 = i10 & 112;
                    if (i11 == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z12 = z2 | ((((i10 & 14) ^ 6) <= 4 && composerD.changed(normalState)) || (i10 & 6) == 4);
                    if ((i10 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z13 = z12 | z3;
                    if ((458752 & i10) == 131072) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z14 = z13 | z4;
                    if ((i10 & 7168) == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z14 | z5;
                    objO3 = composerD.O();
                    if (z6) {
                        Function1 function16 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.k
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0(manualInputDisplayModel, normalState, str3, function10, function12, (LazyListScope) obj);
                            }
                        };
                        composerD.I(function16);
                        objO3 = function16;
                    } else {
                        Function1 function17 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.k
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0(manualInputDisplayModel, normalState, str3, function10, function12, (LazyListScope) obj);
                            }
                        };
                        composerD.I(function17);
                        objO3 = function17;
                    }
                    function13 = function11;
                    int i15 = i10;
                    LazyDslKt.LazyColumn(modifierP2, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (c0.w0) null, false, (OverscrollEffect) null, (Function1) objO3, composerD, 6, 510);
                    composer2 = composerD;
                    Modifier modifierH2 = g3.h(y3.b(o2.p(o2.r(aVar3, BitmapDescriptorFactory.HUE_RED, u3.h.h(f2), BitmapDescriptorFactory.HUE_RED, u3.h.h(16), 5, (Object) null), u3.h.h(f2), BitmapDescriptorFactory.HUE_RED, 2, (Object) null)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                    ManualInputAccessibility accessibility2 = manualInputDisplayModel.getAccessibility();
                    Modifier semanticsDescription2 = ViewKt.setSemanticsDescription(modifierH2, accessibility2 != null ? accessibility2.getSubmitBtnContentDescription() : null);
                    if (i11 == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i15 & 57344) == 16384);
                    objO4 = composer2.O();
                    if (z8) {
                        objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.m
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$1$0(manualInputDisplayModel, function13, (Context) obj);
                            }
                        };
                        composer2.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.m
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$1$0(manualInputDisplayModel, function13, (Context) obj);
                            }
                        };
                        composer2.I(objO4);
                    }
                    androidx.compose.ui.viewinterop.d.a((Function1) objO4, semanticsDescription2, (Function1) null, composer2, 0, 4);
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function5 = function13;
                    manualInputTextFieldUiState2 = normalState;
                    str2 = str3;
                    function7 = function12;
                    function6 = function10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    str2 = str;
                    function5 = function1;
                    manualInputTextFieldUiState2 = normalState;
                    function6 = function4;
                    function7 = function3;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.n
                        public final Object invoke(Object obj, Object obj2) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$3(manualInputTextFieldUiState2, manualInputDisplayModel, str2, function7, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function3 = function0;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    if (composerD.R(function1)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                    function4 = function2;
                } else {
                    function4 = function2;
                    if ((i & 196608) == 0) {
                        if (composerD.R(function4)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if ((i2 & 1) != 0) {
                            normalState = new ManualInputTextFieldUiState.NormalState(0, null, 3, null);
                            i3 &= -15;
                        }
                        if (i13 != 0) {
                            str3 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str3 = str;
                        }
                        if (i4 != 0) {
                            function3 = null;
                        }
                        if (i6 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.i
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function8 = (Function0) objO2;
                        } else {
                            function8 = function1;
                        }
                        if (i8 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.j
                                    public final Object invoke(Object obj) {
                                        return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$1$0((String) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function9 = (Function1) objO;
                        } else {
                            function9 = function4;
                        }
                        i10 = i3;
                        function10 = function9;
                        function11 = function8;
                    } else {
                        if ((i2 & 1) != 0) {
                            normalState = new ManualInputTextFieldUiState.NormalState(0, null, 3, null);
                            i3 &= -15;
                        }
                        if (i13 != 0) {
                            str3 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str3 = str;
                        }
                        if (i4 != 0) {
                            function3 = null;
                        }
                        if (i6 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.i
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function8 = (Function0) objO2;
                        } else {
                            function8 = function1;
                        }
                        if (i8 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.j
                                    public final Object invoke(Object obj) {
                                        return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$1$0((String) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function9 = (Function1) objO;
                        } else {
                            function9 = function4;
                        }
                        i10 = i3;
                        function10 = function9;
                        function11 = function8;
                    }
                    function12 = function3;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1819002621, i10, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheetContent (ManualInputBottomSheet.kt:104)");
                    }
                    Modifier.a aVar5 = Modifier.a;
                    Modifier modifierA3 = y3.a(aVar5);
                    u2.d0 d0VarA3 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI3 = composerD.i();
                    Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierA3);
                    w2.g.a aVar6 = w2.g.y0;
                    function0A = aVar6.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarA3, aVar6.e());
                    q3.b(composerA, c0VarI3, aVar6.g());
                    function2B = aVar6.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE3, aVar6.f());
                    androidx.compose.foundation.layout.f0 f0Var3 = androidx.compose.foundation.layout.f0.a;
                    float f3 = 24;
                    Modifier modifierP3 = o2.p(g3.h(aVar5, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f3), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                    i11 = i10 & 112;
                    if (i11 == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z15 = z2 | ((((i10 & 14) ^ 6) <= 4 && composerD.changed(normalState)) || (i10 & 6) == 4);
                    if ((i10 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z16 = z15 | z3;
                    if ((458752 & i10) == 131072) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z17 = z16 | z4;
                    if ((i10 & 7168) == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z17 | z5;
                    objO3 = composerD.O();
                    if (z6) {
                        Function1 function18 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.k
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0(manualInputDisplayModel, normalState, str3, function10, function12, (LazyListScope) obj);
                            }
                        };
                        composerD.I(function18);
                        objO3 = function18;
                    } else {
                        Function1 function19 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.k
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0(manualInputDisplayModel, normalState, str3, function10, function12, (LazyListScope) obj);
                            }
                        };
                        composerD.I(function19);
                        objO3 = function19;
                    }
                    function13 = function11;
                    int i16 = i10;
                    LazyDslKt.LazyColumn(modifierP3, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (c0.w0) null, false, (OverscrollEffect) null, (Function1) objO3, composerD, 6, 510);
                    composer2 = composerD;
                    Modifier modifierH3 = g3.h(y3.b(o2.p(o2.r(aVar5, BitmapDescriptorFactory.HUE_RED, u3.h.h(f3), BitmapDescriptorFactory.HUE_RED, u3.h.h(16), 5, (Object) null), u3.h.h(f3), BitmapDescriptorFactory.HUE_RED, 2, (Object) null)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                    ManualInputAccessibility accessibility3 = manualInputDisplayModel.getAccessibility();
                    Modifier semanticsDescription3 = ViewKt.setSemanticsDescription(modifierH3, accessibility3 != null ? accessibility3.getSubmitBtnContentDescription() : null);
                    if (i11 == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i16 & 57344) == 16384);
                    objO4 = composer2.O();
                    if (z8) {
                        objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.m
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$1$0(manualInputDisplayModel, function13, (Context) obj);
                            }
                        };
                        composer2.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.m
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$1$0(manualInputDisplayModel, function13, (Context) obj);
                            }
                        };
                        composer2.I(objO4);
                    }
                    androidx.compose.ui.viewinterop.d.a((Function1) objO4, semanticsDescription3, (Function1) null, composer2, 0, 4);
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function5 = function13;
                    manualInputTextFieldUiState2 = normalState;
                    str2 = str3;
                    function7 = function12;
                    function6 = function10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    str2 = str;
                    function5 = function1;
                    manualInputTextFieldUiState2 = normalState;
                    function6 = function4;
                    function7 = function3;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.n
                        public final Object invoke(Object obj, Object obj2) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$3(manualInputTextFieldUiState2, manualInputDisplayModel, str2, function7, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
                function4 = function2;
            } else {
                function4 = function2;
                if ((i & 196608) == 0) {
                    if (composerD.R(function4)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if ((i2 & 1) != 0) {
                        normalState = new ManualInputTextFieldUiState.NormalState(0, null, 3, null);
                        i3 &= -15;
                    }
                    if (i13 != 0) {
                        str3 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str3 = str;
                    }
                    if (i4 != 0) {
                        function3 = null;
                    }
                    if (i6 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.i
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO2);
                        }
                        function8 = (Function0) objO2;
                    } else {
                        function8 = function1;
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.j
                                public final Object invoke(Object obj) {
                                    return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$1$0((String) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function9 = (Function1) objO;
                    } else {
                        function9 = function4;
                    }
                    i10 = i3;
                    function10 = function9;
                    function11 = function8;
                } else {
                    if ((i2 & 1) != 0) {
                        normalState = new ManualInputTextFieldUiState.NormalState(0, null, 3, null);
                        i3 &= -15;
                    }
                    if (i13 != 0) {
                        str3 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str3 = str;
                    }
                    if (i4 != 0) {
                        function3 = null;
                    }
                    if (i6 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.i
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO2);
                        }
                        function8 = (Function0) objO2;
                    } else {
                        function8 = function1;
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.j
                                public final Object invoke(Object obj) {
                                    return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$1$0((String) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function9 = (Function1) objO;
                    } else {
                        function9 = function4;
                    }
                    i10 = i3;
                    function10 = function9;
                    function11 = function8;
                }
                function12 = function3;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1819002621, i10, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheetContent (ManualInputBottomSheet.kt:104)");
                }
                Modifier.a aVar7 = Modifier.a;
                Modifier modifierA4 = y3.a(aVar7);
                u2.d0 d0VarA4 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI4 = composerD.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierA4);
                w2.g.a aVar8 = w2.g.y0;
                function0A = aVar8.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA4, aVar8.e());
                q3.b(composerA, c0VarI4, aVar8.g());
                function2B = aVar8.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE4, aVar8.f());
                androidx.compose.foundation.layout.f0 f0Var4 = androidx.compose.foundation.layout.f0.a;
                float f4 = 24;
                Modifier modifierP4 = o2.p(g3.h(aVar7, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f4), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                i11 = i10 & 112;
                if (i11 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z18 = z2 | ((((i10 & 14) ^ 6) <= 4 && composerD.changed(normalState)) || (i10 & 6) == 4);
                if ((i10 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z19 = z18 | z3;
                if ((458752 & i10) == 131072) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z110 = z19 | z4;
                if ((i10 & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z110 | z5;
                objO3 = composerD.O();
                if (z6) {
                    Function1 function110 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.k
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0(manualInputDisplayModel, normalState, str3, function10, function12, (LazyListScope) obj);
                        }
                    };
                    composerD.I(function110);
                    objO3 = function110;
                } else {
                    Function1 function111 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.k
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0(manualInputDisplayModel, normalState, str3, function10, function12, (LazyListScope) obj);
                        }
                    };
                    composerD.I(function111);
                    objO3 = function111;
                }
                function13 = function11;
                int i17 = i10;
                LazyDslKt.LazyColumn(modifierP4, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (c0.w0) null, false, (OverscrollEffect) null, (Function1) objO3, composerD, 6, 510);
                composer2 = composerD;
                Modifier modifierH4 = g3.h(y3.b(o2.p(o2.r(aVar7, BitmapDescriptorFactory.HUE_RED, u3.h.h(f4), BitmapDescriptorFactory.HUE_RED, u3.h.h(16), 5, (Object) null), u3.h.h(f4), BitmapDescriptorFactory.HUE_RED, 2, (Object) null)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                ManualInputAccessibility accessibility4 = manualInputDisplayModel.getAccessibility();
                Modifier semanticsDescription4 = ViewKt.setSemanticsDescription(modifierH4, accessibility4 != null ? accessibility4.getSubmitBtnContentDescription() : null);
                if (i11 == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | ((i17 & 57344) == 16384);
                objO4 = composer2.O();
                if (z8) {
                    objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.m
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$1$0(manualInputDisplayModel, function13, (Context) obj);
                        }
                    };
                    composer2.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.m
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$1$0(manualInputDisplayModel, function13, (Context) obj);
                        }
                    };
                    composer2.I(objO4);
                }
                androidx.compose.ui.viewinterop.d.a((Function1) objO4, semanticsDescription4, (Function1) null, composer2, 0, 4);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function5 = function13;
                manualInputTextFieldUiState2 = normalState;
                str2 = str3;
                function7 = function12;
                function6 = function10;
            } else {
                composer2 = composerD;
                composer2.r();
                str2 = str;
                function5 = function1;
                manualInputTextFieldUiState2 = normalState;
                function6 = function4;
                function7 = function3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.n
                    public final Object invoke(Object obj, Object obj2) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$3(manualInputTextFieldUiState2, manualInputDisplayModel, str2, function7, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function3 = function0;
                if (composerD.R(function3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    if (composerD.R(function1)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                    function4 = function2;
                } else {
                    function4 = function2;
                    if ((i & 196608) == 0) {
                        if (composerD.R(function4)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                }
                if ((i3 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if ((i2 & 1) != 0) {
                            normalState = new ManualInputTextFieldUiState.NormalState(0, null, 3, null);
                            i3 &= -15;
                        }
                        if (i13 != 0) {
                            str3 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str3 = str;
                        }
                        if (i4 != 0) {
                            function3 = null;
                        }
                        if (i6 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.i
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function8 = (Function0) objO2;
                        } else {
                            function8 = function1;
                        }
                        if (i8 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.j
                                    public final Object invoke(Object obj) {
                                        return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$1$0((String) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function9 = (Function1) objO;
                        } else {
                            function9 = function4;
                        }
                        i10 = i3;
                        function10 = function9;
                        function11 = function8;
                    } else {
                        if ((i2 & 1) != 0) {
                            normalState = new ManualInputTextFieldUiState.NormalState(0, null, 3, null);
                            i3 &= -15;
                        }
                        if (i13 != 0) {
                            str3 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str3 = str;
                        }
                        if (i4 != 0) {
                            function3 = null;
                        }
                        if (i6 != 0) {
                            objO2 = composerD.O();
                            if (objO2 == Composer.a.a()) {
                                objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.i
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerD.I(objO2);
                            }
                            function8 = (Function0) objO2;
                        } else {
                            function8 = function1;
                        }
                        if (i8 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.j
                                    public final Object invoke(Object obj) {
                                        return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$1$0((String) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function9 = (Function1) objO;
                        } else {
                            function9 = function4;
                        }
                        i10 = i3;
                        function10 = function9;
                        function11 = function8;
                    }
                    function12 = function3;
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1819002621, i10, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheetContent (ManualInputBottomSheet.kt:104)");
                    }
                    Modifier.a aVar9 = Modifier.a;
                    Modifier modifierA5 = y3.a(aVar9);
                    u2.d0 d0VarA5 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI5 = composerD.i();
                    Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierA5);
                    w2.g.a aVar10 = w2.g.y0;
                    function0A = aVar10.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarA5, aVar10.e());
                    q3.b(composerA, c0VarI5, aVar10.g());
                    function2B = aVar10.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE5, aVar10.f());
                    androidx.compose.foundation.layout.f0 f0Var5 = androidx.compose.foundation.layout.f0.a;
                    float f5 = 24;
                    Modifier modifierP5 = o2.p(g3.h(aVar9, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f5), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                    i11 = i10 & 112;
                    if (i11 == 32) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean z111 = z2 | ((((i10 & 14) ^ 6) <= 4 && composerD.changed(normalState)) || (i10 & 6) == 4);
                    if ((i10 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    boolean z112 = z111 | z3;
                    if ((458752 & i10) == 131072) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z113 = z112 | z4;
                    if ((i10 & 7168) == 2048) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z113 | z5;
                    objO3 = composerD.O();
                    if (z6) {
                        Function1 function112 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.k
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0(manualInputDisplayModel, normalState, str3, function10, function12, (LazyListScope) obj);
                            }
                        };
                        composerD.I(function112);
                        objO3 = function112;
                    } else {
                        Function1 function113 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.k
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0(manualInputDisplayModel, normalState, str3, function10, function12, (LazyListScope) obj);
                            }
                        };
                        composerD.I(function113);
                        objO3 = function113;
                    }
                    function13 = function11;
                    int i18 = i10;
                    LazyDslKt.LazyColumn(modifierP5, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (c0.w0) null, false, (OverscrollEffect) null, (Function1) objO3, composerD, 6, 510);
                    composer2 = composerD;
                    Modifier modifierH5 = g3.h(y3.b(o2.p(o2.r(aVar9, BitmapDescriptorFactory.HUE_RED, u3.h.h(f5), BitmapDescriptorFactory.HUE_RED, u3.h.h(16), 5, (Object) null), u3.h.h(f5), BitmapDescriptorFactory.HUE_RED, 2, (Object) null)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                    ManualInputAccessibility accessibility5 = manualInputDisplayModel.getAccessibility();
                    Modifier semanticsDescription5 = ViewKt.setSemanticsDescription(modifierH5, accessibility5 != null ? accessibility5.getSubmitBtnContentDescription() : null);
                    if (i11 == 32) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z7 | ((i18 & 57344) == 16384);
                    objO4 = composer2.O();
                    if (z8) {
                        objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.m
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$1$0(manualInputDisplayModel, function13, (Context) obj);
                            }
                        };
                        composer2.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.m
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$1$0(manualInputDisplayModel, function13, (Context) obj);
                            }
                        };
                        composer2.I(objO4);
                    }
                    androidx.compose.ui.viewinterop.d.a((Function1) objO4, semanticsDescription5, (Function1) null, composer2, 0, 4);
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function5 = function13;
                    manualInputTextFieldUiState2 = normalState;
                    str2 = str3;
                    function7 = function12;
                    function6 = function10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    str2 = str;
                    function5 = function1;
                    manualInputTextFieldUiState2 = normalState;
                    function6 = function4;
                    function7 = function3;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.n
                        public final Object invoke(Object obj, Object obj2) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$3(manualInputTextFieldUiState2, manualInputDisplayModel, str2, function7, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
                function4 = function2;
            } else {
                function4 = function2;
                if ((i & 196608) == 0) {
                    if (composerD.R(function4)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if ((i2 & 1) != 0) {
                        normalState = new ManualInputTextFieldUiState.NormalState(0, null, 3, null);
                        i3 &= -15;
                    }
                    if (i13 != 0) {
                        str3 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str3 = str;
                    }
                    if (i4 != 0) {
                        function3 = null;
                    }
                    if (i6 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.i
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO2);
                        }
                        function8 = (Function0) objO2;
                    } else {
                        function8 = function1;
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.j
                                public final Object invoke(Object obj) {
                                    return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$1$0((String) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function9 = (Function1) objO;
                    } else {
                        function9 = function4;
                    }
                    i10 = i3;
                    function10 = function9;
                    function11 = function8;
                } else {
                    if ((i2 & 1) != 0) {
                        normalState = new ManualInputTextFieldUiState.NormalState(0, null, 3, null);
                        i3 &= -15;
                    }
                    if (i13 != 0) {
                        str3 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str3 = str;
                    }
                    if (i4 != 0) {
                        function3 = null;
                    }
                    if (i6 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.i
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO2);
                        }
                        function8 = (Function0) objO2;
                    } else {
                        function8 = function1;
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.j
                                public final Object invoke(Object obj) {
                                    return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$1$0((String) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function9 = (Function1) objO;
                    } else {
                        function9 = function4;
                    }
                    i10 = i3;
                    function10 = function9;
                    function11 = function8;
                }
                function12 = function3;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1819002621, i10, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheetContent (ManualInputBottomSheet.kt:104)");
                }
                Modifier.a aVar11 = Modifier.a;
                Modifier modifierA6 = y3.a(aVar11);
                u2.d0 d0VarA6 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI6 = composerD.i();
                Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierA6);
                w2.g.a aVar12 = w2.g.y0;
                function0A = aVar12.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA6, aVar12.e());
                q3.b(composerA, c0VarI6, aVar12.g());
                function2B = aVar12.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE6, aVar12.f());
                androidx.compose.foundation.layout.f0 f0Var6 = androidx.compose.foundation.layout.f0.a;
                float f6 = 24;
                Modifier modifierP6 = o2.p(g3.h(aVar11, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f6), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                i11 = i10 & 112;
                if (i11 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z114 = z2 | ((((i10 & 14) ^ 6) <= 4 && composerD.changed(normalState)) || (i10 & 6) == 4);
                if ((i10 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z115 = z114 | z3;
                if ((458752 & i10) == 131072) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z116 = z115 | z4;
                if ((i10 & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z116 | z5;
                objO3 = composerD.O();
                if (z6) {
                    Function1 function114 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.k
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0(manualInputDisplayModel, normalState, str3, function10, function12, (LazyListScope) obj);
                        }
                    };
                    composerD.I(function114);
                    objO3 = function114;
                } else {
                    Function1 function115 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.k
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0(manualInputDisplayModel, normalState, str3, function10, function12, (LazyListScope) obj);
                        }
                    };
                    composerD.I(function115);
                    objO3 = function115;
                }
                function13 = function11;
                int i19 = i10;
                LazyDslKt.LazyColumn(modifierP6, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (c0.w0) null, false, (OverscrollEffect) null, (Function1) objO3, composerD, 6, 510);
                composer2 = composerD;
                Modifier modifierH6 = g3.h(y3.b(o2.p(o2.r(aVar11, BitmapDescriptorFactory.HUE_RED, u3.h.h(f6), BitmapDescriptorFactory.HUE_RED, u3.h.h(16), 5, (Object) null), u3.h.h(f6), BitmapDescriptorFactory.HUE_RED, 2, (Object) null)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                ManualInputAccessibility accessibility6 = manualInputDisplayModel.getAccessibility();
                Modifier semanticsDescription6 = ViewKt.setSemanticsDescription(modifierH6, accessibility6 != null ? accessibility6.getSubmitBtnContentDescription() : null);
                if (i11 == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | ((i19 & 57344) == 16384);
                objO4 = composer2.O();
                if (z8) {
                    objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.m
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$1$0(manualInputDisplayModel, function13, (Context) obj);
                        }
                    };
                    composer2.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.m
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$1$0(manualInputDisplayModel, function13, (Context) obj);
                        }
                    };
                    composer2.I(objO4);
                }
                androidx.compose.ui.viewinterop.d.a((Function1) objO4, semanticsDescription6, (Function1) null, composer2, 0, 4);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function5 = function13;
                manualInputTextFieldUiState2 = normalState;
                str2 = str3;
                function7 = function12;
                function6 = function10;
            } else {
                composer2 = composerD;
                composer2.r();
                str2 = str;
                function5 = function1;
                manualInputTextFieldUiState2 = normalState;
                function6 = function4;
                function7 = function3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.n
                    public final Object invoke(Object obj, Object obj2) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$3(manualInputTextFieldUiState2, manualInputDisplayModel, str2, function7, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function3 = function0;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                if (composerD.R(function1)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
                function4 = function2;
            } else {
                function4 = function2;
                if ((i & 196608) == 0) {
                    if (composerD.R(function4)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
            }
            if ((i3 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if ((i2 & 1) != 0) {
                        normalState = new ManualInputTextFieldUiState.NormalState(0, null, 3, null);
                        i3 &= -15;
                    }
                    if (i13 != 0) {
                        str3 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str3 = str;
                    }
                    if (i4 != 0) {
                        function3 = null;
                    }
                    if (i6 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.i
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO2);
                        }
                        function8 = (Function0) objO2;
                    } else {
                        function8 = function1;
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.j
                                public final Object invoke(Object obj) {
                                    return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$1$0((String) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function9 = (Function1) objO;
                    } else {
                        function9 = function4;
                    }
                    i10 = i3;
                    function10 = function9;
                    function11 = function8;
                } else {
                    if ((i2 & 1) != 0) {
                        normalState = new ManualInputTextFieldUiState.NormalState(0, null, 3, null);
                        i3 &= -15;
                    }
                    if (i13 != 0) {
                        str3 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str3 = str;
                    }
                    if (i4 != 0) {
                        function3 = null;
                    }
                    if (i6 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.i
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO2);
                        }
                        function8 = (Function0) objO2;
                    } else {
                        function8 = function1;
                    }
                    if (i8 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.j
                                public final Object invoke(Object obj) {
                                    return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$1$0((String) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function9 = (Function1) objO;
                    } else {
                        function9 = function4;
                    }
                    i10 = i3;
                    function10 = function9;
                    function11 = function8;
                }
                function12 = function3;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1819002621, i10, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheetContent (ManualInputBottomSheet.kt:104)");
                }
                Modifier.a aVar13 = Modifier.a;
                Modifier modifierA7 = y3.a(aVar13);
                u2.d0 d0VarA7 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI7 = composerD.i();
                Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierA7);
                w2.g.a aVar14 = w2.g.y0;
                function0A = aVar14.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA7, aVar14.e());
                q3.b(composerA, c0VarI7, aVar14.g());
                function2B = aVar14.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE7, aVar14.f());
                androidx.compose.foundation.layout.f0 f0Var7 = androidx.compose.foundation.layout.f0.a;
                float f7 = 24;
                Modifier modifierP7 = o2.p(g3.h(aVar13, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f7), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                i11 = i10 & 112;
                if (i11 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z117 = z2 | ((((i10 & 14) ^ 6) <= 4 && composerD.changed(normalState)) || (i10 & 6) == 4);
                if ((i10 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z118 = z117 | z3;
                if ((458752 & i10) == 131072) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z119 = z118 | z4;
                if ((i10 & 7168) == 2048) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z119 | z5;
                objO3 = composerD.O();
                if (z6) {
                    Function1 function116 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.k
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0(manualInputDisplayModel, normalState, str3, function10, function12, (LazyListScope) obj);
                        }
                    };
                    composerD.I(function116);
                    objO3 = function116;
                } else {
                    Function1 function117 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.k
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0(manualInputDisplayModel, normalState, str3, function10, function12, (LazyListScope) obj);
                        }
                    };
                    composerD.I(function117);
                    objO3 = function117;
                }
                function13 = function11;
                int i110 = i10;
                LazyDslKt.LazyColumn(modifierP7, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (c0.w0) null, false, (OverscrollEffect) null, (Function1) objO3, composerD, 6, 510);
                composer2 = composerD;
                Modifier modifierH7 = g3.h(y3.b(o2.p(o2.r(aVar13, BitmapDescriptorFactory.HUE_RED, u3.h.h(f7), BitmapDescriptorFactory.HUE_RED, u3.h.h(16), 5, (Object) null), u3.h.h(f7), BitmapDescriptorFactory.HUE_RED, 2, (Object) null)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                ManualInputAccessibility accessibility7 = manualInputDisplayModel.getAccessibility();
                Modifier semanticsDescription7 = ViewKt.setSemanticsDescription(modifierH7, accessibility7 != null ? accessibility7.getSubmitBtnContentDescription() : null);
                if (i11 == 32) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = z7 | ((i110 & 57344) == 16384);
                objO4 = composer2.O();
                if (z8) {
                    objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.m
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$1$0(manualInputDisplayModel, function13, (Context) obj);
                        }
                    };
                    composer2.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.m
                        public final Object invoke(Object obj) {
                            return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$1$0(manualInputDisplayModel, function13, (Context) obj);
                        }
                    };
                    composer2.I(objO4);
                }
                androidx.compose.ui.viewinterop.d.a((Function1) objO4, semanticsDescription7, (Function1) null, composer2, 0, 4);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function5 = function13;
                manualInputTextFieldUiState2 = normalState;
                str2 = str3;
                function7 = function12;
                function6 = function10;
            } else {
                composer2 = composerD;
                composer2.r();
                str2 = str;
                function5 = function1;
                manualInputTextFieldUiState2 = normalState;
                function6 = function4;
                function7 = function3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.n
                    public final Object invoke(Object obj, Object obj2) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$3(manualInputTextFieldUiState2, manualInputDisplayModel, str2, function7, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        i8 = i2 & 32;
        if (i8 != 0) {
            i3 |= 196608;
            function4 = function2;
        } else {
            function4 = function2;
            if ((i & 196608) == 0) {
                if (composerD.R(function4)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
        }
        if ((i3 & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if ((i2 & 1) != 0) {
                    normalState = new ManualInputTextFieldUiState.NormalState(0, null, 3, null);
                    i3 &= -15;
                }
                if (i13 != 0) {
                    str3 = C4Constants.LogDomain.DEFAULT;
                } else {
                    str3 = str;
                }
                if (i4 != 0) {
                    function3 = null;
                }
                if (i6 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.i
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO2);
                    }
                    function8 = (Function0) objO2;
                } else {
                    function8 = function1;
                }
                if (i8 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.j
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$1$0((String) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function9 = (Function1) objO;
                } else {
                    function9 = function4;
                }
                i10 = i3;
                function10 = function9;
                function11 = function8;
            } else {
                if ((i2 & 1) != 0) {
                    normalState = new ManualInputTextFieldUiState.NormalState(0, null, 3, null);
                    i3 &= -15;
                }
                if (i13 != 0) {
                    str3 = C4Constants.LogDomain.DEFAULT;
                } else {
                    str3 = str;
                }
                if (i4 != 0) {
                    function3 = null;
                }
                if (i6 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.i
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO2);
                    }
                    function8 = (Function0) objO2;
                } else {
                    function8 = function1;
                }
                if (i8 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.j
                            public final Object invoke(Object obj) {
                                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$1$0((String) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function9 = (Function1) objO;
                } else {
                    function9 = function4;
                }
                i10 = i3;
                function10 = function9;
                function11 = function8;
            }
            function12 = function3;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1819002621, i10, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheetContent (ManualInputBottomSheet.kt:104)");
            }
            Modifier.a aVar15 = Modifier.a;
            Modifier modifierA8 = y3.a(aVar15);
            u2.d0 d0VarA8 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI8 = composerD.i();
            Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierA8);
            w2.g.a aVar16 = w2.g.y0;
            function0A = aVar16.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarA8, aVar16.e());
            q3.b(composerA, c0VarI8, aVar16.g());
            function2B = aVar16.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE8, aVar16.f());
            androidx.compose.foundation.layout.f0 f0Var8 = androidx.compose.foundation.layout.f0.a;
            float f8 = 24;
            Modifier modifierP8 = o2.p(g3.h(aVar15, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f8), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
            i11 = i10 & 112;
            if (i11 == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z1110 = z2 | ((((i10 & 14) ^ 6) <= 4 && composerD.changed(normalState)) || (i10 & 6) == 4);
            if ((i10 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z1111 = z1110 | z3;
            if ((458752 & i10) == 131072) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z1112 = z1111 | z4;
            if ((i10 & 7168) == 2048) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z1112 | z5;
            objO3 = composerD.O();
            if (z6) {
                Function1 function118 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.k
                    public final Object invoke(Object obj) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0(manualInputDisplayModel, normalState, str3, function10, function12, (LazyListScope) obj);
                    }
                };
                composerD.I(function118);
                objO3 = function118;
            } else {
                Function1 function119 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.k
                    public final Object invoke(Object obj) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0(manualInputDisplayModel, normalState, str3, function10, function12, (LazyListScope) obj);
                    }
                };
                composerD.I(function119);
                objO3 = function119;
            }
            function13 = function11;
            int i111 = i10;
            LazyDslKt.LazyColumn(modifierP8, (LazyListState) null, (r2) null, false, (androidx.compose.foundation.layout.i.m) null, (y1.e.b) null, (c0.w0) null, false, (OverscrollEffect) null, (Function1) objO3, composerD, 6, 510);
            composer2 = composerD;
            Modifier modifierH8 = g3.h(y3.b(o2.p(o2.r(aVar15, BitmapDescriptorFactory.HUE_RED, u3.h.h(f8), BitmapDescriptorFactory.HUE_RED, u3.h.h(16), 5, (Object) null), u3.h.h(f8), BitmapDescriptorFactory.HUE_RED, 2, (Object) null)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            ManualInputAccessibility accessibility8 = manualInputDisplayModel.getAccessibility();
            Modifier semanticsDescription8 = ViewKt.setSemanticsDescription(modifierH8, accessibility8 != null ? accessibility8.getSubmitBtnContentDescription() : null);
            if (i11 == 32) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = z7 | ((i111 & 57344) == 16384);
            objO4 = composer2.O();
            if (z8) {
                objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.m
                    public final Object invoke(Object obj) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$1$0(manualInputDisplayModel, function13, (Context) obj);
                    }
                };
                composer2.I(objO4);
            } else {
                objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.m
                    public final Object invoke(Object obj) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$1$0(manualInputDisplayModel, function13, (Context) obj);
                    }
                };
                composer2.I(objO4);
            }
            androidx.compose.ui.viewinterop.d.a((Function1) objO4, semanticsDescription8, (Function1) null, composer2, 0, 4);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function5 = function13;
            manualInputTextFieldUiState2 = normalState;
            str2 = str3;
            function7 = function12;
            function6 = function10;
        } else {
            composer2 = composerD;
            composer2.r();
            str2 = str;
            function5 = function1;
            manualInputTextFieldUiState2 = normalState;
            function6 = function4;
            function7 = function3;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.n
                public final Object invoke(Object obj, Object obj2) {
                    return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$3(manualInputTextFieldUiState2, manualInputDisplayModel, str2, function7, function5, function6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualInputBottomSheetContent$lambda$1$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualInputBottomSheetContent$lambda$2$0$0(final ManualInputDisplayModel manualInputDisplayModel, final ManualInputTextFieldUiState manualInputTextFieldUiState, final String str, final Function1 function1, final Function0 function0, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, s1.v.c(999232978, true, new Function3() { // from class: com.disney.hkdlcore.views.scanner.a
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0$0(manualInputDisplayModel, (h0.h) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, s1.v.c(1638966587, true, new Function3() { // from class: com.disney.hkdlcore.views.scanner.l
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0$1(manualInputDisplayModel, (h0.h) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, s1.v.c(-1895866470, true, new Function3() { // from class: com.disney.hkdlcore.views.scanner.r
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0$2(manualInputTextFieldUiState, str, manualInputDisplayModel, function1, (h0.h) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, (Object) null);
        final String infoText = manualInputDisplayModel.getInfoText();
        if (!ya.m.b(infoText)) {
            infoText = null;
        }
        if (infoText != null) {
            LazyListScope.item$default(lazyListScope, (Object) null, (Object) null, s1.v.c(1351067378, true, new Function3() { // from class: com.disney.hkdlcore.views.scanner.s
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0$4$0(manualInputDisplayModel, infoText, function0, (h0.h) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 3, (Object) null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualInputBottomSheetContent$lambda$2$0$0$0(final ManualInputDisplayModel manualInputDisplayModel, h0.h hVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(999232978, i, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ManualInputBottomSheet.kt:116)");
            }
            Modifier.a aVar = Modifier.a;
            boolean zChanged = composer.changed(manualInputDisplayModel);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d
                    public final Object invoke(Object obj) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0$0$0$0(manualInputDisplayModel, (d3.f0) obj);
                    }
                };
                composer.I(objO);
            }
            af.g(manualInputDisplayModel.getTitle(), d3.u.f(aVar, false, (Function1) objO, 1, (Object) null), b3.a.a(j70.c.hyperion_slate_900, composer, 0), (i3) null, u3.w.f(24), (k3.y) null, (k3.d0) null, k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 24576, 0, 261992);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualInputBottomSheetContent$lambda$2$0$0$0$0$0(ManualInputDisplayModel manualInputDisplayModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        ManualInputAccessibility accessibility = manualInputDisplayModel.getAccessibility();
        String titleContentDescription = accessibility != null ? accessibility.getTitleContentDescription() : null;
        if (titleContentDescription == null) {
            titleContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, titleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualInputBottomSheetContent$lambda$2$0$0$1(final ManualInputDisplayModel manualInputDisplayModel, h0.h hVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1638966587, i, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ManualInputBottomSheet.kt:131)");
            }
            Modifier modifierR = o2.r(Modifier.a, BitmapDescriptorFactory.HUE_RED, u3.h.h(12), BitmapDescriptorFactory.HUE_RED, u3.h.h(16), 5, (Object) null);
            boolean zChanged = composer.changed(manualInputDisplayModel);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.f
                    public final Object invoke(Object obj) {
                        return ManualInputBottomSheetKt.ManualInputBottomSheetContent$lambda$2$0$0$1$0$0(manualInputDisplayModel, (d3.f0) obj);
                    }
                };
                composer.I(objO);
            }
            af.g(manualInputDisplayModel.getContent(), d3.u.f(modifierR, false, (Function1) objO, 1, (Object) null), b3.a.a(j70.c.hyperion_slate_900, composer, 0), (i3) null, u3.w.f(16), (k3.y) null, (k3.d0) null, k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, u3.w.f(24), r3.v.a.b(), false, 3, 0, (Function1) null, (z2) null, composer, 24576, 25008, 239464);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualInputBottomSheetContent$lambda$2$0$0$1$0$0(ManualInputDisplayModel manualInputDisplayModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        ManualInputAccessibility accessibility = manualInputDisplayModel.getAccessibility();
        String descriptionContentDescription = accessibility != null ? accessibility.getDescriptionContentDescription() : null;
        if (descriptionContentDescription == null) {
            descriptionContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, descriptionContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualInputBottomSheetContent$lambda$2$0$0$2(ManualInputTextFieldUiState manualInputTextFieldUiState, String str, ManualInputDisplayModel manualInputDisplayModel, Function1 function1, h0.h hVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1895866470, i, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ManualInputBottomSheet.kt:152)");
            }
            Composable(manualInputTextFieldUiState, g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), str, manualInputDisplayModel.getInputType(), manualInputDisplayModel.getTextFieldLabel(), manualInputDisplayModel.getTextFieldInvalidText(), manualInputDisplayModel.getAccessibility(), function1, composer, 48, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualInputBottomSheetContent$lambda$2$0$0$4$0(ManualInputDisplayModel manualInputDisplayModel, String str, Function0 function0, h0.h hVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(hVar, "$this$item");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1351067378, i, -1, "com.disney.hkdlcore.views.scanner.ManualInputBottomSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ManualInputBottomSheet.kt:167)");
            }
            Modifier modifierR = o2.r(g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, u3.h.h(7), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13, (Object) null);
            ManualInputAccessibility accessibility = manualInputDisplayModel.getAccessibility();
            InfoSession(ViewKt.setSemanticsDescription(modifierR, accessibility != null ? accessibility.getInfoContentDescription() : null), str, function0, composer, 0, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HyperionButton ManualInputBottomSheetContent$lambda$2$1$0(ManualInputDisplayModel manualInputDisplayModel, final Function0 function0, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HyperionButton hyperionButton = new HyperionButton(context);
        hyperionButton.setPadding(0, 24, 0, 24);
        hyperionButton.setButtonType(HyperionButton.b.PRIMARY);
        hyperionButton.setText(manualInputDisplayModel.getApplyButtonText());
        ViewKt.setAutoBold(hyperionButton);
        hyperionButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlcore.views.scanner.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                function0.invoke();
            }
        });
        return hyperionButton;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ManualInputBottomSheetContent$lambda$3(ManualInputTextFieldUiState manualInputTextFieldUiState, ManualInputDisplayModel manualInputDisplayModel, String str, Function0 function0, Function0 function1, Function1 function2, int i, int i2, Composer composer, int i3) {
        ManualInputBottomSheetContent(manualInputTextFieldUiState, manualInputDisplayModel, str, function0, function1, function2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void PreviewManualInputBottomSheet(Composer composer, final int i) {
        Composer composerD = composer.D(-1512328129);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1512328129, i, -1, "com.disney.hkdlcore.views.scanner.PreviewManualInputBottomSheet (ManualInputBottomSheet.kt:308)");
            }
            ManualInputBottomSheetContent(null, new ManualInputDisplayModel(C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, null, C4Constants.LogDomain.DEFAULT, 0, null, 208, null), null, null, null, null, composerD, 0, 61);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.q
                public final Object invoke(Object obj, Object obj2) {
                    return ManualInputBottomSheetKt.PreviewManualInputBottomSheet$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewManualInputBottomSheet$lambda$0(int i, Composer composer, int i2) {
        PreviewManualInputBottomSheet(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
