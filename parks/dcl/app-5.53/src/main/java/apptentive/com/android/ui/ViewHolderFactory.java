package apptentive.com.android.ui;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewHolderFactory.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0014\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, d2 = {"Lapptentive/com/android/ui/ViewHolderFactory;", "", "createItemView", "Landroid/view/View;", "parent", "Landroid/view/ViewGroup;", "createViewHolder", "Lapptentive/com/android/ui/ApptentiveViewHolder;", "itemView", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface ViewHolderFactory {
    View createItemView(ViewGroup parent);

    ApptentiveViewHolder<?> createViewHolder(View itemView);
}
