package com.disney.wdpro.commerce.admissionsoverview.ui.adapters;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.g0;
import com.disney.wdpro.commerce.admissionsoverview.ui.model.GeneralLoaderItem;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.f;
import com.disney.wdpro.commons.adapter.g;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u0000*\n\b\u0000\u0010\u0002*\u0004\u0018\u00010\u0001*\n\b\u0001\u0010\u0004*\u0004\u0018\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005:\u0001\u001fB\u001d\b\u0016\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nB'\b\u0016\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\fJ\u0017\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\"\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001a¨\u0006 "}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/GeneralLoaderItemAdapter;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "VH", "Lcom/disney/wdpro/commons/adapter/g;", "T", "Lcom/disney/wdpro/commons/adapter/c;", "", "layoutId", "textViewId", "<init>", "(II)V", "imageViewId", "(III)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "item", "", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;Lcom/disney/wdpro/commons/adapter/g;)V", "I", "getLayoutId", "()I", "setLayoutId", "(I)V", "getTextViewId", "setTextViewId", "getImageViewId", "setImageViewId", "GeneralLoaderItemViewHolder", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GeneralLoaderItemAdapter<VH extends RecyclerView.g0, T extends g> implements c<VH, T> {
    private int imageViewId;
    private int layoutId;
    private int textViewId;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/GeneralLoaderItemAdapter$GeneralLoaderItemViewHolder;", "Lcom/disney/wdpro/commons/adapter/f$a;", "Landroid/view/ViewGroup;", "parent", "", "layoutId", "Landroid/view/View$OnClickListener;", "listener", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/adapters/GeneralLoaderItemAdapter;Landroid/view/ViewGroup;ILandroid/view/View$OnClickListener;)V", "Landroid/widget/ImageView;", "imageView", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "setImageView", "(Landroid/widget/ImageView;)V", "Landroid/widget/TextView;", "textView", "Landroid/widget/TextView;", "getTextView", "()Landroid/widget/TextView;", "setTextView", "(Landroid/widget/TextView;)V", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class GeneralLoaderItemViewHolder extends f.a {

        @Nullable
        private ImageView imageView;

        @Nullable
        private TextView textView;

        public GeneralLoaderItemViewHolder(ViewGroup viewGroup, @Nullable int i, View.OnClickListener onClickListener) {
            super(viewGroup, i, onClickListener);
            this.imageView = (ImageView) ((RecyclerView.g0) this).itemView.findViewById(GeneralLoaderItemAdapter.this.getImageViewId());
            this.textView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(GeneralLoaderItemAdapter.this.getTextViewId());
        }

        @Nullable
        public final ImageView getImageView() {
            return this.imageView;
        }

        @Nullable
        public final TextView getTextView() {
            return this.textView;
        }

        public final void setImageView(@Nullable ImageView imageView) {
            this.imageView = imageView;
        }

        public final void setTextView(@Nullable TextView textView) {
            this.textView = textView;
        }
    }

    public GeneralLoaderItemAdapter(int i, int i2) {
        this.layoutId = i;
        this.textViewId = i2;
    }

    public final int getImageViewId() {
        return this.imageViewId;
    }

    public final int getLayoutId() {
        return this.layoutId;
    }

    public final int getTextViewId() {
        return this.textViewId;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public VH onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new GeneralLoaderItemViewHolder(parent, this.layoutId, null);
    }

    public final void setImageViewId(int i) {
        this.imageViewId = i;
    }

    public final void setLayoutId(int i) {
        this.layoutId = i;
    }

    public final void setTextViewId(int i) {
        this.textViewId = i;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    public void onBindViewHolder(VH holder, T item) {
        Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type com.disney.wdpro.commerce.admissionsoverview.ui.adapters.GeneralLoaderItemAdapter.GeneralLoaderItemViewHolder<*, *>");
        GeneralLoaderItemViewHolder generalLoaderItemViewHolder = (GeneralLoaderItemViewHolder) holder;
        Intrinsics.checkNotNull(item, "null cannot be cast to non-null type com.disney.wdpro.commerce.admissionsoverview.ui.model.GeneralLoaderItem");
        GeneralLoaderItem generalLoaderItem = (GeneralLoaderItem) item;
        ImageView imageView = generalLoaderItemViewHolder.getImageView();
        if (imageView != null) {
            imageView.setImageResource(generalLoaderItem.getImageSrc());
        }
        TextView textView = generalLoaderItemViewHolder.getTextView();
        if (textView != null) {
            textView.setText(generalLoaderItem.getText());
        }
    }

    public GeneralLoaderItemAdapter(int i, int i2, int i3) {
        this.layoutId = i;
        this.textViewId = i2;
        this.imageViewId = i3;
    }
}
