package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aBM\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0015\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\n\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", OppStringUtils.EMPTY_STRING, "type", "copyHeader", "copySummary", "cta", "ctaUrl", "eventName", OppStringUtils.EMPTY_STRING, "isShowCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", OppStringUtils.EMPTY_STRING, "getViewType", "()I", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "getCopyHeader", "getCopySummary", "getCta", "getCtaUrl", "getEventName", "Z", "()Z", "Builder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SpecialEventHourRecyclerModel implements com.disney.wdpro.commons.adapter.g {
    public static final int $stable = 0;

    @Nullable
    private final String copyHeader;

    @Nullable
    private final String copySummary;

    @Nullable
    private final String cta;

    @Nullable
    private final String ctaUrl;

    @Nullable
    private final String eventName;
    private final boolean isShowCta;

    @Nullable
    private final String type;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\t\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fJ\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel$Builder;", OppStringUtils.EMPTY_STRING, "<init>", "()V", "type", OppStringUtils.EMPTY_STRING, "copyHeader", "copySummary", "cta", "ctaUrl", "eventName", "showCta", OppStringUtils.EMPTY_STRING, "show", "build", "Lcom/disney/wdpro/opp/dine/ui/model/SpecialEventHourRecyclerModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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
        private String eventName;
        private boolean showCta;

        @Nullable
        private String type;

        @NotNull
        public final SpecialEventHourRecyclerModel build() {
            return new SpecialEventHourRecyclerModel(this.type, this.copyHeader, this.copySummary, this.cta, this.ctaUrl, this.eventName, this.showCta, null);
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
        public final Builder eventName(@Nullable String eventName) {
            this.eventName = eventName;
            return this;
        }

        @NotNull
        public final Builder showCta(boolean show) {
            this.showCta = show;
            return this;
        }

        @NotNull
        public final Builder type(@Nullable String type) {
            this.type = type;
            return this;
        }
    }

    public /* synthetic */ SpecialEventHourRecyclerModel(String str, String str2, String str3, String str4, String str5, String str6, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, str6, z);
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
    public final String getEventName() {
        return this.eventName;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int getViewType() {
        return OPPAdapterConstants.SPECIAL_EVENT_HOUR_VIEW_TYPE;
    }

    /* JADX INFO: renamed from: isShowCta, reason: from getter */
    public final boolean getIsShowCta() {
        return this.isShowCta;
    }

    private SpecialEventHourRecyclerModel(String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        this.type = str;
        this.copyHeader = str2;
        this.copySummary = str3;
        this.cta = str4;
        this.ctaUrl = str5;
        this.eventName = str6;
        this.isShowCta = z;
    }
}
