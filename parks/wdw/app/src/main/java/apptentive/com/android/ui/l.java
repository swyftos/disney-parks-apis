package apptentive.com.android.ui;

import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.recyclerview.widget.r;
import apptentive.com.android.feedback.payload.PayloadSQLiteHelper;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes24.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 !2\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0012\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\r\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0014\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00032\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lapptentive/com/android/ui/l;", "Landroidx/recyclerview/widget/r;", "Lapptentive/com/android/ui/m;", "Lapptentive/com/android/ui/g;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "d0", "(Landroid/view/ViewGroup;I)Lapptentive/com/android/ui/g;", "holder", "position", "", "", PayloadSQLiteHelper.TABLE_NAME, "", "c0", "(Lapptentive/com/android/ui/g;ILjava/util/List;)V", "b0", "(Lapptentive/com/android/ui/g;I)V", "getItemViewType", "(I)I", "itemType", "Lapptentive/com/android/ui/p;", "factory", "e0", "(ILapptentive/com/android/ui/p;)V", "Landroid/util/SparseArray;", "a", "Landroid/util/SparseArray;", "viewHolderFactoryLookup", "b", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class l extends r<m, g<m>> {

    @NotNull
    private static final b b = new b(null);

    @Deprecated
    @NotNull
    private static final androidx.recyclerview.widget.h.f<m> c = new a();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final SparseArray<p> viewHolderFactoryLookup;

    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"apptentive/com/android/ui/l$a", "Landroidx/recyclerview/widget/h$f;", "Lapptentive/com/android/ui/m;", "oldItem", "newItem", "", "b", "(Lapptentive/com/android/ui/m;Lapptentive/com/android/ui/m;)Z", "a", "", "c", "(Lapptentive/com/android/ui/m;Lapptentive/com/android/ui/m;)Ljava/lang/Object;", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a extends androidx.recyclerview.widget.h.f<m> {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean areContentsTheSame(@NotNull m oldItem, @NotNull m newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return oldItem.areContentsTheSame(newItem);
        }

        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public boolean areItemsTheSame(@NotNull m oldItem, @NotNull m newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem.getId(), newItem.getId());
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Object getChangePayload(@NotNull m oldItem, @NotNull m newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Integer.valueOf(oldItem.getChangePayloadMask(newItem));
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lapptentive/com/android/ui/l$b;", "", "<init>", "()V", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public l() {
        super(c);
        this.viewHolderFactoryLookup = new SparseArray<>();
    }

    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull g<m> holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Object item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(position)");
        holder.bindView((m) item, position);
    }

    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull g<m> holder, int position, @NotNull List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, PayloadSQLiteHelper.TABLE_NAME);
        Object objFirstOrNull = CollectionsKt.firstOrNull(payloads);
        Integer num = objFirstOrNull instanceof Integer ? (Integer) objFirstOrNull : null;
        if (num == null) {
            onBindViewHolder(holder, position);
            return;
        }
        Object item = getItem(position);
        Intrinsics.checkNotNullExpressionValue(item, "getItem(position)");
        holder.updateView((m) item, position, num.intValue());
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

    public int getItemViewType(int position) {
        return ((m) getItem(position)).getItemType();
    }
}
