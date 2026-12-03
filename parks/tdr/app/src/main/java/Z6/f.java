package Z6;

import V6.l;
import Y6.i;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.fastadapter.R$id;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.t;

/* JADX INFO: compiled from: EventHookUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0007\u001a\u00020\u0006*\u001c\u0012\u0018\u0012\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002j\u0002`\u00040\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a?\u0010\f\u001a\u00020\u0006\"\u0014\b\u0000\u0010\t*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002j\u0002`\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "LY6/c;", "LV6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "viewHolder", "Lza/G;", "b", "(Ljava/util/List;Landroidx/recyclerview/widget/RecyclerView$F;)V", "Item", "Landroid/view/View;", "view", "a", "(LY6/c;Landroidx/recyclerview/widget/RecyclerView$F;Landroid/view/View;)V", "fastadapter"}, k = 2, mv = {1, 4, 2})
public final class f {

    /* JADX INFO: compiled from: EventHookUtil.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\n\u001a\u00020\u0007\"\u0014\b\u0000\u0010\u0003*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000j\u0002`\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"LV6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "Landroid/view/View;", "kotlin.jvm.PlatformType", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    static final class a implements View.OnClickListener {
        final /* synthetic */ Y6.c a;
        final /* synthetic */ RecyclerView.F b;

        a(Y6.c cVar, RecyclerView.F f) {
            this.a = cVar;
            this.b = f;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int iP;
            l lVarE;
            Object tag = this.b.itemView.getTag(R$id.fastadapter_item_adapter);
            if (!(tag instanceof V6.b)) {
                tag = null;
            }
            V6.b bVar = (V6.b) tag;
            if (bVar == null || (iP = bVar.p(this.b)) == -1 || (lVarE = V6.b.INSTANCE.e(this.b)) == null) {
                return;
            }
            Y6.c cVar = this.a;
            if (cVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mikepenz.fastadapter.listeners.ClickEventHook<Item>");
            }
            t.e(view, "v");
            ((Y6.a) cVar).c(view, iP, bVar, lVarE);
        }
    }

    /* JADX INFO: compiled from: EventHookUtil.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\n\u001a\u00020\u0007\"\u0014\b\u0000\u0010\u0003*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000j\u0002`\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"LV6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "Landroid/view/View;", "kotlin.jvm.PlatformType", "v", "", "onLongClick", "(Landroid/view/View;)Z", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    static final class b implements View.OnLongClickListener {
        final /* synthetic */ Y6.c a;
        final /* synthetic */ RecyclerView.F b;

        b(Y6.c cVar, RecyclerView.F f) {
            this.a = cVar;
            this.b = f;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            int iP;
            l lVarE;
            Object tag = this.b.itemView.getTag(R$id.fastadapter_item_adapter);
            if (!(tag instanceof V6.b)) {
                tag = null;
            }
            V6.b bVar = (V6.b) tag;
            if (bVar == null || (iP = bVar.p(this.b)) == -1 || (lVarE = V6.b.INSTANCE.e(this.b)) == null) {
                return false;
            }
            Y6.c cVar = this.a;
            if (cVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mikepenz.fastadapter.listeners.LongClickEventHook<Item>");
            }
            t.e(view, "v");
            return ((Y6.d) cVar).c(view, iP, bVar, lVarE);
        }
    }

    /* JADX INFO: compiled from: EventHookUtil.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\f\u001a\u00020\t\"\u0014\b\u0000\u0010\u0003*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000j\u0002`\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00042\u000e\u0010\b\u001a\n \u0005*\u0004\u0018\u00010\u00070\u0007H\n¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"LV6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "Landroid/view/View;", "kotlin.jvm.PlatformType", "v", "Landroid/view/MotionEvent;", "e", "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    static final class c implements View.OnTouchListener {
        final /* synthetic */ Y6.c a;
        final /* synthetic */ RecyclerView.F b;

        c(Y6.c cVar, RecyclerView.F f) {
            this.a = cVar;
            this.b = f;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            int iP;
            l lVarE;
            Object tag = this.b.itemView.getTag(R$id.fastadapter_item_adapter);
            if (!(tag instanceof V6.b)) {
                tag = null;
            }
            V6.b bVar = (V6.b) tag;
            if (bVar == null || (iP = bVar.p(this.b)) == -1 || (lVarE = V6.b.INSTANCE.e(this.b)) == null) {
                return false;
            }
            Y6.c cVar = this.a;
            if (cVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mikepenz.fastadapter.listeners.TouchEventHook<Item>");
            }
            t.e(view, "v");
            t.e(motionEvent, "e");
            return ((i) cVar).c(view, motionEvent, iP, bVar, lVarE);
        }
    }

    public static final <Item extends l<? extends RecyclerView.F>> void a(Y6.c<Item> cVar, RecyclerView.F f, View view) {
        t.f(cVar, "$this$attachToView");
        t.f(f, "viewHolder");
        t.f(view, "view");
        if (cVar instanceof Y6.a) {
            view.setOnClickListener(new a(cVar, f));
            return;
        }
        if (cVar instanceof Y6.d) {
            view.setOnLongClickListener(new b(cVar, f));
        } else if (cVar instanceof i) {
            view.setOnTouchListener(new c(cVar, f));
        } else if (cVar instanceof Y6.b) {
            ((Y6.b) cVar).c(view, f);
        }
    }

    public static final void b(List<? extends Y6.c<? extends l<? extends RecyclerView.F>>> list, RecyclerView.F f) {
        t.f(list, "$this$bind");
        t.f(f, "viewHolder");
        for (Y6.c<? extends l<? extends RecyclerView.F>> cVar : list) {
            View viewA = cVar.a(f);
            if (viewA != null) {
                a(cVar, f, viewA);
            }
            List<View> listB = cVar.b(f);
            if (listB != null) {
                Iterator<View> it = listB.iterator();
                while (it.hasNext()) {
                    a(cVar, f, it.next());
                }
            }
        }
    }
}
