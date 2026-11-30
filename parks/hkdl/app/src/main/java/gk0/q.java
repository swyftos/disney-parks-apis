package gk0;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import g1.u7;
import java.util.Iterator;
import java.util.List;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.o1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\n²\u0006\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$SelectInput;", "selectInput", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "validationError", "", "c", "(Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$SelectInput;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Landroidx/compose/runtime/Composer;I)V", "", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;", "selectedInput", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormSelectInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormSelectInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormSelectInputKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n1282#2,6:50\n1282#2,6:56\n85#3:62\n117#3,2:63\n360#4,7:65\n*S KotlinDebug\n*F\n+ 1 FormSelectInput.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormSelectInputKt\n*L\n17#1:50,6\n31#1:56,6\n17#1:62\n17#1:63,2\n34#1:65,7\n*E\n"})
public final class q {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void c(final Input.SelectInput selectInput, Input.ValidationError validationError, Composer composer, final int i) throws NoWhenBranchMatchedException {
        int i2;
        final Input.ValidationError validationError2;
        i2.d dVarI;
        Intrinsics.checkNotNullParameter(selectInput, "selectInput");
        Composer composerD = composer.D(1069241692);
        if ((i & 6) == 0) {
            i2 = (composerD.R(selectInput) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(validationError) ? 32 : 16;
        }
        if (composerD.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1069241692, i2, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormSelectInput (FormSelectInput.kt:15)");
            }
            boolean zChanged = composerD.changed(selectInput.getId());
            Object objO = composerD.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = d0.i(selectInput.getValue(), (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            final o1 o1Var = (o1) objO;
            selectInput.setValue(d(o1Var));
            boolean multipleSelection = selectInput.getMultipleSelection();
            if (multipleSelection) {
                composerD.v(1044092961);
                dVarI = pk0.k.k(u7.a, composerD, u7.b).i(composerD, 0);
                composerD.t();
            } else {
                if (multipleSelection) {
                    composerD.v(1044090569);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(1044094465);
                dVarI = pk0.k.k(u7.a, composerD, u7.b).i(composerD, 0);
                composerD.t();
            }
            i2.d dVar = dVarI;
            List optionItems = selectInput.getOptionItems();
            List<OptionItem.TypedOptionItem.TitleOptionItem> listD = d(o1Var);
            boolean zChanged2 = composerD.changed(o1Var) | composerD.R(selectInput);
            Object objO2 = composerD.O();
            if (zChanged2 || objO2 == Composer.a.a()) {
                objO2 = new Function1() { // from class: gk0.o
                    public final Object invoke(Object obj) {
                        return q.f(selectInput, o1Var, (OptionItem.TypedOptionItem.TitleOptionItem) obj);
                    }
                };
                composerD.I(objO2);
            }
            validationError2 = validationError;
            n.g(optionItems, listD, validationError2, dVar, (Function1) objO2, composerD, (i2 << 3) & 896, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            validationError2 = validationError;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gk0.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.g(selectInput, validationError2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<OptionItem.TypedOptionItem.TitleOptionItem> d(o1<List<OptionItem.TypedOptionItem.TitleOptionItem>> o1Var) {
        return (List) o1Var.getValue();
    }

    private static final void e(o1<List<OptionItem.TypedOptionItem.TitleOptionItem>> o1Var, List<OptionItem.TypedOptionItem.TitleOptionItem> list) {
        o1Var.setValue(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit f(Input.SelectInput selectInput, o1 o1Var, OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem) throws NoWhenBranchMatchedException {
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
        e(o1Var, mutableList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit g(Input.SelectInput selectInput, Input.ValidationError validationError, int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        c(selectInput, validationError, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
