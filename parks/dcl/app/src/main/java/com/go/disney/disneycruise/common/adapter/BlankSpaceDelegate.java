package com.go.disney.disneycruise.common.adapter;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$layout;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smack.packet.Bind;
import org.jivesoftware.smack.packet.Message;

/* JADX INFO: compiled from: BlankSpaceDelegate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\r\u000eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0006\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001c\u0010\t\u001a\u00020\n2\n\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/BlankSpaceDelegate;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/common/adapter/BlankSpaceDelegate$ViewHolder;", "Lcom/go/disney/disneycruise/common/adapter/BlankSpaceDelegate$Dimension;", "<init>", "()V", "onCreateViewHolder", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "dimension", "Dimension", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BlankSpaceDelegate implements DelegateAdapter<ViewHolder, Dimension> {

    /* JADX INFO: compiled from: BlankSpaceDelegate.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\u0004H\u0016J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0016R\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/BlankSpaceDelegate$Dimension;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "Ljava/io/Serializable;", "dimenRes", "", "dimenInPx", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getDimenRes", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDimenInPx", "getViewType", "equals", "", "other", "", "hashCode", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dimension implements RecyclerViewType, Serializable {
        private final Integer dimenInPx;
        private final Integer dimenRes;

        /* JADX WARN: Multi-variable type inference failed */
        public Dimension() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
        /* JADX INFO: renamed from: getViewType */
        public int getRecyclerViewType() {
            return 118;
        }

        public Dimension(Integer num, Integer num2) {
            this.dimenRes = num;
            this.dimenInPx = num2;
        }

        public /* synthetic */ Dimension(Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : num, (i & 2) != 0 ? null : num2);
        }

        public final Integer getDimenInPx() {
            return this.dimenInPx;
        }

        public final Integer getDimenRes() {
            return this.dimenRes;
        }

        public boolean equals(Object other) {
            if (other instanceof Dimension) {
                return ((Dimension) other).getRecyclerViewType() == getRecyclerViewType();
            }
            return super.equals(other);
        }

        public int hashCode() {
            Integer num = this.dimenRes;
            int iIntValue = (num != null ? num.intValue() : 0) * 31;
            Integer num2 = this.dimenInPx;
            return iIntValue + (num2 != null ? num2.intValue() : 0);
        }
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, Dimension dimension) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(dimension, "dimension");
        holder.bind(dimension);
    }

    /* JADX INFO: compiled from: BlankSpaceDelegate.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/go/disney/disneycruise/common/adapter/BlankSpaceDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", Message.Thread.PARENT_ATTRIBUTE_NAME, "Landroid/view/ViewGroup;", "<init>", "(Lcom/go/disney/disneycruise/common/adapter/BlankSpaceDelegate;Landroid/view/ViewGroup;)V", Bind.ELEMENT, "", "dimension", "Lcom/go/disney/disneycruise/common/adapter/BlankSpaceDelegate$Dimension;", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        final /* synthetic */ BlankSpaceDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(BlankSpaceDelegate blankSpaceDelegate, ViewGroup parent) {
            super(LayoutInflater.from(parent.getContext()).inflate(R$layout.view_empty_space, parent, false));
            Intrinsics.checkNotNullParameter(parent, "parent");
            this.this$0 = blankSpaceDelegate;
        }

        public final void bind(Dimension dimension) {
            Intrinsics.checkNotNullParameter(dimension, "dimension");
            Integer dimenRes = dimension.getDimenRes();
            if (dimenRes != null) {
                this.itemView.getLayoutParams().height = this.itemView.getContext().getResources().getDimensionPixelSize(dimenRes.intValue());
            }
            Integer dimenInPx = dimension.getDimenInPx();
            if (dimenInPx != null) {
                this.itemView.getLayoutParams().height = (int) (dimenInPx.intValue() * Resources.getSystem().getDisplayMetrics().density);
            }
        }
    }
}
