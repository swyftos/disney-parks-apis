package apptentive.com.android.ui;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smackx.xdatalayout.packet.DataLayout;

/* JADX INFO: compiled from: ApptentivePagerAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eJ\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\u001e\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0010H\u0016J\u0016\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\tR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lapptentive/com/android/ui/ApptentivePagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lapptentive/com/android/ui/ApptentiveViewHolder;", "Lapptentive/com/android/ui/ListViewItem;", "()V", "pages", "", "viewHolderFactoryLookup", "Landroid/util/SparseArray;", "Lapptentive/com/android/ui/ViewHolderFactory;", "addOrUpdatePage", "", DataLayout.ELEMENT, "isFocusEditText", "", "getItemCount", "", "getItemViewType", "position", "onBindViewHolder", "holder", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "viewType", "register", "itemType", "factory", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ApptentivePagerAdapter extends RecyclerView.Adapter<ApptentiveViewHolder<ListViewItem>> {
    private final List<ListViewItem> pages = new ArrayList();
    private final SparseArray<ViewHolderFactory> viewHolderFactoryLookup = new SparseArray<>();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ApptentiveViewHolder<ListViewItem> onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ViewHolderFactory viewHolderFactory = this.viewHolderFactoryLookup.get(viewType);
        ApptentiveViewHolder apptentiveViewHolderCreateViewHolder = viewHolderFactory.createViewHolder(viewHolderFactory.createItemView(parent));
        Intrinsics.checkNotNull(apptentiveViewHolderCreateViewHolder, "null cannot be cast to non-null type apptentive.com.android.ui.ApptentiveViewHolder<apptentive.com.android.ui.ListViewItem>");
        return apptentiveViewHolderCreateViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ApptentiveViewHolder<ListViewItem> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bindView(this.pages.get(position), position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.pages.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return this.pages.get(position).getItemType();
    }

    public final void register(int itemType, ViewHolderFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.viewHolderFactoryLookup.put(itemType, factory);
    }

    public final void addOrUpdatePage(ListViewItem page, boolean isFocusEditText) {
        Intrinsics.checkNotNullParameter(page, "page");
        Iterator<ListViewItem> it = this.pages.iterator();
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
}
