package kj0;

import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.Message;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.format.ChoicesResponseFormat;
import i1.f6;
import i1.jg;
import i1.w7;
import i1.z7;
import j3.g3;
import java.util.ArrayList;
import java.util.List;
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
import n1.b3;
import n1.w3;
import n1.z4;
import org.bouncycastle.i18n.MessageBundle;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aK\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001aC\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u000f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a3\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"", "entryId", MessageBundle.TITLE_ENTRY, "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem;", "optionItems", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;", "reply", "Lkotlin/Function1;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem;", "", "onSelection", "o", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ChoicesResponseMessage;", "j", "(Ljava/lang/String;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/Message$ChoicesResponseMessage;Lkotlin/jvm/functions/Function1;Ln1/m;I)V", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "Landroidx/compose/ui/e;", "modifier", "color", "h", "(Ljava/lang/String;JLandroidx/compose/ui/e;JLn1/m;II)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
    private static final void h(final String str, final long j, androidx.compose.ui.e eVar, long j2, n1.m mVar, final int i, final int i2) {
        int i3;
        final androidx.compose.ui.e eVar2;
        final long jH;
        boolean z;
        n1.m mVar2;
        w3 w3VarC;
        androidx.compose.ui.e eVar3;
        androidx.compose.ui.e eVar4;
        n1.m mVarA = mVar.A(137146721);
        if ((i & 6) == 0) {
            i3 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.x(j) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                eVar2 = eVar;
                i3 |= mVarA.changed(eVar2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    jH = j2;
                    int i5 = mVarA.x(jH) ? NewHope.SENDB_BYTES : 1024;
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
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i4 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                        eVar4 = eVar3;
                        jH = ((g3) mVarA.l(jg.q())).h();
                    } else {
                        eVar4 = eVar3;
                    }
                } else {
                    mVarA.n();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    eVar4 = eVar2;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(137146721, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ListItemText (ListPickerEntry.kt:112)");
                }
                androidx.compose.ui.e eVar5 = eVar4;
                mVar2 = mVarA;
                long j3 = jH;
                jg.j(str, androidx.compose.foundation.layout.p2.n(w7.h(i3.h(androidx.compose.foundation.h.d(eVar4, j, (androidx.compose.ui.graphics.x1) null, 2, (Object) null), 0.0f, 1, (Object) null)), zj0.a.c.a.a()), j3, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, z7.a.e(mVarA, z7.b).e(), mVar2, (i3 & 14) | ((i3 >> 3) & 896), 0, 130040);
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar2 = eVar5;
                jH = j3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: kj0.z0
                    public final Object invoke(Object obj, Object obj2) {
                        return a1.i(str, j, eVar2, jH, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        eVar2 = eVar;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                jH = j2;
                if (mVarA.x(jH)) {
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
        if (mVarA.e(z, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i4 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    eVar4 = eVar3;
                    jH = ((g3) mVarA.l(jg.q())).h();
                } else {
                    eVar4 = eVar3;
                }
            } else {
                if (i4 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                    eVar4 = eVar3;
                    jH = ((g3) mVarA.l(jg.q())).h();
                } else {
                    eVar4 = eVar3;
                }
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(137146721, i3, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ListItemText (ListPickerEntry.kt:112)");
            }
            androidx.compose.ui.e eVar6 = eVar4;
            mVar2 = mVarA;
            long j4 = jH;
            jg.j(str, androidx.compose.foundation.layout.p2.n(w7.h(i3.h(androidx.compose.foundation.h.d(eVar4, j, (androidx.compose.ui.graphics.x1) null, 2, (Object) null), 0.0f, 1, (Object) null)), zj0.a.c.a.a()), j4, (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, z7.a.e(mVarA, z7.b).e(), mVar2, (i3 & 14) | ((i3 >> 3) & 896), 0, 130040);
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar2 = eVar6;
            jH = j4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.z0
                public final Object invoke(Object obj, Object obj2) {
                    return a1.i(str, j, eVar2, jH, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(String str, long j, androidx.compose.ui.e eVar, long j2, int i, int i2, n1.m mVar, int i3) {
        h(str, j, eVar, j2, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void j(final String str, final List<OptionItem.TypedOptionItem.TitleOptionItem> list, final Message.ChoicesResponseMessage choicesResponseMessage, final Function1<? super OptionItem, Unit> function1, n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        String str2;
        int i2;
        n1.m mVar2;
        long buttonBackground;
        long buttonDisabledText;
        List selectedOptions;
        OptionItem.SelectionsOptionItem selectionsOptionItem;
        List<OptionItem.TypedOptionItem.TitleOptionItem> list2 = list;
        n1.m mVarA = mVar.A(-762672213);
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (mVarA.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(list2) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(choicesResponseMessage) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function1) ? NewHope.SENDB_BYTES : 1024;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-762672213, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ListPickerColumn (ListPickerEntry.kt:57)");
            }
            String optionId = null;
            ChoicesResponseFormat content = choicesResponseMessage != null ? choicesResponseMessage.getContent() : null;
            ChoicesResponseFormat.ChoicesResponseSelectionsFormat choicesResponseSelectionsFormat = content instanceof ChoicesResponseFormat.ChoicesResponseSelectionsFormat ? (ChoicesResponseFormat.ChoicesResponseSelectionsFormat) content : null;
            if (choicesResponseSelectionsFormat != null && (selectedOptions = choicesResponseSelectionsFormat.getSelectedOptions()) != null && (selectionsOptionItem = (OptionItem.SelectionsOptionItem) CollectionsKt.firstOrNull(selectedOptions)) != null) {
                optionId = selectionsOptionItem.getOptionId();
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, aVar);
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
            z7 z7Var = z7.a;
            int i3 = z7.b;
            long listPickerTitleBackground = zj0.k.j(z7Var, mVarA, i3).getChatFeed().getListPickerTitleBackground();
            long receivedBubbleText = zj0.k.j(z7Var, mVarA, i3).getChatFeed().getReceivedBubbleText();
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: kj0.v0
                    public final Object invoke(Object obj) {
                        return a1.k((g3.g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            mVar2 = mVarA;
            int i4 = i2 & 14;
            int i5 = i2;
            String str3 = str2;
            boolean z = true;
            int i6 = i5;
            h(str3, listPickerTitleBackground, g3.u.e(aVar, true, (Function1) objN), receivedBubbleText, mVar2, i4, 0);
            mVar2.s(-1958753494);
            int size = list2.size();
            int i7 = 0;
            while (i7 < size) {
                final OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem = list2.get(i7);
                boolean zAreEqual = Intrinsics.areEqual(optionId, titleOptionItem.getOptionId());
                if (zAreEqual == z) {
                    mVar2.s(615411493);
                    buttonBackground = zj0.k.j(z7.a, mVar2, z7.b).getCommon().getButtonDisabledSelectedBackground();
                    mVar2.q();
                } else {
                    if (zAreEqual) {
                        mVar2.s(615408363);
                        mVar2.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVar2.s(615414421);
                    buttonBackground = zj0.k.j(z7.a, mVar2, z7.b).getCommon().getButtonBackground();
                    mVar2.q();
                }
                boolean zAreEqual2 = Intrinsics.areEqual(optionId, titleOptionItem.getOptionId());
                if (zAreEqual2 == z) {
                    mVar2.s(615420383);
                    buttonDisabledText = zj0.k.j(z7.a, mVar2, z7.b).getCommon().getButtonDisabledSelectedText();
                    mVar2.q();
                } else {
                    if (zAreEqual2) {
                        mVar2.s(615417255);
                        mVar2.q();
                        throw new NoWhenBranchMatchedException();
                    }
                    mVar2.s(615423127);
                    buttonDisabledText = zj0.k.j(z7.a, mVar2, z7.b).getCommon().getButtonDisabledText();
                    mVar2.q();
                }
                int i8 = size;
                i1.r0 r0Var = i1.r0.a;
                z7 z7Var2 = z7.a;
                String str4 = optionId;
                int i9 = z7.b;
                int i10 = i6;
                n1.m mVar3 = mVar2;
                int i11 = i7;
                final long j = buttonBackground;
                i1.q0 q0VarB = r0Var.b(zj0.k.j(z7Var2, mVar2, i9).getCommon().getButtonBackground(), zj0.k.j(z7Var2, mVar2, i9).getCommon().getButtonText(), j, buttonDisabledText, mVar3, i1.r0.r << 12, 0);
                f6.c((androidx.compose.ui.e) null, zj0.a.f.a.a(), zj0.k.j(z7Var2, mVar3, i9).getCommon().getListPickerBorder(), mVar3, 48, 1);
                zj0.a aVar3 = zj0.a.a;
                o0.g gVarD = o0.h.d(aVar3.a());
                boolean z2 = choicesResponseMessage == null;
                androidx.compose.foundation.layout.s2 s2VarE = androidx.compose.foundation.layout.p2.e(aVar3.a());
                boolean zP = ((i10 & 7168) == 2048) | mVar3.P(titleOptionItem);
                Object objN2 = mVar3.N();
                if (zP || objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: kj0.w0
                        public final Object invoke() {
                            return a1.l(function1, titleOptionItem);
                        }
                    };
                    mVar3.G(objN2);
                }
                z = true;
                i1.y0.m((Function0) objN2, (androidx.compose.ui.e) null, z2, gVarD, q0VarB, (i1.s0) null, (androidx.compose.foundation.t) null, s2VarE, (f0.m) null, v1.v.e(-1478206974, true, new Function3() { // from class: kj0.x0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return a1.m(titleOptionItem, j, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVar3, 54), mVar3, 817889280, 354);
                mVar2 = mVar3;
                i7 = i11 + 1;
                i6 = i10;
                optionId = str4;
                size = i8;
                list2 = list;
            }
            mVar2.q();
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
            w3VarC.a(new Function2() { // from class: kj0.y0
                public final Object invoke(Object obj, Object obj2) {
                    return a1.n(str, list, choicesResponseMessage, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.u(g0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(Function1 function1, OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem) {
        function1.invoke(titleOptionItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem, long j, f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$TextButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1478206974, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ListPickerColumn.<anonymous>.<anonymous>.<anonymous> (ListPickerEntry.kt:97)");
            }
            h(titleOptionItem.getTitleItem().getTitle(), j, null, 0L, mVar, 0, 12);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit n(String str, List list, Message.ChoicesResponseMessage choicesResponseMessage, Function1 function1, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        j(str, list, choicesResponseMessage, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void o(@NotNull final String str, @NotNull final String str2, @NotNull final List<? extends OptionItem.TypedOptionItem> list, @Nullable final Message message, @NotNull final Function1<? super OptionItem, Unit> function1, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "entryId");
        Intrinsics.checkNotNullParameter(str2, MessageBundle.TITLE_ENTRY);
        Intrinsics.checkNotNullParameter(list, "optionItems");
        Intrinsics.checkNotNullParameter(function1, "onSelection");
        n1.m mVarA = mVar.A(-374090367);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(str2) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i2 |= mVarA.P(list) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(message) ? NewHope.SENDB_BYTES : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.P(function1) ? 16384 : 8192;
        }
        if (mVarA.e((i2 & 9363) != 9362, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-374090367, i2, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ListPickerEntry (ListPickerEntry.kt:40)");
            }
            p003jj0.y0.h(null, false, str, null, null, androidx.compose.foundation.layout.p2.e(zj0.a.a.a()), 0.0f, false, null, v1.v.e(-1940854688, true, new Function2() { // from class: kj0.t0
                public final Object invoke(Object obj, Object obj2) {
                    return a1.p(str2, list, message, function1, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, ((i2 << 6) & 896) | 805503024, 473);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: kj0.u0
                public final Object invoke(Object obj, Object obj2) {
                    return a1.q(str, str2, list, message, function1, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit p(String str, List list, Message message, Function1 function1, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1940854688, i, -1, "com.salesforce.android.smi.ui.internal.screens.chatfeed.component.entry.ListPickerEntry.<anonymous> (ListPickerEntry.kt:42)");
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof OptionItem.TypedOptionItem.TitleOptionItem) {
                    arrayList.add(obj);
                }
            }
            j(str, arrayList, message instanceof Message.ChoicesResponseMessage ? (Message.ChoicesResponseMessage) message : null, function1, mVar, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(String str, String str2, List list, Message message, Function1 function1, int i, n1.m mVar, int i2) {
        o(str, str2, list, message, function1, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
