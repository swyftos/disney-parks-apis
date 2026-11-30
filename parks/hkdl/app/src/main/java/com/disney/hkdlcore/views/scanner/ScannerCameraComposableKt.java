package com.disney.hkdlcore.views.scanner;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.AttributeSet;
import androidx.compose.foundation.layout.a4;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.s3;
import androidx.compose.foundation.layout.x3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.constants.AutomationID;
import com.disney.hkdlcore.extensions.ContextExtKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.viewmodels.ScannerCameraState;
import com.disney.hkdlcore.viewmodels.ScannerCameraViewModel;
import com.disney.hkdluilib.view.scanner.CameraAccessibility;
import com.disney.hkdluilib.view.scanner.CameraScanTicketView;
import com.disney.hkdluilib.view.scanner.CameraState;
import com.disney.hkdluilib.view.scanner.FloatingPromptDisplayModel;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g3.z2;
import java.util.List;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\u001a\u007f\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u001a\b\u0002\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00000\b\u0012\u0004\u0012\u00020\u00050\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u008b\u0001\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00002\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a1\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001f²\u0006\u000e\u0010\u0012\u001a\u0004\u0018\u00010\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u0014\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010\u001d\u001a\u00020\u00138\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002"}, d2 = {C4Constants.LogDomain.DEFAULT, "title", "Lcom/disney/hkdlcore/viewmodels/ScannerCameraViewModel;", "viewModel", "Lkotlin/Function0;", C4Constants.LogDomain.DEFAULT, "onClickCloseButton", "Lkotlin/Function1;", C4Constants.LogDomain.DEFAULT, "onScannedValidate", "manualInputLabel", "onClickManualInput", "content", "ScannerCameraComposable", "(Ljava/lang/String;Lcom/disney/hkdlcore/viewmodels/ScannerCameraViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "Lcom/disney/hkdlcore/viewmodels/ScannerCameraState;", "cameraState", C4Constants.LogDomain.DEFAULT, "showInvalidPrompt", "onPromptShown", "validateAndSendQrCodeResult", "ScannerCameraContent", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lcom/disney/hkdlcore/viewmodels/ScannerCameraState;ZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "TitleBar", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PreviewScannerTicketComposable", "(Landroidx/compose/runtime/Composer;I)V", "isOpenManualInputBottomSheet", "isLaunchedCamera", "hkdl-core-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nScannerCameraComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScannerCameraComposable.kt\ncom/disney/hkdlcore/views/scanner/ScannerCameraComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleResumePauseEffectScope\n*L\n1#1,300:1\n1282#2,6:301\n1282#2,6:307\n1282#2,6:314\n1282#2,6:320\n1282#2,6:326\n1282#2,6:332\n1282#2,6:338\n1282#2,6:344\n1282#2,6:350\n1282#2,6:356\n1282#2,6:363\n1282#2,6:407\n1282#2,6:413\n1282#2,6:424\n1282#2,6:430\n1282#2,6:475\n1282#2,6:481\n75#3:313\n75#3:362\n75#3:369\n70#4:370\n67#4,9:371\n77#4:423\n70#4:436\n67#4,9:437\n77#4:490\n80#5,6:380\n87#5,3:395\n90#5,2:404\n94#5:422\n80#5,6:446\n87#5,3:461\n90#5,2:470\n94#5:489\n391#6,9:386\n400#6:406\n401#6,2:420\n391#6,9:452\n400#6:472\n401#6,2:487\n4360#7,6:398\n4360#7,6:464\n113#8:419\n113#8:473\n113#8:474\n85#9:491\n85#9:492\n85#9:493\n85#9:499\n117#9,2:500\n713#10,5:494\n*S KotlinDebug\n*F\n+ 1 ScannerCameraComposable.kt\ncom/disney/hkdlcore/views/scanner/ScannerCameraComposableKt\n*L\n62#1:301,6\n63#1:307,6\n83#1:314,6\n88#1:320,6\n100#1:326,6\n124#1:332,6\n116#1:338,6\n139#1:344,6\n140#1:350,6\n141#1:356,6\n144#1:363,6\n164#1:407,6\n167#1:413,6\n257#1:424,6\n261#1:430,6\n270#1:475,6\n280#1:481,6\n68#1:313\n143#1:362\n145#1:369\n157#1:370\n157#1:371,9\n157#1:423\n259#1:436\n259#1:437,9\n259#1:490\n157#1:380,6\n157#1:395,3\n157#1:404,2\n157#1:422\n259#1:446,6\n259#1:461,3\n259#1:470,2\n259#1:489\n157#1:386,9\n157#1:406\n157#1:420,2\n259#1:452,9\n259#1:472\n259#1:487,2\n157#1:398,6\n259#1:464,6\n245#1:419\n267#1:473\n268#1:474\n69#1:491\n70#1:492\n71#1:493\n144#1:499\n144#1:500,2\n96#1:494,5\n*E\n"})
public final class ScannerCameraComposableKt {
    public static final void PreviewScannerTicketComposable(Composer composer, final int i) {
        Composer composerD = composer.D(343611778);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(343611778, i, -1, "com.disney.hkdlcore.views.scanner.PreviewScannerTicketComposable (ScannerCameraComposable.kt:294)");
            }
            ScannerCameraContent(Modifier.a, C4Constants.LogDomain.DEFAULT, null, false, null, null, null, null, null, composerD, 54, 508);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.w0
                public final Object invoke(Object obj, Object obj2) {
                    return ScannerCameraComposableKt.PreviewScannerTicketComposable$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewScannerTicketComposable$lambda$0(int i, Composer composer, int i2) {
        PreviewScannerTicketComposable(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0126  */
    /* JADX WARN: Code duplicated, block: B:101:0x0128  */
    /* JADX WARN: Code duplicated, block: B:103:0x012c  */
    /* JADX WARN: Code duplicated, block: B:104:0x012e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0135  */
    /* JADX WARN: Code duplicated, block: B:110:0x0188  */
    /* JADX WARN: Code duplicated, block: B:112:0x0190  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:118:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:122:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:124:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:127:0x020f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0217  */
    /* JADX WARN: Code duplicated, block: B:131:0x0221  */
    /* JADX WARN: Code duplicated, block: B:133:0x0234  */
    /* JADX WARN: Code duplicated, block: B:135:0x023d  */
    /* JADX WARN: Code duplicated, block: B:136:0x0240  */
    /* JADX WARN: Code duplicated, block: B:139:0x0247  */
    /* JADX WARN: Code duplicated, block: B:140:0x024e  */
    /* JADX WARN: Code duplicated, block: B:143:0x025d  */
    /* JADX WARN: Code duplicated, block: B:145:0x0265  */
    /* JADX WARN: Code duplicated, block: B:148:0x027d  */
    /* JADX WARN: Code duplicated, block: B:149:0x0280  */
    /* JADX WARN: Code duplicated, block: B:152:0x028a  */
    /* JADX WARN: Code duplicated, block: B:154:0x0292  */
    /* JADX WARN: Code duplicated, block: B:157:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:162:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:89:0x0104  */
    /* JADX WARN: Code duplicated, block: B:91:0x0107  */
    /* JADX WARN: Code duplicated, block: B:93:0x0113  */
    /* JADX WARN: Code duplicated, block: B:95:0x011e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0121  */
    /* JADX WARN: Code duplicated, block: B:98:0x0123  */
    public static final void ScannerCameraComposable(String str, final ScannerCameraViewModel scannerCameraViewModel, Function0<Unit> function0, Function1<? super List<String>, Unit> function1, String str2, Function0<Unit> function2, Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function4;
        int i4;
        Function1<? super List<String>, Unit> function5;
        int i5;
        int i6;
        String str3;
        int i7;
        int i8;
        int i9;
        int i10;
        Function2<? super Composer, ? super Integer, Unit> function6;
        int i11;
        boolean z;
        Composer composer2;
        final String str4;
        final Function0<Unit> function7;
        final Function0<Unit> function8;
        final Function2<? super Composer, ? super Integer, Unit> function9;
        final Function1<? super List<String>, Unit> function10;
        final String str5;
        d3 d3VarF;
        String str6;
        Function0<Unit> function11;
        final Function1<? super List<String>, Unit> function12;
        String str7;
        Function0<Unit> function13;
        Function2<? super Composer, ? super Integer, Unit> function14;
        final Context context;
        n3 n3VarA;
        boolean zR;
        Object objO;
        d.x xVarD;
        boolean zR2;
        Object objO2;
        n3 n3Var;
        boolean zR3;
        Object objO3;
        String str8;
        String strLocalize;
        boolean zR4;
        Object objO4;
        boolean z2;
        boolean z3;
        Object objO5;
        Object objO6;
        Object objO7;
        Intrinsics.checkNotNullParameter(scannerCameraViewModel, "viewModel");
        Composer composerD = composer.D(1440028308);
        int i12 = i2 & 1;
        if (i12 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(scannerCameraViewModel) ? 32 : 16;
        }
        int i13 = i2 & 4;
        if (i13 == 0) {
            if ((i & 384) == 0) {
                function4 = function0;
                i3 |= composerD.R(function4) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function5 = function1;
                    if (composerD.R(function5)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        str3 = str2;
                        if (composerD.changed(str3)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        if ((196608 & i) == 0) {
                            if (composerD.R(function2)) {
                                i9 = 131072;
                            } else {
                                i9 = 65536;
                            }
                            i3 |= i9;
                        }
                        i10 = i2 & 64;
                        if (i10 != 0) {
                            i3 |= 1572864;
                            function6 = function3;
                        } else {
                            function6 = function3;
                            if ((i & 1572864) == 0) {
                                if (composerD.R(function6)) {
                                    i11 = 1048576;
                                } else {
                                    i11 = 524288;
                                }
                                i3 |= i11;
                            }
                        }
                        if ((i3 & 599187) != 599186) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (composerD.g(z, i3 & 1)) {
                            if (i12 != 0) {
                                str6 = null;
                            } else {
                                str6 = str;
                            }
                            if (i13 != 0) {
                                objO7 = composerD.O();
                                if (objO7 == Composer.a.a()) {
                                    objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                                        public final Object invoke() {
                                            return Unit.INSTANCE;
                                        }
                                    };
                                    composerD.I(objO7);
                                }
                                function11 = (Function0) objO7;
                            } else {
                                function11 = function4;
                            }
                            if (i4 != 0) {
                                objO6 = composerD.O();
                                if (objO6 == Composer.a.a()) {
                                    objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                                        public final Object invoke(Object obj) {
                                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                                        }
                                    };
                                    composerD.I(objO6);
                                }
                                function12 = (Function1) objO6;
                            } else {
                                function12 = function5;
                            }
                            if (i6 != 0) {
                                str7 = null;
                            } else {
                                str7 = str3;
                            }
                            if (i8 != 0) {
                                function13 = null;
                            } else {
                                function13 = function2;
                            }
                            if (i10 != 0) {
                                function14 = null;
                            } else {
                                function14 = function6;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
                            }
                            context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                            n3 n3VarA2 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
                            n3 n3VarB = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
                            n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
                            h.h hVar = new h.h();
                            zR = composerD.R(scannerCameraViewModel);
                            objO = composerD.O();
                            if (zR || objO == Composer.a.a()) {
                                objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                                    }
                                };
                                composerD.I(objO);
                            }
                            xVarD = d.e.d(hVar, (Function1) objO, composerD, 0);
                            Unit unit = Unit.INSTANCE;
                            zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
                            objO2 = composerD.O();
                            if (zR2) {
                                n3Var = n3VarA;
                            } else {
                                n3Var = n3VarA;
                                if (objO2 == Composer.a.a()) {
                                }
                                q5.j.i(unit, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                                zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                                objO3 = composerD.O();
                                if (zR3 || objO3 == Composer.a.a()) {
                                    objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                                    composerD.I(objO3);
                                }
                                k1.q0.g(unit, (Function2) objO3, composerD, 6);
                                if (ScannerCameraComposable$lambda$4(n3Var)) {
                                    composerD.v(887792924);
                                    if (function14 == null) {
                                        composerD.v(1751776869);
                                    } else {
                                        composerD.v(887792924);
                                        function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                                    }
                                    composerD.t();
                                } else {
                                    composerD.v(1747422734);
                                }
                                composerD.t();
                                if (str6 == null) {
                                    str8 = C4Constants.LogDomain.DEFAULT;
                                } else {
                                    str8 = str6;
                                }
                                ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$2 = ScannerCameraComposable$lambda$2(n3VarA2);
                                if (str7 == null) {
                                    strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                                } else {
                                    strLocalize = str7;
                                }
                                boolean zScannerCameraComposable$lambda$3 = ScannerCameraComposable$lambda$3(n3VarB);
                                zR4 = composerD.R(scannerCameraViewModel);
                                objO4 = composerD.O();
                                if (zR4 || objO4 == Composer.a.a()) {
                                    objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                        public final Object invoke() {
                                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                        }
                                    };
                                    composerD.I(objO4);
                                }
                                Function0 function15 = (Function0) objO4;
                                boolean zR5 = composerD.R(scannerCameraViewModel);
                                String str9 = str8;
                                if ((i3 & 7168) == 2048) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                z3 = zR5 | z2;
                                objO5 = composerD.O();
                                if (z3 || objO5 == Composer.a.a()) {
                                    objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                        public final Object invoke(Object obj) {
                                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                        }
                                    };
                                    composerD.I(objO5);
                                }
                                Function2<? super Composer, ? super Integer, Unit> function16 = function14;
                                composer2 = composerD;
                                ScannerCameraContent(null, str9, scannerCameraStateScannerCameraComposable$lambda$2, zScannerCameraComposable$lambda$3, strLocalize, function13, function11, function15, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                                if (androidx.compose.runtime.d.P()) {
                                    androidx.compose.runtime.d.X();
                                }
                                str4 = str6;
                                function10 = function12;
                                str5 = str7;
                                function7 = function13;
                                function8 = function11;
                                function9 = function16;
                            }
                            objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                                }
                            };
                            composerD.I(objO2);
                            q5.j.i(unit, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                            zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                            objO3 = composerD.O();
                            if (zR3) {
                                objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                                composerD.I(objO3);
                            } else {
                                objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                                composerD.I(objO3);
                            }
                            k1.q0.g(unit, (Function2) objO3, composerD, 6);
                            if (ScannerCameraComposable$lambda$4(n3Var)) {
                                composerD.v(887792924);
                                if (function14 == null) {
                                    composerD.v(1751776869);
                                } else {
                                    composerD.v(887792924);
                                    function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                                }
                                composerD.t();
                            } else {
                                composerD.v(1747422734);
                            }
                            composerD.t();
                            if (str6 == null) {
                                str8 = C4Constants.LogDomain.DEFAULT;
                            } else {
                                str8 = str6;
                            }
                            ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$3 = ScannerCameraComposable$lambda$2(n3VarA2);
                            if (str7 == null) {
                                strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                            } else {
                                strLocalize = str7;
                            }
                            boolean zScannerCameraComposable$lambda$4 = ScannerCameraComposable$lambda$3(n3VarB);
                            zR4 = composerD.R(scannerCameraViewModel);
                            objO4 = composerD.O();
                            if (zR4) {
                                objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                    public final Object invoke() {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                    }
                                };
                                composerD.I(objO4);
                            } else {
                                objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                    public final Object invoke() {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            Function0 function17 = (Function0) objO4;
                            boolean zR6 = composerD.R(scannerCameraViewModel);
                            String str10 = str8;
                            if ((i3 & 7168) == 2048) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            z3 = zR6 | z2;
                            objO5 = composerD.O();
                            if (z3) {
                                objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                    }
                                };
                                composerD.I(objO5);
                            } else {
                                objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            Function2<? super Composer, ? super Integer, Unit> function18 = function14;
                            composer2 = composerD;
                            ScannerCameraContent(null, str10, scannerCameraStateScannerCameraComposable$lambda$3, zScannerCameraComposable$lambda$4, strLocalize, function13, function11, function17, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str4 = str6;
                            function10 = function12;
                            str5 = str7;
                            function7 = function13;
                            function8 = function11;
                            function9 = function18;
                        } else {
                            composer2 = composerD;
                            composer2.r();
                            str4 = str;
                            function7 = function2;
                            function8 = function4;
                            function9 = function6;
                            function10 = function5;
                            str5 = str3;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                                public final Object invoke(Object obj, Object obj2) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 196608;
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        i3 |= 1572864;
                        function6 = function3;
                    } else {
                        function6 = function3;
                        if ((i & 1572864) == 0) {
                            if (composerD.R(function6)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                            i3 |= i11;
                        }
                    }
                    if ((i3 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerD.g(z, i3 & 1)) {
                        if (i12 != 0) {
                            str6 = null;
                        } else {
                            str6 = str;
                        }
                        if (i13 != 0) {
                            objO7 = composerD.O();
                            if (objO7 == Composer.a.a()) {
                                objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerD.I(objO7);
                            }
                            function11 = (Function0) objO7;
                        } else {
                            function11 = function4;
                        }
                        if (i4 != 0) {
                            objO6 = composerD.O();
                            if (objO6 == Composer.a.a()) {
                                objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                                    }
                                };
                                composerD.I(objO6);
                            }
                            function12 = (Function1) objO6;
                        } else {
                            function12 = function5;
                        }
                        if (i6 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i8 != 0) {
                            function13 = null;
                        } else {
                            function13 = function2;
                        }
                        if (i10 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
                        }
                        context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                        n3 n3VarA3 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
                        n3 n3VarB2 = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
                        n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
                        h.h hVar2 = new h.h();
                        zR = composerD.R(scannerCameraViewModel);
                        objO = composerD.O();
                        if (zR) {
                            objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                                }
                            };
                            composerD.I(objO);
                        }
                        xVarD = d.e.d(hVar2, (Function1) objO, composerD, 0);
                        Unit unit2 = Unit.INSTANCE;
                        zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
                        objO2 = composerD.O();
                        if (zR2) {
                            n3Var = n3VarA;
                            if (objO2 == Composer.a.a()) {
                            }
                            q5.j.i(unit2, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                            zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                            objO3 = composerD.O();
                            if (zR3) {
                                objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                                composerD.I(objO3);
                            } else {
                                objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                                composerD.I(objO3);
                            }
                            k1.q0.g(unit2, (Function2) objO3, composerD, 6);
                            if (ScannerCameraComposable$lambda$4(n3Var)) {
                                composerD.v(887792924);
                                if (function14 == null) {
                                    composerD.v(1751776869);
                                } else {
                                    composerD.v(887792924);
                                    function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                                }
                                composerD.t();
                            } else {
                                composerD.v(1747422734);
                            }
                            composerD.t();
                            if (str6 == null) {
                                str8 = C4Constants.LogDomain.DEFAULT;
                            } else {
                                str8 = str6;
                            }
                            ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$4 = ScannerCameraComposable$lambda$2(n3VarA3);
                            if (str7 == null) {
                                strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                            } else {
                                strLocalize = str7;
                            }
                            boolean zScannerCameraComposable$lambda$5 = ScannerCameraComposable$lambda$3(n3VarB2);
                            zR4 = composerD.R(scannerCameraViewModel);
                            objO4 = composerD.O();
                            if (zR4) {
                                objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                    public final Object invoke() {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                    }
                                };
                                composerD.I(objO4);
                            } else {
                                objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                    public final Object invoke() {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            Function0 function19 = (Function0) objO4;
                            boolean zR7 = composerD.R(scannerCameraViewModel);
                            String str11 = str8;
                            if ((i3 & 7168) == 2048) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            z3 = zR7 | z2;
                            objO5 = composerD.O();
                            if (z3) {
                                objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                    }
                                };
                                composerD.I(objO5);
                            } else {
                                objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            Function2<? super Composer, ? super Integer, Unit> function110 = function14;
                            composer2 = composerD;
                            ScannerCameraContent(null, str11, scannerCameraStateScannerCameraComposable$lambda$4, zScannerCameraComposable$lambda$5, strLocalize, function13, function11, function19, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str4 = str6;
                            function10 = function12;
                            str5 = str7;
                            function7 = function13;
                            function8 = function11;
                            function9 = function110;
                        } else {
                            n3Var = n3VarA;
                        }
                        objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                            }
                        };
                        composerD.I(objO2);
                        q5.j.i(unit2, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                        zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                        objO3 = composerD.O();
                        if (zR3) {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        }
                        k1.q0.g(unit2, (Function2) objO3, composerD, 6);
                        if (ScannerCameraComposable$lambda$4(n3Var)) {
                            composerD.v(887792924);
                            if (function14 == null) {
                                composerD.v(1751776869);
                            } else {
                                composerD.v(887792924);
                                function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                            }
                            composerD.t();
                        } else {
                            composerD.v(1747422734);
                        }
                        composerD.t();
                        if (str6 == null) {
                            str8 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str8 = str6;
                        }
                        ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$5 = ScannerCameraComposable$lambda$2(n3VarA3);
                        if (str7 == null) {
                            strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                        } else {
                            strLocalize = str7;
                        }
                        boolean zScannerCameraComposable$lambda$6 = ScannerCameraComposable$lambda$3(n3VarB2);
                        zR4 = composerD.R(scannerCameraViewModel);
                        objO4 = composerD.O();
                        if (zR4) {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        }
                        Function0 function111 = (Function0) objO4;
                        boolean zR8 = composerD.R(scannerCameraViewModel);
                        String str12 = str8;
                        if ((i3 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = zR8 | z2;
                        objO5 = composerD.O();
                        if (z3) {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        Function2<? super Composer, ? super Integer, Unit> function112 = function14;
                        composer2 = composerD;
                        ScannerCameraContent(null, str12, scannerCameraStateScannerCameraComposable$lambda$5, zScannerCameraComposable$lambda$6, strLocalize, function13, function11, function111, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str4 = str6;
                        function10 = function12;
                        str5 = str7;
                        function7 = function13;
                        function8 = function11;
                        function9 = function112;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        str4 = str;
                        function7 = function2;
                        function8 = function4;
                        function9 = function6;
                        function10 = function5;
                        str5 = str3;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                            public final Object invoke(Object obj, Object obj2) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                str3 = str2;
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        if (composerD.R(function2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        i3 |= 1572864;
                        function6 = function3;
                    } else {
                        function6 = function3;
                        if ((i & 1572864) == 0) {
                            if (composerD.R(function6)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                            i3 |= i11;
                        }
                    }
                    if ((i3 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerD.g(z, i3 & 1)) {
                        if (i12 != 0) {
                            str6 = null;
                        } else {
                            str6 = str;
                        }
                        if (i13 != 0) {
                            objO7 = composerD.O();
                            if (objO7 == Composer.a.a()) {
                                objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerD.I(objO7);
                            }
                            function11 = (Function0) objO7;
                        } else {
                            function11 = function4;
                        }
                        if (i4 != 0) {
                            objO6 = composerD.O();
                            if (objO6 == Composer.a.a()) {
                                objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                                    }
                                };
                                composerD.I(objO6);
                            }
                            function12 = (Function1) objO6;
                        } else {
                            function12 = function5;
                        }
                        if (i6 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i8 != 0) {
                            function13 = null;
                        } else {
                            function13 = function2;
                        }
                        if (i10 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
                        }
                        context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                        n3 n3VarA4 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
                        n3 n3VarB3 = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
                        n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
                        h.h hVar3 = new h.h();
                        zR = composerD.R(scannerCameraViewModel);
                        objO = composerD.O();
                        if (zR) {
                            objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                                }
                            };
                            composerD.I(objO);
                        }
                        xVarD = d.e.d(hVar3, (Function1) objO, composerD, 0);
                        Unit unit3 = Unit.INSTANCE;
                        zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
                        objO2 = composerD.O();
                        if (zR2) {
                            n3Var = n3VarA;
                            if (objO2 == Composer.a.a()) {
                            }
                            q5.j.i(unit3, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                            zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                            objO3 = composerD.O();
                            if (zR3) {
                                objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                                composerD.I(objO3);
                            } else {
                                objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                                composerD.I(objO3);
                            }
                            k1.q0.g(unit3, (Function2) objO3, composerD, 6);
                            if (ScannerCameraComposable$lambda$4(n3Var)) {
                                composerD.v(887792924);
                                if (function14 == null) {
                                    composerD.v(1751776869);
                                } else {
                                    composerD.v(887792924);
                                    function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                                }
                                composerD.t();
                            } else {
                                composerD.v(1747422734);
                            }
                            composerD.t();
                            if (str6 == null) {
                                str8 = C4Constants.LogDomain.DEFAULT;
                            } else {
                                str8 = str6;
                            }
                            ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$6 = ScannerCameraComposable$lambda$2(n3VarA4);
                            if (str7 == null) {
                                strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                            } else {
                                strLocalize = str7;
                            }
                            boolean zScannerCameraComposable$lambda$7 = ScannerCameraComposable$lambda$3(n3VarB3);
                            zR4 = composerD.R(scannerCameraViewModel);
                            objO4 = composerD.O();
                            if (zR4) {
                                objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                    public final Object invoke() {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                    }
                                };
                                composerD.I(objO4);
                            } else {
                                objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                    public final Object invoke() {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            Function0 function113 = (Function0) objO4;
                            boolean zR9 = composerD.R(scannerCameraViewModel);
                            String str13 = str8;
                            if ((i3 & 7168) == 2048) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            z3 = zR9 | z2;
                            objO5 = composerD.O();
                            if (z3) {
                                objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                    }
                                };
                                composerD.I(objO5);
                            } else {
                                objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            Function2<? super Composer, ? super Integer, Unit> function114 = function14;
                            composer2 = composerD;
                            ScannerCameraContent(null, str13, scannerCameraStateScannerCameraComposable$lambda$6, zScannerCameraComposable$lambda$7, strLocalize, function13, function11, function113, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str4 = str6;
                            function10 = function12;
                            str5 = str7;
                            function7 = function13;
                            function8 = function11;
                            function9 = function114;
                        } else {
                            n3Var = n3VarA;
                        }
                        objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                            }
                        };
                        composerD.I(objO2);
                        q5.j.i(unit3, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                        zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                        objO3 = composerD.O();
                        if (zR3) {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        }
                        k1.q0.g(unit3, (Function2) objO3, composerD, 6);
                        if (ScannerCameraComposable$lambda$4(n3Var)) {
                            composerD.v(887792924);
                            if (function14 == null) {
                                composerD.v(1751776869);
                            } else {
                                composerD.v(887792924);
                                function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                            }
                            composerD.t();
                        } else {
                            composerD.v(1747422734);
                        }
                        composerD.t();
                        if (str6 == null) {
                            str8 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str8 = str6;
                        }
                        ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$7 = ScannerCameraComposable$lambda$2(n3VarA4);
                        if (str7 == null) {
                            strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                        } else {
                            strLocalize = str7;
                        }
                        boolean zScannerCameraComposable$lambda$8 = ScannerCameraComposable$lambda$3(n3VarB3);
                        zR4 = composerD.R(scannerCameraViewModel);
                        objO4 = composerD.O();
                        if (zR4) {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        }
                        Function0 function115 = (Function0) objO4;
                        boolean zR10 = composerD.R(scannerCameraViewModel);
                        String str14 = str8;
                        if ((i3 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = zR10 | z2;
                        objO5 = composerD.O();
                        if (z3) {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        Function2<? super Composer, ? super Integer, Unit> function116 = function14;
                        composer2 = composerD;
                        ScannerCameraContent(null, str14, scannerCameraStateScannerCameraComposable$lambda$7, zScannerCameraComposable$lambda$8, strLocalize, function13, function11, function115, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str4 = str6;
                        function10 = function12;
                        str5 = str7;
                        function7 = function13;
                        function8 = function11;
                        function9 = function116;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        str4 = str;
                        function7 = function2;
                        function8 = function4;
                        function9 = function6;
                        function10 = function5;
                        str5 = str3;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                            public final Object invoke(Object obj, Object obj2) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                    function6 = function3;
                } else {
                    function6 = function3;
                    if ((i & 1572864) == 0) {
                        if (composerD.R(function6)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i12 != 0) {
                        str6 = null;
                    } else {
                        str6 = str;
                    }
                    if (i13 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.a.a()) {
                            objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO7);
                        }
                        function11 = (Function0) objO7;
                    } else {
                        function11 = function4;
                    }
                    if (i4 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.a.a()) {
                            objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                                }
                            };
                            composerD.I(objO6);
                        }
                        function12 = (Function1) objO6;
                    } else {
                        function12 = function5;
                    }
                    if (i6 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i8 != 0) {
                        function13 = null;
                    } else {
                        function13 = function2;
                    }
                    if (i10 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
                    }
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    n3 n3VarA5 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
                    n3 n3VarB4 = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
                    n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
                    h.h hVar4 = new h.h();
                    zR = composerD.R(scannerCameraViewModel);
                    objO = composerD.O();
                    if (zR) {
                        objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerD.I(objO);
                    }
                    xVarD = d.e.d(hVar4, (Function1) objO, composerD, 0);
                    Unit unit4 = Unit.INSTANCE;
                    zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
                    objO2 = composerD.O();
                    if (zR2) {
                        n3Var = n3VarA;
                        if (objO2 == Composer.a.a()) {
                        }
                        q5.j.i(unit4, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                        zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                        objO3 = composerD.O();
                        if (zR3) {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        }
                        k1.q0.g(unit4, (Function2) objO3, composerD, 6);
                        if (ScannerCameraComposable$lambda$4(n3Var)) {
                            composerD.v(887792924);
                            if (function14 == null) {
                                composerD.v(1751776869);
                            } else {
                                composerD.v(887792924);
                                function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                            }
                            composerD.t();
                        } else {
                            composerD.v(1747422734);
                        }
                        composerD.t();
                        if (str6 == null) {
                            str8 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str8 = str6;
                        }
                        ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$8 = ScannerCameraComposable$lambda$2(n3VarA5);
                        if (str7 == null) {
                            strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                        } else {
                            strLocalize = str7;
                        }
                        boolean zScannerCameraComposable$lambda$9 = ScannerCameraComposable$lambda$3(n3VarB4);
                        zR4 = composerD.R(scannerCameraViewModel);
                        objO4 = composerD.O();
                        if (zR4) {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        }
                        Function0 function117 = (Function0) objO4;
                        boolean zR11 = composerD.R(scannerCameraViewModel);
                        String str15 = str8;
                        if ((i3 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = zR11 | z2;
                        objO5 = composerD.O();
                        if (z3) {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        Function2<? super Composer, ? super Integer, Unit> function118 = function14;
                        composer2 = composerD;
                        ScannerCameraContent(null, str15, scannerCameraStateScannerCameraComposable$lambda$8, zScannerCameraComposable$lambda$9, strLocalize, function13, function11, function117, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str4 = str6;
                        function10 = function12;
                        str5 = str7;
                        function7 = function13;
                        function8 = function11;
                        function9 = function118;
                    } else {
                        n3Var = n3VarA;
                    }
                    objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                        }
                    };
                    composerD.I(objO2);
                    q5.j.i(unit4, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                    zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                    objO3 = composerD.O();
                    if (zR3) {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    }
                    k1.q0.g(unit4, (Function2) objO3, composerD, 6);
                    if (ScannerCameraComposable$lambda$4(n3Var)) {
                        composerD.v(887792924);
                        if (function14 == null) {
                            composerD.v(1751776869);
                        } else {
                            composerD.v(887792924);
                            function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                        }
                        composerD.t();
                    } else {
                        composerD.v(1747422734);
                    }
                    composerD.t();
                    if (str6 == null) {
                        str8 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str8 = str6;
                    }
                    ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$9 = ScannerCameraComposable$lambda$2(n3VarA5);
                    if (str7 == null) {
                        strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                    } else {
                        strLocalize = str7;
                    }
                    boolean zScannerCameraComposable$lambda$10 = ScannerCameraComposable$lambda$3(n3VarB4);
                    zR4 = composerD.R(scannerCameraViewModel);
                    objO4 = composerD.O();
                    if (zR4) {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function0 function119 = (Function0) objO4;
                    boolean zR12 = composerD.R(scannerCameraViewModel);
                    String str16 = str8;
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zR12 | z2;
                    objO5 = composerD.O();
                    if (z3) {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Function2<? super Composer, ? super Integer, Unit> function1110 = function14;
                    composer2 = composerD;
                    ScannerCameraContent(null, str16, scannerCameraStateScannerCameraComposable$lambda$9, zScannerCameraComposable$lambda$10, strLocalize, function13, function11, function119, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str4 = str6;
                    function10 = function12;
                    str5 = str7;
                    function7 = function13;
                    function8 = function11;
                    function9 = function1110;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    str4 = str;
                    function7 = function2;
                    function8 = function4;
                    function9 = function6;
                    function10 = function5;
                    str5 = str3;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                        public final Object invoke(Object obj, Object obj2) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function5 = function1;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    str3 = str2;
                    if (composerD.changed(str3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        if (composerD.R(function2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        i3 |= 1572864;
                        function6 = function3;
                    } else {
                        function6 = function3;
                        if ((i & 1572864) == 0) {
                            if (composerD.R(function6)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                            i3 |= i11;
                        }
                    }
                    if ((i3 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerD.g(z, i3 & 1)) {
                        if (i12 != 0) {
                            str6 = null;
                        } else {
                            str6 = str;
                        }
                        if (i13 != 0) {
                            objO7 = composerD.O();
                            if (objO7 == Composer.a.a()) {
                                objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerD.I(objO7);
                            }
                            function11 = (Function0) objO7;
                        } else {
                            function11 = function4;
                        }
                        if (i4 != 0) {
                            objO6 = composerD.O();
                            if (objO6 == Composer.a.a()) {
                                objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                                    }
                                };
                                composerD.I(objO6);
                            }
                            function12 = (Function1) objO6;
                        } else {
                            function12 = function5;
                        }
                        if (i6 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i8 != 0) {
                            function13 = null;
                        } else {
                            function13 = function2;
                        }
                        if (i10 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
                        }
                        context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                        n3 n3VarA6 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
                        n3 n3VarB5 = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
                        n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
                        h.h hVar5 = new h.h();
                        zR = composerD.R(scannerCameraViewModel);
                        objO = composerD.O();
                        if (zR) {
                            objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                                }
                            };
                            composerD.I(objO);
                        }
                        xVarD = d.e.d(hVar5, (Function1) objO, composerD, 0);
                        Unit unit5 = Unit.INSTANCE;
                        zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
                        objO2 = composerD.O();
                        if (zR2) {
                            n3Var = n3VarA;
                            if (objO2 == Composer.a.a()) {
                            }
                            q5.j.i(unit5, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                            zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                            objO3 = composerD.O();
                            if (zR3) {
                                objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                                composerD.I(objO3);
                            } else {
                                objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                                composerD.I(objO3);
                            }
                            k1.q0.g(unit5, (Function2) objO3, composerD, 6);
                            if (ScannerCameraComposable$lambda$4(n3Var)) {
                                composerD.v(887792924);
                                if (function14 == null) {
                                    composerD.v(1751776869);
                                } else {
                                    composerD.v(887792924);
                                    function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                                }
                                composerD.t();
                            } else {
                                composerD.v(1747422734);
                            }
                            composerD.t();
                            if (str6 == null) {
                                str8 = C4Constants.LogDomain.DEFAULT;
                            } else {
                                str8 = str6;
                            }
                            ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$10 = ScannerCameraComposable$lambda$2(n3VarA6);
                            if (str7 == null) {
                                strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                            } else {
                                strLocalize = str7;
                            }
                            boolean zScannerCameraComposable$lambda$11 = ScannerCameraComposable$lambda$3(n3VarB5);
                            zR4 = composerD.R(scannerCameraViewModel);
                            objO4 = composerD.O();
                            if (zR4) {
                                objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                    public final Object invoke() {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                    }
                                };
                                composerD.I(objO4);
                            } else {
                                objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                    public final Object invoke() {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            Function0 function1111 = (Function0) objO4;
                            boolean zR13 = composerD.R(scannerCameraViewModel);
                            String str17 = str8;
                            if ((i3 & 7168) == 2048) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            z3 = zR13 | z2;
                            objO5 = composerD.O();
                            if (z3) {
                                objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                    }
                                };
                                composerD.I(objO5);
                            } else {
                                objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            Function2<? super Composer, ? super Integer, Unit> function1112 = function14;
                            composer2 = composerD;
                            ScannerCameraContent(null, str17, scannerCameraStateScannerCameraComposable$lambda$10, zScannerCameraComposable$lambda$11, strLocalize, function13, function11, function1111, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str4 = str6;
                            function10 = function12;
                            str5 = str7;
                            function7 = function13;
                            function8 = function11;
                            function9 = function1112;
                        } else {
                            n3Var = n3VarA;
                        }
                        objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                            }
                        };
                        composerD.I(objO2);
                        q5.j.i(unit5, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                        zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                        objO3 = composerD.O();
                        if (zR3) {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        }
                        k1.q0.g(unit5, (Function2) objO3, composerD, 6);
                        if (ScannerCameraComposable$lambda$4(n3Var)) {
                            composerD.v(887792924);
                            if (function14 == null) {
                                composerD.v(1751776869);
                            } else {
                                composerD.v(887792924);
                                function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                            }
                            composerD.t();
                        } else {
                            composerD.v(1747422734);
                        }
                        composerD.t();
                        if (str6 == null) {
                            str8 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str8 = str6;
                        }
                        ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$11 = ScannerCameraComposable$lambda$2(n3VarA6);
                        if (str7 == null) {
                            strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                        } else {
                            strLocalize = str7;
                        }
                        boolean zScannerCameraComposable$lambda$12 = ScannerCameraComposable$lambda$3(n3VarB5);
                        zR4 = composerD.R(scannerCameraViewModel);
                        objO4 = composerD.O();
                        if (zR4) {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        }
                        Function0 function1113 = (Function0) objO4;
                        boolean zR14 = composerD.R(scannerCameraViewModel);
                        String str18 = str8;
                        if ((i3 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = zR14 | z2;
                        objO5 = composerD.O();
                        if (z3) {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        Function2<? super Composer, ? super Integer, Unit> function1114 = function14;
                        composer2 = composerD;
                        ScannerCameraContent(null, str18, scannerCameraStateScannerCameraComposable$lambda$11, zScannerCameraComposable$lambda$12, strLocalize, function13, function11, function1113, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str4 = str6;
                        function10 = function12;
                        str5 = str7;
                        function7 = function13;
                        function8 = function11;
                        function9 = function1114;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        str4 = str;
                        function7 = function2;
                        function8 = function4;
                        function9 = function6;
                        function10 = function5;
                        str5 = str3;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                            public final Object invoke(Object obj, Object obj2) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                    function6 = function3;
                } else {
                    function6 = function3;
                    if ((i & 1572864) == 0) {
                        if (composerD.R(function6)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i12 != 0) {
                        str6 = null;
                    } else {
                        str6 = str;
                    }
                    if (i13 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.a.a()) {
                            objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO7);
                        }
                        function11 = (Function0) objO7;
                    } else {
                        function11 = function4;
                    }
                    if (i4 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.a.a()) {
                            objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                                }
                            };
                            composerD.I(objO6);
                        }
                        function12 = (Function1) objO6;
                    } else {
                        function12 = function5;
                    }
                    if (i6 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i8 != 0) {
                        function13 = null;
                    } else {
                        function13 = function2;
                    }
                    if (i10 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
                    }
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    n3 n3VarA7 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
                    n3 n3VarB6 = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
                    n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
                    h.h hVar6 = new h.h();
                    zR = composerD.R(scannerCameraViewModel);
                    objO = composerD.O();
                    if (zR) {
                        objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerD.I(objO);
                    }
                    xVarD = d.e.d(hVar6, (Function1) objO, composerD, 0);
                    Unit unit6 = Unit.INSTANCE;
                    zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
                    objO2 = composerD.O();
                    if (zR2) {
                        n3Var = n3VarA;
                        if (objO2 == Composer.a.a()) {
                        }
                        q5.j.i(unit6, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                        zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                        objO3 = composerD.O();
                        if (zR3) {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        }
                        k1.q0.g(unit6, (Function2) objO3, composerD, 6);
                        if (ScannerCameraComposable$lambda$4(n3Var)) {
                            composerD.v(887792924);
                            if (function14 == null) {
                                composerD.v(1751776869);
                            } else {
                                composerD.v(887792924);
                                function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                            }
                            composerD.t();
                        } else {
                            composerD.v(1747422734);
                        }
                        composerD.t();
                        if (str6 == null) {
                            str8 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str8 = str6;
                        }
                        ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$12 = ScannerCameraComposable$lambda$2(n3VarA7);
                        if (str7 == null) {
                            strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                        } else {
                            strLocalize = str7;
                        }
                        boolean zScannerCameraComposable$lambda$13 = ScannerCameraComposable$lambda$3(n3VarB6);
                        zR4 = composerD.R(scannerCameraViewModel);
                        objO4 = composerD.O();
                        if (zR4) {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        }
                        Function0 function1115 = (Function0) objO4;
                        boolean zR15 = composerD.R(scannerCameraViewModel);
                        String str19 = str8;
                        if ((i3 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = zR15 | z2;
                        objO5 = composerD.O();
                        if (z3) {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        Function2<? super Composer, ? super Integer, Unit> function1116 = function14;
                        composer2 = composerD;
                        ScannerCameraContent(null, str19, scannerCameraStateScannerCameraComposable$lambda$12, zScannerCameraComposable$lambda$13, strLocalize, function13, function11, function1115, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str4 = str6;
                        function10 = function12;
                        str5 = str7;
                        function7 = function13;
                        function8 = function11;
                        function9 = function1116;
                    } else {
                        n3Var = n3VarA;
                    }
                    objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                        }
                    };
                    composerD.I(objO2);
                    q5.j.i(unit6, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                    zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                    objO3 = composerD.O();
                    if (zR3) {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    }
                    k1.q0.g(unit6, (Function2) objO3, composerD, 6);
                    if (ScannerCameraComposable$lambda$4(n3Var)) {
                        composerD.v(887792924);
                        if (function14 == null) {
                            composerD.v(1751776869);
                        } else {
                            composerD.v(887792924);
                            function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                        }
                        composerD.t();
                    } else {
                        composerD.v(1747422734);
                    }
                    composerD.t();
                    if (str6 == null) {
                        str8 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str8 = str6;
                    }
                    ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$13 = ScannerCameraComposable$lambda$2(n3VarA7);
                    if (str7 == null) {
                        strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                    } else {
                        strLocalize = str7;
                    }
                    boolean zScannerCameraComposable$lambda$14 = ScannerCameraComposable$lambda$3(n3VarB6);
                    zR4 = composerD.R(scannerCameraViewModel);
                    objO4 = composerD.O();
                    if (zR4) {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function0 function1117 = (Function0) objO4;
                    boolean zR16 = composerD.R(scannerCameraViewModel);
                    String str110 = str8;
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zR16 | z2;
                    objO5 = composerD.O();
                    if (z3) {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Function2<? super Composer, ? super Integer, Unit> function1118 = function14;
                    composer2 = composerD;
                    ScannerCameraContent(null, str110, scannerCameraStateScannerCameraComposable$lambda$13, zScannerCameraComposable$lambda$14, strLocalize, function13, function11, function1117, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str4 = str6;
                    function10 = function12;
                    str5 = str7;
                    function7 = function13;
                    function8 = function11;
                    function9 = function1118;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    str4 = str;
                    function7 = function2;
                    function8 = function4;
                    function9 = function6;
                    function10 = function5;
                    str5 = str3;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                        public final Object invoke(Object obj, Object obj2) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            str3 = str2;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    if (composerD.R(function2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                    function6 = function3;
                } else {
                    function6 = function3;
                    if ((i & 1572864) == 0) {
                        if (composerD.R(function6)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i12 != 0) {
                        str6 = null;
                    } else {
                        str6 = str;
                    }
                    if (i13 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.a.a()) {
                            objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO7);
                        }
                        function11 = (Function0) objO7;
                    } else {
                        function11 = function4;
                    }
                    if (i4 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.a.a()) {
                            objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                                }
                            };
                            composerD.I(objO6);
                        }
                        function12 = (Function1) objO6;
                    } else {
                        function12 = function5;
                    }
                    if (i6 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i8 != 0) {
                        function13 = null;
                    } else {
                        function13 = function2;
                    }
                    if (i10 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
                    }
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    n3 n3VarA8 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
                    n3 n3VarB7 = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
                    n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
                    h.h hVar7 = new h.h();
                    zR = composerD.R(scannerCameraViewModel);
                    objO = composerD.O();
                    if (zR) {
                        objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerD.I(objO);
                    }
                    xVarD = d.e.d(hVar7, (Function1) objO, composerD, 0);
                    Unit unit7 = Unit.INSTANCE;
                    zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
                    objO2 = composerD.O();
                    if (zR2) {
                        n3Var = n3VarA;
                        if (objO2 == Composer.a.a()) {
                        }
                        q5.j.i(unit7, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                        zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                        objO3 = composerD.O();
                        if (zR3) {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        }
                        k1.q0.g(unit7, (Function2) objO3, composerD, 6);
                        if (ScannerCameraComposable$lambda$4(n3Var)) {
                            composerD.v(887792924);
                            if (function14 == null) {
                                composerD.v(1751776869);
                            } else {
                                composerD.v(887792924);
                                function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                            }
                            composerD.t();
                        } else {
                            composerD.v(1747422734);
                        }
                        composerD.t();
                        if (str6 == null) {
                            str8 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str8 = str6;
                        }
                        ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$14 = ScannerCameraComposable$lambda$2(n3VarA8);
                        if (str7 == null) {
                            strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                        } else {
                            strLocalize = str7;
                        }
                        boolean zScannerCameraComposable$lambda$15 = ScannerCameraComposable$lambda$3(n3VarB7);
                        zR4 = composerD.R(scannerCameraViewModel);
                        objO4 = composerD.O();
                        if (zR4) {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        }
                        Function0 function1119 = (Function0) objO4;
                        boolean zR17 = composerD.R(scannerCameraViewModel);
                        String str111 = str8;
                        if ((i3 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = zR17 | z2;
                        objO5 = composerD.O();
                        if (z3) {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        Function2<? super Composer, ? super Integer, Unit> function11110 = function14;
                        composer2 = composerD;
                        ScannerCameraContent(null, str111, scannerCameraStateScannerCameraComposable$lambda$14, zScannerCameraComposable$lambda$15, strLocalize, function13, function11, function1119, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str4 = str6;
                        function10 = function12;
                        str5 = str7;
                        function7 = function13;
                        function8 = function11;
                        function9 = function11110;
                    } else {
                        n3Var = n3VarA;
                    }
                    objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                        }
                    };
                    composerD.I(objO2);
                    q5.j.i(unit7, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                    zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                    objO3 = composerD.O();
                    if (zR3) {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    }
                    k1.q0.g(unit7, (Function2) objO3, composerD, 6);
                    if (ScannerCameraComposable$lambda$4(n3Var)) {
                        composerD.v(887792924);
                        if (function14 == null) {
                            composerD.v(1751776869);
                        } else {
                            composerD.v(887792924);
                            function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                        }
                        composerD.t();
                    } else {
                        composerD.v(1747422734);
                    }
                    composerD.t();
                    if (str6 == null) {
                        str8 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str8 = str6;
                    }
                    ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$15 = ScannerCameraComposable$lambda$2(n3VarA8);
                    if (str7 == null) {
                        strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                    } else {
                        strLocalize = str7;
                    }
                    boolean zScannerCameraComposable$lambda$16 = ScannerCameraComposable$lambda$3(n3VarB7);
                    zR4 = composerD.R(scannerCameraViewModel);
                    objO4 = composerD.O();
                    if (zR4) {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function0 function11111 = (Function0) objO4;
                    boolean zR18 = composerD.R(scannerCameraViewModel);
                    String str112 = str8;
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zR18 | z2;
                    objO5 = composerD.O();
                    if (z3) {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Function2<? super Composer, ? super Integer, Unit> function11112 = function14;
                    composer2 = composerD;
                    ScannerCameraContent(null, str112, scannerCameraStateScannerCameraComposable$lambda$15, zScannerCameraComposable$lambda$16, strLocalize, function13, function11, function11111, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str4 = str6;
                    function10 = function12;
                    str5 = str7;
                    function7 = function13;
                    function8 = function11;
                    function9 = function11112;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    str4 = str;
                    function7 = function2;
                    function8 = function4;
                    function9 = function6;
                    function10 = function5;
                    str5 = str3;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                        public final Object invoke(Object obj, Object obj2) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
                function6 = function3;
            } else {
                function6 = function3;
                if ((i & 1572864) == 0) {
                    if (composerD.R(function6)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i12 != 0) {
                    str6 = null;
                } else {
                    str6 = str;
                }
                if (i13 != 0) {
                    objO7 = composerD.O();
                    if (objO7 == Composer.a.a()) {
                        objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO7);
                    }
                    function11 = (Function0) objO7;
                } else {
                    function11 = function4;
                }
                if (i4 != 0) {
                    objO6 = composerD.O();
                    if (objO6 == Composer.a.a()) {
                        objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                            }
                        };
                        composerD.I(objO6);
                    }
                    function12 = (Function1) objO6;
                } else {
                    function12 = function5;
                }
                if (i6 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i8 != 0) {
                    function13 = null;
                } else {
                    function13 = function2;
                }
                if (i10 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
                }
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                n3 n3VarA9 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarB8 = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
                n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
                h.h hVar8 = new h.h();
                zR = composerD.R(scannerCameraViewModel);
                objO = composerD.O();
                if (zR) {
                    objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerD.I(objO);
                }
                xVarD = d.e.d(hVar8, (Function1) objO, composerD, 0);
                Unit unit8 = Unit.INSTANCE;
                zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
                objO2 = composerD.O();
                if (zR2) {
                    n3Var = n3VarA;
                    if (objO2 == Composer.a.a()) {
                    }
                    q5.j.i(unit8, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                    zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                    objO3 = composerD.O();
                    if (zR3) {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    }
                    k1.q0.g(unit8, (Function2) objO3, composerD, 6);
                    if (ScannerCameraComposable$lambda$4(n3Var)) {
                        composerD.v(887792924);
                        if (function14 == null) {
                            composerD.v(1751776869);
                        } else {
                            composerD.v(887792924);
                            function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                        }
                        composerD.t();
                    } else {
                        composerD.v(1747422734);
                    }
                    composerD.t();
                    if (str6 == null) {
                        str8 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str8 = str6;
                    }
                    ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$16 = ScannerCameraComposable$lambda$2(n3VarA9);
                    if (str7 == null) {
                        strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                    } else {
                        strLocalize = str7;
                    }
                    boolean zScannerCameraComposable$lambda$17 = ScannerCameraComposable$lambda$3(n3VarB8);
                    zR4 = composerD.R(scannerCameraViewModel);
                    objO4 = composerD.O();
                    if (zR4) {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function0 function11113 = (Function0) objO4;
                    boolean zR19 = composerD.R(scannerCameraViewModel);
                    String str113 = str8;
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zR19 | z2;
                    objO5 = composerD.O();
                    if (z3) {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Function2<? super Composer, ? super Integer, Unit> function11114 = function14;
                    composer2 = composerD;
                    ScannerCameraContent(null, str113, scannerCameraStateScannerCameraComposable$lambda$16, zScannerCameraComposable$lambda$17, strLocalize, function13, function11, function11113, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str4 = str6;
                    function10 = function12;
                    str5 = str7;
                    function7 = function13;
                    function8 = function11;
                    function9 = function11114;
                } else {
                    n3Var = n3VarA;
                }
                objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                    public final Object invoke(Object obj) {
                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                    }
                };
                composerD.I(objO2);
                q5.j.i(unit8, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                objO3 = composerD.O();
                if (zR3) {
                    objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                    composerD.I(objO3);
                } else {
                    objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                    composerD.I(objO3);
                }
                k1.q0.g(unit8, (Function2) objO3, composerD, 6);
                if (ScannerCameraComposable$lambda$4(n3Var)) {
                    composerD.v(887792924);
                    if (function14 == null) {
                        composerD.v(1751776869);
                    } else {
                        composerD.v(887792924);
                        function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                    }
                    composerD.t();
                } else {
                    composerD.v(1747422734);
                }
                composerD.t();
                if (str6 == null) {
                    str8 = C4Constants.LogDomain.DEFAULT;
                } else {
                    str8 = str6;
                }
                ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$17 = ScannerCameraComposable$lambda$2(n3VarA9);
                if (str7 == null) {
                    strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                } else {
                    strLocalize = str7;
                }
                boolean zScannerCameraComposable$lambda$18 = ScannerCameraComposable$lambda$3(n3VarB8);
                zR4 = composerD.R(scannerCameraViewModel);
                objO4 = composerD.O();
                if (zR4) {
                    objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                        public final Object invoke() {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                        public final Object invoke() {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO4);
                }
                Function0 function11115 = (Function0) objO4;
                boolean zR110 = composerD.R(scannerCameraViewModel);
                String str114 = str8;
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zR110 | z2;
                objO5 = composerD.O();
                if (z3) {
                    objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                        }
                    };
                    composerD.I(objO5);
                } else {
                    objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                Function2<? super Composer, ? super Integer, Unit> function11116 = function14;
                composer2 = composerD;
                ScannerCameraContent(null, str114, scannerCameraStateScannerCameraComposable$lambda$17, zScannerCameraComposable$lambda$18, strLocalize, function13, function11, function11115, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str4 = str6;
                function10 = function12;
                str5 = str7;
                function7 = function13;
                function8 = function11;
                function9 = function11116;
            } else {
                composer2 = composerD;
                composer2.r();
                str4 = str;
                function7 = function2;
                function8 = function4;
                function9 = function6;
                function10 = function5;
                str5 = str3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                    public final Object invoke(Object obj, Object obj2) {
                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function4 = function0;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function5 = function1;
                if (composerD.R(function5)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    str3 = str2;
                    if (composerD.changed(str3)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    if ((196608 & i) == 0) {
                        if (composerD.R(function2)) {
                            i9 = 131072;
                        } else {
                            i9 = 65536;
                        }
                        i3 |= i9;
                    }
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        i3 |= 1572864;
                        function6 = function3;
                    } else {
                        function6 = function3;
                        if ((i & 1572864) == 0) {
                            if (composerD.R(function6)) {
                                i11 = 1048576;
                            } else {
                                i11 = 524288;
                            }
                            i3 |= i11;
                        }
                    }
                    if ((i3 & 599187) != 599186) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerD.g(z, i3 & 1)) {
                        if (i12 != 0) {
                            str6 = null;
                        } else {
                            str6 = str;
                        }
                        if (i13 != 0) {
                            objO7 = composerD.O();
                            if (objO7 == Composer.a.a()) {
                                objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerD.I(objO7);
                            }
                            function11 = (Function0) objO7;
                        } else {
                            function11 = function4;
                        }
                        if (i4 != 0) {
                            objO6 = composerD.O();
                            if (objO6 == Composer.a.a()) {
                                objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                                    }
                                };
                                composerD.I(objO6);
                            }
                            function12 = (Function1) objO6;
                        } else {
                            function12 = function5;
                        }
                        if (i6 != 0) {
                            str7 = null;
                        } else {
                            str7 = str3;
                        }
                        if (i8 != 0) {
                            function13 = null;
                        } else {
                            function13 = function2;
                        }
                        if (i10 != 0) {
                            function14 = null;
                        } else {
                            function14 = function6;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
                        }
                        context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                        n3 n3VarA10 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
                        n3 n3VarB9 = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
                        n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
                        h.h hVar9 = new h.h();
                        zR = composerD.R(scannerCameraViewModel);
                        objO = composerD.O();
                        if (zR) {
                            objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                                }
                            };
                            composerD.I(objO);
                        } else {
                            objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                                }
                            };
                            composerD.I(objO);
                        }
                        xVarD = d.e.d(hVar9, (Function1) objO, composerD, 0);
                        Unit unit9 = Unit.INSTANCE;
                        zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
                        objO2 = composerD.O();
                        if (zR2) {
                            n3Var = n3VarA;
                            if (objO2 == Composer.a.a()) {
                            }
                            q5.j.i(unit9, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                            zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                            objO3 = composerD.O();
                            if (zR3) {
                                objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                                composerD.I(objO3);
                            } else {
                                objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                                composerD.I(objO3);
                            }
                            k1.q0.g(unit9, (Function2) objO3, composerD, 6);
                            if (ScannerCameraComposable$lambda$4(n3Var)) {
                                composerD.v(887792924);
                                if (function14 == null) {
                                    composerD.v(1751776869);
                                } else {
                                    composerD.v(887792924);
                                    function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                                }
                                composerD.t();
                            } else {
                                composerD.v(1747422734);
                            }
                            composerD.t();
                            if (str6 == null) {
                                str8 = C4Constants.LogDomain.DEFAULT;
                            } else {
                                str8 = str6;
                            }
                            ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$18 = ScannerCameraComposable$lambda$2(n3VarA10);
                            if (str7 == null) {
                                strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                            } else {
                                strLocalize = str7;
                            }
                            boolean zScannerCameraComposable$lambda$19 = ScannerCameraComposable$lambda$3(n3VarB9);
                            zR4 = composerD.R(scannerCameraViewModel);
                            objO4 = composerD.O();
                            if (zR4) {
                                objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                    public final Object invoke() {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                    }
                                };
                                composerD.I(objO4);
                            } else {
                                objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                    public final Object invoke() {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            Function0 function11117 = (Function0) objO4;
                            boolean zR111 = composerD.R(scannerCameraViewModel);
                            String str115 = str8;
                            if ((i3 & 7168) == 2048) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            z3 = zR111 | z2;
                            objO5 = composerD.O();
                            if (z3) {
                                objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                    }
                                };
                                composerD.I(objO5);
                            } else {
                                objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                    }
                                };
                                composerD.I(objO5);
                            }
                            Function2<? super Composer, ? super Integer, Unit> function11118 = function14;
                            composer2 = composerD;
                            ScannerCameraContent(null, str115, scannerCameraStateScannerCameraComposable$lambda$18, zScannerCameraComposable$lambda$19, strLocalize, function13, function11, function11117, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            str4 = str6;
                            function10 = function12;
                            str5 = str7;
                            function7 = function13;
                            function8 = function11;
                            function9 = function11118;
                        } else {
                            n3Var = n3VarA;
                        }
                        objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                            }
                        };
                        composerD.I(objO2);
                        q5.j.i(unit9, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                        zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                        objO3 = composerD.O();
                        if (zR3) {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        }
                        k1.q0.g(unit9, (Function2) objO3, composerD, 6);
                        if (ScannerCameraComposable$lambda$4(n3Var)) {
                            composerD.v(887792924);
                            if (function14 == null) {
                                composerD.v(1751776869);
                            } else {
                                composerD.v(887792924);
                                function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                            }
                            composerD.t();
                        } else {
                            composerD.v(1747422734);
                        }
                        composerD.t();
                        if (str6 == null) {
                            str8 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str8 = str6;
                        }
                        ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$19 = ScannerCameraComposable$lambda$2(n3VarA10);
                        if (str7 == null) {
                            strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                        } else {
                            strLocalize = str7;
                        }
                        boolean zScannerCameraComposable$lambda$110 = ScannerCameraComposable$lambda$3(n3VarB9);
                        zR4 = composerD.R(scannerCameraViewModel);
                        objO4 = composerD.O();
                        if (zR4) {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        }
                        Function0 function11119 = (Function0) objO4;
                        boolean zR112 = composerD.R(scannerCameraViewModel);
                        String str116 = str8;
                        if ((i3 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = zR112 | z2;
                        objO5 = composerD.O();
                        if (z3) {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        Function2<? super Composer, ? super Integer, Unit> function111110 = function14;
                        composer2 = composerD;
                        ScannerCameraContent(null, str116, scannerCameraStateScannerCameraComposable$lambda$19, zScannerCameraComposable$lambda$110, strLocalize, function13, function11, function11119, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str4 = str6;
                        function10 = function12;
                        str5 = str7;
                        function7 = function13;
                        function8 = function11;
                        function9 = function111110;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        str4 = str;
                        function7 = function2;
                        function8 = function4;
                        function9 = function6;
                        function10 = function5;
                        str5 = str3;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                            public final Object invoke(Object obj, Object obj2) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 196608;
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                    function6 = function3;
                } else {
                    function6 = function3;
                    if ((i & 1572864) == 0) {
                        if (composerD.R(function6)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i12 != 0) {
                        str6 = null;
                    } else {
                        str6 = str;
                    }
                    if (i13 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.a.a()) {
                            objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO7);
                        }
                        function11 = (Function0) objO7;
                    } else {
                        function11 = function4;
                    }
                    if (i4 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.a.a()) {
                            objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                                }
                            };
                            composerD.I(objO6);
                        }
                        function12 = (Function1) objO6;
                    } else {
                        function12 = function5;
                    }
                    if (i6 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i8 != 0) {
                        function13 = null;
                    } else {
                        function13 = function2;
                    }
                    if (i10 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
                    }
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    n3 n3VarA11 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
                    n3 n3VarB10 = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
                    n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
                    h.h hVar10 = new h.h();
                    zR = composerD.R(scannerCameraViewModel);
                    objO = composerD.O();
                    if (zR) {
                        objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerD.I(objO);
                    }
                    xVarD = d.e.d(hVar10, (Function1) objO, composerD, 0);
                    Unit unit10 = Unit.INSTANCE;
                    zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
                    objO2 = composerD.O();
                    if (zR2) {
                        n3Var = n3VarA;
                        if (objO2 == Composer.a.a()) {
                        }
                        q5.j.i(unit10, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                        zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                        objO3 = composerD.O();
                        if (zR3) {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        }
                        k1.q0.g(unit10, (Function2) objO3, composerD, 6);
                        if (ScannerCameraComposable$lambda$4(n3Var)) {
                            composerD.v(887792924);
                            if (function14 == null) {
                                composerD.v(1751776869);
                            } else {
                                composerD.v(887792924);
                                function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                            }
                            composerD.t();
                        } else {
                            composerD.v(1747422734);
                        }
                        composerD.t();
                        if (str6 == null) {
                            str8 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str8 = str6;
                        }
                        ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$110 = ScannerCameraComposable$lambda$2(n3VarA11);
                        if (str7 == null) {
                            strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                        } else {
                            strLocalize = str7;
                        }
                        boolean zScannerCameraComposable$lambda$111 = ScannerCameraComposable$lambda$3(n3VarB10);
                        zR4 = composerD.R(scannerCameraViewModel);
                        objO4 = composerD.O();
                        if (zR4) {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        }
                        Function0 function111111 = (Function0) objO4;
                        boolean zR113 = composerD.R(scannerCameraViewModel);
                        String str117 = str8;
                        if ((i3 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = zR113 | z2;
                        objO5 = composerD.O();
                        if (z3) {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        Function2<? super Composer, ? super Integer, Unit> function111112 = function14;
                        composer2 = composerD;
                        ScannerCameraContent(null, str117, scannerCameraStateScannerCameraComposable$lambda$110, zScannerCameraComposable$lambda$111, strLocalize, function13, function11, function111111, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str4 = str6;
                        function10 = function12;
                        str5 = str7;
                        function7 = function13;
                        function8 = function11;
                        function9 = function111112;
                    } else {
                        n3Var = n3VarA;
                    }
                    objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                        }
                    };
                    composerD.I(objO2);
                    q5.j.i(unit10, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                    zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                    objO3 = composerD.O();
                    if (zR3) {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    }
                    k1.q0.g(unit10, (Function2) objO3, composerD, 6);
                    if (ScannerCameraComposable$lambda$4(n3Var)) {
                        composerD.v(887792924);
                        if (function14 == null) {
                            composerD.v(1751776869);
                        } else {
                            composerD.v(887792924);
                            function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                        }
                        composerD.t();
                    } else {
                        composerD.v(1747422734);
                    }
                    composerD.t();
                    if (str6 == null) {
                        str8 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str8 = str6;
                    }
                    ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$111 = ScannerCameraComposable$lambda$2(n3VarA11);
                    if (str7 == null) {
                        strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                    } else {
                        strLocalize = str7;
                    }
                    boolean zScannerCameraComposable$lambda$112 = ScannerCameraComposable$lambda$3(n3VarB10);
                    zR4 = composerD.R(scannerCameraViewModel);
                    objO4 = composerD.O();
                    if (zR4) {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function0 function111113 = (Function0) objO4;
                    boolean zR114 = composerD.R(scannerCameraViewModel);
                    String str118 = str8;
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zR114 | z2;
                    objO5 = composerD.O();
                    if (z3) {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Function2<? super Composer, ? super Integer, Unit> function111114 = function14;
                    composer2 = composerD;
                    ScannerCameraContent(null, str118, scannerCameraStateScannerCameraComposable$lambda$111, zScannerCameraComposable$lambda$112, strLocalize, function13, function11, function111113, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str4 = str6;
                    function10 = function12;
                    str5 = str7;
                    function7 = function13;
                    function8 = function11;
                    function9 = function111114;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    str4 = str;
                    function7 = function2;
                    function8 = function4;
                    function9 = function6;
                    function10 = function5;
                    str5 = str3;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                        public final Object invoke(Object obj, Object obj2) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            str3 = str2;
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    if (composerD.R(function2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                    function6 = function3;
                } else {
                    function6 = function3;
                    if ((i & 1572864) == 0) {
                        if (composerD.R(function6)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i12 != 0) {
                        str6 = null;
                    } else {
                        str6 = str;
                    }
                    if (i13 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.a.a()) {
                            objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO7);
                        }
                        function11 = (Function0) objO7;
                    } else {
                        function11 = function4;
                    }
                    if (i4 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.a.a()) {
                            objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                                }
                            };
                            composerD.I(objO6);
                        }
                        function12 = (Function1) objO6;
                    } else {
                        function12 = function5;
                    }
                    if (i6 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i8 != 0) {
                        function13 = null;
                    } else {
                        function13 = function2;
                    }
                    if (i10 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
                    }
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    n3 n3VarA12 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
                    n3 n3VarB11 = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
                    n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
                    h.h hVar11 = new h.h();
                    zR = composerD.R(scannerCameraViewModel);
                    objO = composerD.O();
                    if (zR) {
                        objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerD.I(objO);
                    }
                    xVarD = d.e.d(hVar11, (Function1) objO, composerD, 0);
                    Unit unit11 = Unit.INSTANCE;
                    zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
                    objO2 = composerD.O();
                    if (zR2) {
                        n3Var = n3VarA;
                        if (objO2 == Composer.a.a()) {
                        }
                        q5.j.i(unit11, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                        zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                        objO3 = composerD.O();
                        if (zR3) {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        }
                        k1.q0.g(unit11, (Function2) objO3, composerD, 6);
                        if (ScannerCameraComposable$lambda$4(n3Var)) {
                            composerD.v(887792924);
                            if (function14 == null) {
                                composerD.v(1751776869);
                            } else {
                                composerD.v(887792924);
                                function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                            }
                            composerD.t();
                        } else {
                            composerD.v(1747422734);
                        }
                        composerD.t();
                        if (str6 == null) {
                            str8 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str8 = str6;
                        }
                        ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$112 = ScannerCameraComposable$lambda$2(n3VarA12);
                        if (str7 == null) {
                            strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                        } else {
                            strLocalize = str7;
                        }
                        boolean zScannerCameraComposable$lambda$113 = ScannerCameraComposable$lambda$3(n3VarB11);
                        zR4 = composerD.R(scannerCameraViewModel);
                        objO4 = composerD.O();
                        if (zR4) {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        }
                        Function0 function111115 = (Function0) objO4;
                        boolean zR115 = composerD.R(scannerCameraViewModel);
                        String str119 = str8;
                        if ((i3 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = zR115 | z2;
                        objO5 = composerD.O();
                        if (z3) {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        Function2<? super Composer, ? super Integer, Unit> function111116 = function14;
                        composer2 = composerD;
                        ScannerCameraContent(null, str119, scannerCameraStateScannerCameraComposable$lambda$112, zScannerCameraComposable$lambda$113, strLocalize, function13, function11, function111115, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str4 = str6;
                        function10 = function12;
                        str5 = str7;
                        function7 = function13;
                        function8 = function11;
                        function9 = function111116;
                    } else {
                        n3Var = n3VarA;
                    }
                    objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                        }
                    };
                    composerD.I(objO2);
                    q5.j.i(unit11, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                    zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                    objO3 = composerD.O();
                    if (zR3) {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    }
                    k1.q0.g(unit11, (Function2) objO3, composerD, 6);
                    if (ScannerCameraComposable$lambda$4(n3Var)) {
                        composerD.v(887792924);
                        if (function14 == null) {
                            composerD.v(1751776869);
                        } else {
                            composerD.v(887792924);
                            function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                        }
                        composerD.t();
                    } else {
                        composerD.v(1747422734);
                    }
                    composerD.t();
                    if (str6 == null) {
                        str8 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str8 = str6;
                    }
                    ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$113 = ScannerCameraComposable$lambda$2(n3VarA12);
                    if (str7 == null) {
                        strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                    } else {
                        strLocalize = str7;
                    }
                    boolean zScannerCameraComposable$lambda$114 = ScannerCameraComposable$lambda$3(n3VarB11);
                    zR4 = composerD.R(scannerCameraViewModel);
                    objO4 = composerD.O();
                    if (zR4) {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function0 function111117 = (Function0) objO4;
                    boolean zR116 = composerD.R(scannerCameraViewModel);
                    String str1110 = str8;
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zR116 | z2;
                    objO5 = composerD.O();
                    if (z3) {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Function2<? super Composer, ? super Integer, Unit> function111118 = function14;
                    composer2 = composerD;
                    ScannerCameraContent(null, str1110, scannerCameraStateScannerCameraComposable$lambda$113, zScannerCameraComposable$lambda$114, strLocalize, function13, function11, function111117, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str4 = str6;
                    function10 = function12;
                    str5 = str7;
                    function7 = function13;
                    function8 = function11;
                    function9 = function111118;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    str4 = str;
                    function7 = function2;
                    function8 = function4;
                    function9 = function6;
                    function10 = function5;
                    str5 = str3;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                        public final Object invoke(Object obj, Object obj2) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
                function6 = function3;
            } else {
                function6 = function3;
                if ((i & 1572864) == 0) {
                    if (composerD.R(function6)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i12 != 0) {
                    str6 = null;
                } else {
                    str6 = str;
                }
                if (i13 != 0) {
                    objO7 = composerD.O();
                    if (objO7 == Composer.a.a()) {
                        objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO7);
                    }
                    function11 = (Function0) objO7;
                } else {
                    function11 = function4;
                }
                if (i4 != 0) {
                    objO6 = composerD.O();
                    if (objO6 == Composer.a.a()) {
                        objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                            }
                        };
                        composerD.I(objO6);
                    }
                    function12 = (Function1) objO6;
                } else {
                    function12 = function5;
                }
                if (i6 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i8 != 0) {
                    function13 = null;
                } else {
                    function13 = function2;
                }
                if (i10 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
                }
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                n3 n3VarA13 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarB12 = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
                n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
                h.h hVar12 = new h.h();
                zR = composerD.R(scannerCameraViewModel);
                objO = composerD.O();
                if (zR) {
                    objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerD.I(objO);
                }
                xVarD = d.e.d(hVar12, (Function1) objO, composerD, 0);
                Unit unit12 = Unit.INSTANCE;
                zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
                objO2 = composerD.O();
                if (zR2) {
                    n3Var = n3VarA;
                    if (objO2 == Composer.a.a()) {
                    }
                    q5.j.i(unit12, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                    zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                    objO3 = composerD.O();
                    if (zR3) {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    }
                    k1.q0.g(unit12, (Function2) objO3, composerD, 6);
                    if (ScannerCameraComposable$lambda$4(n3Var)) {
                        composerD.v(887792924);
                        if (function14 == null) {
                            composerD.v(1751776869);
                        } else {
                            composerD.v(887792924);
                            function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                        }
                        composerD.t();
                    } else {
                        composerD.v(1747422734);
                    }
                    composerD.t();
                    if (str6 == null) {
                        str8 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str8 = str6;
                    }
                    ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$114 = ScannerCameraComposable$lambda$2(n3VarA13);
                    if (str7 == null) {
                        strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                    } else {
                        strLocalize = str7;
                    }
                    boolean zScannerCameraComposable$lambda$115 = ScannerCameraComposable$lambda$3(n3VarB12);
                    zR4 = composerD.R(scannerCameraViewModel);
                    objO4 = composerD.O();
                    if (zR4) {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function0 function111119 = (Function0) objO4;
                    boolean zR117 = composerD.R(scannerCameraViewModel);
                    String str1111 = str8;
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zR117 | z2;
                    objO5 = composerD.O();
                    if (z3) {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Function2<? super Composer, ? super Integer, Unit> function1111110 = function14;
                    composer2 = composerD;
                    ScannerCameraContent(null, str1111, scannerCameraStateScannerCameraComposable$lambda$114, zScannerCameraComposable$lambda$115, strLocalize, function13, function11, function111119, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str4 = str6;
                    function10 = function12;
                    str5 = str7;
                    function7 = function13;
                    function8 = function11;
                    function9 = function1111110;
                } else {
                    n3Var = n3VarA;
                }
                objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                    public final Object invoke(Object obj) {
                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                    }
                };
                composerD.I(objO2);
                q5.j.i(unit12, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                objO3 = composerD.O();
                if (zR3) {
                    objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                    composerD.I(objO3);
                } else {
                    objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                    composerD.I(objO3);
                }
                k1.q0.g(unit12, (Function2) objO3, composerD, 6);
                if (ScannerCameraComposable$lambda$4(n3Var)) {
                    composerD.v(887792924);
                    if (function14 == null) {
                        composerD.v(1751776869);
                    } else {
                        composerD.v(887792924);
                        function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                    }
                    composerD.t();
                } else {
                    composerD.v(1747422734);
                }
                composerD.t();
                if (str6 == null) {
                    str8 = C4Constants.LogDomain.DEFAULT;
                } else {
                    str8 = str6;
                }
                ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$115 = ScannerCameraComposable$lambda$2(n3VarA13);
                if (str7 == null) {
                    strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                } else {
                    strLocalize = str7;
                }
                boolean zScannerCameraComposable$lambda$116 = ScannerCameraComposable$lambda$3(n3VarB12);
                zR4 = composerD.R(scannerCameraViewModel);
                objO4 = composerD.O();
                if (zR4) {
                    objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                        public final Object invoke() {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                        public final Object invoke() {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO4);
                }
                Function0 function1111111 = (Function0) objO4;
                boolean zR118 = composerD.R(scannerCameraViewModel);
                String str1112 = str8;
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zR118 | z2;
                objO5 = composerD.O();
                if (z3) {
                    objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                        }
                    };
                    composerD.I(objO5);
                } else {
                    objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                Function2<? super Composer, ? super Integer, Unit> function1111112 = function14;
                composer2 = composerD;
                ScannerCameraContent(null, str1112, scannerCameraStateScannerCameraComposable$lambda$115, zScannerCameraComposable$lambda$116, strLocalize, function13, function11, function1111111, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str4 = str6;
                function10 = function12;
                str5 = str7;
                function7 = function13;
                function8 = function11;
                function9 = function1111112;
            } else {
                composer2 = composerD;
                composer2.r();
                str4 = str;
                function7 = function2;
                function8 = function4;
                function9 = function6;
                function10 = function5;
                str5 = str3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                    public final Object invoke(Object obj, Object obj2) {
                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function5 = function1;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                str3 = str2;
                if (composerD.changed(str3)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                if ((196608 & i) == 0) {
                    if (composerD.R(function2)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i3 |= i9;
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                    function6 = function3;
                } else {
                    function6 = function3;
                    if ((i & 1572864) == 0) {
                        if (composerD.R(function6)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                }
                if ((i3 & 599187) != 599186) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i12 != 0) {
                        str6 = null;
                    } else {
                        str6 = str;
                    }
                    if (i13 != 0) {
                        objO7 = composerD.O();
                        if (objO7 == Composer.a.a()) {
                            objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO7);
                        }
                        function11 = (Function0) objO7;
                    } else {
                        function11 = function4;
                    }
                    if (i4 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.a.a()) {
                            objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                                }
                            };
                            composerD.I(objO6);
                        }
                        function12 = (Function1) objO6;
                    } else {
                        function12 = function5;
                    }
                    if (i6 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i8 != 0) {
                        function13 = null;
                    } else {
                        function13 = function2;
                    }
                    if (i10 != 0) {
                        function14 = null;
                    } else {
                        function14 = function6;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
                    }
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    n3 n3VarA14 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
                    n3 n3VarB13 = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
                    n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
                    h.h hVar13 = new h.h();
                    zR = composerD.R(scannerCameraViewModel);
                    objO = composerD.O();
                    if (zR) {
                        objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerD.I(objO);
                    } else {
                        objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerD.I(objO);
                    }
                    xVarD = d.e.d(hVar13, (Function1) objO, composerD, 0);
                    Unit unit13 = Unit.INSTANCE;
                    zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
                    objO2 = composerD.O();
                    if (zR2) {
                        n3Var = n3VarA;
                        if (objO2 == Composer.a.a()) {
                        }
                        q5.j.i(unit13, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                        zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                        objO3 = composerD.O();
                        if (zR3) {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        } else {
                            objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                            composerD.I(objO3);
                        }
                        k1.q0.g(unit13, (Function2) objO3, composerD, 6);
                        if (ScannerCameraComposable$lambda$4(n3Var)) {
                            composerD.v(887792924);
                            if (function14 == null) {
                                composerD.v(1751776869);
                            } else {
                                composerD.v(887792924);
                                function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                            }
                            composerD.t();
                        } else {
                            composerD.v(1747422734);
                        }
                        composerD.t();
                        if (str6 == null) {
                            str8 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            str8 = str6;
                        }
                        ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$116 = ScannerCameraComposable$lambda$2(n3VarA14);
                        if (str7 == null) {
                            strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                        } else {
                            strLocalize = str7;
                        }
                        boolean zScannerCameraComposable$lambda$117 = ScannerCameraComposable$lambda$3(n3VarB13);
                        zR4 = composerD.R(scannerCameraViewModel);
                        objO4 = composerD.O();
                        if (zR4) {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                                public final Object invoke() {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                                }
                            };
                            composerD.I(objO4);
                        }
                        Function0 function1111113 = (Function0) objO4;
                        boolean zR119 = composerD.R(scannerCameraViewModel);
                        String str1113 = str8;
                        if ((i3 & 7168) == 2048) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        z3 = zR119 | z2;
                        objO5 = composerD.O();
                        if (z3) {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        } else {
                            objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        Function2<? super Composer, ? super Integer, Unit> function1111114 = function14;
                        composer2 = composerD;
                        ScannerCameraContent(null, str1113, scannerCameraStateScannerCameraComposable$lambda$116, zScannerCameraComposable$lambda$117, strLocalize, function13, function11, function1111113, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        str4 = str6;
                        function10 = function12;
                        str5 = str7;
                        function7 = function13;
                        function8 = function11;
                        function9 = function1111114;
                    } else {
                        n3Var = n3VarA;
                    }
                    objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                        }
                    };
                    composerD.I(objO2);
                    q5.j.i(unit13, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                    zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                    objO3 = composerD.O();
                    if (zR3) {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    }
                    k1.q0.g(unit13, (Function2) objO3, composerD, 6);
                    if (ScannerCameraComposable$lambda$4(n3Var)) {
                        composerD.v(887792924);
                        if (function14 == null) {
                            composerD.v(1751776869);
                        } else {
                            composerD.v(887792924);
                            function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                        }
                        composerD.t();
                    } else {
                        composerD.v(1747422734);
                    }
                    composerD.t();
                    if (str6 == null) {
                        str8 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str8 = str6;
                    }
                    ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$117 = ScannerCameraComposable$lambda$2(n3VarA14);
                    if (str7 == null) {
                        strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                    } else {
                        strLocalize = str7;
                    }
                    boolean zScannerCameraComposable$lambda$118 = ScannerCameraComposable$lambda$3(n3VarB13);
                    zR4 = composerD.R(scannerCameraViewModel);
                    objO4 = composerD.O();
                    if (zR4) {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function0 function1111115 = (Function0) objO4;
                    boolean zR1110 = composerD.R(scannerCameraViewModel);
                    String str1114 = str8;
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zR1110 | z2;
                    objO5 = composerD.O();
                    if (z3) {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Function2<? super Composer, ? super Integer, Unit> function1111116 = function14;
                    composer2 = composerD;
                    ScannerCameraContent(null, str1114, scannerCameraStateScannerCameraComposable$lambda$117, zScannerCameraComposable$lambda$118, strLocalize, function13, function11, function1111115, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str4 = str6;
                    function10 = function12;
                    str5 = str7;
                    function7 = function13;
                    function8 = function11;
                    function9 = function1111116;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    str4 = str;
                    function7 = function2;
                    function8 = function4;
                    function9 = function6;
                    function10 = function5;
                    str5 = str3;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                        public final Object invoke(Object obj, Object obj2) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 196608;
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
                function6 = function3;
            } else {
                function6 = function3;
                if ((i & 1572864) == 0) {
                    if (composerD.R(function6)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i12 != 0) {
                    str6 = null;
                } else {
                    str6 = str;
                }
                if (i13 != 0) {
                    objO7 = composerD.O();
                    if (objO7 == Composer.a.a()) {
                        objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO7);
                    }
                    function11 = (Function0) objO7;
                } else {
                    function11 = function4;
                }
                if (i4 != 0) {
                    objO6 = composerD.O();
                    if (objO6 == Composer.a.a()) {
                        objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                            }
                        };
                        composerD.I(objO6);
                    }
                    function12 = (Function1) objO6;
                } else {
                    function12 = function5;
                }
                if (i6 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i8 != 0) {
                    function13 = null;
                } else {
                    function13 = function2;
                }
                if (i10 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
                }
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                n3 n3VarA15 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarB14 = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
                n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
                h.h hVar14 = new h.h();
                zR = composerD.R(scannerCameraViewModel);
                objO = composerD.O();
                if (zR) {
                    objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerD.I(objO);
                }
                xVarD = d.e.d(hVar14, (Function1) objO, composerD, 0);
                Unit unit14 = Unit.INSTANCE;
                zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
                objO2 = composerD.O();
                if (zR2) {
                    n3Var = n3VarA;
                    if (objO2 == Composer.a.a()) {
                    }
                    q5.j.i(unit14, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                    zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                    objO3 = composerD.O();
                    if (zR3) {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    }
                    k1.q0.g(unit14, (Function2) objO3, composerD, 6);
                    if (ScannerCameraComposable$lambda$4(n3Var)) {
                        composerD.v(887792924);
                        if (function14 == null) {
                            composerD.v(1751776869);
                        } else {
                            composerD.v(887792924);
                            function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                        }
                        composerD.t();
                    } else {
                        composerD.v(1747422734);
                    }
                    composerD.t();
                    if (str6 == null) {
                        str8 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str8 = str6;
                    }
                    ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$118 = ScannerCameraComposable$lambda$2(n3VarA15);
                    if (str7 == null) {
                        strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                    } else {
                        strLocalize = str7;
                    }
                    boolean zScannerCameraComposable$lambda$119 = ScannerCameraComposable$lambda$3(n3VarB14);
                    zR4 = composerD.R(scannerCameraViewModel);
                    objO4 = composerD.O();
                    if (zR4) {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function0 function1111117 = (Function0) objO4;
                    boolean zR1111 = composerD.R(scannerCameraViewModel);
                    String str1115 = str8;
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zR1111 | z2;
                    objO5 = composerD.O();
                    if (z3) {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Function2<? super Composer, ? super Integer, Unit> function1111118 = function14;
                    composer2 = composerD;
                    ScannerCameraContent(null, str1115, scannerCameraStateScannerCameraComposable$lambda$118, zScannerCameraComposable$lambda$119, strLocalize, function13, function11, function1111117, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str4 = str6;
                    function10 = function12;
                    str5 = str7;
                    function7 = function13;
                    function8 = function11;
                    function9 = function1111118;
                } else {
                    n3Var = n3VarA;
                }
                objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                    public final Object invoke(Object obj) {
                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                    }
                };
                composerD.I(objO2);
                q5.j.i(unit14, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                objO3 = composerD.O();
                if (zR3) {
                    objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                    composerD.I(objO3);
                } else {
                    objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                    composerD.I(objO3);
                }
                k1.q0.g(unit14, (Function2) objO3, composerD, 6);
                if (ScannerCameraComposable$lambda$4(n3Var)) {
                    composerD.v(887792924);
                    if (function14 == null) {
                        composerD.v(1751776869);
                    } else {
                        composerD.v(887792924);
                        function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                    }
                    composerD.t();
                } else {
                    composerD.v(1747422734);
                }
                composerD.t();
                if (str6 == null) {
                    str8 = C4Constants.LogDomain.DEFAULT;
                } else {
                    str8 = str6;
                }
                ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$119 = ScannerCameraComposable$lambda$2(n3VarA15);
                if (str7 == null) {
                    strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                } else {
                    strLocalize = str7;
                }
                boolean zScannerCameraComposable$lambda$1110 = ScannerCameraComposable$lambda$3(n3VarB14);
                zR4 = composerD.R(scannerCameraViewModel);
                objO4 = composerD.O();
                if (zR4) {
                    objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                        public final Object invoke() {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                        public final Object invoke() {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO4);
                }
                Function0 function1111119 = (Function0) objO4;
                boolean zR1112 = composerD.R(scannerCameraViewModel);
                String str1116 = str8;
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zR1112 | z2;
                objO5 = composerD.O();
                if (z3) {
                    objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                        }
                    };
                    composerD.I(objO5);
                } else {
                    objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                Function2<? super Composer, ? super Integer, Unit> function11111110 = function14;
                composer2 = composerD;
                ScannerCameraContent(null, str1116, scannerCameraStateScannerCameraComposable$lambda$119, zScannerCameraComposable$lambda$1110, strLocalize, function13, function11, function1111119, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str4 = str6;
                function10 = function12;
                str5 = str7;
                function7 = function13;
                function8 = function11;
                function9 = function11111110;
            } else {
                composer2 = composerD;
                composer2.r();
                str4 = str;
                function7 = function2;
                function8 = function4;
                function9 = function6;
                function10 = function5;
                str5 = str3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                    public final Object invoke(Object obj, Object obj2) {
                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        str3 = str2;
        i8 = i2 & 32;
        if (i8 != 0) {
            if ((196608 & i) == 0) {
                if (composerD.R(function2)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i3 |= i9;
            }
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
                function6 = function3;
            } else {
                function6 = function3;
                if ((i & 1572864) == 0) {
                    if (composerD.R(function6)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
            }
            if ((i3 & 599187) != 599186) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i12 != 0) {
                    str6 = null;
                } else {
                    str6 = str;
                }
                if (i13 != 0) {
                    objO7 = composerD.O();
                    if (objO7 == Composer.a.a()) {
                        objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO7);
                    }
                    function11 = (Function0) objO7;
                } else {
                    function11 = function4;
                }
                if (i4 != 0) {
                    objO6 = composerD.O();
                    if (objO6 == Composer.a.a()) {
                        objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                            }
                        };
                        composerD.I(objO6);
                    }
                    function12 = (Function1) objO6;
                } else {
                    function12 = function5;
                }
                if (i6 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i8 != 0) {
                    function13 = null;
                } else {
                    function13 = function2;
                }
                if (i10 != 0) {
                    function14 = null;
                } else {
                    function14 = function6;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
                }
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                n3 n3VarA16 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
                n3 n3VarB15 = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
                n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
                h.h hVar15 = new h.h();
                zR = composerD.R(scannerCameraViewModel);
                objO = composerD.O();
                if (zR) {
                    objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerD.I(objO);
                }
                xVarD = d.e.d(hVar15, (Function1) objO, composerD, 0);
                Unit unit15 = Unit.INSTANCE;
                zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
                objO2 = composerD.O();
                if (zR2) {
                    n3Var = n3VarA;
                    if (objO2 == Composer.a.a()) {
                    }
                    q5.j.i(unit15, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                    zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                    objO3 = composerD.O();
                    if (zR3) {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    } else {
                        objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                        composerD.I(objO3);
                    }
                    k1.q0.g(unit15, (Function2) objO3, composerD, 6);
                    if (ScannerCameraComposable$lambda$4(n3Var)) {
                        composerD.v(887792924);
                        if (function14 == null) {
                            composerD.v(1751776869);
                        } else {
                            composerD.v(887792924);
                            function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                        }
                        composerD.t();
                    } else {
                        composerD.v(1747422734);
                    }
                    composerD.t();
                    if (str6 == null) {
                        str8 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str8 = str6;
                    }
                    ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$1110 = ScannerCameraComposable$lambda$2(n3VarA16);
                    if (str7 == null) {
                        strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                    } else {
                        strLocalize = str7;
                    }
                    boolean zScannerCameraComposable$lambda$1111 = ScannerCameraComposable$lambda$3(n3VarB15);
                    zR4 = composerD.R(scannerCameraViewModel);
                    objO4 = composerD.O();
                    if (zR4) {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                            public final Object invoke() {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                            }
                        };
                        composerD.I(objO4);
                    }
                    Function0 function11111111 = (Function0) objO4;
                    boolean zR1113 = composerD.R(scannerCameraViewModel);
                    String str1117 = str8;
                    if ((i3 & 7168) == 2048) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z3 = zR1113 | z2;
                    objO5 = composerD.O();
                    if (z3) {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Function2<? super Composer, ? super Integer, Unit> function11111112 = function14;
                    composer2 = composerD;
                    ScannerCameraContent(null, str1117, scannerCameraStateScannerCameraComposable$lambda$1110, zScannerCameraComposable$lambda$1111, strLocalize, function13, function11, function11111111, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    str4 = str6;
                    function10 = function12;
                    str5 = str7;
                    function7 = function13;
                    function8 = function11;
                    function9 = function11111112;
                } else {
                    n3Var = n3VarA;
                }
                objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                    public final Object invoke(Object obj) {
                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                    }
                };
                composerD.I(objO2);
                q5.j.i(unit15, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                objO3 = composerD.O();
                if (zR3) {
                    objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                    composerD.I(objO3);
                } else {
                    objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                    composerD.I(objO3);
                }
                k1.q0.g(unit15, (Function2) objO3, composerD, 6);
                if (ScannerCameraComposable$lambda$4(n3Var)) {
                    composerD.v(887792924);
                    if (function14 == null) {
                        composerD.v(1751776869);
                    } else {
                        composerD.v(887792924);
                        function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                    }
                    composerD.t();
                } else {
                    composerD.v(1747422734);
                }
                composerD.t();
                if (str6 == null) {
                    str8 = C4Constants.LogDomain.DEFAULT;
                } else {
                    str8 = str6;
                }
                ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$1111 = ScannerCameraComposable$lambda$2(n3VarA16);
                if (str7 == null) {
                    strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                } else {
                    strLocalize = str7;
                }
                boolean zScannerCameraComposable$lambda$1112 = ScannerCameraComposable$lambda$3(n3VarB15);
                zR4 = composerD.R(scannerCameraViewModel);
                objO4 = composerD.O();
                if (zR4) {
                    objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                        public final Object invoke() {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                        public final Object invoke() {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO4);
                }
                Function0 function11111113 = (Function0) objO4;
                boolean zR1114 = composerD.R(scannerCameraViewModel);
                String str1118 = str8;
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zR1114 | z2;
                objO5 = composerD.O();
                if (z3) {
                    objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                        }
                    };
                    composerD.I(objO5);
                } else {
                    objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                Function2<? super Composer, ? super Integer, Unit> function11111114 = function14;
                composer2 = composerD;
                ScannerCameraContent(null, str1118, scannerCameraStateScannerCameraComposable$lambda$1111, zScannerCameraComposable$lambda$1112, strLocalize, function13, function11, function11111113, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str4 = str6;
                function10 = function12;
                str5 = str7;
                function7 = function13;
                function8 = function11;
                function9 = function11111114;
            } else {
                composer2 = composerD;
                composer2.r();
                str4 = str;
                function7 = function2;
                function8 = function4;
                function9 = function6;
                function10 = function5;
                str5 = str3;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                    public final Object invoke(Object obj, Object obj2) {
                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 196608;
        i10 = i2 & 64;
        if (i10 != 0) {
            i3 |= 1572864;
            function6 = function3;
        } else {
            function6 = function3;
            if ((i & 1572864) == 0) {
                if (composerD.R(function6)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
        }
        if ((i3 & 599187) != 599186) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i12 != 0) {
                str6 = null;
            } else {
                str6 = str;
            }
            if (i13 != 0) {
                objO7 = composerD.O();
                if (objO7 == Composer.a.a()) {
                    objO7 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.x0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerD.I(objO7);
                }
                function11 = (Function0) objO7;
            } else {
                function11 = function4;
            }
            if (i4 != 0) {
                objO6 = composerD.O();
                if (objO6 == Composer.a.a()) {
                    objO6 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.y0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$1$0((List) obj);
                        }
                    };
                    composerD.I(objO6);
                }
                function12 = (Function1) objO6;
            } else {
                function12 = function5;
            }
            if (i6 != 0) {
                str7 = null;
            } else {
                str7 = str3;
            }
            if (i8 != 0) {
                function13 = null;
            } else {
                function13 = function2;
            }
            if (i10 != 0) {
                function14 = null;
            } else {
                function14 = function6;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1440028308, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraComposable (ScannerCameraComposable.kt:66)");
            }
            context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            n3 n3VarA17 = androidx.compose.runtime.d0.a(scannerCameraViewModel.getCameraState(), (CoroutineContext) null, composerD, 0, 1);
            n3 n3VarB16 = androidx.compose.runtime.d0.b(scannerCameraViewModel.getShowInvalidPrompt(), Boolean.FALSE, (CoroutineContext) null, composerD, 48, 2);
            n3VarA = androidx.compose.runtime.d0.a(scannerCameraViewModel.isShowManualInput(), (CoroutineContext) null, composerD, 0, 1);
            h.h hVar16 = new h.h();
            zR = composerD.R(scannerCameraViewModel);
            objO = composerD.O();
            if (zR) {
                objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                    public final Object invoke(Object obj) {
                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.z0
                    public final Object invoke(Object obj) {
                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$5$0(scannerCameraViewModel, ((Boolean) obj).booleanValue());
                    }
                };
                composerD.I(objO);
            }
            xVarD = d.e.d(hVar16, (Function1) objO, composerD, 0);
            Unit unit16 = Unit.INSTANCE;
            zR2 = composerD.R(context) | composerD.R(scannerCameraViewModel);
            objO2 = composerD.O();
            if (zR2) {
                n3Var = n3VarA;
                if (objO2 == Composer.a.a()) {
                }
                q5.j.i(unit16, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
                zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
                objO3 = composerD.O();
                if (zR3) {
                    objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                    composerD.I(objO3);
                } else {
                    objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                    composerD.I(objO3);
                }
                k1.q0.g(unit16, (Function2) objO3, composerD, 6);
                if (ScannerCameraComposable$lambda$4(n3Var)) {
                    composerD.v(887792924);
                    if (function14 == null) {
                        composerD.v(1751776869);
                    } else {
                        composerD.v(887792924);
                        function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                    }
                    composerD.t();
                } else {
                    composerD.v(1747422734);
                }
                composerD.t();
                if (str6 == null) {
                    str8 = C4Constants.LogDomain.DEFAULT;
                } else {
                    str8 = str6;
                }
                ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$1112 = ScannerCameraComposable$lambda$2(n3VarA17);
                if (str7 == null) {
                    strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
                } else {
                    strLocalize = str7;
                }
                boolean zScannerCameraComposable$lambda$1113 = ScannerCameraComposable$lambda$3(n3VarB16);
                zR4 = composerD.R(scannerCameraViewModel);
                objO4 = composerD.O();
                if (zR4) {
                    objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                        public final Object invoke() {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                        public final Object invoke() {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                        }
                    };
                    composerD.I(objO4);
                }
                Function0 function11111115 = (Function0) objO4;
                boolean zR1115 = composerD.R(scannerCameraViewModel);
                String str1119 = str8;
                if ((i3 & 7168) == 2048) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zR1115 | z2;
                objO5 = composerD.O();
                if (z3) {
                    objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                        }
                    };
                    composerD.I(objO5);
                } else {
                    objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                Function2<? super Composer, ? super Integer, Unit> function11111116 = function14;
                composer2 = composerD;
                ScannerCameraContent(null, str1119, scannerCameraStateScannerCameraComposable$lambda$1112, zScannerCameraComposable$lambda$1113, strLocalize, function13, function11, function11111115, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                str4 = str6;
                function10 = function12;
                str5 = str7;
                function7 = function13;
                function8 = function11;
                function9 = function11111116;
            } else {
                n3Var = n3VarA;
            }
            objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.b0
                public final Object invoke(Object obj) {
                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$6$0(context, scannerCameraViewModel, (q5.l) obj);
                }
            };
            composerD.I(objO2);
            q5.j.i(unit16, (androidx.lifecycle.e0) null, (Function1) objO2, composerD, 6, 2);
            zR3 = composerD.R(context) | composerD.R(scannerCameraViewModel) | composerD.R(xVarD);
            objO3 = composerD.O();
            if (zR3) {
                objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                composerD.I(objO3);
            } else {
                objO3 = new ScannerCameraComposableKt$ScannerCameraComposable$4$1(context, scannerCameraViewModel, xVarD, null);
                composerD.I(objO3);
            }
            k1.q0.g(unit16, (Function2) objO3, composerD, 6);
            if (ScannerCameraComposable$lambda$4(n3Var)) {
                composerD.v(887792924);
                if (function14 == null) {
                    composerD.v(1751776869);
                } else {
                    composerD.v(887792924);
                    function14.invoke(composerD, Integer.valueOf((i3 >> 18) & 14));
                }
                composerD.t();
            } else {
                composerD.v(1747422734);
            }
            composerD.t();
            if (str6 == null) {
                str8 = C4Constants.LogDomain.DEFAULT;
            } else {
                str8 = str6;
            }
            ScannerCameraState scannerCameraStateScannerCameraComposable$lambda$1113 = ScannerCameraComposable$lambda$2(n3VarA17);
            if (str7 == null) {
                strLocalize = ViewKt.localize(context, "scanner.btn.manual_input.text");
            } else {
                strLocalize = str7;
            }
            boolean zScannerCameraComposable$lambda$1114 = ScannerCameraComposable$lambda$3(n3VarB16);
            zR4 = composerD.R(scannerCameraViewModel);
            objO4 = composerD.O();
            if (zR4) {
                objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                    public final Object invoke() {
                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                    }
                };
                composerD.I(objO4);
            } else {
                objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.c0
                    public final Object invoke() {
                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$8$0(scannerCameraViewModel);
                    }
                };
                composerD.I(objO4);
            }
            Function0 function11111117 = (Function0) objO4;
            boolean zR1116 = composerD.R(scannerCameraViewModel);
            String str11110 = str8;
            if ((i3 & 7168) == 2048) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = zR1116 | z2;
            objO5 = composerD.O();
            if (z3) {
                objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                    public final Object invoke(Object obj) {
                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                    }
                };
                composerD.I(objO5);
            } else {
                objO5 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.d0
                    public final Object invoke(Object obj) {
                        return ScannerCameraComposableKt.ScannerCameraComposable$lambda$9$0(scannerCameraViewModel, function12, (String) obj);
                    }
                };
                composerD.I(objO5);
            }
            Function2<? super Composer, ? super Integer, Unit> function11111118 = function14;
            composer2 = composerD;
            ScannerCameraContent(null, str11110, scannerCameraStateScannerCameraComposable$lambda$1113, zScannerCameraComposable$lambda$1114, strLocalize, function13, function11, function11111117, (Function1) objO5, composer2, (458752 & i3) | ((i3 << 12) & 3670016), 1);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            str4 = str6;
            function10 = function12;
            str5 = str7;
            function7 = function13;
            function8 = function11;
            function9 = function11111118;
        } else {
            composer2 = composerD;
            composer2.r();
            str4 = str;
            function7 = function2;
            function8 = function4;
            function9 = function6;
            function10 = function5;
            str5 = str3;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.e0
                public final Object invoke(Object obj, Object obj2) {
                    return ScannerCameraComposableKt.ScannerCameraComposable$lambda$10(str4, scannerCameraViewModel, function8, function10, str5, function7, function9, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScannerCameraComposable$lambda$1$0(List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScannerCameraComposable$lambda$10(String str, ScannerCameraViewModel scannerCameraViewModel, Function0 function0, Function1 function1, String str2, Function0 function2, Function2 function3, int i, int i2, Composer composer, int i3) {
        ScannerCameraComposable(str, scannerCameraViewModel, function0, function1, str2, function2, function3, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final ScannerCameraState ScannerCameraComposable$lambda$2(n3<? extends ScannerCameraState> n3Var) {
        return (ScannerCameraState) n3Var.getValue();
    }

    private static final boolean ScannerCameraComposable$lambda$3(n3<Boolean> n3Var) {
        return ((Boolean) n3Var.getValue()).booleanValue();
    }

    private static final boolean ScannerCameraComposable$lambda$4(n3<Boolean> n3Var) {
        return ((Boolean) n3Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScannerCameraComposable$lambda$5$0(ScannerCameraViewModel scannerCameraViewModel, boolean z) {
        ScannerCameraComposable$tryLaunchCamera(scannerCameraViewModel, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q5.k ScannerCameraComposable$lambda$6$0(Context context, ScannerCameraViewModel scannerCameraViewModel, final q5.l lVar) {
        Intrinsics.checkNotNullParameter(lVar, "$this$LifecycleResumeEffect");
        ScannerCameraComposable$tryLaunchCamera(scannerCameraViewModel, androidx.core.content.a.checkSelfPermission(context, "android.permission.CAMERA") == 0);
        return new q5.k() { // from class: com.disney.hkdlcore.views.scanner.ScannerCameraComposableKt$ScannerCameraComposable$lambda$6$0$$inlined$onPauseOrDispose$1
            public void runPauseOrOnDisposeEffect() {
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScannerCameraComposable$lambda$8$0(ScannerCameraViewModel scannerCameraViewModel) {
        scannerCameraViewModel.setIsScanning(false);
        scannerCameraViewModel.toggleShowInvalidPrompt();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScannerCameraComposable$lambda$9$0(ScannerCameraViewModel scannerCameraViewModel, Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(scannerCameraViewModel.validateAndSendQrCodeResult(str));
        return Unit.INSTANCE;
    }

    private static final void ScannerCameraComposable$tryLaunchCamera(ScannerCameraViewModel scannerCameraViewModel, boolean z) {
        if (z) {
            scannerCameraViewModel.setCameraState(ScannerCameraState.ScannerCameraViewStart.INSTANCE);
        } else {
            scannerCameraViewModel.setCameraState(ScannerCameraState.ScannerCameraViewPermissionDeniedState.INSTANCE);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0125  */
    /* JADX WARN: Code duplicated, block: B:103:0x012e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0130  */
    /* JADX WARN: Code duplicated, block: B:107:0x0136  */
    /* JADX WARN: Code duplicated, block: B:108:0x0138  */
    /* JADX WARN: Code duplicated, block: B:110:0x013c  */
    /* JADX WARN: Code duplicated, block: B:111:0x013f  */
    /* JADX WARN: Code duplicated, block: B:113:0x0143  */
    /* JADX WARN: Code duplicated, block: B:114:0x0146  */
    /* JADX WARN: Code duplicated, block: B:116:0x014a  */
    /* JADX WARN: Code duplicated, block: B:117:0x014d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0151  */
    /* JADX WARN: Code duplicated, block: B:121:0x015d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0169  */
    /* JADX WARN: Code duplicated, block: B:126:0x0175  */
    /* JADX WARN: Code duplicated, block: B:128:0x0182  */
    /* JADX WARN: Code duplicated, block: B:130:0x0186  */
    /* JADX WARN: Code duplicated, block: B:132:0x0192  */
    /* JADX WARN: Code duplicated, block: B:134:0x019f  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:143:0x0238  */
    /* JADX WARN: Code duplicated, block: B:146:0x0244  */
    /* JADX WARN: Code duplicated, block: B:147:0x0248  */
    /* JADX WARN: Code duplicated, block: B:150:0x0269  */
    /* JADX WARN: Code duplicated, block: B:152:0x0277  */
    /* JADX WARN: Code duplicated, block: B:155:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:158:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:159:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:162:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:163:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:166:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:172:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:175:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:176:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:179:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:180:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:183:0x030b  */
    /* JADX WARN: Code duplicated, block: B:184:0x030e  */
    /* JADX WARN: Code duplicated, block: B:187:0x0318  */
    /* JADX WARN: Code duplicated, block: B:191:0x0322  */
    /* JADX WARN: Code duplicated, block: B:194:0x038a  */
    /* JADX WARN: Code duplicated, block: B:196:0x039c  */
    /* JADX WARN: Code duplicated, block: B:199:0x03af  */
    /* JADX WARN: Code duplicated, block: B:201:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:78:0x00db  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x0100  */
    /* JADX WARN: Code duplicated, block: B:92:0x0104  */
    /* JADX WARN: Code duplicated, block: B:94:0x010e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0111  */
    /* JADX WARN: Code duplicated, block: B:99:0x0123  */
    private static final void ScannerCameraContent(Modifier modifier, final String str, ScannerCameraState scannerCameraState, boolean z, String str2, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function1<? super String, Unit> function3, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z2;
        int i4;
        String str3;
        int i5;
        int i6;
        Function0<Unit> function4;
        int i7;
        int i8;
        Function0<Unit> function5;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z3;
        Composer composer2;
        final ScannerCameraState scannerCameraState2;
        final Function0<Unit> function6;
        final Function1<? super String, Unit> function7;
        final Function0<Unit> function8;
        final Function0<Unit> function9;
        final boolean z4;
        d3 d3VarF;
        ScannerCameraState scannerCameraState3;
        final boolean z5;
        final String str4;
        final Function0<Unit> function10;
        final Function0<Unit> function11;
        final Context context;
        Object objO;
        Composer.a aVar;
        final o1 o1Var;
        final androidx.lifecycle.e0 e0Var;
        final CameraAccessibility cameraAccessibility;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Object objO2;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objO3;
        final ScannerCameraState scannerCameraState4;
        Object objO4;
        Object objO5;
        Object objO6;
        Composer composerD = composer.D(-487227917);
        int i14 = i2 & 1;
        if (i14 != 0) {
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
        int i15 = i2 & 4;
        if (i15 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? composerD.changed(scannerCameraState) : composerD.R(scannerCameraState) ? 256 : 128;
        }
        int i16 = i2 & 8;
        if (i16 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= composerD.w(z2) ? 2048 : 1024;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    str3 = str2;
                    if (composerD.changed(str3)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    i3 |= 196608;
                    function4 = function0;
                } else {
                    function4 = function0;
                    if ((i & 196608) == 0) {
                        if (composerD.R(function4)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                }
                i8 = i2 & 64;
                if (i8 != 0) {
                    i3 |= 1572864;
                    function5 = function1;
                } else {
                    function5 = function1;
                    if ((i & 1572864) == 0) {
                        if (composerD.R(function5)) {
                            i9 = 1048576;
                        } else {
                            i9 = 524288;
                        }
                        i3 |= i9;
                    }
                }
                i10 = i2 & 128;
                if (i10 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerD.R(function2)) {
                        i11 = 8388608;
                    } else {
                        i11 = 4194304;
                    }
                    i3 |= i11;
                }
                i12 = i2 & 256;
                if (i12 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerD.R(function3)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i3 |= i13;
                    }
                    if ((i3 & 38347923) != 38347922) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (composerD.g(z3, i3 & 1)) {
                        if (i14 != 0) {
                            modifier2 = Modifier.a;
                        }
                        if (i15 != 0) {
                            scannerCameraState3 = null;
                        } else {
                            scannerCameraState3 = scannerCameraState;
                        }
                        if (i16 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        if (i4 != 0) {
                            str4 = null;
                        } else {
                            str4 = str3;
                        }
                        if (i6 != 0) {
                            function10 = null;
                        } else {
                            function10 = function4;
                        }
                        if (i8 != 0) {
                            objO6 = composerD.O();
                            if (objO6 == Composer.a.a()) {
                                objO6 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.a0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerD.I(objO6);
                            }
                            function5 = (Function0) objO6;
                        }
                        if (i10 != 0) {
                            objO5 = composerD.O();
                            if (objO5 == Composer.a.a()) {
                                objO5 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.l0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                composerD.I(objO5);
                            }
                            function11 = (Function0) objO5;
                        } else {
                            function11 = function2;
                        }
                        if (i12 != 0) {
                            objO4 = composerD.O();
                            if (objO4 == Composer.a.a()) {
                                objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.s0
                                    public final Object invoke(Object obj) {
                                        return ScannerCameraComposableKt.ScannerCameraContent$lambda$2$0((String) obj);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            function7 = (Function1) objO4;
                        } else {
                            function7 = function3;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-487227917, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraContent (ScannerCameraComposable.kt:141)");
                        }
                        context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                        objO = composerD.O();
                        aVar = Composer.a;
                        if (objO == aVar.a()) {
                            objO = androidx.compose.runtime.d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                            composerD.I(objO);
                        }
                        o1Var = (o1) objO;
                        e0Var = (androidx.lifecycle.e0) composerD.p(q5.p.c());
                        cameraAccessibility = new CameraAccessibility((String) null, AutomationID.SCANNER_TEXT_DESCRIPTION.getValue(), AutomationID.SCANNER_BTN_GO_TO_SETTING.getValue(), AutomationID.SCANNER_BTN_MANUAL_INPUT.getValue(), AutomationID.SCANNER_TEXT_SCANNING_INVALID.getValue(), AutomationID.SCANNER_CAMERA_SCANNING.getValue(), AutomationID.SCANNER_TEXT_SCANNING_DESCRIPTION.getValue(), 1, (DefaultConstructorMarker) null);
                        y1.e.a aVar2 = y1.e.a;
                        u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar2.o(), false);
                        iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                        k1.c0 c0VarI = composerD.i();
                        Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier2);
                        w2.g.a aVar3 = w2.g.y0;
                        Function0<Unit> function12 = function5;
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
                        Modifier modifier3 = modifier2;
                        q3.b(composerA, d0VarI, aVar3.e());
                        q3.b(composerA, c0VarI, aVar3.g());
                        function2B = aVar3.b();
                        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE, aVar3.f());
                        androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                        Modifier.a aVar4 = Modifier.a;
                        Modifier modifierF = g3.f(vVar.k(aVar4, aVar2.e()), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                        objO2 = composerD.O();
                        if (objO2 == aVar.a()) {
                            objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.t0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$0$0((Context) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        Function1 function13 = (Function1) objO2;
                        if ((i3 & 7168) == 2048) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        boolean zR = z6 | composerD.R(context);
                        if ((29360128 & i3) == 8388608) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        boolean z13 = z7 | zR;
                        if ((i3 & 896) != 256 || ((i3 & 512) != 0 && composerD.R(scannerCameraState3))) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        boolean zR2 = z13 | z8 | composerD.R(cameraAccessibility);
                        if ((57344 & i3) == 16384) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        boolean z14 = zR2 | z9;
                        if ((458752 & i3) == 131072) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        boolean zR3 = z14 | z10 | composerD.R(e0Var);
                        if ((234881024 & i3) == 67108864) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        z12 = zR3 | z11;
                        objO3 = composerD.O();
                        if (!z12 || objO3 == aVar.a()) {
                            scannerCameraState4 = scannerCameraState3;
                            objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0(z5, context, scannerCameraState4, cameraAccessibility, str4, function10, e0Var, function11, o1Var, function7, (CameraScanTicketView) obj);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            scannerCameraState4 = scannerCameraState3;
                        }
                        androidx.compose.ui.viewinterop.d.a(function13, modifierF, (Function1) objO3, composerD, 6, 0);
                        composer2 = composerD;
                        TitleBar(g3.h(g3.i(vVar.k(x3.g(aVar4, a4.f(s3.a, composer2, 6)), aVar2.m()), u3.h.h(45)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), str, function12, composerD, (i3 & 112) | ((i3 >> 12) & 896), 0);
                        composer2.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function8 = function12;
                        modifier2 = modifier3;
                        z4 = z5;
                        scannerCameraState2 = scannerCameraState4;
                        str3 = str4;
                        function9 = function10;
                        function6 = function11;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        scannerCameraState2 = scannerCameraState;
                        function6 = function2;
                        function7 = function3;
                        function8 = function5;
                        function9 = function4;
                        z4 = z2;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        final Modifier modifier4 = modifier2;
                        final String str5 = str3;
                        final Function1<? super String, Unit> function14 = function7;
                        d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.v0
                            public final Object invoke(Object obj, Object obj2) {
                                return ScannerCameraComposableKt.ScannerCameraContent$lambda$7(modifier4, str, scannerCameraState2, z4, str5, function9, function8, function6, function14, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 100663296;
                if ((i3 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerD.g(z3, i3 & 1)) {
                    if (i14 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i15 != 0) {
                        scannerCameraState3 = null;
                    } else {
                        scannerCameraState3 = scannerCameraState;
                    }
                    if (i16 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i6 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i8 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.a.a()) {
                            objO6 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.a0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO6);
                        }
                        function5 = (Function0) objO6;
                    }
                    if (i10 != 0) {
                        objO5 = composerD.O();
                        if (objO5 == Composer.a.a()) {
                            objO5 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.l0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO5);
                        }
                        function11 = (Function0) objO5;
                    } else {
                        function11 = function2;
                    }
                    if (i12 != 0) {
                        objO4 = composerD.O();
                        if (objO4 == Composer.a.a()) {
                            objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.s0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraContent$lambda$2$0((String) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        function7 = (Function1) objO4;
                    } else {
                        function7 = function3;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-487227917, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraContent (ScannerCameraComposable.kt:141)");
                    }
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = androidx.compose.runtime.d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    e0Var = (androidx.lifecycle.e0) composerD.p(q5.p.c());
                    cameraAccessibility = new CameraAccessibility((String) null, AutomationID.SCANNER_TEXT_DESCRIPTION.getValue(), AutomationID.SCANNER_BTN_GO_TO_SETTING.getValue(), AutomationID.SCANNER_BTN_MANUAL_INPUT.getValue(), AutomationID.SCANNER_TEXT_SCANNING_INVALID.getValue(), AutomationID.SCANNER_CAMERA_SCANNING.getValue(), AutomationID.SCANNER_TEXT_SCANNING_DESCRIPTION.getValue(), 1, (DefaultConstructorMarker) null);
                    y1.e.a aVar5 = y1.e.a;
                    u2.d0 d0VarI2 = androidx.compose.foundation.layout.p.i(aVar5.o(), false);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI2 = composerD.i();
                    Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifier2);
                    w2.g.a aVar6 = w2.g.y0;
                    Function0<Unit> function15 = function5;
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
                    Modifier modifier5 = modifier2;
                    q3.b(composerA, d0VarI2, aVar6.e());
                    q3.b(composerA, c0VarI2, aVar6.g());
                    function2B = aVar6.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE2, aVar6.f());
                    androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.a;
                    Modifier.a aVar7 = Modifier.a;
                    Modifier modifierF2 = g3.f(vVar2.k(aVar7, aVar5.e()), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.t0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$0$0((Context) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Function1 function16 = (Function1) objO2;
                    if ((i3 & 7168) == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean zR4 = z6 | composerD.R(context);
                    if ((29360128 & i3) == 8388608) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z15 = z7 | zR4;
                    if ((i3 & 896) != 256) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    boolean zR5 = z15 | z8 | composerD.R(cameraAccessibility);
                    if ((57344 & i3) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z16 = zR5 | z9;
                    if ((458752 & i3) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zR6 = z16 | z10 | composerD.R(e0Var);
                    if ((234881024 & i3) == 67108864) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zR6 | z11;
                    objO3 = composerD.O();
                    if (z12) {
                        scannerCameraState4 = scannerCameraState3;
                        objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0(z5, context, scannerCameraState4, cameraAccessibility, str4, function10, e0Var, function11, o1Var, function7, (CameraScanTicketView) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        scannerCameraState4 = scannerCameraState3;
                        objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0(z5, context, scannerCameraState4, cameraAccessibility, str4, function10, e0Var, function11, o1Var, function7, (CameraScanTicketView) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    androidx.compose.ui.viewinterop.d.a(function16, modifierF2, (Function1) objO3, composerD, 6, 0);
                    composer2 = composerD;
                    TitleBar(g3.h(g3.i(vVar2.k(x3.g(aVar7, a4.f(s3.a, composer2, 6)), aVar5.m()), u3.h.h(45)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), str, function15, composerD, (i3 & 112) | ((i3 >> 12) & 896), 0);
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function8 = function15;
                    modifier2 = modifier5;
                    z4 = z5;
                    scannerCameraState2 = scannerCameraState4;
                    str3 = str4;
                    function9 = function10;
                    function6 = function11;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    scannerCameraState2 = scannerCameraState;
                    function6 = function2;
                    function7 = function3;
                    function8 = function5;
                    function9 = function4;
                    z4 = z2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    final Modifier modifier6 = modifier2;
                    final String str6 = str3;
                    final Function1 function17 = function7;
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.v0
                        public final Object invoke(Object obj, Object obj2) {
                            return ScannerCameraComposableKt.ScannerCameraContent$lambda$7(modifier6, str, scannerCameraState2, z4, str6, function9, function8, function6, function17, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            str3 = str2;
            i6 = i2 & 32;
            if (i6 != 0) {
                i3 |= 196608;
                function4 = function0;
            } else {
                function4 = function0;
                if ((i & 196608) == 0) {
                    if (composerD.R(function4)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                function5 = function1;
            } else {
                function5 = function1;
                if ((i & 1572864) == 0) {
                    if (composerD.R(function5)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerD.R(function2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            i12 = i2 & 256;
            if (i12 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerD.R(function3)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i3 |= i13;
                }
                if ((i3 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerD.g(z3, i3 & 1)) {
                    if (i14 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i15 != 0) {
                        scannerCameraState3 = null;
                    } else {
                        scannerCameraState3 = scannerCameraState;
                    }
                    if (i16 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i6 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i8 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.a.a()) {
                            objO6 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.a0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO6);
                        }
                        function5 = (Function0) objO6;
                    }
                    if (i10 != 0) {
                        objO5 = composerD.O();
                        if (objO5 == Composer.a.a()) {
                            objO5 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.l0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO5);
                        }
                        function11 = (Function0) objO5;
                    } else {
                        function11 = function2;
                    }
                    if (i12 != 0) {
                        objO4 = composerD.O();
                        if (objO4 == Composer.a.a()) {
                            objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.s0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraContent$lambda$2$0((String) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        function7 = (Function1) objO4;
                    } else {
                        function7 = function3;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-487227917, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraContent (ScannerCameraComposable.kt:141)");
                    }
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = androidx.compose.runtime.d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    e0Var = (androidx.lifecycle.e0) composerD.p(q5.p.c());
                    cameraAccessibility = new CameraAccessibility((String) null, AutomationID.SCANNER_TEXT_DESCRIPTION.getValue(), AutomationID.SCANNER_BTN_GO_TO_SETTING.getValue(), AutomationID.SCANNER_BTN_MANUAL_INPUT.getValue(), AutomationID.SCANNER_TEXT_SCANNING_INVALID.getValue(), AutomationID.SCANNER_CAMERA_SCANNING.getValue(), AutomationID.SCANNER_TEXT_SCANNING_DESCRIPTION.getValue(), 1, (DefaultConstructorMarker) null);
                    y1.e.a aVar8 = y1.e.a;
                    u2.d0 d0VarI3 = androidx.compose.foundation.layout.p.i(aVar8.o(), false);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI3 = composerD.i();
                    Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifier2);
                    w2.g.a aVar9 = w2.g.y0;
                    Function0<Unit> function18 = function5;
                    function0A = aVar9.a();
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
                    Modifier modifier7 = modifier2;
                    q3.b(composerA, d0VarI3, aVar9.e());
                    q3.b(composerA, c0VarI3, aVar9.g());
                    function2B = aVar9.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE3, aVar9.f());
                    androidx.compose.foundation.layout.v vVar3 = androidx.compose.foundation.layout.v.a;
                    Modifier.a aVar10 = Modifier.a;
                    Modifier modifierF3 = g3.f(vVar3.k(aVar10, aVar8.e()), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.t0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$0$0((Context) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Function1 function19 = (Function1) objO2;
                    if ((i3 & 7168) == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean zR7 = z6 | composerD.R(context);
                    if ((29360128 & i3) == 8388608) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z17 = z7 | zR7;
                    if ((i3 & 896) != 256) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    boolean zR8 = z17 | z8 | composerD.R(cameraAccessibility);
                    if ((57344 & i3) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z18 = zR8 | z9;
                    if ((458752 & i3) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zR9 = z18 | z10 | composerD.R(e0Var);
                    if ((234881024 & i3) == 67108864) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zR9 | z11;
                    objO3 = composerD.O();
                    if (z12) {
                        scannerCameraState4 = scannerCameraState3;
                        objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0(z5, context, scannerCameraState4, cameraAccessibility, str4, function10, e0Var, function11, o1Var, function7, (CameraScanTicketView) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        scannerCameraState4 = scannerCameraState3;
                        objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0(z5, context, scannerCameraState4, cameraAccessibility, str4, function10, e0Var, function11, o1Var, function7, (CameraScanTicketView) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    androidx.compose.ui.viewinterop.d.a(function19, modifierF3, (Function1) objO3, composerD, 6, 0);
                    composer2 = composerD;
                    TitleBar(g3.h(g3.i(vVar3.k(x3.g(aVar10, a4.f(s3.a, composer2, 6)), aVar8.m()), u3.h.h(45)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), str, function18, composerD, (i3 & 112) | ((i3 >> 12) & 896), 0);
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function8 = function18;
                    modifier2 = modifier7;
                    z4 = z5;
                    scannerCameraState2 = scannerCameraState4;
                    str3 = str4;
                    function9 = function10;
                    function6 = function11;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    scannerCameraState2 = scannerCameraState;
                    function6 = function2;
                    function7 = function3;
                    function8 = function5;
                    function9 = function4;
                    z4 = z2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    final Modifier modifier8 = modifier2;
                    final String str7 = str3;
                    final Function1 function110 = function7;
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.v0
                        public final Object invoke(Object obj, Object obj2) {
                            return ScannerCameraComposableKt.ScannerCameraContent$lambda$7(modifier8, str, scannerCameraState2, z4, str7, function9, function8, function6, function110, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i3 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                if (i14 != 0) {
                    modifier2 = Modifier.a;
                }
                if (i15 != 0) {
                    scannerCameraState3 = null;
                } else {
                    scannerCameraState3 = scannerCameraState;
                }
                if (i16 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i6 != 0) {
                    function10 = null;
                } else {
                    function10 = function4;
                }
                if (i8 != 0) {
                    objO6 = composerD.O();
                    if (objO6 == Composer.a.a()) {
                        objO6 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.a0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO6);
                    }
                    function5 = (Function0) objO6;
                }
                if (i10 != 0) {
                    objO5 = composerD.O();
                    if (objO5 == Composer.a.a()) {
                        objO5 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.l0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO5);
                    }
                    function11 = (Function0) objO5;
                } else {
                    function11 = function2;
                }
                if (i12 != 0) {
                    objO4 = composerD.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.s0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraContent$lambda$2$0((String) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    function7 = (Function1) objO4;
                } else {
                    function7 = function3;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-487227917, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraContent (ScannerCameraComposable.kt:141)");
                }
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = androidx.compose.runtime.d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                e0Var = (androidx.lifecycle.e0) composerD.p(q5.p.c());
                cameraAccessibility = new CameraAccessibility((String) null, AutomationID.SCANNER_TEXT_DESCRIPTION.getValue(), AutomationID.SCANNER_BTN_GO_TO_SETTING.getValue(), AutomationID.SCANNER_BTN_MANUAL_INPUT.getValue(), AutomationID.SCANNER_TEXT_SCANNING_INVALID.getValue(), AutomationID.SCANNER_CAMERA_SCANNING.getValue(), AutomationID.SCANNER_TEXT_SCANNING_DESCRIPTION.getValue(), 1, (DefaultConstructorMarker) null);
                y1.e.a aVar11 = y1.e.a;
                u2.d0 d0VarI4 = androidx.compose.foundation.layout.p.i(aVar11.o(), false);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI4 = composerD.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifier2);
                w2.g.a aVar12 = w2.g.y0;
                Function0<Unit> function111 = function5;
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
                Modifier modifier9 = modifier2;
                q3.b(composerA, d0VarI4, aVar12.e());
                q3.b(composerA, c0VarI4, aVar12.g());
                function2B = aVar12.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE4, aVar12.f());
                androidx.compose.foundation.layout.v vVar4 = androidx.compose.foundation.layout.v.a;
                Modifier.a aVar13 = Modifier.a;
                Modifier modifierF4 = g3.f(vVar4.k(aVar13, aVar11.e()), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.t0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$0$0((Context) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Function1 function112 = (Function1) objO2;
                if ((i3 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zR10 = z6 | composerD.R(context);
                if ((29360128 & i3) == 8388608) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z19 = z7 | zR10;
                if ((i3 & 896) != 256) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                boolean zR11 = z19 | z8 | composerD.R(cameraAccessibility);
                if ((57344 & i3) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z110 = zR11 | z9;
                if ((458752 & i3) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zR12 = z110 | z10 | composerD.R(e0Var);
                if ((234881024 & i3) == 67108864) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zR12 | z11;
                objO3 = composerD.O();
                if (z12) {
                    scannerCameraState4 = scannerCameraState3;
                    objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0(z5, context, scannerCameraState4, cameraAccessibility, str4, function10, e0Var, function11, o1Var, function7, (CameraScanTicketView) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    scannerCameraState4 = scannerCameraState3;
                    objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0(z5, context, scannerCameraState4, cameraAccessibility, str4, function10, e0Var, function11, o1Var, function7, (CameraScanTicketView) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                androidx.compose.ui.viewinterop.d.a(function112, modifierF4, (Function1) objO3, composerD, 6, 0);
                composer2 = composerD;
                TitleBar(g3.h(g3.i(vVar4.k(x3.g(aVar13, a4.f(s3.a, composer2, 6)), aVar11.m()), u3.h.h(45)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), str, function111, composerD, (i3 & 112) | ((i3 >> 12) & 896), 0);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function8 = function111;
                modifier2 = modifier9;
                z4 = z5;
                scannerCameraState2 = scannerCameraState4;
                str3 = str4;
                function9 = function10;
                function6 = function11;
            } else {
                composer2 = composerD;
                composer2.r();
                scannerCameraState2 = scannerCameraState;
                function6 = function2;
                function7 = function3;
                function8 = function5;
                function9 = function4;
                z4 = z2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                final Modifier modifier10 = modifier2;
                final String str8 = str3;
                final Function1 function113 = function7;
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.v0
                    public final Object invoke(Object obj, Object obj2) {
                        return ScannerCameraComposableKt.ScannerCameraContent$lambda$7(modifier10, str, scannerCameraState2, z4, str8, function9, function8, function6, function113, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z2 = z;
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                str3 = str2;
                if (composerD.changed(str3)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                i3 |= 196608;
                function4 = function0;
            } else {
                function4 = function0;
                if ((i & 196608) == 0) {
                    if (composerD.R(function4)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
            }
            i8 = i2 & 64;
            if (i8 != 0) {
                i3 |= 1572864;
                function5 = function1;
            } else {
                function5 = function1;
                if ((i & 1572864) == 0) {
                    if (composerD.R(function5)) {
                        i9 = 1048576;
                    } else {
                        i9 = 524288;
                    }
                    i3 |= i9;
                }
            }
            i10 = i2 & 128;
            if (i10 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerD.R(function2)) {
                    i11 = 8388608;
                } else {
                    i11 = 4194304;
                }
                i3 |= i11;
            }
            i12 = i2 & 256;
            if (i12 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerD.R(function3)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i3 |= i13;
                }
                if ((i3 & 38347923) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (composerD.g(z3, i3 & 1)) {
                    if (i14 != 0) {
                        modifier2 = Modifier.a;
                    }
                    if (i15 != 0) {
                        scannerCameraState3 = null;
                    } else {
                        scannerCameraState3 = scannerCameraState;
                    }
                    if (i16 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i4 != 0) {
                        str4 = null;
                    } else {
                        str4 = str3;
                    }
                    if (i6 != 0) {
                        function10 = null;
                    } else {
                        function10 = function4;
                    }
                    if (i8 != 0) {
                        objO6 = composerD.O();
                        if (objO6 == Composer.a.a()) {
                            objO6 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.a0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO6);
                        }
                        function5 = (Function0) objO6;
                    }
                    if (i10 != 0) {
                        objO5 = composerD.O();
                        if (objO5 == Composer.a.a()) {
                            objO5 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.l0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO5);
                        }
                        function11 = (Function0) objO5;
                    } else {
                        function11 = function2;
                    }
                    if (i12 != 0) {
                        objO4 = composerD.O();
                        if (objO4 == Composer.a.a()) {
                            objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.s0
                                public final Object invoke(Object obj) {
                                    return ScannerCameraComposableKt.ScannerCameraContent$lambda$2$0((String) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        function7 = (Function1) objO4;
                    } else {
                        function7 = function3;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-487227917, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraContent (ScannerCameraComposable.kt:141)");
                    }
                    context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = androidx.compose.runtime.d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    e0Var = (androidx.lifecycle.e0) composerD.p(q5.p.c());
                    cameraAccessibility = new CameraAccessibility((String) null, AutomationID.SCANNER_TEXT_DESCRIPTION.getValue(), AutomationID.SCANNER_BTN_GO_TO_SETTING.getValue(), AutomationID.SCANNER_BTN_MANUAL_INPUT.getValue(), AutomationID.SCANNER_TEXT_SCANNING_INVALID.getValue(), AutomationID.SCANNER_CAMERA_SCANNING.getValue(), AutomationID.SCANNER_TEXT_SCANNING_DESCRIPTION.getValue(), 1, (DefaultConstructorMarker) null);
                    y1.e.a aVar14 = y1.e.a;
                    u2.d0 d0VarI5 = androidx.compose.foundation.layout.p.i(aVar14.o(), false);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI5 = composerD.i();
                    Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifier2);
                    w2.g.a aVar15 = w2.g.y0;
                    Function0<Unit> function114 = function5;
                    function0A = aVar15.a();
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
                    Modifier modifier11 = modifier2;
                    q3.b(composerA, d0VarI5, aVar15.e());
                    q3.b(composerA, c0VarI5, aVar15.g());
                    function2B = aVar15.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE5, aVar15.f());
                    androidx.compose.foundation.layout.v vVar5 = androidx.compose.foundation.layout.v.a;
                    Modifier.a aVar16 = Modifier.a;
                    Modifier modifierF5 = g3.f(vVar5.k(aVar16, aVar14.e()), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.t0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$0$0((Context) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Function1 function115 = (Function1) objO2;
                    if ((i3 & 7168) == 2048) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    boolean zR13 = z6 | composerD.R(context);
                    if ((29360128 & i3) == 8388608) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    boolean z111 = z7 | zR13;
                    if ((i3 & 896) != 256) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    boolean zR14 = z111 | z8 | composerD.R(cameraAccessibility);
                    if ((57344 & i3) == 16384) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    boolean z112 = zR14 | z9;
                    if ((458752 & i3) == 131072) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    boolean zR15 = z112 | z10 | composerD.R(e0Var);
                    if ((234881024 & i3) == 67108864) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = zR15 | z11;
                    objO3 = composerD.O();
                    if (z12) {
                        scannerCameraState4 = scannerCameraState3;
                        objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0(z5, context, scannerCameraState4, cameraAccessibility, str4, function10, e0Var, function11, o1Var, function7, (CameraScanTicketView) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        scannerCameraState4 = scannerCameraState3;
                        objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0(z5, context, scannerCameraState4, cameraAccessibility, str4, function10, e0Var, function11, o1Var, function7, (CameraScanTicketView) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    androidx.compose.ui.viewinterop.d.a(function115, modifierF5, (Function1) objO3, composerD, 6, 0);
                    composer2 = composerD;
                    TitleBar(g3.h(g3.i(vVar5.k(x3.g(aVar16, a4.f(s3.a, composer2, 6)), aVar14.m()), u3.h.h(45)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), str, function114, composerD, (i3 & 112) | ((i3 >> 12) & 896), 0);
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function8 = function114;
                    modifier2 = modifier11;
                    z4 = z5;
                    scannerCameraState2 = scannerCameraState4;
                    str3 = str4;
                    function9 = function10;
                    function6 = function11;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    scannerCameraState2 = scannerCameraState;
                    function6 = function2;
                    function7 = function3;
                    function8 = function5;
                    function9 = function4;
                    z4 = z2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    final Modifier modifier12 = modifier2;
                    final String str9 = str3;
                    final Function1 function116 = function7;
                    d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.v0
                        public final Object invoke(Object obj, Object obj2) {
                            return ScannerCameraComposableKt.ScannerCameraContent$lambda$7(modifier12, str, scannerCameraState2, z4, str9, function9, function8, function6, function116, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 100663296;
            if ((i3 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                if (i14 != 0) {
                    modifier2 = Modifier.a;
                }
                if (i15 != 0) {
                    scannerCameraState3 = null;
                } else {
                    scannerCameraState3 = scannerCameraState;
                }
                if (i16 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i6 != 0) {
                    function10 = null;
                } else {
                    function10 = function4;
                }
                if (i8 != 0) {
                    objO6 = composerD.O();
                    if (objO6 == Composer.a.a()) {
                        objO6 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.a0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO6);
                    }
                    function5 = (Function0) objO6;
                }
                if (i10 != 0) {
                    objO5 = composerD.O();
                    if (objO5 == Composer.a.a()) {
                        objO5 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.l0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO5);
                    }
                    function11 = (Function0) objO5;
                } else {
                    function11 = function2;
                }
                if (i12 != 0) {
                    objO4 = composerD.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.s0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraContent$lambda$2$0((String) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    function7 = (Function1) objO4;
                } else {
                    function7 = function3;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-487227917, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraContent (ScannerCameraComposable.kt:141)");
                }
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = androidx.compose.runtime.d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                e0Var = (androidx.lifecycle.e0) composerD.p(q5.p.c());
                cameraAccessibility = new CameraAccessibility((String) null, AutomationID.SCANNER_TEXT_DESCRIPTION.getValue(), AutomationID.SCANNER_BTN_GO_TO_SETTING.getValue(), AutomationID.SCANNER_BTN_MANUAL_INPUT.getValue(), AutomationID.SCANNER_TEXT_SCANNING_INVALID.getValue(), AutomationID.SCANNER_CAMERA_SCANNING.getValue(), AutomationID.SCANNER_TEXT_SCANNING_DESCRIPTION.getValue(), 1, (DefaultConstructorMarker) null);
                y1.e.a aVar17 = y1.e.a;
                u2.d0 d0VarI6 = androidx.compose.foundation.layout.p.i(aVar17.o(), false);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI6 = composerD.i();
                Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifier2);
                w2.g.a aVar18 = w2.g.y0;
                Function0<Unit> function117 = function5;
                function0A = aVar18.a();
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
                Modifier modifier13 = modifier2;
                q3.b(composerA, d0VarI6, aVar18.e());
                q3.b(composerA, c0VarI6, aVar18.g());
                function2B = aVar18.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE6, aVar18.f());
                androidx.compose.foundation.layout.v vVar6 = androidx.compose.foundation.layout.v.a;
                Modifier.a aVar19 = Modifier.a;
                Modifier modifierF6 = g3.f(vVar6.k(aVar19, aVar17.e()), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.t0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$0$0((Context) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Function1 function118 = (Function1) objO2;
                if ((i3 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zR16 = z6 | composerD.R(context);
                if ((29360128 & i3) == 8388608) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z113 = z7 | zR16;
                if ((i3 & 896) != 256) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                boolean zR17 = z113 | z8 | composerD.R(cameraAccessibility);
                if ((57344 & i3) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z114 = zR17 | z9;
                if ((458752 & i3) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zR18 = z114 | z10 | composerD.R(e0Var);
                if ((234881024 & i3) == 67108864) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zR18 | z11;
                objO3 = composerD.O();
                if (z12) {
                    scannerCameraState4 = scannerCameraState3;
                    objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0(z5, context, scannerCameraState4, cameraAccessibility, str4, function10, e0Var, function11, o1Var, function7, (CameraScanTicketView) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    scannerCameraState4 = scannerCameraState3;
                    objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0(z5, context, scannerCameraState4, cameraAccessibility, str4, function10, e0Var, function11, o1Var, function7, (CameraScanTicketView) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                androidx.compose.ui.viewinterop.d.a(function118, modifierF6, (Function1) objO3, composerD, 6, 0);
                composer2 = composerD;
                TitleBar(g3.h(g3.i(vVar6.k(x3.g(aVar19, a4.f(s3.a, composer2, 6)), aVar17.m()), u3.h.h(45)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), str, function117, composerD, (i3 & 112) | ((i3 >> 12) & 896), 0);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function8 = function117;
                modifier2 = modifier13;
                z4 = z5;
                scannerCameraState2 = scannerCameraState4;
                str3 = str4;
                function9 = function10;
                function6 = function11;
            } else {
                composer2 = composerD;
                composer2.r();
                scannerCameraState2 = scannerCameraState;
                function6 = function2;
                function7 = function3;
                function8 = function5;
                function9 = function4;
                z4 = z2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                final Modifier modifier14 = modifier2;
                final String str10 = str3;
                final Function1 function119 = function7;
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.v0
                    public final Object invoke(Object obj, Object obj2) {
                        return ScannerCameraComposableKt.ScannerCameraContent$lambda$7(modifier14, str, scannerCameraState2, z4, str10, function9, function8, function6, function119, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        str3 = str2;
        i6 = i2 & 32;
        if (i6 != 0) {
            i3 |= 196608;
            function4 = function0;
        } else {
            function4 = function0;
            if ((i & 196608) == 0) {
                if (composerD.R(function4)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
        }
        i8 = i2 & 64;
        if (i8 != 0) {
            i3 |= 1572864;
            function5 = function1;
        } else {
            function5 = function1;
            if ((i & 1572864) == 0) {
                if (composerD.R(function5)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i3 |= i9;
            }
        }
        i10 = i2 & 128;
        if (i10 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerD.R(function2)) {
                i11 = 8388608;
            } else {
                i11 = 4194304;
            }
            i3 |= i11;
        }
        i12 = i2 & 256;
        if (i12 != 0) {
            if ((i & 100663296) == 0) {
                if (composerD.R(function3)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i3 |= i13;
            }
            if ((i3 & 38347923) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                if (i14 != 0) {
                    modifier2 = Modifier.a;
                }
                if (i15 != 0) {
                    scannerCameraState3 = null;
                } else {
                    scannerCameraState3 = scannerCameraState;
                }
                if (i16 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i4 != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if (i6 != 0) {
                    function10 = null;
                } else {
                    function10 = function4;
                }
                if (i8 != 0) {
                    objO6 = composerD.O();
                    if (objO6 == Composer.a.a()) {
                        objO6 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.a0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO6);
                    }
                    function5 = (Function0) objO6;
                }
                if (i10 != 0) {
                    objO5 = composerD.O();
                    if (objO5 == Composer.a.a()) {
                        objO5 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.l0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO5);
                    }
                    function11 = (Function0) objO5;
                } else {
                    function11 = function2;
                }
                if (i12 != 0) {
                    objO4 = composerD.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.s0
                            public final Object invoke(Object obj) {
                                return ScannerCameraComposableKt.ScannerCameraContent$lambda$2$0((String) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    function7 = (Function1) objO4;
                } else {
                    function7 = function3;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-487227917, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraContent (ScannerCameraComposable.kt:141)");
                }
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = androidx.compose.runtime.d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                e0Var = (androidx.lifecycle.e0) composerD.p(q5.p.c());
                cameraAccessibility = new CameraAccessibility((String) null, AutomationID.SCANNER_TEXT_DESCRIPTION.getValue(), AutomationID.SCANNER_BTN_GO_TO_SETTING.getValue(), AutomationID.SCANNER_BTN_MANUAL_INPUT.getValue(), AutomationID.SCANNER_TEXT_SCANNING_INVALID.getValue(), AutomationID.SCANNER_CAMERA_SCANNING.getValue(), AutomationID.SCANNER_TEXT_SCANNING_DESCRIPTION.getValue(), 1, (DefaultConstructorMarker) null);
                y1.e.a aVar110 = y1.e.a;
                u2.d0 d0VarI7 = androidx.compose.foundation.layout.p.i(aVar110.o(), false);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI7 = composerD.i();
                Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifier2);
                w2.g.a aVar111 = w2.g.y0;
                Function0<Unit> function1110 = function5;
                function0A = aVar111.a();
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
                Modifier modifier15 = modifier2;
                q3.b(composerA, d0VarI7, aVar111.e());
                q3.b(composerA, c0VarI7, aVar111.g());
                function2B = aVar111.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE7, aVar111.f());
                androidx.compose.foundation.layout.v vVar7 = androidx.compose.foundation.layout.v.a;
                Modifier.a aVar112 = Modifier.a;
                Modifier modifierF7 = g3.f(vVar7.k(aVar112, aVar110.e()), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.t0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$0$0((Context) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Function1 function1111 = (Function1) objO2;
                if ((i3 & 7168) == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                boolean zR19 = z6 | composerD.R(context);
                if ((29360128 & i3) == 8388608) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                boolean z115 = z7 | zR19;
                if ((i3 & 896) != 256) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                boolean zR110 = z115 | z8 | composerD.R(cameraAccessibility);
                if ((57344 & i3) == 16384) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                boolean z116 = zR110 | z9;
                if ((458752 & i3) == 131072) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                boolean zR111 = z116 | z10 | composerD.R(e0Var);
                if ((234881024 & i3) == 67108864) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = zR111 | z11;
                objO3 = composerD.O();
                if (z12) {
                    scannerCameraState4 = scannerCameraState3;
                    objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0(z5, context, scannerCameraState4, cameraAccessibility, str4, function10, e0Var, function11, o1Var, function7, (CameraScanTicketView) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    scannerCameraState4 = scannerCameraState3;
                    objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0(z5, context, scannerCameraState4, cameraAccessibility, str4, function10, e0Var, function11, o1Var, function7, (CameraScanTicketView) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                androidx.compose.ui.viewinterop.d.a(function1111, modifierF7, (Function1) objO3, composerD, 6, 0);
                composer2 = composerD;
                TitleBar(g3.h(g3.i(vVar7.k(x3.g(aVar112, a4.f(s3.a, composer2, 6)), aVar110.m()), u3.h.h(45)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), str, function1110, composerD, (i3 & 112) | ((i3 >> 12) & 896), 0);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function8 = function1110;
                modifier2 = modifier15;
                z4 = z5;
                scannerCameraState2 = scannerCameraState4;
                str3 = str4;
                function9 = function10;
                function6 = function11;
            } else {
                composer2 = composerD;
                composer2.r();
                scannerCameraState2 = scannerCameraState;
                function6 = function2;
                function7 = function3;
                function8 = function5;
                function9 = function4;
                z4 = z2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                final Modifier modifier16 = modifier2;
                final String str11 = str3;
                final Function1 function1112 = function7;
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.v0
                    public final Object invoke(Object obj, Object obj2) {
                        return ScannerCameraComposableKt.ScannerCameraContent$lambda$7(modifier16, str, scannerCameraState2, z4, str11, function9, function8, function6, function1112, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 100663296;
        if ((i3 & 38347923) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerD.g(z3, i3 & 1)) {
            if (i14 != 0) {
                modifier2 = Modifier.a;
            }
            if (i15 != 0) {
                scannerCameraState3 = null;
            } else {
                scannerCameraState3 = scannerCameraState;
            }
            if (i16 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (i4 != 0) {
                str4 = null;
            } else {
                str4 = str3;
            }
            if (i6 != 0) {
                function10 = null;
            } else {
                function10 = function4;
            }
            if (i8 != 0) {
                objO6 = composerD.O();
                if (objO6 == Composer.a.a()) {
                    objO6 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.a0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerD.I(objO6);
                }
                function5 = (Function0) objO6;
            }
            if (i10 != 0) {
                objO5 = composerD.O();
                if (objO5 == Composer.a.a()) {
                    objO5 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.l0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerD.I(objO5);
                }
                function11 = (Function0) objO5;
            } else {
                function11 = function2;
            }
            if (i12 != 0) {
                objO4 = composerD.O();
                if (objO4 == Composer.a.a()) {
                    objO4 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.s0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.ScannerCameraContent$lambda$2$0((String) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                function7 = (Function1) objO4;
            } else {
                function7 = function3;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-487227917, i3, -1, "com.disney.hkdlcore.views.scanner.ScannerCameraContent (ScannerCameraComposable.kt:141)");
            }
            context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = androidx.compose.runtime.d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            o1Var = (o1) objO;
            e0Var = (androidx.lifecycle.e0) composerD.p(q5.p.c());
            cameraAccessibility = new CameraAccessibility((String) null, AutomationID.SCANNER_TEXT_DESCRIPTION.getValue(), AutomationID.SCANNER_BTN_GO_TO_SETTING.getValue(), AutomationID.SCANNER_BTN_MANUAL_INPUT.getValue(), AutomationID.SCANNER_TEXT_SCANNING_INVALID.getValue(), AutomationID.SCANNER_CAMERA_SCANNING.getValue(), AutomationID.SCANNER_TEXT_SCANNING_DESCRIPTION.getValue(), 1, (DefaultConstructorMarker) null);
            y1.e.a aVar113 = y1.e.a;
            u2.d0 d0VarI8 = androidx.compose.foundation.layout.p.i(aVar113.o(), false);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI8 = composerD.i();
            Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifier2);
            w2.g.a aVar114 = w2.g.y0;
            Function0<Unit> function1113 = function5;
            function0A = aVar114.a();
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
            Modifier modifier17 = modifier2;
            q3.b(composerA, d0VarI8, aVar114.e());
            q3.b(composerA, c0VarI8, aVar114.g());
            function2B = aVar114.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE8, aVar114.f());
            androidx.compose.foundation.layout.v vVar8 = androidx.compose.foundation.layout.v.a;
            Modifier.a aVar115 = Modifier.a;
            Modifier modifierF8 = g3.f(vVar8.k(aVar115, aVar113.e()), BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.t0
                    public final Object invoke(Object obj) {
                        return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$0$0((Context) obj);
                    }
                };
                composerD.I(objO2);
            }
            Function1 function1114 = (Function1) objO2;
            if ((i3 & 7168) == 2048) {
                z6 = true;
            } else {
                z6 = false;
            }
            boolean zR112 = z6 | composerD.R(context);
            if ((29360128 & i3) == 8388608) {
                z7 = true;
            } else {
                z7 = false;
            }
            boolean z117 = z7 | zR112;
            if ((i3 & 896) != 256) {
                z8 = true;
            } else {
                z8 = true;
            }
            boolean zR113 = z117 | z8 | composerD.R(cameraAccessibility);
            if ((57344 & i3) == 16384) {
                z9 = true;
            } else {
                z9 = false;
            }
            boolean z118 = zR113 | z9;
            if ((458752 & i3) == 131072) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean zR114 = z118 | z10 | composerD.R(e0Var);
            if ((234881024 & i3) == 67108864) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = zR114 | z11;
            objO3 = composerD.O();
            if (z12) {
                scannerCameraState4 = scannerCameraState3;
                objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u0
                    public final Object invoke(Object obj) {
                        return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0(z5, context, scannerCameraState4, cameraAccessibility, str4, function10, e0Var, function11, o1Var, function7, (CameraScanTicketView) obj);
                    }
                };
                composerD.I(objO3);
            } else {
                scannerCameraState4 = scannerCameraState3;
                objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.u0
                    public final Object invoke(Object obj) {
                        return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0(z5, context, scannerCameraState4, cameraAccessibility, str4, function10, e0Var, function11, o1Var, function7, (CameraScanTicketView) obj);
                    }
                };
                composerD.I(objO3);
            }
            androidx.compose.ui.viewinterop.d.a(function1114, modifierF8, (Function1) objO3, composerD, 6, 0);
            composer2 = composerD;
            TitleBar(g3.h(g3.i(vVar8.k(x3.g(aVar115, a4.f(s3.a, composer2, 6)), aVar113.m()), u3.h.h(45)), BitmapDescriptorFactory.HUE_RED, 1, (Object) null), str, function1113, composerD, (i3 & 112) | ((i3 >> 12) & 896), 0);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function8 = function1113;
            modifier2 = modifier17;
            z4 = z5;
            scannerCameraState2 = scannerCameraState4;
            str3 = str4;
            function9 = function10;
            function6 = function11;
        } else {
            composer2 = composerD;
            composer2.r();
            scannerCameraState2 = scannerCameraState;
            function6 = function2;
            function7 = function3;
            function8 = function5;
            function9 = function4;
            z4 = z2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            final Modifier modifier18 = modifier2;
            final String str12 = str3;
            final Function1 function1115 = function7;
            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.v0
                public final Object invoke(Object obj, Object obj2) {
                    return ScannerCameraComposableKt.ScannerCameraContent$lambda$7(modifier18, str, scannerCameraState2, z4, str12, function9, function8, function6, function1115, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScannerCameraContent$lambda$2$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    private static final boolean ScannerCameraContent$lambda$4(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void ScannerCameraContent$lambda$5(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CameraScanTicketView ScannerCameraContent$lambda$6$0$0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CameraScanTicketView(context, (AttributeSet) null, 0, 6, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScannerCameraContent$lambda$6$1$0(boolean z, final Context context, ScannerCameraState scannerCameraState, CameraAccessibility cameraAccessibility, String str, Function0 function0, androidx.lifecycle.e0 e0Var, final Function0 function1, o1 o1Var, final Function1 function2, CameraScanTicketView cameraScanTicketView) {
        Intrinsics.checkNotNullParameter(cameraScanTicketView, "view");
        if (z) {
            cameraScanTicketView.showScanPrompt(new FloatingPromptDisplayModel(false, ViewKt.localize(context, "scanner.label.invalid_code.text"), 0L, 0, 0, 28, (DefaultConstructorMarker) null), new Function0() { // from class: com.disney.hkdlcore.views.scanner.k0
                public final Object invoke() {
                    return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0$0(function1);
                }
            });
        }
        if (Intrinsics.areEqual(scannerCameraState, ScannerCameraState.ScannerCameraViewDisabledState.INSTANCE)) {
            cameraScanTicketView.bind(new CameraState.Disabled(ViewKt.localize(context, "page.paragraph.camera_not_working.text")), cameraAccessibility, new Function1() { // from class: com.disney.hkdlcore.views.scanner.m0
                public final Object invoke(Object obj) {
                    return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0$1((String) obj);
                }
            }, new Function0() { // from class: com.disney.hkdlcore.views.scanner.n0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }, str, function0, e0Var);
        } else if (Intrinsics.areEqual(scannerCameraState, ScannerCameraState.ScannerCameraViewPermissionDeniedState.INSTANCE)) {
            cameraScanTicketView.bind(new CameraState.PermissionDenied(ViewKt.localize(context, "page.paragraph.camera_access_denied.text"), ViewKt.localize(context, "page.btn.go_to_setting.text")), cameraAccessibility, new Function1() { // from class: com.disney.hkdlcore.views.scanner.o0
                public final Object invoke(Object obj) {
                    return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0$3((String) obj);
                }
            }, new Function0() { // from class: com.disney.hkdlcore.views.scanner.p0
                public final Object invoke() {
                    return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0$4(context);
                }
            }, str, function0, e0Var);
        } else if (Intrinsics.areEqual(scannerCameraState, ScannerCameraState.ScannerCameraViewStart.INSTANCE) && ContextExtKt.isDeviceHasCamera(context) && !ScannerCameraContent$lambda$4(o1Var)) {
            ScannerCameraContent$lambda$5(o1Var, true);
            cameraScanTicketView.bind(new CameraState.AvailableToUseCamera(ViewKt.localize(context, "scanner.label.tips.text")), cameraAccessibility, new Function1() { // from class: com.disney.hkdlcore.views.scanner.q0
                public final Object invoke(Object obj) {
                    return ScannerCameraComposableKt.ScannerCameraContent$lambda$6$1$0$5(function2, (String) obj);
                }
            }, new Function0() { // from class: com.disney.hkdlcore.views.scanner.r0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            }, str, function0, e0Var);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScannerCameraContent$lambda$6$1$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScannerCameraContent$lambda$6$1$0$1(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScannerCameraContent$lambda$6$1$0$3(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScannerCameraContent$lambda$6$1$0$4(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        context.startActivity(intent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScannerCameraContent$lambda$6$1$0$5(Function1 function1, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ScannerCameraContent$lambda$7(Modifier modifier, String str, ScannerCameraState scannerCameraState, boolean z, String str2, Function0 function0, Function0 function1, Function0 function2, Function1 function3, int i, int i2, Composer composer, int i3) {
        ScannerCameraContent(modifier, str, scannerCameraState, z, str2, function0, function1, function2, function3, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x006e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00db  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:64:0x0118  */
    /* JADX WARN: Code duplicated, block: B:67:0x015b  */
    /* JADX WARN: Code duplicated, block: B:68:0x015d  */
    /* JADX WARN: Code duplicated, block: B:73:0x016a  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:79:0x022f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0237  */
    /* JADX WARN: Code duplicated, block: B:84:0x0244  */
    /* JADX WARN: Code duplicated, block: B:86:? A[RETURN, SYNTHETIC] */
    private static final void TitleBar(Modifier modifier, final String str, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function0<Unit> function1;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        final Function0<Unit> function2;
        d3 d3VarF;
        Modifier modifier4;
        final Function0<Unit> function3;
        Object objO;
        Composer.a aVar;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        boolean z2;
        Object objO2;
        Object objO3;
        Object objO4;
        Composer composerD = composer.D(1737782074);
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
                    objO4 = composerD.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.f0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO4);
                    }
                    function3 = (Function0) objO4;
                } else {
                    function3 = function1;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1737782074, i3, -1, "com.disney.hkdlcore.views.scanner.TitleBar (ScannerCameraComposable.kt:257)");
                }
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.g0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.TitleBar$lambda$1$0((d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF = d3.u.f(modifier4, false, (Function1) objO, 1, (Object) null);
                y1.e.a aVar2 = y1.e.a;
                u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(aVar2.o(), false);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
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
                q3.b(composerA, d0VarI, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
                Modifier.a aVar4 = Modifier.a;
                Modifier modifierK = vVar.k(g3.r(o2.r(aVar4, u3.h.h(16), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null), u3.h.h(24)), aVar2.h());
                if ((i3 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO2 = composerD.O();
                if (z2 || objO2 == aVar.a()) {
                    objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.h0
                        public final Object invoke() {
                            return ScannerCameraComposableKt.TitleBar$lambda$2$0$0(function3);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifier5 = modifier4;
                Function0<Unit> function4 = function3;
                int i6 = i3;
                androidx.compose.foundation.d1.c(b3.d.c(R.drawable.ic_close, composerD, 0), (String) null, androidx.compose.foundation.z.j(modifierK, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO2, 15, (Object) null), (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, b3.a.a(R.color.white, composerD, 0), 0, 2, (Object) null), composerD, 48, 56);
                Modifier modifierK2 = vVar.k(aVar4, aVar2.e());
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.i0
                        public final Object invoke(Object obj) {
                            return ScannerCameraComposableKt.TitleBar$lambda$2$1$0((d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                composer2 = composerD;
                af.g(str, d3.u.f(modifierK2, false, (Function1) objO3, 1, (Object) null), b3.a.a(R.color.white, composerD, 0), (i3) null, u3.w.f(16), (k3.y) null, (k3.d0) null, k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer2, ((i6 >> 3) & 14) | 24576, 0, 261992);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier5;
                function2 = function4;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                function2 = function1;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.j0
                    public final Object invoke(Object obj, Object obj2) {
                        return ScannerCameraComposableKt.TitleBar$lambda$3(modifier3, str, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
                objO4 = composerD.O();
                if (objO4 == Composer.a.a()) {
                    objO4 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.f0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerD.I(objO4);
                }
                function3 = (Function0) objO4;
            } else {
                function3 = function1;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1737782074, i3, -1, "com.disney.hkdlcore.views.scanner.TitleBar (ScannerCameraComposable.kt:257)");
            }
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function1() { // from class: com.disney.hkdlcore.views.scanner.g0
                    public final Object invoke(Object obj) {
                        return ScannerCameraComposableKt.TitleBar$lambda$1$0((d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF2 = d3.u.f(modifier4, false, (Function1) objO, 1, (Object) null);
            y1.e.a aVar5 = y1.e.a;
            u2.d0 d0VarI2 = androidx.compose.foundation.layout.p.i(aVar5.o(), false);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierF2);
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
            q3.b(composerA, d0VarI2, aVar6.e());
            q3.b(composerA, c0VarI2, aVar6.g());
            function2B = aVar6.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar6.f());
            androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.a;
            Modifier.a aVar7 = Modifier.a;
            Modifier modifierK3 = vVar2.k(g3.r(o2.r(aVar7, u3.h.h(16), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14, (Object) null), u3.h.h(24)), aVar5.h());
            if ((i3 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO2 = composerD.O();
            if (z2) {
                objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.h0
                    public final Object invoke() {
                        return ScannerCameraComposableKt.TitleBar$lambda$2$0$0(function3);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function0() { // from class: com.disney.hkdlcore.views.scanner.h0
                    public final Object invoke() {
                        return ScannerCameraComposableKt.TitleBar$lambda$2$0$0(function3);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifier6 = modifier4;
            Function0<Unit> function5 = function3;
            int i7 = i3;
            androidx.compose.foundation.d1.c(b3.d.c(R.drawable.ic_close, composerD, 0), (String) null, androidx.compose.foundation.z.j(modifierK3, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO2, 15, (Object) null), (y1.e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, b3.a.a(R.color.white, composerD, 0), 0, 2, (Object) null), composerD, 48, 56);
            Modifier modifierK4 = vVar2.k(aVar7, aVar5.e());
            objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function1() { // from class: com.disney.hkdlcore.views.scanner.i0
                    public final Object invoke(Object obj) {
                        return ScannerCameraComposableKt.TitleBar$lambda$2$1$0((d3.f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            composer2 = composerD;
            af.g(str, d3.u.f(modifierK4, false, (Function1) objO3, 1, (Object) null), b3.a.a(R.color.white, composerD, 0), (i3) null, u3.w.f(16), (k3.y) null, (k3.d0) null, k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer2, ((i7 >> 3) & 14) | 24576, 0, 261992);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier6;
            function2 = function5;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            function2 = function1;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.hkdlcore.views.scanner.j0
                public final Object invoke(Object obj, Object obj2) {
                    return ScannerCameraComposableKt.TitleBar$lambda$3(modifier3, str, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleBar$lambda$1$0(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.SCANNER_BTN_NAV_BAR.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleBar$lambda$2$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleBar$lambda$2$1$0(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.SCANNER_TEXT_NAV_BAR_TITLE.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TitleBar$lambda$3(Modifier modifier, String str, Function0 function0, int i, int i2, Composer composer, int i3) {
        TitleBar(modifier, str, function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
