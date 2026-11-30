package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.databinding.OppDinePlanCartWarningBannerViewBinding;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartWarningBannerCopyModel;
import com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.model.DinePlanCartWarningRecyclerModel;
import com.disney.wdpro.opp.dine.util.OppDineViewUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u0014\u0012B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA$CartWarningBannerViewHolder;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA$Listener;", "listener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA$Listener;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA$CartWarningBannerViewHolder;", "holder", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA$CartWarningBannerViewHolder;Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA$Listener;", "Companion", "CartWarningBannerViewHolder", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DinePlanCartWarningBannerDA implements com.disney.wdpro.commons.adapter.c<CartWarningBannerViewHolder, DinePlanCartWarningRecyclerModel> {

    @NotNull
    private static final String DINE_PLAN_CART_WARNING_BANNER_JSON = "lottie_anim/dine_plan_cart_warning_banner.json";
    public static final int VIEW_TYPE = 2024;

    @Nullable
    private final Listener listener;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0011\u0010\"\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA$CartWarningBannerViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/opp/dine/databinding/OppDinePlanCartWarningBannerViewBinding;", "binding", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA;Lcom/disney/wdpro/opp/dine/databinding/OppDinePlanCartWarningBannerViewBinding;)V", "Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;", "item", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "bind", "(Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/model/DinePlanCartWarningRecyclerModel;)V", "animateIcon", "()V", "showIconWithoutAnimation", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "contentDescription", "setContentDescription", "(Ljava/lang/CharSequence;)V", "Landroid/widget/TextView;", "titleTextView", "Landroid/widget/TextView;", "descriptionTextView", "Landroid/widget/Button;", "addItemButton", "Landroid/widget/Button;", "Lcom/airbnb/lottie/LottieAnimationView;", "animationView", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/view/View;", "bannerContainer", "Landroid/view/View;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getBannerDescriptionText", "()Ljava/lang/String;", "bannerDescriptionText", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class CartWarningBannerViewHolder extends RecyclerView.g0 {

        @NotNull
        private final Button addItemButton;

        @NotNull
        private final LottieAnimationView animationView;

        @NotNull
        private final View bannerContainer;

        @NotNull
        private final TextView descriptionTextView;
        final /* synthetic */ DinePlanCartWarningBannerDA this$0;

        @NotNull
        private final TextView titleTextView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CartWarningBannerViewHolder(@NotNull final DinePlanCartWarningBannerDA dinePlanCartWarningBannerDA, OppDinePlanCartWarningBannerViewBinding oppDinePlanCartWarningBannerViewBinding) {
            super(oppDinePlanCartWarningBannerViewBinding.getRoot());
            Intrinsics.checkNotNullParameter(oppDinePlanCartWarningBannerViewBinding, "binding");
            this.this$0 = dinePlanCartWarningBannerDA;
            TextView textView = oppDinePlanCartWarningBannerViewBinding.dontMissOutTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "dontMissOutTextView");
            this.titleTextView = textView;
            TextView textView2 = oppDinePlanCartWarningBannerViewBinding.dontMissOutDescriptionView;
            Intrinsics.checkNotNullExpressionValue(textView2, "dontMissOutDescriptionView");
            this.descriptionTextView = textView2;
            Button button = oppDinePlanCartWarningBannerViewBinding.addItemBtn;
            Intrinsics.checkNotNullExpressionValue(button, "addItemBtn");
            this.addItemButton = button;
            LottieAnimationView lottieAnimationView = oppDinePlanCartWarningBannerViewBinding.animationView;
            Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "animationView");
            this.animationView = lottieAnimationView;
            RelativeLayout relativeLayout = oppDinePlanCartWarningBannerViewBinding.oppDineDontMissOutBannerContainer;
            Intrinsics.checkNotNullExpressionValue(relativeLayout, "oppDineDontMissOutBannerContainer");
            this.bannerContainer = relativeLayout;
            OppDineViewUtils.scaleLottieAnimationView(lottieAnimationView);
            lottieAnimationView.setAnimation(DinePlanCartWarningBannerDA.DINE_PLAN_CART_WARNING_BANNER_JSON);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.presentation.adapter.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DinePlanCartWarningBannerDA.CartWarningBannerViewHolder._init_$lambda$0(dinePlanCartWarningBannerDA, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(DinePlanCartWarningBannerDA dinePlanCartWarningBannerDA, View view) {
            Listener listener = dinePlanCartWarningBannerDA.listener;
            if (listener != null) {
                listener.onAddItemButtonClicked();
            }
        }

        public final void animateIcon() {
            if (this.animationView.s()) {
                this.animationView.x();
            } else {
                this.animationView.u();
            }
        }

        public final void bind(@NotNull DinePlanCartWarningRecyclerModel item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!item.getIsShowWithAnimation()) {
                showIconWithoutAnimation();
            }
            item.setShowWithAnimation(false);
            DinePlanCartWarningBannerCopyModel copyModel = item.getCopyModel();
            if (copyModel == null) {
                return;
            }
            this.titleTextView.setText(copyModel.getTitle());
            this.descriptionTextView.setText(copyModel.getDescription());
            this.addItemButton.setText(copyModel.getAddItemCTA());
        }

        @NotNull
        public final String getBannerDescriptionText() {
            return this.descriptionTextView.getText().toString();
        }

        public final void setContentDescription(@Nullable CharSequence contentDescription) {
            this.bannerContainer.setContentDescription(contentDescription);
        }

        public final void showIconWithoutAnimation() {
            this.animationView.setProgress(1.0f);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/dine_plan_cart/presentation/adapter/DinePlanCartWarningBannerDA$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onAddItemButtonClicked", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onAddItemButtonClicked();
    }

    public DinePlanCartWarningBannerDA(@Nullable Listener listener) {
        this.listener = listener;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public CartWarningBannerViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        OppDinePlanCartWarningBannerViewBinding oppDinePlanCartWarningBannerViewBindingInflate = OppDinePlanCartWarningBannerViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(oppDinePlanCartWarningBannerViewBindingInflate, "inflate(...)");
        return new CartWarningBannerViewHolder(this, oppDinePlanCartWarningBannerViewBindingInflate);
    }

    public void onBindViewHolder(@NotNull CartWarningBannerViewHolder holder, @NotNull DinePlanCartWarningRecyclerModel item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
