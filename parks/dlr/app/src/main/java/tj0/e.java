package tj0;

import androidx.compose.ui.graphics.v1;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import i1.c1;
import i1.z7;
import j3.g3;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aJ\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005H\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ParticipantClientMenuOptionItem;", "menuItems", "Lkotlin/Function1;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "Lkotlin/ParameterName;", "name", "optionItem", "", "onSelectMenuItem", "e", "(Landroidx/compose/ui/e;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClientMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClientMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/options/components/ClientMenuKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n1282#2,6:74\n1282#2,6:82\n1282#2,6:89\n1878#3,2:80\n1880#3:88\n*S KotlinDebug\n*F\n+ 1 ClientMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/options/components/ClientMenuKt\n*L\n34#1:74,6\n45#1:82,6\n70#1:89,6\n42#1:80,2\n42#1:88\n*E\n"})
public final class e {
    public static final void e(@Nullable androidx.compose.ui.e eVar, @NotNull final List<OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem> list, @NotNull final Function1<? super OptionItem, Unit> function1, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final androidx.compose.ui.e eVar3;
        Intrinsics.checkNotNullParameter(list, "menuItems");
        Intrinsics.checkNotNullParameter(function1, "onSelectMenuItem");
        n1.m mVarA = mVar.A(868112090);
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
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.P(function1) ? 256 : 128;
        }
        if (mVarA.e((i3 & 147) != 146, i3 & 1)) {
            eVar3 = i4 != 0 ? androidx.compose.ui.e.a : eVar2;
            if (n1.w.P()) {
                n1.w.Y(868112090, i3, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.ClientMenu (ClientMenu.kt:28)");
            }
            final String strA = e3.h.a(ui0.h.O0, mVarA, 0);
            boolean zChanged = mVarA.changed(strA);
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: tj0.a
                    public final Object invoke(Object obj) {
                        return e.f(strA, (g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            p004xi0.s.f(g3.u.f(eVar3, false, (Function1) objN, 1, (Object) null), true, c1.a.b(zj0.k.j(z7.a, mVarA, z7.b).getOptions().getParticipantClientMenuItemBackground(), 0L, 0L, 0L, mVarA, c1.b << 12, 14), v1.v.e(374823371, true, new Function3() { // from class: tj0.b
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return e.g(list, function1, (androidx.compose.foundation.layout.f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 3120, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: tj0.c
                public final Object invoke(Object obj, Object obj2) {
                    return e.i(eVar3, list, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.m0(g0Var, str);
        g3.d0.F0(g0Var, true);
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(List list, final Function1 function1, androidx.compose.foundation.layout.f0 f0Var, n1.m mVar, int i) {
        n1.m mVar2 = mVar;
        Intrinsics.checkNotNullParameter(f0Var, "$this$CardMenu");
        if (mVar2.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(374823371, i, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.ClientMenu.<anonymous> (ClientMenu.kt:41)");
            }
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem participantClientMenuOptionItem = (OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem) obj;
                String title = participantClientMenuOptionItem.getTitle();
                boolean zChanged = mVar2.changed(function1) | mVar2.P(participantClientMenuOptionItem);
                Object objN = mVar2.N();
                if (zChanged || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: tj0.d
                        public final Object invoke() {
                            return e.h(function1, participantClientMenuOptionItem);
                        }
                    };
                    mVar2.G(objN);
                }
                Function0 function0 = (Function0) objN;
                boolean z = i3 == list.size();
                int iF = u3.j.b.f();
                z7 z7Var = z7.a;
                int i4 = z7.b;
                p004xi0.s.i(null, title, null, null, function0, z, iF, g3.c(z7Var.e(mVar2, i4).E(), 0L, 0L, n3.e0.b.f(), (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777211, (Object) null), i1.r0.a.w(zj0.k.j(z7Var, mVar2, i4).getOptions().getParticipantClientMenuItemBackground(), zj0.k.j(z7Var, mVar2, i4).getOptions().getParticipantClientMenuItemText(), 0L, 0L, mVar, i1.r0.r << 12, 12), zj0.k.j(z7Var, mVar, i4).getOptions().getParticipantClientMenuItemFocusBackground(), mVar, 0, 13);
                mVar2 = mVar;
                i2 = i3;
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function1 function1, OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem participantClientMenuOptionItem) {
        function1.invoke(participantClientMenuOptionItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(androidx.compose.ui.e eVar, List list, Function1 function1, int i, int i2, n1.m mVar, int i3) {
        e(eVar, list, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
