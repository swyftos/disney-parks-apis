package com.disney.wdpro.mmdp.data.dynamic_data.cms;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u00020\rH\u0016J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentEnrollPartySelection;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "mmdpCopy", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentEnrollPartySelection$MmdpCopy;", "easterEgg", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentEnrollPartySelection$MmdpEasterEgg;", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentEnrollPartySelection$MmdpCopy;Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentEnrollPartySelection$MmdpEasterEgg;)V", "getMmdpCopy", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentEnrollPartySelection$MmdpCopy;", "getEasterEgg", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentEnrollPartySelection$MmdpEasterEgg;", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "", "MmdpCopy", "MmdpEasterEgg", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpDocumentEnrollPartySelection implements MmdpDocumentValidation {

    @Nullable
    private final MmdpEasterEgg easterEgg;

    @SerializedName(MmdpCMSDynamicDataKt.COPY_FIELD_NAME)
    @Nullable
    private final MmdpCopy mmdpCopy;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010$\u001a\u00020%H\u0016J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J½\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u0006="}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentEnrollPartySelection$MmdpCopy;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "title", "", "titleAccessibility", "primaryGuestHeader", "primaryGuestHeaderAccessibility", "managedGuestsHeader", "managedGuestsHeaderAccessibility", "disclaimer", "disclaimerAccessibility", "maxPartySelectedGuestMessage", "maxPartySelectedGuestMessageAccessibility", "saveToPhoneButtonAccessibility", "nfcDisabledDialogTitle", "nfcDisabledDialogMessage", "nfcDisabledDialogSettingsCta", "nfcDisabledDialogCloseCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getPrimaryGuestHeader", "getPrimaryGuestHeaderAccessibility", "getManagedGuestsHeader", "getManagedGuestsHeaderAccessibility", "getDisclaimer", "getDisclaimerAccessibility", "getMaxPartySelectedGuestMessage", "getMaxPartySelectedGuestMessageAccessibility", "getSaveToPhoneButtonAccessibility", "getNfcDisabledDialogTitle", "getNfcDisabledDialogMessage", "getNfcDisabledDialogSettingsCta", "getNfcDisabledDialogCloseCta", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MmdpCopy implements MmdpDocumentValidation {

        @Nullable
        private final String disclaimer;

        @Nullable
        private final String disclaimerAccessibility;

        @Nullable
        private final String managedGuestsHeader;

        @Nullable
        private final String managedGuestsHeaderAccessibility;

        @Nullable
        private final String maxPartySelectedGuestMessage;

        @Nullable
        private final String maxPartySelectedGuestMessageAccessibility;

        @Nullable
        private final String nfcDisabledDialogCloseCta;

        @Nullable
        private final String nfcDisabledDialogMessage;

        @Nullable
        private final String nfcDisabledDialogSettingsCta;

        @Nullable
        private final String nfcDisabledDialogTitle;

        @Nullable
        private final String primaryGuestHeader;

        @Nullable
        private final String primaryGuestHeaderAccessibility;

        @Nullable
        private final String saveToPhoneButtonAccessibility;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public MmdpCopy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15) {
            this.title = str;
            this.titleAccessibility = str2;
            this.primaryGuestHeader = str3;
            this.primaryGuestHeaderAccessibility = str4;
            this.managedGuestsHeader = str5;
            this.managedGuestsHeaderAccessibility = str6;
            this.disclaimer = str7;
            this.disclaimerAccessibility = str8;
            this.maxPartySelectedGuestMessage = str9;
            this.maxPartySelectedGuestMessageAccessibility = str10;
            this.saveToPhoneButtonAccessibility = str11;
            this.nfcDisabledDialogTitle = str12;
            this.nfcDisabledDialogMessage = str13;
            this.nfcDisabledDialogSettingsCta = str14;
            this.nfcDisabledDialogCloseCta = str15;
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getMaxPartySelectedGuestMessageAccessibility() {
            return this.maxPartySelectedGuestMessageAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getSaveToPhoneButtonAccessibility() {
            return this.saveToPhoneButtonAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getNfcDisabledDialogTitle() {
            return this.nfcDisabledDialogTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getNfcDisabledDialogMessage() {
            return this.nfcDisabledDialogMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getNfcDisabledDialogSettingsCta() {
            return this.nfcDisabledDialogSettingsCta;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getNfcDisabledDialogCloseCta() {
            return this.nfcDisabledDialogCloseCta;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPrimaryGuestHeader() {
            return this.primaryGuestHeader;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPrimaryGuestHeaderAccessibility() {
            return this.primaryGuestHeaderAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getManagedGuestsHeader() {
            return this.managedGuestsHeader;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getManagedGuestsHeaderAccessibility() {
            return this.managedGuestsHeaderAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getDisclaimer() {
            return this.disclaimer;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getDisclaimerAccessibility() {
            return this.disclaimerAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getMaxPartySelectedGuestMessage() {
            return this.maxPartySelectedGuestMessage;
        }

        @NotNull
        public final MmdpCopy copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String primaryGuestHeader, @Nullable String primaryGuestHeaderAccessibility, @Nullable String managedGuestsHeader, @Nullable String managedGuestsHeaderAccessibility, @Nullable String disclaimer, @Nullable String disclaimerAccessibility, @Nullable String maxPartySelectedGuestMessage, @Nullable String maxPartySelectedGuestMessageAccessibility, @Nullable String saveToPhoneButtonAccessibility, @Nullable String nfcDisabledDialogTitle, @Nullable String nfcDisabledDialogMessage, @Nullable String nfcDisabledDialogSettingsCta, @Nullable String nfcDisabledDialogCloseCta) {
            return new MmdpCopy(title, titleAccessibility, primaryGuestHeader, primaryGuestHeaderAccessibility, managedGuestsHeader, managedGuestsHeaderAccessibility, disclaimer, disclaimerAccessibility, maxPartySelectedGuestMessage, maxPartySelectedGuestMessageAccessibility, saveToPhoneButtonAccessibility, nfcDisabledDialogTitle, nfcDisabledDialogMessage, nfcDisabledDialogSettingsCta, nfcDisabledDialogCloseCta);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MmdpCopy)) {
                return false;
            }
            MmdpCopy mmdpCopy = (MmdpCopy) other;
            return Intrinsics.areEqual(this.title, mmdpCopy.title) && Intrinsics.areEqual(this.titleAccessibility, mmdpCopy.titleAccessibility) && Intrinsics.areEqual(this.primaryGuestHeader, mmdpCopy.primaryGuestHeader) && Intrinsics.areEqual(this.primaryGuestHeaderAccessibility, mmdpCopy.primaryGuestHeaderAccessibility) && Intrinsics.areEqual(this.managedGuestsHeader, mmdpCopy.managedGuestsHeader) && Intrinsics.areEqual(this.managedGuestsHeaderAccessibility, mmdpCopy.managedGuestsHeaderAccessibility) && Intrinsics.areEqual(this.disclaimer, mmdpCopy.disclaimer) && Intrinsics.areEqual(this.disclaimerAccessibility, mmdpCopy.disclaimerAccessibility) && Intrinsics.areEqual(this.maxPartySelectedGuestMessage, mmdpCopy.maxPartySelectedGuestMessage) && Intrinsics.areEqual(this.maxPartySelectedGuestMessageAccessibility, mmdpCopy.maxPartySelectedGuestMessageAccessibility) && Intrinsics.areEqual(this.saveToPhoneButtonAccessibility, mmdpCopy.saveToPhoneButtonAccessibility) && Intrinsics.areEqual(this.nfcDisabledDialogTitle, mmdpCopy.nfcDisabledDialogTitle) && Intrinsics.areEqual(this.nfcDisabledDialogMessage, mmdpCopy.nfcDisabledDialogMessage) && Intrinsics.areEqual(this.nfcDisabledDialogSettingsCta, mmdpCopy.nfcDisabledDialogSettingsCta) && Intrinsics.areEqual(this.nfcDisabledDialogCloseCta, mmdpCopy.nfcDisabledDialogCloseCta);
        }

        @Nullable
        public final String getDisclaimer() {
            return this.disclaimer;
        }

        @Nullable
        public final String getDisclaimerAccessibility() {
            return this.disclaimerAccessibility;
        }

        @Nullable
        public final String getManagedGuestsHeader() {
            return this.managedGuestsHeader;
        }

        @Nullable
        public final String getManagedGuestsHeaderAccessibility() {
            return this.managedGuestsHeaderAccessibility;
        }

        @Nullable
        public final String getMaxPartySelectedGuestMessage() {
            return this.maxPartySelectedGuestMessage;
        }

        @Nullable
        public final String getMaxPartySelectedGuestMessageAccessibility() {
            return this.maxPartySelectedGuestMessageAccessibility;
        }

        @Nullable
        public final String getNfcDisabledDialogCloseCta() {
            return this.nfcDisabledDialogCloseCta;
        }

        @Nullable
        public final String getNfcDisabledDialogMessage() {
            return this.nfcDisabledDialogMessage;
        }

        @Nullable
        public final String getNfcDisabledDialogSettingsCta() {
            return this.nfcDisabledDialogSettingsCta;
        }

        @Nullable
        public final String getNfcDisabledDialogTitle() {
            return this.nfcDisabledDialogTitle;
        }

        @Nullable
        public final String getPrimaryGuestHeader() {
            return this.primaryGuestHeader;
        }

        @Nullable
        public final String getPrimaryGuestHeaderAccessibility() {
            return this.primaryGuestHeaderAccessibility;
        }

        @Nullable
        public final String getSaveToPhoneButtonAccessibility() {
            return this.saveToPhoneButtonAccessibility;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.primaryGuestHeader;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.primaryGuestHeaderAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.managedGuestsHeader;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.managedGuestsHeaderAccessibility;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.disclaimer;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.disclaimerAccessibility;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.maxPartySelectedGuestMessage;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.maxPartySelectedGuestMessageAccessibility;
            int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.saveToPhoneButtonAccessibility;
            int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.nfcDisabledDialogTitle;
            int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.nfcDisabledDialogMessage;
            int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
            String str14 = this.nfcDisabledDialogSettingsCta;
            int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
            String str15 = this.nfcDisabledDialogCloseCta;
            return iHashCode14 + (str15 != null ? str15.hashCode() : 0);
        }

        @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
        @NotNull
        public MmdpDocumentValidation.ValidationResult isValid() {
            String str = this.primaryGuestHeader;
            if (str == null || str.length() == 0) {
                return new MmdpDocumentValidation.ValidationResult.Failed("primaryGuestHeader");
            }
            String str2 = this.managedGuestsHeader;
            return (str2 == null || str2.length() == 0) ? new MmdpDocumentValidation.ValidationResult.Failed("managedGuestsHeader") : MmdpDocumentValidation.ValidationResult.Successful.INSTANCE;
        }

        @NotNull
        public String toString() {
            return "MmdpCopy(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", primaryGuestHeader=" + this.primaryGuestHeader + ", primaryGuestHeaderAccessibility=" + this.primaryGuestHeaderAccessibility + ", managedGuestsHeader=" + this.managedGuestsHeader + ", managedGuestsHeaderAccessibility=" + this.managedGuestsHeaderAccessibility + ", disclaimer=" + this.disclaimer + ", disclaimerAccessibility=" + this.disclaimerAccessibility + ", maxPartySelectedGuestMessage=" + this.maxPartySelectedGuestMessage + ", maxPartySelectedGuestMessageAccessibility=" + this.maxPartySelectedGuestMessageAccessibility + ", saveToPhoneButtonAccessibility=" + this.saveToPhoneButtonAccessibility + ", nfcDisabledDialogTitle=" + this.nfcDisabledDialogTitle + ", nfcDisabledDialogMessage=" + this.nfcDisabledDialogMessage + ", nfcDisabledDialogSettingsCta=" + this.nfcDisabledDialogSettingsCta + ", nfcDisabledDialogCloseCta=" + this.nfcDisabledDialogCloseCta + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentEnrollPartySelection$MmdpEasterEgg;", "", "enabled", "", "jsonUrl", "", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;)V", "getEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getJsonUrl", "()Ljava/lang/String;", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "(Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentEnrollPartySelection$MmdpEasterEgg;", "equals", "other", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MmdpEasterEgg {

        @Nullable
        private final Boolean enabled;

        @Nullable
        private final String jsonUrl;

        public MmdpEasterEgg(@Nullable Boolean bool, @Nullable String str) {
            this.enabled = bool;
            this.jsonUrl = str;
        }

        public static /* synthetic */ MmdpEasterEgg copy$default(MmdpEasterEgg mmdpEasterEgg, Boolean bool, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                bool = mmdpEasterEgg.enabled;
            }
            if ((i & 2) != 0) {
                str = mmdpEasterEgg.jsonUrl;
            }
            return mmdpEasterEgg.copy(bool, str);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Boolean getEnabled() {
            return this.enabled;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getJsonUrl() {
            return this.jsonUrl;
        }

        @NotNull
        public final MmdpEasterEgg copy(@Nullable Boolean enabled, @Nullable String jsonUrl) {
            return new MmdpEasterEgg(enabled, jsonUrl);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MmdpEasterEgg)) {
                return false;
            }
            MmdpEasterEgg mmdpEasterEgg = (MmdpEasterEgg) other;
            return Intrinsics.areEqual(this.enabled, mmdpEasterEgg.enabled) && Intrinsics.areEqual(this.jsonUrl, mmdpEasterEgg.jsonUrl);
        }

        @Nullable
        public final Boolean getEnabled() {
            return this.enabled;
        }

        @Nullable
        public final String getJsonUrl() {
            return this.jsonUrl;
        }

        public int hashCode() {
            Boolean bool = this.enabled;
            int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
            String str = this.jsonUrl;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "MmdpEasterEgg(enabled=" + this.enabled + ", jsonUrl=" + this.jsonUrl + ")";
        }
    }

    public MmdpDocumentEnrollPartySelection(@Nullable MmdpCopy mmdpCopy, @Nullable MmdpEasterEgg mmdpEasterEgg) {
        this.mmdpCopy = mmdpCopy;
        this.easterEgg = mmdpEasterEgg;
    }

    public static /* synthetic */ MmdpDocumentEnrollPartySelection copy$default(MmdpDocumentEnrollPartySelection mmdpDocumentEnrollPartySelection, MmdpCopy mmdpCopy, MmdpEasterEgg mmdpEasterEgg, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpCopy = mmdpDocumentEnrollPartySelection.mmdpCopy;
        }
        if ((i & 2) != 0) {
            mmdpEasterEgg = mmdpDocumentEnrollPartySelection.easterEgg;
        }
        return mmdpDocumentEnrollPartySelection.copy(mmdpCopy, mmdpEasterEgg);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpCopy getMmdpCopy() {
        return this.mmdpCopy;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MmdpEasterEgg getEasterEgg() {
        return this.easterEgg;
    }

    @NotNull
    public final MmdpDocumentEnrollPartySelection copy(@Nullable MmdpCopy mmdpCopy, @Nullable MmdpEasterEgg easterEgg) {
        return new MmdpDocumentEnrollPartySelection(mmdpCopy, easterEgg);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpDocumentEnrollPartySelection)) {
            return false;
        }
        MmdpDocumentEnrollPartySelection mmdpDocumentEnrollPartySelection = (MmdpDocumentEnrollPartySelection) other;
        return Intrinsics.areEqual(this.mmdpCopy, mmdpDocumentEnrollPartySelection.mmdpCopy) && Intrinsics.areEqual(this.easterEgg, mmdpDocumentEnrollPartySelection.easterEgg);
    }

    @Nullable
    public final MmdpEasterEgg getEasterEgg() {
        return this.easterEgg;
    }

    @Nullable
    public final MmdpCopy getMmdpCopy() {
        return this.mmdpCopy;
    }

    public int hashCode() {
        MmdpCopy mmdpCopy = this.mmdpCopy;
        int iHashCode = (mmdpCopy == null ? 0 : mmdpCopy.hashCode()) * 31;
        MmdpEasterEgg mmdpEasterEgg = this.easterEgg;
        return iHashCode + (mmdpEasterEgg != null ? mmdpEasterEgg.hashCode() : 0);
    }

    @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
    @NotNull
    public MmdpDocumentValidation.ValidationResult isValid() {
        MmdpDocumentValidation.ValidationResult validationResultIsValid;
        MmdpCopy mmdpCopy = this.mmdpCopy;
        return (mmdpCopy == null || (validationResultIsValid = mmdpCopy.isValid()) == null) ? new MmdpDocumentValidation.ValidationResult.Failed("mmdpCopy") : validationResultIsValid;
    }

    @NotNull
    public String toString() {
        return "MmdpDocumentEnrollPartySelection(mmdpCopy=" + this.mmdpCopy + ", easterEgg=" + this.easterEgg + ")";
    }
}
