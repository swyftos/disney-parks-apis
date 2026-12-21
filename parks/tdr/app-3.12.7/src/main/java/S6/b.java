package S6;

import Ka.p;
import R6.d;
import R6.l;
import android.widget.Filter;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: ItemFilter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0014\b\u0001\u0010\u0005*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002j\u0002`\u00042\u00020\u0006B\u001b\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00020\u00112\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR8\u0010$\u001a\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b\u001f\u0010#R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"LS6/b;", "Model", "LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "Landroid/widget/Filter;", "LS6/c;", "itemAdapter", "<init>", "(LS6/c;)V", "", "constraint", "Landroid/widget/Filter$FilterResults;", "performFiltering", "(Ljava/lang/CharSequence;)Landroid/widget/Filter$FilterResults;", "results", "Lza/G;", "publishResults", "(Ljava/lang/CharSequence;Landroid/widget/Filter$FilterResults;)V", "b", "()V", "", "a", "Ljava/util/List;", "originalItems", "<set-?>", "Ljava/lang/CharSequence;", "()Ljava/lang/CharSequence;", "Lkotlin/Function2;", "", "c", "LKa/p;", "getFilterPredicate", "()LKa/p;", "(LKa/p;)V", "filterPredicate", "d", "LS6/c;", "fastadapter"}, k = 1, mv = {1, 4, 2})
public class b<Model, Item extends l<? extends RecyclerView.F>> extends Filter {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private List<Item> originalItems;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private CharSequence constraint;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private p<? super Item, ? super CharSequence, Boolean> filterPredicate;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final c<Model, Item> itemAdapter;

    public b(c<Model, Item> itemAdapter) {
        C4448t.f(itemAdapter, "itemAdapter");
        this.itemAdapter = itemAdapter;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CharSequence getConstraint() {
        return this.constraint;
    }

    public final void b() {
        performFiltering(null);
    }

    public final void c(p<? super Item, ? super CharSequence, Boolean> pVar) {
        this.filterPredicate = pVar;
    }

    @Override // android.widget.Filter
    protected Filter.FilterResults performFiltering(CharSequence constraint) {
        List listK;
        Collection<d<Item>> collectionO;
        Filter.FilterResults filterResults = new Filter.FilterResults();
        if (this.originalItems == null && (constraint == null || constraint.length() == 0)) {
            return filterResults;
        }
        R6.b<Item> bVarE = this.itemAdapter.e();
        if (bVarE != null && (collectionO = bVarE.o()) != null) {
            Iterator<T> it = collectionO.iterator();
            while (it.hasNext()) {
                ((d) it.next()).d(constraint);
            }
        }
        this.constraint = constraint;
        List arrayList = this.originalItems;
        if (arrayList == null) {
            arrayList = new ArrayList(this.itemAdapter.k());
            this.originalItems = arrayList;
        }
        if (constraint == null || constraint.length() == 0) {
            filterResults.values = arrayList;
            filterResults.count = arrayList.size();
            this.originalItems = null;
            return filterResults;
        }
        p<? super Item, ? super CharSequence, Boolean> pVar = this.filterPredicate;
        if (pVar != null) {
            listK = new ArrayList();
            for (Object obj : arrayList) {
                if (pVar.invoke((l) obj, constraint).booleanValue()) {
                    listK.add(obj);
                }
            }
        } else {
            listK = this.itemAdapter.k();
        }
        filterResults.values = listK;
        filterResults.count = listK.size();
        return filterResults;
    }

    @Override // android.widget.Filter
    protected void publishResults(CharSequence constraint, Filter.FilterResults results) {
        C4448t.f(results, "results");
        Object obj = results.values;
        if (obj != null) {
            c<Model, Item> cVar = this.itemAdapter;
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<Item>");
            }
            cVar.p((List) obj, false, null);
        }
    }
}
