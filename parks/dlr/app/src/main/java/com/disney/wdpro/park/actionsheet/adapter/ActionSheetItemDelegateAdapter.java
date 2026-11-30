package com.disney.wdpro.park.actionsheet.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.park.actionsheet.model.DynamicActionSheetItemUiModel;
import com.disney.wdpro.park.model.DynamicActionItem;
import com.disney.wdpro.park.w6;
import com.disney.wdpro.park.y6;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.util.p;
import com.disney.wdpro.support.util.r;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import r70.a;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0010\u000fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/park/actionsheet/adapter/ActionSheetItemDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/park/actionsheet/adapter/ActionSheetItemDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/park/actionsheet/model/DynamicActionSheetItemUiModel;", "<init>", "()V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/park/actionsheet/adapter/ActionSheetItemDelegateAdapter$ViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/park/actionsheet/adapter/ActionSheetItemDelegateAdapter$ViewHolder;Lcom/disney/wdpro/park/actionsheet/model/DynamicActionSheetItemUiModel;)V", "Companion", "ViewHolder", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ActionSheetItemDelegateAdapter implements c<ViewHolder, DynamicActionSheetItemUiModel> {
    public static final int $stable = 0;
    public static final float pepFontSize = 30.0f;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/park/actionsheet/adapter/ActionSheetItemDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/disney/wdpro/park/model/DynamicActionItem;", "actionItem", "Lcom/disney/wdpro/park/model/DynamicActionItem;", "getActionItem", "()Lcom/disney/wdpro/park/model/DynamicActionItem;", "setActionItem", "(Lcom/disney/wdpro/park/model/DynamicActionItem;)V", "Lcom/airbnb/lottie/LottieAnimationView;", "lottieAnimationView", "Lcom/airbnb/lottie/LottieAnimationView;", "getLottieAnimationView", "()Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/widget/TextView;", "actionSheetItemText", "Landroid/widget/TextView;", "getActionSheetItemText", "()Landroid/widget/TextView;", "actionSheetItemSubText", "getActionSheetItemSubText", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.g0 {
        public static final int $stable = 8;

        @Nullable
        private DynamicActionItem actionItem;

        @NotNull
        private final TextView actionSheetItemSubText;

        @NotNull
        private final TextView actionSheetItemText;

        @NotNull
        private final LottieAnimationView lottieAnimationView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            LottieAnimationView lottieAnimationViewFindViewById = view.findViewById(w6.lottie_animation_view);
            Intrinsics.checkNotNullExpressionValue(lottieAnimationViewFindViewById, "findViewById(...)");
            this.lottieAnimationView = lottieAnimationViewFindViewById;
            View viewFindViewById = view.findViewById(w6.actionSheetItemText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.actionSheetItemText = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(w6.actionSheetItemSubText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.actionSheetItemSubText = (TextView) viewFindViewById2;
        }

        @Nullable
        public final DynamicActionItem getActionItem() {
            return this.actionItem;
        }

        @NotNull
        public final TextView getActionSheetItemSubText() {
            return this.actionSheetItemSubText;
        }

        @NotNull
        public final TextView getActionSheetItemText() {
            return this.actionSheetItemText;
        }

        @NotNull
        public final LottieAnimationView getLottieAnimationView() {
            return this.lottieAnimationView;
        }

        public final void setActionItem(@Nullable DynamicActionItem dynamicActionItem) {
            this.actionItem = dynamicActionItem;
        }
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(y6.actionsheet_item_row, parent, false);
        Intrinsics.checkNotNull(viewInflate);
        return new ViewHolder(viewInflate);
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull DynamicActionSheetItemUiModel item) {
        a aVar;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.setActionItem(item);
        holder.getActionSheetItemText().setText(item.getTitle());
        TextView actionSheetItemSubText = holder.getActionSheetItemSubText();
        String subTitle = item.getSubTitle();
        if (subTitle != null && !StringsKt.isBlank(subTitle)) {
            actionSheetItemSubText.setText(item.getSubTitle());
            actionSheetItemSubText.setVisibility(0);
        } else {
            actionSheetItemSubText.setVisibility(8);
        }
        final LottieAnimationView lottieAnimationView = holder.getLottieAnimationView();
        ImageDefinition imageDefinition = new ImageDefinition(item.getLottieURL(), ImageType.ANIMATION, item.getStringIcon(), (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4088, (DefaultConstructorMarker) null);
        String placeHolderPeptasia = imageDefinition.getPlaceHolderPeptasia();
        if (placeHolderPeptasia != null) {
            Context context = ((RecyclerView.g0) holder).itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            aVar = new a(context, 0, placeHolderPeptasia, 30.0f, Integer.valueOf(h70.c.disney_blue), 2, (DefaultConstructorMarker) null);
        } else {
            aVar = null;
        }
        a aVar2 = aVar;
        Context context2 = ((RecyclerView.g0) holder).itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        r.j(context2, lottieAnimationView, imageDefinition, (Integer) null, aVar2, (p) null, false, 104, (Object) null);
        lottieAnimationView.postDelayed(new Runnable() { // from class: n30.a
            @Override // java.lang.Runnable
            public final void run() {
                lottieAnimationView.u();
            }
        }, 300L);
    }
}
