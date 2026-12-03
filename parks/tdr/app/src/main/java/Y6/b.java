package Y6;

import V6.l;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: CustomEventHook.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\b\u0012\u0004\u0012\u00028\u00000\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LY6/b;", "LV6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "LY6/c;", "<init>", "()V", "Landroid/view/View;", "view", "viewHolder", "Lza/G;", "c", "(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$F;)V", "fastadapter"}, k = 1, mv = {1, 4, 2})
public abstract class b<Item extends l<? extends RecyclerView.F>> implements c<Item> {
    @Override // Y6.c
    public View a(RecyclerView.F f) {
        t.f(f, "viewHolder");
        return c.a.a(this, f);
    }

    @Override // Y6.c
    public List<View> b(RecyclerView.F f) {
        t.f(f, "viewHolder");
        return c.a.b(this, f);
    }

    public abstract void c(View view, RecyclerView.F viewHolder);
}
