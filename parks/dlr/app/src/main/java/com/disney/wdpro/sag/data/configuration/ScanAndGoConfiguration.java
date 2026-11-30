package com.disney.wdpro.sag.data.configuration;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0002\u0014\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\f\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\tR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0012\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;", "", "builder", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration$Builder;", "<init>", "(Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration$Builder;)V", "facetId", "", "getFacetId", "()Ljava/lang/String;", "discountFaqURL", "getDiscountFaqURL", "termsAndConditions", "getTermsAndConditions", "prop65Enabled", "", "getProp65Enabled", "()Z", "ignoreFeatureToggles", "getIgnoreFeatureToggles", "Builder", "Companion", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoConfiguration {
    public static final int $stable = 0;

    @NotNull
    private static final String ASSET_TERMS_AND_CONDITIONS_DLR = "file:///android_asset/dlr_scan_and_go_terms_and_conditions.html";

    @NotNull
    private static final String ASSET_TERMS_AND_CONDITIONS_WDW = "file:///android_asset/wdw_scan_and_go_terms_and_conditions.html";

    @NotNull
    private final String discountFaqURL;

    @NotNull
    private final String facetId;
    private final boolean ignoreFeatureToggles;
    private final boolean prop65Enabled;

    @NotNull
    private final String termsAndConditions;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005J\u0006\u0010\u0015\u001a\u00020\u0000J\u0006\u0010\u0016\u001a\u00020\u0000J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0005J\u0010\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u001a\u001a\u00020\rJ\u0006\u0010\u001b\u001a\u00020\u0000J\u0006\u0010\u001c\u001a\u00020\u001dR\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u001e\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u001e\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration$Builder;", "", "<init>", "()V", ServicesConstants.VALUE, "", "facetId", "getFacetId", "()Ljava/lang/String;", "discountFaqURL", "getDiscountFaqURL", "termsAndConditions", "getTermsAndConditions", "", "prop65Enabled", "getProp65Enabled", "()Z", "ignoreFeatureToggles", "getIgnoreFeatureToggles", "withFacetId", "withDiscountFaqUrl", "withDLRTermsAndConditions", "withWDWTermsAndConditions", "withTermsAndConditions", "termsAndConditionsAsset", "withProp65Disclaimer", "enabled", "withFeatureTogglesIgnored", "build", "Lcom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nScanAndGoConfiguration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoConfiguration.kt\ncom/disney/wdpro/sag/data/configuration/ScanAndGoConfiguration$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,63:1\n1#2:64\n*E\n"})
    public static final class Builder {
        public static final int $stable = 8;
        private boolean ignoreFeatureToggles;
        private boolean prop65Enabled;

        @NotNull
        private String facetId = "";

        @NotNull
        private String discountFaqURL = "";

        @NotNull
        private String termsAndConditions = "";

        public static /* synthetic */ Builder withProp65Disclaimer$default(Builder builder, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = true;
            }
            return builder.withProp65Disclaimer(z);
        }

        @NotNull
        public final ScanAndGoConfiguration build() {
            return new ScanAndGoConfiguration(this, null);
        }

        @NotNull
        public final String getDiscountFaqURL() {
            return this.discountFaqURL;
        }

        @NotNull
        public final String getFacetId() {
            return this.facetId;
        }

        public final boolean getIgnoreFeatureToggles() {
            return this.ignoreFeatureToggles;
        }

        public final boolean getProp65Enabled() {
            return this.prop65Enabled;
        }

        @NotNull
        public final String getTermsAndConditions() {
            return this.termsAndConditions;
        }

        @NotNull
        public final Builder withDLRTermsAndConditions() {
            this.termsAndConditions = ScanAndGoConfiguration.ASSET_TERMS_AND_CONDITIONS_DLR;
            return this;
        }

        @NotNull
        public final Builder withDiscountFaqUrl(@NotNull String discountFaqURL) {
            Intrinsics.checkNotNullParameter(discountFaqURL, "discountFaqURL");
            this.discountFaqURL = discountFaqURL;
            return this;
        }

        @NotNull
        public final Builder withFacetId(@NotNull String facetId) {
            Intrinsics.checkNotNullParameter(facetId, "facetId");
            this.facetId = facetId;
            return this;
        }

        @NotNull
        public final Builder withFeatureTogglesIgnored() {
            return this;
        }

        @NotNull
        public final Builder withProp65Disclaimer(boolean enabled) {
            this.prop65Enabled = enabled;
            return this;
        }

        @NotNull
        public final Builder withTermsAndConditions(@NotNull String termsAndConditionsAsset) {
            Intrinsics.checkNotNullParameter(termsAndConditionsAsset, "termsAndConditionsAsset");
            this.termsAndConditions = termsAndConditionsAsset;
            return this;
        }

        @NotNull
        public final Builder withWDWTermsAndConditions() {
            this.termsAndConditions = ScanAndGoConfiguration.ASSET_TERMS_AND_CONDITIONS_WDW;
            return this;
        }
    }

    public /* synthetic */ ScanAndGoConfiguration(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    @NotNull
    public final String getDiscountFaqURL() {
        return this.discountFaqURL;
    }

    @NotNull
    public final String getFacetId() {
        return this.facetId;
    }

    public final boolean getIgnoreFeatureToggles() {
        return this.ignoreFeatureToggles;
    }

    public final boolean getProp65Enabled() {
        return this.prop65Enabled;
    }

    @NotNull
    public final String getTermsAndConditions() {
        return this.termsAndConditions;
    }

    private ScanAndGoConfiguration(Builder builder) {
        this.facetId = builder.getFacetId();
        this.discountFaqURL = builder.getDiscountFaqURL();
        this.termsAndConditions = builder.getTermsAndConditions();
        this.prop65Enabled = builder.getProp65Enabled();
        this.ignoreFeatureToggles = builder.getIgnoreFeatureToggles();
    }
}
