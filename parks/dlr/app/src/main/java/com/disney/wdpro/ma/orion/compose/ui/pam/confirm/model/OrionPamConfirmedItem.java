package com.disney.wdpro.ma.orion.compose.ui.pam.confirm.model;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAConfirmationNumberDateModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAConfirmedDisplayMessageModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAContactUsSectionModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAPaymentTransactionDetailModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.pam.MAPamOrderConfirmationProductDisplayData;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAConfirmationImageLottieModel;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAContactInfoSectionModel;
import com.disney.wdpro.ma.orion.compose.ui.confirm.PricePaidDetails;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\f\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u0082\u0001\f\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem;", "", "ImageLottie", "ConfirmationMessage", "ConfirmationNumberDate", "PrimaryCTA", "SecondaryCTA", "OrderItem", "ContactInfoSection", "PricePaidDetail", "PaymentTransactionDetail", "ContactUsSection", "Divider", "Spacer", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$ConfirmationMessage;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$ConfirmationNumberDate;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$ContactInfoSection;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$ContactUsSection;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$Divider;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$ImageLottie;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$OrderItem;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$PaymentTransactionDetail;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$PricePaidDetail;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$PrimaryCTA;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$SecondaryCTA;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$Spacer;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionPamConfirmedItem {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$ConfirmationMessage;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem;", "confirmationMessage", "Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmedDisplayMessageModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmedDisplayMessageModel;)V", "getConfirmationMessage", "()Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmedDisplayMessageModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ConfirmationMessage implements OrionPamConfirmedItem {
        public static final int $stable = MAConfirmedDisplayMessageModel.$stable;

        @NotNull
        private final MAConfirmedDisplayMessageModel confirmationMessage;

        public ConfirmationMessage(@NotNull MAConfirmedDisplayMessageModel mAConfirmedDisplayMessageModel) {
            Intrinsics.checkNotNullParameter(mAConfirmedDisplayMessageModel, "confirmationMessage");
            this.confirmationMessage = mAConfirmedDisplayMessageModel;
        }

        public static /* synthetic */ ConfirmationMessage copy$default(ConfirmationMessage confirmationMessage, MAConfirmedDisplayMessageModel mAConfirmedDisplayMessageModel, int i, Object obj) {
            if ((i & 1) != 0) {
                mAConfirmedDisplayMessageModel = confirmationMessage.confirmationMessage;
            }
            return confirmationMessage.copy(mAConfirmedDisplayMessageModel);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAConfirmedDisplayMessageModel getConfirmationMessage() {
            return this.confirmationMessage;
        }

        @NotNull
        public final ConfirmationMessage copy(@NotNull MAConfirmedDisplayMessageModel confirmationMessage) {
            Intrinsics.checkNotNullParameter(confirmationMessage, "confirmationMessage");
            return new ConfirmationMessage(confirmationMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConfirmationMessage) && Intrinsics.areEqual(this.confirmationMessage, ((ConfirmationMessage) other).confirmationMessage);
        }

        @NotNull
        public final MAConfirmedDisplayMessageModel getConfirmationMessage() {
            return this.confirmationMessage;
        }

        public int hashCode() {
            return this.confirmationMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConfirmationMessage(confirmationMessage=" + this.confirmationMessage + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$ConfirmationNumberDate;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem;", "confirmationNumberDate", "Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmationNumberDateModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmationNumberDateModel;)V", "getConfirmationNumberDate", "()Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmationNumberDateModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ConfirmationNumberDate implements OrionPamConfirmedItem {
        public static final int $stable = MAConfirmationNumberDateModel.$stable;

        @NotNull
        private final MAConfirmationNumberDateModel confirmationNumberDate;

        public ConfirmationNumberDate(@NotNull MAConfirmationNumberDateModel mAConfirmationNumberDateModel) {
            Intrinsics.checkNotNullParameter(mAConfirmationNumberDateModel, "confirmationNumberDate");
            this.confirmationNumberDate = mAConfirmationNumberDateModel;
        }

        public static /* synthetic */ ConfirmationNumberDate copy$default(ConfirmationNumberDate confirmationNumberDate, MAConfirmationNumberDateModel mAConfirmationNumberDateModel, int i, Object obj) {
            if ((i & 1) != 0) {
                mAConfirmationNumberDateModel = confirmationNumberDate.confirmationNumberDate;
            }
            return confirmationNumberDate.copy(mAConfirmationNumberDateModel);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAConfirmationNumberDateModel getConfirmationNumberDate() {
            return this.confirmationNumberDate;
        }

        @NotNull
        public final ConfirmationNumberDate copy(@NotNull MAConfirmationNumberDateModel confirmationNumberDate) {
            Intrinsics.checkNotNullParameter(confirmationNumberDate, "confirmationNumberDate");
            return new ConfirmationNumberDate(confirmationNumberDate);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ConfirmationNumberDate) && Intrinsics.areEqual(this.confirmationNumberDate, ((ConfirmationNumberDate) other).confirmationNumberDate);
        }

        @NotNull
        public final MAConfirmationNumberDateModel getConfirmationNumberDate() {
            return this.confirmationNumberDate;
        }

        public int hashCode() {
            return this.confirmationNumberDate.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConfirmationNumberDate(confirmationNumberDate=" + this.confirmationNumberDate + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$ContactInfoSection;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem;", "contactInfoSection", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAContactInfoSectionModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAContactInfoSectionModel;)V", "getContactInfoSection", "()Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAContactInfoSectionModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ContactInfoSection implements OrionPamConfirmedItem {
        public static final int $stable = 8;

        @NotNull
        private final MAContactInfoSectionModel contactInfoSection;

        public ContactInfoSection(@NotNull MAContactInfoSectionModel mAContactInfoSectionModel) {
            Intrinsics.checkNotNullParameter(mAContactInfoSectionModel, "contactInfoSection");
            this.contactInfoSection = mAContactInfoSectionModel;
        }

        public static /* synthetic */ ContactInfoSection copy$default(ContactInfoSection contactInfoSection, MAContactInfoSectionModel mAContactInfoSectionModel, int i, Object obj) {
            if ((i & 1) != 0) {
                mAContactInfoSectionModel = contactInfoSection.contactInfoSection;
            }
            return contactInfoSection.copy(mAContactInfoSectionModel);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAContactInfoSectionModel getContactInfoSection() {
            return this.contactInfoSection;
        }

        @NotNull
        public final ContactInfoSection copy(@NotNull MAContactInfoSectionModel contactInfoSection) {
            Intrinsics.checkNotNullParameter(contactInfoSection, "contactInfoSection");
            return new ContactInfoSection(contactInfoSection);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ContactInfoSection) && Intrinsics.areEqual(this.contactInfoSection, ((ContactInfoSection) other).contactInfoSection);
        }

        @NotNull
        public final MAContactInfoSectionModel getContactInfoSection() {
            return this.contactInfoSection;
        }

        public int hashCode() {
            return this.contactInfoSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContactInfoSection(contactInfoSection=" + this.contactInfoSection + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$ContactUsSection;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem;", "contactUsSection", "Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAContactUsSectionModel;", "dialActionHandler", "Lkotlin/Function0;", "", "accessibilityDialActionHandler", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAContactUsSectionModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getContactUsSection", "()Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAContactUsSectionModel;", "getDialActionHandler", "()Lkotlin/jvm/functions/Function0;", "getAccessibilityDialActionHandler", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ContactUsSection implements OrionPamConfirmedItem {
        public static final int $stable = MAContactUsSectionModel.$stable;

        @NotNull
        private final Function0<Unit> accessibilityDialActionHandler;

        @NotNull
        private final MAContactUsSectionModel contactUsSection;

        @NotNull
        private final Function0<Unit> dialActionHandler;

        public ContactUsSection(@NotNull MAContactUsSectionModel mAContactUsSectionModel, @NotNull Function0<Unit> function0, @NotNull Function0<Unit> function1) {
            Intrinsics.checkNotNullParameter(mAContactUsSectionModel, "contactUsSection");
            Intrinsics.checkNotNullParameter(function0, "dialActionHandler");
            Intrinsics.checkNotNullParameter(function1, "accessibilityDialActionHandler");
            this.contactUsSection = mAContactUsSectionModel;
            this.dialActionHandler = function0;
            this.accessibilityDialActionHandler = function1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ContactUsSection copy$default(ContactUsSection contactUsSection, MAContactUsSectionModel mAContactUsSectionModel, Function0 function0, Function0 function1, int i, Object obj) {
            if ((i & 1) != 0) {
                mAContactUsSectionModel = contactUsSection.contactUsSection;
            }
            if ((i & 2) != 0) {
                function0 = contactUsSection.dialActionHandler;
            }
            if ((i & 4) != 0) {
                function1 = contactUsSection.accessibilityDialActionHandler;
            }
            return contactUsSection.copy(mAContactUsSectionModel, function0, function1);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAContactUsSectionModel getContactUsSection() {
            return this.contactUsSection;
        }

        @NotNull
        public final Function0<Unit> component2() {
            return this.dialActionHandler;
        }

        @NotNull
        public final Function0<Unit> component3() {
            return this.accessibilityDialActionHandler;
        }

        @NotNull
        public final ContactUsSection copy(@NotNull MAContactUsSectionModel contactUsSection, @NotNull Function0<Unit> dialActionHandler, @NotNull Function0<Unit> accessibilityDialActionHandler) {
            Intrinsics.checkNotNullParameter(contactUsSection, "contactUsSection");
            Intrinsics.checkNotNullParameter(dialActionHandler, "dialActionHandler");
            Intrinsics.checkNotNullParameter(accessibilityDialActionHandler, "accessibilityDialActionHandler");
            return new ContactUsSection(contactUsSection, dialActionHandler, accessibilityDialActionHandler);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ContactUsSection)) {
                return false;
            }
            ContactUsSection contactUsSection = (ContactUsSection) other;
            return Intrinsics.areEqual(this.contactUsSection, contactUsSection.contactUsSection) && Intrinsics.areEqual(this.dialActionHandler, contactUsSection.dialActionHandler) && Intrinsics.areEqual(this.accessibilityDialActionHandler, contactUsSection.accessibilityDialActionHandler);
        }

        @NotNull
        public final Function0<Unit> getAccessibilityDialActionHandler() {
            return this.accessibilityDialActionHandler;
        }

        @NotNull
        public final MAContactUsSectionModel getContactUsSection() {
            return this.contactUsSection;
        }

        @NotNull
        public final Function0<Unit> getDialActionHandler() {
            return this.dialActionHandler;
        }

        public int hashCode() {
            return (((this.contactUsSection.hashCode() * 31) + this.dialActionHandler.hashCode()) * 31) + this.accessibilityDialActionHandler.hashCode();
        }

        @NotNull
        public String toString() {
            return "ContactUsSection(contactUsSection=" + this.contactUsSection + ", dialActionHandler=" + this.dialActionHandler + ", accessibilityDialActionHandler=" + this.accessibilityDialActionHandler + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$Divider;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem;", "padding", "Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;)V", "getPadding", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Divider implements OrionPamConfirmedItem {
        public static final int $stable = MAPadding.$stable;

        @NotNull
        private final MAPadding padding;

        /* JADX WARN: Illegal instructions before constructor call */
        public Divider() {
            MAPadding mAPadding = null;
            this(mAPadding, 1, mAPadding);
        }

        public static /* synthetic */ Divider copy$default(Divider divider, MAPadding mAPadding, int i, Object obj) {
            if ((i & 1) != 0) {
                mAPadding = divider.padding;
            }
            return divider.copy(mAPadding);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAPadding getPadding() {
            return this.padding;
        }

        @NotNull
        public final Divider copy(@NotNull MAPadding padding) {
            Intrinsics.checkNotNullParameter(padding, "padding");
            return new Divider(padding);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Divider) && Intrinsics.areEqual(this.padding, ((Divider) other).padding);
        }

        @NotNull
        public final MAPadding getPadding() {
            return this.padding;
        }

        public int hashCode() {
            return this.padding.hashCode();
        }

        @NotNull
        public String toString() {
            return "Divider(padding=" + this.padding + ")";
        }

        public Divider(@NotNull MAPadding mAPadding) {
            Intrinsics.checkNotNullParameter(mAPadding, "padding");
            this.padding = mAPadding;
        }

        public /* synthetic */ Divider(MAPadding mAPadding, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new MAPadding(0.0f, 0.0f, 0.0f, 0.0f, 15, (DefaultConstructorMarker) null) : mAPadding);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$ImageLottie;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem;", "imageLottie", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationImageLottieModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationImageLottieModel;)V", "getImageLottie", "()Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationImageLottieModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ImageLottie implements OrionPamConfirmedItem {
        public static final int $stable = 8;

        @NotNull
        private final MAConfirmationImageLottieModel imageLottie;

        public ImageLottie(@NotNull MAConfirmationImageLottieModel mAConfirmationImageLottieModel) {
            Intrinsics.checkNotNullParameter(mAConfirmationImageLottieModel, "imageLottie");
            this.imageLottie = mAConfirmationImageLottieModel;
        }

        public static /* synthetic */ ImageLottie copy$default(ImageLottie imageLottie, MAConfirmationImageLottieModel mAConfirmationImageLottieModel, int i, Object obj) {
            if ((i & 1) != 0) {
                mAConfirmationImageLottieModel = imageLottie.imageLottie;
            }
            return imageLottie.copy(mAConfirmationImageLottieModel);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAConfirmationImageLottieModel getImageLottie() {
            return this.imageLottie;
        }

        @NotNull
        public final ImageLottie copy(@NotNull MAConfirmationImageLottieModel imageLottie) {
            Intrinsics.checkNotNullParameter(imageLottie, "imageLottie");
            return new ImageLottie(imageLottie);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ImageLottie) && Intrinsics.areEqual(this.imageLottie, ((ImageLottie) other).imageLottie);
        }

        @NotNull
        public final MAConfirmationImageLottieModel getImageLottie() {
            return this.imageLottie;
        }

        public int hashCode() {
            return this.imageLottie.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImageLottie(imageLottie=" + this.imageLottie + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$PaymentTransactionDetail;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem;", "paymentTransactionDetail", "", "Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAPaymentTransactionDetailModel;", "<init>", "(Ljava/util/List;)V", "getPaymentTransactionDetail", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaymentTransactionDetail implements OrionPamConfirmedItem {
        public static final int $stable = 8;

        @NotNull
        private final List<MAPaymentTransactionDetailModel> paymentTransactionDetail;

        public PaymentTransactionDetail(@NotNull List<MAPaymentTransactionDetailModel> list) {
            Intrinsics.checkNotNullParameter(list, "paymentTransactionDetail");
            this.paymentTransactionDetail = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PaymentTransactionDetail copy$default(PaymentTransactionDetail paymentTransactionDetail, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = paymentTransactionDetail.paymentTransactionDetail;
            }
            return paymentTransactionDetail.copy(list);
        }

        @NotNull
        public final List<MAPaymentTransactionDetailModel> component1() {
            return this.paymentTransactionDetail;
        }

        @NotNull
        public final PaymentTransactionDetail copy(@NotNull List<MAPaymentTransactionDetailModel> paymentTransactionDetail) {
            Intrinsics.checkNotNullParameter(paymentTransactionDetail, "paymentTransactionDetail");
            return new PaymentTransactionDetail(paymentTransactionDetail);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PaymentTransactionDetail) && Intrinsics.areEqual(this.paymentTransactionDetail, ((PaymentTransactionDetail) other).paymentTransactionDetail);
        }

        @NotNull
        public final List<MAPaymentTransactionDetailModel> getPaymentTransactionDetail() {
            return this.paymentTransactionDetail;
        }

        public int hashCode() {
            return this.paymentTransactionDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentTransactionDetail(paymentTransactionDetail=" + this.paymentTransactionDetail + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$PricePaidDetail;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem;", "pricePaidDetail", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails;)V", "getPricePaidDetail", "()Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PricePaidDetail implements OrionPamConfirmedItem {
        public static final int $stable = 8;

        @NotNull
        private final PricePaidDetails pricePaidDetail;

        public PricePaidDetail(@NotNull PricePaidDetails pricePaidDetails) {
            Intrinsics.checkNotNullParameter(pricePaidDetails, "pricePaidDetail");
            this.pricePaidDetail = pricePaidDetails;
        }

        public static /* synthetic */ PricePaidDetail copy$default(PricePaidDetail pricePaidDetail, PricePaidDetails pricePaidDetails, int i, Object obj) {
            if ((i & 1) != 0) {
                pricePaidDetails = pricePaidDetail.pricePaidDetail;
            }
            return pricePaidDetail.copy(pricePaidDetails);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final PricePaidDetails getPricePaidDetail() {
            return this.pricePaidDetail;
        }

        @NotNull
        public final PricePaidDetail copy(@NotNull PricePaidDetails pricePaidDetail) {
            Intrinsics.checkNotNullParameter(pricePaidDetail, "pricePaidDetail");
            return new PricePaidDetail(pricePaidDetail);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PricePaidDetail) && Intrinsics.areEqual(this.pricePaidDetail, ((PricePaidDetail) other).pricePaidDetail);
        }

        @NotNull
        public final PricePaidDetails getPricePaidDetail() {
            return this.pricePaidDetail;
        }

        public int hashCode() {
            return this.pricePaidDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "PricePaidDetail(pricePaidDetail=" + this.pricePaidDetail + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$PrimaryCTA;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem;", "ctaTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ctaClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getCtaTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCtaClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PrimaryCTA implements OrionPamConfirmedItem {
        public static final int $stable = 8;

        @NotNull
        private final Function0<Unit> ctaClick;

        @NotNull
        private final TextWithAccessibility ctaTitle;

        public PrimaryCTA(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "ctaTitle");
            Intrinsics.checkNotNullParameter(function0, "ctaClick");
            this.ctaTitle = textWithAccessibility;
            this.ctaClick = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PrimaryCTA copy$default(PrimaryCTA primaryCTA, TextWithAccessibility textWithAccessibility, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = primaryCTA.ctaTitle;
            }
            if ((i & 2) != 0) {
                function0 = primaryCTA.ctaClick;
            }
            return primaryCTA.copy(textWithAccessibility, function0);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getCtaTitle() {
            return this.ctaTitle;
        }

        @NotNull
        public final Function0<Unit> component2() {
            return this.ctaClick;
        }

        @NotNull
        public final PrimaryCTA copy(@NotNull TextWithAccessibility ctaTitle, @NotNull Function0<Unit> ctaClick) {
            Intrinsics.checkNotNullParameter(ctaTitle, "ctaTitle");
            Intrinsics.checkNotNullParameter(ctaClick, "ctaClick");
            return new PrimaryCTA(ctaTitle, ctaClick);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimaryCTA)) {
                return false;
            }
            PrimaryCTA primaryCTA = (PrimaryCTA) other;
            return Intrinsics.areEqual(this.ctaTitle, primaryCTA.ctaTitle) && Intrinsics.areEqual(this.ctaClick, primaryCTA.ctaClick);
        }

        @NotNull
        public final Function0<Unit> getCtaClick() {
            return this.ctaClick;
        }

        @NotNull
        public final TextWithAccessibility getCtaTitle() {
            return this.ctaTitle;
        }

        public int hashCode() {
            return (this.ctaTitle.hashCode() * 31) + this.ctaClick.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryCTA(ctaTitle=" + this.ctaTitle + ", ctaClick=" + this.ctaClick + ")";
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$SecondaryCTA;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem;", "ctaTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "ctaClick", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkotlin/jvm/functions/Function0;)V", "getCtaTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getCtaClick", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class SecondaryCTA implements OrionPamConfirmedItem {
        public static final int $stable = 8;

        @NotNull
        private final Function0<Unit> ctaClick;

        @NotNull
        private final TextWithAccessibility ctaTitle;

        public SecondaryCTA(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "ctaTitle");
            Intrinsics.checkNotNullParameter(function0, "ctaClick");
            this.ctaTitle = textWithAccessibility;
            this.ctaClick = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ SecondaryCTA copy$default(SecondaryCTA secondaryCTA, TextWithAccessibility textWithAccessibility, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = secondaryCTA.ctaTitle;
            }
            if ((i & 2) != 0) {
                function0 = secondaryCTA.ctaClick;
            }
            return secondaryCTA.copy(textWithAccessibility, function0);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getCtaTitle() {
            return this.ctaTitle;
        }

        @NotNull
        public final Function0<Unit> component2() {
            return this.ctaClick;
        }

        @NotNull
        public final SecondaryCTA copy(@NotNull TextWithAccessibility ctaTitle, @NotNull Function0<Unit> ctaClick) {
            Intrinsics.checkNotNullParameter(ctaTitle, "ctaTitle");
            Intrinsics.checkNotNullParameter(ctaClick, "ctaClick");
            return new SecondaryCTA(ctaTitle, ctaClick);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecondaryCTA)) {
                return false;
            }
            SecondaryCTA secondaryCTA = (SecondaryCTA) other;
            return Intrinsics.areEqual(this.ctaTitle, secondaryCTA.ctaTitle) && Intrinsics.areEqual(this.ctaClick, secondaryCTA.ctaClick);
        }

        @NotNull
        public final Function0<Unit> getCtaClick() {
            return this.ctaClick;
        }

        @NotNull
        public final TextWithAccessibility getCtaTitle() {
            return this.ctaTitle;
        }

        public int hashCode() {
            return (this.ctaTitle.hashCode() * 31) + this.ctaClick.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryCTA(ctaTitle=" + this.ctaTitle + ", ctaClick=" + this.ctaClick + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$Spacer;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem;", "Lx3/h;", ComposeSessionReplayConstants.CSS.WIDTH, "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-D9Ej5fM", "()F", "component1", "copy-0680j_4", "(F)Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$Spacer;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getWidth-D9Ej5fM", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Spacer implements OrionPamConfirmedItem {
        public static final int $stable = 0;
        private final float width;

        public /* synthetic */ Spacer(float f, DefaultConstructorMarker defaultConstructorMarker) {
            this(f);
        }

        /* JADX INFO: renamed from: copy-0680j_4$default, reason: not valid java name */
        public static /* synthetic */ Spacer m305copy0680j_4$default(Spacer spacer, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = spacer.width;
            }
            return spacer.m307copy0680j_4(f);
        }

        /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name and from getter */
        public final float getWidth() {
            return this.width;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-0680j_4, reason: not valid java name */
        public final Spacer m307copy0680j_4(float width) {
            return new Spacer(width, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Spacer) && h.j(this.width, ((Spacer) other).width);
        }

        /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
        public final float m308getWidthD9Ej5fM() {
            return this.width;
        }

        public int hashCode() {
            return h.k(this.width);
        }

        @NotNull
        public String toString() {
            return "Spacer(width=" + h.l(this.width) + ")";
        }

        private Spacer(float f) {
            this.width = f;
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\tHÆ\u0003J5\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\tHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem$OrderItem;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/OrionPamConfirmedItem;", "orderItem", "Lcom/disney/wdpro/ma/orion/compose/models/confirm/pam/MAPamOrderConfirmationProductDisplayData;", "importantDetailsClickHandler", "Lkotlin/Function1;", "Lcom/disney/wdpro/ma/orion/compose/ui/pam/confirm/model/SeeImportantDetailsConfig;", "", "orderSequence", "", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/models/confirm/pam/MAPamOrderConfirmationProductDisplayData;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "getOrderItem", "()Lcom/disney/wdpro/ma/orion/compose/models/confirm/pam/MAPamOrderConfirmationProductDisplayData;", "getImportantDetailsClickHandler", "()Lkotlin/jvm/functions/Function1;", "getOrderSequence", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderItem implements OrionPamConfirmedItem {
        public static final int $stable = MAPamOrderConfirmationProductDisplayData.$stable;

        @Nullable
        private final Function1<SeeImportantDetailsConfig, Unit> importantDetailsClickHandler;

        @NotNull
        private final MAPamOrderConfirmationProductDisplayData orderItem;

        @NotNull
        private final String orderSequence;

        /* JADX WARN: Multi-variable type inference failed */
        public OrderItem(@NotNull MAPamOrderConfirmationProductDisplayData mAPamOrderConfirmationProductDisplayData, @Nullable Function1<? super SeeImportantDetailsConfig, Unit> function1, @NotNull String str) {
            Intrinsics.checkNotNullParameter(mAPamOrderConfirmationProductDisplayData, "orderItem");
            Intrinsics.checkNotNullParameter(str, "orderSequence");
            this.orderItem = mAPamOrderConfirmationProductDisplayData;
            this.importantDetailsClickHandler = function1;
            this.orderSequence = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderItem copy$default(OrderItem orderItem, MAPamOrderConfirmationProductDisplayData mAPamOrderConfirmationProductDisplayData, Function1 function1, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                mAPamOrderConfirmationProductDisplayData = orderItem.orderItem;
            }
            if ((i & 2) != 0) {
                function1 = orderItem.importantDetailsClickHandler;
            }
            if ((i & 4) != 0) {
                str = orderItem.orderSequence;
            }
            return orderItem.copy(mAPamOrderConfirmationProductDisplayData, function1, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAPamOrderConfirmationProductDisplayData getOrderItem() {
            return this.orderItem;
        }

        @Nullable
        public final Function1<SeeImportantDetailsConfig, Unit> component2() {
            return this.importantDetailsClickHandler;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getOrderSequence() {
            return this.orderSequence;
        }

        @NotNull
        public final OrderItem copy(@NotNull MAPamOrderConfirmationProductDisplayData orderItem, @Nullable Function1<? super SeeImportantDetailsConfig, Unit> importantDetailsClickHandler, @NotNull String orderSequence) {
            Intrinsics.checkNotNullParameter(orderItem, "orderItem");
            Intrinsics.checkNotNullParameter(orderSequence, "orderSequence");
            return new OrderItem(orderItem, importantDetailsClickHandler, orderSequence);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderItem)) {
                return false;
            }
            OrderItem orderItem = (OrderItem) other;
            return Intrinsics.areEqual(this.orderItem, orderItem.orderItem) && Intrinsics.areEqual(this.importantDetailsClickHandler, orderItem.importantDetailsClickHandler) && Intrinsics.areEqual(this.orderSequence, orderItem.orderSequence);
        }

        @Nullable
        public final Function1<SeeImportantDetailsConfig, Unit> getImportantDetailsClickHandler() {
            return this.importantDetailsClickHandler;
        }

        @NotNull
        public final MAPamOrderConfirmationProductDisplayData getOrderItem() {
            return this.orderItem;
        }

        @NotNull
        public final String getOrderSequence() {
            return this.orderSequence;
        }

        public int hashCode() {
            int iHashCode = this.orderItem.hashCode() * 31;
            Function1<SeeImportantDetailsConfig, Unit> function1 = this.importantDetailsClickHandler;
            return ((iHashCode + (function1 == null ? 0 : function1.hashCode())) * 31) + this.orderSequence.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrderItem(orderItem=" + this.orderItem + ", importantDetailsClickHandler=" + this.importantDetailsClickHandler + ", orderSequence=" + this.orderSequence + ")";
        }

        public /* synthetic */ OrderItem(MAPamOrderConfirmationProductDisplayData mAPamOrderConfirmationProductDisplayData, Function1 function1, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAPamOrderConfirmationProductDisplayData, (i & 2) != 0 ? null : function1, str);
        }
    }
}
