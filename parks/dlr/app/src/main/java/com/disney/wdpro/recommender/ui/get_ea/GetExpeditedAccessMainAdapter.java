package com.disney.wdpro.recommender.ui.get_ea;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import androidx.collection.m1;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.core.di.RecommenderComponentProvider;
import com.disney.wdpro.recommender.core.interfaces.GetExpeditedAccessActions;
import com.disney.wdpro.recommender.core.manager.FacilityManager;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.services.model.IEAExperience;
import com.disney.wdpro.recommender.services.model.NextAvailEAExperience;
import com.disney.wdpro.recommender.ui.common.SectionHeaderAdapter;
import com.disney.wdpro.recommender.ui.common.StubDelegateAdapter;
import com.disney.wdpro.recommender.ui.sticky_headers.ViewTypeStickyHeaderDelegateAdapter;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.sticky_header.l;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010!\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u00032\u00020\u0004B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010 J\u001f\u0010#\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010 J\u0017\u0010$\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020&2\u0006\u0010\u001e\u001a\u00020\u000fH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u000fH\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000fH\u0016¢\u0006\u0004\b+\u0010*J\u0017\u0010,\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u000fH\u0016¢\u0006\u0004\b,\u0010%J+\u00101\u001a\u00020\u000b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-2\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-¢\u0006\u0004\b1\u00102J+\u00104\u001a\u00020\u000b2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002030-2\u000e\u00100\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010-¢\u0006\u0004\b4\u00105J+\u00104\u001a\u00020\u000b2\f\u0010/\u001a\b\u0012\u0004\u0012\u0002030-2\u000e\u00106\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010-¢\u0006\u0004\b4\u00107J\u000f\u00108\u001a\u00020\u000bH\u0007¢\u0006\u0004\b8\u0010\rJ\u0015\u00109\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000f¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000f¢\u0006\u0004\b;\u0010:J\u0015\u0010<\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000f¢\u0006\u0004\b<\u0010:J\u001d\u0010?\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020\u000f2\u0006\u0010>\u001a\u00020\u000f¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010AR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010BR\u0014\u0010C\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR.\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00110E8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bF\u0010G\u0012\u0004\bL\u0010\r\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010N\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010U\u001a\u00020T8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010`\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010aR\u0014\u0010c\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010aR\u0014\u0010d\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010a¨\u0006e"}, d2 = {"Lcom/disney/wdpro/recommender/ui/get_ea/GetExpeditedAccessMainAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/disney/wdpro/support/sticky_header/l;", "Lcom/disney/wdpro/recommender/ui/get_ea/GetExpeditedAccessItemActions;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/recommender/core/interfaces/GetExpeditedAccessActions;", "actions", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/recommender/core/interfaces/GetExpeditedAccessActions;)V", "", "initEADelegateAdapters", "()V", "initGeniePlusEADelegateAdapters", "", "viewType", "Lcom/disney/wdpro/commons/adapter/g;", "getStickyHeaderItem", "(I)Lcom/disney/wdpro/commons/adapter/g;", "", "facilityId", "getExpeditedAccessItemSelected", "(Ljava/lang/String;)V", "getFlexExpeditedAccessItemSelected", "Landroid/view/ViewGroup;", "parent", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$g0;", "holder", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$g0;I)V", "viewHolder", "onBindStickyHeaderViewHolder", "onBindHeaderViewHolder", "getHeaderType", "(I)I", "", "isHeader", "(I)Z", "getNextHeaderOffset", "()I", "getItemCount", "getItemViewType", "", "Lcom/disney/wdpro/recommender/services/model/IEAExperience;", "availableEAExperiences", "unavailableEAExperiences", "setEAExperiences", "([Lcom/disney/wdpro/recommender/services/model/IEAExperience;[Lcom/disney/wdpro/recommender/services/model/IEAExperience;)V", "Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;", "setGeniePlusEAExperiences", "([Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;[Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;)V", "unavailableEAExperienceFacilityIds", "([Lcom/disney/wdpro/recommender/services/model/NextAvailEAExperience;[Ljava/lang/String;)V", "dataSetChanged", "itemChanged", "(I)V", "itemRemoved", "itemInserted", "fromPosition", "toPosition", "itemMoved", "(II)V", "Landroid/content/Context;", "Lcom/disney/wdpro/recommender/core/interfaces/GetExpeditedAccessActions;", "nextHeaderOffset", "I", "", "items", "Ljava/util/List;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getItems$annotations", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "themer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "getThemer", "()Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "setThemer", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "facilityManager", "Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "getFacilityManager", "()Lcom/disney/wdpro/recommender/core/manager/FacilityManager;", "setFacilityManager", "(Lcom/disney/wdpro/recommender/core/manager/FacilityManager;)V", "Landroidx/collection/m1;", "", "delegateAdapters", "Landroidx/collection/m1;", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "getExpeditedAccessHeaderViewItem", "Lcom/disney/wdpro/recommender/ui/common/SectionHeaderAdapter$SectionHeaderViewItem;", "getExpeditedAccessStandbyHeaderViewItem", "getFlexExpeditedAccessHeaderViewItem", "getFlexExpeditedAccessStandbyHeaderViewItem", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGetExpeditedAccessMainAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GetExpeditedAccessMainAdapter.kt\ncom/disney/wdpro/recommender/ui/get_ea/GetExpeditedAccessMainAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,403:1\n360#2,7:404\n360#2,7:411\n11561#3:418\n11896#3,3:419\n6271#3,2:424\n13805#3,2:426\n11561#3:428\n11896#3,3:429\n6271#3,2:434\n13805#3,2:436\n11561#3:438\n11896#3,3:439\n6271#3,2:444\n13805#3,2:446\n11561#3:448\n11896#3,3:449\n6271#3,2:454\n13805#3,2:456\n11561#3:458\n11896#3,3:459\n6271#3,2:464\n13805#3,2:466\n6271#3,2:470\n13805#3,2:472\n37#4,2:422\n37#4,2:432\n37#4,2:442\n37#4,2:452\n37#4,2:462\n37#4,2:468\n*S KotlinDebug\n*F\n+ 1 GetExpeditedAccessMainAdapter.kt\ncom/disney/wdpro/recommender/ui/get_ea/GetExpeditedAccessMainAdapter\n*L\n189#1:404,7\n190#1:411,7\n227#1:418\n227#1:419,3\n231#1:424,2\n232#1:426,2\n248#1:428\n248#1:429,3\n252#1:434,2\n253#1:436,2\n280#1:438\n280#1:439,3\n284#1:444,2\n285#1:446,2\n301#1:448\n301#1:449,3\n305#1:454,2\n306#1:456,2\n332#1:458\n332#1:459,3\n336#1:464,2\n340#1:466,2\n367#1:470,2\n368#1:472,2\n230#1:422,2\n251#1:432,2\n283#1:442,2\n304#1:452,2\n335#1:462,2\n366#1:468,2\n*E\n"})
public final class GetExpeditedAccessMainAdapter extends RecyclerView.h<RecyclerView.g0> implements l<RecyclerView.g0>, GetExpeditedAccessItemActions {
    public static final int $stable = 8;

    @NotNull
    private final GetExpeditedAccessActions actions;

    @NotNull
    private final Context context;

    @NotNull
    private final m1<Object> delegateAdapters;

    @Inject
    public FacilityManager facilityManager;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem getExpeditedAccessHeaderViewItem;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem getExpeditedAccessStandbyHeaderViewItem;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem getFlexExpeditedAccessHeaderViewItem;

    @NotNull
    private final SectionHeaderAdapter.SectionHeaderViewItem getFlexExpeditedAccessStandbyHeaderViewItem;

    @NotNull
    private List<g> items;
    private final int nextHeaderOffset;

    @Inject
    public RecommenderThemer themer;

    public GetExpeditedAccessMainAdapter(@NotNull Context context, @NotNull GetExpeditedAccessActions getExpeditedAccessActions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(getExpeditedAccessActions, "actions");
        this.context = context;
        this.actions = getExpeditedAccessActions;
        this.nextHeaderOffset = context.getResources().getDimensionPixelOffset(R.dimen.recommender_shadow_height) + context.getResources().getDimensionPixelOffset(R.dimen.recommender_hr_height);
        this.items = new ArrayList();
        this.delegateAdapters = new m1<>(0, 1, (DefaultConstructorMarker) null);
        this.getExpeditedAccessHeaderViewItem = new SectionHeaderAdapter.SectionHeaderViewItem(10070, MerlinStringType.GetExpeditedAccessHeaderTitle, null, MerlinStringType.GetExpeditedAccessHeaderDescription, null, null, 52, null);
        this.getExpeditedAccessStandbyHeaderViewItem = new SectionHeaderAdapter.SectionHeaderViewItem(10072, MerlinStringType.GetExpeditedAccessStandbyHeaderTitle, null, MerlinStringType.GetExpeditedAccessStandbyHeaderDescription, null, null, 52, null);
        this.getFlexExpeditedAccessHeaderViewItem = new SectionHeaderAdapter.SectionHeaderViewItem(10074, MerlinStringType.GetFlexExpeditedAccessHeaderTitle, null, MerlinStringType.GetFlexExpeditedAccessHeaderDescription, null, null, 52, null);
        this.getFlexExpeditedAccessStandbyHeaderViewItem = new SectionHeaderAdapter.SectionHeaderViewItem(10075, MerlinStringType.GetFlexExpeditedAccessStandbyHeaderTitle, null, MerlinStringType.GetFlexExpeditedAccessStandbyHeaderDescription, null, null, 52, null);
        RecommenderComponentProvider applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.recommender.core.di.RecommenderComponentProvider");
        applicationContext.getRecommenderComponent().inject(this);
    }

    public static /* synthetic */ void getItems$annotations() {
    }

    private final g getStickyHeaderItem(int viewType) {
        if (viewType == this.getExpeditedAccessHeaderViewItem.getViewType()) {
            return this.getExpeditedAccessHeaderViewItem;
        }
        if (viewType == this.getExpeditedAccessStandbyHeaderViewItem.getViewType()) {
            return this.getExpeditedAccessStandbyHeaderViewItem;
        }
        if (viewType == this.getFlexExpeditedAccessHeaderViewItem.getViewType()) {
            return this.getFlexExpeditedAccessHeaderViewItem;
        }
        if (viewType == this.getFlexExpeditedAccessStandbyHeaderViewItem.getViewType()) {
            return this.getFlexExpeditedAccessStandbyHeaderViewItem;
        }
        return null;
    }

    private final void initEADelegateAdapters() {
        this.delegateAdapters.b();
        this.delegateAdapters.k(StubDelegateAdapter.VIEW_TYPE, new StubDelegateAdapter(this.context));
        this.delegateAdapters.k(this.getExpeditedAccessHeaderViewItem.getViewType(), new SectionHeaderAdapter(getThemer()));
        this.delegateAdapters.k(10071, new GetExpeditedAccessItemAdapter(this.context, this));
        this.delegateAdapters.k(this.getExpeditedAccessStandbyHeaderViewItem.getViewType(), new SectionHeaderAdapter(getThemer()));
        this.delegateAdapters.k(GetExpeditedAccessStandbyItemAdapter.VIEW_TYPE, new GetExpeditedAccessStandbyItemAdapter(this.context));
    }

    private final void initGeniePlusEADelegateAdapters() {
        this.delegateAdapters.b();
        this.delegateAdapters.k(this.getFlexExpeditedAccessHeaderViewItem.getViewType(), new SectionHeaderAdapter(getThemer()));
        this.delegateAdapters.k(GetFlexExpeditedAccessItemAdapter.VIEW_TYPE, new GetFlexExpeditedAccessItemAdapter(this.context, this));
        this.delegateAdapters.k(this.getFlexExpeditedAccessStandbyHeaderViewItem.getViewType(), new SectionHeaderAdapter(getThemer()));
        this.delegateAdapters.k(GetFlexExpeditedAccessStandbyItemAdapter.VIEW_TYPE, new GetFlexExpeditedAccessStandbyItemAdapter(this.context));
    }

    @SuppressLint({"NotifyDataSetChanged"})
    public final void dataSetChanged() {
        notifyDataSetChanged();
    }

    @Override // com.disney.wdpro.recommender.ui.get_ea.GetExpeditedAccessItemActions
    public void getExpeditedAccessItemSelected(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        this.actions.navigateToExpeditedAccess(facilityId);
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

    @Override // com.disney.wdpro.recommender.ui.get_ea.GetExpeditedAccessItemActions
    public void getFlexExpeditedAccessItemSelected(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        this.actions.navigateToFlexExpeditedAccess(facilityId);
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
            if (it.next().getViewType() == this.getExpeditedAccessHeaderViewItem.getViewType()) {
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
            if (it2.next().getViewType() == this.getExpeditedAccessStandbyHeaderViewItem.getViewType()) {
                break;
            }
            i++;
        }
        if (i == -1 || position < i) {
            return (i2 == -1 || position < i2) ? -1 : 10070;
        }
        return 10072;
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
            ((c) objE).onBindViewHolder(holder, gVar);
        }
    }

    @NotNull
    public RecyclerView.g0 onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object objE = this.delegateAdapters.e(viewType);
        Intrinsics.checkNotNull(objE, "null cannot be cast to non-null type com.disney.wdpro.commons.adapter.DelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
        RecyclerView.g0 g0VarOnCreateViewHolder = ((c) objE).onCreateViewHolder(parent);
        Intrinsics.checkNotNullExpressionValue(g0VarOnCreateViewHolder, "onCreateViewHolder(...)");
        return g0VarOnCreateViewHolder;
    }

    public final void setEAExperiences(@NotNull IEAExperience[] availableEAExperiences, @Nullable IEAExperience[] unavailableEAExperiences) {
        IEAExperience iEAExperience;
        IEAExperience iEAExperience2;
        Intrinsics.checkNotNullParameter(availableEAExperiences, "availableEAExperiences");
        initEADelegateAdapters();
        this.items.clear();
        if (!(availableEAExperiences.length == 0)) {
            this.items.add(this.getExpeditedAccessHeaderViewItem);
            ArrayList arrayList = new ArrayList(availableEAExperiences.length);
            for (IEAExperience iEAExperience3 : availableEAExperiences) {
                arrayList.add(iEAExperience3.getFacilityId());
            }
            List facilities = getFacilityManager().getFacilities(arrayList);
            Facility[] facilityArr = facilities != null ? (Facility[]) facilities.toArray(new Facility[0]) : null;
            if (facilityArr != null && facilityArr.length > 1) {
                ArraysKt.sortWith(facilityArr, new Comparator() { // from class: com.disney.wdpro.recommender.ui.get_ea.GetExpeditedAccessMainAdapter$setEAExperiences$$inlined$sortBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        String name = ((Facility) t).getName();
                        if (name == null) {
                            name = "";
                        }
                        String name2 = ((Facility) t2).getName();
                        return ComparisonsKt.compareValues(name, name2 != null ? name2 : "");
                    }
                });
            }
            if (facilityArr != null) {
                for (Facility facility : facilityArr) {
                    int length = availableEAExperiences.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            iEAExperience2 = null;
                            break;
                        }
                        iEAExperience2 = availableEAExperiences[i];
                        if (Intrinsics.areEqual(iEAExperience2.getFacilityId(), facility.getId())) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (iEAExperience2 != null) {
                        this.items.add(new GetExpeditedAccessItemAdapter.GetExpeditedAccessViewItem(iEAExperience2, facility));
                    }
                }
            }
        }
        if (unavailableEAExperiences != null && unavailableEAExperiences.length != 0) {
            this.items.add(this.getExpeditedAccessStandbyHeaderViewItem);
            ArrayList arrayList2 = new ArrayList(unavailableEAExperiences.length);
            for (IEAExperience iEAExperience4 : unavailableEAExperiences) {
                arrayList2.add(iEAExperience4.getFacilityId());
            }
            List facilities2 = getFacilityManager().getFacilities(arrayList2);
            Facility[] facilityArr2 = facilities2 != null ? (Facility[]) facilities2.toArray(new Facility[0]) : null;
            if (facilityArr2 != null && facilityArr2.length > 1) {
                ArraysKt.sortWith(facilityArr2, new Comparator() { // from class: com.disney.wdpro.recommender.ui.get_ea.GetExpeditedAccessMainAdapter$setEAExperiences$$inlined$sortBy$2
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        String name = ((Facility) t).getName();
                        if (name == null) {
                            name = "";
                        }
                        String name2 = ((Facility) t2).getName();
                        return ComparisonsKt.compareValues(name, name2 != null ? name2 : "");
                    }
                });
            }
            if (facilityArr2 != null) {
                for (Facility facility2 : facilityArr2) {
                    int length2 = unavailableEAExperiences.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            iEAExperience = null;
                            break;
                        }
                        iEAExperience = unavailableEAExperiences[i2];
                        if (Intrinsics.areEqual(iEAExperience.getFacilityId(), facility2.getId())) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (iEAExperience != null) {
                        this.items.add(new GetExpeditedAccessStandbyItemAdapter.GetExpeditedAccessStandbyViewItem(iEAExperience, facility2));
                    }
                }
            }
        }
        dataSetChanged();
    }

    public final void setFacilityManager(@NotNull FacilityManager facilityManager) {
        Intrinsics.checkNotNullParameter(facilityManager, "<set-?>");
        this.facilityManager = facilityManager;
    }

    public final void setGeniePlusEAExperiences(@NotNull NextAvailEAExperience[] availableEAExperiences, @Nullable NextAvailEAExperience[] unavailableEAExperiences) {
        NextAvailEAExperience nextAvailEAExperience;
        NextAvailEAExperience nextAvailEAExperience2;
        Intrinsics.checkNotNullParameter(availableEAExperiences, "availableEAExperiences");
        initGeniePlusEADelegateAdapters();
        this.items.clear();
        if (!(availableEAExperiences.length == 0)) {
            this.items.add(this.getFlexExpeditedAccessHeaderViewItem);
            ArrayList arrayList = new ArrayList(availableEAExperiences.length);
            for (NextAvailEAExperience nextAvailEAExperience3 : availableEAExperiences) {
                arrayList.add(nextAvailEAExperience3.getFacilityId());
            }
            List facilities = getFacilityManager().getFacilities(arrayList);
            Facility[] facilityArr = facilities != null ? (Facility[]) facilities.toArray(new Facility[0]) : null;
            if (facilityArr != null && facilityArr.length > 1) {
                ArraysKt.sortWith(facilityArr, new Comparator() { // from class: com.disney.wdpro.recommender.ui.get_ea.GetExpeditedAccessMainAdapter$setGeniePlusEAExperiences$$inlined$sortBy$1
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        String name = ((Facility) t).getName();
                        if (name == null) {
                            name = "";
                        }
                        String name2 = ((Facility) t2).getName();
                        return ComparisonsKt.compareValues(name, name2 != null ? name2 : "");
                    }
                });
            }
            if (facilityArr != null) {
                for (Facility facility : facilityArr) {
                    int length = availableEAExperiences.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            nextAvailEAExperience2 = null;
                            break;
                        }
                        nextAvailEAExperience2 = availableEAExperiences[i];
                        if (Intrinsics.areEqual(nextAvailEAExperience2.getFacilityId(), facility.getId())) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (nextAvailEAExperience2 != null) {
                        this.items.add(new GetFlexExpeditedAccessItemAdapter.GetFlexExpeditedAccessViewItem(nextAvailEAExperience2, facility));
                    }
                }
            }
        }
        if (unavailableEAExperiences != null && unavailableEAExperiences.length != 0) {
            this.items.add(this.getFlexExpeditedAccessStandbyHeaderViewItem);
            ArrayList arrayList2 = new ArrayList(unavailableEAExperiences.length);
            for (NextAvailEAExperience nextAvailEAExperience4 : unavailableEAExperiences) {
                arrayList2.add(nextAvailEAExperience4.getFacilityId());
            }
            List facilities2 = getFacilityManager().getFacilities(arrayList2);
            Facility[] facilityArr2 = facilities2 != null ? (Facility[]) facilities2.toArray(new Facility[0]) : null;
            if (facilityArr2 != null && facilityArr2.length > 1) {
                ArraysKt.sortWith(facilityArr2, new Comparator() { // from class: com.disney.wdpro.recommender.ui.get_ea.GetExpeditedAccessMainAdapter$setGeniePlusEAExperiences$$inlined$sortBy$2
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        String name = ((Facility) t).getName();
                        if (name == null) {
                            name = "";
                        }
                        String name2 = ((Facility) t2).getName();
                        return ComparisonsKt.compareValues(name, name2 != null ? name2 : "");
                    }
                });
            }
            if (facilityArr2 != null) {
                for (Facility facility2 : facilityArr2) {
                    int length2 = unavailableEAExperiences.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length2) {
                            nextAvailEAExperience = null;
                            break;
                        }
                        nextAvailEAExperience = unavailableEAExperiences[i2];
                        if (Intrinsics.areEqual(nextAvailEAExperience.getFacilityId(), facility2.getId())) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (nextAvailEAExperience != null) {
                        this.items.add(new GetFlexExpeditedAccessStandbyItemAdapter.GetFlexExpeditedAccessStandbyViewItem(nextAvailEAExperience, facility2));
                    }
                }
            }
        }
        dataSetChanged();
    }

    public final void setItems(@NotNull List<g> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.items = list;
    }

    public final void setThemer(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "<set-?>");
        this.themer = recommenderThemer;
    }

    public final void setGeniePlusEAExperiences(@NotNull NextAvailEAExperience[] availableEAExperiences, @Nullable String[] unavailableEAExperienceFacilityIds) {
        NextAvailEAExperience nextAvailEAExperience;
        Intrinsics.checkNotNullParameter(availableEAExperiences, "availableEAExperiences");
        initGeniePlusEADelegateAdapters();
        this.items.clear();
        if (!(availableEAExperiences.length == 0)) {
            this.items.add(this.getFlexExpeditedAccessHeaderViewItem);
            ArrayList arrayList = new ArrayList(availableEAExperiences.length);
            for (NextAvailEAExperience nextAvailEAExperience2 : availableEAExperiences) {
                arrayList.add(nextAvailEAExperience2.getFacilityId());
            }
            List facilities = getFacilityManager().getFacilities(arrayList);
            Facility[] facilityArr = facilities != null ? (Facility[]) facilities.toArray(new Facility[0]) : null;
            if (facilityArr != null && facilityArr.length > 1) {
                ArraysKt.sortWith(facilityArr, new Comparator() { // from class: com.disney.wdpro.recommender.ui.get_ea.GetExpeditedAccessMainAdapter$setGeniePlusEAExperiences$$inlined$sortBy$3
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        String name = ((Facility) t).getName();
                        if (name == null) {
                            name = "";
                        }
                        String name2 = ((Facility) t2).getName();
                        return ComparisonsKt.compareValues(name, name2 != null ? name2 : "");
                    }
                });
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (facilityArr != null) {
                for (Facility facility : facilityArr) {
                    int length = availableEAExperiences.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            nextAvailEAExperience = null;
                            break;
                        }
                        nextAvailEAExperience = availableEAExperiences[i];
                        if (Intrinsics.areEqual(nextAvailEAExperience.getFacilityId(), facility.getId())) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (nextAvailEAExperience != null) {
                        if (Intrinsics.areEqual(nextAvailEAExperience.isMustDo(), Boolean.TRUE)) {
                            arrayList2.add(new GetFlexExpeditedAccessItemAdapter.GetFlexExpeditedAccessViewItem(nextAvailEAExperience, facility));
                        } else {
                            arrayList3.add(new GetFlexExpeditedAccessItemAdapter.GetFlexExpeditedAccessViewItem(nextAvailEAExperience, facility));
                        }
                    }
                }
            }
            this.items.addAll(arrayList2);
            this.items.addAll(arrayList3);
        }
        if (unavailableEAExperienceFacilityIds != null && unavailableEAExperienceFacilityIds.length != 0) {
            this.items.add(this.getFlexExpeditedAccessStandbyHeaderViewItem);
            List facilities2 = getFacilityManager().getFacilities(ArraysKt.toList(unavailableEAExperienceFacilityIds));
            Facility[] facilityArr2 = facilities2 != null ? (Facility[]) facilities2.toArray(new Facility[0]) : null;
            if (facilityArr2 != null && facilityArr2.length > 1) {
                ArraysKt.sortWith(facilityArr2, new Comparator() { // from class: com.disney.wdpro.recommender.ui.get_ea.GetExpeditedAccessMainAdapter$setGeniePlusEAExperiences$$inlined$sortBy$4
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        String name = ((Facility) t).getName();
                        if (name == null) {
                            name = "";
                        }
                        String name2 = ((Facility) t2).getName();
                        return ComparisonsKt.compareValues(name, name2 != null ? name2 : "");
                    }
                });
            }
            if (facilityArr2 != null) {
                for (Facility facility2 : facilityArr2) {
                    this.items.add(new GetFlexExpeditedAccessStandbyItemAdapter.GetFlexExpeditedAccessStandbyViewItem(null, facility2));
                }
            }
        }
        dataSetChanged();
    }
}
