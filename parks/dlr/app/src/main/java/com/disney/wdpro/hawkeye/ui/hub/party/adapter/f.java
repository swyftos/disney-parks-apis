package com.disney.wdpro.hawkeye.ui.hub.party.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.dash.dao.f0;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import gu.l;
import gu.n;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u000f\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f$c;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Landroid/view/ViewGroup;", "parent", "d", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f$b;", "holder", "item", "", "b", "(Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f$b;Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f$c;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Companion", "c", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class f implements com.disney.wdpro.commons.adapter.c<b, c> {
    public static final int VIEW_TYPE = 421003;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\n \r*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\n \r*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\n \r*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f$c;", "model", "", "d", "(Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f$c;)V", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "kotlin.jvm.PlatformType", "informationImageView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroidx/cardview/widget/CardView;", "learnMoreItemCardView", "Landroidx/cardview/widget/CardView;", "Landroid/widget/TextView;", "informationCardHeader", "Landroid/widget/TextView;", "informationCardDescription", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.g0 implements MAViewAccessibilityExtensions {
        private final TextView informationCardDescription;
        private final TextView informationCardHeader;
        private final MAAssetView informationImageView;
        private final CardView learnMoreItemCardView;
        final /* synthetic */ f this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull f fVar, ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, n.hawkeye_item_information_card, false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = fVar;
            MAAssetView mAAssetViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(l.informationImageView);
            this.informationImageView = mAAssetViewFindViewById;
            this.learnMoreItemCardView = ((RecyclerView.g0) this).itemView.findViewById(l.learnMoreItemCardView);
            this.informationCardHeader = (TextView) ((RecyclerView.g0) this).itemView.findViewById(l.informationCardHeader);
            this.informationCardDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(l.informationCardDescription);
            mAAssetViewFindViewById.configure(new MAAssetView.MAAssetViewConfig(fVar.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(c cVar) {
            cVar.e().invoke(cVar);
            return Unit.INSTANCE;
        }

        public final void d(@NotNull final c model) {
            Intrinsics.checkNotNullParameter(model, "model");
            View view = ((RecyclerView.g0) this).itemView;
            CardView cardView = this.learnMoreItemCardView;
            Intrinsics.checkNotNullExpressionValue(cardView, "learnMoreItemCardView");
            setRoleDescription(cardView, "Button");
            this.learnMoreItemCardView.setContentDescription(model.getInformationHeader().getAccessibilityText() + model.getInformationDescription().getAccessibilityText());
            this.informationImageView.drawAsset(model.getAssetType());
            this.informationCardHeader.setText(model.getInformationHeader().getText());
            this.informationCardDescription.setText(model.getInformationDescription().getText());
            Intrinsics.checkNotNull(view);
            com.disney.wdpro.ma.view_commons.ViewExtensionsKt.setOnDebouncedClickListener$default(view, 0, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.party.adapter.g
                public final Object invoke() {
                    return f.b.e(model);
                }
            }, 1, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BT\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u000b¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u001a\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b$\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010'R2\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/f$c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "", "informationId", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "assetType", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "informationHeader", "informationDescription", "Lyq/a;", "deeplinkDestination", "Lkotlin/Function1;", "Lkotlin/ParameterName;", f0.NAME_PROPERTY, "model", "", "listener", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lyq/a;Lkotlin/jvm/functions/Function1;)V", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "", "getViewType", "()I", "isTheSameAs", "Ljava/lang/String;", "getInformationId", "()Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "Lyq/a;", "b", "()Lyq/a;", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final MAAssetType assetType;

        @Nullable
        private final yq.a deeplinkDestination;

        @NotNull
        private final TextWithAccessibility informationDescription;

        @NotNull
        private final TextWithAccessibility informationHeader;

        @NotNull
        private final String informationId;

        @NotNull
        private final Function1<c, Unit> listener;

        /* JADX WARN: Multi-variable type inference failed */
        public c(@NotNull String str, @NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable yq.a aVar, @NotNull Function1<? super c, Unit> function1) {
            Intrinsics.checkNotNullParameter(str, "informationId");
            Intrinsics.checkNotNullParameter(mAAssetType, "assetType");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "informationHeader");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "informationDescription");
            Intrinsics.checkNotNullParameter(function1, "listener");
            this.informationId = str;
            this.assetType = mAAssetType;
            this.informationHeader = textWithAccessibility;
            this.informationDescription = textWithAccessibility2;
            this.deeplinkDestination = aVar;
            this.listener = function1;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAAssetType getAssetType() {
            return this.assetType;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final yq.a getDeeplinkDestination() {
            return this.deeplinkDestination;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final TextWithAccessibility getInformationDescription() {
            return this.informationDescription;
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return true;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final TextWithAccessibility getInformationHeader() {
            return this.informationHeader;
        }

        @NotNull
        public final Function1<c, Unit> e() {
            return this.listener;
        }

        public int getViewType() {
            return f.VIEW_TYPE;
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof c) && Intrinsics.areEqual(this.informationId, ((c) other).informationId);
        }
    }

    @Inject
    public f(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull b holder, @NotNull c item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.d(item);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new b(this, parent);
    }
}
