package mk0;

import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListField;
import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListValue;
import com.twobigears.audio360.AudioEngine;
import d3.f0;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import k1.d3;
import k1.h3;
import k1.k2;
import k1.l3;
import k1.m1;
import k1.o1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l3.u;
import lk0.w;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a;\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u0015²\u0006\u000e\u0010\r\u001a\u00020\f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u000e\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u0012\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\nX\u008a\u0084\u0002²\u0006\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u00108\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0014\u001a\u00020\u00138\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "readOnly", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListField;", "preChatField", "displayValidationErrors", "Ll3/u;", "imeOptions", "", "f", "(Landroidx/compose/ui/Modifier;ZLcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListField;ZLl3/u;Landroidx/compose/runtime/Composer;II)V", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "validationError", "isSelected", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListValue;", "list", "selectedField", "", "selectedIndex", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
    public static final void f(Modifier modifier, final boolean z, final ChoiceListField choiceListField, boolean z2, final u uVar, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final boolean z3;
        int i4;
        boolean z4;
        final Modifier modifier3;
        final boolean z5;
        d3 d3VarF;
        Modifier modifier4;
        int i5;
        boolean z6;
        Object objO;
        final o1 o1Var;
        ChoiceListValue choiceListValue;
        Object objO2;
        Composer.a aVar;
        final o1 o1Var2;
        Object objO3;
        o1 o1Var3;
        Object objO4;
        final o1 o1Var4;
        Object objO5;
        final m1 m1Var;
        final String strB;
        boolean zChanged;
        Object objO6;
        boolean z7;
        boolean zR;
        Object objO7;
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
        Composer composerD = composer.D(-278710919);
        int i8 = i2 & 1;
        if (i8 != 0) {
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
            i3 |= composerD.w(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(choiceListField) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                i3 |= composerD.w(z3) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if (composerD.changed(uVar)) {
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
            if (composerD.g(z4, i4 & 1)) {
                if (i8 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    z3 = false;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-278710919, i4, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatSelectionField (PreChatSelectionField.kt:37)");
                }
                i5 = i4 & 7168;
                if (i5 == 2048) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO = composerD.O();
                if (z6 || objO == Composer.a.a()) {
                    objO = d0.i(choiceListField.getErrorType(), (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                choiceListValue = new ChoiceListValue(-1, "", "", true, b3.h.a(kj0.h.P0, composerD, 0));
                Object[] objArr = new Object[0];
                objO2 = composerD.O();
                aVar = Composer.a;
                if (objO2 == aVar.a()) {
                    objO2 = new Function0() { // from class: mk0.c
                        public final Object invoke() {
                            return h.p();
                        }
                    };
                    composerD.I(objO2);
                }
                o1Var2 = (o1) u1.h.g(objArr, (Function0) objO2, composerD, 48);
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    objO3 = d0.i(CollectionsKt.sortedWith(CollectionsKt.plus(choiceListField.getChoiceList().getChoiceListValues(), choiceListValue), new a()), (l3) null, 2, (Object) null);
                    composerD.I(objO3);
                }
                o1Var3 = (o1) objO3;
                objO4 = composerD.O();
                if (objO4 == aVar.a()) {
                    if (z) {
                        it2 = s(o1Var3).iterator();
                        do {
                            if (it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (!Intrinsics.areEqual(((ChoiceListValue) next).getChoiceListValueName(), choiceListField.getUserInput()));
                        choiceListValue2 = (ChoiceListValue) next;
                    } else {
                        List<ChoiceListValue> listS = s(o1Var3);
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
                    objO4 = d0.i(choiceListValue2, (l3) null, 2, (Object) null);
                    composerD.I(objO4);
                }
                o1Var4 = (o1) objO4;
                if (!q(o1Var2) && (choiceListValueT = t(o1Var4)) != null && (choiceListValueName = choiceListValueT.getChoiceListValueName()) != null) {
                    choiceListField.setUserInput(choiceListValueName);
                }
                objO5 = composerD.O();
                if (objO5 == Composer.a.a()) {
                    it = s(o1Var3).iterator();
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
                    objO5 = h3.a(i6);
                    composerD.I(objO5);
                }
                m1Var = (m1) objO5;
                int i10 = (i4 >> 6) & 14;
                String strD = nk0.a.d(choiceListField, composerD, i10);
                strB = nk0.a.b(choiceListField, composerD, i10);
                Modifier modifierH = g3.h(modifier4, 0.0f, 1, (Object) null);
                zChanged = composerD.changed(strB);
                objO6 = composerD.O();
                if (zChanged || objO6 == Composer.a.a()) {
                    objO6 = new Function1() { // from class: mk0.d
                        public final Object invoke(Object obj) {
                            return h.k(strB, (f0) obj);
                        }
                    };
                    composerD.I(objO6);
                }
                Modifier modifierF = d3.u.f(modifierH, false, (Function1) objO6, 1, (Object) null);
                if (choiceListField.isEditable() || z) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                List<ChoiceListValue> listS2 = s(o1Var3);
                PreChatErrorType preChatErrorTypeG = g(o1Var);
                s1.b bVarE = v.e(-694254093, true, new Function2() { // from class: mk0.e
                    public final Object invoke(Object obj, Object obj2) {
                        return h.l(z3, choiceListField, o1Var, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54);
                int i11 = i(m1Var);
                zR = composerD.R(choiceListField) | composerD.changed(o1Var2) | (i5 == 2048) | composerD.changed(o1Var);
                objO7 = composerD.O();
                if (!zR || objO7 == Composer.a.a()) {
                    final boolean z9 = z3;
                    Function2 function2 = new Function2() { // from class: mk0.f
                        public final Object invoke(Object obj, Object obj2) {
                            return h.m(choiceListField, z9, m1Var, o1Var4, o1Var2, o1Var, ((Integer) obj).intValue(), (ChoiceListValue) obj2);
                        }
                    };
                    z8 = z9;
                    composerD.I(function2);
                    objO7 = function2;
                } else {
                    z8 = z3;
                }
                modifier3 = modifier4;
                lk0.q.l(modifierF, z7, strD, listS2, preChatErrorTypeG, bVarE, i11, uVar, (Function2) objO7, composerD, ((i4 << 9) & 29360128) | 196608, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z5 = z8;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z5 = z3;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: mk0.g
                    public final Object invoke(Object obj, Object obj2) {
                        return h.n(modifier3, z, choiceListField, z5, uVar, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z3 = z2;
        if ((i & 24576) == 0) {
            if (composerD.changed(uVar)) {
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
        if (composerD.g(z4, i4 & 1)) {
            if (i8 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (i9 != 0) {
                z3 = false;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-278710919, i4, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatSelectionField (PreChatSelectionField.kt:37)");
            }
            i5 = i4 & 7168;
            if (i5 == 2048) {
                z6 = true;
            } else {
                z6 = false;
            }
            objO = composerD.O();
            if (z6) {
                objO = d0.i(choiceListField.getErrorType(), (l3) null, 2, (Object) null);
                composerD.I(objO);
            } else {
                objO = d0.i(choiceListField.getErrorType(), (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            o1Var = (o1) objO;
            choiceListValue = new ChoiceListValue(-1, "", "", true, b3.h.a(kj0.h.P0, composerD, 0));
            Object[] objArr2 = new Object[0];
            objO2 = composerD.O();
            aVar = Composer.a;
            if (objO2 == aVar.a()) {
                objO2 = new Function0() { // from class: mk0.c
                    public final Object invoke() {
                        return h.p();
                    }
                };
                composerD.I(objO2);
            }
            o1Var2 = (o1) u1.h.g(objArr2, (Function0) objO2, composerD, 48);
            objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = d0.i(CollectionsKt.sortedWith(CollectionsKt.plus(choiceListField.getChoiceList().getChoiceListValues(), choiceListValue), new a()), (l3) null, 2, (Object) null);
                composerD.I(objO3);
            }
            o1Var3 = (o1) objO3;
            objO4 = composerD.O();
            if (objO4 == aVar.a()) {
                if (z) {
                    it2 = s(o1Var3).iterator();
                    do {
                        if (it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.areEqual(((ChoiceListValue) next).getChoiceListValueName(), choiceListField.getUserInput()));
                    choiceListValue2 = (ChoiceListValue) next;
                } else {
                    List<ChoiceListValue> listS3 = s(o1Var3);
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
                objO4 = d0.i(choiceListValue2, (l3) null, 2, (Object) null);
                composerD.I(objO4);
            }
            o1Var4 = (o1) objO4;
            if (!q(o1Var2)) {
                choiceListField.setUserInput(choiceListValueName);
            }
            objO5 = composerD.O();
            if (objO5 == Composer.a.a()) {
                it = s(o1Var3).iterator();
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
                objO5 = h3.a(i6);
                composerD.I(objO5);
            }
            m1Var = (m1) objO5;
            int i12 = (i4 >> 6) & 14;
            String strD2 = nk0.a.d(choiceListField, composerD, i12);
            strB = nk0.a.b(choiceListField, composerD, i12);
            Modifier modifierH2 = g3.h(modifier4, 0.0f, 1, (Object) null);
            zChanged = composerD.changed(strB);
            objO6 = composerD.O();
            if (zChanged) {
                objO6 = new Function1() { // from class: mk0.d
                    public final Object invoke(Object obj) {
                        return h.k(strB, (f0) obj);
                    }
                };
                composerD.I(objO6);
            } else {
                objO6 = new Function1() { // from class: mk0.d
                    public final Object invoke(Object obj) {
                        return h.k(strB, (f0) obj);
                    }
                };
                composerD.I(objO6);
            }
            Modifier modifierF2 = d3.u.f(modifierH2, false, (Function1) objO6, 1, (Object) null);
            if (choiceListField.isEditable()) {
                z7 = false;
            } else {
                z7 = false;
            }
            List<ChoiceListValue> listS4 = s(o1Var3);
            PreChatErrorType preChatErrorTypeG2 = g(o1Var);
            s1.b bVarE2 = v.e(-694254093, true, new Function2() { // from class: mk0.e
                public final Object invoke(Object obj, Object obj2) {
                    return h.l(z3, choiceListField, o1Var, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54);
            int i13 = i(m1Var);
            zR = composerD.R(choiceListField) | composerD.changed(o1Var2) | (i5 == 2048) | composerD.changed(o1Var);
            objO7 = composerD.O();
            if (zR) {
                final boolean z10 = z3;
                Function2 function3 = new Function2() { // from class: mk0.f
                    public final Object invoke(Object obj, Object obj2) {
                        return h.m(choiceListField, z10, m1Var, o1Var4, o1Var2, o1Var, ((Integer) obj).intValue(), (ChoiceListValue) obj2);
                    }
                };
                z8 = z10;
                composerD.I(function3);
                objO7 = function3;
            } else {
                final boolean z11 = z3;
                Function2 function4 = new Function2() { // from class: mk0.f
                    public final Object invoke(Object obj, Object obj2) {
                        return h.m(choiceListField, z11, m1Var, o1Var4, o1Var2, o1Var, ((Integer) obj).intValue(), (ChoiceListValue) obj2);
                    }
                };
                z8 = z11;
                composerD.I(function4);
                objO7 = function4;
            }
            modifier3 = modifier4;
            lk0.q.l(modifierF2, z7, strD2, listS4, preChatErrorTypeG2, bVarE2, i13, uVar, (Function2) objO7, composerD, ((i4 << 9) & 29360128) | 196608, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z5 = z8;
        } else {
            composerD.r();
            modifier3 = modifier2;
            z5 = z3;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: mk0.g
                public final Object invoke(Object obj, Object obj2) {
                    return h.n(modifier3, z, choiceListField, z5, uVar, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final PreChatErrorType g(o1<PreChatErrorType> o1Var) {
        return (PreChatErrorType) o1Var.getValue();
    }

    private static final void h(o1<ChoiceListValue> o1Var, ChoiceListValue choiceListValue) {
        o1Var.setValue(choiceListValue);
    }

    private static final int i(m1 m1Var) {
        return m1Var.c();
    }

    private static final void j(m1 m1Var, int i) {
        m1Var.g(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        d3.d0.j0(f0Var, d3.g.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(boolean z, ChoiceListField choiceListField, o1 o1Var, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-694254093, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatSelectionField.<anonymous> (PreChatSelectionField.kt:99)");
            }
            w.c(null, z, g(o1Var), choiceListField.getLabels().getDisplay(), 0L, 0L, composer, 0, 49);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(ChoiceListField choiceListField, boolean z, m1 m1Var, o1 o1Var, o1 o1Var2, o1 o1Var3, int i, ChoiceListValue choiceListValue) {
        String choiceListValueName;
        Intrinsics.checkNotNullParameter(choiceListValue, "item");
        j(m1Var, i);
        h(o1Var, choiceListValue);
        ChoiceListValue choiceListValueT = t(o1Var);
        if (choiceListValueT == null || (choiceListValueName = choiceListValueT.getChoiceListValueName()) == null) {
            choiceListValueName = "";
        }
        choiceListField.setUserInput(choiceListValueName);
        r(o1Var2, true);
        if (z) {
            choiceListField.setErrorType(choiceListField.validate());
            o(o1Var3, choiceListField.getErrorType());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Modifier modifier, boolean z, ChoiceListField choiceListField, boolean z2, u uVar, int i, int i2, Composer composer, int i3) {
        f(modifier, z, choiceListField, z2, uVar, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void o(o1<PreChatErrorType> o1Var, PreChatErrorType preChatErrorType) {
        o1Var.setValue(preChatErrorType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o1 p() {
        return d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
    }

    private static final boolean q(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void r(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    private static final List<ChoiceListValue> s(o1<List<ChoiceListValue>> o1Var) {
        return (List) o1Var.getValue();
    }

    private static final ChoiceListValue t(o1<ChoiceListValue> o1Var) {
        return (ChoiceListValue) o1Var.getValue();
    }
}
