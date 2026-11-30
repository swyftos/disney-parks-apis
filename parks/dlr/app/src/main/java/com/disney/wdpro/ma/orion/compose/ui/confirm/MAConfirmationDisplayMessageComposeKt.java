package com.disney.wdpro.ma.orion.compose.ui.confirm;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAConfirmedDisplayMessageModel;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAConfirmationDisplayMessageComposeKt;
import g3.g0;
import g3.u;
import j3.g3;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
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
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;
import u3.k;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000e\u001a\u00020\u0004*\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmedDisplayMessageModel;", "confirmedDisplayMessageModel", "", "MAConfirmedDisplayMessageCompose", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmedDisplayMessageModel;Ln1/m;II)V", "", "confirmationMessage", "spanContent", "Lj3/e;", "getAnnotatedMessageString", "(Ljava/lang/String;Ljava/lang/String;)Lj3/e;", "Lj3/e$b;", "getConfirmationMessage", "(Lj3/e$b;Ljava/lang/String;)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAConfirmationDisplayMessageCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAConfirmationDisplayMessageCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationDisplayMessageComposeKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n*L\n1#1,87:1\n113#2:88\n113#2:89\n113#2:90\n113#2:91\n70#3:92\n67#3,9:93\n77#3:138\n80#4,6:102\n87#4,3:117\n90#4,2:126\n94#4:137\n391#5,9:108\n400#5:128\n401#5,2:135\n4360#6,6:120\n1282#7,6:129\n1#8:139\n1574#9:140\n1574#9:141\n1394#9,6:142\n*S KotlinDebug\n*F\n+ 1 MAConfirmationDisplayMessageCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationDisplayMessageComposeKt\n*L\n33#1:88\n34#1:89\n35#1:90\n36#1:91\n30#1:92\n30#1:93,9\n30#1:138\n30#1:102,6\n30#1:117,3\n30#1:126,2\n30#1:137\n30#1:108,9\n30#1:128\n30#1:135,2\n30#1:120,6\n42#1:129,6\n58#1:140\n70#1:141\n77#1:142,6\n*E\n"})
public final class MAConfirmationDisplayMessageComposeKt {
    public static final void MAConfirmedDisplayMessageCompose(@Nullable e eVar, @NotNull final MAConfirmedDisplayMessageModel mAConfirmedDisplayMessageModel, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        m mVar2;
        final e eVar3;
        Intrinsics.checkNotNullParameter(mAConfirmedDisplayMessageModel, "confirmedDisplayMessageModel");
        m mVarA = mVar.A(1794977368);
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
            i3 |= (i & 64) == 0 ? mVarA.changed(mAConfirmedDisplayMessageModel) : mVarA.P(mAConfirmedDisplayMessageModel) ? 32 : 16;
        }
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            e eVar4 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(1794977368, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.confirm.MAConfirmedDisplayMessageCompose (MAConfirmationDisplayMessageCompose.kt:28)");
            }
            float f = 16;
            float f2 = 20;
            e eVarD = h.d(p2.q(eVar4, x3.h.h(f), x3.h.h(f2), x3.h.h(f), x3.h.h(f2)), i0.b.k(), (x1) null, 2, (Object) null);
            d0 d0VarI = q.i(b2.e.a.o(), false);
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
            z4.b(mVarA2, d0VarI, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            e.a aVar2 = e.a;
            boolean z = (i3 & 112) == 32 || ((i3 & 64) != 0 && mVarA.P(mAConfirmedDisplayMessageModel));
            Object objN = mVarA.N();
            if (z || objN == m.a.a()) {
                objN = new Function1() { // from class: rz.b
                    public final Object invoke(Object obj) {
                        return MAConfirmationDisplayMessageComposeKt.MAConfirmedDisplayMessageCompose$lambda$0$0$0(mAConfirmedDisplayMessageModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            eVar3 = eVar4;
            oa.m(getAnnotatedMessageString(mAConfirmedDisplayMessageModel.getConfirmationMessage(), mAConfirmedDisplayMessageModel.getSpanContent()), u.f(aVar2, false, (Function1) objN, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (j) null, x3.w.i(24), 0, false, 0, 0, (Map) null, (Function1) null, (g3) null, mVar2, 0, 6, 261116);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: rz.c
                public final Object invoke(Object obj, Object obj2) {
                    return MAConfirmationDisplayMessageComposeKt.MAConfirmedDisplayMessageCompose$lambda$1(eVar3, mAConfirmedDisplayMessageModel, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAConfirmedDisplayMessageCompose$lambda$0$0$0(MAConfirmedDisplayMessageModel mAConfirmedDisplayMessageModel, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, mAConfirmedDisplayMessageModel.getConfirmationMessage());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAConfirmedDisplayMessageCompose$lambda$1(e eVar, MAConfirmedDisplayMessageModel mAConfirmedDisplayMessageModel, int i, int i2, m mVar, int i3) {
        MAConfirmedDisplayMessageCompose(eVar, mAConfirmedDisplayMessageModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final j3.e getAnnotatedMessageString(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "confirmationMessage");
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
        bVar2.f(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 8, (Object) null), iIntValue, length);
        j3.e eVarX2 = bVar2.x();
        objectRef.element = eVarX2;
        return eVarX2;
    }

    private static final void getConfirmationMessage(j3.e.b bVar, String str) {
        int iW = bVar.w(MAHyperionTypography.Companion.getSpanStyle-9LQNqLg$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, 8, (Object) null));
        try {
            bVar.n(str);
            Unit unit = Unit.INSTANCE;
        } finally {
            bVar.s(iW);
        }
    }
}
