package com.disney.wdpro.recommender.ui.join_vq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.interfaces.JoinVirtualQueueActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.IQueue;
import com.disney.wdpro.recommender.services.model.QueueDayPhase;
import com.disney.wdpro.recommender.services.model.V3Queue;
import com.disney.wdpro.recommender.ui.common.SectionHeaderAdapter;
import com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.sticky_header.l;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u00032\u00020\u0004:\u0001mB\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0014\u001a\u0004\u0018\u00010\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u0004\u0018\u00010\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b$\u0010\"J\u001f\u0010%\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010\"J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000bH\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u000bH\u0016¢\u0006\u0004\b-\u0010,J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b.\u0010'J\u001b\u0010/\u001a\u00020(2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0013¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b3\u00102J\r\u00104\u001a\u00020\u0018¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u0018H\u0007¢\u0006\u0004\b6\u00105J\u0015\u00107\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u000b¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u000b¢\u0006\u0004\b9\u00108J\u0015\u0010:\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u000b¢\u0006\u0004\b:\u00108J\u001d\u0010=\u001a\u00020\u00182\u0006\u0010;\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u000b¢\u0006\u0004\b=\u0010>R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010?R\u0014\u0010@\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR.\u0010C\u001a\b\u0012\u0004\u0012\u00020\r0B8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bC\u0010D\u0012\u0004\bI\u00105\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010K\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010R\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\u001a\u0010Z\u001a\b\u0012\u0004\u0012\u00020Y0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R<\u0010]\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110B\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110B\u0018\u00010\\8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010bR\u0018\u0010d\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010eR\u001a\u0010i\u001a\u00060gj\u0002`h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010k\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010l¨\u0006n"}, d2 = {"Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueMainAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/support/sticky_header/l;", "Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueItemAdapter$JoinVirtualQueueItemActions;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/interfaces/JoinVirtualQueueActions;", "actions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/interfaces/JoinVirtualQueueActions;)V", "", "viewType", "Lcom/disney/wdpro/commons/adapter/g;", "getStickyHeaderItem", "(I)Lcom/disney/wdpro/commons/adapter/g;", "", "Lcom/disney/wdpro/recommender/services/model/IQueue;", "queues", "", "determineEarliestNextScheduledOpenTime", "([Lcom/disney/wdpro/recommender/services/model/IQueue;)Ljava/lang/String;", "determineEarliestNextSchedulePartyCreationOpenTime", RecommenderServiceConstants.QUEUE_ID, "", "joinVirtualQueueItemSelected", "(Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "viewHolder", "onBindStickyHeaderViewHolder", "onBindHeaderViewHolder", "getHeaderType", "(I)I", "", "isHeader", "(I)Z", "getNextHeaderOffset", "()I", "getItemCount", "getItemViewType", "setVirtualQueues", "([Lcom/disney/wdpro/recommender/services/model/IQueue;)Z", "getHeaderAnalyticsString", "()Ljava/lang/String;", "getHeaderTitle", "updateQueueItem", "()V", "dataSetChanged", "itemChanged", "(I)V", "itemRemoved", "itemInserted", "fromPosition", "toPosition", "itemMoved", "(II)V", "Lcom/disney/wdpro/recommender/core/interfaces/JoinVirtualQueueActions;", "nextHeaderOffset", "I", "", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getItems$annotations", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Landroidx/collection/m1;", "", "delegateAdapters", "Landroidx/collection/m1;", "Lkotlin/Pair;", "filterItems", "Lkotlin/Pair;", "getFilterItems", "()Lkotlin/Pair;", "setFilterItems", "(Lkotlin/Pair;)V", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "joinVirtualQueueHeaderViewItem", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "joinVirtualQueueStandbyHeaderViewItem", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "headerStringAnalytics", "Ljava/lang/StringBuilder;", "headerTitle", "Ljava/lang/String;", "JoinVQState", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJoinVirtualQueueMainAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JoinVirtualQueueMainAdapter.kt\ncom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueMainAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,423:1\n360#2,7:424\n360#2,7:431\n1869#2,2:453\n1056#2:458\n1056#2:462\n12970#3,2:438\n12970#3,2:440\n12767#3,2:442\n12970#3,2:444\n12970#3,2:446\n3919#3:448\n4434#3,2:449\n13805#3,2:451\n3919#3:455\n4434#3,2:456\n3919#3:459\n4434#3,2:460\n*S KotlinDebug\n*F\n+ 1 JoinVirtualQueueMainAdapter.kt\ncom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueMainAdapter\n*L\n141#1:424,7\n142#1:431,7\n327#1:453,2\n359#1:458\n377#1:462\n182#1:438,2\n183#1:440,2\n186#1:442,2\n192#1:444,2\n200#1:446,2\n221#1:448\n221#1:449,2\n230#1:451,2\n358#1:455\n358#1:456,2\n376#1:459\n376#1:460,2\n*E\n"})
public final class JoinVirtualQueueMainAdapter extends RecyclerView.h<RecyclerView.g0> implements l<RecyclerView.g0>, JoinVirtualQueueItemAdapter.JoinVirtualQueueItemActions {
    public static final int $stable = 8;

    @NotNull
    private final JoinVirtualQueueActions actions;

    @NotNull
    private final m1<Object> delegateAdapters;

    @Inject
    public FacilityManager facilityManager;

    @Nullable
    private Pair<? extends List<IQueue>, ? extends List<IQueue>> filterItems;

    @NotNull
    private StringBuilder headerStringAnalytics;

    @Nullable
    private String headerTitle;

    @NotNull
    private List<g> items;

    @Nullable
    private SectionHeaderAdapter.SectionHeaderViewItem joinVirtualQueueHeaderViewItem;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem joinVirtualQueueStandbyHeaderViewItem;
    private final int nextHeaderOffset;

    @Inject
    public RecommenderThemer themer;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/ui/join_vq/JoinVirtualQueueMainAdapter$JoinVQState;", "", ServicesConstants.VALUE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "PRECONFIRM", "CONFIRM", "ROPEDROP", "WILLBEOPEN", "DEFAULT", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public enum JoinVQState {
        PRECONFIRM("PRECONFIRM"),
        CONFIRM("CONFIRM"),
        ROPEDROP("ROPEDROP"),
        WILLBEOPEN("WILLBEOPEN"),
        DEFAULT("DEFAULT");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        JoinVQState(String str) {
        }

        @NotNull
        public static EnumEntries<JoinVQState> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JoinVQState.values().length];
            try {
                iArr[JoinVQState.ROPEDROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JoinVQState.CONFIRM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[JoinVQState.PRECONFIRM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[JoinVQState.WILLBEOPEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[JoinVQState.DEFAULT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public JoinVirtualQueueMainAdapter(@NotNull Context context, @NotNull JoinVirtualQueueActions joinVirtualQueueActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(joinVirtualQueueActions, "actions");
        this.actions = joinVirtualQueueActions;
        this.nextHeaderOffset = context.getResources().getDimensionPixelOffset(R.dimen.recommender_shadow_height) + context.getResources().getDimensionPixelOffset(R.dimen.recommender_hr_height);
        this.items = new ArrayList();
        m1<Object> m1Var = new m1<>(0, 1, (DefaultConstructorMarker) null);
        this.delegateAdapters = m1Var;
        SectionHeaderAdapter.SectionHeaderViewItem sectionHeaderViewItem = new SectionHeaderAdapter.SectionHeaderViewItem(10062, MerlinStringType.JoinVirtualQueueStandbyHeaderTitle, null, MerlinStringType.JoinVirtualQueueStandbyHeaderDescription, null, null, 52, null);
        this.joinVirtualQueueStandbyHeaderViewItem = sectionHeaderViewItem;
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
        m1Var.k(10060, new SectionHeaderAdapter(getThemer()));
        m1Var.k(JoinVirtualQueueItemAdapter.VIEW_TYPE, new JoinVirtualQueueItemAdapter(context, this));
        m1Var.k(sectionHeaderViewItem.getViewType(), new SectionHeaderAdapter(getThemer()));
        m1Var.k(JoinVirtualQueueStandbyItemAdapter.VIEW_TYPE, new JoinVirtualQueueStandbyItemAdapter(context));
        this.headerStringAnalytics = new StringBuilder();
        this.headerTitle = "";
    }

    private final String determineEarliestNextSchedulePartyCreationOpenTime(IQueue[] queues) {
        String nextScheduledPartyCreationOpenTime;
        final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RecommenderServiceConstants.TIME_SERVER_FORMAT, Locale.getDefault());
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(RecommenderServiceConstants.TIME_DISPLAY_FORMAT, Locale.getDefault());
        ArrayList arrayList = new ArrayList();
        for (IQueue iQueue : queues) {
            if (iQueue.getNextScheduledPartyCreationOpenTime() != null) {
                arrayList.add(iQueue);
            }
        }
        IQueue iQueue2 = (IQueue) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.recommender.ui.join_vq.JoinVirtualQueueMainAdapter$determineEarliestNextSchedulePartyCreationOpenTime$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) throws ParseException {
                SimpleDateFormat simpleDateFormat3 = simpleDateFormat;
                String nextScheduledPartyCreationOpenTime2 = ((IQueue) t).getNextScheduledPartyCreationOpenTime();
                Intrinsics.checkNotNull(nextScheduledPartyCreationOpenTime2);
                Date date = simpleDateFormat3.parse(nextScheduledPartyCreationOpenTime2);
                SimpleDateFormat simpleDateFormat4 = simpleDateFormat;
                String nextScheduledPartyCreationOpenTime3 = ((IQueue) t2).getNextScheduledPartyCreationOpenTime();
                Intrinsics.checkNotNull(nextScheduledPartyCreationOpenTime3);
                return ComparisonsKt.compareValues(date, simpleDateFormat4.parse(nextScheduledPartyCreationOpenTime3));
            }
        }));
        if (iQueue2 == null || (nextScheduledPartyCreationOpenTime = iQueue2.getNextScheduledPartyCreationOpenTime()) == null) {
            return null;
        }
        try {
            Date date = simpleDateFormat.parse(nextScheduledPartyCreationOpenTime);
            if (date != null) {
                return simpleDateFormat2.format(date);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    private final String determineEarliestNextScheduledOpenTime(IQueue[] queues) {
        String nextScheduledOpenTime;
        final SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RecommenderServiceConstants.TIME_SERVER_FORMAT, Locale.getDefault());
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(RecommenderServiceConstants.TIME_DISPLAY_FORMAT, Locale.getDefault());
        ArrayList arrayList = new ArrayList();
        for (IQueue iQueue : queues) {
            if (iQueue.getNextScheduledOpenTime() != null) {
                arrayList.add(iQueue);
            }
        }
        IQueue iQueue2 = (IQueue) CollectionsKt.firstOrNull(CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.recommender.ui.join_vq.JoinVirtualQueueMainAdapter$determineEarliestNextScheduledOpenTime$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) throws ParseException {
                SimpleDateFormat simpleDateFormat3 = simpleDateFormat;
                String nextScheduledOpenTime2 = ((IQueue) t).getNextScheduledOpenTime();
                Intrinsics.checkNotNull(nextScheduledOpenTime2);
                Date date = simpleDateFormat3.parse(nextScheduledOpenTime2);
                SimpleDateFormat simpleDateFormat4 = simpleDateFormat;
                String nextScheduledOpenTime3 = ((IQueue) t2).getNextScheduledOpenTime();
                Intrinsics.checkNotNull(nextScheduledOpenTime3);
                return ComparisonsKt.compareValues(date, simpleDateFormat4.parse(nextScheduledOpenTime3));
            }
        }));
        if (iQueue2 == null || (nextScheduledOpenTime = iQueue2.getNextScheduledOpenTime()) == null) {
            return null;
        }
        try {
            Date date = simpleDateFormat.parse(nextScheduledOpenTime);
            if (date != null) {
                return simpleDateFormat2.format(date);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* synthetic */ void getItems$annotations() {
    }

    private final g getStickyHeaderItem(int viewType) {
        if (viewType == 10060) {
            return this.joinVirtualQueueHeaderViewItem;
        }
        if (viewType == this.joinVirtualQueueStandbyHeaderViewItem.getViewType()) {
            return this.joinVirtualQueueStandbyHeaderViewItem;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable setVirtualQueues$lambda$0(IQueue iQueue) {
        Intrinsics.checkNotNullParameter(iQueue, "it");
        return Boolean.valueOf(!Intrinsics.areEqual(((V3Queue) iQueue).isMustDo(), Boolean.TRUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable setVirtualQueues$lambda$1(IQueue iQueue) {
        Intrinsics.checkNotNullParameter(iQueue, "it");
        String name = iQueue.getName();
        return name != null ? name : "";
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void dataSetChanged() {
        notifyDataSetChanged();
    }

    @NotNull
    public final FacilityManager getFacilityManager() {
        FacilityManager facilityManager = this.facilityManager;
        if (facilityManager != null) {
            return facilityManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityManager");
        return null;
    }

    @Nullable
    public final Pair<List<IQueue>, List<IQueue>> getFilterItems() {
        return this.filterItems;
    }

    @NotNull
    public final String getHeaderAnalyticsString() {
        String string = this.headerStringAnalytics.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Nullable
    public final String getHeaderTitle() {
        return this.headerTitle;
    }

    public int getHeaderType(int position) {
        if (position <= 0) {
            return -1;
        }
        Iterator<g> it = this.items.iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (it.next().getViewType() == 10060) {
                break;
            }
            i2++;
        }
        Iterator<g> it2 = this.items.iterator();
        while (true) {
            if (!it2.hasNext()) {
                i = -1;
                break;
            }
            if (it2.next().getViewType() == 10062) {
                break;
            }
            i++;
        }
        if (i == -1 || position < i) {
            return (i2 == -1 || position < i2) ? -1 : 10060;
        }
        return 10062;
    }

    public int getItemCount() {
        return this.items.size();
    }

    public int getItemViewType(int position) {
        return this.items.get(position).getViewType();
    }

    @NotNull
    public final List<g> getItems() {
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

    public boolean isHeader(int position) {
        return true;
    }

    public final void itemChanged(int position) {
        notifyItemChanged(position);
    }

    public final void itemInserted(int position) {
        notifyItemInserted(position);
    }

    public final void itemMoved(int fromPosition, int toPosition) {
        notifyItemMoved(fromPosition, toPosition);
    }

    public final void itemRemoved(int position) {
        notifyItemRemoved(position);
    }

    @Override // com.disney.wdpro.recommender.ui.join_vq.JoinVirtualQueueItemAdapter.JoinVirtualQueueItemActions
    public void joinVirtualQueueItemSelected(@NotNull String queueId) {
        Intrinsics.checkNotNullParameter(queueId, RecommenderServiceConstants.QUEUE_ID);
        this.actions.joinQueue(queueId);
    }

    public void onBindHeaderViewHolder(@NotNull RecyclerView.g0 viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        g stickyHeaderItem = getStickyHeaderItem(viewType);
        if (stickyHeaderItem != null) {
            Object objE = this.delegateAdapters.e(stickyHeaderItem.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((ViewTypeStickyHeaderDelegateAdapter) objE).onBindViewHolder(viewHolder, stickyHeaderItem);
        }
    }

    public void onBindStickyHeaderViewHolder(@NotNull RecyclerView.g0 viewHolder, int viewType) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        g stickyHeaderItem = getStickyHeaderItem(viewType);
        if (stickyHeaderItem != null) {
            Object objE = this.delegateAdapters.e(stickyHeaderItem.getViewType());
            Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            ((ViewTypeStickyHeaderDelegateAdapter) objE).onBindStickyHeaderViewHolder(viewHolder, stickyHeaderItem);
        }
    }

    public void onBindViewHolder(@NotNull RecyclerView.g0 holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        g gVar = this.items.get(position);
        Object objE = this.delegateAdapters.e(gVar.getViewType());
        if (objE != null) {
            ((com.disney.wdpro.commons.adapter.c) objE).onBindViewHolder(holder, gVar);
        }
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.g0 g0VarOnCreateViewHolder = ((com.disney.wdpro.commons.adapter.c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return g0VarOnCreateViewHolder;
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setFilterItems(@Nullable Pair<? extends List<IQueue>, ? extends List<IQueue>> pair) {
        this.filterItems = pair;
    }

    public final void setItems(@NotNull List<g> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public final void setThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.themer = recommenderThemer;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean setVirtualQueues(@NotNull IQueue[] queues) throws NoWhenBranchMatchedException {
        JoinVQState joinVQState;
        String nextScheduledPartyCreationOpenTime;
        String nextScheduledOpenTime;
        String nextScheduledPartyCreationOpenTime2;
        String nextScheduledOpenTime2;
        String nextScheduledPartyCreationOpenTime3;
        String nextScheduledOpenTime3;
        String nextScheduledPartyCreationOpenTime4;
        String nextScheduledOpenTime4;
        String nextScheduledPartyCreationOpenTime5;
        boolean z;
        Pair pair;
        WaitTimeInfo facilityStatus;
        Intrinsics.checkNotNullParameter(queues, "queues");
        updateQueueItem();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.items.clear();
        int i = 2;
        boolean z2 = true;
        ArraysKt.sortWith(queues, ComparisonsKt.compareBy(new Function1[]{new Function1() { // from class: com.disney.wdpro.recommender.ui.join_vq.b
            public final Object invoke(Object obj) {
                return JoinVirtualQueueMainAdapter.setVirtualQueues$lambda$0((IQueue) obj);
            }
        }, new Function1() { // from class: com.disney.wdpro.recommender.ui.join_vq.c
            public final Object invoke(Object obj) {
                return JoinVirtualQueueMainAdapter.setVirtualQueues$lambda$1((IQueue) obj);
            }
        }}));
        int length = queues.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                int length2 = queues.length;
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        int length3 = queues.length;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= length3) {
                                joinVQState = JoinVQState.WILLBEOPEN;
                                break;
                            }
                            IQueue iQueue = queues[i4];
                            String nextScheduledOpenTime5 = iQueue.getNextScheduledOpenTime();
                            if ((nextScheduledOpenTime5 == null || StringsKt.isBlank(nextScheduledOpenTime5)) && ((nextScheduledPartyCreationOpenTime = iQueue.getNextScheduledPartyCreationOpenTime()) == null || StringsKt.isBlank(nextScheduledPartyCreationOpenTime))) {
                                i4++;
                            } else {
                                int length4 = queues.length;
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= length4) {
                                        int length5 = queues.length;
                                        int i6 = 0;
                                        while (true) {
                                            if (i6 >= length5) {
                                                joinVQState = JoinVQState.DEFAULT;
                                                break;
                                            }
                                            IQueue iQueue2 = queues[i6];
                                            Boolean boolIsAcceptingPartyCreation = iQueue2.isAcceptingPartyCreation();
                                            Boolean bool = Boolean.TRUE;
                                            if ((Intrinsics.areEqual(boolIsAcceptingPartyCreation, bool) && (nextScheduledOpenTime3 = iQueue2.getNextScheduledOpenTime()) != null && !StringsKt.isBlank(nextScheduledOpenTime3) && (nextScheduledPartyCreationOpenTime4 = iQueue2.getNextScheduledPartyCreationOpenTime()) != null && !StringsKt.isBlank(nextScheduledPartyCreationOpenTime4)) || ((Intrinsics.areEqual(iQueue2.isAcceptingPartyCreation(), bool) && (nextScheduledOpenTime2 = iQueue2.getNextScheduledOpenTime()) != null && !StringsKt.isBlank(nextScheduledOpenTime2) && ((nextScheduledPartyCreationOpenTime3 = iQueue2.getNextScheduledPartyCreationOpenTime()) == null || StringsKt.isBlank(nextScheduledPartyCreationOpenTime3))) || (Intrinsics.areEqual(iQueue2.isAcceptingPartyCreation(), Boolean.FALSE) && (nextScheduledOpenTime = iQueue2.getNextScheduledOpenTime()) != null && !StringsKt.isBlank(nextScheduledOpenTime) && ((nextScheduledPartyCreationOpenTime2 = iQueue2.getNextScheduledPartyCreationOpenTime()) == null || StringsKt.isBlank(nextScheduledPartyCreationOpenTime2))))) {
                                                joinVQState = JoinVQState.CONFIRM;
                                                break;
                                            }
                                            i6++;
                                        }
                                    } else {
                                        IQueue iQueue3 = queues[i5];
                                        if (Intrinsics.areEqual(iQueue3.isAcceptingPartyCreation(), Boolean.FALSE) && (nextScheduledOpenTime4 = iQueue3.getNextScheduledOpenTime()) != null && !StringsKt.isBlank(nextScheduledOpenTime4) && (nextScheduledPartyCreationOpenTime5 = iQueue3.getNextScheduledPartyCreationOpenTime()) != null && !StringsKt.isBlank(nextScheduledPartyCreationOpenTime5)) {
                                            joinVQState = JoinVQState.PRECONFIRM;
                                            break;
                                        }
                                        i5++;
                                    }
                                }
                            }
                        }
                    } else {
                        if (Intrinsics.areEqual(queues[i3].isAcceptingJoins(), Boolean.TRUE)) {
                            joinVQState = JoinVQState.ROPEDROP;
                            break;
                        }
                        i3++;
                    }
                }
            } else {
                if (Intrinsics.areEqual(queues[i2].getHasCapacityRemaining(), Boolean.FALSE)) {
                    joinVQState = JoinVQState.DEFAULT;
                    break;
                }
                i2++;
            }
        }
        ArrayList<IQueue> arrayList3 = new ArrayList();
        for (IQueue iQueue4 : queues) {
            String externalDefinitionId = iQueue4.getExternalDefinitionId();
            if (externalDefinitionId != null && (facilityStatus = getFacilityManager().getFacilityStatus(externalDefinitionId)) != null) {
                Boolean boolIsAcceptingJoins = iQueue4.isAcceptingJoins();
                Boolean bool2 = Boolean.TRUE;
                if (!Intrinsics.areEqual(boolIsAcceptingJoins, bool2) && !Intrinsics.areEqual(iQueue4.isAcceptingPartyCreation(), bool2) && iQueue4.getDayPhase() != QueueDayPhase.PRE_OPEN && facilityStatus.isOperating()) {
                    arrayList3.add(iQueue4);
                }
            }
        }
        int length6 = queues.length;
        int i7 = 0;
        boolean z3 = false;
        while (i7 < length6) {
            IQueue iQueue5 = queues[i7];
            if (Intrinsics.areEqual(iQueue5.getHasCapacityRemaining(), Boolean.TRUE)) {
                if (z3) {
                    z = z2;
                } else {
                    int i8 = WhenMappings.$EnumSwitchMapping$0[joinVQState.ordinal()];
                    if (i8 == z2) {
                        z = z2;
                        this.headerStringAnalytics.append("Go time");
                        RecommenderThemer themer = getThemer();
                        MerlinStringType merlinStringType = MerlinStringType.JoinVirtualQueueHeaderTitle;
                        this.headerTitle = themer.getString(merlinStringType);
                        pair = new Pair(getThemer().getString(merlinStringType), getThemer().getString(MerlinStringType.JoinVirtualQueueHeaderDescriptionRopeDrop));
                    } else if (i8 != i) {
                        z = z2;
                        if (i8 == 3) {
                            this.headerStringAnalytics.append("Almost time");
                            RecommenderThemer themer2 = getThemer();
                            MerlinStringType merlinStringType2 = MerlinStringType.JoinVirtualQueueHeaderTitleWait;
                            this.headerTitle = themer2.getString(merlinStringType2);
                            String strDetermineEarliestNextScheduledOpenTime = determineEarliestNextScheduledOpenTime(queues);
                            String strDetermineEarliestNextSchedulePartyCreationOpenTime = determineEarliestNextSchedulePartyCreationOpenTime(queues);
                            pair = new Pair(getThemer().getString(merlinStringType2), (strDetermineEarliestNextScheduledOpenTime == null || strDetermineEarliestNextScheduledOpenTime.length() == 0 || strDetermineEarliestNextSchedulePartyCreationOpenTime == null || strDetermineEarliestNextSchedulePartyCreationOpenTime.length() == 0) ? getThemer().getString(MerlinStringType.JoinVirtualQueueHeaderDescriptionWait) : getThemer().getString(MerlinStringType.JoinVirtualQueueHeaderDescriptionPreConfirmParty, MapsKt.mapOf(new Pair[]{TuplesKt.to("nextScheduledOpenTime", strDetermineEarliestNextScheduledOpenTime), TuplesKt.to("nextScheduledPartyCreationOpenTime", strDetermineEarliestNextSchedulePartyCreationOpenTime)})));
                        } else if (i8 == 4) {
                            this.headerStringAnalytics.append("Almost time");
                            RecommenderThemer themer3 = getThemer();
                            MerlinStringType merlinStringType3 = MerlinStringType.JoinVirtualQueueHeaderTitleWait;
                            this.headerTitle = themer3.getString(merlinStringType3);
                            pair = new Pair(getThemer().getString(merlinStringType3), getThemer().getString(MerlinStringType.JoinVirtualQueueHeaderDescriptionWait));
                        } else {
                            if (i8 != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                            this.headerStringAnalytics.append("Go time");
                            RecommenderThemer themer4 = getThemer();
                            MerlinStringType merlinStringType4 = MerlinStringType.JoinVirtualQueueHeaderTitle;
                            this.headerTitle = themer4.getString(merlinStringType4);
                            pair = new Pair(getThemer().getString(merlinStringType4), getThemer().getString(MerlinStringType.JoinVirtualQueueHeaderDescription));
                        }
                    } else {
                        z = z2;
                        this.headerStringAnalytics.append("Almost time");
                        RecommenderThemer themer5 = getThemer();
                        MerlinStringType merlinStringType5 = MerlinStringType.JoinVirtualQueueHeaderTitleWait;
                        this.headerTitle = themer5.getString(merlinStringType5);
                        String strDetermineEarliestNextScheduledOpenTime2 = determineEarliestNextScheduledOpenTime(queues);
                        pair = new Pair(getThemer().getString(merlinStringType5), (strDetermineEarliestNextScheduledOpenTime2 == null || strDetermineEarliestNextScheduledOpenTime2.length() == 0) ? getThemer().getString(MerlinStringType.JoinVirtualQueueHeaderDescriptionWait) : getThemer().getString(MerlinStringType.JoinVirtualQueueHeaderDescriptionConfirmParty, MapsKt.mapOf(TuplesKt.to("nextScheduledOpenTime", strDetermineEarliestNextScheduledOpenTime2))));
                    }
                    SectionHeaderAdapter.SectionHeaderViewItem sectionHeaderViewItem = new SectionHeaderAdapter.SectionHeaderViewItem(10060, null, null, null, (String) pair.getFirst(), (String) pair.getSecond(), 14, null);
                    this.joinVirtualQueueHeaderViewItem = sectionHeaderViewItem;
                    this.items.add(sectionHeaderViewItem);
                    z3 = z;
                }
                this.items.add(new JoinVirtualQueueItemAdapter.JoinVirtualQueueViewItem(iQueue5));
                arrayList.add(iQueue5);
            } else {
                z = z2;
            }
            i7++;
            z2 = z;
            i = 2;
        }
        boolean z4 = z2;
        if (!arrayList3.isEmpty()) {
            if (!this.items.isEmpty() && (CollectionsKt.last(this.items) instanceof JoinVirtualQueueItemAdapter.JoinVirtualQueueViewItem)) {
                Object objLast = CollectionsKt.last(this.items);
                Intrinsics.checkNotNull(objLast, "null cannot be cast to non-null type com.disney.wdpro.recommender.ui.join_vq.JoinVirtualQueueItemAdapter.JoinVirtualQueueViewItem");
                ((JoinVirtualQueueItemAdapter.JoinVirtualQueueViewItem) objLast).setShouldHideBottomDivider(false);
            }
            this.items.add(this.joinVirtualQueueStandbyHeaderViewItem);
        }
        for (IQueue iQueue6 : arrayList3) {
            this.items.add(new JoinVirtualQueueStandbyItemAdapter.JoinVirtualQueueStandbyViewItem(iQueue6));
            arrayList2.add(iQueue6);
        }
        this.filterItems = new Pair<>(arrayList, arrayList2);
        if (!arrayList3.isEmpty() && arrayList.isEmpty()) {
            this.headerStringAnalytics.append("go time no available VQs");
        } else if (arrayList3.isEmpty() && arrayList.isEmpty()) {
            this.headerStringAnalytics.append("No Vqs No Standby");
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            return false;
        }
        dataSetChanged();
        return z4;
    }

    public final void updateQueueItem() {
        Object objE = this.delegateAdapters.e(JoinVirtualQueueItemAdapter.VIEW_TYPE);
        JoinVirtualQueueItemAdapter joinVirtualQueueItemAdapter = objE instanceof JoinVirtualQueueItemAdapter ? (JoinVirtualQueueItemAdapter) objE : null;
        if (joinVirtualQueueItemAdapter != null) {
            joinVirtualQueueItemAdapter.setLoadingQueueId(null);
        }
    }
}
