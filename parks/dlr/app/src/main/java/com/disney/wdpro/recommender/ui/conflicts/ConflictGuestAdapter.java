package com.disney.wdpro.recommender.ui.conflicts;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.StringUtils;
import com.disney.wdpro.recommender.databinding.ConflictConfirmContainerBinding;
import com.disney.wdpro.recommender.databinding.ConflictGuestBinding;
import com.disney.wdpro.recommender.services.model.ConflictType;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.ui.utils.AccessibleAdapter;
import com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.recommender.ui.utils.LinkedGuestUtils;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.metadata.payment.model.ShippingInfo;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 )2\u00020\u00012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002:\u0004*+,)B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006-"}, d2 = {"Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleAdapter;", "Lcom/disney/wdpro/commons/adapter/c;", "Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestViewHolder;", "Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestViewItem;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestActions;", "actions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestActions;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;)Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestViewHolder;", "holder", ScanAndGoApiPathConstants.PATH_ITEM, "", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestViewHolder;Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestViewItem;)V", "", "contentDescription", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", "handleAccessibilityUpdate", "(Ljava/lang/String;Landroidx/recyclerview/widget/RecyclerView$g0;Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;)V", "Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestActions;", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "linkedGuestUtils", "Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "getLinkedGuestUtils", "()Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;", "setLinkedGuestUtils", "(Lcom/disney/wdpro/recommender/ui/utils/LinkedGuestUtils;)V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Companion", "ConflictGuestActions", "ConflictGuestViewItem", "ConflictGuestViewHolder", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ConflictGuestAdapter extends AccessibleAdapter implements com.disney.wdpro.commons.adapter.c<ConflictGuestViewHolder, ConflictGuestViewItem> {
    public static final long ACCESSIBILITY_ANNOUNCEMENT_DELAY = 3000;

    @NotNull
    private final ConflictGuestActions actions;

    @Inject
    public LinkedGuestUtils linkedGuestUtils;

    @Inject
    public RecommenderThemer themer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestActions;", "", "removeGuestFromParty", "", "guestViewItem", "Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestViewItem;", "moveGuestToReady", "isAccessibilityEnabled", "", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public interface ConflictGuestActions {
        boolean isAccessibilityEnabled();

        void moveGuestToReady(@NotNull ConflictGuestViewItem guestViewItem);

        void removeGuestFromParty(@NotNull ConflictGuestViewItem guestViewItem);
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestViewHolder;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "binding", "Lcom/disney/wdpro/recommender/databinding/ConflictGuestBinding;", "conflictConfirmContainerBinding", "Lcom/disney/wdpro/recommender/databinding/ConflictConfirmContainerBinding;", "<init>", "(Lcom/disney/wdpro/recommender/databinding/ConflictGuestBinding;Lcom/disney/wdpro/recommender/databinding/ConflictConfirmContainerBinding;)V", "getBinding", "()Lcom/disney/wdpro/recommender/databinding/ConflictGuestBinding;", "getConflictConfirmContainerBinding", "()Lcom/disney/wdpro/recommender/databinding/ConflictConfirmContainerBinding;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ConflictGuestViewHolder extends AnimateRecyclerViewHolder {
        public static final int $stable = 8;

        @NotNull
        private final ConflictGuestBinding binding;

        @NotNull
        private final ConflictConfirmContainerBinding conflictConfirmContainerBinding;

        /* JADX WARN: Illegal instructions before constructor call */
        public ConflictGuestViewHolder(@NotNull ConflictGuestBinding conflictGuestBinding, @NotNull ConflictConfirmContainerBinding conflictConfirmContainerBinding) {
            Intrinsics.checkNotNullParameter(conflictGuestBinding, "binding");
            Intrinsics.checkNotNullParameter(conflictConfirmContainerBinding, "conflictConfirmContainerBinding");
            CardView root = conflictGuestBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            super(root);
            this.binding = conflictGuestBinding;
            this.conflictConfirmContainerBinding = conflictConfirmContainerBinding;
        }

        @NotNull
        public final ConflictGuestBinding getBinding() {
            return this.binding;
        }

        @NotNull
        public final ConflictConfirmContainerBinding getConflictConfirmContainerBinding() {
            return this.conflictConfirmContainerBinding;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestViewItem;", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", "guest", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "conflictType", "Lcom/disney/wdpro/recommender/services/model/ConflictType;", "<init>", "(Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;Lcom/disney/wdpro/recommender/services/model/ConflictType;)V", "getGuest", "()Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "setGuest", "(Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;)V", "getConflictType", "()Lcom/disney/wdpro/recommender/services/model/ConflictType;", "setConflictType", "(Lcom/disney/wdpro/recommender/services/model/ConflictType;)V", "isInConflict", "", "()Z", "setInConflict", "(Z)V", "isMidRemovalState", "setMidRemovalState", "getViewType", "", "Companion", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class ConflictGuestViewItem extends AccessibleRecyclerViewItem {
        public static final int VIEW_TYPE = 10042;

        @Nullable
        private ConflictType conflictType;

        @NotNull
        private ILinkedGuest guest;
        private boolean isInConflict;
        private boolean isMidRemovalState;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t8F¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestViewItem$Companion;", "", "<init>", "()V", "VIEW_TYPE", "", "sortComparator", "Ljava/util/Comparator;", "Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestViewItem;", "Lkotlin/Comparator;", "getSortComparator", "()Ljava/util/Comparator;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final int _get_sortComparator_$lambda$0(ConflictGuestViewItem conflictGuestViewItem, ConflictGuestViewItem conflictGuestViewItem2) {
                return LinkedGuestUtils.INSTANCE.getSortComparator().compare(conflictGuestViewItem.getGuest(), conflictGuestViewItem2.getGuest());
            }

            @NotNull
            public final Comparator<ConflictGuestViewItem> getSortComparator() {
                return new Comparator() { // from class: com.disney.wdpro.recommender.ui.conflicts.g
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return ConflictGuestAdapter.ConflictGuestViewItem.Companion._get_sortComparator_$lambda$0((ConflictGuestAdapter.ConflictGuestViewItem) obj, (ConflictGuestAdapter.ConflictGuestViewItem) obj2);
                    }
                };
            }

            private Companion() {
            }
        }

        public ConflictGuestViewItem(@NotNull ILinkedGuest iLinkedGuest, @Nullable ConflictType conflictType) {
            Intrinsics.checkNotNullParameter(iLinkedGuest, "guest");
            this.guest = iLinkedGuest;
            this.conflictType = conflictType;
        }

        @Nullable
        public final ConflictType getConflictType() {
            return this.conflictType;
        }

        @NotNull
        public final ILinkedGuest getGuest() {
            return this.guest;
        }

        @Override // com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem
        public int getViewType() {
            return VIEW_TYPE;
        }

        /* JADX INFO: renamed from: isInConflict, reason: from getter */
        public final boolean getIsInConflict() {
            return this.isInConflict;
        }

        /* JADX INFO: renamed from: isMidRemovalState, reason: from getter */
        public final boolean getIsMidRemovalState() {
            return this.isMidRemovalState;
        }

        public final void setConflictType(@Nullable ConflictType conflictType) {
            this.conflictType = conflictType;
        }

        public final void setGuest(@NotNull ILinkedGuest iLinkedGuest) {
            Intrinsics.checkNotNullParameter(iLinkedGuest, "<set-?>");
            this.guest = iLinkedGuest;
        }

        public final void setInConflict(boolean z) {
            this.isInConflict = z;
        }

        public final void setMidRemovalState(boolean z) {
            this.isMidRemovalState = z;
        }
    }

    public ConflictGuestAdapter(@NotNull Context context, @NotNull ConflictGuestActions conflictGuestActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conflictGuestActions, "actions");
        this.actions = conflictGuestActions;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleAccessibilityUpdate$lambda$0(AccessibleRecyclerViewItem accessibleRecyclerViewItem, final ConstraintLayout constraintLayout, final String str) {
        if (accessibleRecyclerViewItem.getAccessibilityCustomAnnouncement().length() > 0) {
            constraintLayout.setContentDescription(accessibleRecyclerViewItem.getAccessibilityCustomAnnouncement());
            constraintLayout.postDelayed(new Runnable() { // from class: com.disney.wdpro.recommender.ui.conflicts.a
                @Override // java.lang.Runnable
                public final void run() {
                    constraintLayout.setContentDescription(str);
                }
            }, 1000L);
        } else {
            constraintLayout.setContentDescription(str);
        }
        if (accessibleRecyclerViewItem.getGiveAccessibilityFocus()) {
            constraintLayout.sendAccessibilityEvent(8);
        }
        accessibleRecyclerViewItem.clearAccessibilityFocusRequest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1(final ConflictGuestAdapter conflictGuestAdapter, ConflictGuestViewHolder conflictGuestViewHolder, final ConflictGuestViewItem conflictGuestViewItem, View view) {
        if (!conflictGuestAdapter.actions.isAccessibilityEnabled()) {
            conflictGuestAdapter.actions.removeGuestFromParty(conflictGuestViewItem);
            return;
        }
        ((RecyclerView.g0) conflictGuestViewHolder).itemView.announceForAccessibility(conflictGuestAdapter.getThemer().getString(MerlinStringType.CreatePartyAccessibilityRemoveGuest, MapsKt.mapOf(TuplesKt.to(ServicesConstants.NAME, ((Object) conflictGuestViewHolder.getBinding().guestName.getText()) + " " + ((Object) conflictGuestViewHolder.getBinding().guestAge.getText())))));
        ((RecyclerView.g0) conflictGuestViewHolder).itemView.postDelayed(new Runnable() { // from class: com.disney.wdpro.recommender.ui.conflicts.c
            @Override // java.lang.Runnable
            public final void run() {
                ConflictGuestAdapter.onBindViewHolder$lambda$1$0(this.a, conflictGuestViewItem);
            }
        }, ACCESSIBILITY_ANNOUNCEMENT_DELAY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1$0(ConflictGuestAdapter conflictGuestAdapter, ConflictGuestViewItem conflictGuestViewItem) {
        conflictGuestAdapter.actions.removeGuestFromParty(conflictGuestViewItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$2(ConflictGuestAdapter conflictGuestAdapter, ConflictGuestViewHolder conflictGuestViewHolder, View view) {
        if (conflictGuestAdapter.actions.isAccessibilityEnabled()) {
            conflictGuestViewHolder.getBinding().removeButton.callOnClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$3(ConflictGuestAdapter conflictGuestAdapter, ConflictGuestViewHolder conflictGuestViewHolder, View view) {
        if (conflictGuestAdapter.actions.isAccessibilityEnabled()) {
            conflictGuestViewHolder.getBinding().removeButton.callOnClick();
        }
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

    @NotNull
    public final RecommenderThemer getThemer() {
        RecommenderThemer recommenderThemer = this.themer;
        if (recommenderThemer != null) {
            return recommenderThemer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("themer");
        return null;
    }

    @Override // com.disney.wdpro.recommender.ui.utils.AccessibleAdapter
    public void handleAccessibilityUpdate(@NotNull final String contentDescription, @NotNull RecyclerView.g0 holder, @NotNull final AccessibleRecyclerViewItem item) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        final ConstraintLayout constraintLayout = ((ConflictGuestViewHolder) holder).getBinding().conflictGuestItem;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "conflictGuestItem");
        constraintLayout.postDelayed(new Runnable() { // from class: com.disney.wdpro.recommender.ui.conflicts.b
            @Override // java.lang.Runnable
            public final void run() {
                ConflictGuestAdapter.handleAccessibilityUpdate$lambda$0(item, constraintLayout, contentDescription);
            }
        }, item.getGiveAccessibilityFocus() ? 1000L : 0L);
    }

    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.g0 g0Var, com.disney.wdpro.commons.adapter.g gVar, List list) {
        super.onBindViewHolder(g0Var, gVar, list);
    }

    public final void setLinkedGuestUtils(@NotNull LinkedGuestUtils linkedGuestUtils) {
        Intrinsics.checkNotNullParameter(linkedGuestUtils, "<set-?>");
        this.linkedGuestUtils = linkedGuestUtils;
    }

    public final void setThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.themer = recommenderThemer;
    }

    @NotNull
    public ConflictGuestViewHolder onCreateViewHolder(@NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ConflictGuestBinding conflictGuestBindingInflate = ConflictGuestBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(conflictGuestBindingInflate, "inflate(...)");
        ConflictConfirmContainerBinding conflictConfirmContainerBindingInflate = ConflictConfirmContainerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(conflictConfirmContainerBindingInflate, "inflate(...)");
        return new ConflictGuestViewHolder(conflictGuestBindingInflate, conflictConfirmContainerBindingInflate);
    }

    public void onBindViewHolder(@NotNull final ConflictGuestViewHolder holder, @NotNull final ConflictGuestViewItem item) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, ScanAndGoApiPathConstants.PATH_ITEM);
        String strDisplayNameFull = getLinkedGuestUtils().displayNameFull(item.getGuest());
        holder.getBinding().guestName.setText(strDisplayNameFull);
        holder.getBinding().guestAge.setVisibility(8);
        String age = item.getGuest().getAge();
        if (age != null) {
            if (Intrinsics.areEqual(StringUtils.verifyAgeString(age), ShippingInfo.HANDLING_CHARGES_VALUE)) {
                string = getThemer().getString(MerlinStringType.CommonAgeInfantString);
            } else {
                string = getThemer().getString(MerlinStringType.CreatePartyGuestAge, MapsKt.mapOf(TuplesKt.to("age", age)));
            }
            holder.getBinding().guestAge.setText(string);
            holder.getBinding().guestAge.setVisibility(0);
        } else {
            string = "";
        }
        LinkedGuestUtils linkedGuestUtils = getLinkedGuestUtils();
        ILinkedGuest guest = item.getGuest();
        ImageView imageView = holder.getBinding().guestIcon;
        Intrinsics.checkNotNullExpressionValue(imageView, "guestIcon");
        TextView textView = holder.getBinding().guestIconPeptasia;
        Intrinsics.checkNotNullExpressionValue(textView, "guestIconPeptasia");
        linkedGuestUtils.loadGuestImage(guest, imageView, textView);
        holder.getBinding().removeButton.setVisibility(item.getIsInConflict() ? 0 : 8);
        holder.getConflictConfirmContainerBinding().confirmViewTitleText.setText(getThemer().getString(MerlinStringType.JustAMomentConfirmTitle));
        holder.getConflictConfirmContainerBinding().confirmViewCtaNoText.setText(getThemer().getString(MerlinStringType.JustAMomentConfirmNo));
        holder.getConflictConfirmContainerBinding().confirmViewCtaYesText.setText(getThemer().getString(MerlinStringType.JustAMomentConfirmYes));
        holder.getBinding().removeButton.setText(getThemer().getString(MerlinStringType.JustAMomentRemoveGuest));
        if (item.getIsInConflict()) {
            holder.getBinding().guestIconCheckmark.setText(getThemer().getPeptasiaIcon(MerlinIconType.JustAMomentConflictIcon));
            holder.getBinding().guestIconCheckmark.setTextColor(Color.parseColor(getThemer().getString(MerlinStringType.JustAMomentConflictIconColor)));
        } else {
            holder.getBinding().guestIconCheckmark.setText(getThemer().getPeptasiaIcon(MerlinIconType.JustAMomentAllSetIcon));
            holder.getBinding().guestIconCheckmark.setTextColor(Color.parseColor(getThemer().getString(MerlinStringType.JustAMomentAllSetIconColor)));
        }
        holder.getBinding().removeButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.conflicts.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ConflictGuestAdapter.onBindViewHolder$lambda$1(this.a, holder, item, view);
            }
        });
        holder.getBinding().action1Button.setVisibility(8);
        holder.getBinding().action2Button.setVisibility(8);
        if (item.getIsInConflict()) {
            string2 = getThemer().getString(MerlinStringType.CommonAccessibilityButton, MapsKt.mapOf(TuplesKt.to("text", getThemer().getString(MerlinStringType.JustAMomentRemoveAccessibility, MapsKt.mapOf(TuplesKt.to(ServicesConstants.NAME, strDisplayNameFull + " " + ((Object) string)))))));
        } else {
            string2 = strDisplayNameFull + " " + ((Object) string);
        }
        handleAccessibilityUpdate(string2, holder, item);
        if (item.getIsMidRemovalState()) {
            holder.getBinding().removeButton.setVisibility(8);
            holder.getConflictConfirmContainerBinding().confirmContainer.setVisibility(0);
        } else {
            holder.getBinding().removeButton.setVisibility(item.getIsInConflict() ? 0 : 8);
            holder.getConflictConfirmContainerBinding().confirmContainer.setVisibility(8);
        }
        if (item.getIsInConflict()) {
            ((RecyclerView.g0) holder).itemView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.conflicts.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ConflictGuestAdapter.onBindViewHolder$lambda$2(this.a, holder, view);
                }
            });
            holder.getBinding().conflictGuestItem.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.recommender.ui.conflicts.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ConflictGuestAdapter.onBindViewHolder$lambda$3(this.a, holder, view);
                }
            });
        } else {
            ((RecyclerView.g0) holder).itemView.setClickable(false);
        }
    }
}
