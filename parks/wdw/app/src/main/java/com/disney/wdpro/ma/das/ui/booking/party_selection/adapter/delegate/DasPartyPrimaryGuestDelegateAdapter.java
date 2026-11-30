package com.disney.wdpro.ma.das.ui.booking.party_selection.adapter.delegate;

import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.MAViewAccessibilityExtensions;
import com.disney.wdpro.ma.das.ui.R;
import com.disney.wdpro.ma.das.ui.booking.party_selection.adapter.view.DasPrimaryPartyGuestView;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.choose_party.adapter.viewtype.MAFocusableGuestViewType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAContainerConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAContainerConfigKt;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MACtaConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.ma.view_commons.state.MAToggledState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import y4.j;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00132\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0003\u0014\u0015\u0013B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u000b\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\n\u0010\r\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/delegate/DasPartyPrimaryGuestDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/delegate/DasPartyPrimaryGuestDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/delegate/DasPartyPrimaryGuestDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/accessibility/MAViewAccessibilityExtensions;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/delegate/DasPartyPrimaryGuestDelegateAdapter$ViewHolder;", "holder", "item", _UrlKt.FRAGMENT_ENCODE_SET, "onBindViewHolder", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/delegate/DasPartyPrimaryGuestDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/delegate/DasPartyPrimaryGuestDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Companion", "ViewHolder", "Model", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasPartyPrimaryGuestDelegateAdapter implements c<ViewHolder, Model>, MAViewAccessibilityExtensions {

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final int VIEW_TYPE = R.id.das_party_primary_guest_view_type;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/delegate/DasPartyPrimaryGuestDelegateAdapter$Companion;", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "()V", "VIEW_TYPE", _UrlKt.FRAGMENT_ENCODE_SET, "getVIEW_TYPE", "()I", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return DasPartyPrimaryGuestDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/delegate/DasPartyPrimaryGuestDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/delegate/DasPartyPrimaryGuestDelegateAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/delegate/DasPartyPrimaryGuestDelegateAdapter$Model;", "item", _UrlKt.FRAGMENT_ENCODE_SET, "bind", "(Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/delegate/DasPartyPrimaryGuestDelegateAdapter$Model;)V", "Landroid/view/ViewGroup;", "container", "Landroid/view/ViewGroup;", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/view/DasPrimaryPartyGuestView;", "primaryPartyGuest", "Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/view/DasPrimaryPartyGuestView;", "Landroid/widget/TextView;", "ctaText", "Landroid/widget/TextView;", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final ViewGroup container;

        @NotNull
        private final TextView ctaText;

        @NotNull
        private final DasPrimaryPartyGuestView primaryPartyGuest;
        final /* synthetic */ DasPartyPrimaryGuestDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull DasPartyPrimaryGuestDelegateAdapter dasPartyPrimaryGuestDelegateAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = dasPartyPrimaryGuestDelegateAdapter;
            View viewFindViewById = view.findViewById(R.id.dasPartyPrimaryGuestWithCtaContainer);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.container = (ViewGroup) viewFindViewById;
            Object objFindViewById = view.findViewById(R.id.dasPrimaryPartyGuest);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            DasPrimaryPartyGuestView dasPrimaryPartyGuestView = (DasPrimaryPartyGuestView) objFindViewById;
            this.primaryPartyGuest = dasPrimaryPartyGuestView;
            View viewFindViewById2 = view.findViewById(R.id.dasCtaText);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            this.ctaText = (TextView) viewFindViewById2;
            dasPrimaryPartyGuestView.configureMAAssetView(new MAAssetView.MAAssetViewConfig(dasPartyPrimaryGuestDelegateAdapter.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0$0(MACtaConfig mACtaConfig) {
            mACtaConfig.getPerformTask().invoke();
            return Unit.INSTANCE;
        }

        public final void bind(@NotNull Model item) {
            Intrinsics.checkNotNullParameter(item, "item");
            MAContainerConfigKt.applyContainerConfig(this.container, item.getContainerConfig());
            this.primaryPartyGuest.setCheckBoxToggledState(new MAToggledState.Disabled(true));
            this.primaryPartyGuest.setTitleText(item.getTitleConfig());
            this.primaryPartyGuest.setPartyMemberImage(item.getImageConfig());
            this.primaryPartyGuest.setPartyMemberText(item.getPartyMemberText());
            this.primaryPartyGuest.setPartyMemberMessage(item.getPartyMemberMessage());
            this.primaryPartyGuest.setAccessibilityMessage(item.getPrimaryGuestAccessibilityMessage());
            TextView textView = this.ctaText;
            final MACtaConfig ctaConfig = item.getCtaConfig();
            if (ctaConfig != null) {
                TextWithAccessibility ctaText = ctaConfig.getCtaText();
                textView.setText(ctaText != null ? ctaText.getText() : null);
                TextWithAccessibility ctaText2 = ctaConfig.getCtaText();
                textView.setContentDescription(ctaText2 != null ? ctaText2.getAccessibilityText() : null);
                CharSequence text = textView.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                if (text.length() > 0) {
                    textView.setTextAppearance(ctaConfig.getCtaTextStyle());
                }
                ViewExtensionsKt.setOnDebouncedClickListener$default(textView, 0, new Function0() { // from class: com.disney.wdpro.ma.das.ui.booking.party_selection.adapter.delegate.a
                    public final Object invoke() {
                        return DasPartyPrimaryGuestDelegateAdapter.ViewHolder.bind$lambda$0$0(ctaConfig);
                    }
                }, 1, (Object) null);
            } else {
                textView.setOnClickListener(null);
                textView.setClickable(false);
            }
            r0.n0(this.ctaText, new androidx.core.view.a() { // from class: com.disney.wdpro.ma.das.ui.booking.party_selection.adapter.delegate.DasPartyPrimaryGuestDelegateAdapter$ViewHolder$bind$2
                public void onInitializeAccessibilityNodeInfo(View host, j info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.q0(Button.class.getName());
                }
            });
        }
    }

    public DasPartyPrimaryGuestDelegateAdapter(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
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
        return new ViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.das_party_primary_guest_with_cta, false, 2, (Object) null));
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BW\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0001H\u0016J\u0010\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0001H\u0016J\b\u0010#\u001a\u00020$H\u0016J\t\u0010%\u001a\u00020\u0004HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0004HÆ\u0003Ja\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010.\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020$HÖ\u0001J\t\u00101\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/adapter/delegate/DasPartyPrimaryGuestDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/viewtype/MAFocusableGuestViewType;", "guestId", _UrlKt.FRAGMENT_ENCODE_SET, "imageConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "titleConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "partyMemberText", "partyMemberMessage", "ctaConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "containerConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig;", "primaryGuestAccessibilityMessage", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig;Ljava/lang/String;)V", "getGuestId", "()Ljava/lang/String;", "getImageConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "getTitleConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getPartyMemberText", "getPartyMemberMessage", "getCtaConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MACtaConfig;", "getContainerConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig;", "getPrimaryGuestAccessibilityMessage", "compareContentTo", _UrlKt.FRAGMENT_ENCODE_SET, "other", "isTheSameAs", "getViewType", _UrlKt.FRAGMENT_ENCODE_SET, "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem, MAFocusableGuestViewType {
        public static final int $stable = 8;

        @Nullable
        private final MAContainerConfig containerConfig;

        @Nullable
        private final MACtaConfig ctaConfig;

        @NotNull
        private final String guestId;

        @NotNull
        private final MAImageConfig imageConfig;

        @Nullable
        private final MATextStyleConfig partyMemberMessage;

        @NotNull
        private final MATextStyleConfig partyMemberText;

        @Nullable
        private final String primaryGuestAccessibilityMessage;

        @NotNull
        private final MATextStyleConfig titleConfig;

        public Model(@NotNull String str, @NotNull MAImageConfig mAImageConfig, @NotNull MATextStyleConfig mATextStyleConfig, @NotNull MATextStyleConfig mATextStyleConfig2, @Nullable MATextStyleConfig mATextStyleConfig3, @Nullable MACtaConfig mACtaConfig, @Nullable MAContainerConfig mAContainerConfig, @Nullable String str2) {
            Intrinsics.checkNotNullParameter(str, "guestId");
            Intrinsics.checkNotNullParameter(mAImageConfig, "imageConfig");
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "titleConfig");
            Intrinsics.checkNotNullParameter(mATextStyleConfig2, "partyMemberText");
            this.guestId = str;
            this.imageConfig = mAImageConfig;
            this.titleConfig = mATextStyleConfig;
            this.partyMemberText = mATextStyleConfig2;
            this.partyMemberMessage = mATextStyleConfig3;
            this.ctaConfig = mACtaConfig;
            this.containerConfig = mAContainerConfig;
            this.primaryGuestAccessibilityMessage = str2;
        }

        public static /* synthetic */ Model copy$default(Model model, String str, MAImageConfig mAImageConfig, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, MATextStyleConfig mATextStyleConfig3, MACtaConfig mACtaConfig, MAContainerConfig mAContainerConfig, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.guestId;
            }
            if ((i & 2) != 0) {
                mAImageConfig = model.imageConfig;
            }
            if ((i & 4) != 0) {
                mATextStyleConfig = model.titleConfig;
            }
            if ((i & 8) != 0) {
                mATextStyleConfig2 = model.partyMemberText;
            }
            if ((i & 16) != 0) {
                mATextStyleConfig3 = model.partyMemberMessage;
            }
            if ((i & 32) != 0) {
                mACtaConfig = model.ctaConfig;
            }
            if ((i & 64) != 0) {
                mAContainerConfig = model.containerConfig;
            }
            if ((i & 128) != 0) {
                str2 = model.primaryGuestAccessibilityMessage;
            }
            MAContainerConfig mAContainerConfig2 = mAContainerConfig;
            String str3 = str2;
            MATextStyleConfig mATextStyleConfig4 = mATextStyleConfig3;
            MACtaConfig mACtaConfig2 = mACtaConfig;
            return model.copy(str, mAImageConfig, mATextStyleConfig, mATextStyleConfig2, mATextStyleConfig4, mACtaConfig2, mAContainerConfig2, str3);
        }

        public boolean compareContentTo(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return Intrinsics.areEqual(this, other);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGuestId() {
            return this.guestId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final MAImageConfig getImageConfig() {
            return this.imageConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MATextStyleConfig getTitleConfig() {
            return this.titleConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MATextStyleConfig getPartyMemberText() {
            return this.partyMemberText;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MATextStyleConfig getPartyMemberMessage() {
            return this.partyMemberMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final MACtaConfig getCtaConfig() {
            return this.ctaConfig;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final MAContainerConfig getContainerConfig() {
            return this.containerConfig;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getPrimaryGuestAccessibilityMessage() {
            return this.primaryGuestAccessibilityMessage;
        }

        @NotNull
        public final Model copy(@NotNull String guestId, @NotNull MAImageConfig imageConfig, @NotNull MATextStyleConfig titleConfig, @NotNull MATextStyleConfig partyMemberText, @Nullable MATextStyleConfig partyMemberMessage, @Nullable MACtaConfig ctaConfig, @Nullable MAContainerConfig containerConfig, @Nullable String primaryGuestAccessibilityMessage) {
            Intrinsics.checkNotNullParameter(guestId, "guestId");
            Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
            Intrinsics.checkNotNullParameter(titleConfig, "titleConfig");
            Intrinsics.checkNotNullParameter(partyMemberText, "partyMemberText");
            return new Model(guestId, imageConfig, titleConfig, partyMemberText, partyMemberMessage, ctaConfig, containerConfig, primaryGuestAccessibilityMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.guestId, model.guestId) && Intrinsics.areEqual(this.imageConfig, model.imageConfig) && Intrinsics.areEqual(this.titleConfig, model.titleConfig) && Intrinsics.areEqual(this.partyMemberText, model.partyMemberText) && Intrinsics.areEqual(this.partyMemberMessage, model.partyMemberMessage) && Intrinsics.areEqual(this.ctaConfig, model.ctaConfig) && Intrinsics.areEqual(this.containerConfig, model.containerConfig) && Intrinsics.areEqual(this.primaryGuestAccessibilityMessage, model.primaryGuestAccessibilityMessage);
        }

        @Nullable
        public final MAContainerConfig getContainerConfig() {
            return this.containerConfig;
        }

        @Nullable
        public final MACtaConfig getCtaConfig() {
            return this.ctaConfig;
        }

        @NotNull
        public String getGuestId() {
            return this.guestId;
        }

        @NotNull
        public final MAImageConfig getImageConfig() {
            return this.imageConfig;
        }

        @Nullable
        public final MATextStyleConfig getPartyMemberMessage() {
            return this.partyMemberMessage;
        }

        @NotNull
        public final MATextStyleConfig getPartyMemberText() {
            return this.partyMemberText;
        }

        @Nullable
        public final String getPrimaryGuestAccessibilityMessage() {
            return this.primaryGuestAccessibilityMessage;
        }

        @NotNull
        public final MATextStyleConfig getTitleConfig() {
            return this.titleConfig;
        }

        public int getViewType() {
            return DasPartyPrimaryGuestDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = ((((((this.guestId.hashCode() * 31) + this.imageConfig.hashCode()) * 31) + this.titleConfig.hashCode()) * 31) + this.partyMemberText.hashCode()) * 31;
            MATextStyleConfig mATextStyleConfig = this.partyMemberMessage;
            int iHashCode2 = (iHashCode + (mATextStyleConfig == null ? 0 : mATextStyleConfig.hashCode())) * 31;
            MACtaConfig mACtaConfig = this.ctaConfig;
            int iHashCode3 = (iHashCode2 + (mACtaConfig == null ? 0 : mACtaConfig.hashCode())) * 31;
            MAContainerConfig mAContainerConfig = this.containerConfig;
            int iHashCode4 = (iHashCode3 + (mAContainerConfig == null ? 0 : mAContainerConfig.hashCode())) * 31;
            String str = this.primaryGuestAccessibilityMessage;
            return iHashCode4 + (str != null ? str.hashCode() : 0);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(getGuestId(), ((Model) other).getGuestId());
        }

        @NotNull
        public String toString() {
            return "Model(guestId=" + this.guestId + ", imageConfig=" + this.imageConfig + ", titleConfig=" + this.titleConfig + ", partyMemberText=" + this.partyMemberText + ", partyMemberMessage=" + this.partyMemberMessage + ", ctaConfig=" + this.ctaConfig + ", containerConfig=" + this.containerConfig + ", primaryGuestAccessibilityMessage=" + this.primaryGuestAccessibilityMessage + ")";
        }

        public /* synthetic */ Model(String str, MAImageConfig mAImageConfig, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, MATextStyleConfig mATextStyleConfig3, MACtaConfig mACtaConfig, MAContainerConfig mAContainerConfig, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, mAImageConfig, mATextStyleConfig, mATextStyleConfig2, (i & 16) != 0 ? null : mATextStyleConfig3, (i & 32) != 0 ? null : mACtaConfig, (i & 64) != 0 ? null : mAContainerConfig, (i & 128) != 0 ? null : str2);
        }
    }
}
