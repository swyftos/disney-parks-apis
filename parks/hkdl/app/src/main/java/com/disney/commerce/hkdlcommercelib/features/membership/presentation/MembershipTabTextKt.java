package com.disney.commerce.hkdlcommercelib.features.membership.presentation;

import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g3.z2;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"MembershipTabText", C4Constants.LogDomain.DEFAULT, "text", C4Constants.LogDomain.DEFAULT, "isSelected", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;ZLandroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nMembershipTabText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MembershipTabText.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipTabTextKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,48:1\n1282#2,6:49\n*S KotlinDebug\n*F\n+ 1 MembershipTabText.kt\ncom/disney/commerce/hkdlcommercelib/features/membership/presentation/MembershipTabTextKt\n*L\n26#1:49,6\n*E\n"})
public final class MembershipTabTextKt {
    public static final void MembershipTabText(final String str, final boolean z, Composer composer, final int i) {
        int i2;
        Composer composer2;
        long jA;
        Intrinsics.checkNotNullParameter(str, "text");
        Composer composerD = composer.D(-452026851);
        if ((i & 6) == 0) {
            i2 = i | (composerD.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.w(z) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-452026851, i2, -1, "com.disney.commerce.hkdlcommercelib.features.membership.presentation.MembershipTabText (MembershipTabText.kt:20)");
            }
            Modifier modifierH = g3.h(Modifier.a, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            int i3 = i2 & 14;
            boolean z2 = i3 == 4;
            Object objO = composerD.O();
            if (z2 || objO == Composer.a.a()) {
                objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.q0
                    public final Object invoke(Object obj) {
                        return MembershipTabTextKt.MembershipTabText$lambda$0$0(str, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = d3.u.f(modifierH, false, (Function1) objO, 1, (Object) null);
            int iA = r3.j.b.a();
            k3.d0 d0VarB = z ? k3.d0.b.b() : k3.d0.b.f();
            k3.l lVarB = z ? k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}) : k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)});
            long jF = u3.w.f(16);
            long jF2 = u3.w.f(24);
            if (z) {
                composerD.v(-1608783546);
                jA = b3.a.a(j70.c.hyperion_slate_900, composerD, 0);
                composerD.t();
            } else {
                composerD.v(-1608683385);
                jA = b3.a.a(j70.c.hyperion_blue_700, composerD, 0);
                composerD.t();
            }
            composer2 = composerD;
            af.g(str, modifierF, jA, (i3) null, jF, (k3.y) null, d0VarB, lVarB, 0L, (r3.k) null, r3.j.h(iA), jF2, 0, false, 0, 0, (Function1) null, (z2) null, composer2, i3 | 24576, 48, 258856);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.membership.presentation.r0
                public final Object invoke(Object obj, Object obj2) {
                    return MembershipTabTextKt.MembershipTabText$lambda$1(str, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipTabText$lambda$0$0(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MembershipTabText$lambda$1(String str, boolean z, int i, Composer composer, int i2) {
        MembershipTabText(str, z, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
