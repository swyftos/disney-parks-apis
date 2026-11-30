package com.disney.wdpro.ma.support.choose_party.adapter.delegates;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.accessibility.ViewAccessibilityExtensionsKt;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.choose_party.R;
import com.disney.wdpro.ma.support.choose_party.adapter.viewtype.MAFocusableGuestViewType;
import com.disney.wdpro.ma.support.choose_party.view.MAPartyMember;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAContainerConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAContainerConfigKt;
import com.disney.wdpro.ma.support.list_ui.adapter.config.MAImageConfig;
import com.disney.wdpro.ma.support.list_ui.adapter.custom_view.MACheckBox;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00152\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0005\u0016\u0017\u0018\u0019\u0015B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u000e\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$ViewHolder;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Listener;", "listener", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "rendererFactory", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Listener;Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$ViewHolder;", "holder", "item", OppStringUtils.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$ViewHolder;Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Model;)V", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Listener;", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "Companion", "Listener", "ViewHolder", "MAToggledState", "Model", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAPartyMemberDelegateAdapter implements com.disney.wdpro.commons.adapter.c<ViewHolder, Model> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_guest_selector_view_type;

    @Nullable
    private final Listener listener;

    @NotNull
    private final MAAssetTypeRendererFactory rendererFactory;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Companion;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "VIEW_TYPE", OppStringUtils.EMPTY_STRING, "getVIEW_TYPE", "()I", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MAPartyMemberDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Listener;", OppStringUtils.EMPTY_STRING, "onGuestSelected", OppStringUtils.EMPTY_STRING, "guestId", OppStringUtils.EMPTY_STRING, "isSelected", OppStringUtils.EMPTY_STRING, "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onGuestSelected(@NotNull String guestId, boolean isSelected);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$MAToggledState;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "Hidden", "Disabled", "Enabled", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$MAToggledState$Disabled;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$MAToggledState$Enabled;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$MAToggledState$Hidden;", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @Deprecated(message = "Replaced with MAToggleState in view_commons lib", replaceWith = @ReplaceWith(expression = "com.disney.wdpro.ma.view_commons.state.MAToggledState", imports = {}))
    public static abstract class MAToggledState {

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$MAToggledState$Disabled;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$MAToggledState;", "isSelected", OppStringUtils.EMPTY_STRING, "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", OppStringUtils.EMPTY_STRING, "hashCode", OppStringUtils.EMPTY_STRING, "toString", OppStringUtils.EMPTY_STRING, "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Disabled extends MAToggledState {
            private final boolean isSelected;

            public Disabled(boolean z) {
                super(null);
                this.isSelected = z;
            }

            public static /* synthetic */ Disabled copy$default(Disabled disabled, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = disabled.isSelected;
                }
                return disabled.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsSelected() {
                return this.isSelected;
            }

            @NotNull
            public final Disabled copy(boolean isSelected) {
                return new Disabled(isSelected);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Disabled) && this.isSelected == ((Disabled) other).isSelected;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isSelected);
            }

            public final boolean isSelected() {
                return this.isSelected;
            }

            @NotNull
            public String toString() {
                return "Disabled(isSelected=" + this.isSelected + ")";
            }
        }

        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$MAToggledState$Enabled;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$MAToggledState;", "isSelected", OppStringUtils.EMPTY_STRING, "<init>", "(Z)V", "()Z", "component1", "copy", "equals", "other", OppStringUtils.EMPTY_STRING, "hashCode", OppStringUtils.EMPTY_STRING, "toString", OppStringUtils.EMPTY_STRING, "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class Enabled extends MAToggledState {
            private final boolean isSelected;

            public Enabled(boolean z) {
                super(null);
                this.isSelected = z;
            }

            public static /* synthetic */ Enabled copy$default(Enabled enabled, boolean z, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = enabled.isSelected;
                }
                return enabled.copy(z);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final boolean getIsSelected() {
                return this.isSelected;
            }

            @NotNull
            public final Enabled copy(boolean isSelected) {
                return new Enabled(isSelected);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Enabled) && this.isSelected == ((Enabled) other).isSelected;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isSelected);
            }

            public final boolean isSelected() {
                return this.isSelected;
            }

            @NotNull
            public String toString() {
                return "Enabled(isSelected=" + this.isSelected + ")";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$MAToggledState$Hidden;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$MAToggledState;", "<init>", "()V", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Hidden extends MAToggledState {

            @NotNull
            public static final Hidden INSTANCE = new Hidden();

            private Hidden() {
                super(null);
            }
        }

        public /* synthetic */ MAToggledState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MAToggledState() {
        }
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter;Landroid/view/View;)V", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$MAToggledState;", "toggledState", OppStringUtils.EMPTY_STRING, "setupCheckbox", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$MAToggledState;)V", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "displayedTextConfig", "messageTextConfig", "setAccessibility", "(Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;)V", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Model;", "item", "bind", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Model;)V", "Landroid/view/ViewGroup;", "container", "Landroid/view/ViewGroup;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/custom_view/MACheckBox;", "checkbox", "Lcom/disney/wdpro/ma/support/list_ui/adapter/custom_view/MACheckBox;", "Lcom/disney/wdpro/ma/support/choose_party/view/MAPartyMember;", "partyMember", "Lcom/disney/wdpro/ma/support/choose_party/view/MAPartyMember;", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.g0 {

        @NotNull
        private final MACheckBox checkbox;

        @NotNull
        private final ViewGroup container;

        @NotNull
        private final MAPartyMember partyMember;
        final /* synthetic */ MAPartyMemberDelegateAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull MAPartyMemberDelegateAdapter mAPartyMemberDelegateAdapter, View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            this.this$0 = mAPartyMemberDelegateAdapter;
            View viewFindViewById = view.findViewById(R.id.ma_party_selection_member_item_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.container = (ViewGroup) viewFindViewById;
            MACheckBox mACheckBoxFindViewById = view.findViewById(R.id.ma_party_selection_member_selector);
            Intrinsics.checkNotNullExpressionValue(mACheckBoxFindViewById, "findViewById(...)");
            this.checkbox = mACheckBoxFindViewById;
            Object objFindViewById = view.findViewById(R.id.ma_party_member);
            Intrinsics.checkNotNullExpressionValue(objFindViewById, "findViewById(...)");
            MAPartyMember mAPartyMember = (MAPartyMember) objFindViewById;
            this.partyMember = mAPartyMember;
            mAPartyMember.configureMAAssetView(new MAAssetView.MAAssetViewConfig(mAPartyMemberDelegateAdapter.rendererFactory, (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit bind$lambda$0(ViewHolder viewHolder, Model model, MAPartyMemberDelegateAdapter mAPartyMemberDelegateAdapter) {
            boolean z = !viewHolder.checkbox.isChecked();
            if (model.getClearFocusOnGuestSelection()) {
                ((RecyclerView.g0) viewHolder).itemView.clearFocus();
            }
            Listener listener = mAPartyMemberDelegateAdapter.listener;
            if (listener != null) {
                listener.onGuestSelected(model.getGuestId(), z);
            }
            return Unit.INSTANCE;
        }

        private final void setAccessibility(MATextStyleConfig displayedTextConfig, MATextStyleConfig messageTextConfig) {
            String str;
            if (messageTextConfig != null) {
                str = "\n\n" + messageTextConfig.getTextWithAccessibility().getAccessibilityText();
            } else {
                str = OppStringUtils.EMPTY_STRING;
            }
            ((RecyclerView.g0) this).itemView.setContentDescription(displayedTextConfig.getTextWithAccessibility().getAccessibilityText() + str);
            if (AccessibilityManagerExtensionsKt.isScreenReaderOn(ViewAccessibilityExtensionsKt.getAccessibilityManager(this.container))) {
                this.container.setFocusableInTouchMode(true);
                this.container.setImportantForAccessibility(1);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        private final void setupCheckbox(MAToggledState toggledState) throws NoWhenBranchMatchedException {
            this.checkbox.setClickable(false);
            if (toggledState instanceof MAToggledState.Enabled) {
                this.checkbox.setChecked(((MAToggledState.Enabled) toggledState).isSelected());
                this.checkbox.setEnabled(true);
                this.checkbox.setVisibility(0);
            } else if (toggledState instanceof MAToggledState.Disabled) {
                this.checkbox.setChecked(((MAToggledState.Disabled) toggledState).isSelected());
                this.checkbox.setEnabled(false);
                this.checkbox.setVisibility(0);
            } else {
                if (!Intrinsics.areEqual(toggledState, MAToggledState.Hidden.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                this.checkbox.setVisibility(8);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final void bind(@NotNull final Model item) throws NoWhenBranchMatchedException {
            Intrinsics.checkNotNullParameter(item, "item");
            MAContainerConfigKt.applyContainerConfig(this.container, item.getContainerConfig());
            setupCheckbox(item.getCheckboxToggledState());
            this.partyMember.setImageConfig(item.getAvatarImageConfig());
            this.partyMember.setImageLeftMargin(((RecyclerView.g0) this).itemView.getResources().getDimensionPixelSize(R.dimen.margin_normal));
            this.partyMember.setDisplayedTextConfig(item.getDisplayedTextConfig());
            this.partyMember.setMessageTextConfig(item.getMessageTextConfig());
            if (item.getCheckboxToggledState() instanceof MAToggledState.Enabled) {
                View view = ((RecyclerView.g0) this).itemView;
                Intrinsics.checkNotNullExpressionValue(view, "itemView");
                final MAPartyMemberDelegateAdapter mAPartyMemberDelegateAdapter = this.this$0;
                ViewExtensionsKt.setOnDebouncedClickListener$default(view, 0, new Function0() { // from class: com.disney.wdpro.ma.support.choose_party.adapter.delegates.d
                    public final Object invoke() {
                        return MAPartyMemberDelegateAdapter.ViewHolder.bind$lambda$0(this.a, item, mAPartyMemberDelegateAdapter);
                    }
                }, 1, null);
            } else {
                ((RecyclerView.g0) this).itemView.setClickable(false);
            }
            setAccessibility(item.getDisplayedTextConfig(), item.getMessageTextConfig());
        }
    }

    public MAPartyMemberDelegateAdapter(@Nullable Listener listener, @NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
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
        return new ViewHolder(this, ViewExtensionsKt.inflate$default(parent, R.layout.ma_checkbox_party_member, false, 2, null));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public void onBindViewHolder(@NotNull ViewHolder holder, @NotNull Model item) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.bind(item);
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BI\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u001f\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0001H\u0016J\u0010\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u0001H\u0016J\b\u0010\"\u001a\u00020#H\u0016J\t\u0010$\u001a\u00020\u0004HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\nHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010)\u001a\u00020\rHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000fHÆ\u0003JS\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010,\u001a\u00020\r2\b\u0010 \u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020#HÖ\u0001J\t\u0010/\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$Model;", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/viewtype/MAFocusableGuestViewType;", "guestId", OppStringUtils.EMPTY_STRING, "checkboxToggledState", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$MAToggledState;", "avatarImageConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "displayedTextConfig", "Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "messageTextConfig", "clearFocusOnGuestSelection", OppStringUtils.EMPTY_STRING, "containerConfig", "Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$MAToggledState;Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;ZLcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig;)V", "getGuestId", "()Ljava/lang/String;", "getCheckboxToggledState", "()Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAPartyMemberDelegateAdapter$MAToggledState;", "getAvatarImageConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAImageConfig;", "getDisplayedTextConfig", "()Lcom/disney/wdpro/ma/view_commons/MATextStyleConfig;", "getMessageTextConfig", "getClearFocusOnGuestSelection", "()Z", "getContainerConfig", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/config/MAContainerConfig;", "compareContentTo", "other", "isTheSameAs", "getViewType", OppStringUtils.EMPTY_STRING, "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", OppStringUtils.EMPTY_STRING, "hashCode", "toString", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Model implements MADiffUtilAdapterItem, MAFocusableGuestViewType {

        @NotNull
        private final MAImageConfig avatarImageConfig;

        @NotNull
        private final MAToggledState checkboxToggledState;
        private final boolean clearFocusOnGuestSelection;

        @Nullable
        private final MAContainerConfig containerConfig;

        @NotNull
        private final MATextStyleConfig displayedTextConfig;

        @NotNull
        private final String guestId;

        @Nullable
        private final MATextStyleConfig messageTextConfig;

        public Model(@NotNull String str, @NotNull MAToggledState mAToggledState, @NotNull MAImageConfig mAImageConfig, @NotNull MATextStyleConfig mATextStyleConfig, @Nullable MATextStyleConfig mATextStyleConfig2, boolean z, @Nullable MAContainerConfig mAContainerConfig) {
            Intrinsics.checkNotNullParameter(str, "guestId");
            Intrinsics.checkNotNullParameter(mAToggledState, "checkboxToggledState");
            Intrinsics.checkNotNullParameter(mAImageConfig, "avatarImageConfig");
            Intrinsics.checkNotNullParameter(mATextStyleConfig, "displayedTextConfig");
            this.guestId = str;
            this.checkboxToggledState = mAToggledState;
            this.avatarImageConfig = mAImageConfig;
            this.displayedTextConfig = mATextStyleConfig;
            this.messageTextConfig = mATextStyleConfig2;
            this.clearFocusOnGuestSelection = z;
            this.containerConfig = mAContainerConfig;
        }

        public static /* synthetic */ Model copy$default(Model model, String str, MAToggledState mAToggledState, MAImageConfig mAImageConfig, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, boolean z, MAContainerConfig mAContainerConfig, int i, Object obj) {
            if ((i & 1) != 0) {
                str = model.guestId;
            }
            if ((i & 2) != 0) {
                mAToggledState = model.checkboxToggledState;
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
                z = model.clearFocusOnGuestSelection;
            }
            if ((i & 64) != 0) {
                mAContainerConfig = model.containerConfig;
            }
            boolean z2 = z;
            MAContainerConfig mAContainerConfig2 = mAContainerConfig;
            MATextStyleConfig mATextStyleConfig3 = mATextStyleConfig2;
            MAImageConfig mAImageConfig2 = mAImageConfig;
            return model.copy(str, mAToggledState, mAImageConfig2, mATextStyleConfig, mATextStyleConfig3, z2, mAContainerConfig2);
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
        public final MAToggledState getCheckboxToggledState() {
            return this.checkboxToggledState;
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
        public final Model copy(@NotNull String guestId, @NotNull MAToggledState checkboxToggledState, @NotNull MAImageConfig avatarImageConfig, @NotNull MATextStyleConfig displayedTextConfig, @Nullable MATextStyleConfig messageTextConfig, boolean clearFocusOnGuestSelection, @Nullable MAContainerConfig containerConfig) {
            Intrinsics.checkNotNullParameter(guestId, "guestId");
            Intrinsics.checkNotNullParameter(checkboxToggledState, "checkboxToggledState");
            Intrinsics.checkNotNullParameter(avatarImageConfig, "avatarImageConfig");
            Intrinsics.checkNotNullParameter(displayedTextConfig, "displayedTextConfig");
            return new Model(guestId, checkboxToggledState, avatarImageConfig, displayedTextConfig, messageTextConfig, clearFocusOnGuestSelection, containerConfig);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.guestId, model.guestId) && Intrinsics.areEqual(this.checkboxToggledState, model.checkboxToggledState) && Intrinsics.areEqual(this.avatarImageConfig, model.avatarImageConfig) && Intrinsics.areEqual(this.displayedTextConfig, model.displayedTextConfig) && Intrinsics.areEqual(this.messageTextConfig, model.messageTextConfig) && this.clearFocusOnGuestSelection == model.clearFocusOnGuestSelection && Intrinsics.areEqual(this.containerConfig, model.containerConfig);
        }

        @NotNull
        public final MAImageConfig getAvatarImageConfig() {
            return this.avatarImageConfig;
        }

        @NotNull
        public final MAToggledState getCheckboxToggledState() {
            return this.checkboxToggledState;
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
            return MAPartyMemberDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            int iHashCode = ((((((this.guestId.hashCode() * 31) + this.checkboxToggledState.hashCode()) * 31) + this.avatarImageConfig.hashCode()) * 31) + this.displayedTextConfig.hashCode()) * 31;
            MATextStyleConfig mATextStyleConfig = this.messageTextConfig;
            int iHashCode2 = (((iHashCode + (mATextStyleConfig == null ? 0 : mATextStyleConfig.hashCode())) * 31) + Boolean.hashCode(this.clearFocusOnGuestSelection)) * 31;
            MAContainerConfig mAContainerConfig = this.containerConfig;
            return iHashCode2 + (mAContainerConfig != null ? mAContainerConfig.hashCode() : 0);
        }

        public boolean isTheSameAs(@NotNull MADiffUtilAdapterItem other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return (other instanceof Model) && Intrinsics.areEqual(getGuestId(), ((Model) other).getGuestId());
        }

        @NotNull
        public String toString() {
            return "Model(guestId=" + this.guestId + ", checkboxToggledState=" + this.checkboxToggledState + ", avatarImageConfig=" + this.avatarImageConfig + ", displayedTextConfig=" + this.displayedTextConfig + ", messageTextConfig=" + this.messageTextConfig + ", clearFocusOnGuestSelection=" + this.clearFocusOnGuestSelection + ", containerConfig=" + this.containerConfig + ")";
        }

        public /* synthetic */ Model(String str, MAToggledState mAToggledState, MAImageConfig mAImageConfig, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, boolean z, MAContainerConfig mAContainerConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, mAToggledState, mAImageConfig, mATextStyleConfig, (i & 16) != 0 ? null : mATextStyleConfig2, (i & 32) != 0 ? false : z, (i & 64) != 0 ? null : mAContainerConfig);
        }
    }
}
