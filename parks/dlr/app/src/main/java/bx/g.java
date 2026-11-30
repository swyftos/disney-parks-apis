package bx;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.z0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.g1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import g3.g0;
import g3.u;
import gu.p;
import j3.m0;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.internal.ReaderJsonLexerKt;
import n1.b2;
import n1.b3;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p000kotlin.text.StringsKt;
import p000kotlin.uuid.Uuid;
import u3.q;
import x2.d0;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\u001aE\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001aS\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u00032\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a+\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d²\u0006\u0010\u0010\f\u001a\u0004\u0018\u00010\u00038\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "Ltr/a$d;", "options", "defaultOption", "Lkotlin/Function1;", "", "onOptionChanged", "g", "(Landroidx/compose/ui/e;Ljava/util/List;Ltr/a$d;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "option", "selectedOption", "onChangeState", "", "", "Landroidx/compose/ui/graphics/z0;", "assetMap", "m", "(Landroidx/compose/ui/e;Ltr/a$d;Ltr/a$d;Lkotlin/jvm/functions/Function1;Ljava/util/Map;Ln1/m;II)V", "Landroid/content/Context;", "context", "Lx3/d;", "density", "q", "(Landroid/content/Context;Lx3/d;)Ljava/util/Map;", "", "BOLD_TAG", "Ljava/lang/String;", "hawkeye-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHawkeyePhotoPassPopupRadioGroupComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyePhotoPassPopupRadioGroupComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/ui/composables/HawkeyePhotoPassPopupRadioGroupComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,200:1\n1282#2,6:201\n1282#2,6:207\n1282#2,6:215\n1282#2,6:222\n1282#2,3:271\n1285#2,3:275\n1282#2,6:278\n1282#2,6:285\n1282#2,6:336\n75#3:213\n75#3:214\n113#4:221\n113#4:284\n113#4:328\n113#4:329\n113#4:330\n113#4:335\n87#5:228\n84#5,9:229\n94#5:270\n80#6,6:238\n87#6,3:253\n90#6,2:262\n94#6:269\n80#6,6:301\n87#6,3:316\n90#6,2:325\n94#6:333\n391#7,9:244\n400#7:264\n401#7,2:267\n391#7,9:307\n400#7:327\n401#7,2:331\n4360#8,6:256\n4360#8,6:319\n1869#9,2:265\n1574#10:274\n99#11:291\n96#11,9:292\n106#11:334\n85#12:342\n117#12,2:343\n*S KotlinDebug\n*F\n+ 1 HawkeyePhotoPassPopupRadioGroupComposable.kt\ncom/disney/wdpro/hawkeye/ui/hub/manage/photo_pass_popup/ui/composables/HawkeyePhotoPassPopupRadioGroupComposableKt\n*L\n51#1:201,6\n52#1:207,6\n59#1:215,6\n66#1:222,6\n90#1:271,3\n90#1:275,3\n106#1:278,6\n110#1:285,6\n196#1:336,6\n57#1:213\n58#1:214\n65#1:221\n109#1:284\n119#1:328\n120#1:329\n134#1:330\n156#1:335\n63#1:228\n63#1:229,9\n63#1:270\n63#1:238,6\n63#1:253,3\n63#1:262,2\n63#1:269\n100#1:301,6\n100#1:316,3\n100#1:325,2\n100#1:333\n63#1:244,9\n63#1:264\n63#1:267,2\n100#1:307,9\n100#1:327\n100#1:331,2\n63#1:256,6\n100#1:319,6\n70#1:265,2\n91#1:274\n100#1:291\n100#1:292,9\n100#1:334\n51#1:342\n51#1:343,2\n*E\n"})
public final class g {

    @NotNull
    private static final String BOLD_TAG = "{boldText}";

    public static final void g(@Nullable androidx.compose.ui.e eVar, @NotNull final List<tr.a.d> list, @Nullable final tr.a.d dVar, @NotNull final Function1<? super tr.a.d, Unit> function1, @Nullable m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(list, "options");
        Intrinsics.checkNotNullParameter(function1, "onOptionChanged");
        m mVarA = mVar.A(-663854896);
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
            i3 |= mVarA.P(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(dVar) ? 256 : Uuid.SIZE_BITS;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if (mVarA.e((i3 & 1171) != 1170, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(-663854896, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.ui.composables.HawkeyePhotoPassPopupRadioGroupComposable (HawkeyePhotoPassPopupRadioGroupComposable.kt:49)");
            }
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = j4.i(dVar, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            boolean z = (i3 & 7168) == 2048;
            Object objN2 = mVarA.N();
            if (z || objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: bx.a
                    public final Object invoke(Object obj) {
                        return g.j(function1, b2Var, (tr.a.d) obj);
                    }
                };
                mVarA.G(objN2);
            }
            Function1 function2 = (Function1) objN2;
            Context context = (Context) mVarA.l(AndroidCompositionLocals_androidKt.g());
            x3.d dVar2 = (x3.d) mVarA.l(g1.f());
            Object objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = q(context, dVar2);
                mVarA.G(objN3);
            }
            Map map = (Map) objN3;
            float f = 16;
            androidx.compose.ui.e eVarR = p2.r(eVar4, x3.h.h(f), 0.0f, x3.h.h(f), 0.0f, 10, (Object) null);
            Object objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: bx.b
                    public final Object invoke(Object obj) {
                        return g.k((g0) obj);
                    }
                };
                mVarA.G(objN4);
            }
            androidx.compose.ui.e eVarF = u.f(eVarR, false, (Function1) objN4, 1, (Object) null);
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, aVar2.e());
            z4.b(mVarA2, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            mVarA.s(-232187762);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Map map2 = map;
                Function1 function3 = function2;
                m(null, (tr.a.d) it.next(), h(b2Var), function3, map2, mVarA, 0, 1);
                function2 = function3;
                map = map2;
            }
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: bx.c
                public final Object invoke(Object obj, Object obj2) {
                    return g.l(eVar3, list, dVar, function1, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final tr.a.d h(b2<tr.a.d> b2Var) {
        return (tr.a.d) b2Var.getValue();
    }

    private static final void i(b2<tr.a.d> b2Var, tr.a.d dVar) {
        b2Var.setValue(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function1 function1, b2 b2Var, tr.a.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "it");
        i(b2Var, dVar);
        function1.invoke(dVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.a0(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(androidx.compose.ui.e eVar, List list, tr.a.d dVar, Function1 function1, int i, int i2, m mVar, int i3) {
        g(eVar, list, dVar, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void m(@Nullable androidx.compose.ui.e eVar, @NotNull final tr.a.d dVar, @Nullable final tr.a.d dVar2, @NotNull final Function1<? super tr.a.d, Unit> function1, @NotNull final Map<Boolean, ? extends z0> map, @Nullable m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        m mVar2;
        final androidx.compose.ui.e eVar3;
        Object obj;
        int i4;
        float f;
        Intrinsics.checkNotNullParameter(dVar, "option");
        Intrinsics.checkNotNullParameter(function1, "onChangeState");
        Intrinsics.checkNotNullParameter(map, "assetMap");
        m mVarA = mVar.A(-1118877316);
        int i5 = i2 & 1;
        if (i5 != 0) {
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
            i3 |= mVarA.P(dVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.P(dVar2) ? 256 : Uuid.SIZE_BITS;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.P(function1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(map) ? ReaderJsonLexerKt.BATCH_SIZE : 8192;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            androidx.compose.ui.e eVar4 = i5 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (w.P()) {
                w.Y(-1118877316, i3, -1, "com.disney.wdpro.hawkeye.ui.hub.manage.photo_pass_popup.ui.composables.HawkeyePhotoPassPopupRadioOptionComposable (HawkeyePhotoPassPopupRadioGroupComposable.kt:87)");
            }
            boolean zAreEqual = Intrinsics.areEqual(dVar, dVar2);
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
                bVar.n(StringsKt.replace$default(dVar.b().getText(), BOLD_TAG, dVar.a(), false, 4, (Object) null));
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) dVar.b().getText(), BOLD_TAG, 0, false, 6, (Object) null);
                bVar.f(new j3.p2(0L, 0L, e0.b.b(), (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (m0) null, (j2.g) null, 65531, (DefaultConstructorMarker) null), iIndexOf$default, iIndexOf$default + dVar.a().length());
                objN = bVar.x();
                mVarA.G(objN);
            }
            j3.e eVar5 = (j3.e) objN;
            final String strA = e3.h.a(zAreEqual ? p.accessibility_selected : p.accessibility_unselected, mVarA, 0);
            b2.e.a aVar2 = b2.e.a;
            b2.e.c cVarI = aVar2.i();
            androidx.compose.ui.e eVarH = i3.h(eVar4, 0.0f, 1, (Object) null);
            g3.j jVarJ = g3.j.j(g3.j.b.f());
            boolean zP = ((i3 & 7168) == 2048) | mVarA.P(dVar);
            Object objN2 = mVarA.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: bx.d
                    public final Object invoke() {
                        return g.n(function1, dVar);
                    }
                };
                mVarA.G(objN2);
            }
            float f2 = 10;
            androidx.compose.ui.e eVarR = p2.r(androidx.compose.foundation.selection.a.d(eVarH, zAreEqual, false, jVarJ, (f0.m) null, (Function0) objN2, 10, (Object) null), 0.0f, x3.h.h(f2), 0.0f, x3.h.h(f2), 5, (Object) null);
            boolean zChanged = mVarA.changed(strA);
            Object objN3 = mVarA.N();
            if (zChanged || objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: bx.e
                    public final Object invoke(Object obj2) {
                        return g.o(strA, (g0) obj2);
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.ui.e eVarF = u.f(eVarR, false, (Function1) objN3, 1, (Object) null);
            d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), cVarI, mVarA, 48);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarF);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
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
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar3.f());
            g3 g3Var = g3.a;
            z0 z0Var = map.get(Boolean.valueOf(zAreEqual));
            if (z0Var == null) {
                mVarA.s(-30208992);
                mVarA.q();
                mVar2 = mVarA;
                obj = null;
                i4 = 1;
                f = 0.0f;
            } else {
                mVarA.s(-30208991);
                float f3 = 0;
                androidx.compose.ui.e eVarB = g3Var.b(p2.r(i3.r(androidx.compose.ui.e.a, x3.h.h(20)), x3.h.h(f3), x3.h.h(f3), 0.0f, 0.0f, 12, (Object) null), aVar2.l());
                obj = null;
                i4 = 1;
                f = 0.0f;
                d1.g(z0Var, (String) null, eVarB, (b2.e) null, (x2.h) null, 0.0f, (j0) null, 0, mVarA, 48, 248);
                mVar2 = mVarA;
                mVar2.q();
            }
            oa.m(eVar5, p2.r(i3.h(androidx.compose.ui.e.a, f, i4, obj), x3.h.h(16), 0.0f, 0.0f, 0.0f, 14, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar2, 54, 0, 131068);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: bx.f
                public final Object invoke(Object obj2, Object obj3) {
                    return g.p(eVar3, dVar, dVar2, function1, map, i, i2, (m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function1 function1, tr.a.d dVar) {
        function1.invoke(dVar);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.v0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.ui.e eVar, tr.a.d dVar, tr.a.d dVar2, Function1 function1, Map map, int i, int i2, m mVar, int i3) {
        m(eVar, dVar, dVar2, function1, map, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final Map<Boolean, z0> q(Context context, x3.d dVar) {
        float f = 20;
        Pair pair = TuplesKt.to(Integer.valueOf(dVar.r1(x3.h.h(f))), Integer.valueOf(dVar.r1(x3.h.h(f))));
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        z0 z0VarR = r(context, gu.j.ma_selected_radio_btn, iIntValue, iIntValue2);
        if (z0VarR != null) {
            linkedHashMap.put(Boolean.TRUE, z0VarR);
        }
        z0 z0VarR2 = r(context, gu.j.ma_default_radio_btn, iIntValue, iIntValue2);
        if (z0VarR2 != null) {
            linkedHashMap.put(Boolean.FALSE, z0VarR2);
        }
        return linkedHashMap;
    }

    private static final z0 r(Context context, int i, int i2, int i3) {
        Bitmap bitmapB;
        Drawable drawable = androidx.core.content.a.getDrawable(context, i);
        if (drawable == null || (bitmapB = n4.b.b(drawable, i2, i3, (Bitmap.Config) null, 4, (Object) null)) == null) {
            return null;
        }
        return androidx.compose.ui.graphics.j.c(bitmapB);
    }
}
