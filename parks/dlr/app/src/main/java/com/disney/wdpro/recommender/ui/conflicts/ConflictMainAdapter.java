package com.disney.wdpro.recommender.ui.conflicts;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.profile_ui.adapters.LoadingAdapter;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ConflictData;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.interfaces.ConflictActions;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.ModulesEnumsMapperKt;
import com.disney.wdpro.recommender.services.model.Conflict;
import com.disney.wdpro.recommender.services.model.ConflictType;
import com.disney.wdpro.recommender.services.model.ILinkedGuest;
import com.disney.wdpro.recommender.ui.common.SectionHeaderAdapter;
import com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter;
import com.disney.wdpro.recommender.ui.utils.AccessibleRecyclerViewItem;
import com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.radial_spinner.h;
import com.disney.wdpro.support.radial_spinner.i;
import com.disney.wdpro.support.sticky_header.l;
import com.google.common.collect.e0;
import com.google.common.collect.n1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 p2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u00032\u00020\u0005:\u0002qpB\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\"\u001a\u00020\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020 H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0012H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020 H\u0002¢\u0006\u0004\b*\u0010+J)\u0010/\u001a\u00020\u000f2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\f2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000fH\u0007¢\u0006\u0004\b1\u0010\u001bJ\u0015\u00102\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b4\u00103J\u0015\u00105\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b5\u00103J\u001d\u00108\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\u00122\u0006\u00107\u001a\u00020\u0012¢\u0006\u0004\b8\u00109J\u001f\u0010;\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010@\u001a\u00020\u00022\u0006\u0010>\u001a\u00020=2\u0006\u0010?\u001a\u00020\u0012H\u0016¢\u0006\u0004\b@\u0010AJ\u001f\u0010C\u001a\u00020\u000f2\u0006\u0010B\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\bC\u0010DJ\u001f\u0010E\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\bE\u0010<J\u000f\u0010F\u001a\u00020\u0012H\u0016¢\u0006\u0004\bF\u0010'J\u0017\u0010G\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\bG\u0010\u0019J\u0017\u0010H\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u0012H\u0016¢\u0006\u0004\bJ\u0010'J\u0017\u0010K\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0012H\u0016¢\u0006\u0004\bK\u0010\u0019J\u0017\u0010L\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u001cH\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010N\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\u001cH\u0016¢\u0006\u0004\bN\u0010MJ\u000f\u0010O\u001a\u00020 H\u0016¢\u0006\u0004\bO\u0010%R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010PR&\u0010S\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bS\u0010T\u0012\u0004\bW\u0010\u001b\u001a\u0004\bU\u0010VR\"\u0010Y\u001a\u00020X8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020`0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010d\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010f\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u001c\u0010h\u001a\b\u0012\u0004\u0012\u00020\u001c0Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010TR\u0016\u0010j\u001a\u0004\u0018\u00010i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020l0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010TR\u0014\u0010n\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010o¨\u0006r"}, d2 = {"Lcom/disney/wdpro/recommender/ui/conflicts/ConflictMainAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "Lcom/disney/wdpro/support/sticky_header/l;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestActions;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/interfaces/ConflictActions;", "actions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/interfaces/ConflictActions;)V", "", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "conflicts", "", "updateGuestConflicts", "(Ljava/util/List;)V", "", "viewType", "Lcom/disney/wdpro/commons/adapter/g;", "getStickyHeaderItem", "(I)Lcom/disney/wdpro/commons/adapter/g;", "position", "getStickyHeaderType", "(I)I", "updateList", "()V", "Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestViewItem;", "conflictGuestItems", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "conflictHeader", "", "isInConflict", "updateConflictSublist", "(Ljava/util/List;Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;Z)V", "hasConflicts", "()Z", "readyHeaderPos", "()I", "guestViewItem", "removeFromParty", "removeGuestFromConflictBucket", "(Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestViewItem;Z)V", "Lcom/disney/wdpro/recommender/services/model/ILinkedGuest;", "guestsInParty", "initialConflicts", "setGuestsAndQueue", "(Ljava/util/List;Ljava/util/List;)V", "dataSetChanged", "itemChanged", "(I)V", "itemRemoved", "itemInserted", "positionStart", "count", "itemRangeRemoved", "(II)V", "viewHolder", "onBindStickyHeaderViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "Landroid/view/ViewGroup;", "parent", "type", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;", "holder", "onBindViewHolder", "(Lcom/disney/wdpro/recommender/ui/utils/AnimateRecyclerViewHolder;I)V", "onBindHeaderViewHolder", "getNextHeaderOffset", "getHeaderType", "isHeader", "(I)Z", "getItemCount", "getItemViewType", "removeGuestFromParty", "(Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestViewItem;)V", "moveGuestToReady", "isAccessibilityEnabled", "Lcom/disney/wdpro/recommender/core/interfaces/ConflictActions;", "", "Lcom/disney/wdpro/recommender/ui/utils/AccessibleRecyclerViewItem;", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "getItems$annotations", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Landroidx/collection/m1;", "", "delegateAdapters", "Landroidx/collection/m1;", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "loadingViewItem", "Lcom/disney/wdpro/profile_ui/adapters/LoadingAdapter$LoadingViewType;", "nextHeaderOffset", "I", "allGuestItems", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "Landroid/view/accessibility/AccessibilityManager;", "Lcom/disney/wdpro/recommender/ui/conflicts/ConflictMainAdapter$Bucket;", "conflictBuckets", "readyToGoBucket", "Lcom/disney/wdpro/recommender/ui/conflicts/ConflictMainAdapter$Bucket;", "Companion", "Bucket", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConflictMainAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConflictMainAdapter.kt\ncom/disney/wdpro/recommender/ui/conflicts/ConflictMainAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,441:1\n1878#2,3:442\n1869#2,2:445\n1563#2:447\n1634#2,2:448\n1636#2:451\n1869#2,2:452\n1869#2:454\n295#2,2:455\n1870#2:459\n774#2:460\n865#2,2:461\n1869#2,2:463\n1869#2,2:465\n1869#2,2:467\n360#2,7:469\n1869#2,2:476\n295#2,2:478\n1#3:450\n13805#4,2:457\n*S KotlinDebug\n*F\n+ 1 ConflictMainAdapter.kt\ncom/disney/wdpro/recommender/ui/conflicts/ConflictMainAdapter\n*L\n88#1:442,3\n147#1:445,2\n159#1:447\n159#1:448,2\n159#1:451\n172#1:452,2\n174#1:454\n176#1:455,2\n174#1:459\n193#1:460\n193#1:461,2\n310#1:463,2\n334#1:465,2\n342#1:467,2\n366#1:469,7\n372#1:476,2\n395#1:478,2\n182#1:457,2\n*E\n"})
public final class ConflictMainAdapter extends RecyclerView.h<AnimateRecyclerViewHolder> implements l<RecyclerView.g0>, ConflictGuestAdapter.ConflictGuestActions {

    @NotNull
    private static final String CONFLICT_LOADER_TAG = "RecommenderConflictLoader";

    @Nullable
    private final AccessibilityManager accessibilityManager;

    @NotNull
    private final ConflictActions actions;

    @NotNull
    private List<ConflictGuestAdapter.ConflictGuestViewItem> allGuestItems;

    @NotNull
    private final List<Bucket> conflictBuckets;

    @NotNull
    private final m1<Object> delegateAdapters;

    @NotNull
    private final List<AccessibleRecyclerViewItem> items;

    @NotNull
    private final LoadingAdapter.LoadingViewType loadingViewItem;
    private final int nextHeaderOffset;

    @NotNull
    private final Bucket readyToGoBucket;

    @Inject
    public RecommenderThemer themer;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/recommender/ui/conflicts/ConflictMainAdapter$Bucket;", "", "type", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ConflictData$ConflictType;", "viewType", "", "headerStringType", "Lcom/disney/wdpro/recommender/core/themer/MerlinStringType;", "subHeaderStringType", "<init>", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/ConflictData$ConflictType;ILcom/disney/wdpro/recommender/core/themer/MerlinStringType;Lcom/disney/wdpro/recommender/core/themer/MerlinStringType;)V", "getType", "()Lcom/disney/wdpro/recommender/cms/database/dto/model/ConflictData$ConflictType;", "getViewType", "()I", "getHeaderStringType", "()Lcom/disney/wdpro/recommender/core/themer/MerlinStringType;", "getSubHeaderStringType", "items", "", "Lcom/disney/wdpro/recommender/ui/conflicts/ConflictGuestAdapter$ConflictGuestViewItem;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "headerItem", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "getHeaderItem", "()Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    private static final class Bucket {

        @NotNull
        private final SectionHeaderAdapter.SectionHeaderViewItem headerItem;

        @Nullable
        private final MerlinStringType headerStringType;

        @NotNull
        private List<ConflictGuestAdapter.ConflictGuestViewItem> items;

        @Nullable
        private final MerlinStringType subHeaderStringType;

        @Nullable
        private final ConflictData.ConflictType type;
        private final int viewType;

        public Bucket() {
            this(null, 0, null, null, 15, null);
        }

        @NotNull
        public final SectionHeaderAdapter.SectionHeaderViewItem getHeaderItem() {
            return this.headerItem;
        }

        @Nullable
        public final MerlinStringType getHeaderStringType() {
            return this.headerStringType;
        }

        @NotNull
        public final List<ConflictGuestAdapter.ConflictGuestViewItem> getItems() {
            return this.items;
        }

        @Nullable
        public final MerlinStringType getSubHeaderStringType() {
            return this.subHeaderStringType;
        }

        @Nullable
        public final ConflictData.ConflictType getType() {
            return this.type;
        }

        public final int getViewType() {
            return this.viewType;
        }

        public final void setItems(@NotNull List<ConflictGuestAdapter.ConflictGuestViewItem> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.items = list;
        }

        public Bucket(@Nullable ConflictData.ConflictType conflictType, int i, @Nullable MerlinStringType merlinStringType, @Nullable MerlinStringType merlinStringType2) {
            this.type = conflictType;
            this.viewType = i;
            this.headerStringType = merlinStringType;
            this.subHeaderStringType = merlinStringType2;
            this.items = new ArrayList();
            this.headerItem = new SectionHeaderAdapter.SectionHeaderViewItem(i, merlinStringType, null, merlinStringType2, null, null, 52, null);
        }

        public /* synthetic */ Bucket(ConflictData.ConflictType conflictType, int i, MerlinStringType merlinStringType, MerlinStringType merlinStringType2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : conflictType, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? null : merlinStringType, (i2 & 8) != 0 ? null : merlinStringType2);
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConflictData.ConflictType.values().length];
            try {
                iArr[ConflictData.ConflictType.NO_PARK_PASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConflictData.ConflictType.NO_TICKET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConflictData.ConflictType.INVALID_PARK_ADMISSION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConflictData.ConflictType.INVALID_PARK_PASS_TIME.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ConflictData.ConflictType.INVALID_PARK_TICKET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ConflictMainAdapter(@NotNull Context context, @NotNull ConflictActions conflictActions) {
        MerlinStringType merlinStringType;
        MerlinStringType merlinStringType2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conflictActions, "actions");
        this.actions = conflictActions;
        this.nextHeaderOffset = context.getResources().getDimensionPixelOffset(R.dimen.recommender_shadow_height) + context.getResources().getDimensionPixelOffset(R.dimen.recommender_hr_height);
        this.allGuestItems = new ArrayList();
        this.conflictBuckets = new ArrayList();
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        Object systemService = context.getSystemService("accessibility");
        this.accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        this.items = new ArrayList();
        List jAMConflicts = getThemer().getJAMConflicts();
        if (jAMConflicts != null) {
            int i = 0;
            for (Object obj : jAMConflicts) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                ConflictData conflictData = (ConflictData) obj;
                ConflictData.ConflictType type = conflictData.getType();
                int i3 = type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                if (i3 == 1) {
                    merlinStringType = MerlinStringType.ConflictNoParkPassTitle;
                    merlinStringType2 = MerlinStringType.ConflictNoParkPassDescription;
                } else if (i3 == 2) {
                    merlinStringType = MerlinStringType.ConflictNoTicketTitle;
                    merlinStringType2 = MerlinStringType.ConflictNoTicketDescription;
                } else if (i3 == 3) {
                    merlinStringType = MerlinStringType.ConflictInvalidAdmissionTitle;
                    merlinStringType2 = MerlinStringType.ConflictInvalidAdmissionDescription;
                } else if (i3 == 4) {
                    merlinStringType = MerlinStringType.ConflictInvalidParkPassTimeTitle;
                    merlinStringType2 = MerlinStringType.ConflictInvalidParkPassTimeDescription;
                } else if (i3 != 5) {
                    merlinStringType = MerlinStringType.ConflictInvalidAdmissionTitle;
                    merlinStringType2 = MerlinStringType.ConflictInvalidAdmissionDescription;
                } else {
                    merlinStringType = MerlinStringType.ConflictInvalidParkTicketTitle;
                    merlinStringType2 = MerlinStringType.ConflictInvalidParkTicketDescription;
                }
                this.conflictBuckets.add(new Bucket(conflictData.getType(), i + 10100, merlinStringType, merlinStringType2));
                i = i2;
            }
        }
        this.readyToGoBucket = new Bucket(null, 10043, MerlinStringType.JustAMomentAllSetHeader, null, 9, null);
        String string = getThemer().getString(MerlinStringType.CreatePartyJoinLoading);
        this.loadingViewItem = new LoadingAdapter.LoadingViewType(new com.disney.wdpro.support.radial_spinner.g("genie_loader.json", new i(string, string, (Integer) null, 4, (DefaultConstructorMarker) null), h.MEDIUM, com.disney.wdpro.support.radial_spinner.f.STACKED, com.disney.wdpro.support.radial_spinner.d.LOTTIE, (Function0) null, (Function0) null, 96, (DefaultConstructorMarker) null), new com.disney.wdpro.support.radial_spinner.a(CONFLICT_LOADER_TAG, ConflictMainAdapter.class.getSimpleName(), t.c.MA, t.b.FULL, MapsKt.emptyMap()));
        this.delegateAdapters = new m1<>(0, 1, (DefaultConstructorMarker) null);
        Iterator<T> it = this.conflictBuckets.iterator();
        while (it.hasNext()) {
            this.delegateAdapters.k(((Bucket) it.next()).getViewType(), new SectionHeaderAdapter(getThemer()));
        }
        this.delegateAdapters.k(this.readyToGoBucket.getViewType(), new SectionHeaderAdapter(getThemer()));
        this.delegateAdapters.k(ConflictGuestAdapter.ConflictGuestViewItem.VIEW_TYPE, new ConflictGuestAdapter(context, this));
    }

    public static /* synthetic */ void getItems$annotations() {
    }

    private final com.disney.wdpro.commons.adapter.g getStickyHeaderItem(int viewType) {
        Object next;
        Iterator<T> it = this.conflictBuckets.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Bucket) next).getViewType() != viewType);
        Bucket bucket = (Bucket) next;
        if (bucket != null) {
            return bucket.getHeaderItem();
        }
        if (this.readyToGoBucket.getViewType() == viewType) {
            return this.readyToGoBucket.getHeaderItem();
        }
        return null;
    }

    private final int getStickyHeaderType(int position) {
        Object next;
        Iterator<T> it = this.conflictBuckets.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Bucket) next).getHeaderItem().getViewType() != position);
        Bucket bucket = (Bucket) next;
        if (bucket != null) {
            return bucket.getViewType();
        }
        if (this.readyToGoBucket.getHeaderItem().getViewType() == position) {
            return this.readyToGoBucket.getHeaderItem().getViewType();
        }
        return -1;
    }

    private final boolean hasConflicts() {
        Iterator<T> it = this.conflictBuckets.iterator();
        while (it.hasNext()) {
            if (!((Bucket) it.next()).getItems().isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private final int readyHeaderPos() {
        Iterator<AccessibleRecyclerViewItem> it = this.items.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().getViewType() == this.readyToGoBucket.getHeaderItem().getViewType()) {
                return i;
            }
            i++;
        }
        return -1;
    }

    private final void removeGuestFromConflictBucket(ConflictGuestAdapter.ConflictGuestViewItem guestViewItem, boolean removeFromParty) {
        Object next;
        List<ConflictGuestAdapter.ConflictGuestViewItem> items;
        Bucket bucket = null;
        for (Bucket bucket2 : this.conflictBuckets) {
            if (bucket2.getItems().contains(guestViewItem)) {
                bucket = bucket2;
            }
        }
        if (bucket != null) {
            if (removeFromParty) {
                MerlinStringType headerStringType = bucket.getHeaderItem().getHeaderStringType();
                String string = headerStringType != null ? getThemer().getString(headerStringType) : "";
                MerlinStringType subHeaderStringType = bucket.getHeaderItem().getSubHeaderStringType();
                this.actions.guestRemoved(guestViewItem.getGuest(), String.valueOf(bucket.getType()), string, subHeaderStringType != null ? getThemer().getString(subHeaderStringType) : "", bucket.getItems().size());
            }
            bucket.getItems().remove(guestViewItem);
            Iterator<T> it = this.conflictBuckets.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((Bucket) next).getItems().contains(guestViewItem));
            Bucket bucket3 = (Bucket) next;
            if (bucket3 != null && (items = bucket3.getItems()) != null) {
                items.remove(guestViewItem);
            }
            int iIndexOf = this.items.indexOf(guestViewItem);
            int i = iIndexOf + 1;
            if (this.items.size() <= i) {
                i = iIndexOf - 1;
            }
            if (bucket.getItems().isEmpty()) {
                itemRangeRemoved(iIndexOf - 1, 2);
            } else {
                itemRemoved(iIndexOf);
            }
            AccessibleRecyclerViewItem accessibleRecyclerViewItem = this.items.get(i);
            updateList();
            AccessibilityManager accessibilityManager = this.accessibilityManager;
            if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                AccessibleRecyclerViewItem.makeAccessibilityFocusRequest$default(accessibleRecyclerViewItem, null, 1, null);
                itemChanged(this.items.indexOf(accessibleRecyclerViewItem));
            }
            if (hasConflicts()) {
                return;
            }
            ArrayList arrayListI = n1.i();
            Iterator<ConflictGuestAdapter.ConflictGuestViewItem> it2 = this.readyToGoBucket.getItems().iterator();
            while (it2.hasNext()) {
                arrayListI.add(it2.next().getGuest());
            }
            ConflictActions conflictActions = this.actions;
            Intrinsics.checkNotNull(arrayListI);
            conflictActions.allConflictsResolved(arrayListI);
        }
    }

    private final void updateConflictSublist(List<ConflictGuestAdapter.ConflictGuestViewItem> conflictGuestItems, SectionHeaderAdapter.SectionHeaderViewItem conflictHeader, boolean isInConflict) {
        this.items.add(conflictHeader);
        if (conflictGuestItems.isEmpty()) {
            return;
        }
        ArrayList arrayListJ = n1.j(e0.p(conflictGuestItems).x(ConflictGuestAdapter.ConflictGuestViewItem.INSTANCE.getSortComparator()));
        Intrinsics.checkNotNullExpressionValue(arrayListJ, "newArrayList(...)");
        List mutableList = CollectionsKt.toMutableList(arrayListJ);
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            ((ConflictGuestAdapter.ConflictGuestViewItem) it.next()).setInConflict(isInConflict);
        }
        this.items.addAll(mutableList);
    }

    private final void updateGuestConflicts(List<Conflict> conflicts) {
        Object next;
        Object next2;
        List<ConflictGuestAdapter.ConflictGuestViewItem> items;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.conflictBuckets.iterator();
        while (it.hasNext()) {
            ((Bucket) it.next()).getItems().clear();
        }
        for (Conflict conflict : conflicts) {
            Iterator<T> it2 = this.conflictBuckets.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (((Bucket) next).getType() != ModulesEnumsMapperKt.mapConflictTypeEnumServicesToCMS(conflict.getConflictType()));
            Bucket bucket = (Bucket) next;
            for (String str : conflict.getGuestIds()) {
                Iterator<T> it3 = this.allGuestItems.iterator();
                do {
                    if (!it3.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it3.next();
                } while (!Intrinsics.areEqual(((ConflictGuestAdapter.ConflictGuestViewItem) next2).getGuest().getGuestId(), str));
                ConflictGuestAdapter.ConflictGuestViewItem conflictGuestViewItem = (ConflictGuestAdapter.ConflictGuestViewItem) next2;
                if (conflictGuestViewItem != null) {
                    if (bucket != null && (items = bucket.getItems()) != null) {
                        items.add(conflictGuestViewItem);
                    }
                    arrayList.add(conflictGuestViewItem);
                }
            }
        }
        Bucket bucket2 = this.readyToGoBucket;
        List<ConflictGuestAdapter.ConflictGuestViewItem> list = this.allGuestItems;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            if (!arrayList.contains((ConflictGuestAdapter.ConflictGuestViewItem) obj)) {
                arrayList2.add(obj);
            }
        }
        bucket2.setItems(CollectionsKt.toMutableList(arrayList2));
        updateList();
        dataSetChanged();
    }

    private final void updateList() {
        this.items.clear();
        if (hasConflicts()) {
            for (Bucket bucket : this.conflictBuckets) {
                if (!bucket.getItems().isEmpty()) {
                    updateConflictSublist(bucket.getItems(), bucket.getHeaderItem(), true);
                }
            }
        }
        if (this.readyToGoBucket.getItems().isEmpty()) {
            return;
        }
        updateConflictSublist(this.readyToGoBucket.getItems(), this.readyToGoBucket.getHeaderItem(), false);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void dataSetChanged() {
        notifyDataSetChanged();
    }

    public int getHeaderType(int position) {
        return getStickyHeaderType(position);
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        return this.items.get(position).getViewType();
    }

    @NotNull
    public final List<AccessibleRecyclerViewItem> getItems() {
        return this.items;
    }

    public int getNextHeaderOffset() {
        return this.nextHeaderOffset;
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

    @Override // com.disney.wdpro.recommender.ui.conflicts.ConflictGuestAdapter.ConflictGuestActions
    public boolean isAccessibilityEnabled() {
        AccessibilityManager accessibilityManager = this.accessibilityManager;
        if (accessibilityManager != null) {
            return accessibilityManager.isEnabled();
        }
        return false;
    }

    public boolean isHeader(int position) {
        return true;
    }

    public final void itemChanged(int position) {
        notifyItemChanged(position);
    }

    public final void itemInserted(int position) {
        notifyItemInserted(position);
    }

    public final void itemRangeRemoved(int positionStart, int count) {
        notifyItemRangeRemoved(positionStart, count);
    }

    public final void itemRemoved(int position) {
        notifyItemRemoved(position);
    }

    @Override // com.disney.wdpro.recommender.ui.conflicts.ConflictGuestAdapter.ConflictGuestActions
    public void moveGuestToReady(@NotNull ConflictGuestAdapter.ConflictGuestViewItem guestViewItem) {
        Intrinsics.checkNotNullParameter(guestViewItem, "guestViewItem");
        this.readyToGoBucket.getItems().add(new ConflictGuestAdapter.ConflictGuestViewItem(guestViewItem.getGuest(), null));
        removeGuestFromConflictBucket(guestViewItem, false);
        notifyItemRangeChanged(readyHeaderPos() + 1, this.readyToGoBucket.getItems().size());
    }

    public void onBindHeaderViewHolder(@NotNull RecyclerView.g0 viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        com.disney.wdpro.commons.adapter.g stickyHeaderItem = getStickyHeaderItem(viewType);
        if (stickyHeaderItem != null) {
            Object objE = this.delegateAdapters.e(stickyHeaderItem.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((ViewTypeStickyHeaderDelegateAdapter) objE).onBindViewHolder(viewHolder, stickyHeaderItem);
        }
    }

    public void onBindStickyHeaderViewHolder(@NotNull RecyclerView.g0 viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        com.disney.wdpro.commons.adapter.g stickyHeaderItem = getStickyHeaderItem(viewType);
        if (stickyHeaderItem != null) {
            Object objE = this.delegateAdapters.e(stickyHeaderItem.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((ViewTypeStickyHeaderDelegateAdapter) objE).onBindStickyHeaderViewHolder(viewHolder, stickyHeaderItem);
        }
    }

    @Override // com.disney.wdpro.recommender.ui.conflicts.ConflictGuestAdapter.ConflictGuestActions
    public void removeGuestFromParty(@NotNull ConflictGuestAdapter.ConflictGuestViewItem guestViewItem) {
        Intrinsics.checkNotNullParameter(guestViewItem, "guestViewItem");
        removeGuestFromConflictBucket(guestViewItem, true);
    }

    public final void setGuestsAndQueue(@NotNull List<? extends ILinkedGuest> guestsInParty, @NotNull List<Conflict> initialConflicts) {
        ConflictType conflictType;
        Object next;
        Intrinsics.checkNotNullParameter(guestsInParty, "guestsInParty");
        Intrinsics.checkNotNullParameter(initialConflicts, "initialConflicts");
        List<? extends ILinkedGuest> list = guestsInParty;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ILinkedGuest iLinkedGuest : list) {
            Iterator<T> it = initialConflicts.iterator();
            do {
                conflictType = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!ArraysKt.contains(((Conflict) next).getGuestIds(), iLinkedGuest.getGuestId()));
            Conflict conflict = (Conflict) next;
            if (conflict != null) {
                conflictType = conflict.getConflictType();
            }
            arrayList.add(new ConflictGuestAdapter.ConflictGuestViewItem(iLinkedGuest, conflictType));
        }
        this.allGuestItems.addAll(arrayList);
        updateGuestConflicts(initialConflicts);
    }

    public final void setThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.themer = recommenderThemer;
    }

    public void onBindViewHolder(@NotNull AnimateRecyclerViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        AccessibleRecyclerViewItem accessibleRecyclerViewItem = this.items.get(position);
        holder.setAnimate(true);
        Object objE = this.delegateAdapters.e(accessibleRecyclerViewItem.getViewType());
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        ((com.disney.wdpro.commons.adapter.c) objE).onBindViewHolder(holder, accessibleRecyclerViewItem);
    }

    @NotNull
    public AnimateRecyclerViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int type) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(type);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<com.disney.wdpro.recommender.ui.utils.AnimateRecyclerViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.g0 g0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return (AnimateRecyclerViewHolder) g0VarOnCreateViewHolder;
    }
}
