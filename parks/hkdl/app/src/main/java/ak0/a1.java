package ak0;

import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesResponseFormat;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.b6;
import g1.r7;
import g1.u7;
import g3.z2;
import java.util.ArrayList;
import java.util.List;
import k1.d3;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aK\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001aC\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u000f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a3\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"", "entryId", "title", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem;", "optionItems", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "reply", "Lkotlin/Function1;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "", "onSelection", "o", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ChoicesResponseMessage;", "j", "(Ljava/lang/String;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ChoicesResponseMessage;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "Landroidx/compose/ui/Modifier;", "modifier", "color", "h", "(Ljava/lang/String;JLandroidx/compose/ui/Modifier;JLandroidx/compose/runtime/Composer;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListPickerEntry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListPickerEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/ListPickerEntryKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,144:1\n87#2:145\n83#2,10:146\n94#2:198\n80#3,6:156\n87#3,3:171\n90#3,2:180\n94#3:197\n391#4,9:162\n400#4:182\n401#4,2:195\n4360#5,6:174\n1282#6,6:183\n1282#6,6:189\n1282#6,6:211\n75#7:199\n808#8,11:200\n*S KotlinDebug\n*F\n+ 1 ListPickerEntry.kt\ncom/salesforce/android/smi/ui/internal/screens/chatfeed/component/entry/ListPickerEntryKt\n*L\n61#1:145\n61#1:146,10\n61#1:198\n61#1:156,6\n61#1:171,3\n61#1:180,2\n61#1:197\n61#1:162,9\n61#1:182\n61#1:195,2\n61#1:174,6\n66#1:183,6\n92#1:189,6\n141#1:211,6\n112#1:199\n45#1:200,11\n*E\n"})
public final class a1 {
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:66:0x011f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0125  */
    /* JADX WARN: Code duplicated, block: B:71:0x0130  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    private static final void h(final String str, final long j, Modifier modifier, long j2, Composer composer, final int i, final int i2) {
        int i3;
        final Modifier modifier2;
        final long jH;
        boolean z;
        Composer composer2;
        d3 d3VarF;
        Modifier modifier3;
        Modifier modifier4;
        Composer composerD = composer.D(137146721);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.A(j) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    jH = j2;
                    int i5 = composerD.A(jH) ? 2048 : 1024;
                    i3 |= i5;
                } else {
                    jH = j2;
                }
                i3 |= i5;
            } else {
                jH = j2;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                composerD.S();
                if ((i & 1) != 0 || composerD.s()) {
                    if (i4 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        modifier4 = modifier3;
                        jH = ((z2) composerD.p(af.i())).h();
                    } else {
                        modifier4 = modifier3;
                    }
                } else {
                    composerD.r();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    modifier4 = modifier2;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(137146721, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ListItemText (ListPickerEntry.kt:112)");
                }
                Modifier modifier5 = modifier4;
                composer2 = composerD;
                long j3 = jH;
                af.g(str, androidx.compose.foundation.layout.o2.n(r7.h(g3.h(androidx.compose.foundation.h.d(modifier4, j, (androidx.compose.ui.graphics.x1) null, 2, (Object) null), 0.0f, 1, (Object) null)), pk0.a.c.a.a()), j3, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(r3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, u7.a.e(composerD, u7.b).c(), composer2, (i3 & 14) | ((i3 >> 3) & 896), 0, 130040);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier2 = modifier5;
                jH = j3;
            } else {
                composer2 = composerD;
                composer2.r();
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ak0.z0
                    public final Object invoke(Object obj, Object obj2) {
                        return a1.i(str, j, modifier2, jH, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                jH = j2;
                if (composerD.A(jH)) {
                }
                i3 |= i5;
            } else {
                jH = j2;
            }
            i3 |= i5;
        } else {
            jH = j2;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    modifier4 = modifier3;
                    jH = ((z2) composerD.p(af.i())).h();
                } else {
                    modifier4 = modifier3;
                }
            } else {
                if (i4 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    modifier4 = modifier3;
                    jH = ((z2) composerD.p(af.i())).h();
                } else {
                    modifier4 = modifier3;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(137146721, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ListItemText (ListPickerEntry.kt:112)");
            }
            Modifier modifier6 = modifier4;
            composer2 = composerD;
            long j4 = jH;
            af.g(str, androidx.compose.foundation.layout.o2.n(r7.h(g3.h(androidx.compose.foundation.h.d(modifier4, j, (androidx.compose.ui.graphics.x1) null, 2, (Object) null), 0.0f, 1, (Object) null)), pk0.a.c.a.a()), j4, (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(r3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, u7.a.e(composerD, u7.b).c(), composer2, (i3 & 14) | ((i3 >> 3) & 896), 0, 130040);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier2 = modifier6;
            jH = j4;
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.z0
                public final Object invoke(Object obj, Object obj2) {
                    return a1.i(str, j, modifier2, jH, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(String str, long j, Modifier modifier, long j2, int i, int i2, Composer composer, int i3) {
        h(str, j, modifier, j2, composer, k1.k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void j(final String str, final List<OptionItem.TypedOptionItem.TitleOptionItem> list, final Message.ChoicesResponseMessage choicesResponseMessage, final Function1<? super OptionItem, Unit> function1, Composer composer, final int i) throws NoWhenBranchMatchedException {
        String str2;
        int i2;
        Composer composer2;
        long buttonBackground;
        long buttonDisabledText;
        List selectedOptions;
        OptionItem.SelectionsOptionItem selectionsOptionItem;
        List<OptionItem.TypedOptionItem.TitleOptionItem> list2 = list;
        Composer composerD = composer.D(-762672213);
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (composerD.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(list2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(choicesResponseMessage) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.R(function1) ? 2048 : 1024;
        }
        if (composerD.g((i2 & 1171) != 1170, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-762672213, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ListPickerColumn (ListPickerEntry.kt:57)");
            }
            String optionId = null;
            ChoicesResponseFormat content = choicesResponseMessage != null ? choicesResponseMessage.getContent() : null;
            ChoicesResponseFormat.ChoicesResponseSelectionsFormat choicesResponseSelectionsFormat = content instanceof ChoicesResponseFormat.ChoicesResponseSelectionsFormat ? (ChoicesResponseFormat.ChoicesResponseSelectionsFormat) content : null;
            if (choicesResponseSelectionsFormat != null && (selectedOptions = choicesResponseSelectionsFormat.getSelectedOptions()) != null && (selectionsOptionItem = (OptionItem.SelectionsOptionItem) CollectionsKt.firstOrNull(selectedOptions)) != null) {
                optionId = selectionsOptionItem.getOptionId();
            }
            Modifier.a aVar = Modifier.a;
            u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, aVar);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            u7 u7Var = u7.a;
            int i3 = u7.b;
            long listPickerTitleBackground = pk0.k.j(u7Var, composerD, i3).getChatFeed().getListPickerTitleBackground();
            long receivedBubbleText = pk0.k.j(u7Var, composerD, i3).getChatFeed().getReceivedBubbleText();
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: ak0.v0
                    public final Object invoke(Object obj) {
                        return a1.k((d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            composer2 = composerD;
            int i4 = i2 & 14;
            int i5 = i2;
            String str3 = str2;
            boolean z = true;
            int i6 = i5;
            h(str3, listPickerTitleBackground, d3.u.e(aVar, true, (Function1) objO), receivedBubbleText, composer2, i4, 0);
            composer2.v(-1958753494);
            int size = list2.size();
            int i7 = 0;
            while (i7 < size) {
                final OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem = list2.get(i7);
                boolean zAreEqual = Intrinsics.areEqual(optionId, titleOptionItem.getOptionId());
                if (zAreEqual == z) {
                    composer2.v(615411493);
                    buttonBackground = pk0.k.j(u7.a, composer2, u7.b).getCommon().getButtonDisabledSelectedBackground();
                    composer2.t();
                } else {
                    if (zAreEqual) {
                        composer2.v(615408363);
                        composer2.t();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer2.v(615414421);
                    buttonBackground = pk0.k.j(u7.a, composer2, u7.b).getCommon().getButtonBackground();
                    composer2.t();
                }
                boolean zAreEqual2 = Intrinsics.areEqual(optionId, titleOptionItem.getOptionId());
                if (zAreEqual2 == z) {
                    composer2.v(615420383);
                    buttonDisabledText = pk0.k.j(u7.a, composer2, u7.b).getCommon().getButtonDisabledSelectedText();
                    composer2.t();
                } else {
                    if (zAreEqual2) {
                        composer2.v(615417255);
                        composer2.t();
                        throw new NoWhenBranchMatchedException();
                    }
                    composer2.v(615423127);
                    buttonDisabledText = pk0.k.j(u7.a, composer2, u7.b).getCommon().getButtonDisabledText();
                    composer2.t();
                }
                int i8 = size;
                g1.s0 s0Var = g1.s0.a;
                u7 u7Var2 = u7.a;
                String str4 = optionId;
                int i9 = u7.b;
                int i10 = i6;
                Composer composer3 = composer2;
                int i11 = i7;
                final long j = buttonBackground;
                g1.r0 r0VarB = s0Var.b(pk0.k.j(u7Var2, composer2, i9).getCommon().getButtonBackground(), pk0.k.j(u7Var2, composer2, i9).getCommon().getButtonText(), j, buttonDisabledText, composer3, g1.s0.r << 12, 0);
                b6.c((Modifier) null, pk0.a.f.a.a(), pk0.k.j(u7Var2, composer3, i9).getCommon().getListPickerBorder(), composer3, 48, 1);
                pk0.a aVar3 = pk0.a.a;
                n0.g gVarD = n0.h.d(aVar3.a());
                boolean z2 = choicesResponseMessage == null;
                androidx.compose.foundation.layout.r2 r2VarE = androidx.compose.foundation.layout.o2.e(aVar3.a());
                boolean zR = ((i10 & 7168) == 2048) | composer3.R(titleOptionItem);
                Object objO2 = composer3.O();
                if (zR || objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: ak0.w0
                        public final Object invoke() {
                            return a1.l(function1, titleOptionItem);
                        }
                    };
                    composer3.I(objO2);
                }
                z = true;
                g1.z0.m((Function0) objO2, (Modifier) null, z2, gVarD, r0VarB, (g1.t0) null, (androidx.compose.foundation.t) null, r2VarE, (e0.m) null, s1.v.e(-1478206974, true, new Function3() { // from class: ak0.x0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return a1.m(titleOptionItem, j, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer3, 54), composer3, 817889280, 354);
                composer2 = composer3;
                i7 = i11 + 1;
                i6 = i10;
                optionId = str4;
                size = i8;
                list2 = list;
            }
            composer2.t();
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.y0
                public final Object invoke(Object obj, Object obj2) {
                    return a1.n(str, list, choicesResponseMessage, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.s(f0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Function1 function1, OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem) {
        function1.invoke(titleOptionItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem, long j, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$TextButton");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1478206974, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ListPickerColumn.<anonymous>.<anonymous>.<anonymous> (ListPickerEntry.kt:97)");
            }
            h(titleOptionItem.getTitleItem().getTitle(), j, null, 0L, composer, 0, 12);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit n(String str, List list, Message.ChoicesResponseMessage choicesResponseMessage, Function1 function1, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        j(str, list, choicesResponseMessage, function1, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void o(final String str, final String str2, final List<? extends OptionItem.TypedOptionItem> list, final Message message, final Function1<? super OptionItem, Unit> function1, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(list, "optionItems");
        Intrinsics.checkNotNullParameter(function1, "onSelection");
        Composer composerD = composer.D(-374090367);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(list) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.R(message) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.R(function1) ? 16384 : 8192;
        }
        if (composerD.g((i2 & 9363) != 9362, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-374090367, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ListPickerEntry (ListPickerEntry.kt:40)");
            }
            p003zj0.y0.h(null, false, str, null, null, androidx.compose.foundation.layout.o2.e(pk0.a.a.a()), 0.0f, false, null, s1.v.e(-1940854688, true, new Function2() { // from class: ak0.t0
                public final Object invoke(Object obj, Object obj2) {
                    return a1.p(str2, list, message, function1, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, ((i2 << 6) & 896) | 805503024, 473);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ak0.u0
                public final Object invoke(Object obj, Object obj2) {
                    return a1.q(str, str2, list, message, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit p(String str, List list, Message message, Function1 function1, Composer composer, int i) throws NoWhenBranchMatchedException {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1940854688, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ListPickerEntry.<anonymous> (ListPickerEntry.kt:42)");
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof OptionItem.TypedOptionItem.TitleOptionItem) {
                    arrayList.add(obj);
                }
            }
            j(str, arrayList, message instanceof Message.ChoicesResponseMessage ? (Message.ChoicesResponseMessage) message : null, function1, composer, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(String str, String str2, List list, Message message, Function1 function1, int i, Composer composer, int i2) {
        o(str, str2, list, message, function1, composer, k1.k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
