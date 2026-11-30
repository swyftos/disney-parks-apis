package com.disney.commerce.hkdlcommercelib.features.voucher;

import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g3.z2;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a=\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"LargeButton", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "buttonStyle", "Lcom/disney/commerce/hkdlcommercelib/features/voucher/ButtonStyle;", "buttonText", C4Constants.LogDomain.DEFAULT, "isEnabled", C4Constants.LogDomain.DEFAULT, "onButtonClick", "Lkotlin/Function0;", "(Landroidx/compose/ui/Modifier;Lcom/disney/commerce/hkdlcommercelib/features/voucher/ButtonStyle;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nLargeButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LargeButton.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/LargeButtonKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,64:1\n113#2:65\n113#2:66\n113#2:67\n113#2:68\n113#2:75\n1282#3,6:69\n*S KotlinDebug\n*F\n+ 1 LargeButton.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/LargeButtonKt\n*L\n36#1:65\n38#1:66\n44#1:67\n46#1:68\n50#1:75\n60#1:69,6\n*E\n"})
public final class LargeButtonKt {
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081  */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:45:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0099  */
    /* JADX WARN: Code duplicated, block: B:50:0x009c  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    /* JADX WARN: Code duplicated, block: B:60:0x013f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0141  */
    /* JADX WARN: Code duplicated, block: B:66:0x0150  */
    /* JADX WARN: Code duplicated, block: B:69:0x0187  */
    /* JADX WARN: Code duplicated, block: B:71:0x018c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0198  */
    /* JADX WARN: Code duplicated, block: B:76:? A[RETURN, SYNTHETIC] */
    public static final void LargeButton(final Modifier modifier, final ButtonStyle buttonStyle, final String str, boolean z, final Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        boolean z3;
        Composer composer2;
        final boolean z4;
        d3 d3VarF;
        boolean z5;
        int i4;
        boolean z6;
        long jA;
        boolean z7;
        Object objO;
        int i5;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
        Intrinsics.checkNotNullParameter(str, "buttonText");
        Intrinsics.checkNotNullParameter(function0, "onButtonClick");
        Composer composerD = composer.D(484783699);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(buttonStyle) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.changed(str) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= composerD.w(z2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if (composerD.R(function0)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerD.g(z3, i3 & 1)) {
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(484783699, i3, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.LargeButton (LargeButton.kt:27)");
                }
                i4 = i3;
                g1.r0 r0VarB = g1.s0.a.b(b3.a.a(buttonStyle.getButtonColorRes(), composerD, 0), 0L, b3.a.a(buttonStyle.getButtonColorDisabledRes(), composerD, 0), 0L, composerD, g1.s0.r << 12, 10);
                Modifier modifierI = g3.i(modifier, u3.h.h(44));
                float fH = u3.h.h(2);
                if (z5) {
                    composerD.v(-1783277352);
                    z6 = false;
                    jA = b3.a.a(buttonStyle.getButtonBorderColorRes(), composerD, 0);
                    composerD.t();
                } else {
                    z6 = false;
                    composerD.v(-1783185034);
                    jA = b3.a.a(buttonStyle.getButtonColorDisabledRes(), composerD, 0);
                    composerD.t();
                }
                Modifier modifierH = androidx.compose.foundation.m.h(modifierI, fH, jA, n0.h.d(u3.h.h(100)));
                r2 r2VarG = o2.g(u3.h.h(16), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                if ((57344 & i4) == 16384) {
                    z7 = true;
                } else {
                    z7 = z6;
                }
                objO = composerD.O();
                if (z7 || objO == Composer.a.a()) {
                    objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.q
                        public final Object invoke() {
                            return LargeButtonKt.LargeButton$lambda$0$0(function0);
                        }
                    };
                    composerD.I(objO);
                }
                boolean z8 = z5;
                g1.z0.f((Function0) objO, modifierH, z8, (androidx.compose.ui.graphics.x1) null, r0VarB, (g1.t0) null, (androidx.compose.foundation.t) null, r2VarG, (e0.m) null, s1.v.e(-180983229, true, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.r
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return LargeButtonKt.LargeButton$lambda$1(buttonStyle, str, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i4 >> 3) & 896) | 817889280, 360);
                composer2 = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z4 = z8;
            } else {
                composer2 = composerD;
                composer2.r();
                z4 = z2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.s
                    public final Object invoke(Object obj, Object obj2) {
                        return LargeButtonKt.LargeButton$lambda$2(modifier, buttonStyle, str, z4, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z2 = z;
        if ((i & 24576) == 0) {
            if (composerD.R(function0)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i3 |= i5;
        }
        if ((i3 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerD.g(z3, i3 & 1)) {
            if (i6 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(484783699, i3, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.LargeButton (LargeButton.kt:27)");
            }
            i4 = i3;
            g1.r0 r0VarB2 = g1.s0.a.b(b3.a.a(buttonStyle.getButtonColorRes(), composerD, 0), 0L, b3.a.a(buttonStyle.getButtonColorDisabledRes(), composerD, 0), 0L, composerD, g1.s0.r << 12, 10);
            Modifier modifierI2 = g3.i(modifier, u3.h.h(44));
            float fH2 = u3.h.h(2);
            if (z5) {
                composerD.v(-1783277352);
                z6 = false;
                jA = b3.a.a(buttonStyle.getButtonBorderColorRes(), composerD, 0);
                composerD.t();
            } else {
                z6 = false;
                composerD.v(-1783185034);
                jA = b3.a.a(buttonStyle.getButtonColorDisabledRes(), composerD, 0);
                composerD.t();
            }
            Modifier modifierH2 = androidx.compose.foundation.m.h(modifierI2, fH2, jA, n0.h.d(u3.h.h(100)));
            r2 r2VarG2 = o2.g(u3.h.h(16), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
            if ((57344 & i4) == 16384) {
                z7 = true;
            } else {
                z7 = z6;
            }
            objO = composerD.O();
            if (z7) {
                objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.q
                    public final Object invoke() {
                        return LargeButtonKt.LargeButton$lambda$0$0(function0);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.q
                    public final Object invoke() {
                        return LargeButtonKt.LargeButton$lambda$0$0(function0);
                    }
                };
                composerD.I(objO);
            }
            boolean z9 = z5;
            g1.z0.f((Function0) objO, modifierH2, z9, (androidx.compose.ui.graphics.x1) null, r0VarB2, (g1.t0) null, (androidx.compose.foundation.t) null, r2VarG2, (e0.m) null, s1.v.e(-180983229, true, new Function3() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.r
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LargeButtonKt.LargeButton$lambda$1(buttonStyle, str, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, ((i4 >> 3) & 896) | 817889280, 360);
            composer2 = composerD;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z4 = z9;
        } else {
            composer2 = composerD;
            composer2.r();
            z4 = z2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.s
                public final Object invoke(Object obj, Object obj2) {
                    return LargeButtonKt.LargeButton$lambda$2(modifier, buttonStyle, str, z4, function0, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeButton$lambda$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeButton$lambda$1(ButtonStyle buttonStyle, String str, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$Button");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-180983229, i, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.LargeButton.<anonymous> (LargeButton.kt:47)");
            }
            af.g(str, g3.y(Modifier.a, u3.h.h(130), BitmapDescriptorFactory.HUE_RED, 2, (Object) null), b3.a.a(buttonStyle.getButtonTextColorRes(), composer, 0), (i3) null, u3.w.f(16), (k3.y) null, k3.d0.b.b(), k3.m.b(new k3.k[]{k3.s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), u3.w.f(16), 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597488, 48, 258856);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LargeButton$lambda$2(Modifier modifier, ButtonStyle buttonStyle, String str, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        LargeButton(modifier, buttonStyle, str, z, function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
