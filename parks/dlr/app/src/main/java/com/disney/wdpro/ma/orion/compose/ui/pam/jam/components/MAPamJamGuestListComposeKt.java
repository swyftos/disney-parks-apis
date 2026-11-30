package com.disney.wdpro.ma.orion.compose.ui.pam.jam.components;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.b;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import com.disney.wdpro.ma.orion.compose.models.jam.pamModel.JamGuestItemComposableConfig;
import com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamGuestListComposeKt;
import d0.w0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "Lcom/disney/wdpro/ma/orion/compose/models/jam/pamModel/JamGuestItemComposableConfig;", "data", "", "MAPamJamGuestListCompose", "(Landroidx/compose/ui/e;Ljava/util/List;Ln1/m;II)V", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPamJamGuestListCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPamJamGuestListCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/jam/components/MAPamJamGuestListComposeKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,31:1\n1282#2,6:32\n*S KotlinDebug\n*F\n+ 1 MAPamJamGuestListCompose.kt\ncom/disney/wdpro/ma/orion/compose/ui/pam/jam/components/MAPamJamGuestListComposeKt\n*L\n23#1:32,6\n*E\n"})
public final class MAPamJamGuestListComposeKt {
    public static final void MAPamJamGuestListCompose(@Nullable e eVar, @NotNull final List<JamGuestItemComposableConfig> list, @Nullable m mVar, final int i, final int i2) {
        e eVar2;
        int i3;
        final e eVar3;
        Intrinsics.checkNotNullParameter(list, "data");
        m mVarA = mVar.A(1580551547);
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
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            e eVar4 = i4 != 0 ? e.a : eVar2;
            if (w.P()) {
                w.Y(1580551547, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamGuestListCompose (MAPamJamGuestListCompose.kt:16)");
            }
            e eVarD = h.d(i3.f(eVar4, 0.0f, 1, (Object) null), i0.b.k(), (x1) null, 2, (Object) null);
            LazyListState lazyListStateC = b.c(0, 0, mVarA, 0, 3);
            boolean zP = mVarA.P(list);
            Object objN = mVarA.N();
            if (zP || objN == m.a.a()) {
                objN = new Function1() { // from class: yz.h
                    public final Object invoke(Object obj) {
                        return MAPamJamGuestListComposeKt.MAPamJamGuestListCompose$lambda$0$0(list, (LazyListScope) obj);
                    }
                };
                mVarA.G(objN);
            }
            eVar3 = eVar4;
            LazyDslKt.LazyColumn(eVarD, lazyListStateC, (s2) null, false, (j.m) null, (b2.e.b) null, (w0) null, false, (OverscrollEffect) null, (Function1) objN, mVarA, 0, 508);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: yz.i
                public final Object invoke(Object obj, Object obj2) {
                    return MAPamJamGuestListComposeKt.MAPamJamGuestListCompose$lambda$1(eVar3, list, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamJamGuestListCompose$lambda$0$0(final List list, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        LazyListScope.items$default(lazyListScope, list.size(), (Function1) null, (Function1) null, v.c(436510621, true, new Function4() { // from class: yz.g
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return MAPamJamGuestListComposeKt.MAPamJamGuestListCompose$lambda$0$0$0(list, (i0.h) obj, ((Integer) obj2).intValue(), (m) obj3, ((Integer) obj4).intValue());
            }
        }), 6, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamJamGuestListCompose$lambda$0$0$0(List list, i0.h hVar, int i, m mVar, int i2) {
        Intrinsics.checkNotNullParameter(hVar, "$this$items");
        if ((i2 & 48) == 0) {
            i2 |= mVar.w(i) ? 32 : 16;
        }
        if (mVar.e((i2 & 145) != 144, i2 & 1)) {
            if (w.P()) {
                w.Y(436510621, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.pam.jam.components.MAPamJamGuestListCompose.<anonymous>.<anonymous>.<anonymous> (MAPamJamGuestListCompose.kt:24)");
            }
            MAPamJamGuestItemComposeKt.MAPamJamGuestItemCompose(null, (JamGuestItemComposableConfig) list.get(i), null, null, mVar, JamGuestItemComposableConfig.$stable << 3, 13);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MAPamJamGuestListCompose$lambda$1(e eVar, List list, int i, int i2, m mVar, int i3) {
        MAPamJamGuestListCompose(eVar, list, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
