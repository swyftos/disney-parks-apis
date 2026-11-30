package com.disney.wdpro.sag.store_list_uplift.monitoring;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.common.ext.ScanAndGoExtensionsKt;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.CurrentStoreSectionModel;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.NeedHelpItemModel;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.NeedHelpSectionModel;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreCardModel;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreenModel;
import com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreSection;
import com.disney.wdpro.sag.util.FacilityUtils;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Singleton
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u0000 52\u00020\u0001:\u00015B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00072\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010\"\u001a\u00020\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001fH\u0002¢\u0006\u0004\b\"\u0010#J/\u0010&\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010)\u001a\u00020(¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\r2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\r¢\u0006\u0004\b.\u0010/J-\u00101\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u00100\u001a\u00020(¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\r¢\u0006\u0004\b3\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00104¨\u00066"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/monitoring/StoreListUpliftAnalyticsHelper;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "", "", "createAnalyticsMap", "()Ljava/util/Map;", "state", "", "context", "", "trackState", "(Ljava/lang/String;Ljava/util/Map;)V", "action", "trackAction", "", "moduleOrder", "sectionName", "storeName", "formatStoreEntry", "(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListScreenModel;", "screenModel", "storeId", "buildSelectedStoreAnalyticsEntry", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListScreenModel;Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/CurrentStoreSectionModel;", "currentStore", "", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreSection;", "sections", "countTotalStores", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/CurrentStoreSectionModel;Ljava/util/List;)I", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpSectionModel;", "needHelp", "buildStoreListAnalyticsString", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/CurrentStoreSectionModel;Ljava/util/List;Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpSectionModel;)Ljava/lang/String;", "", "expanded", "trackStateStoreListUplift", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListScreenModel;Z)V", "trackActionStoreListExpandCollapse", "(Z)V", "trackActionStoreListClose", "()V", "isButtonClick", "trackActionModuleClick", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/StoreListScreenModel;Ljava/lang/String;Ljava/lang/String;Z)V", "trackActionPurchaseHistory", "Lcom/disney/wdpro/analytics/k;", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStoreListUpliftAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StoreListUpliftAnalyticsHelper.kt\ncom/disney/wdpro/sag/store_list_uplift/monitoring/StoreListUpliftAnalyticsHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,259:1\n1869#2:260\n1869#2,2:261\n1870#2:263\n1869#2:265\n1869#2,2:266\n1870#2:268\n1869#2,2:269\n1#3:264\n*S KotlinDebug\n*F\n+ 1 StoreListUpliftAnalyticsHelper.kt\ncom/disney/wdpro/sag/store_list_uplift/monitoring/StoreListUpliftAnalyticsHelper\n*L\n173#1:260\n174#1:261,2\n173#1:263\n207#1:265\n208#1:266,2\n207#1:268\n214#1:269,2\n*E\n"})
public final class StoreListUpliftAnalyticsHelper {

    @NotNull
    private static final String ANALYTICS_ACTION_LOCATION_COLLAPSE = "LocationCollapse";

    @NotNull
    private static final String ANALYTICS_ACTION_LOCATION_EXPAND = "LocationExpand";

    @NotNull
    private static final String ANALYTICS_ACTION_MODULE_CLICK = "ModuleClick";

    @NotNull
    private static final String ANALYTICS_ACTION_PURCHASE_HISTORY = "ViewPurchaseHistory";

    @NotNull
    private static final String ANALYTICS_ACTION_STORE_LIST_CLOSE = "Close";

    @NotNull
    private static final String ANALYTICS_KEY_LINK_CATEGORY = "link.category";

    @NotNull
    private static final String ANALYTICS_KEY_LINK_TYPE = "link.type";

    @NotNull
    private static final String ANALYTICS_KEY_LOCATION = "location";

    @NotNull
    private static final String ANALYTICS_KEY_ONESOURCE_ID = "onesourceid";

    @NotNull
    private static final String ANALYTICS_KEY_PAGE_DETAIL_NAME = "page.detailname";

    @NotNull
    private static final String ANALYTICS_KEY_PARK = "park";

    @NotNull
    private static final String ANALYTICS_KEY_SEARCH_RESULTS = "search.results";

    @NotNull
    private static final String ANALYTICS_KEY_STORES_LIST = "s.list1";

    @NotNull
    private static final String ANALYTICS_STATE_STORE_LIST = "content/shop/selectstore";

    @NotNull
    private static final String ANALYTICS_VALUE_ALL = "All";

    @NotNull
    private static final String ANALYTICS_VALUE_NEED_HELP = "NeedHelp";

    @NotNull
    private static final String ANALYTICS_VALUE_PRIMARY_BUTTON = "PrimaryButton";

    @NotNull
    private static final String ANALYTICS_VALUE_SHOP_IN_STORE = "ShopInStore";

    @NotNull
    private static final String ANALYTICS_VALUE_TILE_AREA = "TileArea";

    @NotNull
    private static final String ANALYTICS_VALUE_YOURE_HERE = "YoureHere";

    @NotNull
    private static final String TAG = "StoreListUpliftAnalytics";

    @NotNull
    private final k analyticsHelper;
    public static final int $stable = 8;

    @NotNull
    private static final Regex ANALYTICS_SPECIAL_CHARS_REGEX = new Regex("[\\p{P}\\p{S}&&[^.]]+");

    @Inject
    public StoreListUpliftAnalyticsHelper(@NotNull k kVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        this.analyticsHelper = kVar;
    }

    private final String buildSelectedStoreAnalyticsEntry(StoreListScreenModel screenModel, String storeId) {
        CurrentStoreSectionModel currentStore = screenModel.getCurrentStore();
        int i = 1;
        if (currentStore != null) {
            if (Intrinsics.areEqual(currentStore.getStore().getStoreId(), storeId)) {
                return formatStoreEntry(1, ANALYTICS_VALUE_YOURE_HERE, currentStore.getStore().getStoreName());
            }
            i = 2;
        }
        for (StoreSection storeSection : screenModel.getSections()) {
            for (StoreCardModel storeCardModel : storeSection.getStores()) {
                if (Intrinsics.areEqual(storeCardModel.getStoreId(), storeId)) {
                    return formatStoreEntry(i, storeSection.getTitle(), storeCardModel.getStoreName());
                }
                i++;
            }
        }
        return "";
    }

    private final String buildStoreListAnalyticsString(CurrentStoreSectionModel currentStore, List<StoreSection> sections, NeedHelpSectionModel needHelp) {
        int i;
        ArrayList arrayList = new ArrayList();
        if (currentStore != null) {
            arrayList.add(formatStoreEntry(1, ANALYTICS_VALUE_YOURE_HERE, currentStore.getStore().getStoreName()));
            i = 2;
        } else {
            i = 1;
        }
        for (StoreSection storeSection : sections) {
            Iterator<T> it = storeSection.getStores().iterator();
            while (it.hasNext()) {
                arrayList.add(formatStoreEntry(i, storeSection.getTitle(), ((StoreCardModel) it.next()).getStoreName()));
                i++;
            }
        }
        Iterator<T> it2 = needHelp.getItems().iterator();
        while (it2.hasNext()) {
            arrayList.add(formatStoreEntry(i, ANALYTICS_VALUE_NEED_HELP, ((NeedHelpItemModel) it2.next()).getLabel()));
            i++;
        }
        return CollectionsKt.joinToString$default(arrayList, ScanAndGoConstantsKt.COMMA_SEPARATOR_NO_SPACE, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    private final int countTotalStores(CurrentStoreSectionModel currentStore, List<StoreSection> sections) {
        int size = 0;
        int i = currentStore != null ? 1 : 0;
        Iterator<T> it = sections.iterator();
        while (it.hasNext()) {
            size += ((StoreSection) it.next()).getStores().size();
        }
        return i + size;
    }

    private final Map<String, String> createAnalyticsMap() {
        Map<String, String> mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNullExpressionValue(mapR, "getDefaultContext(...)");
        return mapR;
    }

    private final String formatStoreEntry(int moduleOrder, String sectionName, String storeName) {
        Regex regex = ANALYTICS_SPECIAL_CHARS_REGEX;
        return moduleOrder + ScanAndGoConstantsKt.COLON_CHARACTER + y.j(ScanAndGoExtensionsKt.removeSpecialCharacters(sectionName, regex)) + ScanAndGoConstantsKt.COLON_CHARACTER + y.j(ScanAndGoExtensionsKt.removeSpecialCharacters(storeName, regex)) + ":All";
    }

    private final void trackAction(String action, Map<String, String> context) {
        this.analyticsHelper.b(action, context);
        Objects.toString(context);
    }

    private final void trackState(String state, Map<String, String> context) {
        this.analyticsHelper.d(state, TAG, context);
        Objects.toString(context);
    }

    public static /* synthetic */ void trackStateStoreListUplift$default(StoreListUpliftAnalyticsHelper storeListUpliftAnalyticsHelper, StoreListScreenModel storeListScreenModel, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        storeListUpliftAnalyticsHelper.trackStateStoreListUplift(storeListScreenModel, z);
    }

    public final void trackActionModuleClick(@NotNull StoreListScreenModel screenModel, @NotNull String storeId, @NotNull String storeName, boolean isButtonClick) {
        String str;
        String strJ;
        StoreCardModel store;
        String buttonLabel;
        String strRemoveSpecialCharacters;
        Intrinsics.checkNotNullParameter(screenModel, "screenModel");
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put(ANALYTICS_KEY_STORES_LIST, buildSelectedStoreAnalyticsEntry(screenModel, storeId));
        if (isButtonClick) {
            CurrentStoreSectionModel currentStore = screenModel.getCurrentStore();
            if (currentStore == null || (store = currentStore.getStore()) == null || (buttonLabel = store.getButtonLabel()) == null || (strRemoveSpecialCharacters = ScanAndGoExtensionsKt.removeSpecialCharacters(buttonLabel, ANALYTICS_SPECIAL_CHARS_REGEX)) == null || (strJ = y.j(strRemoveSpecialCharacters)) == null) {
                strJ = "";
            }
            str = "PrimaryButton:" + strJ;
        } else {
            str = "TileArea:";
        }
        mapCreateAnalyticsMap.put(ANALYTICS_KEY_LINK_TYPE, str);
        mapCreateAnalyticsMap.put("link.category", ANALYTICS_VALUE_SHOP_IN_STORE);
        mapCreateAnalyticsMap.put("onesourceid", FacilityUtils.INSTANCE.getOneSourceId(storeId));
        mapCreateAnalyticsMap.put("page.detailname", storeName);
        trackAction(ANALYTICS_ACTION_MODULE_CLICK, mapCreateAnalyticsMap);
    }

    public final void trackActionPurchaseHistory() {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put("link.category", ANALYTICS_VALUE_SHOP_IN_STORE);
        trackAction(ANALYTICS_ACTION_PURCHASE_HISTORY, MapsKt.toMap(mapCreateAnalyticsMap));
    }

    public final void trackActionStoreListClose() {
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put("link.category", ANALYTICS_VALUE_SHOP_IN_STORE);
        trackAction("Close", MapsKt.toMap(mapCreateAnalyticsMap));
    }

    public final void trackActionStoreListExpandCollapse(boolean expanded) {
        String str = expanded ? ANALYTICS_ACTION_LOCATION_EXPAND : ANALYTICS_ACTION_LOCATION_COLLAPSE;
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        mapCreateAnalyticsMap.put("link.category", ANALYTICS_VALUE_SHOP_IN_STORE);
        trackAction(str, MapsKt.toMap(mapCreateAnalyticsMap));
    }

    public final void trackStateStoreListUplift(@NotNull StoreListScreenModel screenModel, boolean expanded) {
        Intrinsics.checkNotNullParameter(screenModel, "screenModel");
        Map<String, String> mapCreateAnalyticsMap = createAnalyticsMap();
        List<StoreSection> sections = expanded ? screenModel.getSections() : CollectionsKt.take(screenModel.getSections(), 1);
        mapCreateAnalyticsMap.put(ANALYTICS_KEY_SEARCH_RESULTS, String.valueOf(countTotalStores(screenModel.getCurrentStore(), sections)));
        CurrentStoreSectionModel currentStore = screenModel.getCurrentStore();
        if (currentStore != null) {
            mapCreateAnalyticsMap.put(ANALYTICS_KEY_PARK, currentStore.getStore().getParkName());
            mapCreateAnalyticsMap.put("onesourceid", FacilityUtils.INSTANCE.getOneSourceId(currentStore.getStore().getStoreId()));
            mapCreateAnalyticsMap.put("page.detailname", currentStore.getStore().getStoreName());
            mapCreateAnalyticsMap.put("location", currentStore.getStore().getParkName());
        } else {
            StoreSection storeSection = (StoreSection) CollectionsKt.firstOrNull(sections);
            if (storeSection != null) {
                mapCreateAnalyticsMap.put(ANALYTICS_KEY_PARK, storeSection.getTitle());
            }
        }
        mapCreateAnalyticsMap.put(ANALYTICS_KEY_STORES_LIST, buildStoreListAnalyticsString(screenModel.getCurrentStore(), sections, screenModel.getNeedHelp()));
        trackState(ANALYTICS_STATE_STORE_LIST, mapCreateAnalyticsMap);
    }
}
