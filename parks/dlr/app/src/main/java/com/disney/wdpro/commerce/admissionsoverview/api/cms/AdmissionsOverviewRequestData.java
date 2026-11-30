package com.disney.wdpro.commerce.admissionsoverview.api.cms;

import java.util.Calendar;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u00112\u00020\u0001:\u0002\u0010\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewRequestData;", "", "builder", "Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewRequestData$Builder;", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewRequestData$Builder;)V", "storeId", "", "getStoreId", "()Ljava/lang/String;", "affiliations", "getAffiliations", "themePark", "getThemePark", "screenResolutionId", "getScreenResolutionId", "Builder", "Companion", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionsOverviewRequestData {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private final String affiliations;

    @Nullable
    private final String screenResolutionId;

    @Nullable
    private final String storeId;

    @Nullable
    private final String themePark;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0013\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0006\u0010\u0015\u001a\u00020\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewRequestData$Builder;", "", "<init>", "()V", "storeId", "", "getStoreId", "()Ljava/lang/String;", "setStoreId", "(Ljava/lang/String;)V", "affiliations", "getAffiliations", "setAffiliations", "themePark", "getThemePark", "setThemePark", "screenResolutionId", "getScreenResolutionId", "setScreenResolutionId", "sellableDate", "Ljava/util/Calendar;", "build", "Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewRequestData;", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @Nullable
        private String affiliations;

        @Nullable
        private String screenResolutionId;

        @Nullable
        private Calendar sellableDate;

        @Nullable
        private String storeId;

        @Nullable
        private String themePark;

        @NotNull
        public final Builder affiliations(@Nullable String affiliations) {
            this.affiliations = affiliations;
            return this;
        }

        @NotNull
        public final AdmissionsOverviewRequestData build() {
            return new AdmissionsOverviewRequestData(this, null);
        }

        @Nullable
        public final String getAffiliations() {
            return this.affiliations;
        }

        @Nullable
        public final String getScreenResolutionId() {
            return this.screenResolutionId;
        }

        @Nullable
        public final String getStoreId() {
            return this.storeId;
        }

        @Nullable
        public final String getThemePark() {
            return this.themePark;
        }

        @NotNull
        public final Builder screenResolutionId(@Nullable String screenResolutionId) {
            this.screenResolutionId = screenResolutionId;
            return this;
        }

        @NotNull
        public final Builder sellableDate(@Nullable Calendar sellableDate) {
            this.sellableDate = sellableDate;
            return this;
        }

        public final void setAffiliations(@Nullable String str) {
            this.affiliations = str;
        }

        public final void setScreenResolutionId(@Nullable String str) {
            this.screenResolutionId = str;
        }

        public final void setStoreId(@Nullable String str) {
            this.storeId = str;
        }

        public final void setThemePark(@Nullable String str) {
            this.themePark = str;
        }

        @NotNull
        public final Builder storeId(@Nullable String storeId) {
            this.storeId = storeId;
            return this;
        }

        @NotNull
        public final Builder themePark(@Nullable String themePark) {
            this.themePark = themePark;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewRequestData$Companion;", "", "<init>", "()V", "builder", "Lcom/disney/wdpro/commerce/admissionsoverview/api/cms/AdmissionsOverviewRequestData$Builder;", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Builder builder() {
            return new Builder();
        }

        private Companion() {
        }
    }

    public /* synthetic */ AdmissionsOverviewRequestData(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @Nullable
    public final String getAffiliations() {
        return this.affiliations;
    }

    @Nullable
    public final String getScreenResolutionId() {
        return this.screenResolutionId;
    }

    @Nullable
    public final String getStoreId() {
        return this.storeId;
    }

    @Nullable
    public final String getThemePark() {
        return this.themePark;
    }

    private AdmissionsOverviewRequestData(Builder builder) {
        this.storeId = builder.getStoreId();
        this.affiliations = builder.getAffiliations();
        this.themePark = builder.getThemePark();
        this.screenResolutionId = builder.getScreenResolutionId();
    }
}
