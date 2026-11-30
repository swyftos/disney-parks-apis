package com.disney.wdpro.mmdp.data.dynamic_data.cms;

import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation;
import com.google.gson.annotations.SerializedName;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentLandingScreen;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "mmdpCopy", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentLandingScreen$MmdpCopy;", "<init>", "(Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentLandingScreen$MmdpCopy;)V", "getMmdpCopy", "()Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentLandingScreen$MmdpCopy;", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "", "MmdpCopy", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpDocumentLandingScreen implements MmdpDocumentValidation {

    @SerializedName(MmdpCMSDynamicDataKt.COPY_FIELD_NAME)
    @Nullable
    private final MmdpCopy mmdpCopy;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u001f\u001a\u00020 H\u0016J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0093\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013¨\u00064"}, d2 = {"Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentLandingScreen$MmdpCopy;", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation;", "title", "", "titleAccessibility", "subtitle", "subtitleAccessibility", "listItems", "", "Lcom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentListItem;", "disclaimer", "disclaimerAccessibility", "ctaButton", "ctaButtonAccessibility", "noNfcDialogMessage", "noNfcDialogCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getSubtitle", "getSubtitleAccessibility", "getListItems", "()Ljava/util/List;", "getDisclaimer", "getDisclaimerAccessibility", "getCtaButton", "getCtaButtonAccessibility", "getNoNfcDialogMessage", "getNoNfcDialogCta", "isValid", "Lcom/disney/wdpro/mmdp/data/common/couchbase/MmdpDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "equals", "", "other", "", "hashCode", "", "toString", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMmdpCMSDynamicData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpCMSDynamicData.kt\ncom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentLandingScreen$MmdpCopy\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,492:1\n1761#2,3:493\n*S KotlinDebug\n*F\n+ 1 MmdpCMSDynamicData.kt\ncom/disney/wdpro/mmdp/data/dynamic_data/cms/MmdpDocumentLandingScreen$MmdpCopy\n*L\n230#1:493,3\n*E\n"})
    public static final /* data */ class MmdpCopy implements MmdpDocumentValidation {

        @Nullable
        private final String ctaButton;

        @Nullable
        private final String ctaButtonAccessibility;

        @Nullable
        private final String disclaimer;

        @Nullable
        private final String disclaimerAccessibility;

        @Nullable
        private final List<MmdpDocumentListItem> listItems;

        @Nullable
        private final String noNfcDialogCta;

        @Nullable
        private final String noNfcDialogMessage;

        @Nullable
        private final String subtitle;

        @Nullable
        private final String subtitleAccessibility;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public MmdpCopy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<MmdpDocumentListItem> list, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10) {
            this.title = str;
            this.titleAccessibility = str2;
            this.subtitle = str3;
            this.subtitleAccessibility = str4;
            this.listItems = list;
            this.disclaimer = str5;
            this.disclaimerAccessibility = str6;
            this.ctaButton = str7;
            this.ctaButtonAccessibility = str8;
            this.noNfcDialogMessage = str9;
            this.noNfcDialogCta = str10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MmdpCopy copy$default(MmdpCopy mmdpCopy, String str, String str2, String str3, String str4, List list, String str5, String str6, String str7, String str8, String str9, String str10, int i, Object obj) {
            if ((i & 1) != 0) {
                str = mmdpCopy.title;
            }
            if ((i & 2) != 0) {
                str2 = mmdpCopy.titleAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = mmdpCopy.subtitle;
            }
            if ((i & 8) != 0) {
                str4 = mmdpCopy.subtitleAccessibility;
            }
            if ((i & 16) != 0) {
                list = mmdpCopy.listItems;
            }
            if ((i & 32) != 0) {
                str5 = mmdpCopy.disclaimer;
            }
            if ((i & 64) != 0) {
                str6 = mmdpCopy.disclaimerAccessibility;
            }
            if ((i & 128) != 0) {
                str7 = mmdpCopy.ctaButton;
            }
            if ((i & 256) != 0) {
                str8 = mmdpCopy.ctaButtonAccessibility;
            }
            if ((i & 512) != 0) {
                str9 = mmdpCopy.noNfcDialogMessage;
            }
            if ((i & 1024) != 0) {
                str10 = mmdpCopy.noNfcDialogCta;
            }
            String str11 = str9;
            String str12 = str10;
            String str13 = str7;
            String str14 = str8;
            String str15 = str5;
            String str16 = str6;
            List list2 = list;
            String str17 = str3;
            return mmdpCopy.copy(str, str2, str17, str4, list2, str15, str16, str13, str14, str11, str12);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component10, reason: from getter */
        public final String getNoNfcDialogMessage() {
            return this.noNfcDialogMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final String getNoNfcDialogCta() {
            return this.noNfcDialogCta;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSubtitleAccessibility() {
            return this.subtitleAccessibility;
        }

        @Nullable
        public final List<MmdpDocumentListItem> component5() {
            return this.listItems;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final String getDisclaimer() {
            return this.disclaimer;
        }

        @Nullable
        /* JADX INFO: renamed from: component7, reason: from getter */
        public final String getDisclaimerAccessibility() {
            return this.disclaimerAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component8, reason: from getter */
        public final String getCtaButton() {
            return this.ctaButton;
        }

        @Nullable
        /* JADX INFO: renamed from: component9, reason: from getter */
        public final String getCtaButtonAccessibility() {
            return this.ctaButtonAccessibility;
        }

        @NotNull
        public final MmdpCopy copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String subtitle, @Nullable String subtitleAccessibility, @Nullable List<MmdpDocumentListItem> listItems, @Nullable String disclaimer, @Nullable String disclaimerAccessibility, @Nullable String ctaButton, @Nullable String ctaButtonAccessibility, @Nullable String noNfcDialogMessage, @Nullable String noNfcDialogCta) {
            return new MmdpCopy(title, titleAccessibility, subtitle, subtitleAccessibility, listItems, disclaimer, disclaimerAccessibility, ctaButton, ctaButtonAccessibility, noNfcDialogMessage, noNfcDialogCta);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MmdpCopy)) {
                return false;
            }
            MmdpCopy mmdpCopy = (MmdpCopy) other;
            return Intrinsics.areEqual(this.title, mmdpCopy.title) && Intrinsics.areEqual(this.titleAccessibility, mmdpCopy.titleAccessibility) && Intrinsics.areEqual(this.subtitle, mmdpCopy.subtitle) && Intrinsics.areEqual(this.subtitleAccessibility, mmdpCopy.subtitleAccessibility) && Intrinsics.areEqual(this.listItems, mmdpCopy.listItems) && Intrinsics.areEqual(this.disclaimer, mmdpCopy.disclaimer) && Intrinsics.areEqual(this.disclaimerAccessibility, mmdpCopy.disclaimerAccessibility) && Intrinsics.areEqual(this.ctaButton, mmdpCopy.ctaButton) && Intrinsics.areEqual(this.ctaButtonAccessibility, mmdpCopy.ctaButtonAccessibility) && Intrinsics.areEqual(this.noNfcDialogMessage, mmdpCopy.noNfcDialogMessage) && Intrinsics.areEqual(this.noNfcDialogCta, mmdpCopy.noNfcDialogCta);
        }

        @Nullable
        public final String getCtaButton() {
            return this.ctaButton;
        }

        @Nullable
        public final String getCtaButtonAccessibility() {
            return this.ctaButtonAccessibility;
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
        public final List<MmdpDocumentListItem> getListItems() {
            return this.listItems;
        }

        @Nullable
        public final String getNoNfcDialogCta() {
            return this.noNfcDialogCta;
        }

        @Nullable
        public final String getNoNfcDialogMessage() {
            return this.noNfcDialogMessage;
        }

        @Nullable
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        public final String getSubtitleAccessibility() {
            return this.subtitleAccessibility;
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
            String str3 = this.subtitle;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.subtitleAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            List<MmdpDocumentListItem> list = this.listItems;
            int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
            String str5 = this.disclaimer;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.disclaimerAccessibility;
            int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.ctaButton;
            int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
            String str8 = this.ctaButtonAccessibility;
            int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
            String str9 = this.noNfcDialogMessage;
            int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
            String str10 = this.noNfcDialogCta;
            return iHashCode10 + (str10 != null ? str10.hashCode() : 0);
        }

        @Override // com.disney.wdpro.mmdp.data.common.couchbase.MmdpDocumentValidation
        @NotNull
        public MmdpDocumentValidation.ValidationResult isValid() {
            List<MmdpDocumentListItem> list = this.listItems;
            if (list == null || list.isEmpty()) {
                return new MmdpDocumentValidation.ValidationResult.Failed("listItems");
            }
            List<MmdpDocumentListItem> list2 = this.listItems;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    if (((MmdpDocumentListItem) it.next()).isValid() instanceof MmdpDocumentValidation.ValidationResult.Failed) {
                        return new MmdpDocumentValidation.ValidationResult.Failed("listItems");
                    }
                }
            }
            String str = this.title;
            if (str == null || str.length() == 0) {
                return new MmdpDocumentValidation.ValidationResult.Failed("title");
            }
            String str2 = this.disclaimer;
            if (str2 == null || str2.length() == 0) {
                return new MmdpDocumentValidation.ValidationResult.Failed("disclaimer");
            }
            String str3 = this.ctaButton;
            return (str3 == null || str3.length() == 0) ? new MmdpDocumentValidation.ValidationResult.Failed("ctaButton") : MmdpDocumentValidation.ValidationResult.Successful.INSTANCE;
        }

        @NotNull
        public String toString() {
            return "MmdpCopy(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", subtitle=" + this.subtitle + ", subtitleAccessibility=" + this.subtitleAccessibility + ", listItems=" + this.listItems + ", disclaimer=" + this.disclaimer + ", disclaimerAccessibility=" + this.disclaimerAccessibility + ", ctaButton=" + this.ctaButton + ", ctaButtonAccessibility=" + this.ctaButtonAccessibility + ", noNfcDialogMessage=" + this.noNfcDialogMessage + ", noNfcDialogCta=" + this.noNfcDialogCta + ")";
        }
    }

    public MmdpDocumentLandingScreen(@Nullable MmdpCopy mmdpCopy) {
        this.mmdpCopy = mmdpCopy;
    }

    public static /* synthetic */ MmdpDocumentLandingScreen copy$default(MmdpDocumentLandingScreen mmdpDocumentLandingScreen, MmdpCopy mmdpCopy, int i, Object obj) {
        if ((i & 1) != 0) {
            mmdpCopy = mmdpDocumentLandingScreen.mmdpCopy;
        }
        return mmdpDocumentLandingScreen.copy(mmdpCopy);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MmdpCopy getMmdpCopy() {
        return this.mmdpCopy;
    }

    @NotNull
    public final MmdpDocumentLandingScreen copy(@Nullable MmdpCopy mmdpCopy) {
        return new MmdpDocumentLandingScreen(mmdpCopy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof MmdpDocumentLandingScreen) && Intrinsics.areEqual(this.mmdpCopy, ((MmdpDocumentLandingScreen) other).mmdpCopy);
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
        return "MmdpDocumentLandingScreen(mmdpCopy=" + this.mmdpCopy + ")";
    }
}
