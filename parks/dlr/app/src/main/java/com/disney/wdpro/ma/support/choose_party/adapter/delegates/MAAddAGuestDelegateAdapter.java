package com.disney.wdpro.ma.support.choose_party.adapter.delegates;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.choose_party.R;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.common.ViewMargins;
import com.disney.wdpro.ma.support.core.extensions.ResourcesExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0003\u0014\u0015\u0013B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAAddAGuestDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAAddAGuestDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAAddAGuestDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAAddAGuestDelegateAdapter$ViewHolder;", "holder", "item", OppStringUtils.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAAddAGuestDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAAddAGuestDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Companion", "ViewHolder", "Model", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAAddAGuestDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model>, MAViewAccessibilityExtensions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_add_a_guest_view_type;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAAddAGuestDelegateAdapter$Companion;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "VIEW_TYPE", OppStringUtils.EMPTY_STRING, "getVIEW_TYPE", "()I", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MAAddAGuestDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAAddAGuestDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAAddAGuestDelegateAdapter;Landroid/view/View;)V", "view", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "margins", OppStringUtils.EMPTY_STRING, "setMargins", "(Landroid/view/View;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;)V", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAAddAGuestDelegateAdapter$Model;", "item", "bind", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAAddAGuestDelegateAdapter$Model;)V", "Landroid/widget/LinearLayout;", "container", "Landroid/widget/LinearLayout;", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "buttonAssetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroid/widget/TextView;", "buttonText", "Landroid/widget/TextView;", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final MAAssetView buttonAssetView;

        @NotNull
        private final TextView buttonText;

        @NotNull
        private final LinearLayout container;
        final /* synthetic */ MAAddAGuestDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MAAddAGuestDelegateAdapter mAAddAGuestDelegateAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = mAAddAGuestDelegateAdapter;
            View viewFindViewById = view.findViewById(R.id.ma_add_guest_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.container = (LinearLayout) viewFindViewById;
            MAAssetView mAAssetViewFindViewById = view.findViewById(R.id.ma_add_guest_asset_view);
            Intrinsics.checkNotNullExpressionValue(mAAssetViewFindViewById, "findViewById(...)");
            MAAssetView mAAssetView = mAAssetViewFindViewById;
            this.buttonAssetView = mAAssetView;
            View viewFindViewById2 = view.findViewById(R.id.ma_clickable_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.buttonText = (TextView) viewFindViewById2;
            mAAssetView.configure(new MAAssetView.MAAssetViewConfig(mAAddAGuestDelegateAdapter.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(Model model) {
            model.getOnClick().invoke();
            return Unit.INSTANCE;
        }

        private final void setMargins(View view, ViewMargins margins) {
            Resources resources = view.getResources();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            Intrinsics.checkNotNull(resources);
            layoutParams.setMargins(ResourcesExtensionsKt.px(resources, margins != null ? margins.getLeftMargin() : R.dimen.margin_normal), ResourcesExtensionsKt.px(resources, margins != null ? margins.getTopMargin() : R.dimen.margin_large), ResourcesExtensionsKt.px(resources, margins != null ? margins.getRightMargin() : R.dimen.margin_normal), ResourcesExtensionsKt.px(resources, margins != null ? margins.getBottomMargin() : R.dimen.margin_xxlarge));
            view.setLayoutParams(layoutParams);
        }

        public final void bind(@NotNull final Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.buttonAssetView.drawAsset(item.getImage());
            this.buttonText.setText(item.getButtonText().getText());
            ViewExtensionsKt.setOnDebouncedClickListener$default(this.container, 0, new Function0() { // from class: com.disney.wdpro.ma.support.choose_party.adapter.delegates.a
                public final Object invoke() {
                    return MAAddAGuestDelegateAdapter.ViewHolder.bind$lambda$0(item);
                }
            }, 1, null);
            setMargins(this.container, item.getViewMargins());
            this.container.setContentDescription(item.getButtonText().getAccessibilityText());
            this.this$0.setAccessibilityClassName(this.container, Button.class);
        }
    }

    public MAAddAGuestDelegateAdapter(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public /* bridge */ void announceForAccessibilityIfScreenReaderOn(@NotNull View view, @NotNull String str) {
        super.announceForAccessibilityIfScreenReaderOn(view, str);
    }

    @NotNull
    public /* bridge */ AccessibilityManager getAccessibilityManager(@NotNull View view) {
        return super.getAccessibilityManager(view);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public /* bridge */ void requestFocusOnLayout(@NotNull View view) {
        super.requestFocusOnLayout(view);
    }

    public /* bridge */ void setAccessibilityClassName(@NotNull View view, @NotNull Class<? extends View> cls) {
        super.setAccessibilityClassName(view, cls);
    }

    public /* bridge */ void setMAAccessibilityHeading(@NotNull View view, boolean z) {
        super.setMAAccessibilityHeading(view, z);
    }

    public /* bridge */ void setRoleDescription(@NotNull View view, @NotNull String str) {
        super.setRoleDescription(view, str);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.ma_add_a_guest_link, false, 2, null));
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0001H\u0016J\u0010\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0001H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003J9\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010 \u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u001aHÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAAddAGuestDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "image", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "buttonText", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "viewMargins", "Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "onClick", "Lkotlin/Function0;", OppStringUtils.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/ViewMargins;Lkotlin/jvm/functions/Function0;)V", "getImage", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getButtonText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getViewMargins", "()Lcom/disney/wdpro/ma/support/core/common/ViewMargins;", "getOnClick", "()Lkotlin/jvm/functions/Function0;", "compareContentTo", OppStringUtils.EMPTY_STRING, "other", "isTheSameAs", "getViewType", OppStringUtils.EMPTY_STRING, "component1", "component2", "component3", "component4", "copy", "equals", OppStringUtils.EMPTY_STRING, "hashCode", "toString", OppStringUtils.EMPTY_STRING, "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem {

        @NotNull
        private final TextWithAccessibility buttonText;

        @NotNull
        private final MAAssetType image;

        @NotNull
        private final Function0<Unit> onClick;

        @Nullable
        private final ViewMargins viewMargins;

        public Model(@NotNull MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @Nullable ViewMargins viewMargins, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(mAAssetType, "image");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "buttonText");
            Intrinsics.checkNotNullParameter(function0, "onClick");
            this.image = mAAssetType;
            this.buttonText = textWithAccessibility;
            this.viewMargins = viewMargins;
            this.onClick = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Model copy$default(Model model, MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, ViewMargins viewMargins, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                mAAssetType = model.image;
            }
            if ((i & 2) != 0) {
                textWithAccessibility = model.buttonText;
            }
            if ((i & 4) != 0) {
                viewMargins = model.viewMargins;
            }
            if ((i & 8) != 0) {
                function0 = model.onClick;
            }
            return model.copy(mAAssetType, textWithAccessibility, viewMargins, function0);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAAssetType getImage() {
            return this.image;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getButtonText() {
            return this.buttonText;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        @NotNull
        public final Function0<Unit> component4() {
            return this.onClick;
        }

        @NotNull
        public final Model copy(@NotNull MAAssetType image, @NotNull TextWithAccessibility buttonText, @Nullable ViewMargins viewMargins, @NotNull Function0<Unit> onClick) {
            Intrinsics.checkNotNullParameter(image, "image");
            Intrinsics.checkNotNullParameter(buttonText, "buttonText");
            Intrinsics.checkNotNullParameter(onClick, "onClick");
            return new Model(image, buttonText, viewMargins, onClick);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.image, model.image) && Intrinsics.areEqual(this.buttonText, model.buttonText) && Intrinsics.areEqual(this.viewMargins, model.viewMargins) && Intrinsics.areEqual(this.onClick, model.onClick);
        }

        @NotNull
        public final TextWithAccessibility getButtonText() {
            return this.buttonText;
        }

        @NotNull
        public final MAAssetType getImage() {
            return this.image;
        }

        @NotNull
        public final Function0<Unit> getOnClick() {
            return this.onClick;
        }

        @Nullable
        public final ViewMargins getViewMargins() {
            return this.viewMargins;
        }

        public int getViewType() {
            return MAAddAGuestDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = ((this.image.hashCode() * 31) + this.buttonText.hashCode()) * 31;
            ViewMargins viewMargins = this.viewMargins;
            return ((iHashCode + (viewMargins == null ? 0 : viewMargins.hashCode())) * 31) + this.onClick.hashCode();
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(this.buttonText, ((Model) other).buttonText);
        }

        @NotNull
        public String toString() {
            return "Model(image=" + this.image + ", buttonText=" + this.buttonText + ", viewMargins=" + this.viewMargins + ", onClick=" + this.onClick + ")";
        }

        public /* synthetic */ Model(MAAssetType mAAssetType, TextWithAccessibility textWithAccessibility, ViewMargins viewMargins, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAAssetType, textWithAccessibility, (i & 4) != 0 ? null : viewMargins, function0);
        }
    }
}
