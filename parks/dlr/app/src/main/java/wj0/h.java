package wj0;

import androidx.compose.foundation.layout.i3;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListField;
import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListValue;
import g3.d0;
import g3.g0;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.e4;
import n1.i4;
import n1.j4;
import n1.w;
import n1.w3;
import n1.z1;
import o3.u;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a;\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u0015²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000e\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\nX\u008a\u0084\u0002²\u0006\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00108\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0014\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "readOnly", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListField;", "preChatField", "displayValidationErrors", "Lo3/u;", "imeOptions", "", "f", "(Landroidx/compose/ui/e;ZLcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListField;ZLo3/u;Ln1/m;II)V", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "validationError", "isSelected", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListValue;", "list", "selectedField", "", "selectedIndex", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreChatSelectionField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreChatSelectionField.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/fields/PreChatSelectionFieldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,136:1\n1282#2,6:137\n1282#2,6:143\n1282#2,3:149\n1285#2,3:153\n1282#2,3:156\n1285#2,3:160\n1282#2,3:163\n1285#2,3:173\n1282#2,6:176\n1282#2,6:182\n1056#3:152\n360#3,7:166\n1#4:159\n85#5:188\n117#5,2:189\n85#5:191\n117#5,2:192\n85#5:194\n85#5:195\n117#5,2:196\n78#6:198\n111#6,2:199\n*S KotlinDebug\n*F\n+ 1 PreChatSelectionField.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/fields/PreChatSelectionFieldKt\n*L\n39#1:137,6\n53#1:143,6\n57#1:149,3\n57#1:153,3\n61#1:156,3\n61#1:160,3\n78#1:163,3\n78#1:173,3\n91#1:176,6\n108#1:182,6\n58#1:152\n80#1:166,7\n39#1:188\n39#1:189,2\n53#1:191\n53#1:192,2\n57#1:194\n61#1:195\n61#1:196,2\n78#1:198\n78#1:199,2\n*E\n"})
public final class h {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 PreChatSelectionField.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/fields/PreChatSelectionFieldKt\n*L\n1#1,328:1\n58#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues(Integer.valueOf(((ChoiceListValue) t).getOrder()), Integer.valueOf(((ChoiceListValue) t2).getOrder()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01be  */
    /* JADX WARN: Code duplicated, block: B:108:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e2 A[LOOP:2: B:106:0x01c7->B:111:0x01e2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x0218  */
    /* JADX WARN: Code duplicated, block: B:123:0x0236  */
    /* JADX WARN: Code duplicated, block: B:127:0x0261  */
    /* JADX WARN: Code duplicated, block: B:134:0x027a  */
    /* JADX WARN: Code duplicated, block: B:137:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:139:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:145:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:149:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:150:0x01e8 A[EDGE_INSN: B:150:0x01e8->B:113:0x01e8 BREAK  A[LOOP:2: B:106:0x01c7->B:111:0x01e2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:53:0x009e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code duplicated, block: B:76:0x013d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x013f  */
    /* JADX WARN: Code duplicated, block: B:80:0x014f  */
    /* JADX WARN: Code duplicated, block: B:87:0x016f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0181  */
    public static final void f(@Nullable androidx.compose.ui.e eVar, final boolean z, @NotNull final ChoiceListField choiceListField, boolean z2, @NotNull final u uVar, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        final boolean z3;
        int i4;
        boolean z4;
        final androidx.compose.ui.e eVar3;
        final boolean z5;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        int i5;
        boolean z6;
        Object objN;
        final b2 b2Var;
        ChoiceListValue choiceListValue;
        Object objN2;
        n1.m.a aVar;
        final b2 b2Var2;
        Object objN3;
        b2 b2Var3;
        Object objN4;
        final b2 b2Var4;
        Object objN5;
        final z1 z1Var;
        final String strB;
        boolean zChanged;
        Object objN6;
        boolean z7;
        boolean zP;
        Object objN7;
        boolean z8;
        Iterator<ChoiceListValue> it;
        int i6;
        ChoiceListValue choiceListValueT;
        String choiceListValueName;
        ListIterator<ChoiceListValue> listIterator;
        ChoiceListValue choiceListValuePrevious;
        ChoiceListValue choiceListValue2;
        Iterator<T> it2;
        Object next;
        int i7;
        Intrinsics.checkNotNullParameter(choiceListField, "preChatField");
        Intrinsics.checkNotNullParameter(uVar, "imeOptions");
        n1.m mVarA = mVar.A(-278710919);
        int i8 = i2 & 1;
        if (i8 != 0) {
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
            i3 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.P(choiceListField) ? 256 : 128;
        }
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                i3 |= mVarA.t(z3) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if (mVarA.changed(uVar)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i4 = i3;
            if ((i4 & 9363) != 9362) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (mVarA.e(z4, i4 & 1)) {
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z3 = false;
                }
                if (w.P()) {
                    w.Y(-278710919, i4, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatSelectionField (PreChatSelectionField.kt:37)");
                }
                i5 = i4 & 7168;
                if (i5 == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objN = mVarA.N();
                if (z6 || objN == n1.m.a.a()) {
                    objN = j4.i(choiceListField.getErrorType(), (i4) null, 2, (Object) null);
                    mVarA.G(objN);
                }
                b2Var = (b2) objN;
                choiceListValue = new ChoiceListValue(-1, "", "", true, e3.h.a(ui0.h.P0, mVarA, 0));
                Object[] objArr = new Object[0];
                objN2 = mVarA.N();
                aVar = n1.m.a;
                if (objN2 == aVar.a()) {
                    objN2 = new Function0() { // from class: wj0.c
                        public final Object invoke() {
                            return h.p();
                        }
                    };
                    mVarA.G(objN2);
                }
                b2Var2 = (b2) x1.h.g(objArr, (Function0) objN2, mVarA, 48);
                objN3 = mVarA.N();
                if (objN3 == aVar.a()) {
                    objN3 = j4.i(CollectionsKt.sortedWith(CollectionsKt.plus(choiceListField.getChoiceList().getChoiceListValues(), choiceListValue), new a()), (i4) null, 2, (Object) null);
                    mVarA.G(objN3);
                }
                b2Var3 = (b2) objN3;
                objN4 = mVarA.N();
                if (objN4 == aVar.a()) {
                    if (z) {
                        it2 = s(b2Var3).iterator();
                        do {
                            if (it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!Intrinsics.areEqual(((ChoiceListValue) next).getChoiceListValueName(), choiceListField.getUserInput()));
                        choiceListValue2 = (ChoiceListValue) next;
                    } else {
                        List<ChoiceListValue> listS = s(b2Var3);
                        listIterator = listS.listIterator(listS.size());
                        do {
                            if (listIterator.hasPrevious()) {
                                choiceListValuePrevious = null;
                                break;
                            }
                            choiceListValuePrevious = listIterator.previous();
                        } while (!choiceListValuePrevious.isDefaultValue());
                        choiceListValue2 = choiceListValuePrevious;
                    }
                    objN4 = j4.i(choiceListValue2, (i4) null, 2, (Object) null);
                    mVarA.G(objN4);
                }
                b2Var4 = (b2) objN4;
                if (!q(b2Var2) && (choiceListValueT = t(b2Var4)) != null && (choiceListValueName = choiceListValueT.getChoiceListValueName()) != null) {
                    choiceListField.setUserInput(choiceListValueName);
                }
                objN5 = mVarA.N();
                if (objN5 == n1.m.a.a()) {
                    it = s(b2Var3).iterator();
                    i6 = 0;
                    while (true) {
                        if (it.hasNext()) {
                            i6 = -1;
                            break;
                        } else if (Intrinsics.areEqual(it.next().getChoiceListValueName(), choiceListField.getUserInput())) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    objN5 = e4.a(i6);
                    mVarA.G(objN5);
                }
                z1Var = (z1) objN5;
                int i10 = (i4 >> 6) & 14;
                String strD = xj0.a.d(choiceListField, mVarA, i10);
                strB = xj0.a.b(choiceListField, mVarA, i10);
                androidx.compose.ui.e eVarH = i3.h(eVar4, 0.0f, 1, (Object) null);
                zChanged = mVarA.changed(strB);
                objN6 = mVarA.N();
                if (zChanged || objN6 == n1.m.a.a()) {
                    objN6 = new Function1() { // from class: wj0.d
                        public final Object invoke(Object obj) {
                            return h.k(strB, (g0) obj);
                        }
                    };
                    mVarA.G(objN6);
                }
                androidx.compose.ui.e eVarF = g3.u.f(eVarH, false, (Function1) objN6, 1, (Object) null);
                if (choiceListField.isEditable() || z) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                List<ChoiceListValue> listS2 = s(b2Var3);
                PreChatErrorType preChatErrorTypeG = g(b2Var);
                v1.b bVarE = v.e(-694254093, true, new Function2() { // from class: wj0.e
                    public final Object invoke(Object obj, Object obj2) {
                        return h.l(z3, choiceListField, b2Var, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA, 54);
                int i11 = i(z1Var);
                zP = mVarA.P(choiceListField) | mVarA.changed(b2Var2) | (i5 == 2048) | mVarA.changed(b2Var);
                objN7 = mVarA.N();
                if (!zP || objN7 == n1.m.a.a()) {
                    final boolean z9 = z3;
                    Function2 function2 = new Function2() { // from class: wj0.f
                        public final Object invoke(Object obj, Object obj2) {
                            return h.m(choiceListField, z9, z1Var, b2Var4, b2Var2, b2Var, ((Integer) obj).intValue(), (ChoiceListValue) obj2);
                        }
                    };
                    z8 = z9;
                    mVarA.G(function2);
                    objN7 = function2;
                } else {
                    z8 = z3;
                }
                eVar3 = eVar4;
                vj0.q.l(eVarF, z7, strD, listS2, preChatErrorTypeG, bVarE, i11, uVar, (Function2) objN7, mVarA, ((i4 << 9) & 29360128) | 196608, 0);
                if (w.P()) {
                    w.X();
                }
                z5 = z8;
            } else {
                mVarA.n();
                eVar3 = eVar2;
                z5 = z3;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: wj0.g
                    public final Object invoke(Object obj, Object obj2) {
                        return h.n(eVar3, z, choiceListField, z5, uVar, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z3 = z2;
        if ((i & 24576) == 0) {
            if (mVarA.changed(uVar)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i3 |= i7;
        }
        i4 = i3;
        if ((i4 & 9363) != 9362) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (mVarA.e(z4, i4 & 1)) {
            if (i8 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i9 != 0) {
                z3 = false;
            }
            if (w.P()) {
                w.Y(-278710919, i4, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatSelectionField (PreChatSelectionField.kt:37)");
            }
            i5 = i4 & 7168;
            if (i5 == 2048) {
                z6 = true;
            } else {
                z6 = false;
            }
            objN = mVarA.N();
            if (z6) {
                objN = j4.i(choiceListField.getErrorType(), (i4) null, 2, (Object) null);
                mVarA.G(objN);
            } else {
                objN = j4.i(choiceListField.getErrorType(), (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            b2Var = (b2) objN;
            choiceListValue = new ChoiceListValue(-1, "", "", true, e3.h.a(ui0.h.P0, mVarA, 0));
            Object[] objArr2 = new Object[0];
            objN2 = mVarA.N();
            aVar = n1.m.a;
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: wj0.c
                    public final Object invoke() {
                        return h.p();
                    }
                };
                mVarA.G(objN2);
            }
            b2Var2 = (b2) x1.h.g(objArr2, (Function0) objN2, mVarA, 48);
            objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = j4.i(CollectionsKt.sortedWith(CollectionsKt.plus(choiceListField.getChoiceList().getChoiceListValues(), choiceListValue), new a()), (i4) null, 2, (Object) null);
                mVarA.G(objN3);
            }
            b2Var3 = (b2) objN3;
            objN4 = mVarA.N();
            if (objN4 == aVar.a()) {
                if (z) {
                    it2 = s(b2Var3).iterator();
                    do {
                        if (it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.areEqual(((ChoiceListValue) next).getChoiceListValueName(), choiceListField.getUserInput()));
                    choiceListValue2 = (ChoiceListValue) next;
                } else {
                    List<ChoiceListValue> listS3 = s(b2Var3);
                    listIterator = listS3.listIterator(listS3.size());
                    do {
                        if (listIterator.hasPrevious()) {
                            choiceListValuePrevious = null;
                            break;
                        }
                        choiceListValuePrevious = listIterator.previous();
                    } while (!choiceListValuePrevious.isDefaultValue());
                    choiceListValue2 = choiceListValuePrevious;
                }
                objN4 = j4.i(choiceListValue2, (i4) null, 2, (Object) null);
                mVarA.G(objN4);
            }
            b2Var4 = (b2) objN4;
            if (!q(b2Var2)) {
                choiceListField.setUserInput(choiceListValueName);
            }
            objN5 = mVarA.N();
            if (objN5 == n1.m.a.a()) {
                it = s(b2Var3).iterator();
                i6 = 0;
                while (true) {
                    if (it.hasNext()) {
                        i6 = -1;
                        break;
                    } else {
                        if (Intrinsics.areEqual(it.next().getChoiceListValueName(), choiceListField.getUserInput())) {
                            break;
                            break;
                        }
                        i6++;
                    }
                }
                objN5 = e4.a(i6);
                mVarA.G(objN5);
            }
            z1Var = (z1) objN5;
            int i12 = (i4 >> 6) & 14;
            String strD2 = xj0.a.d(choiceListField, mVarA, i12);
            strB = xj0.a.b(choiceListField, mVarA, i12);
            androidx.compose.ui.e eVarH2 = i3.h(eVar4, 0.0f, 1, (Object) null);
            zChanged = mVarA.changed(strB);
            objN6 = mVarA.N();
            if (zChanged) {
                objN6 = new Function1() { // from class: wj0.d
                    public final Object invoke(Object obj) {
                        return h.k(strB, (g0) obj);
                    }
                };
                mVarA.G(objN6);
            } else {
                objN6 = new Function1() { // from class: wj0.d
                    public final Object invoke(Object obj) {
                        return h.k(strB, (g0) obj);
                    }
                };
                mVarA.G(objN6);
            }
            androidx.compose.ui.e eVarF2 = g3.u.f(eVarH2, false, (Function1) objN6, 1, (Object) null);
            if (choiceListField.isEditable()) {
                z7 = false;
            } else {
                z7 = false;
            }
            List<ChoiceListValue> listS4 = s(b2Var3);
            PreChatErrorType preChatErrorTypeG2 = g(b2Var);
            v1.b bVarE2 = v.e(-694254093, true, new Function2() { // from class: wj0.e
                public final Object invoke(Object obj, Object obj2) {
                    return h.l(z3, choiceListField, b2Var, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54);
            int i13 = i(z1Var);
            zP = mVarA.P(choiceListField) | mVarA.changed(b2Var2) | (i5 == 2048) | mVarA.changed(b2Var);
            objN7 = mVarA.N();
            if (zP) {
                final boolean z10 = z3;
                Function2 function3 = new Function2() { // from class: wj0.f
                    public final Object invoke(Object obj, Object obj2) {
                        return h.m(choiceListField, z10, z1Var, b2Var4, b2Var2, b2Var, ((Integer) obj).intValue(), (ChoiceListValue) obj2);
                    }
                };
                z8 = z10;
                mVarA.G(function3);
                objN7 = function3;
            } else {
                final boolean z11 = z3;
                Function2 function4 = new Function2() { // from class: wj0.f
                    public final Object invoke(Object obj, Object obj2) {
                        return h.m(choiceListField, z11, z1Var, b2Var4, b2Var2, b2Var, ((Integer) obj).intValue(), (ChoiceListValue) obj2);
                    }
                };
                z8 = z11;
                mVarA.G(function4);
                objN7 = function4;
            }
            eVar3 = eVar4;
            vj0.q.l(eVarF2, z7, strD2, listS4, preChatErrorTypeG2, bVarE2, i13, uVar, (Function2) objN7, mVarA, ((i4 << 9) & 29360128) | 196608, 0);
            if (w.P()) {
                w.X();
            }
            z5 = z8;
        } else {
            mVarA.n();
            eVar3 = eVar2;
            z5 = z3;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: wj0.g
                public final Object invoke(Object obj, Object obj2) {
                    return h.n(eVar3, z, choiceListField, z5, uVar, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final PreChatErrorType g(b2<PreChatErrorType> b2Var) {
        return (PreChatErrorType) b2Var.getValue();
    }

    private static final void h(b2<ChoiceListValue> b2Var, ChoiceListValue choiceListValue) {
        b2Var.setValue(choiceListValue);
    }

    private static final int i(z1 z1Var) {
        return z1Var.c();
    }

    private static final void j(z1 z1Var, int i) {
        z1Var.f(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        d0.f0(g0Var, str);
        d0.l0(g0Var, g3.g.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(boolean z, ChoiceListField choiceListField, b2 b2Var, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-694254093, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatSelectionField.<anonymous> (PreChatSelectionField.kt:99)");
            }
            vj0.w.c(null, z, g(b2Var), choiceListField.getLabels().getDisplay(), 0L, 0L, mVar, 0, 49);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(ChoiceListField choiceListField, boolean z, z1 z1Var, b2 b2Var, b2 b2Var2, b2 b2Var3, int i, ChoiceListValue choiceListValue) {
        String choiceListValueName;
        Intrinsics.checkNotNullParameter(choiceListValue, "item");
        j(z1Var, i);
        h(b2Var, choiceListValue);
        ChoiceListValue choiceListValueT = t(b2Var);
        if (choiceListValueT == null || (choiceListValueName = choiceListValueT.getChoiceListValueName()) == null) {
            choiceListValueName = "";
        }
        choiceListField.setUserInput(choiceListValueName);
        r(b2Var2, true);
        if (z) {
            choiceListField.setErrorType(choiceListField.validate());
            o(b2Var3, choiceListField.getErrorType());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(androidx.compose.ui.e eVar, boolean z, ChoiceListField choiceListField, boolean z2, u uVar, int i, int i2, n1.m mVar, int i3) {
        f(eVar, z, choiceListField, z2, uVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void o(b2<PreChatErrorType> b2Var, PreChatErrorType preChatErrorType) {
        b2Var.setValue(preChatErrorType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b2 p() {
        return j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
    }

    private static final boolean q(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void r(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    private static final List<ChoiceListValue> s(b2<List<ChoiceListValue>> b2Var) {
        return (List) b2Var.getValue();
    }

    private static final ChoiceListValue t(b2<ChoiceListValue> b2Var) {
        return (ChoiceListValue) b2Var.getValue();
    }
}
