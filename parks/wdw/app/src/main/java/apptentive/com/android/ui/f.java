package apptentive.com.android.ui;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lapptentive/com/android/ui/f;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lapptentive/com/android/ui/g;", "Lapptentive/com/android/ui/m;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "d0", "(Landroid/view/ViewGroup;I)Lapptentive/com/android/ui/g;", "holder", "position", "", "c0", "(Lapptentive/com/android/ui/g;I)V", "getItemCount", "()I", "getItemViewType", "(I)I", "itemType", "Lapptentive/com/android/ui/p;", "factory", "e0", "(ILapptentive/com/android/ui/p;)V", "page", "", "isFocusEditText", "b0", "(Lapptentive/com/android/ui/m;Z)V", "", "a", "Ljava/util/List;", "pages", "Landroid/util/SparseArray;", "b", "Landroid/util/SparseArray;", "viewHolderFactoryLookup", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class f extends RecyclerView.h<g<m>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final List<m> pages = new ArrayList();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final SparseArray<p> viewHolderFactoryLookup = new SparseArray<>();

    public final void b0(@NotNull m page, boolean isFocusEditText) {
        Intrinsics.checkNotNullParameter(page, "page");
        Iterator<m> it = this.pages.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (Intrinsics.areEqual(it.next().getId(), page.getId())) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1) {
            this.pages.add(page);
            notifyItemInserted(this.pages.size() - 1);
        } else {
            this.pages.set(i, page);
            if (isFocusEditText) {
                return;
            }
            notifyItemChanged(i);
        }
    }

    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull g<m> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bindView(this.pages.get(position), position);
    }

    @NotNull
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public g<m> onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        p pVar = this.viewHolderFactoryLookup.get(viewType);
        g gVarCreateViewHolder = pVar.createViewHolder(pVar.createItemView(parent));
        Intrinsics.checkNotNull(gVarCreateViewHolder, "null cannot be cast to non-null type apptentive.com.android.ui.ApptentiveViewHolder<apptentive.com.android.ui.ListViewItem>");
        return gVarCreateViewHolder;
    }

    public final void e0(int itemType, @NotNull p factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.viewHolderFactoryLookup.put(itemType, factory);
    }

    public int getItemCount() {
        return this.pages.size();
    }

    public int getItemViewType(int position) {
        return this.pages.get(position).getItemType();
    }
}
