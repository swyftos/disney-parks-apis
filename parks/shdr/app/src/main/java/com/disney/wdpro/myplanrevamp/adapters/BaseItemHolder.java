package com.disney.wdpro.myplanrevamp.adapters;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.myplanrevamp.databinding.CellMyplanPurchasedItemBinding;
import com.disney.wdpro.myplanrevamp.databinding.CellMyplanWishItemBinding;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001aR\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0012\u0010\r\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u0012\u0010\u000f\u001a\u00020\u0010X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/adapters/BaseItemHolder;", NBSSpanMetricUnit.Byte, "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "<init>", "(Ljava/lang/Object;)V", "getBinding", "()Ljava/lang/Object;", "Ljava/lang/Object;", "upLine", "Landroid/view/View;", "getUpLine", "()Landroid/view/View;", "downLine", "getDownLine", "indexCardView", "Landroidx/cardview/widget/CardView;", "getIndexCardView", "()Landroidx/cardview/widget/CardView;", "deleteIv", "Landroid/widget/ImageView;", "getDeleteIv", "()Landroid/widget/ImageView;", "deleteIconDisplayed", "", "hideSortViews", "", "showSortViews", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class BaseItemHolder<B> extends RecyclerView.ViewHolder {
    private final B binding;
    private boolean deleteIconDisplayed;
    private final ImageView deleteIv;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseItemHolder(B b) {
        LinearLayout root;
        Intrinsics.checkNotNull(b, "null cannot be cast to non-null type kotlin.Any");
        if (b instanceof CellMyplanWishItemBinding) {
            root = ((CellMyplanWishItemBinding) b).getRoot();
        } else {
            if (!(b instanceof CellMyplanPurchasedItemBinding)) {
                throw new IllegalArgumentException("Unsupported binding type");
            }
            root = ((CellMyplanPurchasedItemBinding) b).getRoot();
        }
        super(root);
        this.binding = b;
    }

    public final B getBinding() {
        return this.binding;
    }

    public ImageView getDeleteIv() {
        return this.deleteIv;
    }

    public abstract View getDownLine();

    public abstract CardView getIndexCardView();

    public abstract View getUpLine();

    public final void hideSortViews() {
        getUpLine().setVisibility(4);
        getDownLine().setVisibility(4);
        getIndexCardView().setVisibility(4);
        ImageView deleteIv = getDeleteIv();
        if (deleteIv != null) {
            boolean z = deleteIv.getVisibility() == 0;
            this.deleteIconDisplayed = z;
            if (z) {
                deleteIv.setVisibility(8);
            }
        }
    }

    public final void showSortViews() {
        getUpLine().setVisibility(0);
        getDownLine().setVisibility(0);
        getIndexCardView().setVisibility(0);
        ImageView deleteIv = getDeleteIv();
        if (deleteIv != null) {
            if (!this.deleteIconDisplayed) {
                deleteIv = null;
            }
            if (deleteIv != null) {
                deleteIv.setVisibility(0);
            }
        }
    }
}
