package com.disney.wdpro.opp.dine.mvvm.home.reporting.utils;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderFilter;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderFiltersRepository;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u000f0\u000eH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/utils/MobileOrderHomeAnalyticsUtilsImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/reporting/utils/MobileOrderHomeAnalyticsUtils;", "filtersRepository", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderFiltersRepository;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;)V", "buildLocationKey", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "sectionName", "getTimeDifferenceInMinutes", "startTime", "getFiltersSelected", "Lkotlin/Pair;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeAnalyticsUtilsImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeAnalyticsUtilsImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/reporting/utils/MobileOrderHomeAnalyticsUtilsImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,59:1\n1563#2:60\n1634#2,3:61\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeAnalyticsUtilsImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/reporting/utils/MobileOrderHomeAnalyticsUtilsImpl\n*L\n52#1:60\n52#1:61,3\n*E\n"})
public final class MobileOrderHomeAnalyticsUtilsImpl implements MobileOrderHomeAnalyticsUtils {

    @NotNull
    private static final String ZERO = "0";

    @NotNull
    private final MobileOrderFiltersRepository filtersRepository;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;
    public static final int $stable = 8;

    @Inject
    public MobileOrderHomeAnalyticsUtilsImpl(@NotNull MobileOrderFiltersRepository mobileOrderFiltersRepository, @NotNull OppTimeFormatter oppTimeFormatter) {
        Intrinsics.checkNotNullParameter(mobileOrderFiltersRepository, "filtersRepository");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        this.filtersRepository = mobileOrderFiltersRepository;
        this.oppTimeFormatter = oppTimeFormatter;
    }

    private final Pair<String, List<String>> getFiltersSelected() {
        String name = this.filtersRepository.getHeaderToggleEnabled().getName();
        List<MobileOrderFilter> quickFiltersEnabled = this.filtersRepository.getQuickFiltersEnabled();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(quickFiltersEnabled, 10));
        Iterator<T> it = quickFiltersEnabled.iterator();
        while (it.hasNext()) {
            arrayList.add(((MobileOrderFilter) it.next()).getName());
        }
        return new Pair<>(name, arrayList);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtils
    @NotNull
    public String buildLocationKey(@NotNull String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Pair<String, List<String>> filtersSelected = getFiltersSelected();
        String str = (String) filtersSelected.component1();
        List list = (List) filtersSelected.component2();
        return sectionName + ":" + (list.isEmpty() ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : CollectionsKt.joinToString$default(list, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null)) + ":" + str;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.reporting.utils.MobileOrderHomeAnalyticsUtils
    @NotNull
    public String getTimeDifferenceInMinutes(@Nullable String startTime) {
        Date date;
        if (startTime != null && startTime.length() != 0 && (date = this.oppTimeFormatter.getFullDateTimeFormatterForDestination().parse(startTime)) != null) {
            long minutes = TimeUnit.MILLISECONDS.toMinutes(date.getTime() - this.oppTimeFormatter.getDestinationTimeInMillis());
            String strValueOf = minutes > 0 ? String.valueOf(minutes) : ZERO;
            if (strValueOf != null) {
                return strValueOf;
            }
        }
        return ZERO;
    }
}
