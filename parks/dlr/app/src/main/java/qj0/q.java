package qj0;

import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import i1.z7;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\n²\u0006\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$SelectInput;", "selectInput", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "validationError", "", "c", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$SelectInput;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Ln1/m;I)V", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;", "selectedInput", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormSelectInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormSelectInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormSelectInputKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n1282#2,6:50\n1282#2,6:56\n85#3:62\n117#3,2:63\n360#4,7:65\n*S KotlinDebug\n*F\n+ 1 FormSelectInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormSelectInputKt\n*L\n17#1:50,6\n31#1:56,6\n17#1:62\n17#1:63,2\n34#1:65,7\n*E\n"})
public final class q {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void c(@NotNull final Input.SelectInput selectInput, @Nullable Input.ValidationError validationError, @Nullable n1.m mVar, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final Input.ValidationError validationError2;
        l2.d dVarI;
        Intrinsics.checkNotNullParameter(selectInput, "selectInput");
        n1.m mVarA = mVar.A(1069241692);
        if ((i & 6) == 0) {
            i2 = (mVarA.P(selectInput) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(validationError) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1069241692, i2, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormSelectInput (FormSelectInput.kt:15)");
            }
            boolean zChanged = mVarA.changed(selectInput.getId());
            Object objN = mVarA.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = j4.i(selectInput.getValue(), (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            selectInput.setValue(d(b2Var));
            boolean multipleSelection = selectInput.getMultipleSelection();
            if (multipleSelection) {
                mVarA.s(1044092961);
                dVarI = zj0.k.k(z7.a, mVarA, z7.b).i(mVarA, 0);
                mVarA.q();
            } else {
                if (multipleSelection) {
                    mVarA.s(1044090569);
                    mVarA.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVarA.s(1044094465);
                dVarI = zj0.k.k(z7.a, mVarA, z7.b).i(mVarA, 0);
                mVarA.q();
            }
            l2.d dVar = dVarI;
            List optionItems = selectInput.getOptionItems();
            List<OptionItem.TypedOptionItem.TitleOptionItem> listD = d(b2Var);
            boolean zChanged2 = mVarA.changed(b2Var) | mVarA.P(selectInput);
            Object objN2 = mVarA.N();
            if (zChanged2 || objN2 == n1.m.a.a()) {
                objN2 = new Function1() { // from class: qj0.o
                    public final Object invoke(Object obj) {
                        return q.f(selectInput, b2Var, (OptionItem.TypedOptionItem.TitleOptionItem) obj);
                    }
                };
                mVarA.G(objN2);
            }
            validationError2 = validationError;
            n.g(optionItems, listD, validationError2, dVar, (Function1) objN2, mVarA, (i2 << 3) & 896, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            validationError2 = validationError;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qj0.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.g(selectInput, validationError2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<OptionItem.TypedOptionItem.TitleOptionItem> d(b2<List<OptionItem.TypedOptionItem.TitleOptionItem>> b2Var) {
        return (List) b2Var.getValue();
    }

    private static final void e(b2<List<OptionItem.TypedOptionItem.TitleOptionItem>> b2Var, List<OptionItem.TypedOptionItem.TitleOptionItem> list) {
        b2Var.setValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit f(Input.SelectInput selectInput, b2 b2Var, OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(titleOptionItem, "optionItem");
        List mutableList = CollectionsKt.toMutableList(selectInput.getValue());
        Iterator it = mutableList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (Intrinsics.areEqual(((OptionItem.TypedOptionItem.TitleOptionItem) it.next()).getOptionId(), titleOptionItem.getOptionId())) {
                break;
            }
            i++;
        }
        if (i == -1) {
            boolean multipleSelection = selectInput.getMultipleSelection();
            if (multipleSelection) {
                mutableList.add(titleOptionItem);
            } else {
                if (multipleSelection) {
                    throw new NoWhenBranchMatchedException();
                }
                mutableList.clear();
                mutableList.add(titleOptionItem);
            }
        } else {
            mutableList.remove(i);
        }
        e(b2Var, mutableList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit g(Input.SelectInput selectInput, Input.ValidationError validationError, int i, n1.m mVar, int i2) throws NoWhenBranchMatchedException {
        c(selectInput, validationError, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
