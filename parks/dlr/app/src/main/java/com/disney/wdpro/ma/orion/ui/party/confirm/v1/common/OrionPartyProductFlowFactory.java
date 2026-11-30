package com.disney.wdpro.ma.orion.ui.party.confirm.v1.common;

import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory;", "", "orionExperienceInfoFactory", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory;)V", "createProductFlow", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionProductType;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "genieName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "descriptionAccessibilityText", "", "OrionPartyProductFlow", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPartyProductFlowFactory {
    public static final int $stable = 8;

    @NotNull
    private final OrionPartyExperienceInfoFactory orionExperienceInfoFactory;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "", "<init>", "()V", "toProductName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "OrionIndividual", "OrionFlex", "OrionGenie", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow$OrionFlex;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow$OrionGenie;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow$OrionIndividual;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class OrionPartyProductFlow {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow$OrionFlex;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "experienceInfo", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory$OrionExperienceInfo;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory$OrionExperienceInfo;)V", "getExperienceInfo", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory$OrionExperienceInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionFlex extends OrionPartyProductFlow {
            public static final int $stable = 8;

            @NotNull
            private final OrionPartyExperienceInfoFactory.OrionExperienceInfo experienceInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OrionFlex(@NotNull OrionPartyExperienceInfoFactory.OrionExperienceInfo orionExperienceInfo) {
                super(null);
                Intrinsics.checkNotNullParameter(orionExperienceInfo, "experienceInfo");
                this.experienceInfo = orionExperienceInfo;
            }

            public static /* synthetic */ OrionFlex copy$default(OrionFlex orionFlex, OrionPartyExperienceInfoFactory.OrionExperienceInfo orionExperienceInfo, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionExperienceInfo = orionFlex.experienceInfo;
                }
                return orionFlex.copy(orionExperienceInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionPartyExperienceInfoFactory.OrionExperienceInfo getExperienceInfo() {
                return this.experienceInfo;
            }

            @NotNull
            public final OrionFlex copy(@NotNull OrionPartyExperienceInfoFactory.OrionExperienceInfo experienceInfo) {
                Intrinsics.checkNotNullParameter(experienceInfo, "experienceInfo");
                return new OrionFlex(experienceInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OrionFlex) && Intrinsics.areEqual(this.experienceInfo, ((OrionFlex) other).experienceInfo);
            }

            @NotNull
            public final OrionPartyExperienceInfoFactory.OrionExperienceInfo getExperienceInfo() {
                return this.experienceInfo;
            }

            public int hashCode() {
                return this.experienceInfo.hashCode();
            }

            @NotNull
            public String toString() {
                return "OrionFlex(experienceInfo=" + this.experienceInfo + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow$OrionGenie;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "genieName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getGenieName", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionGenie extends OrionPartyProductFlow {
            public static final int $stable = 8;

            @NotNull
            private final TextWithAccessibility genieName;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OrionGenie(@NotNull TextWithAccessibility textWithAccessibility) {
                super(null);
                Intrinsics.checkNotNullParameter(textWithAccessibility, "genieName");
                this.genieName = textWithAccessibility;
            }

            public static /* synthetic */ OrionGenie copy$default(OrionGenie orionGenie, TextWithAccessibility textWithAccessibility, int i, Object obj) {
                if ((i & 1) != 0) {
                    textWithAccessibility = orionGenie.genieName;
                }
                return orionGenie.copy(textWithAccessibility);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final TextWithAccessibility getGenieName() {
                return this.genieName;
            }

            @NotNull
            public final OrionGenie copy(@NotNull TextWithAccessibility genieName) {
                Intrinsics.checkNotNullParameter(genieName, "genieName");
                return new OrionGenie(genieName);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OrionGenie) && Intrinsics.areEqual(this.genieName, ((OrionGenie) other).genieName);
            }

            @NotNull
            public final TextWithAccessibility getGenieName() {
                return this.genieName;
            }

            public int hashCode() {
                return this.genieName.hashCode();
            }

            @NotNull
            public String toString() {
                return "OrionGenie(genieName=" + this.genieName + ")";
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow$OrionIndividual;", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyProductFlowFactory$OrionPartyProductFlow;", "experienceInfo", "Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory$OrionExperienceInfo;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory$OrionExperienceInfo;)V", "getExperienceInfo", "()Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/common/OrionPartyExperienceInfoFactory$OrionExperienceInfo;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class OrionIndividual extends OrionPartyProductFlow {
            public static final int $stable = 8;

            @NotNull
            private final OrionPartyExperienceInfoFactory.OrionExperienceInfo experienceInfo;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public OrionIndividual(@NotNull OrionPartyExperienceInfoFactory.OrionExperienceInfo orionExperienceInfo) {
                super(null);
                Intrinsics.checkNotNullParameter(orionExperienceInfo, "experienceInfo");
                this.experienceInfo = orionExperienceInfo;
            }

            public static /* synthetic */ OrionIndividual copy$default(OrionIndividual orionIndividual, OrionPartyExperienceInfoFactory.OrionExperienceInfo orionExperienceInfo, int i, Object obj) {
                if ((i & 1) != 0) {
                    orionExperienceInfo = orionIndividual.experienceInfo;
                }
                return orionIndividual.copy(orionExperienceInfo);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final OrionPartyExperienceInfoFactory.OrionExperienceInfo getExperienceInfo() {
                return this.experienceInfo;
            }

            @NotNull
            public final OrionIndividual copy(@NotNull OrionPartyExperienceInfoFactory.OrionExperienceInfo experienceInfo) {
                Intrinsics.checkNotNullParameter(experienceInfo, "experienceInfo");
                return new OrionIndividual(experienceInfo);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OrionIndividual) && Intrinsics.areEqual(this.experienceInfo, ((OrionIndividual) other).experienceInfo);
            }

            @NotNull
            public final OrionPartyExperienceInfoFactory.OrionExperienceInfo getExperienceInfo() {
                return this.experienceInfo;
            }

            public int hashCode() {
                return this.experienceInfo.hashCode();
            }

            @NotNull
            public String toString() {
                return "OrionIndividual(experienceInfo=" + this.experienceInfo + ")";
            }
        }

        public /* synthetic */ OrionPartyProductFlow(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final TextWithAccessibility toProductName() throws NoWhenBranchMatchedException {
            if (this instanceof OrionIndividual) {
                return ((OrionIndividual) this).getExperienceInfo().getName();
            }
            if (this instanceof OrionFlex) {
                return ((OrionFlex) this).getExperienceInfo().getName();
            }
            if (this instanceof OrionGenie) {
                return ((OrionGenie) this).getGenieName();
            }
            throw new NoWhenBranchMatchedException();
        }

        private OrionPartyProductFlow() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OrionProductType.values().length];
            try {
                iArr[OrionProductType.INDIVIDUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OrionProductType.FLEX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OrionProductType.GENIE_PLUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OrionPartyProductFlowFactory(@NotNull OrionPartyExperienceInfoFactory orionPartyExperienceInfoFactory) {
        Intrinsics.checkNotNullParameter(orionPartyExperienceInfoFactory, "orionExperienceInfoFactory");
        this.orionExperienceInfoFactory = orionPartyExperienceInfoFactory;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final OrionPartyProductFlow createProductFlow(@NotNull OrionProductType productType, @Nullable OrionFacilityInfo facilityInfo, @NotNull TextWithAccessibility genieName, @NotNull String descriptionAccessibilityText) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
        Intrinsics.checkNotNullParameter(genieName, "genieName");
        Intrinsics.checkNotNullParameter(descriptionAccessibilityText, "descriptionAccessibilityText");
        int i = WhenMappings.$EnumSwitchMapping$0[productType.ordinal()];
        if (i == 1) {
            return new OrionPartyProductFlow.OrionIndividual(this.orionExperienceInfoFactory.create(facilityInfo, descriptionAccessibilityText));
        }
        if (i == 2) {
            return new OrionPartyProductFlow.OrionFlex(this.orionExperienceInfoFactory.create(facilityInfo, descriptionAccessibilityText));
        }
        if (i == 3) {
            return new OrionPartyProductFlow.OrionGenie(genieName);
        }
        throw new NoWhenBranchMatchedException();
    }
}
