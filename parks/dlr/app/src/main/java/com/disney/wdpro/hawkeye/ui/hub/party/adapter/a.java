package com.disney.wdpro.hawkeye.ui.hub.party.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.CouchbaseResourceConstants;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import gu.j;
import gu.l;
import gu.n;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00122\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0003\u0013\u000f\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000f\u001a\u00020\u000e2\n\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$b;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "renderersFactory", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Landroid/view/ViewGroup;", "parent", "d", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$b;", "holder", "item", "", "b", "(Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$b;Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Companion", "c", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements com.disney.wdpro.commons.adapter.c<b, c> {
    public static final int VIEW_TYPE = 421001;

    @NotNull
    private final MAAssetTypeRendererFactory renderersFactory;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u000e\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\n \r*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\n \r*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u001c\u0010\u0014\u001a\n \r*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u001c\u0010\u0015\u001a\n \r*\u0004\u0018\u00010\f0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\u001c\u0010\u0017\u001a\n \r*\u0004\u0018\u00010\u00160\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$b;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Landroid/view/ViewGroup;", "parent", "<init>", "(Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a;Landroid/view/ViewGroup;)V", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c;", "model", "", "f", "(Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c;)V", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "guestNameTextView", "Landroid/widget/TextView;", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "guestAvatarAssetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "linkedObjectAssetView", "moreDevicesMenuAssetView", "linkedObjectDescription", "Landroid/view/View;", "linkedObjectCtaHelper", "Landroid/view/View;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends RecyclerView.g0 implements MAViewAccessibilityExtensions {
        private final MAAssetView guestAvatarAssetView;
        private final TextView guestNameTextView;
        private final MAAssetView linkedObjectAssetView;
        private final View linkedObjectCtaHelper;
        private final TextView linkedObjectDescription;
        private final MAAssetView moreDevicesMenuAssetView;
        final /* synthetic */ a this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull a aVar, ViewGroup viewGroup) {
            super(ViewExtensionsKt.inflate$default(viewGroup, n.hawkeye_item_guest_card, false, 2, (Object) null));
            Intrinsics.checkNotNullParameter(viewGroup, "parent");
            this.this$0 = aVar;
            this.guestNameTextView = (TextView) ((RecyclerView.g0) this).itemView.findViewById(l.guestNameTextView);
            this.guestAvatarAssetView = ((RecyclerView.g0) this).itemView.findViewById(l.guestAvatarAssetView);
            this.linkedObjectAssetView = ((RecyclerView.g0) this).itemView.findViewById(l.linkedObjectAssetView);
            this.moreDevicesMenuAssetView = ((RecyclerView.g0) this).itemView.findViewById(l.moreDevicesMenuAssetView);
            this.linkedObjectDescription = (TextView) ((RecyclerView.g0) this).itemView.findViewById(l.linkedObjectDescription);
            this.linkedObjectCtaHelper = ((RecyclerView.g0) this).itemView.findViewById(l.linkedObjectCtaHelper);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit g(c cVar) {
            cVar.getGuestActionsListener().f(cVar.getGuestId());
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(c cVar) {
            cVar.getGuestActionsListener().e(cVar);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit i(c cVar) {
            cVar.getGuestActionsListener().o(cVar);
            return Unit.INSTANCE;
        }

        public final void f(@NotNull final c model) {
            Intrinsics.checkNotNullParameter(model, "model");
            View view = ((RecyclerView.g0) this).itemView;
            a aVar = this.this$0;
            view.setContentDescription(model.getGuestName().getAccessibilityText());
            Intrinsics.checkNotNull(view);
            com.disney.wdpro.ma.view_commons.ViewExtensionsKt.setOnDebouncedClickListener$default(view, 0, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.party.adapter.b
                public final Object invoke() {
                    return a.b.g(model);
                }
            }, 1, (Object) null);
            setRoleDescription(view, "Button");
            this.guestNameTextView.setText(model.getGuestName().getText());
            MAAssetView.MAAssetViewConfig mAAssetViewConfig = new MAAssetView.MAAssetViewConfig(aVar.renderersFactory, new MADrawable.MADrawableRes(j.avatar_placeholder), (MADrawableFactoryProvider) null, 4, (DefaultConstructorMarker) null);
            this.guestAvatarAssetView.configure(mAAssetViewConfig);
            this.linkedObjectAssetView.configure(mAAssetViewConfig);
            this.moreDevicesMenuAssetView.configure(mAAssetViewConfig);
            if (model.getGuestAvatar() == null) {
                this.guestAvatarAssetView.setVisibility(8);
            } else {
                this.guestAvatarAssetView.setVisibility(0);
                this.guestAvatarAssetView.drawAsset(model.getGuestAvatar());
            }
            this.linkedObjectAssetView.drawAsset(model.getGuestCustomAction().getIcon());
            this.linkedObjectDescription.setText(model.getGuestCustomAction().getActionMessage().getText());
            View view2 = this.linkedObjectCtaHelper;
            Intrinsics.checkNotNullExpressionValue(view2, "linkedObjectCtaHelper");
            setRoleDescription(view2, "Button");
            this.linkedObjectCtaHelper.setContentDescription(model.getGuestCustomAction().getActionMessage().getAccessibilityText());
            View view3 = this.linkedObjectCtaHelper;
            Intrinsics.checkNotNullExpressionValue(view3, "linkedObjectCtaHelper");
            com.disney.wdpro.ma.view_commons.ViewExtensionsKt.setOnDebouncedClickListener$default(view3, 0, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.party.adapter.c
                public final Object invoke() {
                    return a.b.h(model);
                }
            }, 1, (Object) null);
            MAAssetView mAAssetView = this.moreDevicesMenuAssetView;
            Intrinsics.checkNotNullExpressionValue(mAAssetView, "moreDevicesMenuAssetView");
            setRoleDescription(mAAssetView, "Button");
            this.moreDevicesMenuAssetView.drawAsset(model.getMoreLinkedObjectsAssetType());
            this.moreDevicesMenuAssetView.setContentDescription(model.getMoreLinkableObjectsCtaAccessibility());
            MAAssetView mAAssetView2 = this.moreDevicesMenuAssetView;
            Intrinsics.checkNotNullExpressionValue(mAAssetView2, "moreDevicesMenuAssetView");
            com.disney.wdpro.ma.view_commons.ViewExtensionsKt.setOnDebouncedClickListener$default(mAAssetView2, 0, new Function0() { // from class: com.disney.wdpro.hawkeye.ui.hub.party.adapter.d
                public final Object invoke() {
                    return a.b.i(model);
                }
            }, 1, (Object) null);
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001c'BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0017\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b$\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b%\u0010\u001dR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "", hy.c.GUEST_ID, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "guestAvatar", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "guestName", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$a;", "guestCustomAction", "moreLinkableObjectsCtaAccessibility", "moreLinkedObjectsAssetType", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$b;", "guestActionsListener", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$a;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$b;)V", "other", "", "compareContentTo", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;)Z", "", "getViewType", "()I", "isTheSameAs", "Ljava/lang/String;", "d", "()Ljava/lang/String;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "e", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$a;", "c", "()Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$a;", "f", "g", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$b;", "a", "()Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$b;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c implements MADiffUtilAdapterItem {
        public static final int $stable = 8;

        @NotNull
        private final b guestActionsListener;

        @Nullable
        private final MAAssetType guestAvatar;

        @NotNull
        private final GuestActionSuggestion guestCustomAction;

        @NotNull
        private final String guestId;

        @NotNull
        private final TextWithAccessibility guestName;

        @NotNull
        private final String moreLinkableObjectsCtaAccessibility;

        @NotNull
        private final MAAssetType moreLinkedObjectsAssetType;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.ui.hub.party.adapter.a$c$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$a;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "actionMessage", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", CouchbaseResourceConstants.PRICING_MODAL_ICON, "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GuestActionSuggestion {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility actionMessage;

            @NotNull
            private final MAAssetType icon;

            public GuestActionSuggestion(@NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType) {
                Intrinsics.checkNotNullParameter(textWithAccessibility, "actionMessage");
                Intrinsics.checkNotNullParameter(mAAssetType, CouchbaseResourceConstants.PRICING_MODAL_ICON);
                this.actionMessage = textWithAccessibility;
                this.icon = mAAssetType;
            }

            @NotNull
            /* JADX INFO: renamed from: a, reason: from getter */
            public final TextWithAccessibility getActionMessage() {
                return this.actionMessage;
            }

            @NotNull
            /* JADX INFO: renamed from: b, reason: from getter */
            public final MAAssetType getIcon() {
                return this.icon;
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GuestActionSuggestion)) {
                    return false;
                }
                GuestActionSuggestion guestActionSuggestion = (GuestActionSuggestion) other;
                return Intrinsics.areEqual(this.actionMessage, guestActionSuggestion.actionMessage) && Intrinsics.areEqual(this.icon, guestActionSuggestion.icon);
            }

            public int hashCode() {
                return (this.actionMessage.hashCode() * 31) + this.icon.hashCode();
            }

            @NotNull
            public String toString() {
                return "GuestActionSuggestion(actionMessage=" + this.actionMessage + ", icon=" + this.icon + ")";
            }
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c$b;", "", "Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c;", "model", "", "o", "(Lcom/disney/wdpro/hawkeye/ui/hub/party/adapter/a$c;)V", "e", "", hy.c.GUEST_ID, "f", "(Ljava/lang/String;)V", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public interface b {
            void e(@NotNull c model);

            void f(@NotNull String guestId);

            void o(@NotNull c model);
        }

        public c(@NotNull String str, @Nullable MAAssetType mAAssetType, @NotNull TextWithAccessibility textWithAccessibility, @NotNull GuestActionSuggestion guestActionSuggestion, @NotNull String str2, @NotNull MAAssetType mAAssetType2, @NotNull b bVar) {
            Intrinsics.checkNotNullParameter(str, hy.c.GUEST_ID);
            Intrinsics.checkNotNullParameter(textWithAccessibility, "guestName");
            Intrinsics.checkNotNullParameter(guestActionSuggestion, "guestCustomAction");
            Intrinsics.checkNotNullParameter(str2, "moreLinkableObjectsCtaAccessibility");
            Intrinsics.checkNotNullParameter(mAAssetType2, "moreLinkedObjectsAssetType");
            Intrinsics.checkNotNullParameter(bVar, "guestActionsListener");
            this.guestId = str;
            this.guestAvatar = mAAssetType;
            this.guestName = textWithAccessibility;
            this.guestCustomAction = guestActionSuggestion;
            this.moreLinkableObjectsCtaAccessibility = str2;
            this.moreLinkedObjectsAssetType = mAAssetType2;
            this.guestActionsListener = bVar;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final b getGuestActionsListener() {
            return this.guestActionsListener;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final MAAssetType getGuestAvatar() {
            return this.guestAvatar;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final GuestActionSuggestion getGuestCustomAction() {
            return this.guestCustomAction;
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return true;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getGuestId() {
            return this.guestId;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final TextWithAccessibility getGuestName() {
            return this.guestName;
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getMoreLinkableObjectsCtaAccessibility() {
            return this.moreLinkableObjectsCtaAccessibility;
        }

        @NotNull
        /* JADX INFO: renamed from: g, reason: from getter */
        public final MAAssetType getMoreLinkedObjectsAssetType() {
            return this.moreLinkedObjectsAssetType;
        }

        public int getViewType() {
            return a.VIEW_TYPE;
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof c) && Intrinsics.areEqual(this.guestId, ((c) other).guestId);
        }
    }

    @Inject
    public a(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "renderersFactory");
        this.renderersFactory = mAAssetTypeRendererFactory;
    }

    @Override // com.disney.wdpro.commons.adapter.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull b holder, @NotNull c item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.f(item);
    }

    @Override // com.disney.wdpro.commons.adapter.c
    @NotNull
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public b onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new b(this, parent);
    }
}
