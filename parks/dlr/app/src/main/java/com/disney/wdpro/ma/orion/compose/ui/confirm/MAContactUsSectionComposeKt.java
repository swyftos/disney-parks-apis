package com.disney.wdpro.ma.orion.compose.ui.confirm;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAContactUsSectionModel;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAContactUsSectionComposeKt;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import f0.l;
import g3.u;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.r0;
import u3.a;
import u3.k;
import u3.q;
import u3.s;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0011\u001a\u00020\u0005*\u00020\u00102\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAContactUsSectionModel;", "data", "Lkotlin/Function0;", "", "dialAction", "accessibilityDialAction", "MAContactUsSectionCompose", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAContactUsSectionModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "spanContent", "Lj3/e;", "getAnnotatedString", "(Ljava/lang/String;Ljava/lang/String;)Lj3/e;", "Lj3/e$b;", "getConfirmationMessage", "(Lj3/e$b;Ljava/lang/String;)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAContactUsSectionCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAContactUsSectionCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAContactUsSectionComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,128:1\n113#2:129\n113#2:130\n113#2:131\n113#2:132\n113#2:170\n87#3:133\n84#3,9:134\n94#3:192\n80#4,6:143\n87#4,3:158\n90#4,2:167\n94#4:191\n391#5,9:149\n400#5:169\n401#5,2:189\n4360#6,6:161\n1282#7,6:171\n1282#7,6:177\n1282#7,6:183\n1#8:193\n1574#9:194\n1574#9:195\n1394#9,6:196\n*S KotlinDebug\n*F\n+ 1 MAContactUsSectionCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAContactUsSectionComposeKt\n*L\n42#1:129\n43#1:130\n44#1:131\n45#1:132\n51#1:170\n39#1:133\n39#1:134,9\n39#1:192\n39#1:143,6\n39#1:158,3\n39#1:167,2\n39#1:191\n39#1:149,9\n39#1:169\n39#1:189,2\n39#1:161,6\n52#1:171,6\n79#1:177,6\n69#1:183,6\n93#1:194\n111#1:195\n118#1:196,6\n*E\n"})
public final class MAContactUsSectionComposeKt {
    public static final void MAContactUsSectionCompose(@Nullable e eVar, @NotNull final MAContactUsSectionModel mAContactUsSectionModel, @NotNull final Function0<Unit> function0, @NotNull final Function0<Unit> function1, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        final e eVar3;
        Intrinsics.checkNotNullParameter(mAContactUsSectionModel, "data");
        Intrinsics.checkNotNullParameter(function0, "dialAction");
        Intrinsics.checkNotNullParameter(function1, "accessibilityDialAction");
        m mVarA = mVar.A(-221238529);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? mVarA.changed(mAContactUsSectionModel) : mVarA.P(mAContactUsSectionModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(function0) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function1) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            e eVar4 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(-221238529, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.MAContactUsSectionCompose (MAContactUsSectionCompose.kt:36)");
            }
            final j3.e annotatedString = getAnnotatedString(mAContactUsSectionModel.getDescription(), mAContactUsSectionModel.getPhoneNumber());
            float f = 20;
            float f2 = 16;
            e eVarD = h.d(p2.q(eVar4, x3.h.h(f2), x3.h.h(f), x3.h.h(f2), x3.h.h(f)), i0.b.k(), (x1) null, 2, (Object) null);
            d0 d0VarA = c0.a(j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVarD);
            g.a aVar = g.k0;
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            g0 g0Var = g0.a;
            e.a aVar2 = e.a;
            e eVarR = p2.r(aVar2, 0.0f, 0.0f, 0.0f, x3.h.h(8), 7, (Object) null);
            boolean z = (i3 & 112) == 32 || ((i3 & 64) != 0 && mVarA.P(mAContactUsSectionModel));
            Object objN = mVarA.N();
            if (z || objN == m.a.a()) {
                objN = new Function1() { // from class: rz.j
                    public final Object invoke(Object obj) {
                        return MAContactUsSectionComposeKt.MAContactUsSectionCompose$lambda$0$0$0(mAContactUsSectionModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            boolean z2 = false;
            oa.l(mAContactUsSectionModel.getContactUsHeader().getText(), u.f(eVarR, false, (Function1) objN, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 26, 8, (Object) null), mVarA, 0, 0, 65532);
            g3 g3Var = new g3(0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, x3.w.i(21), (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16646143, (DefaultConstructorMarker) null);
            Object objN2 = mVarA.N();
            m.a aVar3 = m.a;
            if (objN2 == aVar3.a()) {
                objN2 = l.a();
                mVarA.G(objN2);
            }
            e eVar5 = eVar4;
            e eVarF = androidx.compose.foundation.z.f(aVar2, (f0.m) objN2, (e1) null, false, (String) null, (g3.j) null, function1, 28, (Object) null);
            boolean zChanged = mVarA.changed(annotatedString);
            if ((i3 & 896) == 256) {
                z2 = true;
            }
            boolean z3 = zChanged | z2;
            Object objN3 = mVarA.N();
            if (z3 || objN3 == aVar3.a()) {
                objN3 = new Function1() { // from class: rz.k
                    public final Object invoke(Object obj) {
                        return MAContactUsSectionComposeKt.MAContactUsSectionCompose$lambda$0$2$0(annotatedString, function0, ((Integer) obj).intValue());
                    }
                };
                mVarA.G(objN3);
            }
            mVarA = mVarA;
            r0.d(annotatedString, eVarF, g3Var, false, 0, 0, (Function1) null, (Function1) objN3, mVarA, 384, 120);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: rz.l
                public final Object invoke(Object obj, Object obj2) {
                    return MAContactUsSectionComposeKt.MAContactUsSectionCompose$lambda$1(eVar3, mAContactUsSectionModel, function0, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAContactUsSectionCompose$lambda$0$0$0(MAContactUsSectionModel mAContactUsSectionModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mAContactUsSectionModel.getContactUsHeader().getAccessibilityText());
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAContactUsSectionCompose$lambda$0$2$0(j3.e eVar, Function0 function0, int i) {
        if (((j3.e.d) CollectionsKt.firstOrNull(eVar.k("NUMBER", i, i))) != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAContactUsSectionCompose$lambda$1(e eVar, MAContactUsSectionModel mAContactUsSectionModel, Function0 function0, Function0 function1, int i, int i2, m mVar, int i3) {
        MAContactUsSectionCompose(eVar, mAContactUsSectionModel, function0, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final j3.e getAnnotatedString(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        Intrinsics.checkNotNullParameter(str2, "spanContent");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Integer numValueOf = Integer.valueOf(StringsKt.indexOf$default(str, str2, 0, false, 6, (Object) null));
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            getConfirmationMessage(bVar, str);
            j3.e eVarX = bVar.x();
            objectRef.element = eVarX;
            return eVarX;
        }
        int iIntValue = numValueOf.intValue();
        int length = str2.length() + iIntValue;
        j3.e.b bVar2 = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
        getConfirmationMessage(bVar2, str);
        bVar2.f(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getBlue().getColor700-0d7_KjU(), (n3.m) null, 8, (Object) null), iIntValue, length);
        bVar2.d("NUMBER", str2, iIntValue, length);
        j3.e eVarX2 = bVar2.x();
        objectRef.element = eVarX2;
        return eVarX2;
    }

    private static final void getConfirmationMessage(j3.e.b bVar, String str) {
        int iW = bVar.w(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 14, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 8, (Object) null));
        try {
            bVar.n(str);
            Unit unit = Unit.INSTANCE;
        } finally {
            bVar.s(iW);
        }
    }
}
