package com.disney.wdpro.commerce.admissionsoverview.ui.model;

import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0001\u0014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u0011\u0010\rR\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionsHeaderOverviewItem;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionsHeaderOverviewItem$Builder;", "builder", "<init>", "(Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionsHeaderOverviewItem$Builder;)V", "", "getViewType", "()I", "", CheckoutCouchbaseConstants.TITLE, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "imageUrl", "getImageUrl", "imageAlternateText", "getImageAlternateText", "viewType", "I", "Builder", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AdmissionsHeaderOverviewItem implements g {

    @Nullable
    private final String imageAlternateText;

    @Nullable
    private final String imageUrl;

    @Nullable
    private final String title;
    private final int viewType;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\f\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0010\u001a\u00020\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionsHeaderOverviewItem$Builder;", "", "<init>", "()V", CheckoutCouchbaseConstants.TITLE, "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "imageUrl", "getImageUrl", "setImageUrl", "imageAltText", "getImageAltText", "setImageAltText", "build", "Lcom/disney/wdpro/commerce/admissionsoverview/ui/model/AdmissionsHeaderOverviewItem;", "admissions-overview-commerce-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Builder {

        @Nullable
        private String imageAltText;

        @Nullable
        private String imageUrl;

        @Nullable
        private String title;

        @NotNull
        public final AdmissionsHeaderOverviewItem build() {
            return new AdmissionsHeaderOverviewItem(this);
        }

        @Nullable
        public final String getImageAltText() {
            return this.imageAltText;
        }

        @Nullable
        public final String getImageUrl() {
            return this.imageUrl;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: setImageAltText, reason: collision with other method in class */
        public final void m17setImageAltText(@Nullable String str) {
            this.imageAltText = str;
        }

        /* JADX INFO: renamed from: setImageUrl, reason: collision with other method in class */
        public final void m18setImageUrl(@Nullable String str) {
            this.imageUrl = str;
        }

        /* JADX INFO: renamed from: setTitle, reason: collision with other method in class */
        public final void m19setTitle(@Nullable String str) {
            this.title = str;
        }

        @NotNull
        public final Builder setImageAltText(@Nullable String imageAltText) {
            this.imageAltText = imageAltText;
            return this;
        }

        @NotNull
        public final Builder setImageUrl(@Nullable String imageUrl) {
            this.imageUrl = imageUrl;
            return this;
        }

        @NotNull
        public final Builder setTitle(@Nullable String title) {
            this.title = title;
            return this;
        }
    }

    public AdmissionsHeaderOverviewItem(@NotNull Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.viewType = 11;
        this.title = builder.getTitle();
        this.imageUrl = builder.getImageUrl();
        this.imageAlternateText = builder.getImageAltText();
    }

    @Nullable
    public final String getImageAlternateText() {
        return this.imageAlternateText;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return this.viewType;
    }
}
