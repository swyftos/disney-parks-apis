package com.disney.wdpro.ma.detail.ui.detail.adapter.delegates;

import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.Group;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.detail.domain.repositories.content.LinkInfo;
import com.disney.wdpro.ma.detail.domain.repositories.content.TextDescriptionWithLink;
import com.disney.wdpro.ma.detail.ui.R;
import com.disney.wdpro.ma.detail.ui.common.SpannableUtils;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u00192\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u001a\u001b\u0019B9\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u001c\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0017R\"\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsWhatsThisDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsWhatsThisDelegateAdapter$PassDetailsWhatsThisViewHolder;", "Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsWhatsThisDelegateAdapter$PassDetailsWhatsThisViewType;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "renderersFactory", "Lkotlin/Function0;", "", "ctaListener", "Lkotlin/Function1;", "", "deeplinkHandler", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsWhatsThisDelegateAdapter$PassDetailsWhatsThisViewHolder;", "holder", "item", "onBindViewHolder", "(Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsWhatsThisDelegateAdapter$PassDetailsWhatsThisViewHolder;Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsWhatsThisDelegateAdapter$PassDetailsWhatsThisViewType;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "Companion", "PassDetailsWhatsThisViewHolder", "PassDetailsWhatsThisViewType", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MADetailsWhatsThisDelegateAdapter implements com.disney.wdpro.commons.adapter.c<PassDetailsWhatsThisViewHolder, PassDetailsWhatsThisViewType> {
    public static final int VIEW_TYPE = 704;

    @Nullable
    private final Function0<Unit> ctaListener;

    @Nullable
    private final Function1<String, Unit> deeplinkHandler;

    @NotNull
    private final MAAssetTypeRendererFactory renderersFactory;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0019\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010&\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001e¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsWhatsThisDelegateAdapter$PassDetailsWhatsThisViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroidx/cardview/widget/CardView;", "whatsThisIconContainerView", "Landroidx/cardview/widget/CardView;", "getWhatsThisIconContainerView", "()Landroidx/cardview/widget/CardView;", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "whatsThisIconImageView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "getWhatsThisIconImageView", "()Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "whatsThisIconWithoutContainer", "getWhatsThisIconWithoutContainer", "Landroid/widget/TextView;", "whatsThisTitleView", "Landroid/widget/TextView;", "getWhatsThisTitleView", "()Landroid/widget/TextView;", "whatsThisDescriptionView", "getWhatsThisDescriptionView", "findOutWhereYouCanGoTextView", "getFindOutWhereYouCanGoTextView", "whatsThisAccessibilityView", "Landroid/view/View;", "getWhatsThisAccessibilityView", "()Landroid/view/View;", "findOutWhereYouCanGoAccessibilityView", "getFindOutWhereYouCanGoAccessibilityView", "Landroidx/constraintlayout/widget/Group;", "ctaGroup", "Landroidx/constraintlayout/widget/Group;", "getCtaGroup", "()Landroidx/constraintlayout/widget/Group;", "ctaView", "getCtaView", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final class PassDetailsWhatsThisViewHolder extends RecyclerView.g0 {

        @NotNull
        private final Group ctaGroup;

        @NotNull
        private final View ctaView;

        @NotNull
        private final View findOutWhereYouCanGoAccessibilityView;

        @NotNull
        private final TextView findOutWhereYouCanGoTextView;

        @NotNull
        private final View whatsThisAccessibilityView;

        @NotNull
        private final TextView whatsThisDescriptionView;

        @NotNull
        private final CardView whatsThisIconContainerView;

        @NotNull
        private final MAAssetView whatsThisIconImageView;

        @NotNull
        private final MAAssetView whatsThisIconWithoutContainer;

        @NotNull
        private final TextView whatsThisTitleView;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PassDetailsWhatsThisViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            CardView cardViewFindViewById = view.findViewById(R.id.iconContainerCardView);
            Intrinsics.checkNotNullExpressionValue(cardViewFindViewById, "findViewById(...)");
            this.whatsThisIconContainerView = cardViewFindViewById;
            MAAssetView mAAssetViewFindViewById = view.findViewById(R.id.iconImageView);
            Intrinsics.checkNotNullExpressionValue(mAAssetViewFindViewById, "findViewById(...)");
            this.whatsThisIconImageView = mAAssetViewFindViewById;
            MAAssetView mAAssetViewFindViewById2 = view.findViewById(R.id.iconWithoutContainer);
            Intrinsics.checkNotNullExpressionValue(mAAssetViewFindViewById2, "findViewById(...)");
            this.whatsThisIconWithoutContainer = mAAssetViewFindViewById2;
            View viewFindViewById = view.findViewById(R.id.whatsThisTitle);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.whatsThisTitleView = (TextView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.whatsThisDescriptionView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.whatsThisDescriptionView = (TextView) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(R.id.findOutWhereYouCanGoText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.findOutWhereYouCanGoTextView = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.whatsThisAccessibilityView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.whatsThisAccessibilityView = viewFindViewById4;
            View viewFindViewById5 = view.findViewById(R.id.findOutWhereYouCanGoAccessibilityView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
            this.findOutWhereYouCanGoAccessibilityView = viewFindViewById5;
            Group groupFindViewById = view.findViewById(R.id.ctaGroup);
            Intrinsics.checkNotNullExpressionValue(groupFindViewById, "findViewById(...)");
            this.ctaGroup = groupFindViewById;
            View viewFindViewById6 = view.findViewById(R.id.findOutWhereYouCanGoAccessibilityView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
            this.ctaView = viewFindViewById6;
        }

        @NotNull
        public final Group getCtaGroup() {
            return this.ctaGroup;
        }

        @NotNull
        public final View getCtaView() {
            return this.ctaView;
        }

        @NotNull
        public final View getFindOutWhereYouCanGoAccessibilityView() {
            return this.findOutWhereYouCanGoAccessibilityView;
        }

        @NotNull
        public final TextView getFindOutWhereYouCanGoTextView() {
            return this.findOutWhereYouCanGoTextView;
        }

        @NotNull
        public final View getWhatsThisAccessibilityView() {
            return this.whatsThisAccessibilityView;
        }

        @NotNull
        public final TextView getWhatsThisDescriptionView() {
            return this.whatsThisDescriptionView;
        }

        @NotNull
        public final CardView getWhatsThisIconContainerView() {
            return this.whatsThisIconContainerView;
        }

        @NotNull
        public final MAAssetView getWhatsThisIconImageView() {
            return this.whatsThisIconImageView;
        }

        @NotNull
        public final MAAssetView getWhatsThisIconWithoutContainer() {
            return this.whatsThisIconWithoutContainer;
        }

        @NotNull
        public final TextView getWhatsThisTitleView() {
            return this.whatsThisTitleView;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MADetailsWhatsThisDelegateAdapter(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory, @Nullable Function0<Unit> function0, @Nullable Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "renderersFactory");
        this.renderersFactory = mAAssetTypeRendererFactory;
        this.ctaListener = function0;
        this.deeplinkHandler = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$0(MADetailsWhatsThisDelegateAdapter mADetailsWhatsThisDelegateAdapter, PassDetailsWhatsThisViewType passDetailsWhatsThisViewType) {
        Function1<String, Unit> function1 = mADetailsWhatsThisDelegateAdapter.deeplinkHandler;
        LinkInfo link = passDetailsWhatsThisViewType.getDescription().getLink();
        Intrinsics.checkNotNull(link);
        function1.invoke(link.getDeeplink());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$1(MADetailsWhatsThisDelegateAdapter mADetailsWhatsThisDelegateAdapter) {
        Function0<Unit> function0 = mADetailsWhatsThisDelegateAdapter.ctaListener;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public PassDetailsWhatsThisViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new PassDetailsWhatsThisViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.pass_details_whats_this_item_view, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull PassDetailsWhatsThisViewHolder holder, @NotNull final PassDetailsWhatsThisViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getShowOnlyCta()) {
            holder.getWhatsThisTitleView().setVisibility(4);
            holder.getWhatsThisIconContainerView().setVisibility(4);
            holder.getWhatsThisIconImageView().setVisibility(4);
            holder.getWhatsThisIconWithoutContainer().setVisibility(4);
            holder.getWhatsThisAccessibilityView().setVisibility(8);
            holder.getWhatsThisDescriptionView().setVisibility(8);
        } else {
            holder.getWhatsThisTitleView().setVisibility(0);
            holder.getWhatsThisDescriptionView().setVisibility(0);
            holder.getWhatsThisAccessibilityView().setVisibility(0);
            if (item.getShowContainerIcon()) {
                holder.getWhatsThisIconContainerView().setVisibility(0);
                holder.getWhatsThisIconImageView().setVisibility(0);
                holder.getWhatsThisIconWithoutContainer().setVisibility(8);
                holder.getWhatsThisIconContainerView().setCardBackgroundColor(androidx.core.content.a.getColor(holder.getWhatsThisIconContainerView().getContext(), item.getIconBackgroundColor()));
                holder.getWhatsThisIconImageView().configure(new MAAssetView.MAAssetViewConfig(this.renderersFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
                holder.getWhatsThisIconImageView().drawAsset(item.getImageAsset());
            } else {
                holder.getWhatsThisIconContainerView().setVisibility(8);
                holder.getWhatsThisIconImageView().setVisibility(8);
                holder.getWhatsThisIconWithoutContainer().setVisibility(0);
                holder.getWhatsThisIconWithoutContainer().configure(new MAAssetView.MAAssetViewConfig(this.renderersFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
                holder.getWhatsThisIconWithoutContainer().drawAsset(item.getImageAsset());
            }
            holder.getWhatsThisTitleView().setText(item.getTitle());
            if (item.getDescription().getLink() != null && this.deeplinkHandler != null) {
                holder.getWhatsThisDescriptionView().setText(SpannableUtils.INSTANCE.createClickableSpan(item.getDescription(), new Function0() { // from class: com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.g
                    public final Object invoke() {
                        return MADetailsWhatsThisDelegateAdapter.onBindViewHolder$lambda$0$0(this.a, item);
                    }
                }));
                holder.getWhatsThisDescriptionView().setMovementMethod(LinkMovementMethod.getInstance());
            } else {
                holder.getWhatsThisDescriptionView().setText(item.getDescription().getDescription().getText());
            }
            holder.getWhatsThisAccessibilityView().setContentDescription(CollectionsKt.joinToString$default(CollectionsKt.listOf(new String[]{item.getTitle(), item.getDescription().getDescription().getText()}), (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
        }
        if (item.getCtaText() != null) {
            holder.getCtaGroup().setVisibility(0);
            holder.getCtaView().setVisibility(0);
            com.disney.wdpro.ma.view_commons.ViewExtensionsKt.setOnDebouncedClickListener$default(holder.getCtaView(), 0, new Function0() { // from class: com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.h
                public final Object invoke() {
                    return MADetailsWhatsThisDelegateAdapter.onBindViewHolder$lambda$0$1(this.a);
                }
            }, 1, (Object) null);
            holder.getFindOutWhereYouCanGoTextView().setText(item.getCtaText().getText());
            holder.getFindOutWhereYouCanGoAccessibilityView().setContentDescription(item.getCtaText().getAccessibilityText());
            r0.n0(holder.getFindOutWhereYouCanGoAccessibilityView(), new androidx.core.view.a() { // from class: com.disney.wdpro.ma.detail.ui.detail.adapter.delegates.MADetailsWhatsThisDelegateAdapter$onBindViewHolder$1$2
                public void onInitializeAccessibilityNodeInfo(View host, j info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.q0(Button.class.getName());
                }
            });
            return;
        }
        holder.getCtaGroup().setVisibility(8);
        holder.getCtaView().setVisibility(8);
    }

    public /* synthetic */ MADetailsWhatsThisDelegateAdapter(MAAssetTypeRendererFactory mAAssetTypeRendererFactory, Function0 function0, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mAAssetTypeRendererFactory, (i & 2) != 0 ? null : function0, (i & 4) != 0 ? null : function1);
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0001H\u0016J\b\u0010\"\u001a\u00020\tH\u0016J\u0010\u0010#\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\u0001H\u0016J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\tHÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010*\u001a\u00020\u000eHÆ\u0003J\t\u0010+\u001a\u00020\u000eHÆ\u0003J[\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001J\u0013\u0010-\u001a\u00020\u000e2\b\u0010!\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u00020\tHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001e¨\u00061"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/adapter/delegates/MADetailsWhatsThisDelegateAdapter$PassDetailsWhatsThisViewType;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "title", "", "description", "Lcom/disney/wdpro/ma/detail/domain/repositories/content/TextDescriptionWithLink;", "imageAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "iconColor", "", "iconBackgroundColor", "ctaText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "showOnlyCta", "", "showContainerIcon", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/detail/domain/repositories/content/TextDescriptionWithLink;Lcom/disney/wdpro/ma/support/assets/MAAssetType;IILcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZZ)V", "getTitle", "()Ljava/lang/String;", "getDescription", "()Lcom/disney/wdpro/ma/detail/domain/repositories/content/TextDescriptionWithLink;", "getImageAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getIconColor", "()I", "getIconBackgroundColor", "getCtaText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getShowOnlyCta", "()Z", "getShowContainerIcon", "compareContentTo", MADetailCMSLabelInfo.OTHER, "getViewType", "isTheSameAs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "hashCode", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
    public static final /* data */ class PassDetailsWhatsThisViewType implements MADiffUtilAdapterItem {

        @Nullable
        private final TextWithAccessibility ctaText;

        @NotNull
        private final TextDescriptionWithLink description;
        private final int iconBackgroundColor;
        private final int iconColor;

        @NotNull
        private final MAAssetType imageAsset;
        private final boolean showContainerIcon;
        private final boolean showOnlyCta;

        @NotNull
        private final String title;

        public PassDetailsWhatsThisViewType(@NotNull String str, @NotNull TextDescriptionWithLink textDescriptionWithLink, @NotNull MAAssetType mAAssetType, int i, int i2, @Nullable TextWithAccessibility textWithAccessibility, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(textDescriptionWithLink, "description");
            Intrinsics.checkNotNullParameter(mAAssetType, "imageAsset");
            this.title = str;
            this.description = textDescriptionWithLink;
            this.imageAsset = mAAssetType;
            this.iconColor = i;
            this.iconBackgroundColor = i2;
            this.ctaText = textWithAccessibility;
            this.showOnlyCta = z;
            this.showContainerIcon = z2;
        }

        public static /* synthetic */ PassDetailsWhatsThisViewType copy$default(PassDetailsWhatsThisViewType passDetailsWhatsThisViewType, String str, TextDescriptionWithLink textDescriptionWithLink, MAAssetType mAAssetType, int i, int i2, TextWithAccessibility textWithAccessibility, boolean z, boolean z2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = passDetailsWhatsThisViewType.title;
            }
            if ((i3 & 2) != 0) {
                textDescriptionWithLink = passDetailsWhatsThisViewType.description;
            }
            if ((i3 & 4) != 0) {
                mAAssetType = passDetailsWhatsThisViewType.imageAsset;
            }
            if ((i3 & 8) != 0) {
                i = passDetailsWhatsThisViewType.iconColor;
            }
            if ((i3 & 16) != 0) {
                i2 = passDetailsWhatsThisViewType.iconBackgroundColor;
            }
            if ((i3 & 32) != 0) {
                textWithAccessibility = passDetailsWhatsThisViewType.ctaText;
            }
            if ((i3 & 64) != 0) {
                z = passDetailsWhatsThisViewType.showOnlyCta;
            }
            if ((i3 & 128) != 0) {
                z2 = passDetailsWhatsThisViewType.showContainerIcon;
            }
            boolean z3 = z;
            boolean z4 = z2;
            int i4 = i2;
            TextWithAccessibility textWithAccessibility2 = textWithAccessibility;
            return passDetailsWhatsThisViewType.copy(str, textDescriptionWithLink, mAAssetType, i, i4, textWithAccessibility2, z3, z4);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextDescriptionWithLink getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAAssetType getImageAsset() {
            return this.imageAsset;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getIconColor() {
            return this.iconColor;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getIconBackgroundColor() {
            return this.iconBackgroundColor;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final TextWithAccessibility getCtaText() {
            return this.ctaText;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final boolean getShowOnlyCta() {
            return this.showOnlyCta;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final boolean getShowContainerIcon() {
            return this.showContainerIcon;
        }

        @NotNull
        public final PassDetailsWhatsThisViewType copy(@NotNull String title, @NotNull TextDescriptionWithLink description, @NotNull MAAssetType imageAsset, int iconColor, int iconBackgroundColor, @Nullable TextWithAccessibility ctaText, boolean showOnlyCta, boolean showContainerIcon) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(imageAsset, "imageAsset");
            return new PassDetailsWhatsThisViewType(title, description, imageAsset, iconColor, iconBackgroundColor, ctaText, showOnlyCta, showContainerIcon);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PassDetailsWhatsThisViewType)) {
                return false;
            }
            PassDetailsWhatsThisViewType passDetailsWhatsThisViewType = (PassDetailsWhatsThisViewType) other;
            return Intrinsics.areEqual(this.title, passDetailsWhatsThisViewType.title) && Intrinsics.areEqual(this.description, passDetailsWhatsThisViewType.description) && Intrinsics.areEqual(this.imageAsset, passDetailsWhatsThisViewType.imageAsset) && this.iconColor == passDetailsWhatsThisViewType.iconColor && this.iconBackgroundColor == passDetailsWhatsThisViewType.iconBackgroundColor && Intrinsics.areEqual(this.ctaText, passDetailsWhatsThisViewType.ctaText) && this.showOnlyCta == passDetailsWhatsThisViewType.showOnlyCta && this.showContainerIcon == passDetailsWhatsThisViewType.showContainerIcon;
        }

        @Nullable
        public final TextWithAccessibility getCtaText() {
            return this.ctaText;
        }

        @NotNull
        public final TextDescriptionWithLink getDescription() {
            return this.description;
        }

        public final int getIconBackgroundColor() {
            return this.iconBackgroundColor;
        }

        public final int getIconColor() {
            return this.iconColor;
        }

        @NotNull
        public final MAAssetType getImageAsset() {
            return this.imageAsset;
        }

        public final boolean getShowContainerIcon() {
            return this.showContainerIcon;
        }

        public final boolean getShowOnlyCta() {
            return this.showOnlyCta;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int getViewType() {
            return 704;
        }

        public int hashCode() {
            int iHashCode = ((((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.imageAsset.hashCode()) * 31) + Integer.hashCode(this.iconColor)) * 31) + Integer.hashCode(this.iconBackgroundColor)) * 31;
            TextWithAccessibility textWithAccessibility = this.ctaText;
            return ((((iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + Boolean.hashCode(this.showOnlyCta)) * 31) + Boolean.hashCode(this.showContainerIcon);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, MADetailCMSLabelInfo.OTHER);
            if (!(other instanceof PassDetailsWhatsThisViewType)) {
                return false;
            }
            PassDetailsWhatsThisViewType passDetailsWhatsThisViewType = (PassDetailsWhatsThisViewType) other;
            return Intrinsics.areEqual(this.title, passDetailsWhatsThisViewType.title) && Intrinsics.areEqual(this.description, passDetailsWhatsThisViewType.description) && Intrinsics.areEqual(this.ctaText, passDetailsWhatsThisViewType.ctaText);
        }

        @NotNull
        public String toString() {
            return "PassDetailsWhatsThisViewType(title=" + this.title + ", description=" + this.description + ", imageAsset=" + this.imageAsset + ", iconColor=" + this.iconColor + ", iconBackgroundColor=" + this.iconBackgroundColor + ", ctaText=" + this.ctaText + ", showOnlyCta=" + this.showOnlyCta + ", showContainerIcon=" + this.showContainerIcon + ")";
        }

        public /* synthetic */ PassDetailsWhatsThisViewType(String str, TextDescriptionWithLink textDescriptionWithLink, MAAssetType mAAssetType, int i, int i2, TextWithAccessibility textWithAccessibility, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, textDescriptionWithLink, mAAssetType, i, i2, (i3 & 32) != 0 ? null : textWithAccessibility, (i3 & 64) != 0 ? false : z, (i3 & 128) != 0 ? false : z2);
        }
    }
}
