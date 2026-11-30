package com.disney.wdpro.opp.dine.mvvm.menu.adapter;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001aBY\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFooterDisclaimer;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "withDisneyCheck", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "withMOAllergies", "withPlantBasedDisclaimer", "withAlcohol", "withProp65Disclaimer", "withDinePlanPolicy", "withSalesTax", "salesTaxIncluded", "withMerchandiseAllergies", "withMerchandiseDinePlanPolicy", "<init>", "(ZZZZZZZZZZ)V", "getWithDisneyCheck", "()Z", "getWithMOAllergies", "getWithPlantBasedDisclaimer", "getWithAlcohol", "getWithProp65Disclaimer", "getWithDinePlanPolicy", "getWithSalesTax", "getSalesTaxIncluded", "getWithMerchandiseAllergies", "getWithMerchandiseDinePlanPolicy", "Builder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuFooterDisclaimer {
    public static final int $stable = 0;
    private final boolean salesTaxIncluded;
    private final boolean withAlcohol;
    private final boolean withDinePlanPolicy;
    private final boolean withDisneyCheck;
    private final boolean withMOAllergies;
    private final boolean withMerchandiseAllergies;
    private final boolean withMerchandiseDinePlanPolicy;
    private final boolean withPlantBasedDisclaimer;
    private final boolean withProp65Disclaimer;
    private final boolean withSalesTax;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0000J\u0006\u0010\u0006\u001a\u00020\u0000J\u0006\u0010\u0007\u001a\u00020\u0000J\u0006\u0010\b\u001a\u00020\u0000J\u0006\u0010\t\u001a\u00020\u0000J\u0006\u0010\n\u001a\u00020\u0000J\u0010\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u0005J\u0006\u0010\r\u001a\u00020\u0000J\u0006\u0010\u000e\u001a\u00020\u0000J\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFooterDisclaimer$Builder;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "withDisneyCheck", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "withMOAllergies", "withPlantBasedDisclaimer", "withAlcohol", "withProp65Disclaimer", "withDinePlanPolicy", "withSalesTax", "salesTaxIncluded", "withMerchandiseAllergies", "withMerchandiseDinePlanPolicy", "build", "Lcom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFooterDisclaimer;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMenuFooterDisclaimer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MenuFooterDisclaimer.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/adapter/MenuFooterDisclaimer$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
    public static final class Builder {
        public static final int $stable = 8;
        private boolean salesTaxIncluded;
        private boolean withAlcohol;
        private boolean withDinePlanPolicy;
        private boolean withDisneyCheck;
        private boolean withMOAllergies;
        private boolean withMerchandiseAllergies;
        private boolean withMerchandiseDinePlanPolicy;
        private boolean withPlantBasedDisclaimer;
        private boolean withProp65Disclaimer;
        private boolean withSalesTax;

        public static /* synthetic */ Builder withSalesTax$default(Builder builder, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return builder.withSalesTax(z);
        }

        @NotNull
        public final MenuFooterDisclaimer build() {
            return new MenuFooterDisclaimer(this.withDisneyCheck, this.withMOAllergies, this.withPlantBasedDisclaimer, this.withAlcohol, this.withProp65Disclaimer, this.withDinePlanPolicy, this.withSalesTax, this.salesTaxIncluded, this.withMerchandiseAllergies, this.withMerchandiseDinePlanPolicy, null);
        }

        @NotNull
        public final Builder withAlcohol() {
            this.withAlcohol = true;
            return this;
        }

        @NotNull
        public final Builder withDinePlanPolicy() {
            this.withDinePlanPolicy = true;
            return this;
        }

        @NotNull
        public final Builder withDisneyCheck() {
            this.withDisneyCheck = true;
            return this;
        }

        @NotNull
        public final Builder withMOAllergies() {
            this.withMOAllergies = true;
            return this;
        }

        @NotNull
        public final Builder withMerchandiseAllergies() {
            this.withMerchandiseAllergies = true;
            return this;
        }

        @NotNull
        public final Builder withMerchandiseDinePlanPolicy() {
            this.withMerchandiseDinePlanPolicy = true;
            return this;
        }

        @NotNull
        public final Builder withPlantBasedDisclaimer() {
            this.withPlantBasedDisclaimer = true;
            return this;
        }

        @NotNull
        public final Builder withProp65Disclaimer() {
            this.withProp65Disclaimer = true;
            return this;
        }

        @NotNull
        public final Builder withSalesTax(boolean salesTaxIncluded) {
            this.withSalesTax = true;
            this.salesTaxIncluded = salesTaxIncluded;
            return this;
        }
    }

    public /* synthetic */ MenuFooterDisclaimer(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, z3, z4, z5, z6, z7, z8, z9, z10);
    }

    public final boolean getSalesTaxIncluded() {
        return this.salesTaxIncluded;
    }

    public final boolean getWithAlcohol() {
        return this.withAlcohol;
    }

    public final boolean getWithDinePlanPolicy() {
        return this.withDinePlanPolicy;
    }

    public final boolean getWithDisneyCheck() {
        return this.withDisneyCheck;
    }

    public final boolean getWithMOAllergies() {
        return this.withMOAllergies;
    }

    public final boolean getWithMerchandiseAllergies() {
        return this.withMerchandiseAllergies;
    }

    public final boolean getWithMerchandiseDinePlanPolicy() {
        return this.withMerchandiseDinePlanPolicy;
    }

    public final boolean getWithPlantBasedDisclaimer() {
        return this.withPlantBasedDisclaimer;
    }

    public final boolean getWithProp65Disclaimer() {
        return this.withProp65Disclaimer;
    }

    public final boolean getWithSalesTax() {
        return this.withSalesTax;
    }

    private MenuFooterDisclaimer(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10) {
        this.withDisneyCheck = z;
        this.withMOAllergies = z2;
        this.withPlantBasedDisclaimer = z3;
        this.withAlcohol = z4;
        this.withProp65Disclaimer = z5;
        this.withDinePlanPolicy = z6;
        this.withSalesTax = z7;
        this.salesTaxIncluded = z8;
        this.withMerchandiseAllergies = z9;
        this.withMerchandiseDinePlanPolicy = z10;
    }
}
