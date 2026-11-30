package com.disney.wdpro.facilityui.fragments.detail;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.analytics.AnalyticsHelper;
import com.disney.wdpro.facility.model.ReserveEntriesModel;
import com.disney.wdpro.facilityui.FacilityNavigationEntriesProvider;
import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.databinding.FinderDetailActivityEntryLayoutBinding;
import com.disney.wdpro.facilityui.fragments.ActivityEntryItemAdapter;
import com.disney.wdpro.facilityui.fragments.FinderDetailNavigatorListener;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.util.FacilityAnalyticsHelperUtilsKt;
import com.disney.wdpro.facilityui.util.FinderUtils;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.HarmonyResource;
import com.disney.wdpro.support.exception.ExceptionHandler;
import com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter;
import com.google.common.collect.Maps;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002R\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0001:\u0001 B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0010\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001c\u0010\u0013\u001a\u00020\u00142\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0003H\u0016J\u001c\u0010\u0017\u001a\u00020\u00142\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0003H\u0016J \u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002J \u0010\u001e\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/ActivityEntryAdapter;", "Lcom/disney/wdpro/support/sticky_header/StickyHeaderDelegateAdapter;", "Lcom/disney/wdpro/facilityui/fragments/detail/ActivityEntryAdapter$ActivityEntryViewHolder;", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "navigationEntriesProvider", "Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;", "<init>", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;)V", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "getNavigationEntriesProvider", "()Lcom/disney/wdpro/facilityui/FacilityNavigationEntriesProvider;", "navigatorListener", "Lcom/disney/wdpro/facilityui/fragments/FinderDetailNavigatorListener;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "onBindStickyHeaderViewHolder", "", "holder", "viewModel", "onBindViewHolder", "trackActivityEntryItemClickEvent", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "ctaName", "", "deepLink", "extractValuesFromDeepLink", "Lkotlin/Pair;", "ActivityEntryViewHolder", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActivityEntryAdapter implements StickyHeaderDelegateAdapter<ActivityEntryViewHolder, FinderDetailViewModel> {
    private final AnalyticsHelper analyticsHelper;
    private final FacilityNavigationEntriesProvider navigationEntriesProvider;
    private FinderDetailNavigatorListener navigatorListener;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/facilityui/fragments/detail/ActivityEntryAdapter$ActivityEntryViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "layoutBinding", "Lcom/disney/wdpro/facilityui/databinding/FinderDetailActivityEntryLayoutBinding;", "<init>", "(Lcom/disney/wdpro/facilityui/fragments/detail/ActivityEntryAdapter;Lcom/disney/wdpro/facilityui/databinding/FinderDetailActivityEntryLayoutBinding;)V", "deepLinkInt", "", "bindingData", "", "viewModel", "Lcom/disney/wdpro/facilityui/fragments/detail/FinderDetailViewModel;", "initRecyclerView", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class ActivityEntryViewHolder extends RecyclerView.ViewHolder {
        private int deepLinkInt;
        private final FinderDetailActivityEntryLayoutBinding layoutBinding;
        final /* synthetic */ ActivityEntryAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ActivityEntryViewHolder(ActivityEntryAdapter activityEntryAdapter, FinderDetailActivityEntryLayoutBinding layoutBinding) {
            super(layoutBinding.getRoot());
            Intrinsics.checkNotNullParameter(layoutBinding, "layoutBinding");
            this.this$0 = activityEntryAdapter;
            this.layoutBinding = layoutBinding;
        }

        private final void initRecyclerView(FinderDetailActivityEntryLayoutBinding layoutBinding, final FinderDetailViewModel viewModel) {
            boolean zEquals = ACPUtils.getLanguage().equals(HarmonyResource.LanguageType.EN.getLanguage());
            List<ReserveEntriesModel> reserveEntries = viewModel.getReserveEntries();
            Intrinsics.checkNotNullExpressionValue(reserveEntries, "getReserveEntries(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : reserveEntries) {
                ReserveEntriesModel reserveEntriesModel = (ReserveEntriesModel) obj;
                String titleEn = zEquals ? reserveEntriesModel.getTitleEn() : reserveEntriesModel.getTitleZh();
                if (reserveEntriesModel.isActiveToggle() && !TextUtils.isEmpty(titleEn) && !TextUtils.isEmpty(reserveEntriesModel.getThumbnailUrl()) && !TextUtils.isEmpty(reserveEntriesModel.getRoutPath())) {
                    arrayList.add(obj);
                }
            }
            RecyclerView recyclerView = layoutBinding.recyclerView;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
            RecyclerView.LayoutManager gridLayoutManager = arrayList.size() > 1 ? new GridLayoutManager(recyclerView.getContext(), 2) : new LinearLayoutManager(recyclerView.getContext(), 1, false);
            ActivityEntryItemAdapter activityEntryItemAdapter = new ActivityEntryItemAdapter(arrayList, zEquals);
            final ActivityEntryAdapter activityEntryAdapter = this.this$0;
            activityEntryItemAdapter.setOnItemClickListener(new ActivityEntryItemAdapter.OnItemClickListener() { // from class: com.disney.wdpro.facilityui.fragments.detail.ActivityEntryAdapter$ActivityEntryViewHolder$initRecyclerView$1
                @Override // com.disney.wdpro.facilityui.fragments.ActivityEntryItemAdapter.OnItemClickListener
                public void itemClick(ReserveEntriesModel itemModel) {
                    Intrinsics.checkNotNullParameter(itemModel, "itemModel");
                    FinderUtils finderUtils = FinderUtils.INSTANCE;
                    String routPath = itemModel.getRoutPath();
                    if (routPath == null) {
                        routPath = "";
                    }
                    String strDecodeDeepLink = finderUtils.decodeDeepLink(routPath);
                    if (TextUtils.isEmpty(strDecodeDeepLink)) {
                        return;
                    }
                    FinderDetailNavigatorListener finderDetailNavigatorListener = activityEntryAdapter.navigatorListener;
                    if (finderDetailNavigatorListener != null) {
                        finderDetailNavigatorListener.navigator(activityEntryAdapter.getNavigationEntriesProvider().getDeepLinkNavigationEntry(strDecodeDeepLink));
                    }
                    ActivityEntryAdapter activityEntryAdapter2 = activityEntryAdapter;
                    FinderItem finderItem = viewModel.getFinderItem();
                    Intrinsics.checkNotNullExpressionValue(finderItem, "getFinderItem(...)");
                    String titleEn2 = itemModel.getTitleEn();
                    Intrinsics.checkNotNullExpressionValue(titleEn2, "getTitleEn(...)");
                    activityEntryAdapter2.trackActivityEntryItemClickEvent(finderItem, titleEn2, strDecodeDeepLink);
                }
            });
            recyclerView.setLayoutManager(gridLayoutManager);
            recyclerView.setAdapter(activityEntryItemAdapter);
        }

        public final void bindingData(FinderDetailViewModel viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            initRecyclerView(this.layoutBinding, viewModel);
        }
    }

    @Inject
    public ActivityEntryAdapter(AnalyticsHelper analyticsHelper, FacilityNavigationEntriesProvider navigationEntriesProvider) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        Intrinsics.checkNotNullParameter(navigationEntriesProvider, "navigationEntriesProvider");
        this.analyticsHelper = analyticsHelper;
        this.navigationEntriesProvider = navigationEntriesProvider;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:37:0x008e  */
    private final Pair extractValuesFromDeepLink(String deepLink) {
        String strSubstringAfter$default;
        String strSubstringAfter$default2;
        List listSplit$default;
        Object next;
        List listSplit$default2;
        Object next2;
        try {
            URI uri = new URI(StringsKt.substringAfter$default(deepLink, "url=", (String) null, 2, (Object) null));
            String query = uri.getQuery();
            if (query == null || (listSplit$default2 = StringsKt.split$default((CharSequence) query, new String[]{"&"}, false, 0, 6, (Object) null)) == null) {
                strSubstringAfter$default = null;
            } else {
                Iterator it = listSplit$default2.iterator();
                do {
                    if (!it.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it.next();
                } while (!StringsKt.startsWith$default((String) next2, "activityId=", false, 2, (Object) null));
                String str = (String) next2;
                if (str != null) {
                    strSubstringAfter$default = StringsKt.substringAfter$default(str, "activityId=", (String) null, 2, (Object) null);
                } else {
                    strSubstringAfter$default = null;
                }
            }
            String query2 = uri.getQuery();
            if (query2 == null || (listSplit$default = StringsKt.split$default((CharSequence) query2, new String[]{"&"}, false, 0, 6, (Object) null)) == null) {
                strSubstringAfter$default2 = null;
            } else {
                Iterator it2 = listSplit$default.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!StringsKt.startsWith$default((String) next, "activityCategory=", false, 2, (Object) null));
                String str2 = (String) next;
                if (str2 != null) {
                    strSubstringAfter$default2 = StringsKt.substringAfter$default(str2, "activityCategory=", (String) null, 2, (Object) null);
                } else {
                    strSubstringAfter$default2 = null;
                }
            }
            return new Pair(strSubstringAfter$default, strSubstringAfter$default2);
        } catch (Exception e) {
            ExceptionHandler.normal(e).handleException();
            return new Pair(null, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackActivityEntryItemClickEvent(FinderItem finderItem, String ctaName, String deepLink) {
        String str = (String) extractValuesFromDeepLink(deepLink).getFirst();
        if (str == null) {
            str = "";
        }
        String str2 = (String) extractValuesFromDeepLink(deepLink).getSecond();
        String str3 = str2 != null ? str2 : "";
        AnalyticsHelper analyticsHelper = this.analyticsHelper;
        Map.Entry entryImmutableEntry = Maps.immutableEntry("cta_name", ctaName);
        FinderAnalyticsConstants finderAnalyticsConstants = FinderAnalyticsConstants.INSTANCE;
        String type = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        String id = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Map.Entry entryImmutableEntry2 = Maps.immutableEntry("page_name", finderAnalyticsConstants.buildFinderDetailPageName(type, FacilityAnalyticsHelperUtilsKt.splitFacilityId(id)));
        String id2 = finderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        Map.Entry entryImmutableEntry3 = Maps.immutableEntry("facility_id", FacilityAnalyticsHelperUtilsKt.splitFacilityId(id2));
        Map.Entry entryImmutableEntry4 = Maps.immutableEntry("entity_type", FacilityAnalyticsHelperUtilsKt.formatEntityType(finderItem.getType().getType()));
        Map.Entry entryImmutableEntry5 = Maps.immutableEntry("activity_id", str);
        Map.Entry entryImmutableEntry6 = Maps.immutableEntry(FinderAnalyticsConstants.ACTIVITY_ENTRY_ACTIVITY_CATEGORY, str3);
        Map.Entry entryImmutableEntry7 = Maps.immutableEntry(FinderAnalyticsConstants.ACTIVITY_ENTRY_ACTIVITY_NAME, ctaName);
        String type2 = finderItem.getType().getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        analyticsHelper.trackEvent("cta_click", entryImmutableEntry, entryImmutableEntry2, entryImmutableEntry3, entryImmutableEntry4, entryImmutableEntry5, entryImmutableEntry6, entryImmutableEntry7, Maps.immutableEntry("screen_type", finderAnalyticsConstants.buildFinderDetailScreenType(type2)));
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    public final FacilityNavigationEntriesProvider getNavigationEntriesProvider() {
        return this.navigationEntriesProvider;
    }

    @Override // com.disney.wdpro.support.sticky_header.StickyHeaderDelegateAdapter
    public void onBindStickyHeaderViewHolder(ActivityEntryViewHolder holder, FinderDetailViewModel viewModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        onBindViewHolder(holder, viewModel);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public void onBindViewHolder(ActivityEntryViewHolder holder, FinderDetailViewModel viewModel) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        holder.bindingData(viewModel);
    }

    @Override // com.disney.wdpro.commons.adapter.DelegateAdapter
    public ActivityEntryViewHolder onCreateViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Object context = parent.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.disney.wdpro.facilityui.fragments.FinderDetailNavigatorListener");
        this.navigatorListener = (FinderDetailNavigatorListener) context;
        FinderDetailActivityEntryLayoutBinding finderDetailActivityEntryLayoutBindingInflate = FinderDetailActivityEntryLayoutBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(finderDetailActivityEntryLayoutBindingInflate, "inflate(...)");
        return new ActivityEntryViewHolder(this, finderDetailActivityEntryLayoutBindingInflate);
    }
}
