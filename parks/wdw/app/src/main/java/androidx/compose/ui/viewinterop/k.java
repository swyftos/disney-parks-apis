package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentContainerView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.n0;
import androidx.fragment.app.z0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.w;
import p008n1.w3;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u008b\u0001\u0010\u0012\u001a\u00020\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002K\u0010\u000b\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\u0019\b\u0002\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aÃ\u0001\u0010\u0016\u001a\u00020\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002K\u0010\u000b\u001aG\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\r\u001a\u00020\f2\u001b\b\u0002\u0010\u0014\u001a\u0015\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0002\b\u00102\u0019\b\u0002\u0010\u0015\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\b\u00102\u0019\b\u0002\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\b\u0010H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a%\u0010\u001a\u001a\u00020\u000f\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00182\u0006\u0010\u0019\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001d\u0010\u001c\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a+\u0010!\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u00072\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lz9/a;", "T", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Lkotlin/ParameterName;", "name", "inflater", "Landroid/view/ViewGroup;", "parent", "", "attachToParent", "factory", "Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "update", "l", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "onReset", "onRelease", "k", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "Landroid/view/View;", "binding", "y", "(Landroid/view/View;Lz9/a;)V", "x", "(Landroid/view/View;)Lz9/a;", "viewGroup", "Landroidx/fragment/app/FragmentContainerView;", "action", "w", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V", "ui-viewbinding_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidViewBinding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidViewBinding.kt\nandroidx/compose/ui/viewinterop/AndroidViewBindingKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 6 FragmentManager.kt\nandroidx/fragment/app/FragmentManagerKt\n*L\n1#1,218:1\n1282#2,6:219\n1282#2,6:225\n1282#2,6:231\n1282#2,6:238\n1282#2,6:245\n1282#2,6:252\n1282#2,6:258\n1282#2,6:264\n75#3:237\n75#3:244\n1#4:251\n55#5,4:270\n48#6,11:274\n*S KotlinDebug\n*F\n+ 1 AndroidViewBinding.kt\nandroidx/compose/ui/viewinterop/AndroidViewBindingKt\n*L\n77#1:219,6\n147#1:225,6\n148#1:231,6\n155#1:238,6\n166#1:245,6\n174#1:252,6\n175#1:258,6\n195#1:264,6\n150#1:237\n164#1:244\n211#1:270,4\n190#1:274,11\n*E\n"})
public final class k {
    /* JADX WARN: Code duplicated, block: B:100:0x0144  */
    /* JADX WARN: Code duplicated, block: B:103:0x0150  */
    /* JADX WARN: Code duplicated, block: B:105:0x015a  */
    /* JADX WARN: Code duplicated, block: B:107:0x016a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0172  */
    /* JADX WARN: Code duplicated, block: B:113:0x0183  */
    /* JADX WARN: Code duplicated, block: B:114:0x0186  */
    /* JADX WARN: Code duplicated, block: B:117:0x0198  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:122:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:125:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:127:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:130:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:136:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:138:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0044  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x004d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x0068  */
    /* JADX WARN: Code duplicated, block: B:43:0x0070  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:48:0x007a  */
    /* JADX WARN: Code duplicated, block: B:50:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0083  */
    /* JADX WARN: Code duplicated, block: B:54:0x008b  */
    /* JADX WARN: Code duplicated, block: B:55:0x008e  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00af  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:79:0x00df  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:86:0x010a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0130  */
    /* JADX WARN: Code duplicated, block: B:95:0x0133  */
    /* JADX WARN: Code duplicated, block: B:98:0x013c  */
    public static final <T extends z9.a> void k(@NotNull final Function3<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends T> function3, @Nullable androidx.compose.ui.e eVar, @Nullable Function1<? super T, Unit> function1, @Nullable Function1<? super T, Unit> function2, @Nullable Function1<? super T, Unit> function4, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        int i10;
        int i11;
        Function1<? super T, Unit> function5;
        int i12;
        int i13;
        final Function1<? super T, Unit> function6;
        int i14;
        boolean z5;
        final Function1<? super T, Unit> function7;
        final androidx.compose.ui.e eVar3;
        final Function1<? super T, Unit> function8;
        final Function1<? super T, Unit> function9;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Function1 function10;
        final Function1<? super T, Unit> function11;
        final Function1<? super T, Unit> function12;
        View view;
        boolean zChanged;
        Object objN;
        final Fragment fragment;
        final Context context;
        boolean z6;
        boolean z7;
        Object objN2;
        boolean zChanged2;
        Object objN3;
        boolean z8;
        boolean zP;
        Object objN4;
        boolean z9;
        Object objN5;
        Object objN6;
        Object objN7;
        p008n1.m mVarA = mVar.A(509101952);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.P(function3) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i15 = i7 & 2;
        if (i15 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    if (mVarA.P(function1)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 8;
                if (i11 != 0) {
                    if ((i6 & 3072) == 0) {
                        function5 = function2;
                        if (mVarA.P(function5)) {
                            i12 = 2048;
                        } else {
                            i12 = 1024;
                        }
                        i8 |= i12;
                    }
                    i13 = i7 & 16;
                    if (i13 != 0) {
                        if ((i6 & 24576) == 0) {
                            function6 = function4;
                            if (mVarA.P(function6)) {
                                i14 = 16384;
                            } else {
                                i14 = 8192;
                            }
                            i8 |= i14;
                        }
                        if ((i8 & 9363) != 9362) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i8 & 1)) {
                            if (i15 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            function10 = null;
                            if (i9 != 0) {
                                function11 = null;
                            } else {
                                function11 = function1;
                            }
                            if (i11 != 0) {
                                objN7 = mVarA.N();
                                if (objN7 == p008n1.m.INSTANCE.a()) {
                                    objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                                        public final Object invoke(Object obj) {
                                            return k.u((z9.a) obj);
                                        }
                                    };
                                    mVarA.G(objN7);
                                }
                                function12 = (Function1) objN7;
                            } else {
                                function12 = function5;
                            }
                            if (i13 != 0) {
                                objN6 = mVarA.N();
                                if (objN6 == p008n1.m.INSTANCE.a()) {
                                    objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                                        public final Object invoke(Object obj) {
                                            return k.v((z9.a) obj);
                                        }
                                    };
                                    mVarA.G(objN6);
                                }
                                function6 = (Function1) objN6;
                            }
                            if (w.P()) {
                                w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                            }
                            view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                            zChanged = mVarA.changed(view);
                            objN = mVarA.N();
                            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                                try {
                                    objN = z0.a(view);
                                } catch (IllegalStateException unused) {
                                    objN = null;
                                }
                                mVarA.G(objN);
                            }
                            fragment = (Fragment) objN;
                            context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                            boolean zP2 = mVarA.P(fragment);
                            if ((i8 & 14) == 4) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            z7 = z6 | zP2;
                            objN2 = mVarA.N();
                            if (z7 || objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                                    public final Object invoke(Object obj) {
                                        return k.n(fragment, function3, (Context) obj);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            Function1 function13 = (Function1) objN2;
                            if (function11 == null) {
                                mVarA.s(1128086696);
                            } else {
                                mVarA.s(1128086697);
                                zChanged2 = mVarA.changed(function11);
                                objN3 = mVarA.N();
                                if (zChanged2 || objN3 == p008n1.m.INSTANCE.a()) {
                                    objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                        public final Object invoke(Object obj) {
                                            return k.o(function11, (View) obj);
                                        }
                                    };
                                    mVarA.G(objN3);
                                }
                                function10 = (Function1) objN3;
                            }
                            mVarA.q();
                            if ((i8 & 7168) == 2048) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            zP = z8 | mVarA.P(fragment) | mVarA.P(context);
                            objN4 = mVarA.N();
                            if (zP || objN4 == p008n1.m.INSTANCE.a()) {
                                objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                                    public final Object invoke(Object obj) {
                                        return k.p(function12, fragment, context, (View) obj);
                                    }
                                };
                                mVarA.G(objN4);
                            }
                            Function1 function14 = (Function1) objN4;
                            z9 = (57344 & i8) == 16384;
                            objN5 = mVarA.N();
                            if (z9 || objN5 == p008n1.m.INSTANCE.a()) {
                                objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                                    public final Object invoke(Object obj) {
                                        return k.s(function6, (View) obj);
                                    }
                                };
                                mVarA.G(objN5);
                            }
                            Function1<? super T, Unit> function15 = function12;
                            o.a(function13, eVar4, function10, function14, (Function1) objN5, mVarA, i8 & 112, 0);
                            if (w.P()) {
                                w.X();
                            }
                            function8 = function15;
                            function7 = function11;
                            eVar3 = eVar4;
                        } else {
                            mVarA.n();
                            function7 = function1;
                            eVar3 = eVar2;
                            function8 = function5;
                        }
                        function9 = function6;
                        w3VarC = mVarA.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                                public final Object invoke(Object obj, Object obj2) {
                                    return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 24576;
                    function6 = function4;
                    if ((i8 & 9363) != 9362) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        function10 = null;
                        if (i9 != 0) {
                            function11 = null;
                        } else {
                            function11 = function1;
                        }
                        if (i11 != 0) {
                            objN7 = mVarA.N();
                            if (objN7 == p008n1.m.INSTANCE.a()) {
                                objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                                    public final Object invoke(Object obj) {
                                        return k.u((z9.a) obj);
                                    }
                                };
                                mVarA.G(objN7);
                            }
                            function12 = (Function1) objN7;
                        } else {
                            function12 = function5;
                        }
                        if (i13 != 0) {
                            objN6 = mVarA.N();
                            if (objN6 == p008n1.m.INSTANCE.a()) {
                                objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                                    public final Object invoke(Object obj) {
                                        return k.v((z9.a) obj);
                                    }
                                };
                                mVarA.G(objN6);
                            }
                            function6 = (Function1) objN6;
                        }
                        if (w.P()) {
                            w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                        }
                        view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                        zChanged = mVarA.changed(view);
                        objN = mVarA.N();
                        if (zChanged) {
                            objN = z0.a(view);
                            mVarA.G(objN);
                        } else {
                            objN = z0.a(view);
                            mVarA.G(objN);
                        }
                        fragment = (Fragment) objN;
                        context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                        boolean zP3 = mVarA.P(fragment);
                        if ((i8 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = z6 | zP3;
                        objN2 = mVarA.N();
                        if (z7) {
                            objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                                public final Object invoke(Object obj) {
                                    return k.n(fragment, function3, (Context) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                                public final Object invoke(Object obj) {
                                    return k.n(fragment, function3, (Context) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        Function1 function16 = (Function1) objN2;
                        if (function11 == null) {
                            mVarA.s(1128086696);
                        } else {
                            mVarA.s(1128086697);
                            zChanged2 = mVarA.changed(function11);
                            objN3 = mVarA.N();
                            if (zChanged2) {
                                objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                    public final Object invoke(Object obj) {
                                        return k.o(function11, (View) obj);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                    public final Object invoke(Object obj) {
                                        return k.o(function11, (View) obj);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            function10 = (Function1) objN3;
                        }
                        mVarA.q();
                        if ((i8 & 7168) == 2048) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zP = z8 | mVarA.P(fragment) | mVarA.P(context);
                        objN4 = mVarA.N();
                        if (zP) {
                            objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                                public final Object invoke(Object obj) {
                                    return k.p(function12, fragment, context, (View) obj);
                                }
                            };
                            mVarA.G(objN4);
                        } else {
                            objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                                public final Object invoke(Object obj) {
                                    return k.p(function12, fragment, context, (View) obj);
                                }
                            };
                            mVarA.G(objN4);
                        }
                        Function1 function17 = (Function1) objN4;
                        if ((57344 & i8) == 16384) {
                        }
                        objN5 = mVarA.N();
                        if (z9) {
                            objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                                public final Object invoke(Object obj) {
                                    return k.s(function6, (View) obj);
                                }
                            };
                            mVarA.G(objN5);
                        } else {
                            objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                                public final Object invoke(Object obj) {
                                    return k.s(function6, (View) obj);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        Function1<? super T, Unit> function18 = function12;
                        o.a(function16, eVar4, function10, function17, (Function1) objN5, mVarA, i8 & 112, 0);
                        if (w.P()) {
                            w.X();
                        }
                        function8 = function18;
                        function7 = function11;
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        function7 = function1;
                        eVar3 = eVar2;
                        function8 = function5;
                    }
                    function9 = function6;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                            public final Object invoke(Object obj, Object obj2) {
                                return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 3072;
                function5 = function2;
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        function6 = function4;
                        if (mVarA.P(function6)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i8 & 9363) != 9362) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        function10 = null;
                        if (i9 != 0) {
                            function11 = null;
                        } else {
                            function11 = function1;
                        }
                        if (i11 != 0) {
                            objN7 = mVarA.N();
                            if (objN7 == p008n1.m.INSTANCE.a()) {
                                objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                                    public final Object invoke(Object obj) {
                                        return k.u((z9.a) obj);
                                    }
                                };
                                mVarA.G(objN7);
                            }
                            function12 = (Function1) objN7;
                        } else {
                            function12 = function5;
                        }
                        if (i13 != 0) {
                            objN6 = mVarA.N();
                            if (objN6 == p008n1.m.INSTANCE.a()) {
                                objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                                    public final Object invoke(Object obj) {
                                        return k.v((z9.a) obj);
                                    }
                                };
                                mVarA.G(objN6);
                            }
                            function6 = (Function1) objN6;
                        }
                        if (w.P()) {
                            w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                        }
                        view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                        zChanged = mVarA.changed(view);
                        objN = mVarA.N();
                        if (zChanged) {
                            objN = z0.a(view);
                            mVarA.G(objN);
                        } else {
                            objN = z0.a(view);
                            mVarA.G(objN);
                        }
                        fragment = (Fragment) objN;
                        context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                        boolean zP4 = mVarA.P(fragment);
                        if ((i8 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = z6 | zP4;
                        objN2 = mVarA.N();
                        if (z7) {
                            objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                                public final Object invoke(Object obj) {
                                    return k.n(fragment, function3, (Context) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                                public final Object invoke(Object obj) {
                                    return k.n(fragment, function3, (Context) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        Function1 function19 = (Function1) objN2;
                        if (function11 == null) {
                            mVarA.s(1128086696);
                        } else {
                            mVarA.s(1128086697);
                            zChanged2 = mVarA.changed(function11);
                            objN3 = mVarA.N();
                            if (zChanged2) {
                                objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                    public final Object invoke(Object obj) {
                                        return k.o(function11, (View) obj);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                    public final Object invoke(Object obj) {
                                        return k.o(function11, (View) obj);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            function10 = (Function1) objN3;
                        }
                        mVarA.q();
                        if ((i8 & 7168) == 2048) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zP = z8 | mVarA.P(fragment) | mVarA.P(context);
                        objN4 = mVarA.N();
                        if (zP) {
                            objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                                public final Object invoke(Object obj) {
                                    return k.p(function12, fragment, context, (View) obj);
                                }
                            };
                            mVarA.G(objN4);
                        } else {
                            objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                                public final Object invoke(Object obj) {
                                    return k.p(function12, fragment, context, (View) obj);
                                }
                            };
                            mVarA.G(objN4);
                        }
                        Function1 function110 = (Function1) objN4;
                        if ((57344 & i8) == 16384) {
                        }
                        objN5 = mVarA.N();
                        if (z9) {
                            objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                                public final Object invoke(Object obj) {
                                    return k.s(function6, (View) obj);
                                }
                            };
                            mVarA.G(objN5);
                        } else {
                            objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                                public final Object invoke(Object obj) {
                                    return k.s(function6, (View) obj);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        Function1<? super T, Unit> function111 = function12;
                        o.a(function19, eVar4, function10, function110, (Function1) objN5, mVarA, i8 & 112, 0);
                        if (w.P()) {
                            w.X();
                        }
                        function8 = function111;
                        function7 = function11;
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        function7 = function1;
                        eVar3 = eVar2;
                        function8 = function5;
                    }
                    function9 = function6;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                            public final Object invoke(Object obj, Object obj2) {
                                return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                function6 = function4;
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    function10 = null;
                    if (i9 != 0) {
                        function11 = null;
                    } else {
                        function11 = function1;
                    }
                    if (i11 != 0) {
                        objN7 = mVarA.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                                public final Object invoke(Object obj) {
                                    return k.u((z9.a) obj);
                                }
                            };
                            mVarA.G(objN7);
                        }
                        function12 = (Function1) objN7;
                    } else {
                        function12 = function5;
                    }
                    if (i13 != 0) {
                        objN6 = mVarA.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                                public final Object invoke(Object obj) {
                                    return k.v((z9.a) obj);
                                }
                            };
                            mVarA.G(objN6);
                        }
                        function6 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                    }
                    view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                    zChanged = mVarA.changed(view);
                    objN = mVarA.N();
                    if (zChanged) {
                        objN = z0.a(view);
                        mVarA.G(objN);
                    } else {
                        objN = z0.a(view);
                        mVarA.G(objN);
                    }
                    fragment = (Fragment) objN;
                    context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                    boolean zP5 = mVarA.P(fragment);
                    if ((i8 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z6 | zP5;
                    objN2 = mVarA.N();
                    if (z7) {
                        objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                            public final Object invoke(Object obj) {
                                return k.n(fragment, function3, (Context) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                            public final Object invoke(Object obj) {
                                return k.n(fragment, function3, (Context) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    Function1 function112 = (Function1) objN2;
                    if (function11 == null) {
                        mVarA.s(1128086696);
                    } else {
                        mVarA.s(1128086697);
                        zChanged2 = mVarA.changed(function11);
                        objN3 = mVarA.N();
                        if (zChanged2) {
                            objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                public final Object invoke(Object obj) {
                                    return k.o(function11, (View) obj);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                public final Object invoke(Object obj) {
                                    return k.o(function11, (View) obj);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        function10 = (Function1) objN3;
                    }
                    mVarA.q();
                    if ((i8 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zP = z8 | mVarA.P(fragment) | mVarA.P(context);
                    objN4 = mVarA.N();
                    if (zP) {
                        objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                            public final Object invoke(Object obj) {
                                return k.p(function12, fragment, context, (View) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                            public final Object invoke(Object obj) {
                                return k.p(function12, fragment, context, (View) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    Function1 function113 = (Function1) objN4;
                    if ((57344 & i8) == 16384) {
                    }
                    objN5 = mVarA.N();
                    if (z9) {
                        objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                            public final Object invoke(Object obj) {
                                return k.s(function6, (View) obj);
                            }
                        };
                        mVarA.G(objN5);
                    } else {
                        objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                            public final Object invoke(Object obj) {
                                return k.s(function6, (View) obj);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    Function1<? super T, Unit> function114 = function12;
                    o.a(function112, eVar4, function10, function113, (Function1) objN5, mVarA, i8 & 112, 0);
                    if (w.P()) {
                        w.X();
                    }
                    function8 = function114;
                    function7 = function11;
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    function7 = function1;
                    eVar3 = eVar2;
                    function8 = function5;
                }
                function9 = function6;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                        public final Object invoke(Object obj, Object obj2) {
                            return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    function5 = function2;
                    if (mVarA.P(function5)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        function6 = function4;
                        if (mVarA.P(function6)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i8 & 9363) != 9362) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        function10 = null;
                        if (i9 != 0) {
                            function11 = null;
                        } else {
                            function11 = function1;
                        }
                        if (i11 != 0) {
                            objN7 = mVarA.N();
                            if (objN7 == p008n1.m.INSTANCE.a()) {
                                objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                                    public final Object invoke(Object obj) {
                                        return k.u((z9.a) obj);
                                    }
                                };
                                mVarA.G(objN7);
                            }
                            function12 = (Function1) objN7;
                        } else {
                            function12 = function5;
                        }
                        if (i13 != 0) {
                            objN6 = mVarA.N();
                            if (objN6 == p008n1.m.INSTANCE.a()) {
                                objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                                    public final Object invoke(Object obj) {
                                        return k.v((z9.a) obj);
                                    }
                                };
                                mVarA.G(objN6);
                            }
                            function6 = (Function1) objN6;
                        }
                        if (w.P()) {
                            w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                        }
                        view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                        zChanged = mVarA.changed(view);
                        objN = mVarA.N();
                        if (zChanged) {
                            objN = z0.a(view);
                            mVarA.G(objN);
                        } else {
                            objN = z0.a(view);
                            mVarA.G(objN);
                        }
                        fragment = (Fragment) objN;
                        context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                        boolean zP6 = mVarA.P(fragment);
                        if ((i8 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = z6 | zP6;
                        objN2 = mVarA.N();
                        if (z7) {
                            objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                                public final Object invoke(Object obj) {
                                    return k.n(fragment, function3, (Context) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                                public final Object invoke(Object obj) {
                                    return k.n(fragment, function3, (Context) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        Function1 function115 = (Function1) objN2;
                        if (function11 == null) {
                            mVarA.s(1128086696);
                        } else {
                            mVarA.s(1128086697);
                            zChanged2 = mVarA.changed(function11);
                            objN3 = mVarA.N();
                            if (zChanged2) {
                                objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                    public final Object invoke(Object obj) {
                                        return k.o(function11, (View) obj);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                    public final Object invoke(Object obj) {
                                        return k.o(function11, (View) obj);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            function10 = (Function1) objN3;
                        }
                        mVarA.q();
                        if ((i8 & 7168) == 2048) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zP = z8 | mVarA.P(fragment) | mVarA.P(context);
                        objN4 = mVarA.N();
                        if (zP) {
                            objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                                public final Object invoke(Object obj) {
                                    return k.p(function12, fragment, context, (View) obj);
                                }
                            };
                            mVarA.G(objN4);
                        } else {
                            objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                                public final Object invoke(Object obj) {
                                    return k.p(function12, fragment, context, (View) obj);
                                }
                            };
                            mVarA.G(objN4);
                        }
                        Function1 function116 = (Function1) objN4;
                        if ((57344 & i8) == 16384) {
                        }
                        objN5 = mVarA.N();
                        if (z9) {
                            objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                                public final Object invoke(Object obj) {
                                    return k.s(function6, (View) obj);
                                }
                            };
                            mVarA.G(objN5);
                        } else {
                            objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                                public final Object invoke(Object obj) {
                                    return k.s(function6, (View) obj);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        Function1<? super T, Unit> function117 = function12;
                        o.a(function115, eVar4, function10, function116, (Function1) objN5, mVarA, i8 & 112, 0);
                        if (w.P()) {
                            w.X();
                        }
                        function8 = function117;
                        function7 = function11;
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        function7 = function1;
                        eVar3 = eVar2;
                        function8 = function5;
                    }
                    function9 = function6;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                            public final Object invoke(Object obj, Object obj2) {
                                return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                function6 = function4;
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    function10 = null;
                    if (i9 != 0) {
                        function11 = null;
                    } else {
                        function11 = function1;
                    }
                    if (i11 != 0) {
                        objN7 = mVarA.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                                public final Object invoke(Object obj) {
                                    return k.u((z9.a) obj);
                                }
                            };
                            mVarA.G(objN7);
                        }
                        function12 = (Function1) objN7;
                    } else {
                        function12 = function5;
                    }
                    if (i13 != 0) {
                        objN6 = mVarA.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                                public final Object invoke(Object obj) {
                                    return k.v((z9.a) obj);
                                }
                            };
                            mVarA.G(objN6);
                        }
                        function6 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                    }
                    view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                    zChanged = mVarA.changed(view);
                    objN = mVarA.N();
                    if (zChanged) {
                        objN = z0.a(view);
                        mVarA.G(objN);
                    } else {
                        objN = z0.a(view);
                        mVarA.G(objN);
                    }
                    fragment = (Fragment) objN;
                    context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                    boolean zP7 = mVarA.P(fragment);
                    if ((i8 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z6 | zP7;
                    objN2 = mVarA.N();
                    if (z7) {
                        objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                            public final Object invoke(Object obj) {
                                return k.n(fragment, function3, (Context) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                            public final Object invoke(Object obj) {
                                return k.n(fragment, function3, (Context) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    Function1 function118 = (Function1) objN2;
                    if (function11 == null) {
                        mVarA.s(1128086696);
                    } else {
                        mVarA.s(1128086697);
                        zChanged2 = mVarA.changed(function11);
                        objN3 = mVarA.N();
                        if (zChanged2) {
                            objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                public final Object invoke(Object obj) {
                                    return k.o(function11, (View) obj);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                public final Object invoke(Object obj) {
                                    return k.o(function11, (View) obj);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        function10 = (Function1) objN3;
                    }
                    mVarA.q();
                    if ((i8 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zP = z8 | mVarA.P(fragment) | mVarA.P(context);
                    objN4 = mVarA.N();
                    if (zP) {
                        objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                            public final Object invoke(Object obj) {
                                return k.p(function12, fragment, context, (View) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                            public final Object invoke(Object obj) {
                                return k.p(function12, fragment, context, (View) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    Function1 function119 = (Function1) objN4;
                    if ((57344 & i8) == 16384) {
                    }
                    objN5 = mVarA.N();
                    if (z9) {
                        objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                            public final Object invoke(Object obj) {
                                return k.s(function6, (View) obj);
                            }
                        };
                        mVarA.G(objN5);
                    } else {
                        objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                            public final Object invoke(Object obj) {
                                return k.s(function6, (View) obj);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    Function1<? super T, Unit> function1110 = function12;
                    o.a(function118, eVar4, function10, function119, (Function1) objN5, mVarA, i8 & 112, 0);
                    if (w.P()) {
                        w.X();
                    }
                    function8 = function1110;
                    function7 = function11;
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    function7 = function1;
                    eVar3 = eVar2;
                    function8 = function5;
                }
                function9 = function6;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                        public final Object invoke(Object obj, Object obj2) {
                            return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            function5 = function2;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    function6 = function4;
                    if (mVarA.P(function6)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    function10 = null;
                    if (i9 != 0) {
                        function11 = null;
                    } else {
                        function11 = function1;
                    }
                    if (i11 != 0) {
                        objN7 = mVarA.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                                public final Object invoke(Object obj) {
                                    return k.u((z9.a) obj);
                                }
                            };
                            mVarA.G(objN7);
                        }
                        function12 = (Function1) objN7;
                    } else {
                        function12 = function5;
                    }
                    if (i13 != 0) {
                        objN6 = mVarA.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                                public final Object invoke(Object obj) {
                                    return k.v((z9.a) obj);
                                }
                            };
                            mVarA.G(objN6);
                        }
                        function6 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                    }
                    view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                    zChanged = mVarA.changed(view);
                    objN = mVarA.N();
                    if (zChanged) {
                        objN = z0.a(view);
                        mVarA.G(objN);
                    } else {
                        objN = z0.a(view);
                        mVarA.G(objN);
                    }
                    fragment = (Fragment) objN;
                    context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                    boolean zP8 = mVarA.P(fragment);
                    if ((i8 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z6 | zP8;
                    objN2 = mVarA.N();
                    if (z7) {
                        objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                            public final Object invoke(Object obj) {
                                return k.n(fragment, function3, (Context) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                            public final Object invoke(Object obj) {
                                return k.n(fragment, function3, (Context) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    Function1 function1111 = (Function1) objN2;
                    if (function11 == null) {
                        mVarA.s(1128086696);
                    } else {
                        mVarA.s(1128086697);
                        zChanged2 = mVarA.changed(function11);
                        objN3 = mVarA.N();
                        if (zChanged2) {
                            objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                public final Object invoke(Object obj) {
                                    return k.o(function11, (View) obj);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                public final Object invoke(Object obj) {
                                    return k.o(function11, (View) obj);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        function10 = (Function1) objN3;
                    }
                    mVarA.q();
                    if ((i8 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zP = z8 | mVarA.P(fragment) | mVarA.P(context);
                    objN4 = mVarA.N();
                    if (zP) {
                        objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                            public final Object invoke(Object obj) {
                                return k.p(function12, fragment, context, (View) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                            public final Object invoke(Object obj) {
                                return k.p(function12, fragment, context, (View) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    Function1 function1112 = (Function1) objN4;
                    if ((57344 & i8) == 16384) {
                    }
                    objN5 = mVarA.N();
                    if (z9) {
                        objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                            public final Object invoke(Object obj) {
                                return k.s(function6, (View) obj);
                            }
                        };
                        mVarA.G(objN5);
                    } else {
                        objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                            public final Object invoke(Object obj) {
                                return k.s(function6, (View) obj);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    Function1<? super T, Unit> function1113 = function12;
                    o.a(function1111, eVar4, function10, function1112, (Function1) objN5, mVarA, i8 & 112, 0);
                    if (w.P()) {
                        w.X();
                    }
                    function8 = function1113;
                    function7 = function11;
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    function7 = function1;
                    eVar3 = eVar2;
                    function8 = function5;
                }
                function9 = function6;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                        public final Object invoke(Object obj, Object obj2) {
                            return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function6 = function4;
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i15 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                function10 = null;
                if (i9 != 0) {
                    function11 = null;
                } else {
                    function11 = function1;
                }
                if (i11 != 0) {
                    objN7 = mVarA.N();
                    if (objN7 == p008n1.m.INSTANCE.a()) {
                        objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                            public final Object invoke(Object obj) {
                                return k.u((z9.a) obj);
                            }
                        };
                        mVarA.G(objN7);
                    }
                    function12 = (Function1) objN7;
                } else {
                    function12 = function5;
                }
                if (i13 != 0) {
                    objN6 = mVarA.N();
                    if (objN6 == p008n1.m.INSTANCE.a()) {
                        objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                            public final Object invoke(Object obj) {
                                return k.v((z9.a) obj);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    function6 = (Function1) objN6;
                }
                if (w.P()) {
                    w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                }
                view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                zChanged = mVarA.changed(view);
                objN = mVarA.N();
                if (zChanged) {
                    objN = z0.a(view);
                    mVarA.G(objN);
                } else {
                    objN = z0.a(view);
                    mVarA.G(objN);
                }
                fragment = (Fragment) objN;
                context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                boolean zP9 = mVarA.P(fragment);
                if ((i8 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z6 | zP9;
                objN2 = mVarA.N();
                if (z7) {
                    objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                        public final Object invoke(Object obj) {
                            return k.n(fragment, function3, (Context) obj);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                        public final Object invoke(Object obj) {
                            return k.n(fragment, function3, (Context) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                Function1 function1114 = (Function1) objN2;
                if (function11 == null) {
                    mVarA.s(1128086696);
                } else {
                    mVarA.s(1128086697);
                    zChanged2 = mVarA.changed(function11);
                    objN3 = mVarA.N();
                    if (zChanged2) {
                        objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                            public final Object invoke(Object obj) {
                                return k.o(function11, (View) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                            public final Object invoke(Object obj) {
                                return k.o(function11, (View) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    function10 = (Function1) objN3;
                }
                mVarA.q();
                if ((i8 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zP = z8 | mVarA.P(fragment) | mVarA.P(context);
                objN4 = mVarA.N();
                if (zP) {
                    objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                        public final Object invoke(Object obj) {
                            return k.p(function12, fragment, context, (View) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                        public final Object invoke(Object obj) {
                            return k.p(function12, fragment, context, (View) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                Function1 function1115 = (Function1) objN4;
                if ((57344 & i8) == 16384) {
                }
                objN5 = mVarA.N();
                if (z9) {
                    objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                        public final Object invoke(Object obj) {
                            return k.s(function6, (View) obj);
                        }
                    };
                    mVarA.G(objN5);
                } else {
                    objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                        public final Object invoke(Object obj) {
                            return k.s(function6, (View) obj);
                        }
                    };
                    mVarA.G(objN5);
                }
                Function1<? super T, Unit> function1116 = function12;
                o.a(function1114, eVar4, function10, function1115, (Function1) objN5, mVarA, i8 & 112, 0);
                if (w.P()) {
                    w.X();
                }
                function8 = function1116;
                function7 = function11;
                eVar3 = eVar4;
            } else {
                mVarA.n();
                function7 = function1;
                eVar3 = eVar2;
                function8 = function5;
            }
            function9 = function6;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                    public final Object invoke(Object obj, Object obj2) {
                        return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                if (mVarA.P(function1)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            i11 = i7 & 8;
            if (i11 != 0) {
                if ((i6 & 3072) == 0) {
                    function5 = function2;
                    if (mVarA.P(function5)) {
                        i12 = 2048;
                    } else {
                        i12 = 1024;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 16;
                if (i13 != 0) {
                    if ((i6 & 24576) == 0) {
                        function6 = function4;
                        if (mVarA.P(function6)) {
                            i14 = 16384;
                        } else {
                            i14 = 8192;
                        }
                        i8 |= i14;
                    }
                    if ((i8 & 9363) != 9362) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (mVarA.e(z5, i8 & 1)) {
                        if (i15 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        function10 = null;
                        if (i9 != 0) {
                            function11 = null;
                        } else {
                            function11 = function1;
                        }
                        if (i11 != 0) {
                            objN7 = mVarA.N();
                            if (objN7 == p008n1.m.INSTANCE.a()) {
                                objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                                    public final Object invoke(Object obj) {
                                        return k.u((z9.a) obj);
                                    }
                                };
                                mVarA.G(objN7);
                            }
                            function12 = (Function1) objN7;
                        } else {
                            function12 = function5;
                        }
                        if (i13 != 0) {
                            objN6 = mVarA.N();
                            if (objN6 == p008n1.m.INSTANCE.a()) {
                                objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                                    public final Object invoke(Object obj) {
                                        return k.v((z9.a) obj);
                                    }
                                };
                                mVarA.G(objN6);
                            }
                            function6 = (Function1) objN6;
                        }
                        if (w.P()) {
                            w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                        }
                        view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                        zChanged = mVarA.changed(view);
                        objN = mVarA.N();
                        if (zChanged) {
                            objN = z0.a(view);
                            mVarA.G(objN);
                        } else {
                            objN = z0.a(view);
                            mVarA.G(objN);
                        }
                        fragment = (Fragment) objN;
                        context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                        boolean zP10 = mVarA.P(fragment);
                        if ((i8 & 14) == 4) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        z7 = z6 | zP10;
                        objN2 = mVarA.N();
                        if (z7) {
                            objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                                public final Object invoke(Object obj) {
                                    return k.n(fragment, function3, (Context) obj);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                                public final Object invoke(Object obj) {
                                    return k.n(fragment, function3, (Context) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        Function1 function1117 = (Function1) objN2;
                        if (function11 == null) {
                            mVarA.s(1128086696);
                        } else {
                            mVarA.s(1128086697);
                            zChanged2 = mVarA.changed(function11);
                            objN3 = mVarA.N();
                            if (zChanged2) {
                                objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                    public final Object invoke(Object obj) {
                                        return k.o(function11, (View) obj);
                                    }
                                };
                                mVarA.G(objN3);
                            } else {
                                objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                    public final Object invoke(Object obj) {
                                        return k.o(function11, (View) obj);
                                    }
                                };
                                mVarA.G(objN3);
                            }
                            function10 = (Function1) objN3;
                        }
                        mVarA.q();
                        if ((i8 & 7168) == 2048) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        zP = z8 | mVarA.P(fragment) | mVarA.P(context);
                        objN4 = mVarA.N();
                        if (zP) {
                            objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                                public final Object invoke(Object obj) {
                                    return k.p(function12, fragment, context, (View) obj);
                                }
                            };
                            mVarA.G(objN4);
                        } else {
                            objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                                public final Object invoke(Object obj) {
                                    return k.p(function12, fragment, context, (View) obj);
                                }
                            };
                            mVarA.G(objN4);
                        }
                        Function1 function1118 = (Function1) objN4;
                        if ((57344 & i8) == 16384) {
                        }
                        objN5 = mVarA.N();
                        if (z9) {
                            objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                                public final Object invoke(Object obj) {
                                    return k.s(function6, (View) obj);
                                }
                            };
                            mVarA.G(objN5);
                        } else {
                            objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                                public final Object invoke(Object obj) {
                                    return k.s(function6, (View) obj);
                                }
                            };
                            mVarA.G(objN5);
                        }
                        Function1<? super T, Unit> function1119 = function12;
                        o.a(function1117, eVar4, function10, function1118, (Function1) objN5, mVarA, i8 & 112, 0);
                        if (w.P()) {
                            w.X();
                        }
                        function8 = function1119;
                        function7 = function11;
                        eVar3 = eVar4;
                    } else {
                        mVarA.n();
                        function7 = function1;
                        eVar3 = eVar2;
                        function8 = function5;
                    }
                    function9 = function6;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                            public final Object invoke(Object obj, Object obj2) {
                                return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                function6 = function4;
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    function10 = null;
                    if (i9 != 0) {
                        function11 = null;
                    } else {
                        function11 = function1;
                    }
                    if (i11 != 0) {
                        objN7 = mVarA.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                                public final Object invoke(Object obj) {
                                    return k.u((z9.a) obj);
                                }
                            };
                            mVarA.G(objN7);
                        }
                        function12 = (Function1) objN7;
                    } else {
                        function12 = function5;
                    }
                    if (i13 != 0) {
                        objN6 = mVarA.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                                public final Object invoke(Object obj) {
                                    return k.v((z9.a) obj);
                                }
                            };
                            mVarA.G(objN6);
                        }
                        function6 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                    }
                    view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                    zChanged = mVarA.changed(view);
                    objN = mVarA.N();
                    if (zChanged) {
                        objN = z0.a(view);
                        mVarA.G(objN);
                    } else {
                        objN = z0.a(view);
                        mVarA.G(objN);
                    }
                    fragment = (Fragment) objN;
                    context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                    boolean zP11 = mVarA.P(fragment);
                    if ((i8 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z6 | zP11;
                    objN2 = mVarA.N();
                    if (z7) {
                        objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                            public final Object invoke(Object obj) {
                                return k.n(fragment, function3, (Context) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                            public final Object invoke(Object obj) {
                                return k.n(fragment, function3, (Context) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    Function1 function11110 = (Function1) objN2;
                    if (function11 == null) {
                        mVarA.s(1128086696);
                    } else {
                        mVarA.s(1128086697);
                        zChanged2 = mVarA.changed(function11);
                        objN3 = mVarA.N();
                        if (zChanged2) {
                            objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                public final Object invoke(Object obj) {
                                    return k.o(function11, (View) obj);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                public final Object invoke(Object obj) {
                                    return k.o(function11, (View) obj);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        function10 = (Function1) objN3;
                    }
                    mVarA.q();
                    if ((i8 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zP = z8 | mVarA.P(fragment) | mVarA.P(context);
                    objN4 = mVarA.N();
                    if (zP) {
                        objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                            public final Object invoke(Object obj) {
                                return k.p(function12, fragment, context, (View) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                            public final Object invoke(Object obj) {
                                return k.p(function12, fragment, context, (View) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    Function1 function11111 = (Function1) objN4;
                    if ((57344 & i8) == 16384) {
                    }
                    objN5 = mVarA.N();
                    if (z9) {
                        objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                            public final Object invoke(Object obj) {
                                return k.s(function6, (View) obj);
                            }
                        };
                        mVarA.G(objN5);
                    } else {
                        objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                            public final Object invoke(Object obj) {
                                return k.s(function6, (View) obj);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    Function1<? super T, Unit> function11112 = function12;
                    o.a(function11110, eVar4, function10, function11111, (Function1) objN5, mVarA, i8 & 112, 0);
                    if (w.P()) {
                        w.X();
                    }
                    function8 = function11112;
                    function7 = function11;
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    function7 = function1;
                    eVar3 = eVar2;
                    function8 = function5;
                }
                function9 = function6;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                        public final Object invoke(Object obj, Object obj2) {
                            return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            function5 = function2;
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    function6 = function4;
                    if (mVarA.P(function6)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    function10 = null;
                    if (i9 != 0) {
                        function11 = null;
                    } else {
                        function11 = function1;
                    }
                    if (i11 != 0) {
                        objN7 = mVarA.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                                public final Object invoke(Object obj) {
                                    return k.u((z9.a) obj);
                                }
                            };
                            mVarA.G(objN7);
                        }
                        function12 = (Function1) objN7;
                    } else {
                        function12 = function5;
                    }
                    if (i13 != 0) {
                        objN6 = mVarA.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                                public final Object invoke(Object obj) {
                                    return k.v((z9.a) obj);
                                }
                            };
                            mVarA.G(objN6);
                        }
                        function6 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                    }
                    view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                    zChanged = mVarA.changed(view);
                    objN = mVarA.N();
                    if (zChanged) {
                        objN = z0.a(view);
                        mVarA.G(objN);
                    } else {
                        objN = z0.a(view);
                        mVarA.G(objN);
                    }
                    fragment = (Fragment) objN;
                    context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                    boolean zP12 = mVarA.P(fragment);
                    if ((i8 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z6 | zP12;
                    objN2 = mVarA.N();
                    if (z7) {
                        objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                            public final Object invoke(Object obj) {
                                return k.n(fragment, function3, (Context) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                            public final Object invoke(Object obj) {
                                return k.n(fragment, function3, (Context) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    Function1 function11113 = (Function1) objN2;
                    if (function11 == null) {
                        mVarA.s(1128086696);
                    } else {
                        mVarA.s(1128086697);
                        zChanged2 = mVarA.changed(function11);
                        objN3 = mVarA.N();
                        if (zChanged2) {
                            objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                public final Object invoke(Object obj) {
                                    return k.o(function11, (View) obj);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                public final Object invoke(Object obj) {
                                    return k.o(function11, (View) obj);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        function10 = (Function1) objN3;
                    }
                    mVarA.q();
                    if ((i8 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zP = z8 | mVarA.P(fragment) | mVarA.P(context);
                    objN4 = mVarA.N();
                    if (zP) {
                        objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                            public final Object invoke(Object obj) {
                                return k.p(function12, fragment, context, (View) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                            public final Object invoke(Object obj) {
                                return k.p(function12, fragment, context, (View) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    Function1 function11114 = (Function1) objN4;
                    if ((57344 & i8) == 16384) {
                    }
                    objN5 = mVarA.N();
                    if (z9) {
                        objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                            public final Object invoke(Object obj) {
                                return k.s(function6, (View) obj);
                            }
                        };
                        mVarA.G(objN5);
                    } else {
                        objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                            public final Object invoke(Object obj) {
                                return k.s(function6, (View) obj);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    Function1<? super T, Unit> function11115 = function12;
                    o.a(function11113, eVar4, function10, function11114, (Function1) objN5, mVarA, i8 & 112, 0);
                    if (w.P()) {
                        w.X();
                    }
                    function8 = function11115;
                    function7 = function11;
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    function7 = function1;
                    eVar3 = eVar2;
                    function8 = function5;
                }
                function9 = function6;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                        public final Object invoke(Object obj, Object obj2) {
                            return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function6 = function4;
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i15 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                function10 = null;
                if (i9 != 0) {
                    function11 = null;
                } else {
                    function11 = function1;
                }
                if (i11 != 0) {
                    objN7 = mVarA.N();
                    if (objN7 == p008n1.m.INSTANCE.a()) {
                        objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                            public final Object invoke(Object obj) {
                                return k.u((z9.a) obj);
                            }
                        };
                        mVarA.G(objN7);
                    }
                    function12 = (Function1) objN7;
                } else {
                    function12 = function5;
                }
                if (i13 != 0) {
                    objN6 = mVarA.N();
                    if (objN6 == p008n1.m.INSTANCE.a()) {
                        objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                            public final Object invoke(Object obj) {
                                return k.v((z9.a) obj);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    function6 = (Function1) objN6;
                }
                if (w.P()) {
                    w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                }
                view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                zChanged = mVarA.changed(view);
                objN = mVarA.N();
                if (zChanged) {
                    objN = z0.a(view);
                    mVarA.G(objN);
                } else {
                    objN = z0.a(view);
                    mVarA.G(objN);
                }
                fragment = (Fragment) objN;
                context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                boolean zP13 = mVarA.P(fragment);
                if ((i8 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z6 | zP13;
                objN2 = mVarA.N();
                if (z7) {
                    objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                        public final Object invoke(Object obj) {
                            return k.n(fragment, function3, (Context) obj);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                        public final Object invoke(Object obj) {
                            return k.n(fragment, function3, (Context) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                Function1 function11116 = (Function1) objN2;
                if (function11 == null) {
                    mVarA.s(1128086696);
                } else {
                    mVarA.s(1128086697);
                    zChanged2 = mVarA.changed(function11);
                    objN3 = mVarA.N();
                    if (zChanged2) {
                        objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                            public final Object invoke(Object obj) {
                                return k.o(function11, (View) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                            public final Object invoke(Object obj) {
                                return k.o(function11, (View) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    function10 = (Function1) objN3;
                }
                mVarA.q();
                if ((i8 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zP = z8 | mVarA.P(fragment) | mVarA.P(context);
                objN4 = mVarA.N();
                if (zP) {
                    objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                        public final Object invoke(Object obj) {
                            return k.p(function12, fragment, context, (View) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                        public final Object invoke(Object obj) {
                            return k.p(function12, fragment, context, (View) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                Function1 function11117 = (Function1) objN4;
                if ((57344 & i8) == 16384) {
                }
                objN5 = mVarA.N();
                if (z9) {
                    objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                        public final Object invoke(Object obj) {
                            return k.s(function6, (View) obj);
                        }
                    };
                    mVarA.G(objN5);
                } else {
                    objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                        public final Object invoke(Object obj) {
                            return k.s(function6, (View) obj);
                        }
                    };
                    mVarA.G(objN5);
                }
                Function1<? super T, Unit> function11118 = function12;
                o.a(function11116, eVar4, function10, function11117, (Function1) objN5, mVarA, i8 & 112, 0);
                if (w.P()) {
                    w.X();
                }
                function8 = function11118;
                function7 = function11;
                eVar3 = eVar4;
            } else {
                mVarA.n();
                function7 = function1;
                eVar3 = eVar2;
                function8 = function5;
            }
            function9 = function6;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                    public final Object invoke(Object obj, Object obj2) {
                        return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        i11 = i7 & 8;
        if (i11 != 0) {
            if ((i6 & 3072) == 0) {
                function5 = function2;
                if (mVarA.P(function5)) {
                    i12 = 2048;
                } else {
                    i12 = 1024;
                }
                i8 |= i12;
            }
            i13 = i7 & 16;
            if (i13 != 0) {
                if ((i6 & 24576) == 0) {
                    function6 = function4;
                    if (mVarA.P(function6)) {
                        i14 = 16384;
                    } else {
                        i14 = 8192;
                    }
                    i8 |= i14;
                }
                if ((i8 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (mVarA.e(z5, i8 & 1)) {
                    if (i15 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    function10 = null;
                    if (i9 != 0) {
                        function11 = null;
                    } else {
                        function11 = function1;
                    }
                    if (i11 != 0) {
                        objN7 = mVarA.N();
                        if (objN7 == p008n1.m.INSTANCE.a()) {
                            objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                                public final Object invoke(Object obj) {
                                    return k.u((z9.a) obj);
                                }
                            };
                            mVarA.G(objN7);
                        }
                        function12 = (Function1) objN7;
                    } else {
                        function12 = function5;
                    }
                    if (i13 != 0) {
                        objN6 = mVarA.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                                public final Object invoke(Object obj) {
                                    return k.v((z9.a) obj);
                                }
                            };
                            mVarA.G(objN6);
                        }
                        function6 = (Function1) objN6;
                    }
                    if (w.P()) {
                        w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                    }
                    view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                    zChanged = mVarA.changed(view);
                    objN = mVarA.N();
                    if (zChanged) {
                        objN = z0.a(view);
                        mVarA.G(objN);
                    } else {
                        objN = z0.a(view);
                        mVarA.G(objN);
                    }
                    fragment = (Fragment) objN;
                    context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                    boolean zP14 = mVarA.P(fragment);
                    if ((i8 & 14) == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = z6 | zP14;
                    objN2 = mVarA.N();
                    if (z7) {
                        objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                            public final Object invoke(Object obj) {
                                return k.n(fragment, function3, (Context) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                            public final Object invoke(Object obj) {
                                return k.n(fragment, function3, (Context) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    Function1 function11119 = (Function1) objN2;
                    if (function11 == null) {
                        mVarA.s(1128086696);
                    } else {
                        mVarA.s(1128086697);
                        zChanged2 = mVarA.changed(function11);
                        objN3 = mVarA.N();
                        if (zChanged2) {
                            objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                public final Object invoke(Object obj) {
                                    return k.o(function11, (View) obj);
                                }
                            };
                            mVarA.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                                public final Object invoke(Object obj) {
                                    return k.o(function11, (View) obj);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        function10 = (Function1) objN3;
                    }
                    mVarA.q();
                    if ((i8 & 7168) == 2048) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    zP = z8 | mVarA.P(fragment) | mVarA.P(context);
                    objN4 = mVarA.N();
                    if (zP) {
                        objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                            public final Object invoke(Object obj) {
                                return k.p(function12, fragment, context, (View) obj);
                            }
                        };
                        mVarA.G(objN4);
                    } else {
                        objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                            public final Object invoke(Object obj) {
                                return k.p(function12, fragment, context, (View) obj);
                            }
                        };
                        mVarA.G(objN4);
                    }
                    Function1 function111110 = (Function1) objN4;
                    if ((57344 & i8) == 16384) {
                    }
                    objN5 = mVarA.N();
                    if (z9) {
                        objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                            public final Object invoke(Object obj) {
                                return k.s(function6, (View) obj);
                            }
                        };
                        mVarA.G(objN5);
                    } else {
                        objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                            public final Object invoke(Object obj) {
                                return k.s(function6, (View) obj);
                            }
                        };
                        mVarA.G(objN5);
                    }
                    Function1<? super T, Unit> function111111 = function12;
                    o.a(function11119, eVar4, function10, function111110, (Function1) objN5, mVarA, i8 & 112, 0);
                    if (w.P()) {
                        w.X();
                    }
                    function8 = function111111;
                    function7 = function11;
                    eVar3 = eVar4;
                } else {
                    mVarA.n();
                    function7 = function1;
                    eVar3 = eVar2;
                    function8 = function5;
                }
                function9 = function6;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                        public final Object invoke(Object obj, Object obj2) {
                            return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function6 = function4;
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i15 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                function10 = null;
                if (i9 != 0) {
                    function11 = null;
                } else {
                    function11 = function1;
                }
                if (i11 != 0) {
                    objN7 = mVarA.N();
                    if (objN7 == p008n1.m.INSTANCE.a()) {
                        objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                            public final Object invoke(Object obj) {
                                return k.u((z9.a) obj);
                            }
                        };
                        mVarA.G(objN7);
                    }
                    function12 = (Function1) objN7;
                } else {
                    function12 = function5;
                }
                if (i13 != 0) {
                    objN6 = mVarA.N();
                    if (objN6 == p008n1.m.INSTANCE.a()) {
                        objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                            public final Object invoke(Object obj) {
                                return k.v((z9.a) obj);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    function6 = (Function1) objN6;
                }
                if (w.P()) {
                    w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                }
                view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                zChanged = mVarA.changed(view);
                objN = mVarA.N();
                if (zChanged) {
                    objN = z0.a(view);
                    mVarA.G(objN);
                } else {
                    objN = z0.a(view);
                    mVarA.G(objN);
                }
                fragment = (Fragment) objN;
                context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                boolean zP15 = mVarA.P(fragment);
                if ((i8 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z6 | zP15;
                objN2 = mVarA.N();
                if (z7) {
                    objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                        public final Object invoke(Object obj) {
                            return k.n(fragment, function3, (Context) obj);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                        public final Object invoke(Object obj) {
                            return k.n(fragment, function3, (Context) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                Function1 function111112 = (Function1) objN2;
                if (function11 == null) {
                    mVarA.s(1128086696);
                } else {
                    mVarA.s(1128086697);
                    zChanged2 = mVarA.changed(function11);
                    objN3 = mVarA.N();
                    if (zChanged2) {
                        objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                            public final Object invoke(Object obj) {
                                return k.o(function11, (View) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                            public final Object invoke(Object obj) {
                                return k.o(function11, (View) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    function10 = (Function1) objN3;
                }
                mVarA.q();
                if ((i8 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zP = z8 | mVarA.P(fragment) | mVarA.P(context);
                objN4 = mVarA.N();
                if (zP) {
                    objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                        public final Object invoke(Object obj) {
                            return k.p(function12, fragment, context, (View) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                        public final Object invoke(Object obj) {
                            return k.p(function12, fragment, context, (View) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                Function1 function111113 = (Function1) objN4;
                if ((57344 & i8) == 16384) {
                }
                objN5 = mVarA.N();
                if (z9) {
                    objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                        public final Object invoke(Object obj) {
                            return k.s(function6, (View) obj);
                        }
                    };
                    mVarA.G(objN5);
                } else {
                    objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                        public final Object invoke(Object obj) {
                            return k.s(function6, (View) obj);
                        }
                    };
                    mVarA.G(objN5);
                }
                Function1<? super T, Unit> function111114 = function12;
                o.a(function111112, eVar4, function10, function111113, (Function1) objN5, mVarA, i8 & 112, 0);
                if (w.P()) {
                    w.X();
                }
                function8 = function111114;
                function7 = function11;
                eVar3 = eVar4;
            } else {
                mVarA.n();
                function7 = function1;
                eVar3 = eVar2;
                function8 = function5;
            }
            function9 = function6;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                    public final Object invoke(Object obj, Object obj2) {
                        return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        function5 = function2;
        i13 = i7 & 16;
        if (i13 != 0) {
            if ((i6 & 24576) == 0) {
                function6 = function4;
                if (mVarA.P(function6)) {
                    i14 = 16384;
                } else {
                    i14 = 8192;
                }
                i8 |= i14;
            }
            if ((i8 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i8 & 1)) {
                if (i15 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                function10 = null;
                if (i9 != 0) {
                    function11 = null;
                } else {
                    function11 = function1;
                }
                if (i11 != 0) {
                    objN7 = mVarA.N();
                    if (objN7 == p008n1.m.INSTANCE.a()) {
                        objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                            public final Object invoke(Object obj) {
                                return k.u((z9.a) obj);
                            }
                        };
                        mVarA.G(objN7);
                    }
                    function12 = (Function1) objN7;
                } else {
                    function12 = function5;
                }
                if (i13 != 0) {
                    objN6 = mVarA.N();
                    if (objN6 == p008n1.m.INSTANCE.a()) {
                        objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                            public final Object invoke(Object obj) {
                                return k.v((z9.a) obj);
                            }
                        };
                        mVarA.G(objN6);
                    }
                    function6 = (Function1) objN6;
                }
                if (w.P()) {
                    w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
                }
                view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
                zChanged = mVarA.changed(view);
                objN = mVarA.N();
                if (zChanged) {
                    objN = z0.a(view);
                    mVarA.G(objN);
                } else {
                    objN = z0.a(view);
                    mVarA.G(objN);
                }
                fragment = (Fragment) objN;
                context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
                boolean zP16 = mVarA.P(fragment);
                if ((i8 & 14) == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = z6 | zP16;
                objN2 = mVarA.N();
                if (z7) {
                    objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                        public final Object invoke(Object obj) {
                            return k.n(fragment, function3, (Context) obj);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                        public final Object invoke(Object obj) {
                            return k.n(fragment, function3, (Context) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                Function1 function111115 = (Function1) objN2;
                if (function11 == null) {
                    mVarA.s(1128086696);
                } else {
                    mVarA.s(1128086697);
                    zChanged2 = mVarA.changed(function11);
                    objN3 = mVarA.N();
                    if (zChanged2) {
                        objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                            public final Object invoke(Object obj) {
                                return k.o(function11, (View) obj);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                            public final Object invoke(Object obj) {
                                return k.o(function11, (View) obj);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    function10 = (Function1) objN3;
                }
                mVarA.q();
                if ((i8 & 7168) == 2048) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                zP = z8 | mVarA.P(fragment) | mVarA.P(context);
                objN4 = mVarA.N();
                if (zP) {
                    objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                        public final Object invoke(Object obj) {
                            return k.p(function12, fragment, context, (View) obj);
                        }
                    };
                    mVarA.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                        public final Object invoke(Object obj) {
                            return k.p(function12, fragment, context, (View) obj);
                        }
                    };
                    mVarA.G(objN4);
                }
                Function1 function111116 = (Function1) objN4;
                if ((57344 & i8) == 16384) {
                }
                objN5 = mVarA.N();
                if (z9) {
                    objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                        public final Object invoke(Object obj) {
                            return k.s(function6, (View) obj);
                        }
                    };
                    mVarA.G(objN5);
                } else {
                    objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                        public final Object invoke(Object obj) {
                            return k.s(function6, (View) obj);
                        }
                    };
                    mVarA.G(objN5);
                }
                Function1<? super T, Unit> function111117 = function12;
                o.a(function111115, eVar4, function10, function111116, (Function1) objN5, mVarA, i8 & 112, 0);
                if (w.P()) {
                    w.X();
                }
                function8 = function111117;
                function7 = function11;
                eVar3 = eVar4;
            } else {
                mVarA.n();
                function7 = function1;
                eVar3 = eVar2;
                function8 = function5;
            }
            function9 = function6;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                    public final Object invoke(Object obj, Object obj2) {
                        return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        function6 = function4;
        if ((i8 & 9363) != 9362) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i8 & 1)) {
            if (i15 != 0) {
                eVar4 = androidx.compose.ui.e.INSTANCE;
            } else {
                eVar4 = eVar2;
            }
            function10 = null;
            if (i9 != 0) {
                function11 = null;
            } else {
                function11 = function1;
            }
            if (i11 != 0) {
                objN7 = mVarA.N();
                if (objN7 == p008n1.m.INSTANCE.a()) {
                    objN7 = new Function1() { // from class: androidx.compose.ui.viewinterop.c
                        public final Object invoke(Object obj) {
                            return k.u((z9.a) obj);
                        }
                    };
                    mVarA.G(objN7);
                }
                function12 = (Function1) objN7;
            } else {
                function12 = function5;
            }
            if (i13 != 0) {
                objN6 = mVarA.N();
                if (objN6 == p008n1.m.INSTANCE.a()) {
                    objN6 = new Function1() { // from class: androidx.compose.ui.viewinterop.d
                        public final Object invoke(Object obj) {
                            return k.v((z9.a) obj);
                        }
                    };
                    mVarA.G(objN6);
                }
                function6 = (Function1) objN6;
            }
            if (w.P()) {
                w.Y(509101952, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:148)");
            }
            view = (View) mVarA.l(AndroidCompositionLocals_androidKt.k());
            zChanged = mVarA.changed(view);
            objN = mVarA.N();
            if (zChanged) {
                objN = z0.a(view);
                mVarA.G(objN);
            } else {
                objN = z0.a(view);
                mVarA.G(objN);
            }
            fragment = (Fragment) objN;
            context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            boolean zP17 = mVarA.P(fragment);
            if ((i8 & 14) == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = z6 | zP17;
            objN2 = mVarA.N();
            if (z7) {
                objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                    public final Object invoke(Object obj) {
                        return k.n(fragment, function3, (Context) obj);
                    }
                };
                mVarA.G(objN2);
            } else {
                objN2 = new Function1() { // from class: androidx.compose.ui.viewinterop.e
                    public final Object invoke(Object obj) {
                        return k.n(fragment, function3, (Context) obj);
                    }
                };
                mVarA.G(objN2);
            }
            Function1 function111118 = (Function1) objN2;
            if (function11 == null) {
                mVarA.s(1128086696);
            } else {
                mVarA.s(1128086697);
                zChanged2 = mVarA.changed(function11);
                objN3 = mVarA.N();
                if (zChanged2) {
                    objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                        public final Object invoke(Object obj) {
                            return k.o(function11, (View) obj);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: androidx.compose.ui.viewinterop.f
                        public final Object invoke(Object obj) {
                            return k.o(function11, (View) obj);
                        }
                    };
                    mVarA.G(objN3);
                }
                function10 = (Function1) objN3;
            }
            mVarA.q();
            if ((i8 & 7168) == 2048) {
                z8 = true;
            } else {
                z8 = false;
            }
            zP = z8 | mVarA.P(fragment) | mVarA.P(context);
            objN4 = mVarA.N();
            if (zP) {
                objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                    public final Object invoke(Object obj) {
                        return k.p(function12, fragment, context, (View) obj);
                    }
                };
                mVarA.G(objN4);
            } else {
                objN4 = new Function1() { // from class: androidx.compose.ui.viewinterop.g
                    public final Object invoke(Object obj) {
                        return k.p(function12, fragment, context, (View) obj);
                    }
                };
                mVarA.G(objN4);
            }
            Function1 function111119 = (Function1) objN4;
            if ((57344 & i8) == 16384) {
            }
            objN5 = mVarA.N();
            if (z9) {
                objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                    public final Object invoke(Object obj) {
                        return k.s(function6, (View) obj);
                    }
                };
                mVarA.G(objN5);
            } else {
                objN5 = new Function1() { // from class: androidx.compose.ui.viewinterop.h
                    public final Object invoke(Object obj) {
                        return k.s(function6, (View) obj);
                    }
                };
                mVarA.G(objN5);
            }
            Function1<? super T, Unit> function1111110 = function12;
            o.a(function111118, eVar4, function10, function111119, (Function1) objN5, mVarA, i8 & 112, 0);
            if (w.P()) {
                w.X();
            }
            function8 = function1111110;
            function7 = function11;
            eVar3 = eVar4;
        } else {
            mVarA.n();
            function7 = function1;
            eVar3 = eVar2;
            function8 = function5;
        }
        function9 = function6;
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.i
                public final Object invoke(Object obj, Object obj2) {
                    return k.t(function3, eVar3, function7, function8, function9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final <T extends z9.a> void l(@NotNull final Function3<? super LayoutInflater, ? super ViewGroup, ? super Boolean, ? extends T> function3, @Nullable androidx.compose.ui.e eVar, @Nullable Function1<? super T, Unit> function1, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        final androidx.compose.ui.e eVar2;
        final Function1<? super T, Unit> function2;
        Function1<? super T, Unit> function4;
        p008n1.m mVarA = mVar.A(-1985291610);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.P(function3) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i9 = i7 & 2;
        if (i9 != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.changed(eVar) ? 32 : 16;
        }
        int i10 = i7 & 4;
        if (i10 != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.P(function1) ? 256 : 128;
        }
        if (mVarA.e((i8 & 147) != 146, i8 & 1)) {
            if (i9 != 0) {
                eVar = androidx.compose.ui.e.INSTANCE;
            }
            androidx.compose.ui.e eVar3 = eVar;
            if (i10 != 0) {
                Object objN = mVarA.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = new Function1() { // from class: androidx.compose.ui.viewinterop.a
                        public final Object invoke(Object obj) {
                            return k.m((z9.a) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                function4 = (Function1) objN;
            } else {
                function4 = function1;
            }
            if (w.P()) {
                w.Y(-1985291610, i8, -1, "androidx.compose.ui.viewinterop.AndroidViewBinding (AndroidViewBinding.kt:77)");
            }
            k(function3, eVar3, null, null, function4, mVarA, (i8 & 14) | 384 | (i8 & 112) | (57344 & (i8 << 6)), 8);
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar3;
            function2 = function4;
        } else {
            mVarA.n();
            eVar2 = eVar;
            function2 = function1;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: androidx.compose.ui.viewinterop.b
                public final Object invoke(Object obj, Object obj2) {
                    return k.r(function3, eVar2, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(z9.a aVar) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View n(Fragment fragment, Function3 function3, Context context) {
        LayoutInflater layoutInflaterFrom;
        if (fragment == null || (layoutInflaterFrom = fragment.getLayoutInflater()) == null) {
            layoutInflaterFrom = LayoutInflater.from(context);
        }
        z9.a aVar = (z9.a) function3.invoke(layoutInflaterFrom, new FrameLayout(context), Boolean.FALSE);
        View root = aVar.getRoot();
        y(root, aVar);
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Function1 function1, View view) {
        function1.invoke(x(view));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(Function1 function1, Fragment fragment, Context context, View view) {
        FragmentManager childFragmentManager;
        function1.invoke(x(view));
        final FragmentManager supportFragmentManager = null;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            if (fragment == null || (childFragmentManager = fragment.getChildFragmentManager()) == null) {
                androidx.fragment.app.r rVar = context instanceof androidx.fragment.app.r ? (androidx.fragment.app.r) context : null;
                if (rVar != null) {
                    supportFragmentManager = rVar.getSupportFragmentManager();
                }
            } else {
                supportFragmentManager = childFragmentManager;
            }
            w(viewGroup, new Function1() { // from class: androidx.compose.ui.viewinterop.j
                public final Object invoke(Object obj) {
                    return k.q(supportFragmentManager, (FragmentContainerView) obj);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(FragmentManager fragmentManager, FragmentContainerView fragmentContainerView) {
        Fragment fragmentO0 = fragmentManager != null ? fragmentManager.o0(fragmentContainerView.getId()) : null;
        if (fragmentO0 != null && !fragmentManager.a1()) {
            n0 n0VarR = fragmentManager.r();
            Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction()");
            n0VarR.u(fragmentO0);
            n0VarR.m();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Function3 function3, androidx.compose.ui.e eVar, Function1 function1, int i6, int i7, p008n1.m mVar, int i8) {
        l(function3, eVar, function1, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Function1 function1, View view) {
        function1.invoke(x(view));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(Function3 function3, androidx.compose.ui.e eVar, Function1 function1, Function1 function2, Function1 function4, int i6, int i7, p008n1.m mVar, int i8) {
        k(function3, eVar, function1, function2, function4, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(z9.a aVar) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(z9.a aVar) {
        return Unit.INSTANCE;
    }

    private static final void w(ViewGroup viewGroup, Function1<? super FragmentContainerView, Unit> function1) {
        if (viewGroup instanceof FragmentContainerView) {
            function1.invoke(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            if (childAt instanceof ViewGroup) {
                w((ViewGroup) childAt, function1);
            }
        }
    }

    private static final <T extends z9.a> T x(View view) {
        Object tag = view.getTag(a4.a.binding_reference);
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type T of androidx.compose.ui.viewinterop.AndroidViewBindingKt.getBinding");
        return (T) tag;
    }

    private static final <T extends z9.a> void y(View view, T t5) {
        view.setTag(a4.a.binding_reference, t5);
    }
}
