package com.go.disney.disneycruise.actionsheet.adapter;

import android.text.Html;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.actionsheet.model.ActionItem;
import com.go.disney.disneycruise.actionsheet.model.ActionSheetItemUiModel;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.util.IconUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ActionSheetItemDelegateAdapter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\nH\u0016J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/go/disney/disneycruise/actionsheet/adapter/ActionSheetItemDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "Lcom/go/disney/disneycruise/actionsheet/adapter/ActionSheetItemDelegateAdapter$ViewHolder;", "Lcom/go/disney/disneycruise/actionsheet/model/ActionSheetItemUiModel;", "style", "", "<init>", "(I)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindViewHolder", "", "holder", "item", "ViewHolder", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nActionSheetItemDelegateAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActionSheetItemDelegateAdapter.kt\ncom/go/disney/disneycruise/actionsheet/adapter/ActionSheetItemDelegateAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
public final class ActionSheetItemDelegateAdapter implements DelegateAdapter<ViewHolder, ActionSheetItemUiModel> {
    private final int style;

    public ActionSheetItemDelegateAdapter(int i) {
        this.style = i;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(new ContextThemeWrapper(parent.getContext(), this.style)).inflate(R$layout.actionsheet_item_row, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(viewInflate);
    }

    public void onBindViewHolder(ViewHolder holder, ActionSheetItemUiModel item) {
        String string;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = (TextView) ((RecyclerView.ViewHolder) holder).itemView.findViewById(R$id.actionSheetItemText);
        TextView textView2 = (TextView) ((RecyclerView.ViewHolder) holder).itemView.findViewById(R$id.actionSheetItemSubText);
        TextView textView3 = (TextView) ((RecyclerView.ViewHolder) holder).itemView.findViewById(R$id.peptasia_icon);
        final LottieAnimationView lottieAnimationViewFindViewById = ((RecyclerView.ViewHolder) holder).itemView.findViewById(R$id.lottie_animation_view);
        holder.setActionItem(item);
        textView.setText(item.getTitle());
        if (item.getSubTitle() != null) {
            textView2.setText(((RecyclerView.ViewHolder) holder).itemView.getContext().getString(item.getSubTitle().intValue()));
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        if (item.isPeptasia()) {
            textView3.setVisibility(0);
            lottieAnimationViewFindViewById.setVisibility(8);
            textView3.setText(Html.fromHtml(IconUtils.INSTANCE.hexToLong("0x" + item.getPeptasiaIcon())));
            return;
        }
        if (item.isLottie()) {
            textView3.setVisibility(8);
            lottieAnimationViewFindViewById.setVisibility(0);
            Integer iconResource = item.getIconResource();
            if (iconResource != null) {
                string = ((RecyclerView.ViewHolder) holder).itemView.getContext().getResources().getString(iconResource.intValue());
            } else {
                string = null;
            }
            lottieAnimationViewFindViewById.setAnimation(string);
            lottieAnimationViewFindViewById.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.actionsheet.adapter.ActionSheetItemDelegateAdapter$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    lottieAnimationViewFindViewById.playAnimation();
                }
            }, 300L);
        }
    }

    /* JADX INFO: compiled from: ActionSheetItemDelegateAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/actionsheet/adapter/ActionSheetItemDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/go/disney/disneycruise/actionsheet/model/ActionItem;", "actionItem", "Lcom/go/disney/disneycruise/actionsheet/model/ActionItem;", "getActionItem", "()Lcom/go/disney/disneycruise/actionsheet/model/ActionItem;", "setActionItem", "(Lcom/go/disney/disneycruise/actionsheet/model/ActionItem;)V", "dcl-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        private ActionItem actionItem;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
        }

        public final void setActionItem(ActionItem actionItem) {
            this.actionItem = actionItem;
        }
    }
}
