package apptentive.com.android.ui;

import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lapptentive/com/android/ui/p;", "", "Landroid/view/ViewGroup;", "parent", "Landroid/view/View;", "createItemView", "(Landroid/view/ViewGroup;)Landroid/view/View;", "itemView", "Lapptentive/com/android/ui/g;", "createViewHolder", "(Landroid/view/View;)Lapptentive/com/android/ui/g;", "apptentive-core-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public interface p {
    @NotNull
    View createItemView(@NotNull ViewGroup parent);

    @NotNull
    g<?> createViewHolder(@NotNull View itemView);
}
