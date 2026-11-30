package com.disney.wdpro.recommender.core.manager.dashboard.usecase;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.services.model.DateTimeRange;
import com.disney.wdpro.recommender.services.model.DateTimeUtilsKt;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.MobileOrder;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J&\u0010\u0016\u001a\u00020\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u00132\u0006\u0010\u0015\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/usecase/RecommenderCanAddTSRToDashboardUseCaseImpl;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/usecase/RecommenderCanAddTSRToDashboardUseCase;", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "itineraryItem", "", "isTSRForTomorrow", "(Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)Z", "isMOExpired", "", "dateString", "Ljava/util/Date;", "stringToDate", "(Ljava/lang/String;)Ljava/util/Date;", "", "itineraryItems", "itemToAdd", "invoke", "(Ljava/util/List;Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)Z", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/analytics/o;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderCanAddTSRToDashboardUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderCanAddTSRToDashboardUseCase.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/usecase/RecommenderCanAddTSRToDashboardUseCaseImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 DateTimeUtils.kt\ncom/disney/wdpro/recommender/core/utils/DateTimeUtilsKt\n*L\n1#1,84:1\n1788#2,4:85\n1#3:89\n85#4,2:90\n*S KotlinDebug\n*F\n+ 1 RecommenderCanAddTSRToDashboardUseCase.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/usecase/RecommenderCanAddTSRToDashboardUseCaseImpl\n*L\n34#1:85,4\n59#1:90,2\n*E\n"})
public final class RecommenderCanAddTSRToDashboardUseCaseImpl implements RecommenderCanAddTSRToDashboardUseCase {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final x time;

    @Inject
    public RecommenderCanAddTSRToDashboardUseCaseImpl(@NotNull x xVar, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.time = xVar;
        this.crashHelper = oVar;
    }

    private final boolean isMOExpired(ItineraryItem itineraryItem) throws NotMOItineraryItemException {
        Integer lateGracePeriod;
        if (itineraryItem.getItemType() != ItineraryItem.ItemType.MO) {
            throw NotMOItineraryItemException.INSTANCE;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(RecommenderConstants.ITINERARY_DATE_TIME_FORMAT, Locale.getDefault());
        simpleDateFormat.setTimeZone(this.time.F());
        DateTimeRange arrivalTimeRange = itineraryItem.getArrivalTimeRange();
        if (arrivalTimeRange != null) {
            Date catching = DateTimeUtilsKt.parseCatching(simpleDateFormat, arrivalTimeRange.getEndDate() + RecommenderConstants.SPACE + arrivalTimeRange.getEndTime(), DateTimeUtilsKt.PARSE_ERROR_MESSAGE);
            if (catching != null) {
                Date time = this.time.i().getTime();
                MobileOrder mobileOrder = itineraryItem.getMobileOrder();
                if (time.getTime() - catching.getTime() > ((mobileOrder == null || (lateGracePeriod = mobileOrder.getLateGracePeriod()) == null) ? 0 : lateGracePeriod.intValue()) * RecommenderConstants.MILLISECONDS_PER_MINUTE) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean isTSRForTomorrow(ItineraryItem itineraryItem) {
        String startDate;
        DateTimeRange arrivalTimeRange = itineraryItem.getArrivalTimeRange();
        if (arrivalTimeRange == null || (startDate = arrivalTimeRange.getStartDate()) == null) {
            startDate = "";
        }
        Date dateStringToDate = stringToDate(startDate);
        if (dateStringToDate != null) {
            return !this.time.L(dateStringToDate.getTime());
        }
        return false;
    }

    private final Date stringToDate(String dateString) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        simpleDateFormat.setLenient(false);
        try {
            return simpleDateFormat.parse(dateString);
        } catch (Exception e) {
            this.crashHelper.recordHandledException(e);
            return null;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.dashboard.usecase.RecommenderCanAddTSRToDashboardUseCase
    public boolean invoke(@NotNull List<ItineraryItem> itineraryItems, @NotNull ItineraryItem itemToAdd) throws NotTSRItineraryItemException {
        int i;
        Intrinsics.checkNotNullParameter(itineraryItems, "itineraryItems");
        Intrinsics.checkNotNullParameter(itemToAdd, "itemToAdd");
        if (itemToAdd.getItemType() != ItineraryItem.ItemType.TSR && itemToAdd.getItemType() != ItineraryItem.ItemType.TSR_R) {
            throw NotTSRItineraryItemException.INSTANCE;
        }
        List<ItineraryItem> list = itineraryItems;
        if ((list instanceof Collection) && list.isEmpty()) {
            i = 0;
        } else {
            i = 0;
            for (ItineraryItem itineraryItem : list) {
                if (itineraryItem.getItemType() == ItineraryItem.ItemType.MO && !isMOExpired(itineraryItem) && (i = i + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        return !(i > 0) && isTSRForTomorrow(itemToAdd);
    }
}
