package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.opp.dine.databinding.OppDineZeroMenuProductsMessageBinding;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.ui.model.ZeroMenuProductsRecyclerModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00142\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0015\u0016\u0014B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/ZeroMenuProductsMessageDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/ZeroMenuProductsMessageDA$ZeroMenuProductsMessageViewHolder;", "Lcom/disney/wdpro/opp/dine/ui/model/ZeroMenuProductsRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/ZeroMenuProductsMessageDA$ZeroMenuProductsMessageActions;", "actions", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/ZeroMenuProductsMessageDA$ZeroMenuProductsMessageActions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/ZeroMenuProductsMessageDA$ZeroMenuProductsMessageViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/ZeroMenuProductsMessageDA$ZeroMenuProductsMessageViewHolder;Lcom/disney/wdpro/opp/dine/ui/model/ZeroMenuProductsRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/ZeroMenuProductsMessageDA$ZeroMenuProductsMessageActions;", "getActions", "()Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/ZeroMenuProductsMessageDA$ZeroMenuProductsMessageActions;", "Companion", "ZeroMenuProductsMessageActions", "ZeroMenuProductsMessageViewHolder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ZeroMenuProductsMessageDA implements com.disney.wdpro.commons.adapter.c<ZeroMenuProductsMessageViewHolder, ZeroMenuProductsRecyclerModel> {
    public static final int VIEW_TYPE = 1004;

    @Nullable
    private final ZeroMenuProductsMessageActions actions;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/ZeroMenuProductsMessageDA$ZeroMenuProductsMessageActions;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onFindAnotherRestaurant", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface ZeroMenuProductsMessageActions {
        void onFindAnotherRestaurant();
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/ZeroMenuProductsMessageDA$ZeroMenuProductsMessageViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineZeroMenuProductsMessageBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/ZeroMenuProductsMessageDA;Lcom/disney/wdpro/opp/dine/databinding/OppDineZeroMenuProductsMessageBinding;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ZeroMenuProductsRecyclerModel;", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/ui/model/ZeroMenuProductsRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "charSequence", "setTitleAndMessageContentDescription", "(Ljava/lang/CharSequence;)V", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "messageTextView", "findAnotherRestaurantButton", "Landroid/view/View;", "titleAndMessageContainerView", "Landroid/view/View;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ZeroMenuProductsMessageViewHolder extends RecyclerView.g0 {

        @NotNull
        private final TextView findAnotherRestaurantButton;

        @NotNull
        private final TextView messageTextView;
        final /* synthetic */ ZeroMenuProductsMessageDA this$0;

        @NotNull
        private final View titleAndMessageContainerView;

        @NotNull
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ZeroMenuProductsMessageViewHolder(@NotNull final ZeroMenuProductsMessageDA zeroMenuProductsMessageDA, OppDineZeroMenuProductsMessageBinding oppDineZeroMenuProductsMessageBinding) {
            super(oppDineZeroMenuProductsMessageBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDineZeroMenuProductsMessageBinding, "binding");
            this.this$0 = zeroMenuProductsMessageDA;
            TextView textView = oppDineZeroMenuProductsMessageBinding.oppDineSubMenuWarnTitle;
            Intrinsics.checkNotNullExpressionValue(textView, "oppDineSubMenuWarnTitle");
            this.titleTextView = textView;
            TextView textView2 = oppDineZeroMenuProductsMessageBinding.oppDineSubMenuWarnText;
            Intrinsics.checkNotNullExpressionValue(textView2, "oppDineSubMenuWarnText");
            this.messageTextView = textView2;
            TextView textView3 = oppDineZeroMenuProductsMessageBinding.oppDineSubMenuWarnButton;
            Intrinsics.checkNotNullExpressionValue(textView3, "oppDineSubMenuWarnButton");
            this.findAnotherRestaurantButton = textView3;
            LinearLayout linearLayout = oppDineZeroMenuProductsMessageBinding.oppDineSubMenuWarnContainer;
            Intrinsics.checkNotNullExpressionValue(linearLayout, "oppDineSubMenuWarnContainer");
            this.titleAndMessageContainerView = linearLayout;
            textView3.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.menu.adapter.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ZeroMenuProductsMessageDA.ZeroMenuProductsMessageViewHolder._init_$lambda$0(zeroMenuProductsMessageDA, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(ZeroMenuProductsMessageDA zeroMenuProductsMessageDA, View view) {
            ZeroMenuProductsMessageActions actions = zeroMenuProductsMessageDA.getActions();
            if (actions != null) {
                actions.onFindAnotherRestaurant();
            }
        }

        public final void bind(@NotNull ZeroMenuProductsRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.titleTextView.setText(item.getTitle());
            this.messageTextView.setText(item.getMessage());
            this.findAnotherRestaurantButton.setText(item.getCtaCopy());
        }

        public final void setTitleAndMessageContentDescription(@NotNull CharSequence charSequence) {
            Intrinsics.checkNotNullParameter(charSequence, "charSequence");
            this.titleAndMessageContainerView.setContentDescription(charSequence);
        }
    }

    public ZeroMenuProductsMessageDA(@Nullable ZeroMenuProductsMessageActions zeroMenuProductsMessageActions) {
        this.actions = zeroMenuProductsMessageActions;
    }

    @Nullable
    public final ZeroMenuProductsMessageActions getActions() {
        return this.actions;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ZeroMenuProductsMessageViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDineZeroMenuProductsMessageBinding oppDineZeroMenuProductsMessageBindingInflate = OppDineZeroMenuProductsMessageBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDineZeroMenuProductsMessageBindingInflate, "inflate(...)");
        return new ZeroMenuProductsMessageViewHolder(this, oppDineZeroMenuProductsMessageBindingInflate);
    }

    public void onBindViewHolder(@NotNull ZeroMenuProductsMessageViewHolder holder, @NotNull ZeroMenuProductsRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
