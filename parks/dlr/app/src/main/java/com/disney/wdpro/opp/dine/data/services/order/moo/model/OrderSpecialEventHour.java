package com.disney.wdpro.opp.dine.data.services.order.moo.model;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001a\u001bBm\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderSpecialEventHour;", "Ljava/io/Serializable;", ServicesConstants.URL_PARAM_MENU_START_TIME, "", ServicesConstants.URL_PARAM_MENU_END_TIME, "eventName", "eventUrl", "eventHeader", "eventSummary", "cta", "ctaUrl", "eventType", "eventDate", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStartTime", "()Ljava/lang/String;", "getEndTime", "getEventName", "getEventUrl", "getEventHeader", "getEventSummary", "getCta", "getCtaUrl", "getEventType", "getEventDate", "Builder", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrderSpecialEventHour implements Serializable {
    public static final int $stable = 0;
    private static final long serialVersionUID = 1;

    @Nullable
    private final String cta;

    @Nullable
    private final String ctaUrl;

    @Nullable
    private final String endTime;

    @Nullable
    private final String eventDate;

    @Nullable
    private final String eventHeader;

    @Nullable
    private final String eventName;

    @Nullable
    private final String eventSummary;

    @Nullable
    private final String eventType;

    @Nullable
    private final String eventUrl;

    @Nullable
    private final String startTime;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\t\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\f\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000f\u001a\u00020\u0010R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderSpecialEventHour$Builder;", "", "<init>", "()V", ServicesConstants.URL_PARAM_MENU_START_TIME, "", ServicesConstants.URL_PARAM_MENU_END_TIME, "eventName", "eventUrl", "eventHeader", "eventSummary", "cta", "ctaUrl", "eventType", "eventDate", "build", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/OrderSpecialEventHour;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;

        @Nullable
        private String cta;

        @Nullable
        private String ctaUrl;

        @Nullable
        private String endTime;

        @Nullable
        private String eventDate;

        @Nullable
        private String eventHeader;

        @Nullable
        private String eventName;

        @Nullable
        private String eventSummary;

        @Nullable
        private String eventType;

        @Nullable
        private String eventUrl;

        @Nullable
        private String startTime;

        @NotNull
        public final OrderSpecialEventHour build() {
            return new OrderSpecialEventHour(this.startTime, this.endTime, this.eventName, this.eventUrl, this.eventHeader, this.eventSummary, this.cta, this.ctaUrl, this.eventType, this.eventDate, null);
        }

        @NotNull
        public final Builder cta(@Nullable String cta) {
            this.cta = cta;
            return this;
        }

        @NotNull
        public final Builder ctaUrl(@Nullable String ctaUrl) {
            this.ctaUrl = ctaUrl;
            return this;
        }

        @NotNull
        public final Builder endTime(@Nullable String endTime) {
            this.endTime = endTime;
            return this;
        }

        @NotNull
        public final Builder eventDate(@Nullable String eventDate) {
            this.eventDate = eventDate;
            return this;
        }

        @NotNull
        public final Builder eventHeader(@Nullable String eventHeader) {
            this.eventHeader = eventHeader;
            return this;
        }

        @NotNull
        public final Builder eventName(@Nullable String eventName) {
            this.eventName = eventName;
            return this;
        }

        @NotNull
        public final Builder eventSummary(@Nullable String eventSummary) {
            this.eventSummary = eventSummary;
            return this;
        }

        @NotNull
        public final Builder eventType(@Nullable String eventType) {
            this.eventType = eventType;
            return this;
        }

        @NotNull
        public final Builder eventUrl(@Nullable String eventUrl) {
            this.eventUrl = eventUrl;
            return this;
        }

        @NotNull
        public final Builder startTime(@Nullable String startTime) {
            this.startTime = startTime;
            return this;
        }
    }

    public /* synthetic */ OrderSpecialEventHour(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
    }

    @Nullable
    public final String getCta() {
        return this.cta;
    }

    @Nullable
    public final String getCtaUrl() {
        return this.ctaUrl;
    }

    @Nullable
    public final String getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final String getEventDate() {
        return this.eventDate;
    }

    @Nullable
    public final String getEventHeader() {
        return this.eventHeader;
    }

    @Nullable
    public final String getEventName() {
        return this.eventName;
    }

    @Nullable
    public final String getEventSummary() {
        return this.eventSummary;
    }

    @Nullable
    public final String getEventType() {
        return this.eventType;
    }

    @Nullable
    public final String getEventUrl() {
        return this.eventUrl;
    }

    @Nullable
    public final String getStartTime() {
        return this.startTime;
    }

    private OrderSpecialEventHour(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.startTime = str;
        this.endTime = str2;
        this.eventName = str3;
        this.eventUrl = str4;
        this.eventHeader = str5;
        this.eventSummary = str6;
        this.cta = str7;
        this.ctaUrl = str8;
        this.eventType = str9;
        this.eventDate = str10;
    }
}
