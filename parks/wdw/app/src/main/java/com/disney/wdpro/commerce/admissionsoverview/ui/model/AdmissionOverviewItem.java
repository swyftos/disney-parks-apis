package com.disney.wdpro.commerce.admissionsoverview.ui.model;

import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b%\u0018\u00002\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\rR$\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001d\u0010\rR\u0014\u0010\u001e\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010 \u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010\u001f\u001a\u0004\b!\u0010\b\"\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010\b\"\u0004\b&\u0010#R\"\u0010'\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001f\u001a\u0004\b(\u0010\b\"\u0004\b)\u0010#R\"\u0010*\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u001f\u001a\u0004\b+\u0010\b\"\u0004\b,\u0010#¨\u0006."}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionOverviewItem;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionOverviewItem$Builder;", "builder", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionOverviewItem$Builder;)V", "", "getViewType", "()I", "", CheckoutCouchbaseConstants.TITLE, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "subtitle", "getSubtitle", "caption", "getCaption", "startingFromPrice", "getStartingFromPrice", "link", "getLink", "setLink", "(Ljava/lang/String;)V", "affiliation", "getAffiliation", "productTypeId", "getProductTypeId", "analyticsName", "getAnalyticsName", "viewType", "I", "titleRes", "getTitleRes", "setTitleRes", "(I)V", "subtitleRes", "getSubtitleRes", "setSubtitleRes", "captionRes", "getCaptionRes", "setCaptionRes", "startingFromPriceRes", "getStartingFromPriceRes", "setStartingFromPriceRes", "Builder", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionOverviewItem implements g {

    @Nullable
    private final String affiliation;

    @Nullable
    private final String analyticsName;

    @Nullable
    private final String caption;
    private int captionRes;

    @Nullable
    private String link;

    @Nullable
    private final String productTypeId;

    @Nullable
    private final String startingFromPrice;
    private int startingFromPriceRes;

    @Nullable
    private final String subtitle;
    private int subtitleRes;

    @Nullable
    private final String title;
    private int titleRes;
    private final int viewType;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\f\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0018\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u001f\u001a\u00020 R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\tR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0007\"\u0004\b\u001e\u0010\t¨\u0006!"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionOverviewItem$Builder;", "", "<init>", "()V", CheckoutCouchbaseConstants.TITLE, "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "subtitle", "getSubtitle", "setSubtitle", "caption", "getCaption", "setCaption", "startingFromPrice", "getStartingFromPrice", "setStartingFromPrice", "link", "getLink", "setLink", "affiliation", "getAffiliation", "setAffiliation", "productTypeId", "getProductTypeId", "setProductTypeId", "analyticsName", "getAnalyticsName", "setAnalyticsName", "build", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionOverviewItem;", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @Nullable
        private String affiliation;

        @Nullable
        private String analyticsName;

        @Nullable
        private String caption;

        @Nullable
        private String link;

        @Nullable
        private String productTypeId;

        @Nullable
        private String startingFromPrice;

        @Nullable
        private String subtitle;

        @Nullable
        private String title;

        @NotNull
        public final AdmissionOverviewItem build() {
            return new AdmissionOverviewItem(this);
        }

        @Nullable
        public final String getAffiliation() {
            return this.affiliation;
        }

        @Nullable
        public final String getAnalyticsName() {
            return this.analyticsName;
        }

        @Nullable
        public final String getCaption() {
            return this.caption;
        }

        @Nullable
        public final String getLink() {
            return this.link;
        }

        @Nullable
        public final String getProductTypeId() {
            return this.productTypeId;
        }

        @Nullable
        public final String getStartingFromPrice() {
            return this.startingFromPrice;
        }

        @Nullable
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: setAffiliation, reason: collision with other method in class */
        public final void m9setAffiliation(@Nullable String str) {
            this.affiliation = str;
        }

        /* JADX INFO: renamed from: setAnalyticsName, reason: collision with other method in class */
        public final void m10setAnalyticsName(@Nullable String str) {
            this.analyticsName = str;
        }

        /* JADX INFO: renamed from: setCaption, reason: collision with other method in class */
        public final void m11setCaption(@Nullable String str) {
            this.caption = str;
        }

        /* JADX INFO: renamed from: setLink, reason: collision with other method in class */
        public final void m12setLink(@Nullable String str) {
            this.link = str;
        }

        /* JADX INFO: renamed from: setProductTypeId, reason: collision with other method in class */
        public final void m13setProductTypeId(@Nullable String str) {
            this.productTypeId = str;
        }

        /* JADX INFO: renamed from: setStartingFromPrice, reason: collision with other method in class */
        public final void m14setStartingFromPrice(@Nullable String str) {
            this.startingFromPrice = str;
        }

        /* JADX INFO: renamed from: setSubtitle, reason: collision with other method in class */
        public final void m15setSubtitle(@Nullable String str) {
            this.subtitle = str;
        }

        /* JADX INFO: renamed from: setTitle, reason: collision with other method in class */
        public final void m16setTitle(@Nullable String str) {
            this.title = str;
        }

        @NotNull
        public final Builder setAffiliation(@Nullable String affiliation) {
            this.affiliation = affiliation;
            return this;
        }

        @NotNull
        public final Builder setAnalyticsName(@Nullable String analyticsName) {
            this.analyticsName = analyticsName;
            return this;
        }

        @NotNull
        public final Builder setCaption(@Nullable String caption) {
            this.caption = caption;
            return this;
        }

        @NotNull
        public final Builder setLink(@Nullable String link) {
            this.link = link;
            return this;
        }

        @NotNull
        public final Builder setProductTypeId(@Nullable String productTypeId) {
            this.productTypeId = productTypeId;
            return this;
        }

        @NotNull
        public final Builder setStartingFromPrice(@Nullable String startingFromPrice) {
            this.startingFromPrice = startingFromPrice;
            return this;
        }

        @NotNull
        public final Builder setSubtitle(@Nullable String subtitle) {
            this.subtitle = subtitle;
            return this;
        }

        @NotNull
        public final Builder setTitle(@Nullable String title) {
            this.title = title;
            return this;
        }
    }

    public AdmissionOverviewItem(@NotNull Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.viewType = 5;
        this.titleRes = -1;
        this.subtitleRes = -1;
        this.captionRes = -1;
        this.startingFromPriceRes = -1;
        this.title = builder.getTitle();
        this.subtitle = builder.getSubtitle();
        this.caption = builder.getCaption();
        this.startingFromPrice = builder.getStartingFromPrice();
        this.link = builder.getLink();
        this.affiliation = builder.getAffiliation();
        this.productTypeId = builder.getProductTypeId();
        this.analyticsName = builder.getAnalyticsName();
    }

    @Nullable
    public final String getAffiliation() {
        return this.affiliation;
    }

    @Nullable
    public final String getAnalyticsName() {
        return this.analyticsName;
    }

    @Nullable
    public final String getCaption() {
        return this.caption;
    }

    public final int getCaptionRes() {
        return this.captionRes;
    }

    @Nullable
    public final String getLink() {
        return this.link;
    }

    @Nullable
    public final String getProductTypeId() {
        return this.productTypeId;
    }

    @Nullable
    public final String getStartingFromPrice() {
        return this.startingFromPrice;
    }

    public final int getStartingFromPriceRes() {
        return this.startingFromPriceRes;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    public final int getSubtitleRes() {
        return this.subtitleRes;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final int getTitleRes() {
        return this.titleRes;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return this.viewType;
    }

    public final void setCaptionRes(int i) {
        this.captionRes = i;
    }

    public final void setLink(@Nullable String str) {
        this.link = str;
    }

    public final void setStartingFromPriceRes(int i) {
        this.startingFromPriceRes = i;
    }

    public final void setSubtitleRes(int i) {
        this.subtitleRes = i;
    }

    public final void setTitleRes(int i) {
        this.titleRes = i;
    }
}
