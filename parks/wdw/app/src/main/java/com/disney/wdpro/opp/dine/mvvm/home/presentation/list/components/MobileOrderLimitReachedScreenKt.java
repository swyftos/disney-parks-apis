package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components;

import android.content.Context;
import android.widget.TextView;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a!\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u000f\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "headingText", "subHeadingText", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "MobileOrderLimitReachedScreen", "(Ljava/lang/String;Ljava/lang/String;Ln1/m;I)V", "MobileOrderLimitReachedScreenPreview", "(Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderLimitReachedScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderLimitReachedScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLimitReachedScreenKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,78:1\n113#2:79\n113#2:113\n87#3,6:80\n94#3:129\n80#4,6:86\n87#4,3:101\n90#4,2:110\n94#4:128\n391#5,9:92\n400#5:112\n401#5,2:126\n4360#6,6:104\n1282#7,6:114\n1282#7,6:120\n*S KotlinDebug\n*F\n+ 1 MobileOrderLimitReachedScreen.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderLimitReachedScreenKt\n*L\n43#1:79\n56#1:113\n39#1:80,6\n39#1:129\n39#1:86,6\n39#1:101,3\n39#1:110,2\n39#1:128\n39#1:92,9\n39#1:112\n39#1:126,2\n39#1:104,6\n59#1:114,6\n60#1:120,6\n*E\n"})
public final class MobileOrderLimitReachedScreenKt {
    public static final void MobileOrderLimitReachedScreen(@NotNull final String str, @Nullable String str2, @Nullable n1.m mVar, final int i) {
        int i2;
        n1.m mVar2;
        final String str3 = str2;
        Intrinsics.checkNotNullParameter(str, "headingText");
        n1.m mVarA = mVar.A(430177725);
        if ((i & 6) == 0) {
            i2 = i | (mVarA.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str3) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(430177725, i2, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLimitReachedScreen (MobileOrderLimitReachedScreen.kt:37)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            float f = 16;
            androidx.compose.ui.e eVarR = p2.r(androidx.compose.foundation.h.d(i3.f(aVar, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.e(), b2.e.a.g(), mVarA, 54);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarR);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            int i3 = i2;
            oa.l(str, (androidx.compose.ui.e) null, nq.a.C(), x3.w.i(20), (n3.z) null, (n3.e0) null, nq.c.f(), 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVarA, (i3 & 14) | 3072, 0, 130482);
            str3 = str2;
            if (str3 == null) {
                mVarA.s(-1812990857);
                mVarA.q();
                mVar2 = mVarA;
            } else {
                mVarA.s(-1812990856);
                l3.a(i3.r(aVar, x3.h.h(20)), mVarA, 6);
                Object objN = mVarA.N();
                n1.m.a aVar3 = n1.m.a;
                if (objN == aVar3.a()) {
                    objN = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.r
                        public final Object invoke(Object obj) {
                            return MobileOrderLimitReachedScreenKt.MobileOrderLimitReachedScreen$lambda$0$0$0$0((Context) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                Function1 function1 = (Function1) objN;
                boolean z = (i3 & 112) == 32;
                Object objN2 = mVarA.N();
                if (z || objN2 == aVar3.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.s
                        public final Object invoke(Object obj) {
                            return MobileOrderLimitReachedScreenKt.MobileOrderLimitReachedScreen$lambda$0$0$1$0(str3, (TextView) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                androidx.compose.ui.viewinterop.o.b(function1, (androidx.compose.ui.e) null, (Function1) objN2, mVarA, 6, 2);
                mVar2 = mVarA;
                mVar2.q();
            }
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.t
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderLimitReachedScreenKt.MobileOrderLimitReachedScreen$lambda$1(str, str3, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView MobileOrderLimitReachedScreen$lambda$0$0$0$0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new TextView(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLimitReachedScreen$lambda$0$0$1$0(String str, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "it");
        textView.setTextAppearance(R.style.sb_B2N);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        textView.setText(v4.b.a(str, 63));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLimitReachedScreen$lambda$1(String str, String str2, int i, n1.m mVar, int i2) {
        MobileOrderLimitReachedScreen(str, str2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void MobileOrderLimitReachedScreenPreview(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1992242457);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1992242457, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderLimitReachedScreenPreview (MobileOrderLimitReachedScreen.kt:75)");
            }
            MobileOrderLimitReachedScreen("Heading", "Subheading", mVarA, 54);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.q
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderLimitReachedScreenKt.MobileOrderLimitReachedScreenPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderLimitReachedScreenPreview$lambda$0(int i, n1.m mVar, int i2) {
        MobileOrderLimitReachedScreenPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
