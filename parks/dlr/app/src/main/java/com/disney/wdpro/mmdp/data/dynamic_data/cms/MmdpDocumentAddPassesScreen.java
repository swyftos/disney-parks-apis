package com.disney.wdpro.mmdp.data.dynamic_data.cms;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAddPassesScreen;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "mmdpCopy", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAddPassesScreen$MmdpCopy;", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAddPassesScreen$MmdpCopy;)V", "getMmdpCopy", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAddPassesScreen$MmdpCopy;", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "", "MmdpCopy", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpDocumentAddPassesScreen implements MmdpDocumentValidation {

    @SerializedName(MmdpCMSDynamicDataKt.COPY_FIELD_NAME)
    @Nullable
    private final MmdpCopy mmdpCopy;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010$\u001a\u00020%H\u0016J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J½\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u000109HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u0006="}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentAddPassesScreen$MmdpCopy;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "title", "", "titleAccessibility", "header", "headerAccessibility", "disclaimer", "disclaimerAccessibility", "existingPassesHeader", "existingPassesHeaderAccessibility", "everyoneAlreadyHasPassesTitle", "everyoneAlreadyHasPassesTitleAccessibility", "everyoneAlreadyHasPassesMessage", "everyoneAlreadyHasPassesMessageAccessibility", "maxPartySelectedGuestMessage", "maxPartySelectedGuestMessageAccessibility", "saveToPhoneButtonAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getHeader", "getHeaderAccessibility", "getDisclaimer", "getDisclaimerAccessibility", "getExistingPassesHeader", "getExistingPassesHeaderAccessibility", "getEveryoneAlreadyHasPassesTitle", "getEveryoneAlreadyHasPassesTitleAccessibility", "getEveryoneAlreadyHasPassesMessage", "getEveryoneAlreadyHasPassesMessageAccessibility", "getMaxPartySelectedGuestMessage", "getMaxPartySelectedGuestMessageAccessibility", "getSaveToPhoneButtonAccessibility", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class MmdpCopy implements MmdpDocumentValidation {

        @Nullable
        private final String disclaimer;

        @Nullable
        private final String disclaimerAccessibility;

        @Nullable
        private final String everyoneAlreadyHasPassesMessage;

        @Nullable
        private final String everyoneAlreadyHasPassesMessageAccessibility;

        @Nullable
        private final String everyoneAlreadyHasPassesTitle;

        @Nullable
        private final String everyoneAlreadyHasPassesTitleAccessibility;

        @Nullable
        private final String existingPassesHeader;

        @Nullable
        private final String existingPassesHeaderAccessibility;

        @Nullable
        private final String header;

        @Nullable
        private final String headerAccessibility;

        @Nullable
        private final String maxPartySelectedGuestMessage;

        @Nullable
        private final String maxPartySelectedGuestMessageAccessibility;

        @Nullable
        private final String saveToPhoneButtonAccessibility;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public MmdpCopy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15) {
            this.title = str;
            this.titleAccessibility = str2;
            this.header = str3;
            this.headerAccessibility = str4;
            this.disclaimer = str5;
            this.disclaimerAccessibility = str6;
            this.existingPassesHeader = str7;
            this.existingPassesHeaderAccessibility = str8;
            this.everyoneAlreadyHasPassesTitle = str9;
            this.everyoneAlreadyHasPassesTitleAccessibility = str10;
            this.everyoneAlreadyHasPassesMessage = str11;
            this.everyoneAlreadyHasPassesMessageAccessibility = str12;
            this.maxPartySelectedGuestMessage = str13;
            this.maxPartySelectedGuestMessageAccessibility = str14;
            this.saveToPhoneButtonAccessibility = str15;
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getEveryoneAlreadyHasPassesTitleAccessibility() {
            return this.everyoneAlreadyHasPassesTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getEveryoneAlreadyHasPassesMessage() {
            return this.everyoneAlreadyHasPassesMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final String getEveryoneAlreadyHasPassesMessageAccessibility() {
            return this.everyoneAlreadyHasPassesMessageAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component13, reason: from getter */
        public final String getMaxPartySelectedGuestMessage() {
            return this.maxPartySelectedGuestMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component14, reason: from getter */
        public final String getMaxPartySelectedGuestMessageAccessibility() {
            return this.maxPartySelectedGuestMessageAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component15, reason: from getter */
        public final String getSaveToPhoneButtonAccessibility() {
            return this.saveToPhoneButtonAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getHeaderAccessibility() {
            return this.headerAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getDisclaimer() {
            return this.disclaimer;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getDisclaimerAccessibility() {
            return this.disclaimerAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getExistingPassesHeader() {
            return this.existingPassesHeader;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getExistingPassesHeaderAccessibility() {
            return this.existingPassesHeaderAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getEveryoneAlreadyHasPassesTitle() {
            return this.everyoneAlreadyHasPassesTitle;
        }

        @NotNull
        public final MmdpCopy copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String header, @Nullable String headerAccessibility, @Nullable String disclaimer, @Nullable String disclaimerAccessibility, @Nullable String existingPassesHeader, @Nullable String existingPassesHeaderAccessibility, @Nullable String everyoneAlreadyHasPassesTitle, @Nullable String everyoneAlreadyHasPassesTitleAccessibility, @Nullable String everyoneAlreadyHasPassesMessage, @Nullable String everyoneAlreadyHasPassesMessageAccessibility, @Nullable String maxPartySelectedGuestMessage, @Nullable String maxPartySelectedGuestMessageAccessibility, @Nullable String saveToPhoneButtonAccessibility) {
            return new MmdpCopy(title, titleAccessibility, header, headerAccessibility, disclaimer, disclaimerAccessibility, existingPassesHeader, existingPassesHeaderAccessibility, everyoneAlreadyHasPassesTitle, everyoneAlreadyHasPassesTitleAccessibility, everyoneAlreadyHasPassesMessage, everyoneAlreadyHasPassesMessageAccessibility, maxPartySelectedGuestMessage, maxPartySelectedGuestMessageAccessibility, saveToPhoneButtonAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MmdpCopy)) {
                return false;
            }
            MmdpCopy mmdpCopy = (MmdpCopy) other;
            return Intrinsics.areEqual(this.title, mmdpCopy.title) && Intrinsics.areEqual(this.titleAccessibility, mmdpCopy.titleAccessibility) && Intrinsics.areEqual(this.header, mmdpCopy.header) && Intrinsics.areEqual(this.headerAccessibility, mmdpCopy.headerAccessibility) && Intrinsics.areEqual(this.disclaimer, mmdpCopy.disclaimer) && Intrinsics.areEqual(this.disclaimerAccessibility, mmdpCopy.disclaimerAccessibility) && Intrinsics.areEqual(this.existingPassesHeader, mmdpCopy.existingPassesHeader) && Intrinsics.areEqual(this.existingPassesHeaderAccessibility, mmdpCopy.existingPassesHeaderAccessibility) && Intrinsics.areEqual(this.everyoneAlreadyHasPassesTitle, mmdpCopy.everyoneAlreadyHasPassesTitle) && Intrinsics.areEqual(this.everyoneAlreadyHasPassesTitleAccessibility, mmdpCopy.everyoneAlreadyHasPassesTitleAccessibility) && Intrinsics.areEqual(this.everyoneAlreadyHasPassesMessage, mmdpCopy.everyoneAlreadyHasPassesMessage) && Intrinsics.areEqual(this.everyoneAlreadyHasPassesMessageAccessibility, mmdpCopy.everyoneAlreadyHasPassesMessageAccessibility) && Intrinsics.areEqual(this.maxPartySelectedGuestMessage, mmdpCopy.maxPartySelectedGuestMessage) && Intrinsics.areEqual(this.maxPartySelectedGuestMessageAccessibility, mmdpCopy.maxPartySelectedGuestMessageAccessibility) && Intrinsics.areEqual(this.saveToPhoneButtonAccessibility, mmdpCopy.saveToPhoneButtonAccessibility);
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
        public final String getEveryoneAlreadyHasPassesMessage() {
            return this.everyoneAlreadyHasPassesMessage;
        }

        @Nullable
        public final String getEveryoneAlreadyHasPassesMessageAccessibility() {
            return this.everyoneAlreadyHasPassesMessageAccessibility;
        }

        @Nullable
        public final String getEveryoneAlreadyHasPassesTitle() {
            return this.everyoneAlreadyHasPassesTitle;
        }

        @Nullable
        public final String getEveryoneAlreadyHasPassesTitleAccessibility() {
            return this.everyoneAlreadyHasPassesTitleAccessibility;
        }

        @Nullable
        public final String getExistingPassesHeader() {
            return this.existingPassesHeader;
        }

        @Nullable
        public final String getExistingPassesHeaderAccessibility() {
            return this.existingPassesHeaderAccessibility;
        }

        @Nullable
        public final String getHeader() {
            return this.header;
        }

        @Nullable
        public final String getHeaderAccessibility() {
            return this.headerAccessibility;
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
            String str3 = this.header;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.headerAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.disclaimer;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.disclaimerAccessibility;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.existingPassesHeader;
            int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.existingPassesHeaderAccessibility;
            int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.everyoneAlreadyHasPassesTitle;
            int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.everyoneAlreadyHasPassesTitleAccessibility;
            int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
            String str11 = this.everyoneAlreadyHasPassesMessage;
            int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
            String str12 = this.everyoneAlreadyHasPassesMessageAccessibility;
            int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
            String str13 = this.maxPartySelectedGuestMessage;
            int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
            String str14 = this.maxPartySelectedGuestMessageAccessibility;
            int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
            String str15 = this.saveToPhoneButtonAccessibility;
            return iHashCode14 + (str15 != null ? str15.hashCode() : 0);
        }

        @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
        @NotNull
        public MmdpDocumentValidation.ValidationResult isValid() {
            String str = this.header;
            if (str == null || str.length() == 0) {
                return new MmdpDocumentValidation.ValidationResult.Failed("header");
            }
            String str2 = this.disclaimer;
            if (str2 == null || str2.length() == 0) {
                return new MmdpDocumentValidation.ValidationResult.Failed("disclaimer");
            }
            String str3 = this.existingPassesHeader;
            if (str3 == null || str3.length() == 0) {
                return new MmdpDocumentValidation.ValidationResult.Failed("existingPassesHeader");
            }
            String str4 = this.everyoneAlreadyHasPassesTitle;
            if (str4 == null || str4.length() == 0) {
                return new MmdpDocumentValidation.ValidationResult.Failed("everyoneAlreadyHasPassesTitle");
            }
            String str5 = this.everyoneAlreadyHasPassesMessage;
            return (str5 == null || str5.length() == 0) ? new MmdpDocumentValidation.ValidationResult.Failed("everyoneAlreadyHasPassesMessage") : MmdpDocumentValidation.ValidationResult.Successful.INSTANCE;
        }

        @NotNull
        public String toString() {
            return "MmdpCopy(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", header=" + this.header + ", headerAccessibility=" + this.headerAccessibility + ", disclaimer=" + this.disclaimer + ", disclaimerAccessibility=" + this.disclaimerAccessibility + ", existingPassesHeader=" + this.existingPassesHeader + ", existingPassesHeaderAccessibility=" + this.existingPassesHeaderAccessibility + ", everyoneAlreadyHasPassesTitle=" + this.everyoneAlreadyHasPassesTitle + ", everyoneAlreadyHasPassesTitleAccessibility=" + this.everyoneAlreadyHasPassesTitleAccessibility + ", everyoneAlreadyHasPassesMessage=" + this.everyoneAlreadyHasPassesMessage + ", everyoneAlreadyHasPassesMessageAccessibility=" + this.everyoneAlreadyHasPassesMessageAccessibility + ", maxPartySelectedGuestMessage=" + this.maxPartySelectedGuestMessage + ", maxPartySelectedGuestMessageAccessibility=" + this.maxPartySelectedGuestMessageAccessibility + ", saveToPhoneButtonAccessibility=" + this.saveToPhoneButtonAccessibility + ")";
        }
    }

    public MmdpDocumentAddPassesScreen(@Nullable MmdpCopy mmdpCopy) {
        this.mmdpCopy = mmdpCopy;
    }

    public static /* synthetic */ MmdpDocumentAddPassesScreen copy$default(MmdpDocumentAddPassesScreen mmdpDocumentAddPassesScreen, MmdpCopy mmdpCopy, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpCopy = mmdpDocumentAddPassesScreen.mmdpCopy;
        }
        return mmdpDocumentAddPassesScreen.copy(mmdpCopy);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpCopy getMmdpCopy() {
        return this.mmdpCopy;
    }

    @NotNull
    public final MmdpDocumentAddPassesScreen copy(@Nullable MmdpCopy mmdpCopy) {
        return new MmdpDocumentAddPassesScreen(mmdpCopy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MmdpDocumentAddPassesScreen) && Intrinsics.areEqual(this.mmdpCopy, ((MmdpDocumentAddPassesScreen) other).mmdpCopy);
    }

    @Nullable
    public final MmdpCopy getMmdpCopy() {
        return this.mmdpCopy;
    }

    public int hashCode() {
        MmdpCopy mmdpCopy = this.mmdpCopy;
        if (mmdpCopy == null) {
            return 0;
        }
        return mmdpCopy.hashCode();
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
        return "MmdpDocumentAddPassesScreen(mmdpCopy=" + this.mmdpCopy + ")";
    }
}
