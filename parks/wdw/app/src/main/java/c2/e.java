package c2;

import android.util.SparseArray;
import android.view.ViewStructure;
import android.view.autofill.AutofillValue;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\t\u001a\u00020\u0003*\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lc2/a;", "Landroid/view/ViewStructure;", "root", "", "b", "(Lc2/a;Landroid/view/ViewStructure;)V", "Landroid/util/SparseArray;", "Landroid/view/autofill/AutofillValue;", "values", "a", "(Lc2/a;Landroid/util/SparseArray;)V", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidAutofill.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAutofill.android.kt\nandroidx/compose/ui/autofill/AndroidAutofill_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,148:1\n151#2,2:149\n35#2,5:151\n153#2:156\n37#3,2:157\n26#4:159\n26#4:160\n26#4:161\n26#4:162\n*S KotlinDebug\n*F\n+ 1 AndroidAutofill.android.kt\nandroidx/compose/ui/autofill/AndroidAutofill_androidKt\n*L\n101#1:149,2\n101#1:151,5\n101#1:156\n101#1:157,2\n114#1:159\n115#1:160\n116#1:161\n117#1:162\n*E\n"})
public final class e {
    public static final void a(@NotNull a aVar, @NotNull SparseArray<AutofillValue> sparseArray) {
        if (aVar.getAutofillTree().a().isEmpty()) {
            return;
        }
        int size = sparseArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            int iKeyAt = sparseArray.keyAt(i6);
            AutofillValue autofillValue = sparseArray.get(iKeyAt);
            i iVar = i.f10029a;
            if (iVar.e(autofillValue)) {
                aVar.getAutofillTree().b(iKeyAt, iVar.B(autofillValue).toString());
            } else {
                if (iVar.c(autofillValue)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                }
                if (iVar.d(autofillValue)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                }
                if (iVar.f(autofillValue)) {
                    throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                }
            }
        }
    }

    public static final void b(@NotNull a aVar, @NotNull ViewStructure viewStructure) {
        if (aVar.getAutofillTree().a().isEmpty()) {
            return;
        }
        int iA = i.f10029a.a(viewStructure, aVar.getAutofillTree().a().size());
        for (Map.Entry<Integer, n> entry : aVar.getAutofillTree().a().entrySet()) {
            int iIntValue = entry.getKey().intValue();
            n value = entry.getValue();
            i iVar = i.f10029a;
            ViewStructure viewStructureG = iVar.g(viewStructure, iA);
            iVar.i(viewStructureG, aVar.getRootAutofillId(), iIntValue);
            iVar.v(viewStructureG, iIntValue, aVar.getView().getContext().getPackageName(), null, null);
            iVar.j(viewStructureG, r.b(q.INSTANCE.a()));
            List<p> listA = value.a();
            ArrayList arrayList = new ArrayList(listA.size());
            int size = listA.size();
            for (int i6 = 0; i6 < size; i6++) {
                arrayList.add(d.a(listA.get(i6)));
            }
            iVar.h(viewStructureG, (String[]) arrayList.toArray(new String[0]));
            h2.g boundingBox = value.getBoundingBox();
            if (boundingBox != null) {
                int iRound = Math.round(boundingBox.getLeft());
                int iRound2 = Math.round(boundingBox.getTop());
                int iRound3 = Math.round(boundingBox.getRight());
                i.f10029a.r(viewStructureG, iRound, iRound2, 0, 0, iRound3 - iRound, Math.round(boundingBox.getBottom()) - iRound2);
            }
            iA++;
        }
    }
}
