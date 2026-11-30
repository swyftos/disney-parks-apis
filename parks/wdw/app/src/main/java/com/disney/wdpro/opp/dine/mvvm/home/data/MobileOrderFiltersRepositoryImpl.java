package com.disney.wdpro.opp.dine.mvvm.home.data;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.UseCaseConstantsKt;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.utils.HomeScreenExtKt;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.utils.HomeScreenUtils;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.wrapper.MobileOrderHomeResourceWrapper;
import com.disney.wdpro.fnb.commons.util.q;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopy;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.mvvm.core.ext.FilterExtensionsKt;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilter;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilterId;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderLocation;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import gp.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Singleton
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u001b\u0010\u000fJ\u000f\u0010\u001c\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0019\u0010 \u001a\u0004\u0018\u00010\r2\u0006\u0010\u001f\u001a\u00020\u0012H\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010#J+\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\f2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J+\u0010,\u001a\u00020\u00142\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u0018*\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b1\u0010\u000fJ\u000f\u00102\u001a\u00020\rH\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0012H\u0016¢\u0006\u0004\b4\u0010\u001aJ\u000f\u00105\u001a\u00020\u0018H\u0016¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b7\u0010\u000fJ\u0015\u00108\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b8\u0010\u000fJ\u0015\u00109\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b9\u0010\u000fJ\u0015\u0010:\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b:\u0010\u000fJ\u000f\u0010;\u001a\u00020\u0018H\u0016¢\u0006\u0004\b;\u00106J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b<\u0010\u000fJ\u000f\u0010=\u001a\u00020\u0018H\u0016¢\u0006\u0004\b=\u00106J!\u0010?\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0>H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010A\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0012H\u0016¢\u0006\u0004\bA\u0010\u0016J\u000f\u0010B\u001a\u00020\u0001H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010E\u001a\u00020DH\u0016¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u0014H\u0016¢\u0006\u0004\bG\u0010\u001dJ)\u0010I\u001a\u00020\u00142\u0018\u0010H\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0>H\u0016¢\u0006\u0004\bI\u0010JJ!\u0010K\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0>H\u0016¢\u0006\u0004\bK\u0010@J\u001d\u0010M\u001a\u00020\u00142\f\u0010L\u001a\b\u0012\u0004\u0012\u00020$0\fH\u0016¢\u0006\u0004\bM\u0010NJ\u000f\u0010O\u001a\u00020\u0018H\u0016¢\u0006\u0004\bO\u00106J\u0015\u0010P\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\bP\u0010\u000fJ\u0019\u0010Q\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001f\u001a\u00020\u0012H\u0016¢\u0006\u0004\bQ\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010RR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010SR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010TR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010UR>\u0010X\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0Vj\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f`W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010Y¨\u0006Z"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/MobileOrderFiltersRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "copyProvider", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapper;", "localCopy", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "oppConfiguration", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtils;", "utils", "<init>", "(Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapper;Lcom/disney/wdpro/opp/dine/common/OppConfiguration;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtils;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilter;", "createHeaderToggleFilters", "()Ljava/util/List;", "createQuickFiltersAsap", "createQuickFiltersSfl", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "idHeaderToggle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "selectHeaderToggle", "(Ljava/lang/String;)V", "idToggle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isHeaderToggle", "(Ljava/lang/String;)Z", "getLocationsFilters", "onSelectAnyFilterFromLocations", "()V", "onSelectAnyFilterFromResorts", "idFilter", "getFilterFromId", "(Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilter;", "getMapKeyFromFilterId", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;", "allMobileOrderLocations", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilterId;", "filterToggleHeader", "getMobileOrderFiltersByFilterType", "(Ljava/util/List;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilterId;)Ljava/util/List;", "locationsFilters", "resortsFilters", "setLocationsAndResortsFilters", "(Ljava/util/List;Ljava/util/List;)V", "Lgp/x;", "isLocation", "(Lgp/x;)Z", "getHeaderToggles", "getHeaderToggleEnabled", "()Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderFilter;", "isFilterEnabled", "isScheduleForLaterToggleEnabled", "()Z", "getQuickFilters", "getQuickFiltersEnabled", "getPopularFilters", "getThemeParksFilters", "areAllThemeParksFiltersEnabled", "getResortsFilters", "areAllResortsFiltersEnabled", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getFilterSheet", "()Ljava/util/Map;", "toggleFilter", "clone", "()Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "countFiltersApplied", "()I", "reset", "filterSheetMap", "update", "(Ljava/util/Map;)V", "getFilterMap", "allLocations", "createLocationsAndResortsFilters", "(Ljava/util/List;)V", "isFilterSheetCompleted", "getLocationsAndResortsFiltersEnabled", "getFilter", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/wrapper/MobileOrderHomeResourceWrapper;", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtils;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "mapFilters", "Ljava/util/HashMap;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderFiltersRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderFiltersRepositoryImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/data/MobileOrderFiltersRepositoryImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,374:1\n827#2:375\n855#2,2:376\n1056#2:378\n827#2:379\n855#2,2:380\n1056#2:382\n1869#2,2:383\n1761#2,3:385\n774#2:389\n865#2,2:390\n774#2:392\n865#2,2:393\n1740#2,3:395\n1740#2,3:398\n1563#2:401\n1634#2,3:402\n1563#2:405\n1634#2,3:406\n1563#2:409\n1634#2,3:410\n1869#2,2:413\n1869#2,2:415\n1563#2:420\n1634#2,3:421\n1788#2,4:438\n1869#2,2:455\n1869#2,2:457\n774#2:459\n865#2,2:460\n774#2:462\n865#2,2:463\n1761#2,3:468\n774#2:475\n865#2,2:476\n827#2:478\n855#2,2:479\n1056#2:481\n827#2:482\n855#2,2:483\n1491#2:485\n1516#2,3:486\n1519#2,3:496\n1617#2,9:499\n1869#2:508\n1870#2:510\n1626#2:511\n1#3:388\n1#3:509\n126#4:417\n153#4,2:418\n155#4:424\n77#4:432\n97#4,5:433\n77#4:449\n97#4,5:450\n488#5,7:425\n488#5,7:442\n536#5:465\n521#5,2:466\n523#5,4:471\n382#5,7:489\n*S KotlinDebug\n*F\n+ 1 MobileOrderFiltersRepositoryImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/data/MobileOrderFiltersRepositoryImpl\n*L\n90#1:375\n90#1:376,2\n90#1:378\n111#1:379\n111#1:380,2\n111#1:382\n115#1:383,2\n121#1:385,3\n152#1:389\n152#1:390,2\n162#1:392\n162#1:393,2\n168#1:395,3\n176#1:398,3\n181#1:401\n181#1:402,3\n182#1:405\n182#1:406,3\n183#1:409\n183#1:410,3\n201#1:413,2\n206#1:415,2\n242#1:420\n242#1:421,3\n255#1:438,4\n260#1:455,2\n284#1:457,2\n305#1:459\n305#1:460,2\n307#1:462\n307#1:463,2\n320#1:468,3\n330#1:475\n330#1:476,2\n333#1:478\n333#1:479,2\n334#1:481\n343#1:482\n343#1:483,2\n344#1:485\n344#1:486,3\n344#1:496,3\n344#1:499,9\n344#1:508\n344#1:510\n344#1:511\n344#1:509\n241#1:417\n241#1:418,2\n241#1:424\n254#1:432\n254#1:433,5\n260#1:449\n260#1:450,5\n253#1:425,7\n259#1:442,7\n320#1:465\n320#1:466,2\n320#1:471,4\n344#1:489,7\n*E\n"})
public final class MobileOrderFiltersRepositoryImpl implements MobileOrderFiltersRepository {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final MobileOrderHomeResourceWrapper localCopy;

    @NotNull
    private HashMap<String, List<MobileOrderFilter>> mapFilters;

    @NotNull
    private final OppConfiguration oppConfiguration;

    @NotNull
    private final HomeScreenUtils utils;

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MobileOrderFilterId.values().length];
            try {
                iArr[MobileOrderFilterId.LOCATIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public MobileOrderFiltersRepositoryImpl(@NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull MobileOrderHomeResourceWrapper mobileOrderHomeResourceWrapper, @NotNull OppConfiguration oppConfiguration, @NotNull HomeScreenUtils homeScreenUtils) {
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(mobileOrderHomeResourceWrapper, "localCopy");
        Intrinsics.checkNotNullParameter(oppConfiguration, "oppConfiguration");
        Intrinsics.checkNotNullParameter(homeScreenUtils, "utils");
        this.copyProvider = mobileOrderCopyProvider;
        this.localCopy = mobileOrderHomeResourceWrapper;
        this.oppConfiguration = oppConfiguration;
        this.utils = homeScreenUtils;
        HashMap<String, List<MobileOrderFilter>> map = new HashMap<>();
        this.mapFilters = map;
        map.put(MobileOrderFilterId.HEADER_TOGGLE.getId(), createHeaderToggleFilters());
        HashMap<String, List<MobileOrderFilter>> map2 = this.mapFilters;
        MobileOrderFilterId mobileOrderFilterId = MobileOrderFilterId.AS_SOON_AS_POSSIBLE;
        map2.put(mobileOrderFilterId.getId(), createQuickFiltersAsap());
        this.mapFilters.put(MobileOrderFilterId.SCHEDULE_FOR_LATER.getId(), createQuickFiltersSfl());
        selectHeaderToggle(mobileOrderFilterId.getId());
    }

    private final List<MobileOrderFilter> createHeaderToggleFilters() {
        String asSoonAsPossibleToggle;
        String scheduleForLaterToggle;
        ArrayList arrayList = new ArrayList();
        String id = MobileOrderFilterId.AS_SOON_AS_POSSIBLE.getId();
        MobileOrderCopy.ListToggles listToggles = this.copyProvider.getListToggles();
        if (listToggles == null || (asSoonAsPossibleToggle = listToggles.getAsSoonAsPossible()) == null) {
            asSoonAsPossibleToggle = this.localCopy.getAsSoonAsPossibleToggle();
        }
        arrayList.add(new MobileOrderFilter(id, asSoonAsPossibleToggle, false, null, 0, false, 60, null));
        String id2 = MobileOrderFilterId.SCHEDULE_FOR_LATER.getId();
        MobileOrderCopy.ListToggles listToggles2 = this.copyProvider.getListToggles();
        if (listToggles2 == null || (scheduleForLaterToggle = listToggles2.getScheduleForLater()) == null) {
            scheduleForLaterToggle = this.localCopy.getScheduleForLaterToggle();
        }
        arrayList.add(new MobileOrderFilter(id2, scheduleForLaterToggle, false, null, 0, false, 60, null));
        return arrayList;
    }

    private final List<MobileOrderFilter> createQuickFiltersAsap() {
        MobileOrderFilter mobileOrderFilter;
        MobileOrderFilter mobileOrderFilter2;
        MobileOrderCopy.Filter availableNow;
        MobileOrderCopy.Filter nearBy;
        ArrayList arrayList = new ArrayList();
        MobileOrderCopy.AsapFilters asapFilters = this.copyProvider.getAsapFilters();
        if (asapFilters == null || (nearBy = asapFilters.getNearBy()) == null || (mobileOrderFilter = FilterExtensionsKt.toMobileOrderFilter(nearBy, MobileOrderFilterId.NEAR_BY.getId())) == null) {
            mobileOrderFilter = new MobileOrderFilter(MobileOrderFilterId.NEAR_BY.getId(), this.localCopy.getQuickFilterAsapNearby(), false, Double.valueOf(152.4d), 2, false, 4, null);
        }
        arrayList.add(mobileOrderFilter);
        MobileOrderCopy.AsapFilters asapFilters2 = this.copyProvider.getAsapFilters();
        if (asapFilters2 == null || (availableNow = asapFilters2.getAvailableNow()) == null || (mobileOrderFilter2 = FilterExtensionsKt.toMobileOrderFilter(availableNow, MobileOrderFilterId.AVAILABLE_NOW.getId())) == null) {
            mobileOrderFilter2 = new MobileOrderFilter(MobileOrderFilterId.AVAILABLE_NOW.getId(), this.localCopy.getQuickFilterAsapNow(), false, null, 1, false, 44, null);
        }
        arrayList.add(mobileOrderFilter2);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((MobileOrderFilter) obj).isHidden()) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderFiltersRepositoryImpl$createQuickFiltersAsap$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((MobileOrderFilter) t).getOrder()), Integer.valueOf(((MobileOrderFilter) t2).getOrder()));
            }
        });
    }

    private final List<MobileOrderFilter> createQuickFiltersSfl() {
        MobileOrderFilter mobileOrderFilter;
        MobileOrderFilter mobileOrderFilter2;
        MobileOrderCopy.Filter resorts;
        MobileOrderCopy.Filter themePark;
        ArrayList arrayList = new ArrayList();
        MobileOrderCopy.SlfFilters sflFilters = this.copyProvider.getSflFilters();
        if (sflFilters == null || (themePark = sflFilters.getThemePark()) == null || (mobileOrderFilter = FilterExtensionsKt.toMobileOrderFilter(themePark, MobileOrderFilterId.THEME_PARKS.getId())) == null) {
            mobileOrderFilter = new MobileOrderFilter(MobileOrderFilterId.THEME_PARKS.getId(), this.localCopy.getQuickFilterSflThemeParks(), false, null, 1, false, 44, null);
        }
        arrayList.add(mobileOrderFilter);
        MobileOrderCopy.SlfFilters sflFilters2 = this.copyProvider.getSflFilters();
        if (sflFilters2 == null || (resorts = sflFilters2.getResorts()) == null || (mobileOrderFilter2 = FilterExtensionsKt.toMobileOrderFilter(resorts, MobileOrderFilterId.RESORTS.getId())) == null) {
            mobileOrderFilter2 = new MobileOrderFilter(MobileOrderFilterId.RESORTS.getId(), this.localCopy.getQuickFilterSflResorts(), false, null, 2, false, 44, null);
        }
        arrayList.add(mobileOrderFilter2);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!((MobileOrderFilter) obj).isHidden()) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderFiltersRepositoryImpl$createQuickFiltersSfl$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Integer.valueOf(((MobileOrderFilter) t).getOrder()), Integer.valueOf(((MobileOrderFilter) t2).getOrder()));
            }
        });
    }

    private final MobileOrderFilter getFilterFromId(String idFilter) {
        Object next;
        Collection<List<MobileOrderFilter>> collectionValues = this.mapFilters.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator it = CollectionsKt.flatten(collectionValues).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (Intrinsics.areEqual(((MobileOrderFilter) next).getId(), idFilter)) {
                return (MobileOrderFilter) next;
            }
        }
        next = null;
        return (MobileOrderFilter) next;
    }

    private final List<MobileOrderFilter> getLocationsFilters() {
        List<MobileOrderFilter> list = this.mapFilters.get(MobileOrderFilterId.LOCATIONS.getId());
        return list == null ? CollectionsKt.emptyList() : list;
    }

    private final String getMapKeyFromFilterId(String idFilter) {
        HashMap<String, List<MobileOrderFilter>> map = this.mapFilters;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<MobileOrderFilter>> entry : map.entrySet()) {
            List<MobileOrderFilter> value = entry.getValue();
            if (!(value instanceof Collection) || !value.isEmpty()) {
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((MobileOrderFilter) it.next()).getId(), idFilter)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                        break;
                    }
                }
            }
        }
        return (String) CollectionsKt.firstOrNull(linkedHashMap.keySet());
    }

    private final List<MobileOrderFilter> getMobileOrderFiltersByFilterType(List<MobileOrderLocation> allMobileOrderLocations, MobileOrderFilterId filterToggleHeader) {
        Collection collectionSortedWith;
        if (WhenMappings.$EnumSwitchMapping$0[filterToggleHeader.ordinal()] == 1) {
            collectionSortedWith = new ArrayList();
            for (Object obj : allMobileOrderLocations) {
                if (isLocation(((MobileOrderLocation) obj).getFinderItem())) {
                    collectionSortedWith.add(obj);
                }
            }
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : allMobileOrderLocations) {
                if (!isLocation(((MobileOrderLocation) obj2).getFinderItem())) {
                    arrayList.add(obj2);
                }
            }
            collectionSortedWith = CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderFiltersRepositoryImpl$getMobileOrderFiltersByFilterType$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    RegexOption regexOption = RegexOption.IGNORE_CASE;
                    String strReplace = new Regex(UseCaseConstantsKt.FINDER_LIST_SORTER_REGEX, regexOption).replace(((MobileOrderLocation) t).getAncestorName(), FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
                    Locale locale = Locale.ROOT;
                    String lowerCase = strReplace.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String strI = y.i(StringsKt.trim(lowerCase).toString());
                    String lowerCase2 = new Regex(UseCaseConstantsKt.FINDER_LIST_SORTER_REGEX, regexOption).replace(((MobileOrderLocation) t2).getAncestorName(), FetchHomeLocationsUseCaseImpl.EMPTY_STRING).toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(strI, y.i(StringsKt.trim(lowerCase2).toString()));
                }
            });
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : collectionSortedWith) {
            if (!StringsKt.isBlank(q.a(((MobileOrderLocation) obj3).getFinderItem()))) {
                arrayList2.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj4 : arrayList2) {
            String strA = q.a(((MobileOrderLocation) obj4).getFinderItem());
            Object arrayList3 = linkedHashMap.get(strA);
            if (arrayList3 == null) {
                arrayList3 = new ArrayList();
                linkedHashMap.put(strA, arrayList3);
            }
            ((List) arrayList3).add(obj4);
        }
        Collection collectionValues = linkedHashMap.values();
        ArrayList arrayList4 = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            MobileOrderLocation mobileOrderLocation = (MobileOrderLocation) CollectionsKt.firstOrNull((List) it.next());
            MobileOrderFilter mobileOrderFilter = mobileOrderLocation != null ? new MobileOrderFilter(q.a(mobileOrderLocation.getFinderItem()), q.c(mobileOrderLocation.getFinderItem()), false, null, 0, false, 60, null) : null;
            if (mobileOrderFilter != null) {
                arrayList4.add(mobileOrderFilter);
            }
        }
        return arrayList4;
    }

    private final boolean isHeaderToggle(String idToggle) {
        List<MobileOrderFilter> headerToggles = getHeaderToggles();
        if ((headerToggles instanceof Collection) && headerToggles.isEmpty()) {
            return false;
        }
        Iterator<T> it = headerToggles.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((MobileOrderFilter) it.next()).getId(), idToggle)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isLocation(x xVar) {
        String strA;
        if (xVar == null || (strA = q.a(xVar)) == null) {
            return false;
        }
        return this.utils.isAncestorALocation(strA);
    }

    private final void onSelectAnyFilterFromLocations() {
        MobileOrderFilter filterFromId = getFilterFromId(MobileOrderFilterId.THEME_PARKS.getId());
        if (filterFromId != null) {
            filterFromId.setEnable(areAllThemeParksFiltersEnabled());
        }
    }

    private final void onSelectAnyFilterFromResorts() {
        MobileOrderFilter filterFromId = getFilterFromId(MobileOrderFilterId.RESORTS.getId());
        if (filterFromId != null) {
            filterFromId.setEnable(areAllResortsFiltersEnabled());
        }
    }

    private final void selectHeaderToggle(String idHeaderToggle) {
        List<MobileOrderFilter> list = this.mapFilters.get(MobileOrderFilterId.HEADER_TOGGLE.getId());
        if (list != null) {
            for (MobileOrderFilter mobileOrderFilter : list) {
                mobileOrderFilter.setEnable(Intrinsics.areEqual(mobileOrderFilter.getId(), idHeaderToggle));
            }
        }
    }

    private final void setLocationsAndResortsFilters(List<MobileOrderFilter> locationsFilters, List<MobileOrderFilter> resortsFilters) {
        if (isFilterSheetCompleted()) {
            return;
        }
        this.mapFilters.put(MobileOrderFilterId.LOCATIONS.getId(), locationsFilters);
        this.mapFilters.put(MobileOrderFilterId.RESORTS.getId(), resortsFilters);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    public boolean areAllResortsFiltersEnabled() {
        List<MobileOrderFilter> resortsFilters = getResortsFilters();
        if ((resortsFilters instanceof Collection) && resortsFilters.isEmpty()) {
            return true;
        }
        Iterator<T> it = resortsFilters.iterator();
        while (it.hasNext()) {
            if (!((MobileOrderFilter) it.next()).getEnable()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    public boolean areAllThemeParksFiltersEnabled() {
        List<MobileOrderFilter> themeParksFilters = getThemeParksFilters();
        if ((themeParksFilters instanceof Collection) && themeParksFilters.isEmpty()) {
            return true;
        }
        Iterator<T> it = themeParksFilters.iterator();
        while (it.hasNext()) {
            if (!((MobileOrderFilter) it.next()).getEnable()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    @NotNull
    public MobileOrderFiltersRepository clone() {
        MobileOrderFiltersRepositoryImpl mobileOrderFiltersRepositoryImpl = new MobileOrderFiltersRepositoryImpl(this.copyProvider, this.localCopy, this.oppConfiguration, this.utils);
        HashMap<String, List<MobileOrderFilter>> map = this.mapFilters;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, List<MobileOrderFilter>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<MobileOrderFilter> value = entry.getValue();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(value, 10));
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                arrayList2.add(MobileOrderFilter.copy$default((MobileOrderFilter) it.next(), null, null, false, null, 0, false, 63, null));
            }
            arrayList.add(TuplesKt.to(key, arrayList2));
        }
        mobileOrderFiltersRepositoryImpl.mapFilters = new HashMap<>(MapsKt.toMap(arrayList));
        return mobileOrderFiltersRepositoryImpl;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    public int countFiltersApplied() {
        HashMap<String, List<MobileOrderFilter>> map = this.mapFilters;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<MobileOrderFilter>> entry : map.entrySet()) {
            String key = entry.getKey();
            if (!Intrinsics.areEqual(key, MobileOrderFilterId.HEADER_TOGGLE.getId()) && !Intrinsics.areEqual(key, MobileOrderFilterId.SCHEDULE_FOR_LATER.getId())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, (Iterable) ((Map.Entry) it.next()).getValue());
        }
        int i = 0;
        if (arrayList.isEmpty()) {
            return 0;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (((MobileOrderFilter) it2.next()).getEnable() && (i = i + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    public void createLocationsAndResortsFilters(@NotNull List<MobileOrderLocation> allLocations) {
        Object next;
        Intrinsics.checkNotNullParameter(allLocations, "allLocations");
        if (getResortsFilters().isEmpty() && getLocationsFilters().isEmpty()) {
            List mutableList = CollectionsKt.toMutableList(getMobileOrderFiltersByFilterType(allLocations, MobileOrderFilterId.LOCATIONS));
            List<MobileOrderFilter> mobileOrderFiltersByFilterType = getMobileOrderFiltersByFilterType(allLocations, MobileOrderFilterId.RESORTS);
            ArrayList arrayList = new ArrayList();
            List<String> restaurantListSectionsOrderIndexList = this.oppConfiguration.getRestaurantListSectionsOrderIndexList();
            Intrinsics.checkNotNullExpressionValue(restaurantListSectionsOrderIndexList, "getRestaurantListSectionsOrderIndexList(...)");
            for (String str : restaurantListSectionsOrderIndexList) {
                Iterator it = mutableList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((MobileOrderFilter) next).getId(), str));
                MobileOrderFilter mobileOrderFilter = (MobileOrderFilter) next;
                if (mobileOrderFilter != null) {
                    arrayList.add(mobileOrderFilter);
                    mutableList.remove(mobileOrderFilter);
                }
            }
            arrayList.addAll(mutableList);
            setLocationsAndResortsFilters(arrayList, mobileOrderFiltersByFilterType);
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    @Nullable
    public MobileOrderFilter getFilter(@NotNull String idFilter) {
        Intrinsics.checkNotNullParameter(idFilter, "idFilter");
        return getFilterFromId(idFilter);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    @NotNull
    public Map<String, List<MobileOrderFilter>> getFilterMap() {
        return this.mapFilters;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    @NotNull
    public Map<String, List<MobileOrderFilter>> getFilterSheet() {
        String id = MobileOrderFilterId.POPULAR.getId();
        List<MobileOrderFilter> popularFilters = getPopularFilters();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(popularFilters, 10));
        Iterator<T> it = popularFilters.iterator();
        while (it.hasNext()) {
            arrayList.add(MobileOrderFilter.copy$default((MobileOrderFilter) it.next(), null, null, false, null, 0, false, 63, null));
        }
        Pair pair = TuplesKt.to(id, arrayList);
        String id2 = MobileOrderFilterId.LOCATIONS.getId();
        List<MobileOrderFilter> locationsFilters = getLocationsFilters();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(locationsFilters, 10));
        Iterator<T> it2 = locationsFilters.iterator();
        while (it2.hasNext()) {
            arrayList2.add(MobileOrderFilter.copy$default((MobileOrderFilter) it2.next(), null, null, false, null, 0, false, 63, null));
        }
        Pair pair2 = TuplesKt.to(id2, arrayList2);
        String id3 = MobileOrderFilterId.RESORTS.getId();
        List<MobileOrderFilter> resortsFilters = getResortsFilters();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(resortsFilters, 10));
        Iterator<T> it3 = resortsFilters.iterator();
        while (it3.hasNext()) {
            arrayList3.add(MobileOrderFilter.copy$default((MobileOrderFilter) it3.next(), null, null, false, null, 0, false, 63, null));
        }
        return MapsKt.mapOf(new Pair[]{pair, pair2, TuplesKt.to(id3, arrayList3)});
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    @NotNull
    public MobileOrderFilter getHeaderToggleEnabled() {
        Object next;
        List<MobileOrderFilter> headerToggles = getHeaderToggles();
        Iterator<T> it = getHeaderToggles().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((MobileOrderFilter) next).getEnable());
        MobileOrderFilter mobileOrderFilter = (MobileOrderFilter) next;
        return mobileOrderFilter == null ? (MobileOrderFilter) CollectionsKt.first(headerToggles) : mobileOrderFilter;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    @NotNull
    public List<MobileOrderFilter> getHeaderToggles() {
        List<MobileOrderFilter> list = this.mapFilters.get(MobileOrderFilterId.HEADER_TOGGLE.getId());
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    @NotNull
    public List<MobileOrderFilter> getLocationsAndResortsFiltersEnabled() {
        Collection collectionEmptyList;
        Collection collectionEmptyList2;
        List<MobileOrderFilter> list = this.mapFilters.get(MobileOrderFilterId.LOCATIONS.getId());
        if (list != null) {
            collectionEmptyList = new ArrayList();
            for (Object obj : list) {
                if (((MobileOrderFilter) obj).getEnable()) {
                    collectionEmptyList.add(obj);
                }
            }
        } else {
            collectionEmptyList = CollectionsKt.emptyList();
        }
        List<MobileOrderFilter> list2 = this.mapFilters.get(MobileOrderFilterId.RESORTS.getId());
        if (list2 != null) {
            collectionEmptyList2 = new ArrayList();
            for (Object obj2 : list2) {
                if (((MobileOrderFilter) obj2).getEnable()) {
                    collectionEmptyList2.add(obj2);
                }
            }
        } else {
            collectionEmptyList2 = CollectionsKt.emptyList();
        }
        return CollectionsKt.plus(collectionEmptyList, collectionEmptyList2);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    @NotNull
    public List<MobileOrderFilter> getPopularFilters() {
        List<MobileOrderFilter> list = this.mapFilters.get(MobileOrderFilterId.AS_SOON_AS_POSSIBLE.getId());
        if (list != null) {
            List<MobileOrderFilter> list2 = list;
            List<MobileOrderFilter> listEmptyList = this.mapFilters.get(MobileOrderFilterId.SCHEDULE_FOR_LATER.getId());
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<MobileOrderFilter> listPlus = CollectionsKt.plus(list2, listEmptyList);
            if (listPlus != null) {
                return listPlus;
            }
        }
        return CollectionsKt.emptyList();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    @NotNull
    public List<MobileOrderFilter> getQuickFilters() {
        MobileOrderFilterId mobileOrderFilterId = MobileOrderFilterId.AS_SOON_AS_POSSIBLE;
        if (isFilterEnabled(mobileOrderFilterId.getId())) {
            List<MobileOrderFilter> list = this.mapFilters.get(mobileOrderFilterId.getId());
            return list == null ? CollectionsKt.emptyList() : list;
        }
        List<MobileOrderFilter> list2 = this.mapFilters.get(MobileOrderFilterId.SCHEDULE_FOR_LATER.getId());
        return list2 == null ? CollectionsKt.emptyList() : list2;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    @NotNull
    public List<MobileOrderFilter> getQuickFiltersEnabled() {
        List<MobileOrderFilter> listEmptyList = this.mapFilters.get(MobileOrderFilterId.AS_SOON_AS_POSSIBLE.getId());
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List<MobileOrderFilter> listEmptyList2 = this.mapFilters.get(MobileOrderFilterId.SCHEDULE_FOR_LATER.getId());
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        List listPlus = CollectionsKt.plus(listEmptyList, listEmptyList2);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listPlus) {
            if (((MobileOrderFilter) obj).getEnable()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    @NotNull
    public List<MobileOrderFilter> getResortsFilters() {
        List<MobileOrderFilter> list = this.mapFilters.get(MobileOrderFilterId.RESORTS.getId());
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    @NotNull
    public List<MobileOrderFilter> getThemeParksFilters() {
        ArrayList arrayList;
        List<MobileOrderFilter> list = this.mapFilters.get(MobileOrderFilterId.LOCATIONS.getId());
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (HomeScreenExtKt.isPark(y.d(((MobileOrderFilter) obj).getId()))) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003f A[RETURN] */
    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    public boolean isFilterEnabled(@NotNull String idFilter) {
        Intrinsics.checkNotNullParameter(idFilter, "idFilter");
        Collection<List<MobileOrderFilter>> collectionValues = this.mapFilters.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (Object obj : CollectionsKt.flatten(collectionValues)) {
            MobileOrderFilter mobileOrderFilter = (MobileOrderFilter) obj;
            if (Intrinsics.areEqual(mobileOrderFilter.getId(), idFilter) && mobileOrderFilter.getEnable()) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        obj = null;
        if (obj != null) {
            return true;
        }
        return false;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    public boolean isFilterSheetCompleted() {
        List<MobileOrderFilter> list;
        List<MobileOrderFilter> list2 = this.mapFilters.get(MobileOrderFilterId.LOCATIONS.getId());
        return (list2 == null || list2.isEmpty() || (list = this.mapFilters.get(MobileOrderFilterId.RESORTS.getId())) == null || list.isEmpty()) ? false : true;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    public boolean isScheduleForLaterToggleEnabled() {
        return isFilterEnabled(MobileOrderFilterId.SCHEDULE_FOR_LATER.getId());
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    public void reset() {
        HashMap<String, List<MobileOrderFilter>> map = this.mapFilters;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<MobileOrderFilter>> entry : map.entrySet()) {
            if (!Intrinsics.areEqual(entry.getKey(), MobileOrderFilterId.HEADER_TOGGLE.getId())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, (Iterable) ((Map.Entry) it.next()).getValue());
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((MobileOrderFilter) it2.next()).setEnable(false);
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    public void toggleFilter(@NotNull String idFilter) {
        Intrinsics.checkNotNullParameter(idFilter, "idFilter");
        MobileOrderFilter filterFromId = getFilterFromId(idFilter);
        if (filterFromId != null) {
            filterFromId.toggle();
            if (isHeaderToggle(idFilter)) {
                selectHeaderToggle(idFilter);
                return;
            }
            if (Intrinsics.areEqual(idFilter, MobileOrderFilterId.THEME_PARKS.getId())) {
                Iterator<T> it = getThemeParksFilters().iterator();
                while (it.hasNext()) {
                    ((MobileOrderFilter) it.next()).setEnable(filterFromId.getEnable());
                }
                return;
            }
            MobileOrderFilterId mobileOrderFilterId = MobileOrderFilterId.RESORTS;
            if (Intrinsics.areEqual(idFilter, mobileOrderFilterId.getId())) {
                List<MobileOrderFilter> list = this.mapFilters.get(mobileOrderFilterId.getId());
                if (list != null) {
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        ((MobileOrderFilter) it2.next()).setEnable(filterFromId.getEnable());
                    }
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(getMapKeyFromFilterId(filterFromId.getId()), MobileOrderFilterId.LOCATIONS.getId())) {
                onSelectAnyFilterFromLocations();
            } else if (Intrinsics.areEqual(getMapKeyFromFilterId(filterFromId.getId()), mobileOrderFilterId.getId())) {
                onSelectAnyFilterFromResorts();
            }
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository
    public void update(@NotNull Map<String, ? extends List<MobileOrderFilter>> filterSheetMap) {
        Intrinsics.checkNotNullParameter(filterSheetMap, "filterSheetMap");
        this.mapFilters = new HashMap<>(filterSheetMap);
    }
}
