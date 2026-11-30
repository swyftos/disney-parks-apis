package com.disney.wdpro.recommender.ui.create_party;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dinecheckin.ext.TextViewExtKt;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.RecommenderAccessibilityUtils;
import com.disney.wdpro.recommender.core.utils.StringUtils;
import com.disney.wdpro.recommender.databinding.CommonGuestSelectItemBinding;
import com.disney.wdpro.recommender.services.model.GuestName;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.services.model.IneligibleGuest;
import com.disney.wdpro.recommender.services.model.ProfileType;
import com.disney.wdpro.recommender.services.model.V3LinkedGuest;
import com.disney.wdpro.recommender.ui.create_party.SelectLinkedGuestAdapter;
import com.disney.wdpro.recommender.ui.utils.AccessibleAdapter;
import com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.metadata.payment.model.ShippingInfo;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.business.DestinationCode;
import com.disney.wdpro.support.util.b;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 .2\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0004/01.B\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010%\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010,\u001a\u0004\u0018\u00010+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u00062"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$LinkedGuestViewHolder;", "Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$SelectLinkedGuestActions;", "actions", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$SelectLinkedGuestActions;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", ScanAndGoApiPathConstants.PATH_ITEM, "", "processMissingEntitlements", "(Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;)Ljava/lang/String;", "holder", "", "updateAccessibilityContentDescription", "(Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$LinkedGuestViewHolder;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$LinkedGuestViewHolder;", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$LinkedGuestViewHolder;Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;)V", "Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$SelectLinkedGuestActions;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/service/business/DestinationCode;", "getDestinationCode", "()Lcom/disney/wdpro/service/business/DestinationCode;", "setDestinationCode", "(Lcom/disney/wdpro/service/business/DestinationCode;)V", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "Companion", "SelectLinkedGuestActions", "SelectLinkedGuestViewItem", "LinkedGuestViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class SelectLinkedGuestAdapter extends AccessibleAdapter implements c<LinkedGuestViewHolder, SelectLinkedGuestViewItem> {

    @NotNull
    public static final String GUEST_NAME = "Guest";
    public static final int VIEW_TYPE = 10032;

    @Nullable
    private final AccessibilityManager accessibilityManager;

    @NotNull
    private final SelectLinkedGuestActions actions;

    @Inject
    public DestinationCode destinationCode;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;

    @NotNull
    private final RecommenderThemer themer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$LinkedGuestViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/CommonGuestSelectItemBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/CommonGuestSelectItemBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/CommonGuestSelectItemBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class LinkedGuestViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final CommonGuestSelectItemBinding binding;

        /* JADX WARN: Illegal instructions before constructor call */
        public LinkedGuestViewHolder(@NotNull CommonGuestSelectItemBinding commonGuestSelectItemBinding) {
            Intrinsics.checkNotNullParameter(commonGuestSelectItemBinding, "binding");
            FrameLayout root = commonGuestSelectItemBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = commonGuestSelectItemBinding;
        }

        @NotNull
        public final CommonGuestSelectItemBinding getBinding() {
            return this.binding;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$SelectLinkedGuestActions;", "", "guestSelectionUpdated", "", ScanAndGoApiPathConstants.PATH_ITEM, "Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface SelectLinkedGuestActions {
        void guestSelectionUpdated(@NotNull SelectLinkedGuestViewItem item);
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[IneligibleGuest.MissingEntitlement.values().length];
            try {
                iArr[IneligibleGuest.MissingEntitlement.PARK_HOPPING_ADMISSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IneligibleGuest.MissingEntitlement.PARK_PASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IneligibleGuest.MissingEntitlement.PARK_PASS_TIME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[IneligibleGuest.MissingEntitlement.TICKET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[IneligibleGuest.MissingEntitlement.TICKET_PARK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SelectLinkedGuestAdapter(@NotNull Context context, @NotNull SelectLinkedGuestActions selectLinkedGuestActions, @NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selectLinkedGuestActions, "actions");
        Intrinsics.checkNotNullParameter(recommenderThemer, "themer");
        this.actions = selectLinkedGuestActions;
        this.themer = recommenderThemer;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        Object systemService = context.getSystemService("accessibility");
        this.accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$4(SelectLinkedGuestViewItem selectLinkedGuestViewItem, LinkedGuestViewHolder linkedGuestViewHolder, SelectLinkedGuestAdapter selectLinkedGuestAdapter, View view) {
        if (selectLinkedGuestViewItem.getDisabled()) {
            return;
        }
        ILinkedGuest guest = selectLinkedGuestViewItem.getGuest();
        V3LinkedGuest v3LinkedGuest = guest instanceof V3LinkedGuest ? (V3LinkedGuest) guest : null;
        if ((v3LinkedGuest != null ? v3LinkedGuest.getMissingEntitlement() : null) != null) {
            return;
        }
        linkedGuestViewHolder.getBinding().guestCheckBox.setChecked(!linkedGuestViewHolder.getBinding().guestCheckBox.isChecked());
        selectLinkedGuestViewItem.setSelected(linkedGuestViewHolder.getBinding().guestCheckBox.isChecked());
        selectLinkedGuestAdapter.actions.guestSelectionUpdated(selectLinkedGuestViewItem);
    }

    private final String processMissingEntitlements(SelectLinkedGuestViewItem item) {
        ILinkedGuest guest = item.getGuest();
        V3LinkedGuest v3LinkedGuest = guest instanceof V3LinkedGuest ? (V3LinkedGuest) guest : null;
        if (v3LinkedGuest == null || v3LinkedGuest.getMissingEntitlement() == null) {
            return null;
        }
        ILinkedGuest guest2 = item.getGuest();
        V3LinkedGuest v3LinkedGuest2 = guest2 instanceof V3LinkedGuest ? (V3LinkedGuest) guest2 : null;
        Intrinsics.checkNotNull(v3LinkedGuest2);
        IneligibleGuest.MissingEntitlement missingEntitlement = v3LinkedGuest2.getMissingEntitlement();
        int i = missingEntitlement == null ? -1 : WhenMappings.$EnumSwitchMapping$0[missingEntitlement.ordinal()];
        if (i == 1) {
            return this.themer.getString(MerlinStringType.CreatePartyNotEligibleNoParkHopperDescription);
        }
        if (i == 2) {
            return this.themer.getString(MerlinStringType.CreatePartyNotEligibleNoPassDescription);
        }
        if (i == 3) {
            return this.themer.getString(MerlinStringType.CreatePartyNotEligibleNoPassTimeDescription);
        }
        if (i != 4) {
            return i != 5 ? this.themer.getString(MerlinStringType.CreatePartyNotEligibleUnknownDescription) : this.themer.getString(MerlinStringType.CreatePartyNotEligibleNoTicketParkDescription);
        }
        return this.themer.getString(MerlinStringType.CreatePartyNotEligibleNoTicketDescription);
    }

    private final void updateAccessibilityContentDescription(SelectLinkedGuestViewItem item, LinkedGuestViewHolder holder) {
        if (item.getReadOnly() || !holder.getBinding().guestCheckBox.isEnabled()) {
            b.z(holder.getBinding().guestCard, new String[]{this.themer.getString(MerlinStringType.ItinerarySubmenuViewPartyGuestAccessibility, MapsKt.mapOf(new Pair[]{TuplesKt.to("text", ((Object) holder.getBinding().guestName.getText()) + ", " + ((Object) holder.getBinding().secondLine.getText())), TuplesKt.to("index", Integer.valueOf(item.getItemIndex() + 1)), TuplesKt.to("count", Integer.valueOf(item.getItemCount()))}))});
        } else {
            b.z(holder.getBinding().guestCard, new String[]{this.themer.getString(MerlinStringType.ExperiencesAccessibilityCheckbox, MapsKt.mapOf(new Pair[]{TuplesKt.to("checked", item.getSelected() ? this.themer.getString(MerlinStringType.CommonAccessibilityChecked) : this.themer.getString(MerlinStringType.CommonAccessibilityUnchecked)), TuplesKt.to("text", ((Object) holder.getBinding().guestName.getText()) + ", " + ((Object) holder.getBinding().secondLine.getText())), TuplesKt.to("index", Integer.valueOf(item.getItemIndex() + 1)), TuplesKt.to("total", Integer.valueOf(item.getItemCount()))}))});
        }
        RecommenderAccessibilityUtils.Companion companion = RecommenderAccessibilityUtils.Companion;
        CardView cardView = holder.getBinding().guestCard;
        Intrinsics.checkNotNullExpressionValue(cardView, "guestCard");
        companion.catchAccessibilityClicks(cardView, holder.getBinding().guestCheckBox.getVisibility() == 0);
    }

    @NotNull
    public final DestinationCode getDestinationCode() {
        DestinationCode destinationCode = this.destinationCode;
        if (destinationCode != null) {
            return destinationCode;
        }
        Intrinsics.throwUninitializedPropertyAccessException("destinationCode");
        return null;
    }

    @NotNull
    public final LinkedGuestUtils getLinkedGuestUtils() {
        LinkedGuestUtils linkedGuestUtils = this.linkedGuestUtils;
        if (linkedGuestUtils != null) {
            return linkedGuestUtils;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkedGuestUtils");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setDestinationCode(@NotNull DestinationCode destinationCode) {
        Intrinsics.checkNotNullParameter(destinationCode, "<set-?>");
        this.destinationCode = destinationCode;
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    @NotNull
    public LinkedGuestViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CommonGuestSelectItemBinding commonGuestSelectItemBindingInflate = CommonGuestSelectItemBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(commonGuestSelectItemBindingInflate, "inflate(...)");
        return new LinkedGuestViewHolder(commonGuestSelectItemBindingInflate);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u001c\u001a\u00020\u0014H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000b\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", "guest", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "readOnly", "", "<init>", "(Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;Z)V", "getGuest", "()Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "getReadOnly", "()Z", "selected", "getSelected", "setSelected", "(Z)V", "disabled", "getDisabled", "setDisabled", "itemCount", "", "getItemCount", "()I", "setItemCount", "(I)V", "itemIndex", "getItemIndex", "setItemIndex", "getViewType", "Companion", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class SelectLinkedGuestViewItem extends AccessibleRecyclerViewItem {
        private boolean disabled;

        @NotNull
        private final ILinkedGuest guest;
        private int itemCount;
        private int itemIndex;
        private final boolean readOnly;
        private boolean selected;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem$Companion;", "", "<init>", "()V", "sortComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/recommender/ui/create_party/SelectLinkedGuestAdapter$SelectLinkedGuestViewItem;", "Lkotlin/Comparator;", "getSortComparator", "()Ljava/util/Comparator;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final int _get_sortComparator_$lambda$0(SelectLinkedGuestViewItem selectLinkedGuestViewItem, SelectLinkedGuestViewItem selectLinkedGuestViewItem2) {
                return LinkedGuestUtils.INSTANCE.getSortComparator().compare(selectLinkedGuestViewItem.getGuest(), selectLinkedGuestViewItem2.getGuest());
            }

            @NotNull
            public final Comparator<SelectLinkedGuestViewItem> getSortComparator() {
                return new Comparator() { // from class: q50.e
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return SelectLinkedGuestAdapter.SelectLinkedGuestViewItem.Companion._get_sortComparator_$lambda$0((SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj, (SelectLinkedGuestAdapter.SelectLinkedGuestViewItem) obj2);
                    }
                };
            }

            private Companion() {
            }
        }

        public SelectLinkedGuestViewItem(@NotNull ILinkedGuest iLinkedGuest, boolean z) {
            Intrinsics.checkNotNullParameter(iLinkedGuest, "guest");
            this.guest = iLinkedGuest;
            this.readOnly = z;
            this.selected = true;
            this.itemIndex = 1;
        }

        public final boolean getDisabled() {
            return this.disabled;
        }

        @NotNull
        public final ILinkedGuest getGuest() {
            return this.guest;
        }

        public final int getItemCount() {
            return this.itemCount;
        }

        public final int getItemIndex() {
            return this.itemIndex;
        }

        public final boolean getReadOnly() {
            return this.readOnly;
        }

        public final boolean getSelected() {
            return this.selected;
        }

        @Override // com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem
        public int getViewType() {
            return SelectLinkedGuestAdapter.VIEW_TYPE;
        }

        public final void setDisabled(boolean z) {
            this.disabled = z;
        }

        public final void setItemCount(int i) {
            this.itemCount = i;
        }

        public final void setItemIndex(int i) {
            this.itemIndex = i;
        }

        public final void setSelected(boolean z) {
            this.selected = z;
        }

        public /* synthetic */ SelectLinkedGuestViewItem(ILinkedGuest iLinkedGuest, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(iLinkedGuest, (i & 2) != 0 ? false : z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x013a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0141 A[PHI: r5
  0x0141: PHI (r5v6 java.lang.String) = (r5v1 java.lang.String), (r5v7 java.lang.String) binds: [B:65:0x018c, B:51:0x013f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    public void onBindViewHolder(@NotNull final LinkedGuestViewHolder holder, @NotNull final SelectLinkedGuestViewItem item) {
        String string;
        String string2;
        String strProcessMissingEntitlements;
        String strTakeLast;
        String firstName;
        GuestName guestName;
        String lastName;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        String strAccessibilityName = getLinkedGuestUtils().accessibilityName(item.getGuest());
        String parkPassParkId = item.getGuest().getParkPassParkId();
        if (parkPassParkId == null) {
            string = null;
        } else {
            ItineraryParkHeaderData itineraryParkHeaderFromCmeParkPassId = this.themer.getItineraryParkHeaderFromCmeParkPassId(parkPassParkId);
            if (itineraryParkHeaderFromCmeParkPassId == null) {
                itineraryParkHeaderFromCmeParkPassId = this.themer.getItineraryParkHeaderFromParkPassId(parkPassParkId);
            }
            if (itineraryParkHeaderFromCmeParkPassId != null) {
                string = itineraryParkHeaderFromCmeParkPassId.getParkName();
            } else {
                string = null;
            }
        }
        TextView textView = holder.getBinding().guestName;
        GuestName guestName2 = item.getGuest().getGuestName();
        textView.setText((guestName2 == null || (firstName = guestName2.getFirstName()) == null || !StringsKt.isBlank(firstName) || (guestName = item.getGuest().getGuestName()) == null || (lastName = guestName.getLastName()) == null || !StringsKt.isBlank(lastName)) ? getLinkedGuestUtils().displayNameFull(item.getGuest()) : "Guest");
        DestinationCode destinationCode = getDestinationCode();
        DestinationCode destinationCode2 = DestinationCode.DLR;
        String string3 = "";
        if (destinationCode == destinationCode2) {
            if ((item.getGuest() instanceof V3LinkedGuest) && ((V3LinkedGuest) item.getGuest()).getProfileType() == ProfileType.PACKAGE_ADMISSION) {
                String packageReservationNumber = ((V3LinkedGuest) item.getGuest()).getPackageReservationNumber();
                if (packageReservationNumber != null && (strTakeLast = StringsKt.takeLast(packageReservationNumber, 4)) != null) {
                    string3 = strTakeLast;
                }
                if (!StringsKt.isBlank(string3)) {
                    holder.getBinding().guestName.setText(this.themer.getString(MerlinStringType.CreatePartyPackageDescription) + " " + string3);
                }
                ILinkedGuest guest = item.getGuest();
                if ((guest instanceof V3LinkedGuest ? (V3LinkedGuest) guest : null) == null || ((V3LinkedGuest) item.getGuest()).getTotalPackageCount() == null || ((V3LinkedGuest) item.getGuest()).getPackageIndexCount() == null) {
                    string2 = null;
                } else {
                    RecommenderThemer recommenderThemer = this.themer;
                    MerlinStringType merlinStringType = MerlinStringType.CreatePartyPackageTicketDescription;
                    Integer packageIndexCount = ((V3LinkedGuest) item.getGuest()).getPackageIndexCount();
                    Intrinsics.checkNotNull(packageIndexCount);
                    Pair pair = TuplesKt.to("current", packageIndexCount);
                    Integer totalPackageCount = ((V3LinkedGuest) item.getGuest()).getTotalPackageCount();
                    Intrinsics.checkNotNull(totalPackageCount);
                    string2 = recommenderThemer.getString(merlinStringType, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("total", totalPackageCount)}));
                }
            } else {
                string2 = null;
            }
            strProcessMissingEntitlements = processMissingEntitlements(item);
            if (strProcessMissingEntitlements != null) {
                string2 = strProcessMissingEntitlements;
            }
        } else {
            String age = item.getGuest().getAge();
            if (age != null) {
                if (Intrinsics.areEqual(StringUtils.verifyAgeString(age), ShippingInfo.HANDLING_CHARGES_VALUE)) {
                    if (!Intrinsics.areEqual(holder.getBinding().guestName.getText(), "Guest")) {
                        string3 = this.themer.getString(MerlinStringType.CommonAgeInfantString);
                    }
                } else {
                    string3 = this.themer.getString(MerlinStringType.CreatePartyGuestAge, MapsKt.mapOf(TuplesKt.to("age", age)));
                }
                string2 = string3;
            } else {
                string2 = null;
            }
            strProcessMissingEntitlements = processMissingEntitlements(item);
            if (strProcessMissingEntitlements != null) {
                string2 = strProcessMissingEntitlements;
            }
        }
        TextView textView2 = holder.getBinding().secondLine;
        Intrinsics.checkNotNullExpressionValue(textView2, "secondLine");
        TextViewExtKt.setTextWithVisibility(textView2, string2);
        if (getDestinationCode() != destinationCode2 || item.getReadOnly()) {
            string = null;
        } else if (item.getGuest().getType() == ILinkedGuest.Type.SPECIAL_EVENT) {
            string = this.themer.getString(MerlinStringType.CreatePartySpecialEventDescription);
        }
        TextView textView3 = holder.getBinding().thirdLine;
        Intrinsics.checkNotNullExpressionValue(textView3, "thirdLine");
        TextViewExtKt.setTextWithVisibility(textView3, string);
        if (item.getReadOnly()) {
            holder.getBinding().guestCheckBox.setVisibility(8);
            handleAccessibilityUpdate(strAccessibilityName, holder, item);
        } else {
            holder.getBinding().guestCheckBox.setEnabled(true);
            holder.getBinding().guestCheckBox.setVisibility(0);
            holder.getBinding().guestCard.setOnClickListener(new View.OnClickListener() { // from class: q50.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SelectLinkedGuestAdapter.onBindViewHolder$lambda$4(item, holder, this, view);
                }
            });
            holder.getBinding().guestCheckBox.setChecked(item.getSelected());
            CheckBox checkBox = holder.getBinding().guestCheckBox;
            ILinkedGuest guest2 = item.getGuest();
            V3LinkedGuest v3LinkedGuest = guest2 instanceof V3LinkedGuest ? (V3LinkedGuest) guest2 : null;
            checkBox.setEnabled((v3LinkedGuest != null ? v3LinkedGuest.getMissingEntitlement() : null) == null);
            ILinkedGuest guest3 = item.getGuest();
            V3LinkedGuest v3LinkedGuest2 = guest3 instanceof V3LinkedGuest ? (V3LinkedGuest) guest3 : null;
            if ((v3LinkedGuest2 != null ? v3LinkedGuest2.getMissingEntitlement() : null) != null) {
                item.setSelected(false);
                holder.getBinding().guestCheckBox.setChecked(false);
                holder.getBinding().guestCard.setOnClickListener(null);
                holder.getBinding().guestCheckBox.setClickable(false);
                holder.getBinding().guestCheckBox.setEnabled(false);
            }
        }
        LinkedGuestUtils linkedGuestUtils = getLinkedGuestUtils();
        ILinkedGuest guest4 = item.getGuest();
        ImageView imageView = holder.getBinding().guestIcon;
        Intrinsics.checkNotNullExpressionValue(imageView, "guestIcon");
        TextView textView4 = holder.getBinding().guestIconPeptasia;
        Intrinsics.checkNotNullExpressionValue(textView4, "guestIconPeptasia");
        linkedGuestUtils.loadGuestImage(guest4, imageView, textView4);
        updateAccessibilityContentDescription(item, holder);
    }
}
