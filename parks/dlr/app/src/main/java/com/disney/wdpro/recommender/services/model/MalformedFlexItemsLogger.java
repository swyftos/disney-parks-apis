package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.recommender.core.extensions.DateExtensionsKt;
import com.disney.wdpro.recommender.core.manager.RecommenderItineraryException;
import com.disney.wdpro.recommender.core.manager.RecommenderItinerarySource;
import com.disney.wdpro.recommender.ui.ktx.ItineraryItemExtensionKt;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;
import in0.j;
import in0.k;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u000f¢\u0006\u0004\b\r\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/recommender/core/utils/MalformedFlexItemsLogger;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/commons/x;", "referenceTime", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/recommender/core/manager/RecommenderItinerarySource;", "source", "Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementItem;", "flexItem", "", "logMalformedFlexItem", "(Lcom/disney/wdpro/recommender/core/manager/RecommenderItinerarySource;Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementItem;)V", "Lcom/disney/wdpro/recommender/services/model/ItineraryItem;", "(Lcom/disney/wdpro/recommender/core/manager/RecommenderItinerarySource;Lcom/disney/wdpro/recommender/services/model/ItineraryItem;)V", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/commons/x;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMalformedFlexItemsLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MalformedFlexItemsLogger.kt\ncom/disney/wdpro/recommender/core/utils/MalformedFlexItemsLogger\n+ 2 MAResultExtensions.kt\ncom/disney/wdpro/ma/support/core/result/MAResultExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,52:1\n27#2,2:53\n29#2,3:59\n27#2,5:62\n1563#3:55\n1634#3,3:56\n*S KotlinDebug\n*F\n+ 1 MalformedFlexItemsLogger.kt\ncom/disney/wdpro/recommender/core/utils/MalformedFlexItemsLogger\n*L\n21#1:53,2\n21#1:59,3\n37#1:62,5\n27#1:55\n27#1:56,3\n*E\n"})
public class MalformedFlexItemsLogger {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final x referenceTime;

    @Inject
    public MalformedFlexItemsLogger(@NotNull o oVar, @NotNull x xVar) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(xVar, "referenceTime");
        this.crashHelper = oVar;
        this.referenceTime = xVar;
    }

    public final void logMalformedFlexItem(@NotNull RecommenderItinerarySource source, @NotNull LineEntitlementItem flexItem) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(flexItem, "flexItem");
        o oVar = this.crashHelper;
        try {
            String facilityId = flexItem.getFacilityId();
            String type = flexItem.getType();
            List guests = flexItem.getGuests();
            if (guests != null) {
                List list = guests;
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    listEmptyList.add(((Guest) it.next()).getGuestId());
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list2 = listEmptyList;
            Boolean boolValueOf = Boolean.valueOf(flexItem.isManageable());
            Date startDateTime = flexItem.getStartDateTime();
            j localDateTime = startDateTime != null ? DateExtensionsKt.toLocalDateTime(startDateTime, this.referenceTime) : null;
            Date endDateTime = flexItem.getEndDateTime();
            oVar.recordHandledException(new RecommenderItineraryException(source, facilityId, type, list2, boolValueOf, localDateTime, endDateTime != null ? DateExtensionsKt.toLocalDateTime(endDateTime, this.referenceTime) : null));
            new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            new Result.Failure(e);
        }
    }

    public final void logMalformedFlexItem(@NotNull RecommenderItinerarySource source, @NotNull ItineraryItem flexItem) {
        List listEmptyList;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(flexItem, "flexItem");
        o oVar = this.crashHelper;
        try {
            String experienceId = flexItem.getExperienceId();
            ItineraryItem.ItemType itemType = flexItem.getItemType();
            String strName = itemType != null ? itemType.name() : null;
            String[] guestIds = flexItem.getGuestIds();
            if (guestIds == null || (listEmptyList = ArraysKt.toList(guestIds)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            Boolean canModify = flexItem.getCanModify();
            String startDateString = ItineraryItemExtensionKt.getStartDateString(flexItem);
            oVar.recordHandledException(new RecommenderItineraryException(source, experienceId, strName, listEmptyList, canModify, startDateString != null ? k.a(startDateString) : null, null));
            new Result.Success(Unit.INSTANCE);
        } catch (Exception e) {
            oVar.recordHandledException(e);
            new Result.Failure(e);
        }
    }
}
