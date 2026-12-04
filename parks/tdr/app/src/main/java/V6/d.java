package V6;

import V6.l;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: IAdapterExtension.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0004\bf\u0018\u0000*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\u00020\u0005J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\f\u001a\u00028\u0000H&¢\u0006\u0004\b\u000e\u0010\u000fJ5\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\f\u001a\u00028\u0000H&¢\u0006\u0004\b\u0010\u0010\u000fJ=\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\f\u001a\u00028\u0000H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\bH&¢\u0006\u0004\b\u001c\u0010\u001bJ)\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u001e\u0010\u001fJ&\u0010#\u001a\u00020\u00162\f\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010\"\u001a\u00020\rH¦\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010%H&¢\u0006\u0004\b'\u0010(¨\u0006)"}, d2 = {"LV6/d;", "LV6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "", "Landroid/view/View;", "v", "", "pos", "LV6/b;", "fastAdapter", "item", "", "f", "(Landroid/view/View;ILV6/b;LV6/l;)Z", "b", "Landroid/view/MotionEvent;", "event", "position", "h", "(Landroid/view/View;Landroid/view/MotionEvent;ILV6/b;LV6/l;)Z", "Lza/G;", "e", "()V", "itemCount", "a", "(II)V", "i", "payload", "g", "(IILjava/lang/Object;)V", "", "items", "resetFilter", "c", "(Ljava/util/List;Z)V", "", "constraint", "d", "(Ljava/lang/CharSequence;)V", "fastadapter"}, k = 1, mv = {1, 4, 2})
public interface d<Item extends l<? extends RecyclerView.F>> {
    void a(int position, int itemCount);

    boolean b(View v, int pos, b<Item> fastAdapter, Item item);

    void c(List<? extends Item> items, boolean resetFilter);

    void d(CharSequence constraint);

    void e();

    boolean f(View v, int pos, b<Item> fastAdapter, Item item);

    void g(int position, int itemCount, Object payload);

    boolean h(View v, MotionEvent event, int position, b<Item> fastAdapter, Item item);

    void i(int position, int itemCount);
}
