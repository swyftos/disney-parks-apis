package com.disney.wdpro.opp.dine.data.services.order.model;

import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001a\u001bBm\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuSpecialEventHour;", "Ljava/io/Serializable;", ServicesConstants.TYPE, "", ServicesConstants.URL_PARAM_MENU_START_TIME, ServicesConstants.URL_PARAM_MENU_END_TIME, "eventName", "eventUrl", "copyHeader", "copySummary", "cta", "ctaUrl", "externalEventType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getType", "()Ljava/lang/String;", "getStartTime", "getEndTime", "getEventName", "getEventUrl", "getCopyHeader", "getCopySummary", "getCta", "getCtaUrl", "getExternalEventType", "Builder", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuSpecialEventHour implements Serializable {
    public static final int $stable = 0;
    private static final long serialVersionUID = 1;

    @Nullable
    private final String copyHeader;

    @Nullable
    private final String copySummary;

    @Nullable
    private final String cta;

    @Nullable
    private final String ctaUrl;

    @Nullable
    private final String endTime;

    @Nullable
    private final String eventName;

    @Nullable
    private final String eventUrl;

    @Nullable
    private final String externalEventType;

    @Nullable
    private final String startTime;

    @Nullable
    private final String type;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\t\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\f\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000f\u001a\u00020\u0010R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuSpecialEventHour$Builder;", "", "<init>", "()V", ServicesConstants.TYPE, "", ServicesConstants.URL_PARAM_MENU_START_TIME, ServicesConstants.URL_PARAM_MENU_END_TIME, "eventName", "eventUrl", "copyHeader", "copySummary", "cta", "ctaUrl", "externalEventType", "build", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuSpecialEventHour;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;

        @Nullable
        private String copyHeader;

        @Nullable
        private String copySummary;

        @Nullable
        private String cta;

        @Nullable
        private String ctaUrl;

        @Nullable
        private String endTime;

        @Nullable
        private String eventName;

        @Nullable
        private String eventUrl;

        @Nullable
        private String externalEventType;

        @Nullable
        private String startTime;

        @Nullable
        private String type;

        @NotNull
        public final MenuSpecialEventHour build() {
            return new MenuSpecialEventHour(this.type, this.startTime, this.endTime, this.eventName, this.eventUrl, this.copyHeader, this.copySummary, this.cta, this.ctaUrl, this.externalEventType, null);
        }

        @NotNull
        public final Builder copyHeader(@Nullable String copyHeader) {
            this.copyHeader = copyHeader;
            return this;
        }

        @NotNull
        public final Builder copySummary(@Nullable String copySummary) {
            this.copySummary = copySummary;
            return this;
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
        public final Builder eventName(@Nullable String eventName) {
            this.eventName = eventName;
            return this;
        }

        @NotNull
        public final Builder eventUrl(@Nullable String eventUrl) {
            this.eventUrl = eventUrl;
            return this;
        }

        @NotNull
        public final Builder externalEventType(@Nullable String externalEventType) {
            this.externalEventType = externalEventType;
            return this;
        }

        @NotNull
        public final Builder startTime(@Nullable String startTime) {
            this.startTime = startTime;
            return this;
        }

        @NotNull
        public final Builder type(@Nullable String type) {
            this.type = type;
            return this;
        }
    }

    public /* synthetic */ MenuSpecialEventHour(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, str7, str8, str9, str10);
    }

    @Nullable
    public final String getCopyHeader() {
        return this.copyHeader;
    }

    @Nullable
    public final String getCopySummary() {
        return this.copySummary;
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
    public final String getEventName() {
        return this.eventName;
    }

    @Nullable
    public final String getEventUrl() {
        return this.eventUrl;
    }

    @Nullable
    public final String getExternalEventType() {
        return this.externalEventType;
    }

    @Nullable
    public final String getStartTime() {
        return this.startTime;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    private MenuSpecialEventHour(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        this.type = str;
        this.startTime = str2;
        this.endTime = str3;
        this.eventName = str4;
        this.eventUrl = str5;
        this.copyHeader = str6;
        this.copySummary = str7;
        this.cta = str8;
        this.ctaUrl = str9;
        this.externalEventType = str10;
    }
}
