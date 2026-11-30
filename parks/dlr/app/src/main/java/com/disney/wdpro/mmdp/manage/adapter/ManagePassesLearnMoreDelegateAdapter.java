package com.disney.wdpro.mmdp.manage.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.extensions.MAViewExtensions;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.AccessibilityExtensionsKt;
import com.disney.wdpro.mmdp.common.ext.ViewExtensionsKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \u00132\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0003\u0014\u0015\u0013B\u0011\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesLearnMoreDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesLearnMoreDelegateAdapter$LearnMoreViewHolder;", "Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesLearnMoreDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/view_commons/extensions/MAViewExtensions;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesLearnMoreDelegateAdapter$LearnMoreViewHolder;", "holder", "item", "", "onBindViewHolder", "(Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesLearnMoreDelegateAdapter$LearnMoreViewHolder;Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesLearnMoreDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Companion", "Model", "LearnMoreViewHolder", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class ManagePassesLearnMoreDelegateAdapter implements com.disney.wdpro.commons.adapter.c<LearnMoreViewHolder, Model>, MAViewExtensions {
    public static final int VIEW_TYPE = 502;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesLearnMoreDelegateAdapter$LearnMoreViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesLearnMoreDelegateAdapter$Model;", "model", "", "bind", "(Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesLearnMoreDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Landroid/widget/TextView;", "cardTitle", "Landroid/widget/TextView;", "cardMessage", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "cardIcon", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroidx/cardview/widget/CardView;", "containingCard", "Landroidx/cardview/widget/CardView;", "viewAllCta", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class LearnMoreViewHolder extends RecyclerView.g0 {

        @NotNull
        private final MAAssetView cardIcon;

        @NotNull
        private final TextView cardMessage;

        @NotNull
        private final TextView cardTitle;

        @NotNull
        private final CardView containingCard;

        @NotNull
        private final MAAssetTypeRendererFactory rendererFactory;

        @NotNull
        private final TextView viewAllCta;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LearnMoreViewHolder(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @NotNull ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, R.layout.mmdp_item_learn_more, false, 2, null));
            Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.rendererFactory = mAAssetTypeRendererFactory;
            View viewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.learnMoreCardTitleTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.cardTitle = (TextView) viewFindViewById;
            View viewFindViewById2 = ((RecyclerView.g0) this).itemView.findViewById(R.id.learnMoreCardMessageTv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.cardMessage = (TextView) viewFindViewById2;
            MAAssetView mAAssetViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.learnMoreImage);
            Intrinsics.checkNotNullExpressionValue(mAAssetViewFindViewById, "findViewById(...)");
            this.cardIcon = mAAssetViewFindViewById;
            CardView cardViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(R.id.learnMoreContainerCard);
            Intrinsics.checkNotNullExpressionValue(cardViewFindViewById, "findViewById(...)");
            this.containingCard = cardViewFindViewById;
            View viewFindViewById3 = ((RecyclerView.g0) this).itemView.findViewById(R.id.viewAllLearnMoreCta);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.viewAllCta = (TextView) viewFindViewById3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(Model model) {
            model.getLearnMoreTappedListener().invoke();
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull final Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            this.containingCard.setContentDescription(model.getCardAccessibility());
            AccessibilityExtensionsKt.setRoleDescription(this.containingCard, "button");
            ViewExtensionsKt.setOnDebouncedClickListener$default(this.containingCard, 0, new Function0() { // from class: com.disney.wdpro.mmdp.manage.adapter.b
                public final Object invoke() {
                    return ManagePassesLearnMoreDelegateAdapter.LearnMoreViewHolder.bind$lambda$0(model);
                }
            }, 1, null);
            if (model.getIcon() != null) {
                this.cardIcon.setVisibility(0);
                this.cardIcon.configure(new MAAssetView.MAAssetViewConfig(this.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
                this.cardIcon.drawAsset(model.getIcon());
            } else {
                this.cardIcon.setVisibility(4);
            }
            this.cardTitle.setText(model.getTitle());
            this.cardMessage.setText(model.getMessage());
            this.viewAllCta.setText(model.getCtaText());
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0001H\u0016J\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0001H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/mmdp/manage/adapter/ManagePassesLearnMoreDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "title", "", "message", "cardAccessibility", "icon", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "ctaText", "learnMoreTappedListener", "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getCardAccessibility", "getIcon", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "getCtaText", "getLearnMoreTappedListener", "()Lkotlin/jvm/functions/Function0;", "getViewType", "", "compareContentTo", "", "other", "isTheSameAs", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Model implements MADiffUtilAdapterItem {

        @NotNull
        private final String cardAccessibility;

        @NotNull
        private final String ctaText;

        @Nullable
        private final MAAssetType.MAImageAsset icon;

        @NotNull
        private final Function0<Unit> learnMoreTappedListener;

        @NotNull
        private final String message;

        @NotNull
        private final String title;

        public Model(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable MAAssetType.MAImageAsset mAImageAsset, @NotNull String str4, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "message");
            Intrinsics.checkNotNullParameter(str3, "cardAccessibility");
            Intrinsics.checkNotNullParameter(str4, "ctaText");
            Intrinsics.checkNotNullParameter(function0, "learnMoreTappedListener");
            this.title = str;
            this.message = str2;
            this.cardAccessibility = str3;
            this.icon = mAImageAsset;
            this.ctaText = str4;
            this.learnMoreTappedListener = function0;
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.title, model.title) && Intrinsics.areEqual(this.message, model.message);
        }

        @NotNull
        public final String getCardAccessibility() {
            return this.cardAccessibility;
        }

        @NotNull
        public final String getCtaText() {
            return this.ctaText;
        }

        @Nullable
        public final MAAssetType.MAImageAsset getIcon() {
            return this.icon;
        }

        @NotNull
        public final Function0<Unit> getLearnMoreTappedListener() {
            return this.learnMoreTappedListener;
        }

        @NotNull
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int getViewType() {
            return 502;
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof Model;
        }
    }

    @Inject
    public ManagePassesLearnMoreDelegateAdapter(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public LearnMoreViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new LearnMoreViewHolder(this.rendererFactory, parent);
    }

    public void onBindViewHolder(@NotNull LearnMoreViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }
}
