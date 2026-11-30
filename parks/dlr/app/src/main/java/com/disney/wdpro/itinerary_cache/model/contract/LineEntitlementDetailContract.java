package com.disney.wdpro.itinerary_cache.model.contract;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.itinerary_cache.analytics.new_relic.ItineraryCacheNewRelicUtils;
import com.disney.wdpro.itinerary_cache.model.entity.ItineraryResponseEntity;
import com.disney.wdpro.itinerary_cache.security.SecurityStringWrapper;
import com.disney.wdpro.service.model.fastpass.FastPassSubtype;
import com.disney.wdpro.service.model.itinerary.Asset;
import com.disney.wdpro.service.model.itinerary.Guest;
import com.disney.wdpro.service.model.itinerary.ItineraryItemStatus;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementItem;
import com.disney.wdpro.service.model.line_entitlement.LineEntitlementKind;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bD\u0018\u00002\u00020\u0001:\u0001^Bý\u0002\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000f\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\n\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\n\u0012\b\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010)\u001a\u0004\u0018\u00010\n\u0012\b\u0010*\u001a\u0004\u0018\u00010\n\u0012\b\u0010+\u001a\u0004\u0018\u00010\n\u0012\b\u0010,\u001a\u0004\u0018\u00010\n\u0012\b\u0010-\u001a\u0004\u0018\u00010\f\u0012\b\u0010.\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b/\u00100J\u0006\u0010]\u001a\u00020\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u00102R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u00102R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u00102R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b6\u00107R\u0015\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010:\u001a\u0004\b8\u00109R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b;\u0010<R\u0013\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b=\u0010<R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u00102R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u00102R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u00102R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bC\u00102R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bD\u00102R\u0019\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\bE\u0010?R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\bF\u0010GR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\bH\u0010IR\u0015\u0010\u001c\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010:\u001a\u0004\bJ\u00109R\u0015\u0010\u001d\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010:\u001a\u0004\bK\u00109R\u0015\u0010\u001e\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010:\u001a\u0004\bL\u00109R\u0015\u0010\u001f\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010:\u001a\u0004\bM\u00109R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bN\u00102R\u0015\u0010!\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010:\u001a\u0004\bO\u00109R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bP\u00102R\u0013\u0010#\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bQ\u00102R\u0013\u0010$\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bR\u00102R\u0013\u0010%\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bS\u00102R\u0013\u0010&\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bT\u00102R\u0013\u0010'\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bU\u00102R\u0013\u0010(\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\bV\u00102R\u0015\u0010)\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010:\u001a\u0004\bW\u00109R\u0015\u0010*\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010:\u001a\u0004\bX\u00109R\u0015\u0010+\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010:\u001a\u0004\bY\u00109R\u0015\u0010,\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010:\u001a\u0004\bZ\u00109R\u0013\u0010-\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b[\u0010<R\u0013\u0010.\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010<¨\u0006_"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "id", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ownerId", "loggedInGuestId", "type", "kind", "Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;", "manageable", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "startDateTime", "Ljava/util/Date;", "endDateTime", "guests", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/service/model/itinerary/Guest;", ItineraryCacheNewRelicUtils.ATTRIBUTE_FACILITY_ID, "facilityName", "facilityAvatarUrl", "location", "land", "assets", "Lcom/disney/wdpro/service/model/itinerary/Asset;", "status", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItemStatus;", "subType", "Lcom/disney/wdpro/service/model/fastpass/FastPassSubtype;", "allDay", "multipleExperiences", "multipleParks", "multipleLocations", "reservationType", "overrideTimes", "displayStartDate", "displayStartTime", "displayEndDate", "displayEndTime", "showStartTime", "operationalDay", "slot", "modifiable", "cancellable", "recommendation", "experienceEndsBeforeParkClose", "showStartDateTime", "showEndDateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/service/model/itinerary/ItineraryItemStatus;Lcom/disney/wdpro/service/model/fastpass/FastPassSubtype;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;)V", "getId", "()Ljava/lang/String;", "getOwnerId", "getLoggedInGuestId", "getType", "getKind", "()Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;", "getManageable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStartDateTime", "()Ljava/util/Date;", "getEndDateTime", "getGuests", "()Ljava/util/List;", "getFacilityId", "getFacilityName", "getFacilityAvatarUrl", "getLocation", "getLand", "getAssets", "getStatus", "()Lcom/disney/wdpro/service/model/itinerary/ItineraryItemStatus;", "getSubType", "()Lcom/disney/wdpro/service/model/fastpass/FastPassSubtype;", "getAllDay", "getMultipleExperiences", "getMultipleParks", "getMultipleLocations", "getReservationType", "getOverrideTimes", "getDisplayStartDate", "getDisplayStartTime", "getDisplayEndDate", "getDisplayEndTime", "getShowStartTime", "getOperationalDay", "getSlot", "getModifiable", "getCancellable", "getRecommendation", "getExperienceEndsBeforeParkClose", "getShowStartDateTime", "getShowEndDateTime", "isRedeemable", "Builder", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LineEntitlementDetailContract {

    @Nullable
    private final Boolean allDay;

    @Nullable
    private final List<Asset> assets;

    @Nullable
    private final Boolean cancellable;

    @Nullable
    private final String displayEndDate;

    @Nullable
    private final String displayEndTime;

    @Nullable
    private final String displayStartDate;

    @Nullable
    private final String displayStartTime;

    @Nullable
    private final Date endDateTime;

    @Nullable
    private final Boolean experienceEndsBeforeParkClose;

    @Nullable
    private final String facilityAvatarUrl;

    @Nullable
    private final String facilityId;

    @Nullable
    private final String facilityName;

    @Nullable
    private final List<Guest> guests;

    @Nullable
    private final String id;

    @Nullable
    private final LineEntitlementKind kind;

    @Nullable
    private final String land;

    @Nullable
    private final String location;

    @Nullable
    private final String loggedInGuestId;

    @Nullable
    private final Boolean manageable;

    @Nullable
    private final Boolean modifiable;

    @Nullable
    private final Boolean multipleExperiences;

    @Nullable
    private final Boolean multipleLocations;

    @Nullable
    private final Boolean multipleParks;

    @Nullable
    private final String operationalDay;

    @Nullable
    private final Boolean overrideTimes;

    @Nullable
    private final String ownerId;

    @Nullable
    private final Boolean recommendation;

    @Nullable
    private final String reservationType;

    @Nullable
    private final Date showEndDateTime;

    @Nullable
    private final Date showStartDateTime;

    @Nullable
    private final String showStartTime;

    @Nullable
    private final String slot;

    @Nullable
    private final Date startDateTime;

    @Nullable
    private final ItineraryItemStatus status;

    @Nullable
    private final FastPassSubtype subType;

    @Nullable
    private final String type;

    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bn\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BÃ\u0003\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b/\u00100J\u0010\u0010\u0002\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0005\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0016\u0010\t\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010\u0088\u0001J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\r\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0016\u0010\u000e\u001a\u00020\u00002\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fJ\u0010\u0010\u0011\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003J\u0016\u0010\u0016\u001a\u00020\u00002\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000fJ\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ\u0010\u0010 \u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0003J\u0016\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010\u0088\u0001J\u0016\u0010\u001d\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010\u0088\u0001J\u0016\u0010\u001e\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010\u0088\u0001J\u0016\u0010\u001f\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010\u0088\u0001J\u0016\u0010!\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010\u0088\u0001J\u0010\u0010\"\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u0003J\u0010\u0010#\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u0003J\u0010\u0010$\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u0003J\u0010\u0010%\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0003J\u0010\u0010&\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\u0003J\u0010\u0010'\u001a\u00020\u00002\b\u0010'\u001a\u0004\u0018\u00010\u0003J\u0010\u0010(\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010\u0003J\u0016\u0010)\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010\u0088\u0001J\u0016\u0010*\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010\u0088\u0001J\u0016\u0010+\u001a\u00020\u00002\b\u0010+\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010\u0088\u0001J\u0016\u0010,\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\n¢\u0006\u0003\u0010\u0088\u0001J\u0010\u0010-\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010\fJ\u0010\u0010.\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010\fJ\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001J\u001f\u0010\u008b\u0001\u001a\u00020\u00002\n\u0010\u008c\u0001\u001a\u0005\u0018\u00010\u008d\u00012\n\u0010\u008e\u0001\u001a\u0005\u0018\u00010\u008f\u0001J\f\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0093\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u0094\u0001\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\u0095\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010@J\f\u0010\u0096\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\f\u0010\u0097\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0012\u0010\u0098\u0001\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fHÆ\u0003J\f\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009c\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0012\u0010\u009e\u0001\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000fHÆ\u0003J\f\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u0019HÆ\u0003J\f\u0010 \u0001\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u0011\u0010¡\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010@J\u0011\u0010¢\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010@J\u0011\u0010£\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010@J\u0011\u0010¤\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010@J\f\u0010¥\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010¦\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010@J\f\u0010§\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¨\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010©\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010ª\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010«\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010¬\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\f\u0010\u00ad\u0001\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010®\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010@J\u0011\u0010¯\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010@J\u0011\u0010°\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010@J\u0011\u0010±\u0001\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010@J\f\u0010²\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003J\f\u0010³\u0001\u001a\u0004\u0018\u00010\fHÆ\u0003JÌ\u0003\u0010´\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000f2\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0003\u0010µ\u0001J\u0015\u0010¶\u0001\u001a\u00020\n2\t\u0010·\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000b\u0010¸\u0001\u001a\u00030¹\u0001HÖ\u0001J\n\u0010º\u0001\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00102\"\u0004\b6\u00104R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00102\"\u0004\b8\u00104R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00102\"\u0004\b:\u00104R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010C\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001c\u0010\r\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010E\"\u0004\bI\u0010GR\"\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u00102\"\u0004\bO\u00104R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u00102\"\u0004\bQ\u00104R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u00102\"\u0004\bS\u00104R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u00102\"\u0004\bU\u00104R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u00102\"\u0004\bW\u00104R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010K\"\u0004\bY\u0010MR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010C\u001a\u0004\bb\u0010@\"\u0004\bc\u0010BR\u001e\u0010\u001d\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010C\u001a\u0004\bd\u0010@\"\u0004\be\u0010BR\u001e\u0010\u001e\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010C\u001a\u0004\bf\u0010@\"\u0004\bg\u0010BR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010C\u001a\u0004\bh\u0010@\"\u0004\bi\u0010BR\u001c\u0010 \u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u00102\"\u0004\bk\u00104R\u001e\u0010!\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010C\u001a\u0004\bl\u0010@\"\u0004\bm\u0010BR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u00102\"\u0004\bo\u00104R\u001c\u0010#\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u00102\"\u0004\bq\u00104R\u001c\u0010$\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u00102\"\u0004\bs\u00104R\u001c\u0010%\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u00102\"\u0004\bu\u00104R\u001c\u0010&\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u00102\"\u0004\bw\u00104R\u001c\u0010'\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u00102\"\u0004\by\u00104R\u001c\u0010(\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u00102\"\u0004\b{\u00104R\u001e\u0010)\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010C\u001a\u0004\b|\u0010@\"\u0004\b}\u0010BR\u001e\u0010*\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0010\n\u0002\u0010C\u001a\u0004\b~\u0010@\"\u0004\b\u007f\u0010BR \u0010+\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0012\n\u0002\u0010C\u001a\u0005\b\u0080\u0001\u0010@\"\u0005\b\u0081\u0001\u0010BR \u0010,\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u0012\n\u0002\u0010C\u001a\u0005\b\u0082\u0001\u0010@\"\u0005\b\u0083\u0001\u0010BR\u001e\u0010-\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010E\"\u0005\b\u0085\u0001\u0010GR\u001e\u0010.\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010E\"\u0005\b\u0087\u0001\u0010G¨\u0006»\u0001"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract$Builder;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "id", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ownerId", "loggedInGuestId", "type", "kind", "Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;", "manageable", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "startDateTime", "Ljava/util/Date;", "endDateTime", "guests", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/service/model/itinerary/Guest;", ItineraryCacheNewRelicUtils.ATTRIBUTE_FACILITY_ID, "facilityName", "facilityAvatarUrl", "location", "land", "assets", "Lcom/disney/wdpro/service/model/itinerary/Asset;", "status", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItemStatus;", "subType", "Lcom/disney/wdpro/service/model/fastpass/FastPassSubtype;", "allDay", "multipleExperiences", "multipleParks", "multipleLocations", "reservationType", "overrideTimes", "displayStartDate", "displayStartTime", "displayEndDate", "displayEndTime", "showStartTime", "operationalDay", "slot", "modifiable", "cancellable", "recommendation", "experienceEndsBeforeParkClose", "showStartDateTime", "showEndDateTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/service/model/itinerary/ItineraryItemStatus;Lcom/disney/wdpro/service/model/fastpass/FastPassSubtype;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getOwnerId", "setOwnerId", "getLoggedInGuestId", "setLoggedInGuestId", "getType", "setType", "getKind", "()Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;", "setKind", "(Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;)V", "getManageable", "()Ljava/lang/Boolean;", "setManageable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getStartDateTime", "()Ljava/util/Date;", "setStartDateTime", "(Ljava/util/Date;)V", "getEndDateTime", "setEndDateTime", "getGuests", "()Ljava/util/List;", "setGuests", "(Ljava/util/List;)V", "getFacilityId", "setFacilityId", "getFacilityName", "setFacilityName", "getFacilityAvatarUrl", "setFacilityAvatarUrl", "getLocation", "setLocation", "getLand", "setLand", "getAssets", "setAssets", "getStatus", "()Lcom/disney/wdpro/service/model/itinerary/ItineraryItemStatus;", "setStatus", "(Lcom/disney/wdpro/service/model/itinerary/ItineraryItemStatus;)V", "getSubType", "()Lcom/disney/wdpro/service/model/fastpass/FastPassSubtype;", "setSubType", "(Lcom/disney/wdpro/service/model/fastpass/FastPassSubtype;)V", "getAllDay", "setAllDay", "getMultipleExperiences", "setMultipleExperiences", "getMultipleParks", "setMultipleParks", "getMultipleLocations", "setMultipleLocations", "getReservationType", "setReservationType", "getOverrideTimes", "setOverrideTimes", "getDisplayStartDate", "setDisplayStartDate", "getDisplayStartTime", "setDisplayStartTime", "getDisplayEndDate", "setDisplayEndDate", "getDisplayEndTime", "setDisplayEndTime", "getShowStartTime", "setShowStartTime", "getOperationalDay", "setOperationalDay", "getSlot", "setSlot", "getModifiable", "setModifiable", "getCancellable", "setCancellable", "getRecommendation", "setRecommendation", "getExperienceEndsBeforeParkClose", "setExperienceEndsBeforeParkClose", "getShowStartDateTime", "setShowStartDateTime", "getShowEndDateTime", "setShowEndDateTime", "(Ljava/lang/Boolean;)Lcom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract$Builder;", "build", "Lcom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract;", "setLineEntitlementData", "itineraryResponseEntity", "Lcom/disney/wdpro/itinerary_cache/model/entity/ItineraryResponseEntity;", "lineEntitlementItem", "Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementItem;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/service/model/line_entitlement/LineEntitlementKind;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/disney/wdpro/service/model/itinerary/ItineraryItemStatus;Lcom/disney/wdpro/service/model/fastpass/FastPassSubtype;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/Date;Ljava/util/Date;)Lcom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract$Builder;", "equals", "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLineEntitlementDetailContract.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LineEntitlementDetailContract.kt\ncom/disney/wdpro/itinerary_cache/model/contract/LineEntitlementDetailContract$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,225:1\n1#2:226\n*E\n"})
    public static final /* data */ class Builder {

        @Nullable
        private Boolean allDay;

        @Nullable
        private List<? extends Asset> assets;

        @Nullable
        private Boolean cancellable;

        @Nullable
        private String displayEndDate;

        @Nullable
        private String displayEndTime;

        @Nullable
        private String displayStartDate;

        @Nullable
        private String displayStartTime;

        @Nullable
        private Date endDateTime;

        @Nullable
        private Boolean experienceEndsBeforeParkClose;

        @Nullable
        private String facilityAvatarUrl;

        @Nullable
        private String facilityId;

        @Nullable
        private String facilityName;

        @Nullable
        private List<? extends Guest> guests;

        @Nullable
        private String id;

        @Nullable
        private LineEntitlementKind kind;

        @Nullable
        private String land;

        @Nullable
        private String location;

        @Nullable
        private String loggedInGuestId;

        @Nullable
        private Boolean manageable;

        @Nullable
        private Boolean modifiable;

        @Nullable
        private Boolean multipleExperiences;

        @Nullable
        private Boolean multipleLocations;

        @Nullable
        private Boolean multipleParks;

        @Nullable
        private String operationalDay;

        @Nullable
        private Boolean overrideTimes;

        @Nullable
        private String ownerId;

        @Nullable
        private Boolean recommendation;

        @Nullable
        private String reservationType;

        @Nullable
        private Date showEndDateTime;

        @Nullable
        private Date showStartDateTime;

        @Nullable
        private String showStartTime;

        @Nullable
        private String slot;

        @Nullable
        private Date startDateTime;

        @Nullable
        private ItineraryItemStatus status;

        @Nullable
        private FastPassSubtype subType;

        @Nullable
        private String type;

        public Builder() {
            this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 15, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Builder copy$default(Builder builder, String str, String str2, String str3, String str4, LineEntitlementKind lineEntitlementKind, Boolean bool, Date date, Date date2, List list, String str5, String str6, String str7, String str8, String str9, List list2, ItineraryItemStatus itineraryItemStatus, FastPassSubtype fastPassSubtype, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, String str10, Boolean bool6, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Date date3, Date date4, int i, int i2, Object obj) {
            Date date5;
            Date date6;
            String str18 = (i & 1) != 0 ? builder.id : str;
            String str19 = (i & 2) != 0 ? builder.ownerId : str2;
            String str20 = (i & 4) != 0 ? builder.loggedInGuestId : str3;
            String str21 = (i & 8) != 0 ? builder.type : str4;
            LineEntitlementKind lineEntitlementKind2 = (i & 16) != 0 ? builder.kind : lineEntitlementKind;
            Boolean bool11 = (i & 32) != 0 ? builder.manageable : bool;
            Date date7 = (i & 64) != 0 ? builder.startDateTime : date;
            Date date8 = (i & Barcode.ITF) != 0 ? builder.endDateTime : date2;
            List list3 = (i & Barcode.QR_CODE) != 0 ? builder.guests : list;
            String str22 = (i & Barcode.UPC_A) != 0 ? builder.facilityId : str5;
            String str23 = (i & Barcode.UPC_E) != 0 ? builder.facilityName : str6;
            String str24 = (i & Barcode.PDF417) != 0 ? builder.facilityAvatarUrl : str7;
            String str25 = (i & Barcode.AZTEC) != 0 ? builder.location : str8;
            String str26 = (i & 8192) != 0 ? builder.land : str9;
            String str27 = str18;
            List list4 = (i & 16384) != 0 ? builder.assets : list2;
            ItineraryItemStatus itineraryItemStatus2 = (i & 32768) != 0 ? builder.status : itineraryItemStatus;
            FastPassSubtype fastPassSubtype2 = (i & 65536) != 0 ? builder.subType : fastPassSubtype;
            Boolean bool12 = (i & 131072) != 0 ? builder.allDay : bool2;
            Boolean bool13 = (i & 262144) != 0 ? builder.multipleExperiences : bool3;
            Boolean bool14 = (i & 524288) != 0 ? builder.multipleParks : bool4;
            Boolean bool15 = (i & 1048576) != 0 ? builder.multipleLocations : bool5;
            String str28 = (i & 2097152) != 0 ? builder.reservationType : str10;
            Boolean bool16 = (i & 4194304) != 0 ? builder.overrideTimes : bool6;
            String str29 = (i & 8388608) != 0 ? builder.displayStartDate : str11;
            String str30 = (i & 16777216) != 0 ? builder.displayStartTime : str12;
            String str31 = (i & 33554432) != 0 ? builder.displayEndDate : str13;
            String str32 = (i & 67108864) != 0 ? builder.displayEndTime : str14;
            String str33 = (i & 134217728) != 0 ? builder.showStartTime : str15;
            String str34 = (i & 268435456) != 0 ? builder.operationalDay : str16;
            String str35 = (i & 536870912) != 0 ? builder.slot : str17;
            Boolean bool17 = (i & 1073741824) != 0 ? builder.modifiable : bool7;
            Boolean bool18 = (i & Integer.MIN_VALUE) != 0 ? builder.cancellable : bool8;
            Boolean bool19 = (i2 & 1) != 0 ? builder.recommendation : bool9;
            Boolean bool20 = (i2 & 2) != 0 ? builder.experienceEndsBeforeParkClose : bool10;
            Date date9 = (i2 & 4) != 0 ? builder.showStartDateTime : date3;
            if ((i2 & 8) != 0) {
                date6 = date9;
                date5 = builder.showEndDateTime;
            } else {
                date5 = date4;
                date6 = date9;
            }
            return builder.copy(str27, str19, str20, str21, lineEntitlementKind2, bool11, date7, date8, list3, str22, str23, str24, str25, str26, list4, itineraryItemStatus2, fastPassSubtype2, bool12, bool13, bool14, bool15, str28, bool16, str29, str30, str31, str32, str33, str34, str35, bool17, bool18, bool19, bool20, date6, date5);
        }

        @NotNull
        public final Builder allDay(@Nullable Boolean allDay) {
            this.allDay = allDay;
            return this;
        }

        @NotNull
        public final Builder assets(@Nullable List<? extends Asset> assets) {
            this.assets = assets;
            return this;
        }

        @NotNull
        public final LineEntitlementDetailContract build() {
            return new LineEntitlementDetailContract(this.id, this.ownerId, this.loggedInGuestId, this.type, this.kind, this.manageable, this.startDateTime, this.endDateTime, this.guests, this.facilityId, this.facilityName, this.facilityAvatarUrl, this.location, this.land, this.assets, this.status, this.subType, this.allDay, this.multipleExperiences, this.multipleLocations, this.multipleParks, this.reservationType, this.overrideTimes, this.displayStartDate, this.displayStartTime, this.displayEndDate, this.displayEndTime, this.showStartTime, this.operationalDay, this.slot, this.modifiable, this.cancellable, this.recommendation, this.experienceEndsBeforeParkClose, this.showStartDateTime, this.showEndDateTime, null);
        }

        @NotNull
        public final Builder cancellable(@Nullable Boolean cancellable) {
            this.cancellable = cancellable;
            return this;
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getFacilityId() {
            return this.facilityId;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getFacilityName() {
            return this.facilityName;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getFacilityAvatarUrl() {
            return this.facilityAvatarUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getLocation() {
            return this.location;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getLand() {
            return this.land;
        }

        @Nullable
        public final List<Asset> component15() {
            return this.assets;
        }

        @Nullable
        /* JADX INFO: renamed from: component16, reason: from getter */
        public final ItineraryItemStatus getStatus() {
            return this.status;
        }

        @Nullable
        /* JADX INFO: renamed from: component17, reason: from getter */
        public final FastPassSubtype getSubType() {
            return this.subType;
        }

        @Nullable
        /* JADX INFO: renamed from: component18, reason: from getter */
        public final Boolean getAllDay() {
            return this.allDay;
        }

        @Nullable
        /* JADX INFO: renamed from: component19, reason: from getter */
        public final Boolean getMultipleExperiences() {
            return this.multipleExperiences;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getOwnerId() {
            return this.ownerId;
        }

        @Nullable
        /* JADX INFO: renamed from: component20, reason: from getter */
        public final Boolean getMultipleParks() {
            return this.multipleParks;
        }

        @Nullable
        /* JADX INFO: renamed from: component21, reason: from getter */
        public final Boolean getMultipleLocations() {
            return this.multipleLocations;
        }

        @Nullable
        /* JADX INFO: renamed from: component22, reason: from getter */
        public final String getReservationType() {
            return this.reservationType;
        }

        @Nullable
        /* JADX INFO: renamed from: component23, reason: from getter */
        public final Boolean getOverrideTimes() {
            return this.overrideTimes;
        }

        @Nullable
        /* JADX INFO: renamed from: component24, reason: from getter */
        public final String getDisplayStartDate() {
            return this.displayStartDate;
        }

        @Nullable
        /* JADX INFO: renamed from: component25, reason: from getter */
        public final String getDisplayStartTime() {
            return this.displayStartTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component26, reason: from getter */
        public final String getDisplayEndDate() {
            return this.displayEndDate;
        }

        @Nullable
        /* JADX INFO: renamed from: component27, reason: from getter */
        public final String getDisplayEndTime() {
            return this.displayEndTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component28, reason: from getter */
        public final String getShowStartTime() {
            return this.showStartTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component29, reason: from getter */
        public final String getOperationalDay() {
            return this.operationalDay;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLoggedInGuestId() {
            return this.loggedInGuestId;
        }

        @Nullable
        /* JADX INFO: renamed from: component30, reason: from getter */
        public final String getSlot() {
            return this.slot;
        }

        @Nullable
        /* JADX INFO: renamed from: component31, reason: from getter */
        public final Boolean getModifiable() {
            return this.modifiable;
        }

        @Nullable
        /* JADX INFO: renamed from: component32, reason: from getter */
        public final Boolean getCancellable() {
            return this.cancellable;
        }

        @Nullable
        /* JADX INFO: renamed from: component33, reason: from getter */
        public final Boolean getRecommendation() {
            return this.recommendation;
        }

        @Nullable
        /* JADX INFO: renamed from: component34, reason: from getter */
        public final Boolean getExperienceEndsBeforeParkClose() {
            return this.experienceEndsBeforeParkClose;
        }

        @Nullable
        /* JADX INFO: renamed from: component35, reason: from getter */
        public final Date getShowStartDateTime() {
            return this.showStartDateTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component36, reason: from getter */
        public final Date getShowEndDateTime() {
            return this.showEndDateTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final LineEntitlementKind getKind() {
            return this.kind;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final Boolean getManageable() {
            return this.manageable;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final Date getStartDateTime() {
            return this.startDateTime;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final Date getEndDateTime() {
            return this.endDateTime;
        }

        @Nullable
        public final List<Guest> component9() {
            return this.guests;
        }

        @NotNull
        public final Builder copy(@Nullable String id, @Nullable String ownerId, @Nullable String loggedInGuestId, @Nullable String type, @Nullable LineEntitlementKind kind, @Nullable Boolean manageable, @Nullable Date startDateTime, @Nullable Date endDateTime, @Nullable List<? extends Guest> guests, @Nullable String facilityId, @Nullable String facilityName, @Nullable String facilityAvatarUrl, @Nullable String location, @Nullable String land, @Nullable List<? extends Asset> assets, @Nullable ItineraryItemStatus status, @Nullable FastPassSubtype subType, @Nullable Boolean allDay, @Nullable Boolean multipleExperiences, @Nullable Boolean multipleParks, @Nullable Boolean multipleLocations, @Nullable String reservationType, @Nullable Boolean overrideTimes, @Nullable String displayStartDate, @Nullable String displayStartTime, @Nullable String displayEndDate, @Nullable String displayEndTime, @Nullable String showStartTime, @Nullable String operationalDay, @Nullable String slot, @Nullable Boolean modifiable, @Nullable Boolean cancellable, @Nullable Boolean recommendation, @Nullable Boolean experienceEndsBeforeParkClose, @Nullable Date showStartDateTime, @Nullable Date showEndDateTime) {
            return new Builder(id, ownerId, loggedInGuestId, type, kind, manageable, startDateTime, endDateTime, guests, facilityId, facilityName, facilityAvatarUrl, location, land, assets, status, subType, allDay, multipleExperiences, multipleParks, multipleLocations, reservationType, overrideTimes, displayStartDate, displayStartTime, displayEndDate, displayEndTime, showStartTime, operationalDay, slot, modifiable, cancellable, recommendation, experienceEndsBeforeParkClose, showStartDateTime, showEndDateTime);
        }

        @NotNull
        public final Builder displayEndDate(@Nullable String displayEndDate) {
            this.displayEndDate = displayEndDate;
            return this;
        }

        @NotNull
        public final Builder displayEndTime(@Nullable String displayEndTime) {
            this.displayEndTime = displayEndTime;
            return this;
        }

        @NotNull
        public final Builder displayStartDate(@Nullable String displayStartDate) {
            this.displayStartDate = displayStartDate;
            return this;
        }

        @NotNull
        public final Builder displayStartTime(@Nullable String displayStartTime) {
            this.displayStartTime = displayStartTime;
            return this;
        }

        @NotNull
        public final Builder endDateTime(@Nullable Date endDateTime) {
            this.endDateTime = endDateTime;
            return this;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Builder)) {
                return false;
            }
            Builder builder = (Builder) other;
            return Intrinsics.areEqual(this.id, builder.id) && Intrinsics.areEqual(this.ownerId, builder.ownerId) && Intrinsics.areEqual(this.loggedInGuestId, builder.loggedInGuestId) && Intrinsics.areEqual(this.type, builder.type) && this.kind == builder.kind && Intrinsics.areEqual(this.manageable, builder.manageable) && Intrinsics.areEqual(this.startDateTime, builder.startDateTime) && Intrinsics.areEqual(this.endDateTime, builder.endDateTime) && Intrinsics.areEqual(this.guests, builder.guests) && Intrinsics.areEqual(this.facilityId, builder.facilityId) && Intrinsics.areEqual(this.facilityName, builder.facilityName) && Intrinsics.areEqual(this.facilityAvatarUrl, builder.facilityAvatarUrl) && Intrinsics.areEqual(this.location, builder.location) && Intrinsics.areEqual(this.land, builder.land) && Intrinsics.areEqual(this.assets, builder.assets) && this.status == builder.status && this.subType == builder.subType && Intrinsics.areEqual(this.allDay, builder.allDay) && Intrinsics.areEqual(this.multipleExperiences, builder.multipleExperiences) && Intrinsics.areEqual(this.multipleParks, builder.multipleParks) && Intrinsics.areEqual(this.multipleLocations, builder.multipleLocations) && Intrinsics.areEqual(this.reservationType, builder.reservationType) && Intrinsics.areEqual(this.overrideTimes, builder.overrideTimes) && Intrinsics.areEqual(this.displayStartDate, builder.displayStartDate) && Intrinsics.areEqual(this.displayStartTime, builder.displayStartTime) && Intrinsics.areEqual(this.displayEndDate, builder.displayEndDate) && Intrinsics.areEqual(this.displayEndTime, builder.displayEndTime) && Intrinsics.areEqual(this.showStartTime, builder.showStartTime) && Intrinsics.areEqual(this.operationalDay, builder.operationalDay) && Intrinsics.areEqual(this.slot, builder.slot) && Intrinsics.areEqual(this.modifiable, builder.modifiable) && Intrinsics.areEqual(this.cancellable, builder.cancellable) && Intrinsics.areEqual(this.recommendation, builder.recommendation) && Intrinsics.areEqual(this.experienceEndsBeforeParkClose, builder.experienceEndsBeforeParkClose) && Intrinsics.areEqual(this.showStartDateTime, builder.showStartDateTime) && Intrinsics.areEqual(this.showEndDateTime, builder.showEndDateTime);
        }

        @NotNull
        public final Builder experienceEndsBeforeParkClose(@Nullable Boolean experienceEndsBeforeParkClose) {
            this.experienceEndsBeforeParkClose = experienceEndsBeforeParkClose;
            return this;
        }

        @NotNull
        public final Builder facilityAvatarUrl(@Nullable String facilityAvatarUrl) {
            this.facilityAvatarUrl = facilityAvatarUrl;
            return this;
        }

        @NotNull
        public final Builder facilityId(@Nullable String facilityId) {
            this.facilityId = facilityId;
            return this;
        }

        @NotNull
        public final Builder facilityName(@Nullable String facilityName) {
            this.facilityName = facilityName;
            return this;
        }

        @Nullable
        public final Boolean getAllDay() {
            return this.allDay;
        }

        @Nullable
        public final List<Asset> getAssets() {
            return this.assets;
        }

        @Nullable
        public final Boolean getCancellable() {
            return this.cancellable;
        }

        @Nullable
        public final String getDisplayEndDate() {
            return this.displayEndDate;
        }

        @Nullable
        public final String getDisplayEndTime() {
            return this.displayEndTime;
        }

        @Nullable
        public final String getDisplayStartDate() {
            return this.displayStartDate;
        }

        @Nullable
        public final String getDisplayStartTime() {
            return this.displayStartTime;
        }

        @Nullable
        public final Date getEndDateTime() {
            return this.endDateTime;
        }

        @Nullable
        public final Boolean getExperienceEndsBeforeParkClose() {
            return this.experienceEndsBeforeParkClose;
        }

        @Nullable
        public final String getFacilityAvatarUrl() {
            return this.facilityAvatarUrl;
        }

        @Nullable
        public final String getFacilityId() {
            return this.facilityId;
        }

        @Nullable
        public final String getFacilityName() {
            return this.facilityName;
        }

        @Nullable
        public final List<Guest> getGuests() {
            return this.guests;
        }

        @Nullable
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final LineEntitlementKind getKind() {
            return this.kind;
        }

        @Nullable
        public final String getLand() {
            return this.land;
        }

        @Nullable
        public final String getLocation() {
            return this.location;
        }

        @Nullable
        public final String getLoggedInGuestId() {
            return this.loggedInGuestId;
        }

        @Nullable
        public final Boolean getManageable() {
            return this.manageable;
        }

        @Nullable
        public final Boolean getModifiable() {
            return this.modifiable;
        }

        @Nullable
        public final Boolean getMultipleExperiences() {
            return this.multipleExperiences;
        }

        @Nullable
        public final Boolean getMultipleLocations() {
            return this.multipleLocations;
        }

        @Nullable
        public final Boolean getMultipleParks() {
            return this.multipleParks;
        }

        @Nullable
        public final String getOperationalDay() {
            return this.operationalDay;
        }

        @Nullable
        public final Boolean getOverrideTimes() {
            return this.overrideTimes;
        }

        @Nullable
        public final String getOwnerId() {
            return this.ownerId;
        }

        @Nullable
        public final Boolean getRecommendation() {
            return this.recommendation;
        }

        @Nullable
        public final String getReservationType() {
            return this.reservationType;
        }

        @Nullable
        public final Date getShowEndDateTime() {
            return this.showEndDateTime;
        }

        @Nullable
        public final Date getShowStartDateTime() {
            return this.showStartDateTime;
        }

        @Nullable
        public final String getShowStartTime() {
            return this.showStartTime;
        }

        @Nullable
        public final String getSlot() {
            return this.slot;
        }

        @Nullable
        public final Date getStartDateTime() {
            return this.startDateTime;
        }

        @Nullable
        public final ItineraryItemStatus getStatus() {
            return this.status;
        }

        @Nullable
        public final FastPassSubtype getSubType() {
            return this.subType;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @NotNull
        public final Builder guests(@Nullable List<? extends Guest> guests) {
            this.guests = guests;
            return this;
        }

        public int hashCode() {
            String str = this.id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.ownerId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.loggedInGuestId;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.type;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            LineEntitlementKind lineEntitlementKind = this.kind;
            int iHashCode5 = (iHashCode4 + (lineEntitlementKind == null ? 0 : lineEntitlementKind.hashCode())) * 31;
            Boolean bool = this.manageable;
            int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
            Date date = this.startDateTime;
            int iHashCode7 = (iHashCode6 + (date == null ? 0 : date.hashCode())) * 31;
            Date date2 = this.endDateTime;
            int iHashCode8 = (iHashCode7 + (date2 == null ? 0 : date2.hashCode())) * 31;
            List<? extends Guest> list = this.guests;
            int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
            String str5 = this.facilityId;
            int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.facilityName;
            int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.facilityAvatarUrl;
            int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.location;
            int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.land;
            int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
            List<? extends Asset> list2 = this.assets;
            int iHashCode15 = (iHashCode14 + (list2 == null ? 0 : list2.hashCode())) * 31;
            ItineraryItemStatus itineraryItemStatus = this.status;
            int iHashCode16 = (iHashCode15 + (itineraryItemStatus == null ? 0 : itineraryItemStatus.hashCode())) * 31;
            FastPassSubtype fastPassSubtype = this.subType;
            int iHashCode17 = (iHashCode16 + (fastPassSubtype == null ? 0 : fastPassSubtype.hashCode())) * 31;
            Boolean bool2 = this.allDay;
            int iHashCode18 = (iHashCode17 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            Boolean bool3 = this.multipleExperiences;
            int iHashCode19 = (iHashCode18 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
            Boolean bool4 = this.multipleParks;
            int iHashCode20 = (iHashCode19 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
            Boolean bool5 = this.multipleLocations;
            int iHashCode21 = (iHashCode20 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
            String str10 = this.reservationType;
            int iHashCode22 = (iHashCode21 + (str10 == null ? 0 : str10.hashCode())) * 31;
            Boolean bool6 = this.overrideTimes;
            int iHashCode23 = (iHashCode22 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
            String str11 = this.displayStartDate;
            int iHashCode24 = (iHashCode23 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.displayStartTime;
            int iHashCode25 = (iHashCode24 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.displayEndDate;
            int iHashCode26 = (iHashCode25 + (str13 == null ? 0 : str13.hashCode())) * 31;
            String str14 = this.displayEndTime;
            int iHashCode27 = (iHashCode26 + (str14 == null ? 0 : str14.hashCode())) * 31;
            String str15 = this.showStartTime;
            int iHashCode28 = (iHashCode27 + (str15 == null ? 0 : str15.hashCode())) * 31;
            String str16 = this.operationalDay;
            int iHashCode29 = (iHashCode28 + (str16 == null ? 0 : str16.hashCode())) * 31;
            String str17 = this.slot;
            int iHashCode30 = (iHashCode29 + (str17 == null ? 0 : str17.hashCode())) * 31;
            Boolean bool7 = this.modifiable;
            int iHashCode31 = (iHashCode30 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
            Boolean bool8 = this.cancellable;
            int iHashCode32 = (iHashCode31 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
            Boolean bool9 = this.recommendation;
            int iHashCode33 = (iHashCode32 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
            Boolean bool10 = this.experienceEndsBeforeParkClose;
            int iHashCode34 = (iHashCode33 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
            Date date3 = this.showStartDateTime;
            int iHashCode35 = (iHashCode34 + (date3 == null ? 0 : date3.hashCode())) * 31;
            Date date4 = this.showEndDateTime;
            return iHashCode35 + (date4 != null ? date4.hashCode() : 0);
        }

        @NotNull
        public final Builder id(@Nullable String id) {
            this.id = id;
            return this;
        }

        @NotNull
        public final Builder kind(@Nullable LineEntitlementKind kind) {
            this.kind = kind;
            return this;
        }

        @NotNull
        public final Builder land(@Nullable String land) {
            this.land = land;
            return this;
        }

        @NotNull
        public final Builder location(@Nullable String location) {
            this.location = location;
            return this;
        }

        @NotNull
        public final Builder loggedInGuestId(@Nullable String loggedInGuestId) {
            this.loggedInGuestId = loggedInGuestId;
            return this;
        }

        @NotNull
        public final Builder manageable(@Nullable Boolean manageable) {
            this.manageable = manageable;
            return this;
        }

        @NotNull
        public final Builder modifiable(@Nullable Boolean modifiable) {
            this.modifiable = modifiable;
            return this;
        }

        @NotNull
        public final Builder multipleExperiences(@Nullable Boolean multipleExperiences) {
            this.multipleExperiences = multipleExperiences;
            return this;
        }

        @NotNull
        public final Builder multipleLocations(@Nullable Boolean multipleLocations) {
            this.multipleLocations = multipleLocations;
            return this;
        }

        @NotNull
        public final Builder multipleParks(@Nullable Boolean multipleParks) {
            this.multipleParks = multipleParks;
            return this;
        }

        @NotNull
        public final Builder operationalDay(@Nullable String operationalDay) {
            this.operationalDay = operationalDay;
            return this;
        }

        @NotNull
        public final Builder overrideTimes(@Nullable Boolean overrideTimes) {
            this.overrideTimes = overrideTimes;
            return this;
        }

        @NotNull
        public final Builder ownerId(@Nullable String ownerId) {
            this.ownerId = ownerId;
            return this;
        }

        @NotNull
        public final Builder recommendation(@Nullable Boolean recommendation) {
            this.recommendation = recommendation;
            return this;
        }

        @NotNull
        public final Builder reservationType(@Nullable String reservationType) {
            this.reservationType = reservationType;
            return this;
        }

        public final void setAllDay(@Nullable Boolean bool) {
            this.allDay = bool;
        }

        public final void setAssets(@Nullable List<? extends Asset> list) {
            this.assets = list;
        }

        public final void setCancellable(@Nullable Boolean bool) {
            this.cancellable = bool;
        }

        public final void setDisplayEndDate(@Nullable String str) {
            this.displayEndDate = str;
        }

        public final void setDisplayEndTime(@Nullable String str) {
            this.displayEndTime = str;
        }

        public final void setDisplayStartDate(@Nullable String str) {
            this.displayStartDate = str;
        }

        public final void setDisplayStartTime(@Nullable String str) {
            this.displayStartTime = str;
        }

        public final void setEndDateTime(@Nullable Date date) {
            this.endDateTime = date;
        }

        public final void setExperienceEndsBeforeParkClose(@Nullable Boolean bool) {
            this.experienceEndsBeforeParkClose = bool;
        }

        public final void setFacilityAvatarUrl(@Nullable String str) {
            this.facilityAvatarUrl = str;
        }

        public final void setFacilityId(@Nullable String str) {
            this.facilityId = str;
        }

        public final void setFacilityName(@Nullable String str) {
            this.facilityName = str;
        }

        public final void setGuests(@Nullable List<? extends Guest> list) {
            this.guests = list;
        }

        public final void setId(@Nullable String str) {
            this.id = str;
        }

        public final void setKind(@Nullable LineEntitlementKind lineEntitlementKind) {
            this.kind = lineEntitlementKind;
        }

        public final void setLand(@Nullable String str) {
            this.land = str;
        }

        @NotNull
        public final Builder setLineEntitlementData(@Nullable ItineraryResponseEntity itineraryResponseEntity, @Nullable LineEntitlementItem lineEntitlementItem) {
            SecurityStringWrapper loggedInGuestId;
            this.id = lineEntitlementItem != null ? lineEntitlementItem.getId() : null;
            this.ownerId = lineEntitlementItem != null ? lineEntitlementItem.getOwnerId() : null;
            this.loggedInGuestId = (itineraryResponseEntity == null || (loggedInGuestId = itineraryResponseEntity.getLoggedInGuestId()) == null) ? null : loggedInGuestId.getValue();
            this.type = lineEntitlementItem != null ? lineEntitlementItem.getType() : null;
            this.kind = lineEntitlementItem != null ? lineEntitlementItem.getKind() : null;
            this.manageable = lineEntitlementItem != null ? Boolean.valueOf(lineEntitlementItem.isManageable()) : null;
            this.startDateTime = lineEntitlementItem != null ? lineEntitlementItem.getStartDateTime() : null;
            this.endDateTime = lineEntitlementItem != null ? lineEntitlementItem.getEndDateTime() : null;
            this.guests = lineEntitlementItem != null ? lineEntitlementItem.getGuests() : null;
            this.facilityId = lineEntitlementItem != null ? lineEntitlementItem.getFacilityId() : null;
            this.facilityName = lineEntitlementItem != null ? lineEntitlementItem.getFacilityName() : null;
            this.facilityAvatarUrl = lineEntitlementItem != null ? lineEntitlementItem.getFacilityAvatarUrl() : null;
            this.location = lineEntitlementItem != null ? lineEntitlementItem.getLocation() : null;
            this.land = lineEntitlementItem != null ? lineEntitlementItem.getLand() : null;
            this.assets = lineEntitlementItem != null ? lineEntitlementItem.getAssets() : null;
            this.status = lineEntitlementItem != null ? lineEntitlementItem.getStatus() : null;
            this.subType = FastPassSubtype.UNKNOWN;
            this.allDay = lineEntitlementItem != null ? Boolean.valueOf(lineEntitlementItem.isAllDay()) : null;
            this.multipleExperiences = lineEntitlementItem != null ? Boolean.valueOf(lineEntitlementItem.hasMultipleExperiences()) : null;
            this.multipleLocations = lineEntitlementItem != null ? Boolean.valueOf(lineEntitlementItem.hasMultipleLocations()) : null;
            this.multipleParks = lineEntitlementItem != null ? Boolean.valueOf(lineEntitlementItem.hasMultipleParks()) : null;
            this.reservationType = lineEntitlementItem != null ? lineEntitlementItem.getReservationType() : null;
            this.overrideTimes = lineEntitlementItem != null ? Boolean.valueOf(lineEntitlementItem.hasOverrideTimes()) : null;
            this.displayStartDate = lineEntitlementItem != null ? lineEntitlementItem.getDisplayStartDate() : null;
            this.displayStartTime = lineEntitlementItem != null ? lineEntitlementItem.getDisplayStartTime() : null;
            this.displayEndDate = lineEntitlementItem != null ? lineEntitlementItem.getDisplayEndDate() : null;
            this.displayEndTime = lineEntitlementItem != null ? lineEntitlementItem.getDisplayEndTime() : null;
            this.showStartTime = lineEntitlementItem != null ? lineEntitlementItem.getShowStartTime() : null;
            this.operationalDay = lineEntitlementItem != null ? lineEntitlementItem.getOperationalDay() : null;
            this.slot = lineEntitlementItem != null ? lineEntitlementItem.getSlot() : null;
            this.modifiable = lineEntitlementItem != null ? Boolean.valueOf(lineEntitlementItem.isModifiable()) : null;
            this.cancellable = lineEntitlementItem != null ? Boolean.valueOf(lineEntitlementItem.isCancellable()) : null;
            this.recommendation = lineEntitlementItem != null ? Boolean.valueOf(lineEntitlementItem.isRecommendation()) : null;
            this.experienceEndsBeforeParkClose = lineEntitlementItem != null ? Boolean.valueOf(lineEntitlementItem.getExperienceEndsBeforeParkClose()) : null;
            this.showStartDateTime = lineEntitlementItem != null ? lineEntitlementItem.getShowStartDateTime() : null;
            this.showEndDateTime = lineEntitlementItem != null ? lineEntitlementItem.getShowEndDateTime() : null;
            return this;
        }

        public final void setLocation(@Nullable String str) {
            this.location = str;
        }

        public final void setLoggedInGuestId(@Nullable String str) {
            this.loggedInGuestId = str;
        }

        public final void setManageable(@Nullable Boolean bool) {
            this.manageable = bool;
        }

        public final void setModifiable(@Nullable Boolean bool) {
            this.modifiable = bool;
        }

        public final void setMultipleExperiences(@Nullable Boolean bool) {
            this.multipleExperiences = bool;
        }

        public final void setMultipleLocations(@Nullable Boolean bool) {
            this.multipleLocations = bool;
        }

        public final void setMultipleParks(@Nullable Boolean bool) {
            this.multipleParks = bool;
        }

        public final void setOperationalDay(@Nullable String str) {
            this.operationalDay = str;
        }

        public final void setOverrideTimes(@Nullable Boolean bool) {
            this.overrideTimes = bool;
        }

        public final void setOwnerId(@Nullable String str) {
            this.ownerId = str;
        }

        public final void setRecommendation(@Nullable Boolean bool) {
            this.recommendation = bool;
        }

        public final void setReservationType(@Nullable String str) {
            this.reservationType = str;
        }

        public final void setShowEndDateTime(@Nullable Date date) {
            this.showEndDateTime = date;
        }

        public final void setShowStartDateTime(@Nullable Date date) {
            this.showStartDateTime = date;
        }

        public final void setShowStartTime(@Nullable String str) {
            this.showStartTime = str;
        }

        public final void setSlot(@Nullable String str) {
            this.slot = str;
        }

        public final void setStartDateTime(@Nullable Date date) {
            this.startDateTime = date;
        }

        public final void setStatus(@Nullable ItineraryItemStatus itineraryItemStatus) {
            this.status = itineraryItemStatus;
        }

        public final void setSubType(@Nullable FastPassSubtype fastPassSubtype) {
            this.subType = fastPassSubtype;
        }

        public final void setType(@Nullable String str) {
            this.type = str;
        }

        @NotNull
        public final Builder showEndDateTime(@Nullable Date showEndDateTime) {
            this.showEndDateTime = showEndDateTime;
            return this;
        }

        @NotNull
        public final Builder showStartDateTime(@Nullable Date showStartDateTime) {
            this.showStartDateTime = showStartDateTime;
            return this;
        }

        @NotNull
        public final Builder showStartTime(@Nullable String showStartTime) {
            this.showStartTime = showStartTime;
            return this;
        }

        @NotNull
        public final Builder slot(@Nullable String slot) {
            this.slot = slot;
            return this;
        }

        @NotNull
        public final Builder startDateTime(@Nullable Date startDateTime) {
            this.startDateTime = startDateTime;
            return this;
        }

        @NotNull
        public final Builder status(@Nullable ItineraryItemStatus status) {
            this.status = status;
            return this;
        }

        @NotNull
        public final Builder subType(@Nullable FastPassSubtype subType) {
            this.subType = subType;
            return this;
        }

        @NotNull
        public String toString() {
            return "Builder(id=" + this.id + ", ownerId=" + this.ownerId + ", loggedInGuestId=" + this.loggedInGuestId + ", type=" + this.type + ", kind=" + this.kind + ", manageable=" + this.manageable + ", startDateTime=" + this.startDateTime + ", endDateTime=" + this.endDateTime + ", guests=" + this.guests + ", facilityId=" + this.facilityId + ", facilityName=" + this.facilityName + ", facilityAvatarUrl=" + this.facilityAvatarUrl + ", location=" + this.location + ", land=" + this.land + ", assets=" + this.assets + ", status=" + this.status + ", subType=" + this.subType + ", allDay=" + this.allDay + ", multipleExperiences=" + this.multipleExperiences + ", multipleParks=" + this.multipleParks + ", multipleLocations=" + this.multipleLocations + ", reservationType=" + this.reservationType + ", overrideTimes=" + this.overrideTimes + ", displayStartDate=" + this.displayStartDate + ", displayStartTime=" + this.displayStartTime + ", displayEndDate=" + this.displayEndDate + ", displayEndTime=" + this.displayEndTime + ", showStartTime=" + this.showStartTime + ", operationalDay=" + this.operationalDay + ", slot=" + this.slot + ", modifiable=" + this.modifiable + ", cancellable=" + this.cancellable + ", recommendation=" + this.recommendation + ", experienceEndsBeforeParkClose=" + this.experienceEndsBeforeParkClose + ", showStartDateTime=" + this.showStartDateTime + ", showEndDateTime=" + this.showEndDateTime + ")";
        }

        @NotNull
        public final Builder type(@Nullable String type) {
            this.type = type;
            return this;
        }

        public Builder(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable LineEntitlementKind lineEntitlementKind, @Nullable Boolean bool, @Nullable Date date, @Nullable Date date2, @Nullable List<? extends Guest> list, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable List<? extends Asset> list2, @Nullable ItineraryItemStatus itineraryItemStatus, @Nullable FastPassSubtype fastPassSubtype, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable Boolean bool5, @Nullable String str10, @Nullable Boolean bool6, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable Boolean bool7, @Nullable Boolean bool8, @Nullable Boolean bool9, @Nullable Boolean bool10, @Nullable Date date3, @Nullable Date date4) {
            this.id = str;
            this.ownerId = str2;
            this.loggedInGuestId = str3;
            this.type = str4;
            this.kind = lineEntitlementKind;
            this.manageable = bool;
            this.startDateTime = date;
            this.endDateTime = date2;
            this.guests = list;
            this.facilityId = str5;
            this.facilityName = str6;
            this.facilityAvatarUrl = str7;
            this.location = str8;
            this.land = str9;
            this.assets = list2;
            this.status = itineraryItemStatus;
            this.subType = fastPassSubtype;
            this.allDay = bool2;
            this.multipleExperiences = bool3;
            this.multipleParks = bool4;
            this.multipleLocations = bool5;
            this.reservationType = str10;
            this.overrideTimes = bool6;
            this.displayStartDate = str11;
            this.displayStartTime = str12;
            this.displayEndDate = str13;
            this.displayEndTime = str14;
            this.showStartTime = str15;
            this.operationalDay = str16;
            this.slot = str17;
            this.modifiable = bool7;
            this.cancellable = bool8;
            this.recommendation = bool9;
            this.experienceEndsBeforeParkClose = bool10;
            this.showStartDateTime = date3;
            this.showEndDateTime = date4;
        }

        public /* synthetic */ Builder(String str, String str2, String str3, String str4, LineEntitlementKind lineEntitlementKind, Boolean bool, Date date, Date date2, List list, String str5, String str6, String str7, String str8, String str9, List list2, ItineraryItemStatus itineraryItemStatus, FastPassSubtype fastPassSubtype, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, String str10, Boolean bool6, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Date date3, Date date4, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : lineEntitlementKind, (i & 32) != 0 ? null : bool, (i & 64) != 0 ? null : date, (i & Barcode.ITF) != 0 ? null : date2, (i & Barcode.QR_CODE) != 0 ? null : list, (i & Barcode.UPC_A) != 0 ? null : str5, (i & Barcode.UPC_E) != 0 ? null : str6, (i & Barcode.PDF417) != 0 ? null : str7, (i & Barcode.AZTEC) != 0 ? null : str8, (i & 8192) != 0 ? null : str9, (i & 16384) != 0 ? null : list2, (i & 32768) != 0 ? null : itineraryItemStatus, (i & 65536) != 0 ? null : fastPassSubtype, (i & 131072) != 0 ? null : bool2, (i & 262144) != 0 ? null : bool3, (i & 524288) != 0 ? null : bool4, (i & 1048576) != 0 ? null : bool5, (i & 2097152) != 0 ? null : str10, (i & 4194304) != 0 ? null : bool6, (i & 8388608) != 0 ? null : str11, (i & 16777216) != 0 ? null : str12, (i & 33554432) != 0 ? null : str13, (i & 67108864) != 0 ? null : str14, (i & 134217728) != 0 ? null : str15, (i & 268435456) != 0 ? null : str16, (i & 536870912) != 0 ? null : str17, (i & 1073741824) != 0 ? null : bool7, (i & Integer.MIN_VALUE) != 0 ? null : bool8, (i2 & 1) != 0 ? null : bool9, (i2 & 2) != 0 ? null : bool10, (i2 & 4) != 0 ? null : date3, (i2 & 8) != 0 ? null : date4);
        }
    }

    public /* synthetic */ LineEntitlementDetailContract(String str, String str2, String str3, String str4, LineEntitlementKind lineEntitlementKind, Boolean bool, Date date, Date date2, List list, String str5, String str6, String str7, String str8, String str9, List list2, ItineraryItemStatus itineraryItemStatus, FastPassSubtype fastPassSubtype, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, String str10, Boolean bool6, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Date date3, Date date4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, lineEntitlementKind, bool, date, date2, list, str5, str6, str7, str8, str9, list2, itineraryItemStatus, fastPassSubtype, bool2, bool3, bool4, bool5, str10, bool6, str11, str12, str13, str14, str15, str16, str17, bool7, bool8, bool9, bool10, date3, date4);
    }

    @Nullable
    public final Boolean getAllDay() {
        return this.allDay;
    }

    @Nullable
    public final List<Asset> getAssets() {
        return this.assets;
    }

    @Nullable
    public final Boolean getCancellable() {
        return this.cancellable;
    }

    @Nullable
    public final String getDisplayEndDate() {
        return this.displayEndDate;
    }

    @Nullable
    public final String getDisplayEndTime() {
        return this.displayEndTime;
    }

    @Nullable
    public final String getDisplayStartDate() {
        return this.displayStartDate;
    }

    @Nullable
    public final String getDisplayStartTime() {
        return this.displayStartTime;
    }

    @Nullable
    public final Date getEndDateTime() {
        return this.endDateTime;
    }

    @Nullable
    public final Boolean getExperienceEndsBeforeParkClose() {
        return this.experienceEndsBeforeParkClose;
    }

    @Nullable
    public final String getFacilityAvatarUrl() {
        return this.facilityAvatarUrl;
    }

    @Nullable
    public final String getFacilityId() {
        return this.facilityId;
    }

    @Nullable
    public final String getFacilityName() {
        return this.facilityName;
    }

    @Nullable
    public final List<Guest> getGuests() {
        return this.guests;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final LineEntitlementKind getKind() {
        return this.kind;
    }

    @Nullable
    public final String getLand() {
        return this.land;
    }

    @Nullable
    public final String getLocation() {
        return this.location;
    }

    @Nullable
    public final String getLoggedInGuestId() {
        return this.loggedInGuestId;
    }

    @Nullable
    public final Boolean getManageable() {
        return this.manageable;
    }

    @Nullable
    public final Boolean getModifiable() {
        return this.modifiable;
    }

    @Nullable
    public final Boolean getMultipleExperiences() {
        return this.multipleExperiences;
    }

    @Nullable
    public final Boolean getMultipleLocations() {
        return this.multipleLocations;
    }

    @Nullable
    public final Boolean getMultipleParks() {
        return this.multipleParks;
    }

    @Nullable
    public final String getOperationalDay() {
        return this.operationalDay;
    }

    @Nullable
    public final Boolean getOverrideTimes() {
        return this.overrideTimes;
    }

    @Nullable
    public final String getOwnerId() {
        return this.ownerId;
    }

    @Nullable
    public final Boolean getRecommendation() {
        return this.recommendation;
    }

    @Nullable
    public final String getReservationType() {
        return this.reservationType;
    }

    @Nullable
    public final Date getShowEndDateTime() {
        return this.showEndDateTime;
    }

    @Nullable
    public final Date getShowStartDateTime() {
        return this.showStartDateTime;
    }

    @Nullable
    public final String getShowStartTime() {
        return this.showStartTime;
    }

    @Nullable
    public final String getSlot() {
        return this.slot;
    }

    @Nullable
    public final Date getStartDateTime() {
        return this.startDateTime;
    }

    @Nullable
    public final ItineraryItemStatus getStatus() {
        return this.status;
    }

    @Nullable
    public final FastPassSubtype getSubType() {
        return this.subType;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public final boolean isRedeemable() {
        List<Guest> list = this.guests;
        if (list == null) {
            return false;
        }
        Iterator<Guest> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isRedeemable()) {
                return true;
            }
        }
        return false;
    }

    private LineEntitlementDetailContract(String str, String str2, String str3, String str4, LineEntitlementKind lineEntitlementKind, Boolean bool, Date date, Date date2, List<? extends Guest> list, String str5, String str6, String str7, String str8, String str9, List<? extends Asset> list2, ItineraryItemStatus itineraryItemStatus, FastPassSubtype fastPassSubtype, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, String str10, Boolean bool6, String str11, String str12, String str13, String str14, String str15, String str16, String str17, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Date date3, Date date4) {
        this.id = str;
        this.ownerId = str2;
        this.loggedInGuestId = str3;
        this.type = str4;
        this.kind = lineEntitlementKind;
        this.manageable = bool;
        this.startDateTime = date;
        this.endDateTime = date2;
        this.guests = list;
        this.facilityId = str5;
        this.facilityName = str6;
        this.facilityAvatarUrl = str7;
        this.location = str8;
        this.land = str9;
        this.assets = list2;
        this.status = itineraryItemStatus;
        this.subType = fastPassSubtype;
        this.allDay = bool2;
        this.multipleExperiences = bool3;
        this.multipleParks = bool4;
        this.multipleLocations = bool5;
        this.reservationType = str10;
        this.overrideTimes = bool6;
        this.displayStartDate = str11;
        this.displayStartTime = str12;
        this.displayEndDate = str13;
        this.displayEndTime = str14;
        this.showStartTime = str15;
        this.operationalDay = str16;
        this.slot = str17;
        this.modifiable = bool7;
        this.cancellable = bool8;
        this.recommendation = bool9;
        this.experienceEndsBeforeParkClose = bool10;
        this.showStartDateTime = date3;
        this.showEndDateTime = date4;
    }
}
