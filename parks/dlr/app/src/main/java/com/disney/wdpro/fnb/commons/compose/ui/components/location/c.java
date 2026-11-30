package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import android.content.Context;
import android.graphics.Color;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import c1.oa;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.w3;
import n3.g3;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d;", "iconModel", StringUtils.EMPTY, "iconSizeDp", StringUtils.EMPTY, "c", "(Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/d;ILn1/m;I)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAffiliationTagIcon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AffiliationTagIcon.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/AffiliationTagIconKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Color.kt\nandroidx/core/graphics/ColorKt\n*L\n1#1,113:1\n75#2:114\n75#2:117\n75#2:128\n1#3:115\n113#4:116\n113#4:124\n113#4:126\n113#4:127\n1282#5,6:118\n404#6:125\n*S KotlinDebug\n*F\n+ 1 AffiliationTagIcon.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/location/AffiliationTagIconKt\n*L\n31#1:114\n33#1:117\n55#1:128\n31#1:116\n39#1:124\n52#1:126\n53#1:127\n38#1:118,6\n42#1:125\n*E\n"})
public final class c {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void c(@NotNull final d dVar, final int i, @Nullable n1.m mVar, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        Intrinsics.checkNotNullParameter(dVar, "iconModel");
        n1.m mVarA = mVar.A(999790312);
        if ((i2 & 6) == 0) {
            i3 = (mVarA.changed(dVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= mVarA.w(i) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(999790312, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.location.AffiliationTagIcon (AffiliationTagIcon.kt:27)");
            }
            if (dVar instanceof d.a) {
                mVarA.s(-844837072);
                float fT1 = ((x3.d) mVarA.l(g1.f())).T1(x3.h.h(i)) / ((Context) mVarA.l(AndroidCompositionLocals_androidKt.g())).getResources().getDisplayMetrics().scaledDensity;
                d.a aVar = (d.a) dVar;
                if (aVar.getIconCode() > 0) {
                    mVarA.s(-844587956);
                    androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                    Object objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.a
                            public final Object invoke(Object obj) {
                                return c.d((g3.g0) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    androidx.compose.ui.e eVarR = p2.r(g3.u.c(aVar2, (Function1) objN), 0.0f, 0.0f, x3.h.h(4), 0.0f, 11, (Object) null);
                    int iconCode = aVar.getIconCode();
                    if (iconCode < 0 || iconCode > 65535) {
                        throw new IllegalArgumentException("Invalid Char code: " + iconCode);
                    }
                    oa.l(String.valueOf((char) iconCode), eVarR, androidx.compose.ui.graphics.k0.b(Color.parseColor(aVar.getColor())), x3.w.h(fT1), (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.a(), mVarA, 0, 1572864, 65520);
                    mVarA = mVarA;
                } else {
                    mVarA.s(-845963302);
                }
                mVarA.q();
                mVarA.q();
            } else {
                if (!(dVar instanceof d.b)) {
                    mVarA.s(-1274180197);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(-844152189);
                d.b bVar = (d.b) dVar;
                if (StringsKt.isBlank(bVar.getValue())) {
                    mVarA.s(-845963302);
                } else {
                    mVarA.s(-844089507);
                    ib.t.a(yb.g.a(new yb.f.a((Context) mVarA.l(AndroidCompositionLocals_androidKt.g())).c(bVar.getValue()), true).a(), bVar.getContentDescription(), p2.r(i3.r(androidx.compose.ui.e.a, x3.h.h(i)), 0.0f, 0.0f, x3.h.h(4), 0.0f, 11, (Object) null), (Function1) null, (Function1) null, (b2.e) null, x2.h.a.e(), 0.0f, (androidx.compose.ui.graphics.j0) null, 0, false, mVarA, 1572864, 0, 1976);
                }
                mVarA.q();
                mVarA.q();
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.location.b
                public final Object invoke(Object obj, Object obj2) {
                    return c.e(dVar, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit e(d dVar, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        c(dVar, i, mVar, b3.a(i2 | 1));
        return Unit.INSTANCE;
    }
}
