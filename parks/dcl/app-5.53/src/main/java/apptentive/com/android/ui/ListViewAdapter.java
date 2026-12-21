package apptentive.com.android.ui;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import apptentive.com.android.feedback.payload.PayloadSQLiteHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListViewAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00182\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u001e\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0016J,\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\tH\u0016J\u0016\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0007R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lapptentive/com/android/ui/ListViewAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lapptentive/com/android/ui/ListViewItem;", "Lapptentive/com/android/ui/ApptentiveViewHolder;", "()V", "viewHolderFactoryLookup", "Landroid/util/SparseArray;", "Lapptentive/com/android/ui/ViewHolderFactory;", "getItemViewType", "", "position", "onBindViewHolder", "", "holder", PayloadSQLiteHelper.TABLE_NAME, "", "", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "register", "itemType", "factory", "Companion", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ListViewAdapter extends ListAdapter<ListViewItem, ApptentiveViewHolder<ListViewItem>> {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    private static final DiffUtil.ItemCallback<ListViewItem> DIFF = new DiffUtil.ItemCallback<ListViewItem>() { // from class: apptentive.com.android.ui.ListViewAdapter$Companion$DIFF$1
        public boolean areItemsTheSame(ListViewItem oldItem, ListViewItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getId(), newItem.getId());
        }

        public boolean areContentsTheSame(ListViewItem oldItem, ListViewItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.areContentsTheSame(newItem);
        }

        public Object getChangePayload(ListViewItem oldItem, ListViewItem newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Integer.valueOf(oldItem.getChangePayloadMask(newItem));
        }
    };
    private final SparseArray<ViewHolderFactory> viewHolderFactoryLookup;

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((ApptentiveViewHolder<ListViewItem>) viewHolder, i, (List<Object>) list);
    }

    public ListViewAdapter() {
        super(DIFF);
        this.viewHolderFactoryLookup = new SparseArray<>();
    }

    public ApptentiveViewHolder<ListViewItem> onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ViewHolderFactory viewHolderFactory = this.viewHolderFactoryLookup.get(viewType);
        ApptentiveViewHolder apptentiveViewHolderCreateViewHolder = viewHolderFactory.createViewHolder(viewHolderFactory.createItemView(parent));
        Intrinsics.checkNotNull(apptentiveViewHolderCreateViewHolder, "null cannot be cast to non-null type apptentive.com.android.ui.ApptentiveViewHolder<apptentive.com.android.ui.ListViewItem>");
        return apptentiveViewHolderCreateViewHolder;
    }

    public void onBindViewHolder(ApptentiveViewHolder<ListViewItem> holder, int position, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, PayloadSQLiteHelper.TABLE_NAME);
        Object objFirstOrNull = CollectionsKt.firstOrNull(payloads);
        Integer num = objFirstOrNull instanceof Integer ? (Integer) objFirstOrNull : null;
        if (num != null) {
            Object item = getItem(position);
            Intrinsics.checkNotNullExpressionValue(item, "getItem(position)");
            holder.updateView((ListViewItem) item, position, num.intValue());
            return;
        }
        onBindViewHolder(holder, position);
    }

    public void onBindViewHolder(ApptentiveViewHolder<ListViewItem> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(position)");
        holder.bindView((ListViewItem) item, position);
    }

    public int getItemViewType(int position) {
        return ((ListViewItem) getItem(position)).getItemType();
    }

    public final void register(int itemType, ViewHolderFactory factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        this.viewHolderFactoryLookup.put(itemType, factory);
    }

    /* JADX INFO: compiled from: ListViewAdapter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lapptentive/com/android/ui/ListViewAdapter$Companion;", "", "<init>", "()V", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
