package com.disney.wdpro.ma.support.choose_party.adapter.delegates;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.accessibility.ViewAccessibilityExtensionsKt;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.choose_party.R;
import com.disney.wdpro.ma.support.choose_party.adapter.viewtype.MAFocusableGuestViewType;
import com.disney.wdpro.ma.support.core.extensions.CheckboxExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAContainerConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAContainerConfigKt;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfigKt;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MATextStyleConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MATextStyleConfigKt;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Deprecated(message = "Replaced with MAPartyMemberDelegateAdapter", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.support.choose_party.adapter.delegates.MAPartyMemberDelegateAdapter", imports = {}))
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00152\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0016\u0017\u0018\u0015B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$Listener;", "listener", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$Listener;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$ViewHolder;", "holder", "item", OppStringUtils.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$Listener;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Companion", "Listener", "ViewHolder", "Model", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAGuestSelectWithOptionalMsgDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {
    private static final float CHECK_BOX_SIZE_DP = 20.0f;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_guest_selector_view_type;

    @Nullable
    private final Listener listener;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$Companion;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "VIEW_TYPE", OppStringUtils.EMPTY_STRING, "getVIEW_TYPE", "()I", "CHECK_BOX_SIZE_DP", OppStringUtils.EMPTY_STRING, "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MAGuestSelectWithOptionalMsgDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$Listener;", OppStringUtils.EMPTY_STRING, "onGuestSelected", OppStringUtils.EMPTY_STRING, "guestId", OppStringUtils.EMPTY_STRING, "isSelected", OppStringUtils.EMPTY_STRING, "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onGuestSelected(@NotNull String guestId, boolean isSelected);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter;Landroid/view/View;)V", OppStringUtils.EMPTY_STRING, "setAvatarLeftMargin", "()V", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$Model;", "item", "bind", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$Model;)V", "Landroid/view/ViewGroup;", "container", "Landroid/view/ViewGroup;", "Landroid/widget/CheckBox;", "partyMemberCheckbox", "Landroid/widget/CheckBox;", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "avatarAssetView", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "Landroid/widget/TextView;", "displayedTextView", "Landroid/widget/TextView;", "messageTextView", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final MAAssetView avatarAssetView;

        @NotNull
        private final ViewGroup container;

        @NotNull
        private final TextView displayedTextView;

        @NotNull
        private final TextView messageTextView;

        @NotNull
        private final CheckBox partyMemberCheckbox;
        final /* synthetic */ MAGuestSelectWithOptionalMsgDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MAGuestSelectWithOptionalMsgDelegateAdapter mAGuestSelectWithOptionalMsgDelegateAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = mAGuestSelectWithOptionalMsgDelegateAdapter;
            View viewFindViewById = view.findViewById(R.id.ma_party_selection_member_item_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.container = (ViewGroup) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.ma_party_selection_member_checkbox);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            CheckBox checkBox = (CheckBox) viewFindViewById2;
            this.partyMemberCheckbox = checkBox;
            MAAssetView mAAssetViewFindViewById = view.findViewById(R.id.ma_party_selection_avatar);
            Intrinsics.checkNotNullExpressionValue(mAAssetViewFindViewById, "findViewById(...)");
            MAAssetView mAAssetView = mAAssetViewFindViewById;
            this.avatarAssetView = mAAssetView;
            View viewFindViewById3 = view.findViewById(R.id.ma_party_member_displayed_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.displayedTextView = (TextView) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(R.id.ma_party_member_message_text);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.messageTextView = (TextView) viewFindViewById4;
            mAAssetView.configure(new MAAssetView.MAAssetViewConfig(mAGuestSelectWithOptionalMsgDelegateAdapter.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
            CheckboxExtensionsKt.applyDisneyStyle(checkBox, MAGuestSelectWithOptionalMsgDelegateAdapter.CHECK_BOX_SIZE_DP);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(ViewHolder viewHolder, Model model, MAGuestSelectWithOptionalMsgDelegateAdapter mAGuestSelectWithOptionalMsgDelegateAdapter) {
            boolean z = !viewHolder.partyMemberCheckbox.isChecked();
            if (model.getClearFocusOnGuestSelection()) {
                ((RecyclerView.g0) viewHolder).itemView.clearFocus();
            }
            Listener listener = mAGuestSelectWithOptionalMsgDelegateAdapter.listener;
            if (listener != null) {
                listener.onGuestSelected(model.getGuestId(), z);
            }
            return Unit.INSTANCE;
        }

        private final void setAvatarLeftMargin() {
            ViewGroup.LayoutParams layoutParams = this.avatarAssetView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = ((RecyclerView.g0) this).itemView.getResources().getDimensionPixelSize(R.dimen.margin_normal);
            this.avatarAssetView.setLayoutParams(marginLayoutParams);
        }

        public final void bind(@NotNull final Model item) {
            String str;
            Intrinsics.checkNotNullParameter(item, "item");
            MAContainerConfigKt.applyContainerConfig(this.container, item.getContainerConfig());
            this.partyMemberCheckbox.setChecked(item.isSelected());
            MAImageConfigKt.applyImageConfig(this.avatarAssetView, item.getAvatarImageConfig());
            setAvatarLeftMargin();
            MATextStyleConfigKt.applyTextConfig(this.displayedTextView, item.getDisplayedTextConfig());
            if (item.getMessageTextConfig() != null) {
                this.messageTextView.setVisibility(0);
                MATextStyleConfigKt.applyTextConfig(this.messageTextView, item.getMessageTextConfig());
            } else {
                this.messageTextView.setVisibility(8);
            }
            this.partyMemberCheckbox.setClickable(false);
            View view = ((RecyclerView.g0) this).itemView;
            Intrinsics.checkNotNullExpressionValue(view, "itemView");
            final MAGuestSelectWithOptionalMsgDelegateAdapter mAGuestSelectWithOptionalMsgDelegateAdapter = this.this$0;
            ViewExtensionsKt.setOnDebouncedClickListener$default(view, 0, new Function0() { // from class: com.disney.wdpro.ma.support.choose_party.adapter.delegates.b
                public final Object invoke() {
                    return MAGuestSelectWithOptionalMsgDelegateAdapter.ViewHolder.bind$lambda$0(this.a, item, mAGuestSelectWithOptionalMsgDelegateAdapter);
                }
            }, 1, null);
            if (item.getMessageTextConfig() != null) {
                str = "\n\n" + item.getMessageTextConfig().getTextMessage().getAccessibilityText();
            } else {
                str = OppStringUtils.EMPTY_STRING;
            }
            ((RecyclerView.g0) this).itemView.setContentDescription(item.getDisplayedTextConfig().getTextMessage().getAccessibilityText() + str);
            if (AccessibilityManagerExtensionsKt.isScreenReaderOn(ViewAccessibilityExtensionsKt.getAccessibilityManager(this.container))) {
                this.container.setFocusableInTouchMode(true);
                this.container.setImportantForAccessibility(1);
            }
        }
    }

    public MAGuestSelectWithOptionalMsgDelegateAdapter(@Nullable Listener listener, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "rendererFactory");
        this.listener = listener;
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new ViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.ma_checkbox_party_member_legacy, false, 2, null));
    }

    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BI\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0001H\u0016J\u0010\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0001H\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\bHÆ\u0003J\t\u0010$\u001a\u00020\nHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u000eHÆ\u0003JS\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\u0013\u0010)\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020 HÖ\u0001J\t\u0010,\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006-"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectWithOptionalMsgDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/viewtype/MAFocusableGuestViewType;", "guestId", OppStringUtils.EMPTY_STRING, "isSelected", OppStringUtils.EMPTY_STRING, "avatarImageConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "displayedTextConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;", "messageTextConfig", "clearFocusOnGuestSelection", "containerConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig;", "<init>", "(Ljava/lang/String;ZLcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;ZLcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig;)V", "getGuestId", "()Ljava/lang/String;", "()Z", "getAvatarImageConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "getDisplayedTextConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MATextStyleConfig;", "getMessageTextConfig", "getClearFocusOnGuestSelection", "getContainerConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig;", "compareContentTo", "other", "isTheSameAs", "getViewType", OppStringUtils.EMPTY_STRING, "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", OppStringUtils.EMPTY_STRING, "hashCode", "toString", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem, MAFocusableGuestViewType {

        @NotNull
        private final MAImageConfig avatarImageConfig;
        private final boolean clearFocusOnGuestSelection;

        @Nullable
        private final MAContainerConfig containerConfig;

        @NotNull
        private final MATextStyleConfig displayedTextConfig;

        @NotNull
        private final String guestId;
        private final boolean isSelected;

        @Nullable
        private final MATextStyleConfig messageTextConfig;

        public Model(@NotNull String str, boolean z, @NotNull MAImageConfig mAImageConfig, @NotNull MATextStyleConfig mATextStyleConfig, @Nullable MATextStyleConfig mATextStyleConfig2, boolean z2, @Nullable MAContainerConfig mAContainerConfig) {
            Intrinsics.checkNotNullParameter(str, "guestId");
            Intrinsics.checkNotNullParameter(mAImageConfig, "avatarImageConfig");
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "displayedTextConfig");
            this.guestId = str;
            this.isSelected = z;
            this.avatarImageConfig = mAImageConfig;
            this.displayedTextConfig = mATextStyleConfig;
            this.messageTextConfig = mATextStyleConfig2;
            this.clearFocusOnGuestSelection = z2;
            this.containerConfig = mAContainerConfig;
        }

        public static /* synthetic */ Model copy$default(Model model, String str, boolean z, MAImageConfig mAImageConfig, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, boolean z2, MAContainerConfig mAContainerConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.guestId;
            }
            if ((i & 2) != 0) {
                z = model.isSelected;
            }
            if ((i & 4) != 0) {
                mAImageConfig = model.avatarImageConfig;
            }
            if ((i & 8) != 0) {
                mATextStyleConfig = model.displayedTextConfig;
            }
            if ((i & 16) != 0) {
                mATextStyleConfig2 = model.messageTextConfig;
            }
            if ((i & 32) != 0) {
                z2 = model.clearFocusOnGuestSelection;
            }
            if ((i & 64) != 0) {
                mAContainerConfig = model.containerConfig;
            }
            boolean z3 = z2;
            MAContainerConfig mAContainerConfig2 = mAContainerConfig;
            MATextStyleConfig mATextStyleConfig3 = mATextStyleConfig2;
            MAImageConfig mAImageConfig2 = mAImageConfig;
            return model.copy(str, z, mAImageConfig2, mATextStyleConfig, mATextStyleConfig3, z3, mAContainerConfig2);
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

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getIsSelected() {
            return this.isSelected;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MAImageConfig getAvatarImageConfig() {
            return this.avatarImageConfig;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final MATextStyleConfig getDisplayedTextConfig() {
            return this.displayedTextConfig;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final MATextStyleConfig getMessageTextConfig() {
            return this.messageTextConfig;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getClearFocusOnGuestSelection() {
            return this.clearFocusOnGuestSelection;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final MAContainerConfig getContainerConfig() {
            return this.containerConfig;
        }

        @NotNull
        public final Model copy(@NotNull String guestId, boolean isSelected, @NotNull MAImageConfig avatarImageConfig, @NotNull MATextStyleConfig displayedTextConfig, @Nullable MATextStyleConfig messageTextConfig, boolean clearFocusOnGuestSelection, @Nullable MAContainerConfig containerConfig) {
            Intrinsics.checkNotNullParameter(guestId, "guestId");
            Intrinsics.checkNotNullParameter(avatarImageConfig, "avatarImageConfig");
            Intrinsics.checkNotNullParameter(displayedTextConfig, "displayedTextConfig");
            return new Model(guestId, isSelected, avatarImageConfig, displayedTextConfig, messageTextConfig, clearFocusOnGuestSelection, containerConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.guestId, model.guestId) && this.isSelected == model.isSelected && Intrinsics.areEqual(this.avatarImageConfig, model.avatarImageConfig) && Intrinsics.areEqual(this.displayedTextConfig, model.displayedTextConfig) && Intrinsics.areEqual(this.messageTextConfig, model.messageTextConfig) && this.clearFocusOnGuestSelection == model.clearFocusOnGuestSelection && Intrinsics.areEqual(this.containerConfig, model.containerConfig);
        }

        @NotNull
        public final MAImageConfig getAvatarImageConfig() {
            return this.avatarImageConfig;
        }

        public final boolean getClearFocusOnGuestSelection() {
            return this.clearFocusOnGuestSelection;
        }

        @Nullable
        public final MAContainerConfig getContainerConfig() {
            return this.containerConfig;
        }

        @NotNull
        public final MATextStyleConfig getDisplayedTextConfig() {
            return this.displayedTextConfig;
        }

        @Override // com.disney.wdpro.ma.support.choose_party.adapter.viewtype.MAFocusableGuestViewType
        @NotNull
        public String getGuestId() {
            return this.guestId;
        }

        @Nullable
        public final MATextStyleConfig getMessageTextConfig() {
            return this.messageTextConfig;
        }

        public int getViewType() {
            return MAGuestSelectWithOptionalMsgDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = ((((((this.guestId.hashCode() * 31) + Boolean.hashCode(this.isSelected)) * 31) + this.avatarImageConfig.hashCode()) * 31) + this.displayedTextConfig.hashCode()) * 31;
            MATextStyleConfig mATextStyleConfig = this.messageTextConfig;
            int iHashCode2 = (((iHashCode + (mATextStyleConfig == null ? 0 : mATextStyleConfig.hashCode())) * 31) + Boolean.hashCode(this.clearFocusOnGuestSelection)) * 31;
            MAContainerConfig mAContainerConfig = this.containerConfig;
            return iHashCode2 + (mAContainerConfig != null ? mAContainerConfig.hashCode() : 0);
        }

        public final boolean isSelected() {
            return this.isSelected;
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(getGuestId(), ((Model) other).getGuestId());
        }

        @NotNull
        public String toString() {
            return "Model(guestId=" + this.guestId + ", isSelected=" + this.isSelected + ", avatarImageConfig=" + this.avatarImageConfig + ", displayedTextConfig=" + this.displayedTextConfig + ", messageTextConfig=" + this.messageTextConfig + ", clearFocusOnGuestSelection=" + this.clearFocusOnGuestSelection + ", containerConfig=" + this.containerConfig + ")";
        }

        public /* synthetic */ Model(String str, boolean z, MAImageConfig mAImageConfig, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, boolean z2, MAContainerConfig mAContainerConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, mAImageConfig, mATextStyleConfig, (i & 16) != 0 ? null : mATextStyleConfig2, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? null : mAContainerConfig);
        }
    }
}
