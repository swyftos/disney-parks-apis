package com.disney.wdpro.itinerary_cache.couchbase;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u000b+,-./012345B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0019\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0018R\u0013\u0010\u001f\u001a\u0004\u0018\u00010 ¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010#\u001a\u0004\u0018\u00010$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001f\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u00066"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO;", "Ljava/io/Serializable;", "<init>", "()V", "id", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getId", "()Ljava/lang/String;", "name", "getName", "version", "getVersion", "landingScreenName", "getLandingScreenName", "noPlansDescriptionText", "getNoPlansDescriptionText", "detailScreen", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$DetailScreenDTO;", "getDetailScreen", "()Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$DetailScreenDTO;", "cards", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$CardDTO;", "getCards", "()Ljava/util/List;", "cardCTAs", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$CardCtaDto;", "getCardCTAs", "ctas", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$CTADTO;", "getCtas", "parkPassBaseUrl", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$ParkPassBaseUrlDTO;", "getParkPassBaseUrl", "()Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$ParkPassBaseUrlDTO;", "services", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$ServicesDTO;", "getServices", "()Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$ServicesDTO;", "strings", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getStrings", "()Ljava/util/Map;", "ParkPassBaseUrlDTO", "ServicesDTO", "HeaderDTO", "CardDTO", "CardSubtypeDTO", "MediaDTO", "CardCtaDto", "CTADTO", "DetailScreenDTO", "DetailDescriptionDTO", "LLCTADTO", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MyPlansDTO implements Serializable {

    @Nullable
    private final List<CardCtaDto> cardCTAs;

    @Nullable
    private final List<CardDTO> cards;

    @Nullable
    private final List<CTADTO> ctas;

    @Nullable
    private final DetailScreenDTO detailScreen;

    @Nullable
    private final String id;

    @Nullable
    private final String landingScreenName;

    @Nullable
    private final String name;

    @Nullable
    private final String noPlansDescriptionText;

    @Nullable
    private final ParkPassBaseUrlDTO parkPassBaseUrl;

    @Nullable
    private final ServicesDTO services;

    @Nullable
    private final Map<String, String> strings;

    @Nullable
    private final String version;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$CTADTO;", "Ljava/io/Serializable;", "<init>", "()V", "actionLinkText", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getActionLinkText", "()Ljava/lang/String;", "headerText", "getHeaderText", "value", "getValue", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CTADTO implements Serializable {

        @Nullable
        private final String actionLinkText;

        @Nullable
        private final String headerText;

        @Nullable
        private final String value;

        @Nullable
        public final String getActionLinkText() {
            return this.actionLinkText;
        }

        @Nullable
        public final String getHeaderText() {
            return this.headerText;
        }

        @Nullable
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$CardCtaDto;", "Ljava/io/Serializable;", "<init>", "()V", "displayMessageCheckmark", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getDisplayMessageCheckmark", "()Z", "message", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getMessage", "()Ljava/lang/String;", "primaryCTAAction", "getPrimaryCTAAction", "primaryCTATitle", "getPrimaryCTATitle", "value", "getValue", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CardCtaDto implements Serializable {
        private final boolean displayMessageCheckmark;

        @Nullable
        private final String message;

        @Nullable
        private final String primaryCTAAction;

        @Nullable
        private final String primaryCTATitle;

        @Nullable
        private final String value;

        public final boolean getDisplayMessageCheckmark() {
            return this.displayMessageCheckmark;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getPrimaryCTAAction() {
            return this.primaryCTAAction;
        }

        @Nullable
        public final String getPrimaryCTATitle() {
            return this.primaryCTATitle;
        }

        @Nullable
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$CardDTO;", "Ljava/io/Serializable;", "<init>", "()V", "type", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getType", "()Ljava/lang/String;", "subtypes", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$CardSubtypeDTO;", "getSubtypes", "()Ljava/util/List;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CardDTO implements Serializable {

        @Nullable
        private final List<CardSubtypeDTO> subtypes;

        @Nullable
        private final String type;

        @Nullable
        public final List<CardSubtypeDTO> getSubtypes() {
            return this.subtypes;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0007R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$CardSubtypeDTO;", "Ljava/io/Serializable;", "<init>", "()V", "value", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getValue", "()Ljava/lang/String;", "header", "getHeader", "media", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$MediaDTO;", "getMedia", "()Ljava/util/List;", "detailText", "getDetailText", "subHeader", "getSubHeader", "icon", "getIcon", "ctaType", "getCtaType", "dateLabel", "getDateLabel", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class CardSubtypeDTO implements Serializable {

        @Nullable
        private final String ctaType;

        @Nullable
        private final String dateLabel;

        @Nullable
        private final String detailText;

        @Nullable
        private final String header;

        @Nullable
        private final String icon;

        @Nullable
        private final List<MediaDTO> media;

        @Nullable
        private final String subHeader;

        @Nullable
        private final String value;

        @Nullable
        public final String getCtaType() {
            return this.ctaType;
        }

        @Nullable
        public final String getDateLabel() {
            return this.dateLabel;
        }

        @Nullable
        public final String getDetailText() {
            return this.detailText;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final String getIcon() {
            return this.icon;
        }

        @Nullable
        public final List<MediaDTO> getMedia() {
            return this.media;
        }

        @Nullable
        public final String getSubHeader() {
            return this.subHeader;
        }

        @Nullable
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$DetailDescriptionDTO;", "Ljava/io/Serializable;", "<init>", "()V", "accessibility", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getAccessibility", "()Ljava/lang/String;", "title", "getTitle", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DetailDescriptionDTO implements Serializable {

        @Nullable
        private final String accessibility;

        @Nullable
        private final String title;

        @Nullable
        public final String getAccessibility() {
            return this.accessibility;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0007R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0007R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0007R\u0013\u0010 \u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0007R\u0013\u0010\"\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0007R\u0013\u0010$\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u0013\u0010&\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0007R\u0013\u0010(\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R\u0013\u0010*\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0007R\u0013\u0010,\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u0007R\u0013\u0010.\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u0007R\u0013\u00100\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u0007R\u0013\u00102\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0007R\u0013\u00104\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0007R\u0013\u00106\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u0007R\u0013\u00108\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u0007R\u0013\u0010:\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u0007R\u0013\u0010<\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u0007R\u0013\u0010>\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0007R\u0019\u0010@\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010A¢\u0006\b\n\u0000\u001a\u0004\bC\u0010D¨\u0006E"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$DetailScreenDTO;", "Ljava/io/Serializable;", "<init>", "()V", "bottomCTAAccessibility", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getBottomCTAAccessibility", "()Ljava/lang/String;", "bottomCTAAnalytics", "getBottomCTAAnalytics", "bottomCTAIcon", "getBottomCTAIcon", "bottomCTATitle", "getBottomCTATitle", "header", "getHeader", "headerIcon", "getHeaderIcon", "firstDescription", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$DetailDescriptionDTO;", "getFirstDescription", "()Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$DetailDescriptionDTO;", "secondDescription", "getSecondDescription", "partyTitle", "getPartyTitle", "cancelCTATitle", "getCancelCTATitle", "cancelCTAIcon", "getCancelCTAIcon", "cancelCTADeeplink", "getCancelCTADeeplink", "cancelCTAAccessibility", "getCancelCTAAccessibility", "cancelCTAAnalytics", "getCancelCTAAnalytics", "modifyCTATitle", "getModifyCTATitle", "modifyCTAIcon", "getModifyCTAIcon", "modifyCTADeeplink", "getModifyCTADeeplink", "modifyCTAGatewayDeeplink", "getModifyCTAGatewayDeeplink", "modifyPlanMinAppVersion", "getModifyPlanMinAppVersion", "modifyCTAAccessibility", "getModifyCTAAccessibility", "modifyCTAAnalytics", "getModifyCTAAnalytics", "redeemButtonTitle", "getRedeemButtonTitle", "redeemButtonDeeplink", "getRedeemButtonDeeplink", "redeemButtonAccessibility", "getRedeemButtonAccessibility", "redeemButtonAnalytics", "getRedeemButtonAnalytics", "ticketIcon", "getTicketIcon", "passIcon", "getPassIcon", "specialEventIcon", "getSpecialEventIcon", "lightningLaneBottomCTADeeplink", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$LLCTADTO;", "getLightningLaneBottomCTADeeplink", "()Ljava/util/List;", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class DetailScreenDTO implements Serializable {

        @Nullable
        private final String bottomCTAAccessibility;

        @Nullable
        private final String bottomCTAAnalytics;

        @Nullable
        private final String bottomCTAIcon;

        @Nullable
        private final String bottomCTATitle;

        @Nullable
        private final String cancelCTAAccessibility;

        @Nullable
        private final String cancelCTAAnalytics;

        @Nullable
        private final String cancelCTADeeplink;

        @Nullable
        private final String cancelCTAIcon;

        @Nullable
        private final String cancelCTATitle;

        @Nullable
        private final DetailDescriptionDTO firstDescription;

        @Nullable
        private final String header;

        @Nullable
        private final String headerIcon;

        @Nullable
        private final List<LLCTADTO> lightningLaneBottomCTADeeplink;

        @Nullable
        private final String modifyCTAAccessibility;

        @Nullable
        private final String modifyCTAAnalytics;

        @Nullable
        private final String modifyCTADeeplink;

        @Nullable
        private final String modifyCTAGatewayDeeplink;

        @Nullable
        private final String modifyCTAIcon;

        @Nullable
        private final String modifyCTATitle;

        @Nullable
        private final String modifyPlanMinAppVersion;

        @Nullable
        private final DetailDescriptionDTO partyTitle;

        @Nullable
        private final String passIcon;

        @Nullable
        private final String redeemButtonAccessibility;

        @Nullable
        private final String redeemButtonAnalytics;

        @Nullable
        private final String redeemButtonDeeplink;

        @Nullable
        private final String redeemButtonTitle;

        @Nullable
        private final DetailDescriptionDTO secondDescription;

        @Nullable
        private final String specialEventIcon;

        @Nullable
        private final String ticketIcon;

        @Nullable
        public final String getBottomCTAAccessibility() {
            return this.bottomCTAAccessibility;
        }

        @Nullable
        public final String getBottomCTAAnalytics() {
            return this.bottomCTAAnalytics;
        }

        @Nullable
        public final String getBottomCTAIcon() {
            return this.bottomCTAIcon;
        }

        @Nullable
        public final String getBottomCTATitle() {
            return this.bottomCTATitle;
        }

        @Nullable
        public final String getCancelCTAAccessibility() {
            return this.cancelCTAAccessibility;
        }

        @Nullable
        public final String getCancelCTAAnalytics() {
            return this.cancelCTAAnalytics;
        }

        @Nullable
        public final String getCancelCTADeeplink() {
            return this.cancelCTADeeplink;
        }

        @Nullable
        public final String getCancelCTAIcon() {
            return this.cancelCTAIcon;
        }

        @Nullable
        public final String getCancelCTATitle() {
            return this.cancelCTATitle;
        }

        @Nullable
        public final DetailDescriptionDTO getFirstDescription() {
            return this.firstDescription;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final String getHeaderIcon() {
            return this.headerIcon;
        }

        @Nullable
        public final List<LLCTADTO> getLightningLaneBottomCTADeeplink() {
            return this.lightningLaneBottomCTADeeplink;
        }

        @Nullable
        public final String getModifyCTAAccessibility() {
            return this.modifyCTAAccessibility;
        }

        @Nullable
        public final String getModifyCTAAnalytics() {
            return this.modifyCTAAnalytics;
        }

        @Nullable
        public final String getModifyCTADeeplink() {
            return this.modifyCTADeeplink;
        }

        @Nullable
        public final String getModifyCTAGatewayDeeplink() {
            return this.modifyCTAGatewayDeeplink;
        }

        @Nullable
        public final String getModifyCTAIcon() {
            return this.modifyCTAIcon;
        }

        @Nullable
        public final String getModifyCTATitle() {
            return this.modifyCTATitle;
        }

        @Nullable
        public final String getModifyPlanMinAppVersion() {
            return this.modifyPlanMinAppVersion;
        }

        @Nullable
        public final DetailDescriptionDTO getPartyTitle() {
            return this.partyTitle;
        }

        @Nullable
        public final String getPassIcon() {
            return this.passIcon;
        }

        @Nullable
        public final String getRedeemButtonAccessibility() {
            return this.redeemButtonAccessibility;
        }

        @Nullable
        public final String getRedeemButtonAnalytics() {
            return this.redeemButtonAnalytics;
        }

        @Nullable
        public final String getRedeemButtonDeeplink() {
            return this.redeemButtonDeeplink;
        }

        @Nullable
        public final String getRedeemButtonTitle() {
            return this.redeemButtonTitle;
        }

        @Nullable
        public final DetailDescriptionDTO getSecondDescription() {
            return this.secondDescription;
        }

        @Nullable
        public final String getSpecialEventIcon() {
            return this.specialEventIcon;
        }

        @Nullable
        public final String getTicketIcon() {
            return this.ticketIcon;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$HeaderDTO;", "Ljava/io/Serializable;", "<init>", "()V", "type", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getType", "()Ljava/lang/String;", "key", "getKey", "value", "getValue", "minAppVersion", "getMinAppVersion", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class HeaderDTO implements Serializable {

        @Nullable
        private final String key;

        @Nullable
        private final String minAppVersion;

        @Nullable
        private final String type;

        @Nullable
        private final String value;

        @Nullable
        public final String getKey() {
            return this.key;
        }

        @Nullable
        public final String getMinAppVersion() {
            return this.minAppVersion;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getValue() {
            return this.value;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$LLCTADTO;", "Ljava/io/Serializable;", "<init>", "()V", "deeplink", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getDeeplink", "()Ljava/lang/String;", "type", "getType", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class LLCTADTO implements Serializable {

        @NotNull
        private final String deeplink = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;

        @NotNull
        private final String type = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;

        @NotNull
        public final String getDeeplink() {
            return this.deeplink;
        }

        @NotNull
        public final String getType() {
            return this.type;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$MediaDTO;", "Ljava/io/Serializable;", "<init>", "()V", "id", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getId", "()Ljava/lang/String;", "type", "getType", "url", "getUrl", "transcodeTemplate", "getTranscodeTemplate", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class MediaDTO implements Serializable {

        @Nullable
        private final String id;

        @Nullable
        private final String transcodeTemplate;

        @Nullable
        private final String type;

        @Nullable
        private final String url;

        @Nullable
        public final String getId() {
            return this.id;
        }

        @Nullable
        public final String getTranscodeTemplate() {
            return this.transcodeTemplate;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$ParkPassBaseUrlDTO;", "Ljava/io/Serializable;", "<init>", "()V", "nonProd", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getNonProd", "()Ljava/lang/String;", "prod", "getProd", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ParkPassBaseUrlDTO implements Serializable {

        @JsonProperty("non-prod")
        @Nullable
        private final String nonProd;

        @Nullable
        private final String prod;

        @Nullable
        public final String getNonProd() {
            return this.nonProd;
        }

        @Nullable
        public final String getProd() {
            return this.prod;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$ServicesDTO;", "Ljava/io/Serializable;", "<init>", "()V", "overrideHeaders", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$HeaderDTO;", "getOverrideHeaders", "()Ljava/util/List;", "cacheExpirationTimes", "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$ServicesDTO$CacheExpirationTimes;", "getCacheExpirationTimes", "()Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$ServicesDTO$CacheExpirationTimes;", "CacheExpirationTimes", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ServicesDTO implements Serializable {

        @Nullable
        private final CacheExpirationTimes cacheExpirationTimes;

        @Nullable
        private final List<HeaderDTO> overrideHeaders;

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$ServicesDTO$CacheExpirationTimes;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "defaultCacheExpirationTime", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "itemTypes", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$ServicesDTO$CacheExpirationTimes$ItemType;", "<init>", "(ILjava/util/List;)V", "getDefaultCacheExpirationTime", "()I", "getItemTypes", "()Ljava/util/List;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ItemType", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class CacheExpirationTimes {
            private final int defaultCacheExpirationTime;

            @NotNull
            private final List<ItemType> itemTypes;

            @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/itinerary_cache/couchbase/MyPlansDTO$ServicesDTO$CacheExpirationTimes$ItemType;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ttl", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "type", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(ILjava/lang/String;)V", "getTtl", "()I", "getType", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", "toString", "itinerary-cache_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
            public static final /* data */ class ItemType {
                private final int ttl;

                @NotNull
                private final String type;

                public ItemType(int i, @NotNull String str) {
                    Intrinsics.checkNotNullParameter(str, "type");
                    this.ttl = i;
                    this.type = str;
                }

                public static /* synthetic */ ItemType copy$default(ItemType itemType, int i, String str, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        i = itemType.ttl;
                    }
                    if ((i2 & 2) != 0) {
                        str = itemType.type;
                    }
                    return itemType.copy(i, str);
                }

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final int getTtl() {
                    return this.ttl;
                }

                @NotNull
                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getType() {
                    return this.type;
                }

                @NotNull
                public final ItemType copy(int ttl, @NotNull String type) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    return new ItemType(ttl, type);
                }

                public boolean equals(@Nullable Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof ItemType)) {
                        return false;
                    }
                    ItemType itemType = (ItemType) other;
                    return this.ttl == itemType.ttl && Intrinsics.areEqual(this.type, itemType.type);
                }

                public final int getTtl() {
                    return this.ttl;
                }

                @NotNull
                public final String getType() {
                    return this.type;
                }

                public int hashCode() {
                    return (Integer.hashCode(this.ttl) * 31) + this.type.hashCode();
                }

                @NotNull
                public String toString() {
                    return "ItemType(ttl=" + this.ttl + ", type=" + this.type + ")";
                }
            }

            public CacheExpirationTimes(int i, @NotNull List<ItemType> list) {
                Intrinsics.checkNotNullParameter(list, "itemTypes");
                this.defaultCacheExpirationTime = i;
                this.itemTypes = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ CacheExpirationTimes copy$default(CacheExpirationTimes cacheExpirationTimes, int i, List list, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = cacheExpirationTimes.defaultCacheExpirationTime;
                }
                if ((i2 & 2) != 0) {
                    list = cacheExpirationTimes.itemTypes;
                }
                return cacheExpirationTimes.copy(i, list);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final int getDefaultCacheExpirationTime() {
                return this.defaultCacheExpirationTime;
            }

            @NotNull
            public final List<ItemType> component2() {
                return this.itemTypes;
            }

            @NotNull
            public final CacheExpirationTimes copy(int defaultCacheExpirationTime, @NotNull List<ItemType> itemTypes) {
                Intrinsics.checkNotNullParameter(itemTypes, "itemTypes");
                return new CacheExpirationTimes(defaultCacheExpirationTime, itemTypes);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof CacheExpirationTimes)) {
                    return false;
                }
                CacheExpirationTimes cacheExpirationTimes = (CacheExpirationTimes) other;
                return this.defaultCacheExpirationTime == cacheExpirationTimes.defaultCacheExpirationTime && Intrinsics.areEqual(this.itemTypes, cacheExpirationTimes.itemTypes);
            }

            public final int getDefaultCacheExpirationTime() {
                return this.defaultCacheExpirationTime;
            }

            @NotNull
            public final List<ItemType> getItemTypes() {
                return this.itemTypes;
            }

            public int hashCode() {
                return (Integer.hashCode(this.defaultCacheExpirationTime) * 31) + this.itemTypes.hashCode();
            }

            @NotNull
            public String toString() {
                return "CacheExpirationTimes(defaultCacheExpirationTime=" + this.defaultCacheExpirationTime + ", itemTypes=" + this.itemTypes + ")";
            }
        }

        @Nullable
        public final CacheExpirationTimes getCacheExpirationTimes() {
            return this.cacheExpirationTimes;
        }

        @Nullable
        public final List<HeaderDTO> getOverrideHeaders() {
            return this.overrideHeaders;
        }
    }

    @Nullable
    public final List<CardCtaDto> getCardCTAs() {
        return this.cardCTAs;
    }

    @Nullable
    public final List<CardDTO> getCards() {
        return this.cards;
    }

    @Nullable
    public final List<CTADTO> getCtas() {
        return this.ctas;
    }

    @Nullable
    public final DetailScreenDTO getDetailScreen() {
        return this.detailScreen;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final String getLandingScreenName() {
        return this.landingScreenName;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getNoPlansDescriptionText() {
        return this.noPlansDescriptionText;
    }

    @Nullable
    public final ParkPassBaseUrlDTO getParkPassBaseUrl() {
        return this.parkPassBaseUrl;
    }

    @Nullable
    public final ServicesDTO getServices() {
        return this.services;
    }

    @Nullable
    public final Map<String, String> getStrings() {
        return this.strings;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }
}
