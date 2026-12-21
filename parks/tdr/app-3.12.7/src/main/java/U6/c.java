package U6;

import R6.l;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: EventHook.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\bf\u0018\u0000*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\u00020\u0005J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"LU6/c;", "LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "", "viewHolder", "Landroid/view/View;", "a", "(Landroidx/recyclerview/widget/RecyclerView$F;)Landroid/view/View;", "", "b", "(Landroidx/recyclerview/widget/RecyclerView$F;)Ljava/util/List;", "fastadapter"}, k = 1, mv = {1, 4, 2})
public interface c<Item extends l<? extends RecyclerView.F>> {

    /* JADX INFO: compiled from: EventHook.kt */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 2})
    public static final class a {
        public static <Item extends l<? extends RecyclerView.F>> View a(c<Item> cVar, RecyclerView.F viewHolder) {
            C4448t.f(viewHolder, "viewHolder");
            return null;
        }

        public static <Item extends l<? extends RecyclerView.F>> List<View> b(c<Item> cVar, RecyclerView.F viewHolder) {
            C4448t.f(viewHolder, "viewHolder");
            return null;
        }
    }

    View a(RecyclerView.F viewHolder);

    List<View> b(RecyclerView.F viewHolder);
}
