package V6;

import R6.l;
import U6.i;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.fastadapter.R$id;
import java.util.Iterator;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: EventHookUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0007\u001a\u00020\u0006*\u001c\u0012\u0018\u0012\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002j\u0002`\u00040\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a?\u0010\f\u001a\u00020\u0006\"\u0014\b\u0000\u0010\t*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00030\u0002j\u0002`\u0004*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"", "LU6/c;", "LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "viewHolder", "Lza/G;", "b", "(Ljava/util/List;Landroidx/recyclerview/widget/RecyclerView$F;)V", "Item", "Landroid/view/View;", "view", "a", "(LU6/c;Landroidx/recyclerview/widget/RecyclerView$F;Landroid/view/View;)V", "fastadapter"}, k = 2, mv = {1, 4, 2})
public final class f {

    /* JADX INFO: compiled from: EventHookUtil.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\n\u001a\u00020\u0007\"\u0014\b\u0000\u0010\u0003*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000j\u0002`\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "Landroid/view/View;", "kotlin.jvm.PlatformType", "v", "Lza/G;", "onClick", "(Landroid/view/View;)V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ U6.c f11972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f11973b;

        a(U6.c cVar, RecyclerView.F f10) {
            this.f11972a = cVar;
            this.f11973b = f10;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v10) {
            int iP;
            l lVarE;
            Object tag = this.f11973b.itemView.getTag(R$id.fastadapter_item_adapter);
            if (!(tag instanceof R6.b)) {
                tag = null;
            }
            R6.b bVar = (R6.b) tag;
            if (bVar == null || (iP = bVar.p(this.f11973b)) == -1 || (lVarE = R6.b.INSTANCE.e(this.f11973b)) == null) {
                return;
            }
            U6.c cVar = this.f11972a;
            if (cVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mikepenz.fastadapter.listeners.ClickEventHook<Item>");
            }
            C4448t.e(v10, "v");
            ((U6.a) cVar).c(v10, iP, bVar, lVarE);
        }
    }

    /* JADX INFO: compiled from: EventHookUtil.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\n\u001a\u00020\u0007\"\u0014\b\u0000\u0010\u0003*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000j\u0002`\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "Landroid/view/View;", "kotlin.jvm.PlatformType", "v", "", "onLongClick", "(Landroid/view/View;)Z", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    static final class b implements View.OnLongClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ U6.c f11974a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f11975b;

        b(U6.c cVar, RecyclerView.F f10) {
            this.f11974a = cVar;
            this.f11975b = f10;
        }

        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View v10) {
            int iP;
            l lVarE;
            Object tag = this.f11975b.itemView.getTag(R$id.fastadapter_item_adapter);
            if (!(tag instanceof R6.b)) {
                tag = null;
            }
            R6.b bVar = (R6.b) tag;
            if (bVar == null || (iP = bVar.p(this.f11975b)) == -1 || (lVarE = R6.b.INSTANCE.e(this.f11975b)) == null) {
                return false;
            }
            U6.c cVar = this.f11974a;
            if (cVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mikepenz.fastadapter.listeners.LongClickEventHook<Item>");
            }
            C4448t.e(v10, "v");
            return ((U6.d) cVar).c(v10, iP, bVar, lVarE);
        }
    }

    /* JADX INFO: compiled from: EventHookUtil.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\f\u001a\u00020\t\"\u0014\b\u0000\u0010\u0003*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00010\u0000j\u0002`\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00042\u000e\u0010\b\u001a\n \u0005*\u0004\u0018\u00010\u00070\u0007H\n¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "Landroid/view/View;", "kotlin.jvm.PlatformType", "v", "Landroid/view/MotionEvent;", "e", "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    static final class c implements View.OnTouchListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ U6.c f11976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f11977b;

        c(U6.c cVar, RecyclerView.F f10) {
            this.f11976a = cVar;
            this.f11977b = f10;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View v10, MotionEvent e10) {
            int iP;
            l lVarE;
            Object tag = this.f11977b.itemView.getTag(R$id.fastadapter_item_adapter);
            if (!(tag instanceof R6.b)) {
                tag = null;
            }
            R6.b bVar = (R6.b) tag;
            if (bVar == null || (iP = bVar.p(this.f11977b)) == -1 || (lVarE = R6.b.INSTANCE.e(this.f11977b)) == null) {
                return false;
            }
            U6.c cVar = this.f11976a;
            if (cVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.mikepenz.fastadapter.listeners.TouchEventHook<Item>");
            }
            C4448t.e(v10, "v");
            C4448t.e(e10, "e");
            return ((i) cVar).c(v10, e10, iP, bVar, lVarE);
        }
    }

    public static final <Item extends l<? extends RecyclerView.F>> void a(U6.c<Item> attachToView, RecyclerView.F viewHolder, View view) {
        C4448t.f(attachToView, "$this$attachToView");
        C4448t.f(viewHolder, "viewHolder");
        C4448t.f(view, "view");
        if (attachToView instanceof U6.a) {
            view.setOnClickListener(new a(attachToView, viewHolder));
            return;
        }
        if (attachToView instanceof U6.d) {
            view.setOnLongClickListener(new b(attachToView, viewHolder));
        } else if (attachToView instanceof i) {
            view.setOnTouchListener(new c(attachToView, viewHolder));
        } else if (attachToView instanceof U6.b) {
            ((U6.b) attachToView).c(view, viewHolder);
        }
    }

    public static final void b(List<? extends U6.c<? extends l<? extends RecyclerView.F>>> bind, RecyclerView.F viewHolder) {
        C4448t.f(bind, "$this$bind");
        C4448t.f(viewHolder, "viewHolder");
        for (U6.c<? extends l<? extends RecyclerView.F>> cVar : bind) {
            View viewA = cVar.a(viewHolder);
            if (viewA != null) {
                a(cVar, viewHolder, viewA);
            }
            List<View> listB = cVar.b(viewHolder);
            if (listB != null) {
                Iterator<View> it = listB.iterator();
                while (it.hasNext()) {
                    a(cVar, viewHolder, it.next());
                }
            }
        }
    }
}
