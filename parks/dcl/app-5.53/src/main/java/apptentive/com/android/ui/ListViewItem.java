package apptentive.com.android.ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListViewItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0000H\u0016J\u0013\u0010\u000e\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0010\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0000H\u0016J\b\u0010\u0011\u001a\u00020\u0005H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0012"}, d2 = {"Lapptentive/com/android/ui/ListViewItem;", "", "id", "", "itemType", "", "(Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getItemType", "()I", "areContentsTheSame", "", "other", "equals", "getChangePayloadMask", "oldItem", "hashCode", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class ListViewItem {
    private final String id;
    private final int itemType;

    public int getChangePayloadMask(ListViewItem oldItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        return 65535;
    }

    public ListViewItem(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.id = str;
        this.itemType = i;
    }

    public final String getId() {
        return this.id;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public boolean areContentsTheSame(ListViewItem other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return Intrinsics.areEqual(this, other);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListViewItem)) {
            return false;
        }
        ListViewItem listViewItem = (ListViewItem) other;
        return Intrinsics.areEqual(this.id, listViewItem.id) && this.itemType == listViewItem.itemType;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.itemType;
    }
}
