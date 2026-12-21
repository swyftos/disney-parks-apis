package U6;

import R6.l;
import android.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import com.mikepenz.fastadapter.R$id;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: compiled from: OnBindViewHolderListenerImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u0000*\u0014\b\u0000\u0010\u0004*\u000e\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001j\u0002`\u00032\u00020\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"LU6/f;", "LR6/l;", "Landroidx/recyclerview/widget/RecyclerView$F;", "Lcom/mikepenz/fastadapter/GenericItem;", "Item", "LU6/e;", "<init>", "()V", "viewHolder", "", "position", "", "", "payloads", "Lza/G;", "a", "(Landroidx/recyclerview/widget/RecyclerView$F;ILjava/util/List;)V", "c", "(Landroidx/recyclerview/widget/RecyclerView$F;I)V", "e", "d", "", "b", "(Landroidx/recyclerview/widget/RecyclerView$F;I)Z", "fastadapter"}, k = 1, mv = {1, 4, 2})
public class f<Item extends l<? extends RecyclerView.F>> implements e {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // U6.e
    public void a(RecyclerView.F viewHolder, int position, List<? extends Object> payloads) {
        l lVarQ;
        C4448t.f(viewHolder, "viewHolder");
        C4448t.f(payloads, "payloads");
        R6.b<Item> bVarC = R6.b.INSTANCE.c(viewHolder);
        if (bVarC == null || (lVarQ = bVarC.q(position)) == null) {
            return;
        }
        lVarQ.h(viewHolder, payloads);
        R6.b.AbstractC0111b abstractC0111b = (R6.b.AbstractC0111b) (!(viewHolder instanceof R6.b.AbstractC0111b) ? null : viewHolder);
        if (abstractC0111b != 0) {
            abstractC0111b.f(lVarQ, payloads);
        }
        viewHolder.itemView.setTag(R$id.fastadapter_item, lVarQ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // U6.e
    public boolean b(RecyclerView.F viewHolder, int position) {
        C4448t.f(viewHolder, "viewHolder");
        l lVarE = R6.b.INSTANCE.e(viewHolder);
        if (lVarE == null) {
            return false;
        }
        boolean zF = lVarE.f(viewHolder);
        if (viewHolder instanceof R6.b.AbstractC0111b) {
            return zF || ((R6.b.AbstractC0111b) viewHolder).h(lVarE);
        }
        return zF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // U6.e
    public void c(RecyclerView.F viewHolder, int position) {
        C4448t.f(viewHolder, "viewHolder");
        l lVarE = R6.b.INSTANCE.e(viewHolder);
        if (lVarE == null) {
            Log.e("FastAdapter", "The bindView method of this item should set the `Tag` on its itemView (https://github.com/mikepenz/FastAdapter/blob/develop/library-core/src/main/java/com/mikepenz/fastadapter/items/AbstractItem.kt#L22)");
            return;
        }
        lVarE.c(viewHolder);
        R6.b.AbstractC0111b abstractC0111b = (R6.b.AbstractC0111b) (!(viewHolder instanceof R6.b.AbstractC0111b) ? null : viewHolder);
        if (abstractC0111b != 0) {
            abstractC0111b.i(lVarE);
        }
        viewHolder.itemView.setTag(R$id.fastadapter_item, null);
        viewHolder.itemView.setTag(R$id.fastadapter_item_adapter, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // U6.e
    public void d(RecyclerView.F viewHolder, int position) {
        C4448t.f(viewHolder, "viewHolder");
        l lVarE = R6.b.INSTANCE.e(viewHolder);
        if (lVarE != null) {
            lVarE.e(viewHolder);
            if (!(viewHolder instanceof R6.b.AbstractC0111b)) {
                viewHolder = null;
            }
            R6.b.AbstractC0111b abstractC0111b = (R6.b.AbstractC0111b) viewHolder;
            if (abstractC0111b != 0) {
                abstractC0111b.g(lVarE);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // U6.e
    public void e(RecyclerView.F viewHolder, int position) {
        C4448t.f(viewHolder, "viewHolder");
        l lVarD = R6.b.INSTANCE.d(viewHolder, position);
        if (lVarD != null) {
            try {
                lVarD.b(viewHolder);
                if (!(viewHolder instanceof R6.b.AbstractC0111b)) {
                    viewHolder = null;
                }
                R6.b.AbstractC0111b abstractC0111b = (R6.b.AbstractC0111b) viewHolder;
                if (abstractC0111b != 0) {
                    abstractC0111b.e(lVarD);
                }
            } catch (AbstractMethodError e10) {
                Log.e("FastAdapter", e10.toString());
            }
        }
    }
}
