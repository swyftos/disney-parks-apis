package apptentive.com.android.ui;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import apptentive.com.android.ui.ListViewItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApptentiveViewHolder.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u000bH&¢\u0006\u0002\u0010\fJ%\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\u000f¨\u0006\u0010"}, d2 = {"Lapptentive/com/android/ui/ApptentiveViewHolder;", "T", "Lapptentive/com/android/ui/ListViewItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "itemView", "Landroid/view/View;", "(Landroid/view/View;)V", "bindView", "", "item", "position", "", "(Lapptentive/com/android/ui/ListViewItem;I)V", "updateView", "changeMask", "(Lapptentive/com/android/ui/ListViewItem;II)V", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ApptentiveViewHolder<T extends ListViewItem> extends RecyclerView.ViewHolder {
    public abstract void bindView(T item, int position);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApptentiveViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "itemView");
    }

    public void updateView(T item, int position, int changeMask) {
        Intrinsics.checkNotNullParameter(item, "item");
        bindView(item, position);
    }
}
