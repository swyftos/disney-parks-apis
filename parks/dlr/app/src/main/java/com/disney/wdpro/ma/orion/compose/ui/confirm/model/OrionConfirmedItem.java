package com.disney.wdpro.ma.orion.compose.ui.confirm.model;

import com.disney.wdpro.ma.jetpack.compose.common.MAPadding;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAConfirmationNumberDateModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAConfirmedDisplayMessageModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAContactUsSectionModel;
import com.disney.wdpro.ma.orion.compose.models.confirm.MAPaymentTransactionDetailModel;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAConfirmationImageLottieModel;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAContactInfoSectionModel;
import com.disney.wdpro.ma.orion.compose.ui.confirm.MAOrderConfirmationProductDisplayData;
import com.disney.wdpro.ma.orion.compose.ui.confirm.PricePaidDetails;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\n\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\u0082\u0001\n\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem;", "", "ImageLottie", "ConfirmationMessage", "ConfirmationNumberDate", "OrderItem", "ContactInfoSection", "PricePaidDetail", "PaymentTransactionDetail", "ContactUsSection", "Divider", "Spacer", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$ConfirmationMessage;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$ConfirmationNumberDate;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$ContactInfoSection;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$ContactUsSection;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$Divider;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$ImageLottie;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$OrderItem;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$PaymentTransactionDetail;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$PricePaidDetail;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$Spacer;", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionConfirmedItem {

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$ConfirmationMessage;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem;", "confirmationMessage", "Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmedDisplayMessageModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmedDisplayMessageModel;)V", "getConfirmationMessage", "()Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmedDisplayMessageModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ConfirmationMessage implements OrionConfirmedItem {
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$ConfirmationNumberDate;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem;", "confirmationNumberDate", "Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmationNumberDateModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmationNumberDateModel;)V", "getConfirmationNumberDate", "()Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAConfirmationNumberDateModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ConfirmationNumberDate implements OrionConfirmedItem {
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$ContactInfoSection;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem;", "contactInfoSection", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAContactInfoSectionModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAContactInfoSectionModel;)V", "getContactInfoSection", "()Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAContactInfoSectionModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ContactInfoSection implements OrionConfirmedItem {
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

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$ContactUsSection;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem;", "contactUsSection", "Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAContactUsSectionModel;", "dialActionHandler", "Lkotlin/Function0;", "", "accessibilityDialActionHandler", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAContactUsSectionModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getContactUsSection", "()Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAContactUsSectionModel;", "getDialActionHandler", "()Lkotlin/jvm/functions/Function0;", "getAccessibilityDialActionHandler", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ContactUsSection implements OrionConfirmedItem {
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$Divider;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem;", "padding", "Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;)V", "getPadding", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MAPadding;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Divider implements OrionConfirmedItem {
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$ImageLottie;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem;", "imageLottie", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationImageLottieModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationImageLottieModel;)V", "getImageLottie", "()Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAConfirmationImageLottieModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ImageLottie implements OrionConfirmedItem {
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$PaymentTransactionDetail;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem;", "paymentTransactionDetail", "Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAPaymentTransactionDetailModel;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAPaymentTransactionDetailModel;)V", "getPaymentTransactionDetail", "()Lcom/disney/wdpro/ma/orion/compose/models/confirm/MAPaymentTransactionDetailModel;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PaymentTransactionDetail implements OrionConfirmedItem {
        public static final int $stable = MAPaymentTransactionDetailModel.$stable;

        @NotNull
        private final MAPaymentTransactionDetailModel paymentTransactionDetail;

        public PaymentTransactionDetail(@NotNull MAPaymentTransactionDetailModel mAPaymentTransactionDetailModel) {
            Intrinsics.checkNotNullParameter(mAPaymentTransactionDetailModel, "paymentTransactionDetail");
            this.paymentTransactionDetail = mAPaymentTransactionDetailModel;
        }

        public static /* synthetic */ PaymentTransactionDetail copy$default(PaymentTransactionDetail paymentTransactionDetail, MAPaymentTransactionDetailModel mAPaymentTransactionDetailModel, int i, Object obj) {
            if ((i & 1) != 0) {
                mAPaymentTransactionDetailModel = paymentTransactionDetail.paymentTransactionDetail;
            }
            return paymentTransactionDetail.copy(mAPaymentTransactionDetailModel);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAPaymentTransactionDetailModel getPaymentTransactionDetail() {
            return this.paymentTransactionDetail;
        }

        @NotNull
        public final PaymentTransactionDetail copy(@NotNull MAPaymentTransactionDetailModel paymentTransactionDetail) {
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
        public final MAPaymentTransactionDetailModel getPaymentTransactionDetail() {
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

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$PricePaidDetail;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem;", "pricePaidDetail", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails;", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails;)V", "getPricePaidDetail", "()Lcom/disney/wdpro/ma/orion/compose/ui/confirm/PricePaidDetails;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PricePaidDetail implements OrionConfirmedItem {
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

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$Spacer;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem;", "Lx3/h;", ComposeSessionReplayConstants.CSS.WIDTH, "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "component1-D9Ej5fM", "()F", "component1", "copy-0680j_4", "(F)Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$Spacer;", "copy", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "getWidth-D9Ej5fM", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Spacer implements OrionConfirmedItem {
        public static final int $stable = 0;
        private final float width;

        public /* synthetic */ Spacer(float f, DefaultConstructorMarker defaultConstructorMarker) {
            this(f);
        }

        /* JADX INFO: renamed from: copy-0680j_4$default, reason: not valid java name */
        public static /* synthetic */ Spacer m277copy0680j_4$default(Spacer spacer, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                f = spacer.width;
            }
            return spacer.m279copy0680j_4(f);
        }

        /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name and from getter */
        public final float getWidth() {
            return this.width;
        }

        @NotNull
        /* JADX INFO: renamed from: copy-0680j_4, reason: not valid java name */
        public final Spacer m279copy0680j_4(float width) {
            return new Spacer(width, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Spacer) && h.j(this.width, ((Spacer) other).width);
        }

        /* JADX INFO: renamed from: getWidth-D9Ej5fM, reason: not valid java name */
        public final float m280getWidthD9Ej5fM() {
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

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem$OrderItem;", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/model/OrionConfirmedItem;", "orderItem", "Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAOrderConfirmationProductDisplayData;", "importantDetailsClickHandler", "Lkotlin/Function0;", "", "<init>", "(Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAOrderConfirmationProductDisplayData;Lkotlin/jvm/functions/Function0;)V", "getOrderItem", "()Lcom/disney/wdpro/ma/orion/compose/ui/confirm/MAOrderConfirmationProductDisplayData;", "getImportantDetailsClickHandler", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "orion-compose-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrderItem implements OrionConfirmedItem {
        public static final int $stable = 8;

        @Nullable
        private final Function0<Unit> importantDetailsClickHandler;

        @NotNull
        private final MAOrderConfirmationProductDisplayData orderItem;

        public OrderItem(@NotNull MAOrderConfirmationProductDisplayData mAOrderConfirmationProductDisplayData, @Nullable Function0<Unit> function0) {
            Intrinsics.checkNotNullParameter(mAOrderConfirmationProductDisplayData, "orderItem");
            this.orderItem = mAOrderConfirmationProductDisplayData;
            this.importantDetailsClickHandler = function0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrderItem copy$default(OrderItem orderItem, MAOrderConfirmationProductDisplayData mAOrderConfirmationProductDisplayData, Function0 function0, int i, Object obj) {
            if ((i & 1) != 0) {
                mAOrderConfirmationProductDisplayData = orderItem.orderItem;
            }
            if ((i & 2) != 0) {
                function0 = orderItem.importantDetailsClickHandler;
            }
            return orderItem.copy(mAOrderConfirmationProductDisplayData, function0);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MAOrderConfirmationProductDisplayData getOrderItem() {
            return this.orderItem;
        }

        @Nullable
        public final Function0<Unit> component2() {
            return this.importantDetailsClickHandler;
        }

        @NotNull
        public final OrderItem copy(@NotNull MAOrderConfirmationProductDisplayData orderItem, @Nullable Function0<Unit> importantDetailsClickHandler) {
            Intrinsics.checkNotNullParameter(orderItem, "orderItem");
            return new OrderItem(orderItem, importantDetailsClickHandler);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrderItem)) {
                return false;
            }
            OrderItem orderItem = (OrderItem) other;
            return Intrinsics.areEqual(this.orderItem, orderItem.orderItem) && Intrinsics.areEqual(this.importantDetailsClickHandler, orderItem.importantDetailsClickHandler);
        }

        @Nullable
        public final Function0<Unit> getImportantDetailsClickHandler() {
            return this.importantDetailsClickHandler;
        }

        @NotNull
        public final MAOrderConfirmationProductDisplayData getOrderItem() {
            return this.orderItem;
        }

        public int hashCode() {
            int iHashCode = this.orderItem.hashCode() * 31;
            Function0<Unit> function0 = this.importantDetailsClickHandler;
            return iHashCode + (function0 == null ? 0 : function0.hashCode());
        }

        @NotNull
        public String toString() {
            return "OrderItem(orderItem=" + this.orderItem + ", importantDetailsClickHandler=" + this.importantDetailsClickHandler + ")";
        }

        public /* synthetic */ OrderItem(MAOrderConfirmationProductDisplayData mAOrderConfirmationProductDisplayData, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(mAOrderConfirmationProductDisplayData, (i & 2) != 0 ? null : function0);
        }
    }
}
