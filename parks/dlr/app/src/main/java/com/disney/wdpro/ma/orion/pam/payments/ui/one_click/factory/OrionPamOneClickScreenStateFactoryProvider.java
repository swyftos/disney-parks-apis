package com.disney.wdpro.ma.orion.pam.payments.ui.one_click.factory;

import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderDomainModel;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.Location;
import com.disney.wdpro.ma.orion.pam.payments.ui.one_click.analytics.OrionPamPaymentAnalyticsConstants;
import com.disney.wdpro.paymentsui.model.BasicCardDetails;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001:\u0001\nB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamOneClickScreenStateFactoryProvider;", "", "orionPamCardOnFileMapper", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamCardOnFileMapper;", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamCardOnFileMapper;)V", "provide", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/PamOneClickScreenStateFactory;", "configuration", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamOneClickScreenStateFactoryProvider$ScreenConfig;", "ScreenConfig", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPamOneClickScreenStateFactoryProvider {
    public static final int $stable = 0;

    @NotNull
    private final OrionPamCardOnFileMapper orionPamCardOnFileMapper;

    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001/BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0003Ja\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001e¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamOneClickScreenStateFactoryProvider$ScreenConfig;", "", OrionPamPaymentAnalyticsConstants.LOCATION_KEY, "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Location;", "screenContent", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;", "contactInformation", "Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamOneClickScreenStateFactoryProvider$ScreenConfig$GuestContactInformation;", "orderInformation", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "cardDetails", "", "Lcom/disney/wdpro/paymentsui/model/BasicCardDetails;", "differentPaymentMethodAction", "Lkotlin/Function0;", "", "termsAndConditionsAction", "<init>", "(Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Location;Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamOneClickScreenStateFactoryProvider$ScreenConfig$GuestContactInformation;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;Ljava/util/List;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getLocation", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/Location;", "getScreenContent", "()Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;", "getContactInformation", "()Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamOneClickScreenStateFactoryProvider$ScreenConfig$GuestContactInformation;", "getOrderInformation", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "getCardDetails", "()Ljava/util/List;", "getDifferentPaymentMethodAction", "()Lkotlin/jvm/functions/Function0;", "getTermsAndConditionsAction", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "GuestContactInformation", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ScreenConfig {
        public static final int $stable = 8;

        @NotNull
        private final List<BasicCardDetails> cardDetails;

        @NotNull
        private final GuestContactInformation contactInformation;

        @NotNull
        private final Function0<Unit> differentPaymentMethodAction;

        @NotNull
        private final Location location;

        @NotNull
        private final PlanningOrderDomainModel orderInformation;

        @NotNull
        private final OrionPamOneClickPaymentScreenContent screenContent;

        @NotNull
        private final Function0<Unit> termsAndConditionsAction;

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/pam/payments/ui/one_click/factory/OrionPamOneClickScreenStateFactoryProvider$ScreenConfig$GuestContactInformation;", "", "email", "", "phone", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPhone", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-pam-payments_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final /* data */ class GuestContactInformation {
            public static final int $stable = 0;

            @NotNull
            private final String email;

            @NotNull
            private final String phone;

            public GuestContactInformation(@NotNull String str, @NotNull String str2) {
                Intrinsics.checkNotNullParameter(str, "email");
                Intrinsics.checkNotNullParameter(str2, "phone");
                this.email = str;
                this.phone = str2;
            }

            public static /* synthetic */ GuestContactInformation copy$default(GuestContactInformation guestContactInformation, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = guestContactInformation.email;
                }
                if ((i & 2) != 0) {
                    str2 = guestContactInformation.phone;
                }
                return guestContactInformation.copy(str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getEmail() {
                return this.email;
            }

            @NotNull
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getPhone() {
                return this.phone;
            }

            @NotNull
            public final GuestContactInformation copy(@NotNull String email, @NotNull String phone) {
                Intrinsics.checkNotNullParameter(email, "email");
                Intrinsics.checkNotNullParameter(phone, "phone");
                return new GuestContactInformation(email, phone);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof GuestContactInformation)) {
                    return false;
                }
                GuestContactInformation guestContactInformation = (GuestContactInformation) other;
                return Intrinsics.areEqual(this.email, guestContactInformation.email) && Intrinsics.areEqual(this.phone, guestContactInformation.phone);
            }

            @NotNull
            public final String getEmail() {
                return this.email;
            }

            @NotNull
            public final String getPhone() {
                return this.phone;
            }

            public int hashCode() {
                return (this.email.hashCode() * 31) + this.phone.hashCode();
            }

            @NotNull
            public String toString() {
                return "GuestContactInformation(email=" + this.email + ", phone=" + this.phone + ")";
            }
        }

        public ScreenConfig(@NotNull Location location, @NotNull OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent, @NotNull GuestContactInformation guestContactInformation, @NotNull PlanningOrderDomainModel planningOrderDomainModel, @NotNull List<BasicCardDetails> list, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1) {
            Intrinsics.checkNotNullParameter(location, OrionPamPaymentAnalyticsConstants.LOCATION_KEY);
            Intrinsics.checkNotNullParameter(orionPamOneClickPaymentScreenContent, "screenContent");
            Intrinsics.checkNotNullParameter(guestContactInformation, "contactInformation");
            Intrinsics.checkNotNullParameter(planningOrderDomainModel, "orderInformation");
            Intrinsics.checkNotNullParameter(list, "cardDetails");
            Intrinsics.checkNotNullParameter(function0, "differentPaymentMethodAction");
            Intrinsics.checkNotNullParameter(function1, "termsAndConditionsAction");
            this.location = location;
            this.screenContent = orionPamOneClickPaymentScreenContent;
            this.contactInformation = guestContactInformation;
            this.orderInformation = planningOrderDomainModel;
            this.cardDetails = list;
            this.differentPaymentMethodAction = function0;
            this.termsAndConditionsAction = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ScreenConfig copy$default(ScreenConfig screenConfig, Location location, OrionPamOneClickPaymentScreenContent orionPamOneClickPaymentScreenContent, GuestContactInformation guestContactInformation, PlanningOrderDomainModel planningOrderDomainModel, List list, Function0 function0, Function0 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                location = screenConfig.location;
            }
            if ((i & 2) != 0) {
                orionPamOneClickPaymentScreenContent = screenConfig.screenContent;
            }
            if ((i & 4) != 0) {
                guestContactInformation = screenConfig.contactInformation;
            }
            if ((i & 8) != 0) {
                planningOrderDomainModel = screenConfig.orderInformation;
            }
            if ((i & 16) != 0) {
                list = screenConfig.cardDetails;
            }
            if ((i & 32) != 0) {
                function0 = screenConfig.differentPaymentMethodAction;
            }
            if ((i & 64) != 0) {
                function1 = screenConfig.termsAndConditionsAction;
            }
            Function0 function2 = function0;
            Function0 function3 = function1;
            List list2 = list;
            GuestContactInformation guestContactInformation2 = guestContactInformation;
            return screenConfig.copy(location, orionPamOneClickPaymentScreenContent, guestContactInformation2, planningOrderDomainModel, list2, function2, function3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Location getLocation() {
            return this.location;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionPamOneClickPaymentScreenContent getScreenContent() {
            return this.screenContent;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final GuestContactInformation getContactInformation() {
            return this.contactInformation;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final PlanningOrderDomainModel getOrderInformation() {
            return this.orderInformation;
        }

        @NotNull
        public final List<BasicCardDetails> component5() {
            return this.cardDetails;
        }

        @NotNull
        public final Function0<Unit> component6() {
            return this.differentPaymentMethodAction;
        }

        @NotNull
        public final Function0<Unit> component7() {
            return this.termsAndConditionsAction;
        }

        @NotNull
        public final ScreenConfig copy(@NotNull Location location, @NotNull OrionPamOneClickPaymentScreenContent screenContent, @NotNull GuestContactInformation contactInformation, @NotNull PlanningOrderDomainModel orderInformation, @NotNull List<BasicCardDetails> cardDetails, @NotNull Function0<Unit> differentPaymentMethodAction, @NotNull Function0<Unit> termsAndConditionsAction) {
            Intrinsics.checkNotNullParameter(location, OrionPamPaymentAnalyticsConstants.LOCATION_KEY);
            Intrinsics.checkNotNullParameter(screenContent, "screenContent");
            Intrinsics.checkNotNullParameter(contactInformation, "contactInformation");
            Intrinsics.checkNotNullParameter(orderInformation, "orderInformation");
            Intrinsics.checkNotNullParameter(cardDetails, "cardDetails");
            Intrinsics.checkNotNullParameter(differentPaymentMethodAction, "differentPaymentMethodAction");
            Intrinsics.checkNotNullParameter(termsAndConditionsAction, "termsAndConditionsAction");
            return new ScreenConfig(location, screenContent, contactInformation, orderInformation, cardDetails, differentPaymentMethodAction, termsAndConditionsAction);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ScreenConfig)) {
                return false;
            }
            ScreenConfig screenConfig = (ScreenConfig) other;
            return this.location == screenConfig.location && Intrinsics.areEqual(this.screenContent, screenConfig.screenContent) && Intrinsics.areEqual(this.contactInformation, screenConfig.contactInformation) && Intrinsics.areEqual(this.orderInformation, screenConfig.orderInformation) && Intrinsics.areEqual(this.cardDetails, screenConfig.cardDetails) && Intrinsics.areEqual(this.differentPaymentMethodAction, screenConfig.differentPaymentMethodAction) && Intrinsics.areEqual(this.termsAndConditionsAction, screenConfig.termsAndConditionsAction);
        }

        @NotNull
        public final List<BasicCardDetails> getCardDetails() {
            return this.cardDetails;
        }

        @NotNull
        public final GuestContactInformation getContactInformation() {
            return this.contactInformation;
        }

        @NotNull
        public final Function0<Unit> getDifferentPaymentMethodAction() {
            return this.differentPaymentMethodAction;
        }

        @NotNull
        public final Location getLocation() {
            return this.location;
        }

        @NotNull
        public final PlanningOrderDomainModel getOrderInformation() {
            return this.orderInformation;
        }

        @NotNull
        public final OrionPamOneClickPaymentScreenContent getScreenContent() {
            return this.screenContent;
        }

        @NotNull
        public final Function0<Unit> getTermsAndConditionsAction() {
            return this.termsAndConditionsAction;
        }

        public int hashCode() {
            return (((((((((((this.location.hashCode() * 31) + this.screenContent.hashCode()) * 31) + this.contactInformation.hashCode()) * 31) + this.orderInformation.hashCode()) * 31) + this.cardDetails.hashCode()) * 31) + this.differentPaymentMethodAction.hashCode()) * 31) + this.termsAndConditionsAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ScreenConfig(location=" + this.location + ", screenContent=" + this.screenContent + ", contactInformation=" + this.contactInformation + ", orderInformation=" + this.orderInformation + ", cardDetails=" + this.cardDetails + ", differentPaymentMethodAction=" + this.differentPaymentMethodAction + ", termsAndConditionsAction=" + this.termsAndConditionsAction + ")";
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Location.values().length];
            try {
                iArr[Location.ONTARIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Location.OTHER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public OrionPamOneClickScreenStateFactoryProvider(@NotNull OrionPamCardOnFileMapper orionPamCardOnFileMapper) {
        Intrinsics.checkNotNullParameter(orionPamCardOnFileMapper, "orionPamCardOnFileMapper");
        this.orionPamCardOnFileMapper = orionPamCardOnFileMapper;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public final PamOneClickScreenStateFactory provide(@NotNull ScreenConfig configuration) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        int i = WhenMappings.$EnumSwitchMapping$0[configuration.getLocation().ordinal()];
        if (i == 1) {
            return new PamOntarioScreenFactory(this.orionPamCardOnFileMapper, configuration.getScreenContent(), configuration.getOrderInformation(), configuration.getCardDetails(), configuration.getContactInformation(), configuration.getDifferentPaymentMethodAction());
        }
        if (i == 2) {
            return new PamNonOntarioScreenFactory(this.orionPamCardOnFileMapper, configuration.getScreenContent(), configuration.getOrderInformation(), configuration.getCardDetails(), configuration.getContactInformation(), configuration.getDifferentPaymentMethodAction(), configuration.getTermsAndConditionsAction());
        }
        throw new NoWhenBranchMatchedException();
    }
}
