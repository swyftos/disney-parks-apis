package com.disney.wdpro.photopasslib.gallery.detail.ui.composables;

import com.disney.wdpro.photopasslib.R;
import com.disney.wdpro.photopasslib.localization.PhotoPassGlueTextExtensionsKt;
import i1.f6;
import i1.jg;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aI\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001aO\u0010\n\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "onMediumResClick", "onHighResClick", "onCancelClick", "DownloadResolutionPrompt", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "onDismissRequest", "DownloadResolutionDialog", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadResolutionPromptDimensions;", "downloadResolutionPromptDimensions", "(Ln1/m;I)Lcom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadResolutionPromptDimensions;", "DownloadResolutionPromptPreview", "(Ln1/m;I)V", "photopass_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownloadResolutionPrompt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadResolutionPrompt.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadResolutionPromptKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,253:1\n1282#2,6:254\n1282#2,6:260\n1282#2,6:266\n1282#2,6:354\n1282#2,6:360\n1282#2,6:366\n1282#2,6:372\n1282#2,6:378\n1282#2,6:425\n1282#2,6:467\n1282#2,6:473\n87#3:272\n84#3,9:273\n94#3:353\n80#4,6:282\n87#4,3:297\n90#4,2:306\n80#4,6:319\n87#4,3:334\n90#4,2:343\n94#4:348\n94#4:352\n80#4,6:394\n87#4,3:409\n90#4,2:418\n94#4:423\n80#4,6:440\n87#4,3:455\n90#4,2:464\n94#4:481\n391#5,9:288\n400#5:308\n391#5,9:325\n400#5,3:345\n401#5,2:350\n391#5,9:400\n400#5,3:420\n391#5,9:446\n400#5:466\n401#5,2:479\n4360#6,6:300\n4360#6,6:337\n4360#6,6:412\n4360#6,6:458\n99#7:309\n96#7,9:310\n106#7:349\n70#8:384\n67#8,9:385\n77#8:424\n70#8:431\n68#8,8:432\n77#8:482\n*S KotlinDebug\n*F\n+ 1 DownloadResolutionPrompt.kt\ncom/disney/wdpro/photopasslib/gallery/detail/ui/composables/DownloadResolutionPromptKt\n*L\n48#1:254,6\n49#1:260,6\n50#1:266,6\n166#1:354,6\n167#1:360,6\n168#1:366,6\n169#1:372,6\n242#1:378,6\n178#1:425,6\n188#1:467,6\n190#1:473,6\n60#1:272\n60#1:273,9\n60#1:353\n60#1:282,6\n60#1:297,3\n60#1:306,2\n73#1:319,6\n73#1:334,3\n73#1:343,2\n73#1:348\n60#1:352\n249#1:394,6\n249#1:409,3\n249#1:418,2\n249#1:423\n172#1:440,6\n172#1:455,3\n172#1:464,2\n172#1:481\n60#1:288,9\n60#1:308\n73#1:325,9\n73#1:345,3\n60#1:350,2\n249#1:400,9\n249#1:420,3\n172#1:446,9\n172#1:466\n172#1:479,2\n60#1:300,6\n73#1:337,6\n249#1:412,6\n172#1:458,6\n73#1:309\n73#1:310,9\n73#1:349\n249#1:384\n249#1:385,9\n249#1:424\n172#1:431\n172#1:432,8\n172#1:482\n*E\n"})
public final class DownloadResolutionPromptKt {
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x009a  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:81:0x012e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0134  */
    /* JADX WARN: Code duplicated, block: B:86:0x0141  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final void DownloadResolutionDialog(@Nullable Function0<Unit> function0, @Nullable Function0<Unit> function1, @Nullable Function0<Unit> function2, @Nullable Function0<Unit> function3, @Nullable n1.m mVar, final int i, final int i2) {
        Function0<Unit> function4;
        int i3;
        Function0<Unit> function5;
        int i4;
        Function0<Unit> function6;
        int i5;
        int i6;
        Function0<Unit> function7;
        int i7;
        boolean z;
        final Function0<Unit> function8;
        final Function0<Unit> function9;
        final Function0<Unit> function10;
        final Function0<Unit> function11;
        w3 w3VarC;
        final Function0<Unit> function12;
        final Function0<Unit> function13;
        Object objN;
        Object objN2;
        Object objN3;
        Object objN4;
        n1.m mVarA = mVar.A(-67871006);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            function4 = function0;
        } else if ((i & 6) == 0) {
            function4 = function0;
            i3 = (mVarA.P(function4) ? 4 : 2) | i;
        } else {
            function4 = function0;
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                function5 = function1;
                i3 |= mVarA.P(function5) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function6 = function2;
                    if (mVarA.P(function6)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        function7 = function3;
                        if (mVarA.P(function7)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 1171) != 1170) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA.e(z, i3 & 1)) {
                        if (i8 != 0) {
                            objN4 = mVarA.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d1
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA.G(objN4);
                            }
                            function8 = (Function0) objN4;
                        } else {
                            function8 = function4;
                        }
                        if (i9 != 0) {
                            objN3 = mVarA.N();
                            if (objN3 == n1.m.a.a()) {
                                objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e1
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            function9 = (Function0) objN3;
                        } else {
                            function9 = function5;
                        }
                        if (i4 != 0) {
                            objN2 = mVarA.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f1
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function12 = (Function0) objN2;
                        } else {
                            function12 = function6;
                        }
                        if (i6 != 0) {
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g1
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function13 = (Function0) objN;
                        } else {
                            function13 = function7;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-67871006, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionDialog (DownloadResolutionPrompt.kt:169)");
                        }
                        androidx.compose.ui.window.a.a(function13, new androidx.compose.ui.window.j(false, false, false, 3, (DefaultConstructorMarker) null), v1.v.e(-1679748693, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.w0
                            public final Object invoke(Object obj, Object obj2) {
                                return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$4(function13, function8, function9, function12, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i3 >> 9) & 14) | 432, 0);
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        function10 = function12;
                        function11 = function13;
                    } else {
                        mVarA.n();
                        function8 = function4;
                        function9 = function5;
                        function10 = function6;
                        function11 = function7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.x0
                            public final Object invoke(Object obj, Object obj2) {
                                return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$5(function8, function9, function10, function11, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                function7 = function3;
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i8 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function8 = (Function0) objN4;
                    } else {
                        function8 = function4;
                    }
                    if (i9 != 0) {
                        objN3 = mVarA.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN3);
                        }
                        function9 = (Function0) objN3;
                    } else {
                        function9 = function5;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function12 = (Function0) objN2;
                    } else {
                        function12 = function6;
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN);
                        }
                        function13 = (Function0) objN;
                    } else {
                        function13 = function7;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-67871006, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionDialog (DownloadResolutionPrompt.kt:169)");
                    }
                    androidx.compose.ui.window.a.a(function13, new androidx.compose.ui.window.j(false, false, false, 3, (DefaultConstructorMarker) null), v1.v.e(-1679748693, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.w0
                        public final Object invoke(Object obj, Object obj2) {
                            return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$4(function13, function8, function9, function12, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i3 >> 9) & 14) | 432, 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function10 = function12;
                    function11 = function13;
                } else {
                    mVarA.n();
                    function8 = function4;
                    function9 = function5;
                    function10 = function6;
                    function11 = function7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.x0
                        public final Object invoke(Object obj, Object obj2) {
                            return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$5(function8, function9, function10, function11, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            function6 = function2;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function7 = function3;
                    if (mVarA.P(function7)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i8 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function8 = (Function0) objN4;
                    } else {
                        function8 = function4;
                    }
                    if (i9 != 0) {
                        objN3 = mVarA.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN3);
                        }
                        function9 = (Function0) objN3;
                    } else {
                        function9 = function5;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function12 = (Function0) objN2;
                    } else {
                        function12 = function6;
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN);
                        }
                        function13 = (Function0) objN;
                    } else {
                        function13 = function7;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-67871006, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionDialog (DownloadResolutionPrompt.kt:169)");
                    }
                    androidx.compose.ui.window.a.a(function13, new androidx.compose.ui.window.j(false, false, false, 3, (DefaultConstructorMarker) null), v1.v.e(-1679748693, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.w0
                        public final Object invoke(Object obj, Object obj2) {
                            return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$4(function13, function8, function9, function12, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i3 >> 9) & 14) | 432, 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function10 = function12;
                    function11 = function13;
                } else {
                    mVarA.n();
                    function8 = function4;
                    function9 = function5;
                    function10 = function6;
                    function11 = function7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.x0
                        public final Object invoke(Object obj, Object obj2) {
                            return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$5(function8, function9, function10, function11, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function7 = function3;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i8 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function8 = (Function0) objN4;
                } else {
                    function8 = function4;
                }
                if (i9 != 0) {
                    objN3 = mVarA.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN3);
                    }
                    function9 = (Function0) objN3;
                } else {
                    function9 = function5;
                }
                if (i4 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function12 = (Function0) objN2;
                } else {
                    function12 = function6;
                }
                if (i6 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN);
                    }
                    function13 = (Function0) objN;
                } else {
                    function13 = function7;
                }
                if (n1.w.P()) {
                    n1.w.Y(-67871006, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionDialog (DownloadResolutionPrompt.kt:169)");
                }
                androidx.compose.ui.window.a.a(function13, new androidx.compose.ui.window.j(false, false, false, 3, (DefaultConstructorMarker) null), v1.v.e(-1679748693, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.w0
                    public final Object invoke(Object obj, Object obj2) {
                        return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$4(function13, function8, function9, function12, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, ((i3 >> 9) & 14) | 432, 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function10 = function12;
                function11 = function13;
            } else {
                mVarA.n();
                function8 = function4;
                function9 = function5;
                function10 = function6;
                function11 = function7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.x0
                    public final Object invoke(Object obj, Object obj2) {
                        return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$5(function8, function9, function10, function11, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function5 = function1;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function6 = function2;
                if (mVarA.P(function6)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function7 = function3;
                    if (mVarA.P(function7)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA.e(z, i3 & 1)) {
                    if (i8 != 0) {
                        objN4 = mVarA.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN4);
                        }
                        function8 = (Function0) objN4;
                    } else {
                        function8 = function4;
                    }
                    if (i9 != 0) {
                        objN3 = mVarA.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN3);
                        }
                        function9 = (Function0) objN3;
                    } else {
                        function9 = function5;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function12 = (Function0) objN2;
                    } else {
                        function12 = function6;
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g1
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN);
                        }
                        function13 = (Function0) objN;
                    } else {
                        function13 = function7;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-67871006, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionDialog (DownloadResolutionPrompt.kt:169)");
                    }
                    androidx.compose.ui.window.a.a(function13, new androidx.compose.ui.window.j(false, false, false, 3, (DefaultConstructorMarker) null), v1.v.e(-1679748693, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.w0
                        public final Object invoke(Object obj, Object obj2) {
                            return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$4(function13, function8, function9, function12, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i3 >> 9) & 14) | 432, 0);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    function10 = function12;
                    function11 = function13;
                } else {
                    mVarA.n();
                    function8 = function4;
                    function9 = function5;
                    function10 = function6;
                    function11 = function7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.x0
                        public final Object invoke(Object obj, Object obj2) {
                            return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$5(function8, function9, function10, function11, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function7 = function3;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i8 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function8 = (Function0) objN4;
                } else {
                    function8 = function4;
                }
                if (i9 != 0) {
                    objN3 = mVarA.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN3);
                    }
                    function9 = (Function0) objN3;
                } else {
                    function9 = function5;
                }
                if (i4 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function12 = (Function0) objN2;
                } else {
                    function12 = function6;
                }
                if (i6 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN);
                    }
                    function13 = (Function0) objN;
                } else {
                    function13 = function7;
                }
                if (n1.w.P()) {
                    n1.w.Y(-67871006, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionDialog (DownloadResolutionPrompt.kt:169)");
                }
                androidx.compose.ui.window.a.a(function13, new androidx.compose.ui.window.j(false, false, false, 3, (DefaultConstructorMarker) null), v1.v.e(-1679748693, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.w0
                    public final Object invoke(Object obj, Object obj2) {
                        return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$4(function13, function8, function9, function12, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, ((i3 >> 9) & 14) | 432, 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function10 = function12;
                function11 = function13;
            } else {
                mVarA.n();
                function8 = function4;
                function9 = function5;
                function10 = function6;
                function11 = function7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.x0
                    public final Object invoke(Object obj, Object obj2) {
                        return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$5(function8, function9, function10, function11, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function6 = function2;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                function7 = function3;
                if (mVarA.P(function7)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i8 != 0) {
                    objN4 = mVarA.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN4);
                    }
                    function8 = (Function0) objN4;
                } else {
                    function8 = function4;
                }
                if (i9 != 0) {
                    objN3 = mVarA.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN3);
                    }
                    function9 = (Function0) objN3;
                } else {
                    function9 = function5;
                }
                if (i4 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function12 = (Function0) objN2;
                } else {
                    function12 = function6;
                }
                if (i6 != 0) {
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g1
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN);
                    }
                    function13 = (Function0) objN;
                } else {
                    function13 = function7;
                }
                if (n1.w.P()) {
                    n1.w.Y(-67871006, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionDialog (DownloadResolutionPrompt.kt:169)");
                }
                androidx.compose.ui.window.a.a(function13, new androidx.compose.ui.window.j(false, false, false, 3, (DefaultConstructorMarker) null), v1.v.e(-1679748693, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.w0
                    public final Object invoke(Object obj, Object obj2) {
                        return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$4(function13, function8, function9, function12, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54), mVarA, ((i3 >> 9) & 14) | 432, 0);
                if (n1.w.P()) {
                    n1.w.X();
                }
                function10 = function12;
                function11 = function13;
            } else {
                mVarA.n();
                function8 = function4;
                function9 = function5;
                function10 = function6;
                function11 = function7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.x0
                    public final Object invoke(Object obj, Object obj2) {
                        return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$5(function8, function9, function10, function11, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function7 = function3;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            if (i8 != 0) {
                objN4 = mVarA.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.d1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN4);
                }
                function8 = (Function0) objN4;
            } else {
                function8 = function4;
            }
            if (i9 != 0) {
                objN3 = mVarA.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.e1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN3);
                }
                function9 = (Function0) objN3;
            } else {
                function9 = function5;
            }
            if (i4 != 0) {
                objN2 = mVarA.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.f1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN2);
                }
                function12 = (Function0) objN2;
            } else {
                function12 = function6;
            }
            if (i6 != 0) {
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.g1
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN);
                }
                function13 = (Function0) objN;
            } else {
                function13 = function7;
            }
            if (n1.w.P()) {
                n1.w.Y(-67871006, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionDialog (DownloadResolutionPrompt.kt:169)");
            }
            androidx.compose.ui.window.a.a(function13, new androidx.compose.ui.window.j(false, false, false, 3, (DefaultConstructorMarker) null), v1.v.e(-1679748693, true, new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.w0
                public final Object invoke(Object obj, Object obj2) {
                    return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$4(function13, function8, function9, function12, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, ((i3 >> 9) & 14) | 432, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            function10 = function12;
            function11 = function13;
        } else {
            mVarA.n();
            function8 = function4;
            function9 = function5;
            function10 = function6;
            function11 = function7;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.x0
                public final Object invoke(Object obj, Object obj2) {
                    return DownloadResolutionPromptKt.DownloadResolutionDialog$lambda$5(function8, function9, function10, function11, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DownloadResolutionDialog$lambda$4(Function0 function0, Function0 function1, Function0 function2, Function0 function3, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1679748693, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionDialog.<anonymous> (DownloadResolutionPrompt.kt:171)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.f(aVar, 0.0f, 1, (Object) null), DetailViewTestTags.DOWNLOAD_RESOLUTION_DIALOG_SCRIM), e3.a.a(R.color.pp_media_download_prompt_bg, mVar, 0), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            Object objN = mVar.N();
            n1.m.a aVar2 = n1.m.a;
            if (objN == aVar2.a()) {
                objN = f0.l.a();
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF = androidx.compose.foundation.z.f(eVarD, (f0.m) objN, (androidx.compose.foundation.e1) null, false, (String) null, (g3.j) null, function0, 28, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.e(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            Object objN2 = mVar.N();
            if (objN2 == aVar2.a()) {
                objN2 = f0.l.a();
                mVar.G(objN2);
            }
            f0.m mVar2 = (f0.m) objN2;
            Object objN3 = mVar.N();
            if (objN3 == aVar2.a()) {
                objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.b1
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVar.G(objN3);
            }
            DownloadResolutionPrompt(androidx.compose.foundation.z.f(aVar, mVar2, (androidx.compose.foundation.e1) null, false, (String) null, (g3.j) null, (Function0) objN3, 28, (Object) null), function1, function2, function3, mVar, 0, 0);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DownloadResolutionDialog$lambda$5(Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i, int i2, n1.m mVar, int i3) {
        DownloadResolutionDialog(function0, function1, function2, function3, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x040a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0412  */
    /* JADX WARN: Code duplicated, block: B:107:0x041f  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:39:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:78:0x015d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0169  */
    /* JADX WARN: Code duplicated, block: B:82:0x016d  */
    /* JADX WARN: Code duplicated, block: B:85:0x018c  */
    /* JADX WARN: Code duplicated, block: B:87:0x019a  */
    /* JADX WARN: Code duplicated, block: B:90:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:97:0x0213  */
    /* JADX WARN: Code duplicated, block: B:99:0x0221  */
    public static final void DownloadResolutionPrompt(@Nullable androidx.compose.ui.e eVar, @Nullable Function0<Unit> function0, @Nullable Function0<Unit> function1, @Nullable Function0<Unit> function2, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        Function0<Unit> function3;
        int i4;
        Function0<Unit> function4;
        int i5;
        int i6;
        Function0<Unit> function5;
        int i7;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final Function0<Unit> function6;
        final Function0<Unit> function7;
        final Function0<Unit> function8;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Function0<Unit> function9;
        Function0<Unit> function10;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        Object objN;
        Object objN2;
        Object objN3;
        n1.m mVarA3 = mVar.A(1658541249);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA3.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                function3 = function0;
                i3 |= mVarA3.P(function3) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function4 = function1;
                    if (mVarA3.P(function4)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        function5 = function2;
                        if (mVarA3.P(function5)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i3 & 1171) != 1170) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA3.e(z, i3 & 1)) {
                        if (i8 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            objN3 = mVarA3.N();
                            if (objN3 == n1.m.a.a()) {
                                objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN3);
                            }
                            function6 = (Function0) objN3;
                        } else {
                            function6 = function3;
                        }
                        if (i4 != 0) {
                            objN2 = mVarA3.N();
                            if (objN2 == n1.m.a.a()) {
                                objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.y0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN2);
                            }
                            function9 = (Function0) objN2;
                        } else {
                            function9 = function4;
                        }
                        if (i6 != 0) {
                            objN = mVarA3.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z0
                                    public final Object invoke() {
                                        return Unit.INSTANCE;
                                    }
                                };
                                mVarA3.G(objN);
                            }
                            function10 = (Function0) objN;
                        } else {
                            function10 = function5;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(1658541249, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPrompt (DownloadResolutionPrompt.kt:50)");
                        }
                        DownloadResolutionPromptDimensions downloadResolutionPromptDimensions = downloadResolutionPromptDimensions(mVarA3, 0);
                        float buttonWidth = downloadResolutionPromptDimensions.getButtonWidth();
                        o0.g gVarD = o0.h.d(downloadResolutionPromptDimensions.getButtonRadius());
                        androidx.compose.foundation.layout.s2 s2VarF = androidx.compose.foundation.layout.p2.f(downloadResolutionPromptDimensions.getButtonHorizontalPadding(), downloadResolutionPromptDimensions.getButtonVerticalPadding());
                        androidx.compose.ui.e eVarO = androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.c(androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT), androidx.compose.ui.graphics.i0.b.k(), o0.h.d(downloadResolutionPromptDimensions.getCardCornerRadius())), downloadResolutionPromptDimensions.getCardPadding(), downloadResolutionPromptDimensions.getCardTopPadding());
                        b2.e.a aVar = b2.e.a;
                        b2.e.b bVarG = aVar.g();
                        androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                        x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.k(), bVarG, mVarA3, 48);
                        iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                        n1.i0 i0VarF = mVarA3.f();
                        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA3, eVarO);
                        z2.g.a aVar2 = z2.g.k0;
                        function0A = aVar2.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A);
                        } else {
                            mVarA3.g();
                        }
                        mVarA = z4.a(mVarA3);
                        z4.b(mVarA, d0VarA, aVar2.e());
                        z4.b(mVarA, i0VarF, aVar2.g());
                        function2B = aVar2.b();
                        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE, aVar2.f());
                        androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                        androidx.compose.ui.e.a aVar3 = androidx.compose.ui.e.a;
                        androidx.compose.ui.e eVarB = g0Var.b(aVar3, aVar.k());
                        x2.d0 d0VarB = androidx.compose.foundation.layout.c3.b(jVar.j(), aVar.i(), mVarA3, 48);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                        n1.i0 i0VarF2 = mVarA3.f();
                        androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarB);
                        function0A2 = aVar2.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        z4.b(mVarA2, d0VarB, aVar2.e());
                        z4.b(mVarA2, i0VarF2, aVar2.g());
                        function2B2 = aVar2.b();
                        if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE2, aVar2.f());
                        androidx.compose.foundation.layout.g3 g3Var = androidx.compose.foundation.layout.g3.a;
                        androidx.compose.ui.e eVar5 = eVar4;
                        androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_download_icon, mVarA3, 0), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), 0, 2, (Object) null), mVarA3, 48, 60);
                        jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_prompt_header, mVarA3, 0)), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar3, downloadResolutionPromptDimensions.getTitleStartPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_TITLE), e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                        mVarA3.i();
                        androidx.compose.ui.e eVarA = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar3, 0.0f, downloadResolutionPromptDimensions.getMediumButtonTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth), downloadResolutionPromptDimensions.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_MEDIUM_BUTTON);
                        i1.r0 r0Var = i1.r0.a;
                        long jA = e3.a.a(R.color.blue_650, mVarA3, 0);
                        int i10 = i1.r0.r;
                        i1.q0 q0VarB = r0Var.b(jA, 0L, 0L, 0L, mVarA3, i10 << 12, 14);
                        ComposableSingletons$DownloadResolutionPromptKt composableSingletons$DownloadResolutionPromptKt = ComposableSingletons$DownloadResolutionPromptKt.INSTANCE;
                        i1.y0.f(function6, eVarA, false, gVarD, q0VarB, (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF, (f0.m) null, composableSingletons$DownloadResolutionPromptKt.m233getLambda$122383833$photopass_release(), mVarA3, ((i3 >> 3) & 14) | 805306368, 356);
                        i1.y0.f(function9, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar3, 0.0f, downloadResolutionPromptDimensions.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth), downloadResolutionPromptDimensions.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_HIGH_BUTTON), false, gVarD, r0Var.b(e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, 0L, mVarA3, i10 << 12, 14), (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF, (f0.m) null, composableSingletons$DownloadResolutionPromptKt.getLambda$896877406$photopass_release(), mVarA3, ((i3 >> 6) & 14) | 805306368, 356);
                        f6.c(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar3, 0.0f, downloadResolutionPromptDimensions.getDividerTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth), downloadResolutionPromptDimensions.getDividerHeight(), e3.a.a(R.color.pp_media_download_prompt_banner_divider, mVarA3, 0), mVarA3, 0, 0);
                        Function0<Unit> function11 = function10;
                        i1.y0.k(function11, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar3, 0.0f, downloadResolutionPromptDimensions.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth), downloadResolutionPromptDimensions.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_CANCEL_BUTTON), false, gVarD, r0Var.u(0L, e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, mVarA3, i10 << 12, 13), (i1.s0) null, androidx.compose.foundation.u.a(downloadResolutionPromptDimensions.getCancelBorderWidth(), e3.a.a(R.color.blue_200, mVarA3, 0)), s2VarF, (f0.m) null, composableSingletons$DownloadResolutionPromptKt.m234getLambda$617746263$photopass_release(), mVarA3, ((i3 >> 9) & 14) | 805306368, 292);
                        mVarA3 = mVarA3;
                        mVarA3.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar3 = eVar5;
                        function7 = function9;
                        function8 = function11;
                    } else {
                        mVarA3.n();
                        eVar3 = eVar2;
                        function6 = function3;
                        function7 = function4;
                        function8 = function5;
                    }
                    w3VarC = mVarA3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a1
                            public final Object invoke(Object obj, Object obj2) {
                                return DownloadResolutionPromptKt.DownloadResolutionPrompt$lambda$4(eVar3, function6, function7, function8, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                function5 = function2;
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA3.e(z, i3 & 1)) {
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        objN3 = mVarA3.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN3);
                        }
                        function6 = (Function0) objN3;
                    } else {
                        function6 = function3;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA3.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.y0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        function9 = (Function0) objN2;
                    } else {
                        function9 = function4;
                    }
                    if (i6 != 0) {
                        objN = mVarA3.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN);
                        }
                        function10 = (Function0) objN;
                    } else {
                        function10 = function5;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1658541249, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPrompt (DownloadResolutionPrompt.kt:50)");
                    }
                    DownloadResolutionPromptDimensions downloadResolutionPromptDimensions2 = downloadResolutionPromptDimensions(mVarA3, 0);
                    float buttonWidth2 = downloadResolutionPromptDimensions2.getButtonWidth();
                    o0.g gVarD2 = o0.h.d(downloadResolutionPromptDimensions2.getButtonRadius());
                    androidx.compose.foundation.layout.s2 s2VarF2 = androidx.compose.foundation.layout.p2.f(downloadResolutionPromptDimensions2.getButtonHorizontalPadding(), downloadResolutionPromptDimensions2.getButtonVerticalPadding());
                    androidx.compose.ui.e eVarO2 = androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.c(androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT), androidx.compose.ui.graphics.i0.b.k(), o0.h.d(downloadResolutionPromptDimensions2.getCardCornerRadius())), downloadResolutionPromptDimensions2.getCardPadding(), downloadResolutionPromptDimensions2.getCardTopPadding());
                    b2.e.a aVar4 = b2.e.a;
                    b2.e.b bVarG2 = aVar4.g();
                    androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
                    x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(jVar2.k(), bVarG2, mVarA3, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF3 = mVarA3.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarO2);
                    z2.g.a aVar5 = z2.g.k0;
                    function0A = aVar5.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarA2, aVar5.e());
                    z4.b(mVarA, i0VarF3, aVar5.g());
                    function2B = aVar5.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE3, aVar5.f());
                    androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                    androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarB2 = g0Var2.b(aVar6, aVar4.k());
                    x2.d0 d0VarB2 = androidx.compose.foundation.layout.c3.b(jVar2.j(), aVar4.i(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF4 = mVarA3.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarB2);
                    function0A2 = aVar5.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarB2, aVar5.e());
                    z4.b(mVarA2, i0VarF4, aVar5.g());
                    function2B2 = aVar5.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE4, aVar5.f());
                    androidx.compose.foundation.layout.g3 g3Var2 = androidx.compose.foundation.layout.g3.a;
                    androidx.compose.ui.e eVar6 = eVar4;
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_download_icon, mVarA3, 0), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), 0, 2, (Object) null), mVarA3, 48, 60);
                    jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_prompt_header, mVarA3, 0)), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar6, downloadResolutionPromptDimensions2.getTitleStartPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_TITLE), e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                    mVarA3.i();
                    androidx.compose.ui.e eVarA2 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar6, 0.0f, downloadResolutionPromptDimensions2.getMediumButtonTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth2), downloadResolutionPromptDimensions2.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_MEDIUM_BUTTON);
                    i1.r0 r0Var2 = i1.r0.a;
                    long jA2 = e3.a.a(R.color.blue_650, mVarA3, 0);
                    int i11 = i1.r0.r;
                    i1.q0 q0VarB2 = r0Var2.b(jA2, 0L, 0L, 0L, mVarA3, i11 << 12, 14);
                    ComposableSingletons$DownloadResolutionPromptKt composableSingletons$DownloadResolutionPromptKt2 = ComposableSingletons$DownloadResolutionPromptKt.INSTANCE;
                    i1.y0.f(function6, eVarA2, false, gVarD2, q0VarB2, (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF2, (f0.m) null, composableSingletons$DownloadResolutionPromptKt2.m233getLambda$122383833$photopass_release(), mVarA3, ((i3 >> 3) & 14) | 805306368, 356);
                    i1.y0.f(function9, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar6, 0.0f, downloadResolutionPromptDimensions2.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth2), downloadResolutionPromptDimensions2.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_HIGH_BUTTON), false, gVarD2, r0Var2.b(e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, 0L, mVarA3, i11 << 12, 14), (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF2, (f0.m) null, composableSingletons$DownloadResolutionPromptKt2.getLambda$896877406$photopass_release(), mVarA3, ((i3 >> 6) & 14) | 805306368, 356);
                    f6.c(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar6, 0.0f, downloadResolutionPromptDimensions2.getDividerTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth2), downloadResolutionPromptDimensions2.getDividerHeight(), e3.a.a(R.color.pp_media_download_prompt_banner_divider, mVarA3, 0), mVarA3, 0, 0);
                    Function0<Unit> function12 = function10;
                    i1.y0.k(function12, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar6, 0.0f, downloadResolutionPromptDimensions2.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth2), downloadResolutionPromptDimensions2.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_CANCEL_BUTTON), false, gVarD2, r0Var2.u(0L, e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, mVarA3, i11 << 12, 13), (i1.s0) null, androidx.compose.foundation.u.a(downloadResolutionPromptDimensions2.getCancelBorderWidth(), e3.a.a(R.color.blue_200, mVarA3, 0)), s2VarF2, (f0.m) null, composableSingletons$DownloadResolutionPromptKt2.m234getLambda$617746263$photopass_release(), mVarA3, ((i3 >> 9) & 14) | 805306368, 292);
                    mVarA3 = mVarA3;
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar6;
                    function7 = function9;
                    function8 = function12;
                } else {
                    mVarA3.n();
                    eVar3 = eVar2;
                    function6 = function3;
                    function7 = function4;
                    function8 = function5;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a1
                        public final Object invoke(Object obj, Object obj2) {
                            return DownloadResolutionPromptKt.DownloadResolutionPrompt$lambda$4(eVar3, function6, function7, function8, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            function4 = function1;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function5 = function2;
                    if (mVarA3.P(function5)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA3.e(z, i3 & 1)) {
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        objN3 = mVarA3.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN3);
                        }
                        function6 = (Function0) objN3;
                    } else {
                        function6 = function3;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA3.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.y0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        function9 = (Function0) objN2;
                    } else {
                        function9 = function4;
                    }
                    if (i6 != 0) {
                        objN = mVarA3.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN);
                        }
                        function10 = (Function0) objN;
                    } else {
                        function10 = function5;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1658541249, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPrompt (DownloadResolutionPrompt.kt:50)");
                    }
                    DownloadResolutionPromptDimensions downloadResolutionPromptDimensions3 = downloadResolutionPromptDimensions(mVarA3, 0);
                    float buttonWidth3 = downloadResolutionPromptDimensions3.getButtonWidth();
                    o0.g gVarD3 = o0.h.d(downloadResolutionPromptDimensions3.getButtonRadius());
                    androidx.compose.foundation.layout.s2 s2VarF3 = androidx.compose.foundation.layout.p2.f(downloadResolutionPromptDimensions3.getButtonHorizontalPadding(), downloadResolutionPromptDimensions3.getButtonVerticalPadding());
                    androidx.compose.ui.e eVarO3 = androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.c(androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT), androidx.compose.ui.graphics.i0.b.k(), o0.h.d(downloadResolutionPromptDimensions3.getCardCornerRadius())), downloadResolutionPromptDimensions3.getCardPadding(), downloadResolutionPromptDimensions3.getCardTopPadding());
                    b2.e.a aVar7 = b2.e.a;
                    b2.e.b bVarG3 = aVar7.g();
                    androidx.compose.foundation.layout.j jVar3 = androidx.compose.foundation.layout.j.a;
                    x2.d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(jVar3.k(), bVarG3, mVarA3, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF5 = mVarA3.f();
                    androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA3, eVarO3);
                    z2.g.a aVar8 = z2.g.k0;
                    function0A = aVar8.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarA3, aVar8.e());
                    z4.b(mVarA, i0VarF5, aVar8.g());
                    function2B = aVar8.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE5, aVar8.f());
                    androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                    androidx.compose.ui.e.a aVar9 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarB3 = g0Var3.b(aVar9, aVar7.k());
                    x2.d0 d0VarB3 = androidx.compose.foundation.layout.c3.b(jVar3.j(), aVar7.i(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF6 = mVarA3.f();
                    androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA3, eVarB3);
                    function0A2 = aVar8.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarB3, aVar8.e());
                    z4.b(mVarA2, i0VarF6, aVar8.g());
                    function2B2 = aVar8.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE6, aVar8.f());
                    androidx.compose.foundation.layout.g3 g3Var3 = androidx.compose.foundation.layout.g3.a;
                    androidx.compose.ui.e eVar7 = eVar4;
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_download_icon, mVarA3, 0), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), 0, 2, (Object) null), mVarA3, 48, 60);
                    jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_prompt_header, mVarA3, 0)), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar9, downloadResolutionPromptDimensions3.getTitleStartPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_TITLE), e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                    mVarA3.i();
                    androidx.compose.ui.e eVarA3 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar9, 0.0f, downloadResolutionPromptDimensions3.getMediumButtonTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth3), downloadResolutionPromptDimensions3.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_MEDIUM_BUTTON);
                    i1.r0 r0Var3 = i1.r0.a;
                    long jA3 = e3.a.a(R.color.blue_650, mVarA3, 0);
                    int i12 = i1.r0.r;
                    i1.q0 q0VarB3 = r0Var3.b(jA3, 0L, 0L, 0L, mVarA3, i12 << 12, 14);
                    ComposableSingletons$DownloadResolutionPromptKt composableSingletons$DownloadResolutionPromptKt3 = ComposableSingletons$DownloadResolutionPromptKt.INSTANCE;
                    i1.y0.f(function6, eVarA3, false, gVarD3, q0VarB3, (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF3, (f0.m) null, composableSingletons$DownloadResolutionPromptKt3.m233getLambda$122383833$photopass_release(), mVarA3, ((i3 >> 3) & 14) | 805306368, 356);
                    i1.y0.f(function9, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar9, 0.0f, downloadResolutionPromptDimensions3.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth3), downloadResolutionPromptDimensions3.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_HIGH_BUTTON), false, gVarD3, r0Var3.b(e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, 0L, mVarA3, i12 << 12, 14), (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF3, (f0.m) null, composableSingletons$DownloadResolutionPromptKt3.getLambda$896877406$photopass_release(), mVarA3, ((i3 >> 6) & 14) | 805306368, 356);
                    f6.c(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar9, 0.0f, downloadResolutionPromptDimensions3.getDividerTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth3), downloadResolutionPromptDimensions3.getDividerHeight(), e3.a.a(R.color.pp_media_download_prompt_banner_divider, mVarA3, 0), mVarA3, 0, 0);
                    Function0<Unit> function13 = function10;
                    i1.y0.k(function13, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar9, 0.0f, downloadResolutionPromptDimensions3.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth3), downloadResolutionPromptDimensions3.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_CANCEL_BUTTON), false, gVarD3, r0Var3.u(0L, e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, mVarA3, i12 << 12, 13), (i1.s0) null, androidx.compose.foundation.u.a(downloadResolutionPromptDimensions3.getCancelBorderWidth(), e3.a.a(R.color.blue_200, mVarA3, 0)), s2VarF3, (f0.m) null, composableSingletons$DownloadResolutionPromptKt3.m234getLambda$617746263$photopass_release(), mVarA3, ((i3 >> 9) & 14) | 805306368, 292);
                    mVarA3 = mVarA3;
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar7;
                    function7 = function9;
                    function8 = function13;
                } else {
                    mVarA3.n();
                    eVar3 = eVar2;
                    function6 = function3;
                    function7 = function4;
                    function8 = function5;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a1
                        public final Object invoke(Object obj, Object obj2) {
                            return DownloadResolutionPromptKt.DownloadResolutionPrompt$lambda$4(eVar3, function6, function7, function8, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function5 = function2;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    objN3 = mVarA3.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    function6 = (Function0) objN3;
                } else {
                    function6 = function3;
                }
                if (i4 != 0) {
                    objN2 = mVarA3.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.y0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    function9 = (Function0) objN2;
                } else {
                    function9 = function4;
                }
                if (i6 != 0) {
                    objN = mVarA3.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN);
                    }
                    function10 = (Function0) objN;
                } else {
                    function10 = function5;
                }
                if (n1.w.P()) {
                    n1.w.Y(1658541249, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPrompt (DownloadResolutionPrompt.kt:50)");
                }
                DownloadResolutionPromptDimensions downloadResolutionPromptDimensions4 = downloadResolutionPromptDimensions(mVarA3, 0);
                float buttonWidth4 = downloadResolutionPromptDimensions4.getButtonWidth();
                o0.g gVarD4 = o0.h.d(downloadResolutionPromptDimensions4.getButtonRadius());
                androidx.compose.foundation.layout.s2 s2VarF4 = androidx.compose.foundation.layout.p2.f(downloadResolutionPromptDimensions4.getButtonHorizontalPadding(), downloadResolutionPromptDimensions4.getButtonVerticalPadding());
                androidx.compose.ui.e eVarO4 = androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.c(androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT), androidx.compose.ui.graphics.i0.b.k(), o0.h.d(downloadResolutionPromptDimensions4.getCardCornerRadius())), downloadResolutionPromptDimensions4.getCardPadding(), downloadResolutionPromptDimensions4.getCardTopPadding());
                b2.e.a aVar10 = b2.e.a;
                b2.e.b bVarG4 = aVar10.g();
                androidx.compose.foundation.layout.j jVar4 = androidx.compose.foundation.layout.j.a;
                x2.d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(jVar4.k(), bVarG4, mVarA3, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF7 = mVarA3.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA3, eVarO4);
                z2.g.a aVar11 = z2.g.k0;
                function0A = aVar11.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarA4, aVar11.e());
                z4.b(mVarA, i0VarF7, aVar11.g());
                function2B = aVar11.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE7, aVar11.f());
                androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
                androidx.compose.ui.e.a aVar12 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarB4 = g0Var4.b(aVar12, aVar10.k());
                x2.d0 d0VarB4 = androidx.compose.foundation.layout.c3.b(jVar4.j(), aVar10.i(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF8 = mVarA3.f();
                androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA3, eVarB4);
                function0A2 = aVar11.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarB4, aVar11.e());
                z4.b(mVarA2, i0VarF8, aVar11.g());
                function2B2 = aVar11.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE8, aVar11.f());
                androidx.compose.foundation.layout.g3 g3Var4 = androidx.compose.foundation.layout.g3.a;
                androidx.compose.ui.e eVar8 = eVar4;
                androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_download_icon, mVarA3, 0), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), 0, 2, (Object) null), mVarA3, 48, 60);
                jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_prompt_header, mVarA3, 0)), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar12, downloadResolutionPromptDimensions4.getTitleStartPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_TITLE), e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                mVarA3.i();
                androidx.compose.ui.e eVarA4 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar12, 0.0f, downloadResolutionPromptDimensions4.getMediumButtonTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth4), downloadResolutionPromptDimensions4.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_MEDIUM_BUTTON);
                i1.r0 r0Var4 = i1.r0.a;
                long jA4 = e3.a.a(R.color.blue_650, mVarA3, 0);
                int i13 = i1.r0.r;
                i1.q0 q0VarB4 = r0Var4.b(jA4, 0L, 0L, 0L, mVarA3, i13 << 12, 14);
                ComposableSingletons$DownloadResolutionPromptKt composableSingletons$DownloadResolutionPromptKt4 = ComposableSingletons$DownloadResolutionPromptKt.INSTANCE;
                i1.y0.f(function6, eVarA4, false, gVarD4, q0VarB4, (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF4, (f0.m) null, composableSingletons$DownloadResolutionPromptKt4.m233getLambda$122383833$photopass_release(), mVarA3, ((i3 >> 3) & 14) | 805306368, 356);
                i1.y0.f(function9, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar12, 0.0f, downloadResolutionPromptDimensions4.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth4), downloadResolutionPromptDimensions4.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_HIGH_BUTTON), false, gVarD4, r0Var4.b(e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, 0L, mVarA3, i13 << 12, 14), (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF4, (f0.m) null, composableSingletons$DownloadResolutionPromptKt4.getLambda$896877406$photopass_release(), mVarA3, ((i3 >> 6) & 14) | 805306368, 356);
                f6.c(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar12, 0.0f, downloadResolutionPromptDimensions4.getDividerTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth4), downloadResolutionPromptDimensions4.getDividerHeight(), e3.a.a(R.color.pp_media_download_prompt_banner_divider, mVarA3, 0), mVarA3, 0, 0);
                Function0<Unit> function14 = function10;
                i1.y0.k(function14, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar12, 0.0f, downloadResolutionPromptDimensions4.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth4), downloadResolutionPromptDimensions4.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_CANCEL_BUTTON), false, gVarD4, r0Var4.u(0L, e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, mVarA3, i13 << 12, 13), (i1.s0) null, androidx.compose.foundation.u.a(downloadResolutionPromptDimensions4.getCancelBorderWidth(), e3.a.a(R.color.blue_200, mVarA3, 0)), s2VarF4, (f0.m) null, composableSingletons$DownloadResolutionPromptKt4.m234getLambda$617746263$photopass_release(), mVarA3, ((i3 >> 9) & 14) | 805306368, 292);
                mVarA3 = mVarA3;
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar8;
                function7 = function9;
                function8 = function14;
            } else {
                mVarA3.n();
                eVar3 = eVar2;
                function6 = function3;
                function7 = function4;
                function8 = function5;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a1
                    public final Object invoke(Object obj, Object obj2) {
                        return DownloadResolutionPromptKt.DownloadResolutionPrompt$lambda$4(eVar3, function6, function7, function8, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function3 = function0;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function4 = function1;
                if (mVarA3.P(function4)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    function5 = function2;
                    if (mVarA3.P(function5)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA3.e(z, i3 & 1)) {
                    if (i8 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        objN3 = mVarA3.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN3);
                        }
                        function6 = (Function0) objN3;
                    } else {
                        function6 = function3;
                    }
                    if (i4 != 0) {
                        objN2 = mVarA3.N();
                        if (objN2 == n1.m.a.a()) {
                            objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.y0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        function9 = (Function0) objN2;
                    } else {
                        function9 = function4;
                    }
                    if (i6 != 0) {
                        objN = mVarA3.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA3.G(objN);
                        }
                        function10 = (Function0) objN;
                    } else {
                        function10 = function5;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(1658541249, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPrompt (DownloadResolutionPrompt.kt:50)");
                    }
                    DownloadResolutionPromptDimensions downloadResolutionPromptDimensions5 = downloadResolutionPromptDimensions(mVarA3, 0);
                    float buttonWidth5 = downloadResolutionPromptDimensions5.getButtonWidth();
                    o0.g gVarD5 = o0.h.d(downloadResolutionPromptDimensions5.getButtonRadius());
                    androidx.compose.foundation.layout.s2 s2VarF5 = androidx.compose.foundation.layout.p2.f(downloadResolutionPromptDimensions5.getButtonHorizontalPadding(), downloadResolutionPromptDimensions5.getButtonVerticalPadding());
                    androidx.compose.ui.e eVarO5 = androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.c(androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT), androidx.compose.ui.graphics.i0.b.k(), o0.h.d(downloadResolutionPromptDimensions5.getCardCornerRadius())), downloadResolutionPromptDimensions5.getCardPadding(), downloadResolutionPromptDimensions5.getCardTopPadding());
                    b2.e.a aVar13 = b2.e.a;
                    b2.e.b bVarG5 = aVar13.g();
                    androidx.compose.foundation.layout.j jVar5 = androidx.compose.foundation.layout.j.a;
                    x2.d0 d0VarA5 = androidx.compose.foundation.layout.c0.a(jVar5.k(), bVarG5, mVarA3, 48);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF9 = mVarA3.f();
                    androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA3, eVarO5);
                    z2.g.a aVar14 = z2.g.k0;
                    function0A = aVar14.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarA5, aVar14.e());
                    z4.b(mVarA, i0VarF9, aVar14.g());
                    function2B = aVar14.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE9, aVar14.f());
                    androidx.compose.foundation.layout.g0 g0Var5 = androidx.compose.foundation.layout.g0.a;
                    androidx.compose.ui.e.a aVar15 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarB5 = g0Var5.b(aVar15, aVar13.k());
                    x2.d0 d0VarB5 = androidx.compose.foundation.layout.c3.b(jVar5.j(), aVar13.i(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    n1.i0 i0VarF10 = mVarA3.f();
                    androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA3, eVarB5);
                    function0A2 = aVar14.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarB5, aVar14.e());
                    z4.b(mVarA2, i0VarF10, aVar14.g());
                    function2B2 = aVar14.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE10, aVar14.f());
                    androidx.compose.foundation.layout.g3 g3Var5 = androidx.compose.foundation.layout.g3.a;
                    androidx.compose.ui.e eVar9 = eVar4;
                    androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_download_icon, mVarA3, 0), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), 0, 2, (Object) null), mVarA3, 48, 60);
                    jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_prompt_header, mVarA3, 0)), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar15, downloadResolutionPromptDimensions5.getTitleStartPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_TITLE), e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                    mVarA3.i();
                    androidx.compose.ui.e eVarA5 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar15, 0.0f, downloadResolutionPromptDimensions5.getMediumButtonTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth5), downloadResolutionPromptDimensions5.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_MEDIUM_BUTTON);
                    i1.r0 r0Var5 = i1.r0.a;
                    long jA5 = e3.a.a(R.color.blue_650, mVarA3, 0);
                    int i14 = i1.r0.r;
                    i1.q0 q0VarB5 = r0Var5.b(jA5, 0L, 0L, 0L, mVarA3, i14 << 12, 14);
                    ComposableSingletons$DownloadResolutionPromptKt composableSingletons$DownloadResolutionPromptKt5 = ComposableSingletons$DownloadResolutionPromptKt.INSTANCE;
                    i1.y0.f(function6, eVarA5, false, gVarD5, q0VarB5, (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF5, (f0.m) null, composableSingletons$DownloadResolutionPromptKt5.m233getLambda$122383833$photopass_release(), mVarA3, ((i3 >> 3) & 14) | 805306368, 356);
                    i1.y0.f(function9, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar15, 0.0f, downloadResolutionPromptDimensions5.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth5), downloadResolutionPromptDimensions5.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_HIGH_BUTTON), false, gVarD5, r0Var5.b(e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, 0L, mVarA3, i14 << 12, 14), (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF5, (f0.m) null, composableSingletons$DownloadResolutionPromptKt5.getLambda$896877406$photopass_release(), mVarA3, ((i3 >> 6) & 14) | 805306368, 356);
                    f6.c(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar15, 0.0f, downloadResolutionPromptDimensions5.getDividerTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth5), downloadResolutionPromptDimensions5.getDividerHeight(), e3.a.a(R.color.pp_media_download_prompt_banner_divider, mVarA3, 0), mVarA3, 0, 0);
                    Function0<Unit> function15 = function10;
                    i1.y0.k(function15, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar15, 0.0f, downloadResolutionPromptDimensions5.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth5), downloadResolutionPromptDimensions5.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_CANCEL_BUTTON), false, gVarD5, r0Var5.u(0L, e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, mVarA3, i14 << 12, 13), (i1.s0) null, androidx.compose.foundation.u.a(downloadResolutionPromptDimensions5.getCancelBorderWidth(), e3.a.a(R.color.blue_200, mVarA3, 0)), s2VarF5, (f0.m) null, composableSingletons$DownloadResolutionPromptKt5.m234getLambda$617746263$photopass_release(), mVarA3, ((i3 >> 9) & 14) | 805306368, 292);
                    mVarA3 = mVarA3;
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar9;
                    function7 = function9;
                    function8 = function15;
                } else {
                    mVarA3.n();
                    eVar3 = eVar2;
                    function6 = function3;
                    function7 = function4;
                    function8 = function5;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a1
                        public final Object invoke(Object obj, Object obj2) {
                            return DownloadResolutionPromptKt.DownloadResolutionPrompt$lambda$4(eVar3, function6, function7, function8, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function5 = function2;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    objN3 = mVarA3.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    function6 = (Function0) objN3;
                } else {
                    function6 = function3;
                }
                if (i4 != 0) {
                    objN2 = mVarA3.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.y0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    function9 = (Function0) objN2;
                } else {
                    function9 = function4;
                }
                if (i6 != 0) {
                    objN = mVarA3.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN);
                    }
                    function10 = (Function0) objN;
                } else {
                    function10 = function5;
                }
                if (n1.w.P()) {
                    n1.w.Y(1658541249, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPrompt (DownloadResolutionPrompt.kt:50)");
                }
                DownloadResolutionPromptDimensions downloadResolutionPromptDimensions6 = downloadResolutionPromptDimensions(mVarA3, 0);
                float buttonWidth6 = downloadResolutionPromptDimensions6.getButtonWidth();
                o0.g gVarD6 = o0.h.d(downloadResolutionPromptDimensions6.getButtonRadius());
                androidx.compose.foundation.layout.s2 s2VarF6 = androidx.compose.foundation.layout.p2.f(downloadResolutionPromptDimensions6.getButtonHorizontalPadding(), downloadResolutionPromptDimensions6.getButtonVerticalPadding());
                androidx.compose.ui.e eVarO6 = androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.c(androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT), androidx.compose.ui.graphics.i0.b.k(), o0.h.d(downloadResolutionPromptDimensions6.getCardCornerRadius())), downloadResolutionPromptDimensions6.getCardPadding(), downloadResolutionPromptDimensions6.getCardTopPadding());
                b2.e.a aVar16 = b2.e.a;
                b2.e.b bVarG6 = aVar16.g();
                androidx.compose.foundation.layout.j jVar6 = androidx.compose.foundation.layout.j.a;
                x2.d0 d0VarA6 = androidx.compose.foundation.layout.c0.a(jVar6.k(), bVarG6, mVarA3, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF11 = mVarA3.f();
                androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA3, eVarO6);
                z2.g.a aVar17 = z2.g.k0;
                function0A = aVar17.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarA6, aVar17.e());
                z4.b(mVarA, i0VarF11, aVar17.g());
                function2B = aVar17.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE11, aVar17.f());
                androidx.compose.foundation.layout.g0 g0Var6 = androidx.compose.foundation.layout.g0.a;
                androidx.compose.ui.e.a aVar18 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarB6 = g0Var6.b(aVar18, aVar16.k());
                x2.d0 d0VarB6 = androidx.compose.foundation.layout.c3.b(jVar6.j(), aVar16.i(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF12 = mVarA3.f();
                androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA3, eVarB6);
                function0A2 = aVar17.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarB6, aVar17.e());
                z4.b(mVarA2, i0VarF12, aVar17.g());
                function2B2 = aVar17.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE12, aVar17.f());
                androidx.compose.foundation.layout.g3 g3Var6 = androidx.compose.foundation.layout.g3.a;
                androidx.compose.ui.e eVar10 = eVar4;
                androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_download_icon, mVarA3, 0), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), 0, 2, (Object) null), mVarA3, 48, 60);
                jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_prompt_header, mVarA3, 0)), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar18, downloadResolutionPromptDimensions6.getTitleStartPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_TITLE), e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                mVarA3.i();
                androidx.compose.ui.e eVarA6 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar18, 0.0f, downloadResolutionPromptDimensions6.getMediumButtonTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth6), downloadResolutionPromptDimensions6.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_MEDIUM_BUTTON);
                i1.r0 r0Var6 = i1.r0.a;
                long jA6 = e3.a.a(R.color.blue_650, mVarA3, 0);
                int i15 = i1.r0.r;
                i1.q0 q0VarB6 = r0Var6.b(jA6, 0L, 0L, 0L, mVarA3, i15 << 12, 14);
                ComposableSingletons$DownloadResolutionPromptKt composableSingletons$DownloadResolutionPromptKt6 = ComposableSingletons$DownloadResolutionPromptKt.INSTANCE;
                i1.y0.f(function6, eVarA6, false, gVarD6, q0VarB6, (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF6, (f0.m) null, composableSingletons$DownloadResolutionPromptKt6.m233getLambda$122383833$photopass_release(), mVarA3, ((i3 >> 3) & 14) | 805306368, 356);
                i1.y0.f(function9, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar18, 0.0f, downloadResolutionPromptDimensions6.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth6), downloadResolutionPromptDimensions6.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_HIGH_BUTTON), false, gVarD6, r0Var6.b(e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, 0L, mVarA3, i15 << 12, 14), (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF6, (f0.m) null, composableSingletons$DownloadResolutionPromptKt6.getLambda$896877406$photopass_release(), mVarA3, ((i3 >> 6) & 14) | 805306368, 356);
                f6.c(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar18, 0.0f, downloadResolutionPromptDimensions6.getDividerTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth6), downloadResolutionPromptDimensions6.getDividerHeight(), e3.a.a(R.color.pp_media_download_prompt_banner_divider, mVarA3, 0), mVarA3, 0, 0);
                Function0<Unit> function16 = function10;
                i1.y0.k(function16, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar18, 0.0f, downloadResolutionPromptDimensions6.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth6), downloadResolutionPromptDimensions6.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_CANCEL_BUTTON), false, gVarD6, r0Var6.u(0L, e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, mVarA3, i15 << 12, 13), (i1.s0) null, androidx.compose.foundation.u.a(downloadResolutionPromptDimensions6.getCancelBorderWidth(), e3.a.a(R.color.blue_200, mVarA3, 0)), s2VarF6, (f0.m) null, composableSingletons$DownloadResolutionPromptKt6.m234getLambda$617746263$photopass_release(), mVarA3, ((i3 >> 9) & 14) | 805306368, 292);
                mVarA3 = mVarA3;
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar10;
                function7 = function9;
                function8 = function16;
            } else {
                mVarA3.n();
                eVar3 = eVar2;
                function6 = function3;
                function7 = function4;
                function8 = function5;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a1
                    public final Object invoke(Object obj, Object obj2) {
                        return DownloadResolutionPromptKt.DownloadResolutionPrompt$lambda$4(eVar3, function6, function7, function8, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function4 = function1;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                function5 = function2;
                if (mVarA3.P(function5)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i3 & 1)) {
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    objN3 = mVarA3.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    function6 = (Function0) objN3;
                } else {
                    function6 = function3;
                }
                if (i4 != 0) {
                    objN2 = mVarA3.N();
                    if (objN2 == n1.m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.y0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    function9 = (Function0) objN2;
                } else {
                    function9 = function4;
                }
                if (i6 != 0) {
                    objN = mVarA3.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA3.G(objN);
                    }
                    function10 = (Function0) objN;
                } else {
                    function10 = function5;
                }
                if (n1.w.P()) {
                    n1.w.Y(1658541249, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPrompt (DownloadResolutionPrompt.kt:50)");
                }
                DownloadResolutionPromptDimensions downloadResolutionPromptDimensions7 = downloadResolutionPromptDimensions(mVarA3, 0);
                float buttonWidth7 = downloadResolutionPromptDimensions7.getButtonWidth();
                o0.g gVarD7 = o0.h.d(downloadResolutionPromptDimensions7.getButtonRadius());
                androidx.compose.foundation.layout.s2 s2VarF7 = androidx.compose.foundation.layout.p2.f(downloadResolutionPromptDimensions7.getButtonHorizontalPadding(), downloadResolutionPromptDimensions7.getButtonVerticalPadding());
                androidx.compose.ui.e eVarO7 = androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.c(androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT), androidx.compose.ui.graphics.i0.b.k(), o0.h.d(downloadResolutionPromptDimensions7.getCardCornerRadius())), downloadResolutionPromptDimensions7.getCardPadding(), downloadResolutionPromptDimensions7.getCardTopPadding());
                b2.e.a aVar19 = b2.e.a;
                b2.e.b bVarG7 = aVar19.g();
                androidx.compose.foundation.layout.j jVar7 = androidx.compose.foundation.layout.j.a;
                x2.d0 d0VarA7 = androidx.compose.foundation.layout.c0.a(jVar7.k(), bVarG7, mVarA3, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF13 = mVarA3.f();
                androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA3, eVarO7);
                z2.g.a aVar110 = z2.g.k0;
                function0A = aVar110.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarA7, aVar110.e());
                z4.b(mVarA, i0VarF13, aVar110.g());
                function2B = aVar110.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE13, aVar110.f());
                androidx.compose.foundation.layout.g0 g0Var7 = androidx.compose.foundation.layout.g0.a;
                androidx.compose.ui.e.a aVar111 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarB7 = g0Var7.b(aVar111, aVar19.k());
                x2.d0 d0VarB7 = androidx.compose.foundation.layout.c3.b(jVar7.j(), aVar19.i(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                n1.i0 i0VarF14 = mVarA3.f();
                androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA3, eVarB7);
                function0A2 = aVar110.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarB7, aVar110.e());
                z4.b(mVarA2, i0VarF14, aVar110.g());
                function2B2 = aVar110.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE14, aVar110.f());
                androidx.compose.foundation.layout.g3 g3Var7 = androidx.compose.foundation.layout.g3.a;
                androidx.compose.ui.e eVar11 = eVar4;
                androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_download_icon, mVarA3, 0), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), 0, 2, (Object) null), mVarA3, 48, 60);
                jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_prompt_header, mVarA3, 0)), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar111, downloadResolutionPromptDimensions7.getTitleStartPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_TITLE), e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                mVarA3.i();
                androidx.compose.ui.e eVarA7 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar111, 0.0f, downloadResolutionPromptDimensions7.getMediumButtonTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth7), downloadResolutionPromptDimensions7.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_MEDIUM_BUTTON);
                i1.r0 r0Var7 = i1.r0.a;
                long jA7 = e3.a.a(R.color.blue_650, mVarA3, 0);
                int i16 = i1.r0.r;
                i1.q0 q0VarB7 = r0Var7.b(jA7, 0L, 0L, 0L, mVarA3, i16 << 12, 14);
                ComposableSingletons$DownloadResolutionPromptKt composableSingletons$DownloadResolutionPromptKt7 = ComposableSingletons$DownloadResolutionPromptKt.INSTANCE;
                i1.y0.f(function6, eVarA7, false, gVarD7, q0VarB7, (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF7, (f0.m) null, composableSingletons$DownloadResolutionPromptKt7.m233getLambda$122383833$photopass_release(), mVarA3, ((i3 >> 3) & 14) | 805306368, 356);
                i1.y0.f(function9, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar111, 0.0f, downloadResolutionPromptDimensions7.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth7), downloadResolutionPromptDimensions7.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_HIGH_BUTTON), false, gVarD7, r0Var7.b(e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, 0L, mVarA3, i16 << 12, 14), (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF7, (f0.m) null, composableSingletons$DownloadResolutionPromptKt7.getLambda$896877406$photopass_release(), mVarA3, ((i3 >> 6) & 14) | 805306368, 356);
                f6.c(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar111, 0.0f, downloadResolutionPromptDimensions7.getDividerTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth7), downloadResolutionPromptDimensions7.getDividerHeight(), e3.a.a(R.color.pp_media_download_prompt_banner_divider, mVarA3, 0), mVarA3, 0, 0);
                Function0<Unit> function17 = function10;
                i1.y0.k(function17, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar111, 0.0f, downloadResolutionPromptDimensions7.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth7), downloadResolutionPromptDimensions7.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_CANCEL_BUTTON), false, gVarD7, r0Var7.u(0L, e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, mVarA3, i16 << 12, 13), (i1.s0) null, androidx.compose.foundation.u.a(downloadResolutionPromptDimensions7.getCancelBorderWidth(), e3.a.a(R.color.blue_200, mVarA3, 0)), s2VarF7, (f0.m) null, composableSingletons$DownloadResolutionPromptKt7.m234getLambda$617746263$photopass_release(), mVarA3, ((i3 >> 9) & 14) | 805306368, 292);
                mVarA3 = mVarA3;
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar11;
                function7 = function9;
                function8 = function17;
            } else {
                mVarA3.n();
                eVar3 = eVar2;
                function6 = function3;
                function7 = function4;
                function8 = function5;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a1
                    public final Object invoke(Object obj, Object obj2) {
                        return DownloadResolutionPromptKt.DownloadResolutionPrompt$lambda$4(eVar3, function6, function7, function8, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function5 = function2;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i3 & 1)) {
            if (i8 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i9 != 0) {
                objN3 = mVarA3.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.v0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN3);
                }
                function6 = (Function0) objN3;
            } else {
                function6 = function3;
            }
            if (i4 != 0) {
                objN2 = mVarA3.N();
                if (objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.y0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN2);
                }
                function9 = (Function0) objN2;
            } else {
                function9 = function4;
            }
            if (i6 != 0) {
                objN = mVarA3.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.z0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA3.G(objN);
                }
                function10 = (Function0) objN;
            } else {
                function10 = function5;
            }
            if (n1.w.P()) {
                n1.w.Y(1658541249, i3, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPrompt (DownloadResolutionPrompt.kt:50)");
            }
            DownloadResolutionPromptDimensions downloadResolutionPromptDimensions8 = downloadResolutionPromptDimensions(mVarA3, 0);
            float buttonWidth8 = downloadResolutionPromptDimensions8.getButtonWidth();
            o0.g gVarD8 = o0.h.d(downloadResolutionPromptDimensions8.getButtonRadius());
            androidx.compose.foundation.layout.s2 s2VarF8 = androidx.compose.foundation.layout.p2.f(downloadResolutionPromptDimensions8.getButtonHorizontalPadding(), downloadResolutionPromptDimensions8.getButtonVerticalPadding());
            androidx.compose.ui.e eVarO8 = androidx.compose.foundation.layout.p2.o(androidx.compose.foundation.h.c(androidx.compose.ui.platform.x2.a(eVar4, DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT), androidx.compose.ui.graphics.i0.b.k(), o0.h.d(downloadResolutionPromptDimensions8.getCardCornerRadius())), downloadResolutionPromptDimensions8.getCardPadding(), downloadResolutionPromptDimensions8.getCardTopPadding());
            b2.e.a aVar112 = b2.e.a;
            b2.e.b bVarG8 = aVar112.g();
            androidx.compose.foundation.layout.j jVar8 = androidx.compose.foundation.layout.j.a;
            x2.d0 d0VarA8 = androidx.compose.foundation.layout.c0.a(jVar8.k(), bVarG8, mVarA3, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF15 = mVarA3.f();
            androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA3, eVarO8);
            z2.g.a aVar113 = z2.g.k0;
            function0A = aVar113.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = z4.a(mVarA3);
            z4.b(mVarA, d0VarA8, aVar113.e());
            z4.b(mVarA, i0VarF15, aVar113.g());
            function2B = aVar113.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE15, aVar113.f());
            androidx.compose.foundation.layout.g0 g0Var8 = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e.a aVar114 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarB8 = g0Var8.b(aVar114, aVar112.k());
            x2.d0 d0VarB8 = androidx.compose.foundation.layout.c3.b(jVar8.j(), aVar112.i(), mVarA3, 48);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
            n1.i0 i0VarF16 = mVarA3.f();
            androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA3, eVarB8);
            function0A2 = aVar113.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A2);
            } else {
                mVarA3.g();
            }
            mVarA2 = z4.a(mVarA3);
            z4.b(mVarA2, d0VarB8, aVar113.e());
            z4.b(mVarA2, i0VarF16, aVar113.g());
            function2B2 = aVar113.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE16, aVar113.f());
            androidx.compose.foundation.layout.g3 g3Var8 = androidx.compose.foundation.layout.g3.a;
            androidx.compose.ui.e eVar12 = eVar4;
            androidx.compose.foundation.d1.c(e3.d.c(R.drawable.ic_download_icon, mVarA3, 0), (String) null, (androidx.compose.ui.e) null, (b2.e) null, (x2.h) null, 0.0f, androidx.compose.ui.graphics.j0.a.b(androidx.compose.ui.graphics.j0.b, e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), 0, 2, (Object) null), mVarA3, 48, 60);
            jg.j(PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(e3.h.a(R.string.detail_view_download_prompt_header, mVarA3, 0)), androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.p2.r(aVar114, downloadResolutionPromptDimensions8.getTitleStartPadding(), 0.0f, 0.0f, 0.0f, 14, (Object) null), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_TITLE), e3.a.a(R.color.pp_toolbar_title_text_color, mVarA3, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
            mVarA3.i();
            androidx.compose.ui.e eVarA8 = androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar114, 0.0f, downloadResolutionPromptDimensions8.getMediumButtonTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth8), downloadResolutionPromptDimensions8.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_MEDIUM_BUTTON);
            i1.r0 r0Var8 = i1.r0.a;
            long jA8 = e3.a.a(R.color.blue_650, mVarA3, 0);
            int i17 = i1.r0.r;
            i1.q0 q0VarB8 = r0Var8.b(jA8, 0L, 0L, 0L, mVarA3, i17 << 12, 14);
            ComposableSingletons$DownloadResolutionPromptKt composableSingletons$DownloadResolutionPromptKt8 = ComposableSingletons$DownloadResolutionPromptKt.INSTANCE;
            i1.y0.f(function6, eVarA8, false, gVarD8, q0VarB8, (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF8, (f0.m) null, composableSingletons$DownloadResolutionPromptKt8.m233getLambda$122383833$photopass_release(), mVarA3, ((i3 >> 3) & 14) | 805306368, 356);
            i1.y0.f(function9, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar114, 0.0f, downloadResolutionPromptDimensions8.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth8), downloadResolutionPromptDimensions8.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_HIGH_BUTTON), false, gVarD8, r0Var8.b(e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, 0L, mVarA3, i17 << 12, 14), (i1.s0) null, (androidx.compose.foundation.t) null, s2VarF8, (f0.m) null, composableSingletons$DownloadResolutionPromptKt8.getLambda$896877406$photopass_release(), mVarA3, ((i3 >> 6) & 14) | 805306368, 356);
            f6.c(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar114, 0.0f, downloadResolutionPromptDimensions8.getDividerTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth8), downloadResolutionPromptDimensions8.getDividerHeight(), e3.a.a(R.color.pp_media_download_prompt_banner_divider, mVarA3, 0), mVarA3, 0, 0);
            Function0<Unit> function18 = function10;
            i1.y0.k(function18, androidx.compose.ui.platform.x2.a(androidx.compose.foundation.layout.i3.i(androidx.compose.foundation.layout.i3.w(androidx.compose.foundation.layout.p2.r(aVar114, 0.0f, downloadResolutionPromptDimensions8.getNormalTopPadding(), 0.0f, 0.0f, 13, (Object) null), buttonWidth8), downloadResolutionPromptDimensions8.getButtonHeight()), DetailViewTestTags.DOWNLOAD_RESOLUTION_PROMPT_CANCEL_BUTTON), false, gVarD8, r0Var8.u(0L, e3.a.a(R.color.blue_650, mVarA3, 0), 0L, 0L, mVarA3, i17 << 12, 13), (i1.s0) null, androidx.compose.foundation.u.a(downloadResolutionPromptDimensions8.getCancelBorderWidth(), e3.a.a(R.color.blue_200, mVarA3, 0)), s2VarF8, (f0.m) null, composableSingletons$DownloadResolutionPromptKt8.m234getLambda$617746263$photopass_release(), mVarA3, ((i3 >> 9) & 14) | 805306368, 292);
            mVarA3 = mVarA3;
            mVarA3.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar12;
            function7 = function9;
            function8 = function18;
        } else {
            mVarA3.n();
            eVar3 = eVar2;
            function6 = function3;
            function7 = function4;
            function8 = function5;
        }
        w3VarC = mVarA3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.a1
                public final Object invoke(Object obj, Object obj2) {
                    return DownloadResolutionPromptKt.DownloadResolutionPrompt$lambda$4(eVar3, function6, function7, function8, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DownloadResolutionPrompt$lambda$4(androidx.compose.ui.e eVar, Function0 function0, Function0 function1, Function0 function2, int i, int i2, n1.m mVar, int i3) {
        DownloadResolutionPrompt(eVar, function0, function1, function2, mVar, n1.b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void DownloadResolutionPromptPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-28725814);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-28725814, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.DownloadResolutionPromptPreview (DownloadResolutionPrompt.kt:247)");
            }
            androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(androidx.compose.ui.e.a, androidx.compose.ui.graphics.i0.b.d(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.a.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarD);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            DownloadResolutionPrompt(null, null, null, null, mVarA, 0, 15);
            mVarA.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.photopasslib.gallery.detail.ui.composables.c1
                public final Object invoke(Object obj, Object obj2) {
                    return DownloadResolutionPromptKt.DownloadResolutionPromptPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DownloadResolutionPromptPreview$lambda$1(int i, n1.m mVar, int i2) {
        DownloadResolutionPromptPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final DownloadResolutionPromptDimensions downloadResolutionPromptDimensions(n1.m mVar, int i) {
        if (n1.w.P()) {
            n1.w.Y(-1008702184, i, -1, "com.disney.wdpro.photopasslib.gallery.detail.ui.composables.downloadResolutionPromptDimensions (DownloadResolutionPrompt.kt:241)");
        }
        Object objN = mVar.N();
        if (objN == n1.m.a.a()) {
            objN = new DownloadResolutionPromptPortraitDimensions();
            mVar.G(objN);
        }
        DownloadResolutionPromptPortraitDimensions downloadResolutionPromptPortraitDimensions = (DownloadResolutionPromptPortraitDimensions) objN;
        if (n1.w.P()) {
            n1.w.X();
        }
        return downloadResolutionPromptPortraitDimensions;
    }
}
