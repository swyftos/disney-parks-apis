package com.disney.wdpro.recommender.domain.genie_day.mapper;

import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryConflictTypeData;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderItinerary;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.ItineraryItem;
import com.disney.wdpro.recommender.services.model.V3Itinerary;
import com.disney.wdpro.recommender.services.model.V3ItineraryItemConflict;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderItineraryToRecommenderItineraryMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/services/model/V3Itinerary;", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderItinerary;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "<init>", "(Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)V", "input", "map", "(Lcom/disney/wdpro/recommender/services/model/V3Itinerary;)Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderItinerary;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderItineraryToRecommenderItineraryMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderItineraryToRecommenderItineraryMapper.kt\ncom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderItineraryToRecommenderItineraryMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1#2:37\n1761#3,3:38\n*S KotlinDebug\n*F\n+ 1 RecommenderItineraryToRecommenderItineraryMapper.kt\ncom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderItineraryToRecommenderItineraryMapper\n*L\n19#1:38,3\n*E\n"})
public final class RecommenderItineraryToRecommenderItineraryMapper implements ModelMapper<V3Itinerary, RecommenderItinerary> {
    public static final int $stable = 8;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final x time;

    @Inject
    public RecommenderItineraryToRecommenderItineraryMapper(@NotNull DateTimeUtils dateTimeUtils, @NotNull x xVar, @NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        this.dateTimeUtils = dateTimeUtils;
        this.time = xVar;
        this.recommenderThemer = recommenderThemer;
    }

    @NotNull
    public RecommenderItinerary map(@NotNull V3Itinerary input) {
        String conflictType;
        boolean z;
        Instant instant;
        ZonedDateTime zonedDateTimeAtZone;
        Intrinsics.checkNotNullParameter(input, "input");
        String itineraryDate = input.getItineraryDate();
        LocalDate localDate = null;
        if (itineraryDate.length() <= 0 && StringsKt.isBlank(itineraryDate)) {
            itineraryDate = null;
        }
        Date serverDate$default = itineraryDate != null ? IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, itineraryDate, (String) null, 2, (Object) null) : null;
        List items = input.getItems();
        if (!(items instanceof Collection) || !items.isEmpty()) {
            Iterator it = items.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                ItineraryItem itineraryItem = (ItineraryItem) it.next();
                RecommenderThemer recommenderThemer = this.recommenderThemer;
                V3ItineraryItemConflict conflict = itineraryItem.getConflict();
                if (conflict == null || (conflictType = conflict.getConflictType()) == null) {
                    conflictType = "";
                }
                ItineraryConflictTypeData itineraryConflictType = recommenderThemer.getItineraryConflictType(conflictType);
                if (itineraryConflictType != null && itineraryConflictType.getShowConflictHeader()) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        String id = input.getId();
        List items2 = input.getItems();
        String itineraryDate2 = input.getItineraryDate();
        List parks = input.getParks();
        List conflicts = input.getConflicts();
        Boolean multipleQueuesOpen = input.getMultipleQueuesOpen();
        Boolean hasAllMustDos = input.getHasAllMustDos();
        Boolean failureToLoadItinerary = input.getFailureToLoadItinerary();
        if (serverDate$default != null && (instant = serverDate$default.toInstant()) != null && (zonedDateTimeAtZone = instant.atZone(this.time.F().toZoneId())) != null) {
            localDate = zonedDateTimeAtZone.toLocalDate();
        }
        return new RecommenderItinerary(items2, itineraryDate2, id, parks, conflicts, multipleQueuesOpen, hasAllMustDos, failureToLoadItinerary, localDate, z);
    }
}
