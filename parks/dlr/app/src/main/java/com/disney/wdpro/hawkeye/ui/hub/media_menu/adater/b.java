package com.disney.wdpro.hawkeye.ui.hub.media_menu.adater;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.hawkeye.ui.hub.media_menu.HawkeyeMediaTypeMenuItem;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import gu.l;
import gu.n;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0001\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001cB\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0015\u001a\u00020\n2\n\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R\u001c\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/adater/b;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/adater/b$a;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/g;", "items", "", "L", "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "K", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/adater/b$a;", "holder", "position", "J", "(Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/adater/b$a;I)V", "getItemCount", "()I", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "menuItems", "Ljava/util/List;", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends RecyclerView.h<a> {
    public static final int $stable = 8;

    @NotNull
    private List<HawkeyeMediaTypeMenuItem> menuItems;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\n \r*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0014\u001a\n \r*\u0004\u0018\u00010\u00130\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\n \r*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u001c\u0010\u0017\u001a\n \r*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/adater/b$a;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Landroid/view/ViewGroup;", "viewParent", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/adater/b;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/g;", "item", "", "d", "(Lcom/disney/wdpro/hawkeye/ui/hub/media_menu/g;)V", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "kotlin.jvm.PlatformType", "mediaTypeIcon", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroid/widget/TextView;", "mediaTypeNameTextView", "Landroid/widget/TextView;", "Landroid/view/View;", "mediaNameAccessibilityHelper", "Landroid/view/View;", "linkedCountTextView", "actionTextView", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a extends RecyclerView.g0 implements MAViewAccessibilityExtensions {
        private final TextView actionTextView;
        private final TextView linkedCountTextView;
        private final View mediaNameAccessibilityHelper;
        private final MAAssetView mediaTypeIcon;
        private final TextView mediaTypeNameTextView;
        final /* synthetic */ b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull b bVar, ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, n.hawkeye_item_media_type_menu_item, false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "viewParent");
            this.this$0 = bVar;
            MAAssetView mAAssetViewFindViewById = ((RecyclerView.g0) this).itemView.findViewById(l.mediaTypeIcon);
            this.mediaTypeIcon = mAAssetViewFindViewById;
            this.mediaTypeNameTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(l.mediaTypeNameTextView);
            this.mediaNameAccessibilityHelper = ((RecyclerView.g0) this).itemView.findViewById(l.mediaNameAccessibilityHelper);
            this.linkedCountTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(l.linkedCountTextView);
            this.actionTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(l.actionTextView);
            mAAssetViewFindViewById.configure(new MAAssetView.MAAssetViewConfig(bVar.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit e(HawkeyeMediaTypeMenuItem hawkeyeMediaTypeMenuItem) {
            hawkeyeMediaTypeMenuItem.getActionCtaConfig().c().invoke(hawkeyeMediaTypeMenuItem.getProductTypeId(), hawkeyeMediaTypeMenuItem.getActionCtaConfig().getActionType(), Boolean.valueOf(hawkeyeMediaTypeMenuItem.getLinked()));
            return Unit.INSTANCE;
        }

        public final void d(@NotNull final HawkeyeMediaTypeMenuItem item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.mediaTypeIcon.drawAsset(item.getIcon());
            this.mediaTypeNameTextView.setText(item.getMediaTypeName().getText());
            this.mediaNameAccessibilityHelper.setContentDescription(item.getMediaAccessibility());
            String mediaLinked = item.getMediaLinked();
            if (mediaLinked == null || mediaLinked.length() == 0) {
                this.linkedCountTextView.setVisibility(8);
            } else {
                this.linkedCountTextView.setVisibility(0);
                this.linkedCountTextView.setText(item.getMediaLinked());
            }
            TextView textView = this.actionTextView;
            Intrinsics.checkNotNullExpressionValue(textView, "actionTextView");
            setRoleDescription(textView, "Button");
            this.actionTextView.setText(item.getActionCtaConfig().getActionText().getText());
            this.actionTextView.setContentDescription(item.getActionCtaConfig().getActionText().getAccessibilityText());
            TextView textView2 = this.actionTextView;
            Intrinsics.checkNotNullExpressionValue(textView2, "actionTextView");
            com.disney.wdpro.ma.view_commons.ViewExtensionsKt.setOnDebouncedClickListener$default(textView2, 0, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.media_menu.adater.a
                public final Object invoke() {
                    return b.a.e(item);
                }
            }, 1, (Object) null);
        }
    }

    @Inject
    public b(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.rendererFactory = mAAssetTypeRendererFactory;
        this.menuItems = CollectionsKt.emptyList();
    }

    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull a holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.d(this.menuItems.get(position));
    }

    @NotNull
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public a onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new a(this, parent);
    }

    public final void L(@NotNull List<HawkeyeMediaTypeMenuItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.menuItems = items;
        notifyDataSetChanged();
    }

    public int getItemCount() {
        return this.menuItems.size();
    }
}
