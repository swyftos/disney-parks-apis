package com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.composable;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.ma.jetpack.compose.composable.assets.MAAssetComposableKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.OrionPurchaseBannerStaticDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.composable.OrionPurchaseBannerStaticComposableKt;
import com.disney.wdpro.ma.orion.ui.experiences.banner.common.OrionAnnotatedStringHelper;
import f0.l;
import g3.g0;
import g3.u;
import i1.f6;
import i1.jg;
import j3.o0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.a;
import u3.k;
import u3.q;
import u3.s;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerStaticDelegateAdapter$Model;", "data", "", "OrionPurchaseBannerStaticComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerStaticDelegateAdapter$Model;Ln1/m;II)V", "PreviewOrionPurchaseBannerStaticComposable", "(Lcom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/OrionPurchaseBannerStaticDelegateAdapter$Model;Ln1/m;I)V", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPurchaseBannerStaticComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPurchaseBannerStaticComposable.kt\ncom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/composable/OrionPurchaseBannerStaticComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,173:1\n1282#2,6:174\n1282#2,6:180\n1282#2,6:223\n87#3:186\n84#3,9:187\n87#3:307\n84#3,9:308\n94#3:348\n94#3:362\n80#4,6:196\n87#4,3:211\n90#4,2:220\n80#4,6:235\n87#4,3:250\n90#4,2:259\n80#4,6:275\n87#4,3:290\n90#4,2:299\n94#4:304\n80#4,6:317\n87#4,3:332\n90#4,2:341\n94#4:347\n94#4:356\n94#4:361\n391#5,9:202\n400#5:222\n391#5,9:241\n400#5:261\n391#5,9:281\n400#5,3:301\n391#5,9:323\n400#5:343\n401#5,2:345\n401#5,2:354\n401#5,2:359\n4360#6,6:214\n4360#6,6:253\n4360#6,6:293\n4360#6,6:335\n99#7,6:229\n99#7:265\n96#7,9:266\n106#7:305\n106#7:357\n113#8:262\n113#8:263\n113#8:264\n113#8:306\n113#8:344\n113#8:349\n113#8:350\n113#8:351\n113#8:352\n113#8:353\n113#8:358\n*S KotlinDebug\n*F\n+ 1 OrionPurchaseBannerStaticComposable.kt\ncom/disney/wdpro/ma/orion/ui/experiences/adapters/banner/composable/OrionPurchaseBannerStaticComposableKt\n*L\n64#1:174,6\n69#1:180,6\n82#1:223,6\n66#1:186\n66#1:187,9\n99#1:307\n99#1:308,9\n99#1:348\n66#1:362\n66#1:196,6\n66#1:211,3\n66#1:220,2\n74#1:235,6\n74#1:250,3\n74#1:259,2\n89#1:275,6\n89#1:290,3\n89#1:299,2\n89#1:304\n99#1:317,6\n99#1:332,3\n99#1:341,2\n99#1:347\n74#1:356\n66#1:361\n66#1:202,9\n66#1:222\n74#1:241,9\n74#1:261\n89#1:281,9\n89#1:301,3\n99#1:323,9\n99#1:343\n99#1:345,2\n74#1:354,2\n66#1:359,2\n66#1:214,6\n74#1:253,6\n89#1:293,6\n99#1:335,6\n74#1:229,6\n89#1:265\n89#1:266,9\n89#1:305\n74#1:357\n90#1:262\n91#1:263\n92#1:264\n101#1:306\n103#1:344\n117#1:349\n120#1:350\n139#1:351\n140#1:352\n141#1:353\n149#1:358\n*E\n"})
public final class OrionPurchaseBannerStaticComposableKt {
    /* JADX WARN: Code duplicated, block: B:38:0x009f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00db  */
    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    public static final void OrionPurchaseBannerStaticComposable(@Nullable e eVar, @NotNull final OrionPurchaseBannerStaticDelegateAdapter.Model model, @Nullable m mVar, final int i, final int i2) {
        final e eVar2;
        int i3;
        j3.e eVar3;
        j3.e eVar4;
        e eVar5;
        float f;
        Object obj;
        f3 f3Var;
        e eVar6;
        float f2;
        int i4;
        e eVar7;
        Intrinsics.checkNotNullParameter(model, "data");
        m mVarA = mVar.A(-230348248);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = i | (mVarA.changed(eVar2) ? 4 : 2);
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(model) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            e eVar8 = i5 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(-230348248, i3, -1, "com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.composable.OrionPurchaseBannerStaticComposable (OrionPurchaseBannerStaticComposable.kt:47)");
            }
            OrionAnnotatedStringHelper annotatedStringHelper = model.getAnnotatedStringHelper();
            if (annotatedStringHelper != null) {
                eVar3 = annotatedStringHelper.getAnnotatedMessage(model.getTitle(), model.getSpanString(), model.getSpan2String(), model.getMessageStyle().getAnnotatedMessageStyle(), model.getMessageStyle().getSpanStyle(), model.getMessageStyle().getSpanStyle2());
                if (eVar3 == null) {
                    eVar3 = new j3.e("", (List) null, 2, (DefaultConstructorMarker) null);
                }
            } else {
                eVar3 = new j3.e("", (List) null, 2, (DefaultConstructorMarker) null);
            }
            j3.e eVar9 = eVar3;
            OrionAnnotatedStringHelper annotatedStringHelper2 = model.getAnnotatedStringHelper();
            if (annotatedStringHelper2 == null) {
                eVar4 = new j3.e("", (List) null, 2, (DefaultConstructorMarker) null);
            } else {
                String subTitle = model.getSubTitle();
                eVar4 = OrionAnnotatedStringHelper.getAnnotatedMessage$default(annotatedStringHelper2, subTitle == null ? "" : subTitle, model.getSpanSubTitleString(), null, model.getMessageStyle().getSubTitleStyle(), model.getMessageStyle().getSpanSubTitleStyle(), null, 36, null);
                if (eVar4 == null) {
                    eVar4 = new j3.e("", (List) null, 2, (DefaultConstructorMarker) null);
                }
            }
            j3.e eVar10 = eVar4;
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = l.a();
                mVarA.G(objN);
            }
            f0.m mVar2 = (f0.m) objN;
            e eVarH = i3.h(eVar8, 0.0f, 1, (Object) null);
            boolean zP = mVarA.P(model);
            Object objN2 = mVarA.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: p10.a
                    public final Object invoke(Object obj2) {
                        return OrionPurchaseBannerStaticComposableKt.OrionPurchaseBannerStaticComposable$lambda$1$0(model, (g0) obj2);
                    }
                };
                mVarA.G(objN2);
            }
            e eVarE = u.e(eVarH, true, (Function1) objN2);
            j jVar = j.a;
            j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar2.k(), mVarA, 0);
            int iHashCode = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            e eVarE2 = c.e(mVarA, eVarE);
            g.a aVar3 = g.k0;
            Function0 function0A = aVar3.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            e eVar11 = e.a;
            e eVarD = androidx.compose.foundation.h.d(i3.h(eVar11, 0.0f, 1, (Object) null), androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null);
            boolean clickable = model.getClickable();
            boolean zP2 = mVarA.P(model);
            Object objN3 = mVarA.N();
            if (zP2 || objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: p10.b
                    public final Object invoke() {
                        return OrionPurchaseBannerStaticComposableKt.OrionPurchaseBannerStaticComposable$lambda$2$0$0(model);
                    }
                };
                mVarA.G(objN3);
            }
            e eVarF = z.f(eVarD, mVar2, (e1) null, clickable, (String) null, (g3.j) null, (Function0) objN3, 24, (Object) null);
            d0 d0VarB = c3.b(jVar.j(), aVar2.i(), mVarA, 54);
            int iHashCode2 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF2 = mVarA.f();
            e eVarE3 = c.e(mVarA, eVarF);
            Function0 function0A2 = aVar3.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarB, aVar3.e());
            z4.b(mVarA3, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE3, aVar3.f());
            f3 f3Var2 = g3.a;
            float f3 = 16;
            float f4 = 10;
            e eVarB = f3Var2.b(f3.d(f3Var2, i3.i(i3.w(p2.r(eVar11, x3.h.h(f3), x3.h.h(f4), 0.0f, x3.h.h(f4), 4, (Object) null), x3.h.h(100)), x3.h.h(70)), 1.0f, false, 2, (Object) null), aVar2.l());
            d0 d0VarB2 = c3.b(jVar.j(), aVar2.l(), mVarA, 0);
            int iHashCode3 = Long.hashCode(h.b(mVarA, 0));
            i0 i0VarF3 = mVarA.f();
            e eVarE4 = c.e(mVarA, eVarB);
            Function0 function0A3 = aVar3.a();
            if (mVarA.B() == null) {
                h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarB2, aVar3.e());
            z4.b(mVarA4, i0VarF3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE4, aVar3.f());
            MAAssetComposableKt.MAAssetComposable((e) null, model.getGenieAsset(), (String) null, (x2.h) null, mVarA, 0, 13);
            mVarA.i();
            String subTitle2 = model.getSubTitle();
            if (subTitle2 == null || subTitle2.length() == 0) {
                eVar5 = eVar8;
                f = f3;
                obj = null;
                f3Var = f3Var2;
                eVar6 = eVar11;
                f2 = 0.0f;
                i4 = 1;
                mVarA.s(-2115490696);
                e eVarR = p2.r(f3.d(f3Var, eVar6, 2.0f, false, 2, (Object) null), x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null);
                e eVarR2 = p2.r(f3.d(f3Var, eVar6, 3.0f, false, 2, (Object) null), x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null);
                if (model.getNextAsset() != null) {
                    eVarR2 = eVarR;
                }
                Integer titleLineHeight = model.getMessageStyle().getTitleLineHeight();
                jg.k(eVar9, eVarR2, 0L, (p0.i3) null, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, new j3.g3(0L, 0L, (e0) null, (n3.z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, x3.w.i(titleLineHeight != null ? titleLineHeight.intValue() : 24), (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16646143, (DefaultConstructorMarker) null), mVarA, 0, 0, 262140);
                mVarA = mVarA;
                mVarA.q();
            } else {
                mVarA.s(-2116135713);
                f3Var = f3Var2;
                e eVarR3 = p2.r(f3.d(f3Var2, eVar11, 2.0f, false, 2, (Object) null), x3.h.h(f4), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                d0 d0VarA2 = c0.a(jVar.k(), aVar2.k(), mVarA, 0);
                int iHashCode4 = Long.hashCode(h.b(mVarA, 0));
                i0 i0VarF4 = mVarA.f();
                e eVarE5 = c.e(mVarA, eVarR3);
                Function0 function0A4 = aVar3.a();
                if (mVarA.B() == null) {
                    h.d();
                }
                mVarA.k();
                if (mVarA.z()) {
                    mVarA.T(function0A4);
                } else {
                    mVarA.g();
                }
                m mVarA5 = z4.a(mVarA);
                z4.b(mVarA5, d0VarA2, aVar3.e());
                z4.b(mVarA5, i0VarF4, aVar3.g());
                Function2 function2B4 = aVar3.b();
                if (mVarA5.z() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iHashCode4))) {
                    mVarA5.G(Integer.valueOf(iHashCode4));
                    mVarA5.c(Integer.valueOf(iHashCode4), function2B4);
                }
                z4.b(mVarA5, eVarE5, aVar3.f());
                eVar6 = eVar11;
                eVar5 = eVar8;
                f = f3;
                i4 = 1;
                f2 = 0.0f;
                obj = null;
                jg.j(model.getTitle(), p2.r(eVar11, 0.0f, 0.0f, 0.0f, x3.h.h(4), 7, (Object) null), 0L, (p0.i3) null, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, model.getMessageStyle().getTitleStyle(), mVarA, 48, 0, 131068);
                Integer subTitleLineHeight = model.getMessageStyle().getSubTitleLineHeight();
                jg.k(eVar10, (e) null, 0L, (p0.i3) null, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, new j3.g3(0L, 0L, (e0) null, (n3.z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, x3.w.i(subTitleLineHeight != null ? subTitleLineHeight.intValue() : 17), (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16646143, (DefaultConstructorMarker) null), mVarA, 0, 0, 262142);
                mVarA = mVarA;
                mVarA.i();
                mVarA.q();
            }
            if (model.getNextAsset() != null) {
                mVarA.s(-2114703916);
                e eVar12 = eVar6;
                eVar7 = eVar12;
                f3 f3Var3 = f3Var;
                MAAssetComposableKt.MAAssetComposable(f3Var3.b(f3.d(f3Var3, i3.y(i3.k(p2.r(eVar12, x3.h.h(f4), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null), f2, x3.h.h(12), i4, obj), f2, x3.h.h(15), i4, obj), 0.5f, false, 2, (Object) null), aVar2.i()), model.getNextAsset(), (String) null, x2.h.a.g(), mVarA, 3072, 4);
            } else {
                eVar7 = eVar6;
                mVarA.s(-2120529312);
            }
            mVarA.q();
            mVarA.i();
            f6.c(p2.p(eVar7, f2, f2, 3, obj), x3.h.h(i4), MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU(), mVarA, 54, 0);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar5;
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: p10.c
                public final Object invoke(Object obj2, Object obj3) {
                    return OrionPurchaseBannerStaticComposableKt.OrionPurchaseBannerStaticComposable$lambda$3(eVar2, model, i, i2, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionPurchaseBannerStaticComposable$lambda$1$0(OrionPurchaseBannerStaticDelegateAdapter.Model model, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, model.getContentDescription());
        g3.d0.q0(g0Var, g3.j.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionPurchaseBannerStaticComposable$lambda$2$0$0(OrionPurchaseBannerStaticDelegateAdapter.Model model) {
        model.getGeniePlusBannerSelection().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionPurchaseBannerStaticComposable$lambda$3(e eVar, OrionPurchaseBannerStaticDelegateAdapter.Model model, int i, int i2, m mVar, int i3) {
        OrionPurchaseBannerStaticComposable(eVar, model, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PreviewOrionPurchaseBannerStaticComposable(@NotNull final OrionPurchaseBannerStaticDelegateAdapter.Model model, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(model, "data");
        m mVarA = mVar.A(2029411601);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(model) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(2029411601, i2, -1, "com.disney.wdpro.ma.orion.ui.experiences.adapters.banner.composable.PreviewOrionPurchaseBannerStaticComposable (OrionPurchaseBannerStaticComposable.kt:169)");
            }
            OrionPurchaseBannerStaticComposable(null, model, mVarA, (i2 << 3) & 112, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: p10.d
                public final Object invoke(Object obj, Object obj2) {
                    return OrionPurchaseBannerStaticComposableKt.PreviewOrionPurchaseBannerStaticComposable$lambda$0(model, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOrionPurchaseBannerStaticComposable$lambda$0(OrionPurchaseBannerStaticDelegateAdapter.Model model, int i, m mVar, int i2) {
        PreviewOrionPurchaseBannerStaticComposable(model, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
