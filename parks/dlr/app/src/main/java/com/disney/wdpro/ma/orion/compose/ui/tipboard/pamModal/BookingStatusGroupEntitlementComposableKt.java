package com.disney.wdpro.ma.orion.compose.ui.tipboard.pamModal;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.e;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.models.tipboard.pamModal.BookingStatusGroupEntitlementComposableConfig;
import com.disney.wdpro.ma.orion.compose.ui.tipboard.pamModal.BookingStatusGroupEntitlementComposableKt;
import g3.d0;
import g3.g0;
import g3.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.j;
import u3.k;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/BookingStatusGroupEntitlementComposableConfig;", "config", "", "BookingStatusGroupEntitlementComposable", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/models/tipboard/pamModal/BookingStatusGroupEntitlementComposableConfig;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBookingStatusGroupEntitlementComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BookingStatusGroupEntitlementComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/tipboard/pamModal/BookingStatusGroupEntitlementComposableKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,44:1\n113#2:45\n113#2:46\n1282#3,6:47\n*S KotlinDebug\n*F\n+ 1 BookingStatusGroupEntitlementComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/tipboard/pamModal/BookingStatusGroupEntitlementComposableKt\n*L\n27#1:45\n28#1:46\n31#1:47,6\n*E\n"})
public final class BookingStatusGroupEntitlementComposableKt {
    public static final void BookingStatusGroupEntitlementComposable(@Nullable e eVar, @NotNull final BookingStatusGroupEntitlementComposableConfig bookingStatusGroupEntitlementComposableConfig, @Nullable m mVar, final int i, final int i2) {
        int i3;
        m mVar2;
        final e eVar2;
        Intrinsics.checkNotNullParameter(bookingStatusGroupEntitlementComposableConfig, "config");
        m mVarA = mVar.A(-1182807113);
        if ((i & 48) == 0) {
            i3 = ((i & 64) == 0 ? mVarA.changed(bookingStatusGroupEntitlementComposableConfig) : mVarA.P(bookingStatusGroupEntitlementComposableConfig) ? 32 : 16) | i;
        } else {
            i3 = i;
        }
        if (mVarA.e((i3 & 17) != 16, i3 & 1)) {
            e eVar3 = (i2 & 1) != 0 ? e.a : eVar;
            if (w.P()) {
                w.Y(-1182807113, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.tipboard.pamModal.BookingStatusGroupEntitlementComposable (BookingStatusGroupEntitlementComposable.kt:21)");
            }
            e eVarO = p2.o(i3.h(e.a, 0.0f, 1, (Object) null), h.h(16), h.h(4));
            boolean z = (i3 & 112) == 32 || ((i3 & 64) != 0 && mVarA.P(bookingStatusGroupEntitlementComposableConfig));
            Object objN = mVarA.N();
            if (z || objN == m.a.a()) {
                objN = new Function1() { // from class: o00.c
                    public final Object invoke(Object obj) {
                        return BookingStatusGroupEntitlementComposableKt.BookingStatusGroupEntitlementComposable$lambda$0$0(bookingStatusGroupEntitlementComposableConfig, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            oa.l(bookingStatusGroupEntitlementComposableConfig.getName().getText(), u.f(eVarO, false, (Function1) objN, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, j.h(j.b.d()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.ROMAN_400, 16, MAHyperionColors.INSTANCE.getSlate().getColor900-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), mVar2, 0, 0, 65020);
            if (w.P()) {
                w.X();
            }
            eVar2 = eVar3;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar2 = eVar;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: o00.d
                public final Object invoke(Object obj, Object obj2) {
                    return BookingStatusGroupEntitlementComposableKt.BookingStatusGroupEntitlementComposable$lambda$1(eVar2, bookingStatusGroupEntitlementComposableConfig, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookingStatusGroupEntitlementComposable$lambda$0$0(BookingStatusGroupEntitlementComposableConfig bookingStatusGroupEntitlementComposableConfig, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.f0(g0Var, bookingStatusGroupEntitlementComposableConfig.getName().getAccessibilityText());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BookingStatusGroupEntitlementComposable$lambda$1(e eVar, BookingStatusGroupEntitlementComposableConfig bookingStatusGroupEntitlementComposableConfig, int i, int i2, m mVar, int i3) {
        BookingStatusGroupEntitlementComposable(eVar, bookingStatusGroupEntitlementComposableConfig, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
