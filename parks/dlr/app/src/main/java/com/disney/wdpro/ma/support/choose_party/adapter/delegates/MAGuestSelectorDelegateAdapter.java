package com.disney.wdpro.ma.support.choose_party.adapter.delegates;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.ma.accessibility.AccessibilityManagerExtensionsKt;
import com.disney.wdpro.ma.accessibility.ViewAccessibilityExtensionsKt;
import com.disney.wdpro.ma.support.choose_party.R;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.extensions.CheckboxExtensionsKt;
import com.disney.wdpro.ma.support.core.extensions.ViewExtensionsKt;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.MAImageLoader;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00152\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0016\u0017\u0018\u0015B\u0019\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectorDelegateAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectorDelegateAdapter$MAGuestSelectorViewHolder;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectorDelegateAdapter$MAGuestSelectorViewType;", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectorDelegateAdapter$Listener;", "listener", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "imageLoader", "<init>", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectorDelegateAdapter$Listener;Lcom/disney/wdpro/ma/support/images/MAImageLoader;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectorDelegateAdapter$MAGuestSelectorViewHolder;", "holder", "item", OppStringUtils.EMPTY_STRING, "onBindViewHolder", "(Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectorDelegateAdapter$MAGuestSelectorViewHolder;Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectorDelegateAdapter$MAGuestSelectorViewType;)V", "Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectorDelegateAdapter$Listener;", "Lcom/disney/wdpro/ma/support/images/MAImageLoader;", "Companion", "Listener", "MAGuestSelectorViewHolder", "MAGuestSelectorViewType", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAGuestSelectorDelegateAdapter implements com.disney.wdpro.commons.adapter.c<MAGuestSelectorViewHolder, MAGuestSelectorViewType> {
    private static final float CHECK_BOX_SIZE_DP = 20.0f;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int VIEW_TYPE = R.id.ma_guest_selector_view_type;

    @NotNull
    private final MAImageLoader imageLoader;

    @Nullable
    private final Listener listener;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectorDelegateAdapter$Companion;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "VIEW_TYPE", OppStringUtils.EMPTY_STRING, "getVIEW_TYPE", "()I", "CHECK_BOX_SIZE_DP", OppStringUtils.EMPTY_STRING, "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getVIEW_TYPE() {
            return MAGuestSelectorDelegateAdapter.VIEW_TYPE;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectorDelegateAdapter$Listener;", OppStringUtils.EMPTY_STRING, "onGuestSelected", OppStringUtils.EMPTY_STRING, "guestId", OppStringUtils.EMPTY_STRING, "isSelected", OppStringUtils.EMPTY_STRING, "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        void onGuestSelected(@NotNull String guestId, boolean isSelected);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectorDelegateAdapter$MAGuestSelectorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Landroid/view/ViewGroup;", "choosePartyContainer", "Landroid/view/ViewGroup;", "getChoosePartyContainer", "()Landroid/view/ViewGroup;", "Landroid/widget/CheckBox;", "cbPartyMemberSelector", "Landroid/widget/CheckBox;", "getCbPartyMemberSelector", "()Landroid/widget/CheckBox;", "Landroid/widget/ImageView;", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "Landroid/widget/TextView;", "tvName", "Landroid/widget/TextView;", "getTvName", "()Landroid/widget/TextView;", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MAGuestSelectorViewHolder extends RecyclerView.g0 {

        @NotNull
        private final CheckBox cbPartyMemberSelector;

        @NotNull
        private final ViewGroup choosePartyContainer;

        @NotNull
        private final ImageView ivAvatar;

        @NotNull
        private final TextView tvName;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MAGuestSelectorViewHolder(@NotNull View view) {
            super(view);
            Intrinsics.checkNotNullParameter(view, "itemView");
            View viewFindViewById = view.findViewById(R.id.ma_choose_party_member_item_container);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            this.choosePartyContainer = (ViewGroup) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.ma_choose_party_member_checkbox);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            CheckBox checkBox = (CheckBox) viewFindViewById2;
            this.cbPartyMemberSelector = checkBox;
            View viewFindViewById3 = view.findViewById(R.id.ma_choose_party_member_circle_avatar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            ImageView imageView = (ImageView) viewFindViewById3;
            this.ivAvatar = imageView;
            View viewFindViewById4 = view.findViewById(R.id.ma_choose_party_member_name);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
            this.tvName = (TextView) viewFindViewById4;
            ViewExtensionsKt.setAdditionalPadding$default(view, 0, 0, 0, view.getResources().getDimensionPixelSize(R.dimen.ma_12dp), 7, null);
            CheckboxExtensionsKt.applyDisneyStyle(checkBox, MAGuestSelectorDelegateAdapter.CHECK_BOX_SIZE_DP);
            int dimensionPixelSize = imageView.getResources().getDimensionPixelSize(R.dimen.ma_choose_party_avatar_size);
            imageView.getLayoutParams().height = dimensionPixelSize;
            imageView.getLayoutParams().width = dimensionPixelSize;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = view.getResources().getDimensionPixelSize(R.dimen.margin_normal);
            imageView.setLayoutParams(marginLayoutParams);
            imageView.setVisibility(0);
        }

        @NotNull
        public final CheckBox getCbPartyMemberSelector() {
            return this.cbPartyMemberSelector;
        }

        @NotNull
        public final ViewGroup getChoosePartyContainer() {
            return this.choosePartyContainer;
        }

        @NotNull
        public final ImageView getIvAvatar() {
            return this.ivAvatar;
        }

        @NotNull
        public final TextView getTvName() {
            return this.tvName;
        }
    }

    public MAGuestSelectorDelegateAdapter(@Nullable Listener listener, @NotNull MAImageLoader mAImageLoader) {
        Intrinsics.checkNotNullParameter(mAImageLoader, "imageLoader");
        this.listener = listener;
        this.imageLoader = mAImageLoader;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onBindViewHolder$lambda$0$0(MAGuestSelectorViewHolder mAGuestSelectorViewHolder, MAGuestSelectorViewType mAGuestSelectorViewType, MAGuestSelectorDelegateAdapter mAGuestSelectorDelegateAdapter) {
        boolean z = !mAGuestSelectorViewHolder.getCbPartyMemberSelector().isChecked();
        if (mAGuestSelectorViewType.getClearFocusOnGuestSelection()) {
            ((RecyclerView.g0) mAGuestSelectorViewHolder).itemView.clearFocus();
        }
        Listener listener = mAGuestSelectorDelegateAdapter.listener;
        if (listener != null) {
            listener.onGuestSelected(mAGuestSelectorViewType.getGuestId(), z);
        }
        return Unit.INSTANCE;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    @NotNull
    public MAGuestSelectorViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MAGuestSelectorViewHolder(ViewExtensionsKt.inflate$default(parent, R.layout.ma_choose_party_member, false, 2, null));
    }

    public void onBindViewHolder(@NotNull final MAGuestSelectorViewHolder holder, @NotNull final MAGuestSelectorViewType item) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.getCbPartyMemberSelector().setChecked(item.isSelected());
        MAImageLoader.load$default(this.imageLoader, item.getAvatar(), holder.getIvAvatar(), (MAImageCropStrategy) null, 4, (Object) null);
        holder.getTvName().setText(item.getDisplayedText().getText());
        holder.getCbPartyMemberSelector().setClickable(false);
        View view = ((RecyclerView.g0) holder).itemView;
        Intrinsics.checkNotNullExpressionValue(view, "itemView");
        ViewExtensionsKt.setOnDebouncedClickListener$default(view, 0, new Function0() { // from class: com.disney.wdpro.ma.support.choose_party.adapter.delegates.c
            public final Object invoke() {
                return MAGuestSelectorDelegateAdapter.onBindViewHolder$lambda$0$0(holder, item, this);
            }
        }, 1, null);
        ((RecyclerView.g0) holder).itemView.setContentDescription(item.getDisplayedText().getAccessibilityText());
        if (AccessibilityManagerExtensionsKt.isScreenReaderOn(ViewAccessibilityExtensionsKt.getAccessibilityManager(holder.getChoosePartyContainer()))) {
            holder.getChoosePartyContainer().setFocusableInTouchMode(true);
            holder.getChoosePartyContainer().setImportantForAccessibility(1);
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0013JB\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u0010\u0010\u001c\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u000fJ\u001a\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b\u0005\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u0017R\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b(\u0010\u0013¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectorDelegateAdapter$MAGuestSelectorViewType;", "Lcom/disney/wdpro/commons/adapter/g;", OppStringUtils.EMPTY_STRING, "guestId", OppStringUtils.EMPTY_STRING, "isSelected", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "avatar", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "displayedText", "clearFocusOnGuestSelection", "<init>", "(Ljava/lang/String;ZLcom/disney/wdpro/ma/support/images/MAImageAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Z)V", OppStringUtils.EMPTY_STRING, "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "component4", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component5", "copy", "(Ljava/lang/String;ZLcom/disney/wdpro/ma/support/images/MAImageAssetType;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Z)Lcom/disney/wdpro/ma/support/choose_party/adapter/delegates/MAGuestSelectorDelegateAdapter$MAGuestSelectorViewType;", "toString", "hashCode", OppStringUtils.EMPTY_STRING, "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGuestId", "Z", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "getAvatar", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getDisplayedText", "getClearFocusOnGuestSelection", "ma-choose-party_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MAGuestSelectorViewType implements g {

        @NotNull
        private final MAImageAssetType avatar;
        private final boolean clearFocusOnGuestSelection;

        @NotNull
        private final TextWithAccessibility displayedText;

        @NotNull
        private final String guestId;
        private final boolean isSelected;

        public MAGuestSelectorViewType(@NotNull String str, boolean z, @NotNull MAImageAssetType mAImageAssetType, @NotNull TextWithAccessibility textWithAccessibility, boolean z2) {
            Intrinsics.checkNotNullParameter(str, "guestId");
            Intrinsics.checkNotNullParameter(mAImageAssetType, "avatar");
            Intrinsics.checkNotNullParameter(textWithAccessibility, "displayedText");
            this.guestId = str;
            this.isSelected = z;
            this.avatar = mAImageAssetType;
            this.displayedText = textWithAccessibility;
            this.clearFocusOnGuestSelection = z2;
        }

        public static /* synthetic */ MAGuestSelectorViewType copy$default(MAGuestSelectorViewType mAGuestSelectorViewType, String str, boolean z, MAImageAssetType mAImageAssetType, TextWithAccessibility textWithAccessibility, boolean z2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mAGuestSelectorViewType.guestId;
            }
            if ((i & 2) != 0) {
                z = mAGuestSelectorViewType.isSelected;
            }
            if ((i & 4) != 0) {
                mAImageAssetType = mAGuestSelectorViewType.avatar;
            }
            if ((i & 8) != 0) {
                textWithAccessibility = mAGuestSelectorViewType.displayedText;
            }
            if ((i & 16) != 0) {
                z2 = mAGuestSelectorViewType.clearFocusOnGuestSelection;
            }
            boolean z3 = z2;
            MAImageAssetType mAImageAssetType2 = mAImageAssetType;
            return mAGuestSelectorViewType.copy(str, z, mAImageAssetType2, textWithAccessibility, z3);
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
        public final MAImageAssetType getAvatar() {
            return this.avatar;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final TextWithAccessibility getDisplayedText() {
            return this.displayedText;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final boolean getClearFocusOnGuestSelection() {
            return this.clearFocusOnGuestSelection;
        }

        @NotNull
        public final MAGuestSelectorViewType copy(@NotNull String guestId, boolean isSelected, @NotNull MAImageAssetType avatar, @NotNull TextWithAccessibility displayedText, boolean clearFocusOnGuestSelection) {
            Intrinsics.checkNotNullParameter(guestId, "guestId");
            Intrinsics.checkNotNullParameter(avatar, "avatar");
            Intrinsics.checkNotNullParameter(displayedText, "displayedText");
            return new MAGuestSelectorViewType(guestId, isSelected, avatar, displayedText, clearFocusOnGuestSelection);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MAGuestSelectorViewType)) {
                return false;
            }
            MAGuestSelectorViewType mAGuestSelectorViewType = (MAGuestSelectorViewType) other;
            return Intrinsics.areEqual(this.guestId, mAGuestSelectorViewType.guestId) && this.isSelected == mAGuestSelectorViewType.isSelected && Intrinsics.areEqual(this.avatar, mAGuestSelectorViewType.avatar) && Intrinsics.areEqual(this.displayedText, mAGuestSelectorViewType.displayedText) && this.clearFocusOnGuestSelection == mAGuestSelectorViewType.clearFocusOnGuestSelection;
        }

        @NotNull
        public final MAImageAssetType getAvatar() {
            return this.avatar;
        }

        public final boolean getClearFocusOnGuestSelection() {
            return this.clearFocusOnGuestSelection;
        }

        @NotNull
        public final TextWithAccessibility getDisplayedText() {
            return this.displayedText;
        }

        @NotNull
        public final String getGuestId() {
            return this.guestId;
        }

        public int getViewType() {
            return MAGuestSelectorDelegateAdapter.INSTANCE.getVIEW_TYPE();
        }

        public int hashCode() {
            return (((((((this.guestId.hashCode() * 31) + Boolean.hashCode(this.isSelected)) * 31) + this.avatar.hashCode()) * 31) + this.displayedText.hashCode()) * 31) + Boolean.hashCode(this.clearFocusOnGuestSelection);
        }

        public final boolean isSelected() {
            return this.isSelected;
        }

        @NotNull
        public String toString() {
            return "MAGuestSelectorViewType(guestId=" + this.guestId + ", isSelected=" + this.isSelected + ", avatar=" + this.avatar + ", displayedText=" + this.displayedText + ", clearFocusOnGuestSelection=" + this.clearFocusOnGuestSelection + ")";
        }

        public /* synthetic */ MAGuestSelectorViewType(String str, boolean z, MAImageAssetType mAImageAssetType, TextWithAccessibility textWithAccessibility, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, z, mAImageAssetType, textWithAccessibility, (i & 16) != 0 ? false : z2);
        }
    }
}
