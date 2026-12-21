package U6;

import R6.l;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: TouchEventHook.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u0000*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\b\u0012\u0004\u0012\u00028\u00000\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J=\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00028\u0000H&¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"LU6/i;", "LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "LU6/c;", "<init>", "()V", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", "event", "", "position", "LR6/b;", "fastAdapter", "item", "", "c", "(Landroid/view/View;Landroid/view/MotionEvent;ILR6/b;LR6/l;)Z", "fastadapter"}, k = 1, mv = {1, 4, 2})
public abstract class i<Item extends l<? extends RecyclerView.F>> implements c<Item> {
    @Override // U6.c
    public View a(RecyclerView.F viewHolder) {
        C4448t.f(viewHolder, "viewHolder");
        return c.a.a(this, viewHolder);
    }

    @Override // U6.c
    public List<View> b(RecyclerView.F viewHolder) {
        C4448t.f(viewHolder, "viewHolder");
        return c.a.b(this, viewHolder);
    }

    public abstract boolean c(View v10, MotionEvent event, int position, R6.b<Item> fastAdapter, Item item);
}
