package com.disney.cruise.disneycruise.feature.menu.delegate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.widget.adapter.Delegate;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DiningSpaceDelegate.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001a\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u0003H\u0016¨\u0006\u000e"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/delegate/DiningSpaceDelegate;", "Lcom/go/disney/disneycruise/widget/adapter/Delegate;", "Lcom/disney/cruise/disneycruise/feature/menu/delegate/DiningSpaceDelegate$ViewHolder;", "", "<init>", "()V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "hasMargin", "ViewHolder", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DiningSpaceDelegate implements Delegate<ViewHolder, Boolean> {
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, Object obj) {
        onBindViewHolder((ViewHolder) viewHolder, ((Boolean) obj).booleanValue());
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    public void onBindViewHolder(ViewHolder holder, boolean hasMargin) {
        if (holder != null) {
            holder.bind(hasMargin);
        }
    }

    /* JADX INFO: compiled from: DiningSpaceDelegate.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/menu/delegate/DiningSpaceDelegate$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "parent", "Landroid/view/ViewGroup;", "<init>", "(Landroid/view/ViewGroup;)V", "horizontal_line", "Landroid/view/View;", "kotlin.jvm.PlatformType", "Landroid/view/View;", "bind", "", "hasMargin", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        private final View horizontal_line;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup != null ? viewGroup.getContext() : null).inflate(R$layout.view_space, viewGroup, false));
            this.horizontal_line = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.horizontal_line);
        }

        public final void bind(boolean hasMargin) {
            ViewGroup.LayoutParams layoutParams = this.horizontal_line.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            int dimensionPixelOffset = ((RecyclerView.ViewHolder) this).itemView.getResources().getDimensionPixelOffset(R.dimen.margin14);
            int dimensionPixelOffset2 = ((RecyclerView.ViewHolder) this).itemView.getResources().getDimensionPixelOffset(R.dimen.margin16);
            int dimensionPixelOffset3 = ((RecyclerView.ViewHolder) this).itemView.getResources().getDimensionPixelOffset(R.dimen.margin24);
            if (hasMargin) {
                layoutParams2.setMargins(dimensionPixelOffset2, dimensionPixelOffset3, dimensionPixelOffset2, dimensionPixelOffset);
                this.horizontal_line.setLayoutParams(layoutParams2);
            } else {
                layoutParams2.setMargins(0, 0, 0, dimensionPixelOffset2);
                this.horizontal_line.setLayoutParams(layoutParams2);
            }
        }
    }
}
