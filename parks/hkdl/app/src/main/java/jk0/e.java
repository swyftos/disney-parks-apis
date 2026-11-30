package jk0;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v1;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.twobigears.audio360.AudioEngine;
import g1.d1;
import g1.u7;
import g3.z2;
import java.util.List;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aJ\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005H\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$ParticipantClientMenuOptionItem;", "menuItems", "Lkotlin/Function1;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "Lkotlin/ParameterName;", "name", "optionItem", "", "onSelectMenuItem", "e", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nClientMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClientMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/options/components/ClientMenuKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,73:1\n1282#2,6:74\n1282#2,6:82\n1282#2,6:89\n1878#3,2:80\n1880#3:88\n*S KotlinDebug\n*F\n+ 1 ClientMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/options/components/ClientMenuKt\n*L\n34#1:74,6\n45#1:82,6\n70#1:89,6\n42#1:80,2\n42#1:88\n*E\n"})
public final class e {
    public static final void e(Modifier modifier, final List<OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem> list, final Function1<? super OptionItem, Unit> function1, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(list, "menuItems");
        Intrinsics.checkNotNullParameter(function1, "onSelectMenuItem");
        Composer composerD = composer.D(868112090);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(function1) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if (composerD.g((i3 & 147) != 146, i3 & 1)) {
            modifier3 = i4 != 0 ? Modifier.a : modifier2;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(868112090, i3, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.ClientMenu (ClientMenu.kt:28)");
            }
            final String strA = b3.h.a(kj0.h.O0, composerD, 0);
            boolean zChanged = composerD.changed(strA);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: jk0.a
                    public final Object invoke(Object obj) {
                        return e.f(strA, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            k1.s.f(d3.u.f(modifier3, false, (Function1) objO, 1, (Object) null), true, d1.a.b(pk0.k.j(u7.a, composerD, u7.b).getOptions().getParticipantClientMenuItemBackground(), 0L, 0L, 0L, composerD, d1.b << 12, 14), s1.v.e(374823371, true, new Function3() { // from class: jk0.b
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return e.g(list, function1, (androidx.compose.foundation.layout.e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 3120, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: jk0.c
                public final Object invoke(Object obj, Object obj2) {
                    return e.i(modifier3, list, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.k0(f0Var, str);
        d3.d0.B0(f0Var, true);
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(List list, final Function1 function1, androidx.compose.foundation.layout.e0 e0Var, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(e0Var, "$this$CardMenu");
        if (composer2.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(374823371, i, -1, "com.salesforce.android.smi.ui.internal.screens.options.components.ClientMenu.<anonymous> (ClientMenu.kt:41)");
            }
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem participantClientMenuOptionItem = (OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem) obj;
                String title = participantClientMenuOptionItem.getTitle();
                boolean zChanged = composer2.changed(function1) | composer2.R(participantClientMenuOptionItem);
                Object objO = composer2.O();
                if (zChanged || objO == Composer.a.a()) {
                    objO = new Function0() { // from class: jk0.d
                        public final Object invoke() {
                            return e.h(function1, participantClientMenuOptionItem);
                        }
                    };
                    composer2.I(objO);
                }
                Function0 function0 = (Function0) objO;
                boolean z = i3 == list.size();
                int iF = r3.j.b.f();
                u7 u7Var = u7.a;
                int i4 = u7.b;
                k1.s.i(null, title, null, null, function0, z, iF, z2.c(u7Var.e(composer2, i4).C(), 0L, 0L, k3.d0.b.f(), (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777211, (Object) null), g1.s0.a.w(pk0.k.j(u7Var, composer2, i4).getOptions().getParticipantClientMenuItemBackground(), pk0.k.j(u7Var, composer2, i4).getOptions().getParticipantClientMenuItemText(), 0L, 0L, composer, g1.s0.r << 12, 12), pk0.k.j(u7Var, composer, i4).getOptions().getParticipantClientMenuItemFocusBackground(), composer, 0, 13);
                composer2 = composer;
                i2 = i3;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(Function1 function1, OptionItem.TypedOptionItem.ParticipantClientMenuOptionItem participantClientMenuOptionItem) {
        function1.invoke(participantClientMenuOptionItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Modifier modifier, List list, Function1 function1, int i, int i2, Composer composer, int i3) {
        e(modifier, list, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
