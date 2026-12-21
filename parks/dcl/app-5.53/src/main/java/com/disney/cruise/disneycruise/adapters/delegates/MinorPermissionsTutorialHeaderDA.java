package com.disney.cruise.disneycruise.adapters.delegates;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.adapters.MinorPermissionsTutorialHeaderRM;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MinorPermissionsTutorialHeaderDA.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0015\u0016B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00060\u0002R\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u00020\u000e2\f\u0010\f\u001a\b\u0018\u00010\u0002R\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/MinorPermissionsTutorialHeaderDA;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/disney/cruise/disneycruise/adapters/delegates/MinorPermissionsTutorialHeaderDA$ViewHolder;", "Lcom/disney/cruise/disneycruise/adapters/MinorPermissionsTutorialHeaderRM;", "Lcom/disney/cruise/disneycruise/adapters/delegates/MinorPermissionsTutorialHeaderDA$OnCloseViewClickListener;", "listener", "<init>", "(Lcom/disney/cruise/disneycruise/adapters/delegates/MinorPermissionsTutorialHeaderDA$OnCloseViewClickListener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/cruise/disneycruise/adapters/delegates/MinorPermissionsTutorialHeaderDA$ViewHolder;", "holder", "minorPermissionsTutorialHeaderRM", "", "onBindViewHolder", "(Lcom/disney/cruise/disneycruise/adapters/delegates/MinorPermissionsTutorialHeaderDA$ViewHolder;Lcom/disney/cruise/disneycruise/adapters/MinorPermissionsTutorialHeaderRM;)V", "Lcom/disney/cruise/disneycruise/adapters/delegates/MinorPermissionsTutorialHeaderDA$OnCloseViewClickListener;", "getListener", "()Lcom/disney/cruise/disneycruise/adapters/delegates/MinorPermissionsTutorialHeaderDA$OnCloseViewClickListener;", "setListener", "ViewHolder", "OnCloseViewClickListener", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MinorPermissionsTutorialHeaderDA implements DelegateAdapter<ViewHolder, MinorPermissionsTutorialHeaderRM> {
    private OnCloseViewClickListener listener;

    /* JADX INFO: compiled from: MinorPermissionsTutorialHeaderDA.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/MinorPermissionsTutorialHeaderDA$OnCloseViewClickListener;", "", "onCloseViewClicked", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public interface OnCloseViewClickListener {
        void onCloseViewClicked();
    }

    public MinorPermissionsTutorialHeaderDA(OnCloseViewClickListener onCloseViewClickListener) {
        this.listener = onCloseViewClickListener;
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(parent);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ViewHolder holder, MinorPermissionsTutorialHeaderRM minorPermissionsTutorialHeaderRM) {
        TextView closeCTA;
        if (holder == null || (closeCTA = holder.getCloseCTA()) == null) {
            return;
        }
        closeCTA.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.adapters.delegates.MinorPermissionsTutorialHeaderDA$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MinorPermissionsTutorialHeaderDA.onBindViewHolder$lambda$0(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(MinorPermissionsTutorialHeaderDA minorPermissionsTutorialHeaderDA, View view) {
        OnCloseViewClickListener onCloseViewClickListener = minorPermissionsTutorialHeaderDA.listener;
        if (onCloseViewClickListener != null) {
            onCloseViewClickListener.onCloseViewClicked();
        }
    }

    /* JADX INFO: compiled from: MinorPermissionsTutorialHeaderDA.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/disney/cruise/disneycruise/adapters/delegates/MinorPermissionsTutorialHeaderDA$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/cruise/disneycruise/adapters/delegates/MinorPermissionsTutorialHeaderDA;Landroid/view/ViewGroup;)V", "Landroid/widget/TextView;", "closeCTA", "Landroid/widget/TextView;", "getCloseCTA", "()Landroid/widget/TextView;", "tvTitle", "getTvTitle", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final TextView closeCTA;
        private final TextView tvTitle;

        public ViewHolder(ViewGroup viewGroup) {
            super(LayoutInflater.from(viewGroup != null ? viewGroup.getContext() : null).inflate(R$layout.minor_permissions_tutorial_header, viewGroup, false));
            View viewFindViewById = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.tv_close);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            this.closeCTA = textView;
            View viewFindViewById2 = ((RecyclerView.ViewHolder) this).itemView.findViewById(R$id.tv_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            TextView textView2 = (TextView) viewFindViewById2;
            this.tvTitle = textView2;
            textView.setContentDescription(((RecyclerView.ViewHolder) this).itemView.getContext().getResources().getString(R.string.accessibility_dismiss_button));
            textView2.setContentDescription(textView2.getContext().getString(R.string.accessibility_label_comma_separate_heading, textView2.getContext().getString(R$string.minor_halfstack_title)));
        }

        public final TextView getCloseCTA() {
            return this.closeCTA;
        }
    }
}
