package R6;

import R6.l;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: IAdapterExtension.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0004\bf\u0018\u0000*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\u00020\u0005J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\f\u001a\u00028\u0000H&¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\f\u001a\u00028\u0000H&¢\u0006\u0004\b\u0010\u0010\u000fJ=\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\f\u001a\u00028\u0000H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH&¢\u0006\u0004\b\u001c\u0010\u001bJ)\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u001e\u0010\u001fJ&\u0010#\u001a\u00020\u00162\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010\"\u001a\u00020\rH¦\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"LR6/d;", "LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "", "Landroid/view/View;", "v", "", "pos", "LR6/b;", "fastAdapter", "item", "", "b", "(Landroid/view/View;ILR6/b;LR6/l;)Z", "g", "Landroid/view/MotionEvent;", "event", "position", "i", "(Landroid/view/View;Landroid/view/MotionEvent;ILR6/b;LR6/l;)Z", "Lza/G;", "e", "()V", "itemCount", "a", "(II)V", "h", "payload", "f", "(IILjava/lang/Object;)V", "", "items", "resetFilter", "c", "(Ljava/util/List;Z)V", "", "constraint", "d", "(Ljava/lang/CharSequence;)V", "fastadapter"}, k = 1, mv = {1, 4, 2})
public interface d<Item extends l<? extends RecyclerView.F>> {
    void a(int position, int itemCount);

    boolean b(View v10, int pos, b<Item> fastAdapter, Item item);

    void c(List<? extends Item> items, boolean resetFilter);

    void d(CharSequence constraint);

    void e();

    void f(int position, int itemCount, Object payload);

    boolean g(View v10, int pos, b<Item> fastAdapter, Item item);

    void h(int position, int itemCount);

    boolean i(View v10, MotionEvent event, int position, b<Item> fastAdapter, Item item);
}
