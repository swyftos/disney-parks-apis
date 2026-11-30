package yr;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.g, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001%J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u0004R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u0004R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R%\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\"\u0018\u00010!8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010'\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010+\u001a\u0004\u0018\u00010\"8\u0006¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R%\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020-\u0018\u00010!8\u0006¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u0010&R\u0019\u00100\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010\r\u001a\u0004\b1\u0010\u0004R\u0019\u00102\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010\r\u001a\u0004\b3\u0010\u0004R\u0019\u00104\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u0010\r\u001a\u0004\b5\u0010\u0004R\u0019\u00106\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b6\u0010\r\u001a\u0004\b7\u0010\u0004R\u0019\u00108\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b8\u0010\r\u001a\u0004\b9\u0010\u0004R\u0019\u0010:\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u0010\r\u001a\u0004\b;\u0010\u0004R\u0019\u0010=\u001a\u0004\u0018\u00010<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lyr/g;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "loadingText", "Ljava/lang/String;", "k", "loadingTextAccessibility", "l", "cardPositionText", "d", "Lyr/f0;", "linkCtaType", "Lyr/f0;", "i", "()Lyr/f0;", "dateAddedPrefix", "e", "dateAddedPrefixAccessibility", "f", "Lyr/g$a;", "noItems", "Lyr/g$a;", "m", "()Lyr/g$a;", StringUtils.EMPTY, "Lyr/f;", "activationState", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "cardInPossessionSection", "Lyr/f;", "b", "()Lyr/f;", "reportCardFoundSection", "n", "Lyr/d0$a;", "loaderMessageForAction", "j", "selectedActivatedCardAccessibility", "o", "selectedDeactivatedCardAccessibility", "p", "unselectedActivatedCardAccessibility", "q", "unselectedDeactivatedCardAccessibility", "r", "idAccessibility", "h", "cardNameAccessibility", "c", "Lyr/g0;", "fetchingProductError", "Lyr/g0;", "g", "()Lyr/g0;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeRawAdmissionTabBarContent {

    @Nullable
    private final Map<String, HawkeyeManageScreenSectionRawContent> activationState;

    @Nullable
    private final HawkeyeManageScreenSectionRawContent cardInPossessionSection;

    @Nullable
    private final String cardNameAccessibility;

    @Nullable
    private final String cardPositionText;

    @Nullable
    private final String dateAddedPrefix;

    @Nullable
    private final String dateAddedPrefixAccessibility;

    @Nullable
    private final RawProductFetchError fetchingProductError;

    @Nullable
    private final String idAccessibility;

    @Nullable
    private final LinkCtaTypeRawContent linkCtaType;

    @Nullable
    private final Map<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage> loaderMessageForAction;

    @Nullable
    private final String loadingText;

    @Nullable
    private final String loadingTextAccessibility;

    @Nullable
    private final HawkeyeCardNoItemsRawContent noItems;

    @Nullable
    private final HawkeyeManageScreenSectionRawContent reportCardFoundSection;

    @Nullable
    private final String selectedActivatedCardAccessibility;

    @Nullable
    private final String selectedDeactivatedCardAccessibility;

    @Nullable
    private final String unselectedActivatedCardAccessibility;

    @Nullable
    private final String unselectedDeactivatedCardAccessibility;

    /* JADX INFO: renamed from: yr.g$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lyr/g$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "assetId", "Ljava/lang/String;", "getAssetId", "noAdmissionCardLinkedAccessibility", "a", "text", "b", "textAccessibility", "c", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeCardNoItemsRawContent {

        @Nullable
        private final String assetId;

        @Nullable
        private final String noAdmissionCardLinkedAccessibility;

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getNoAdmissionCardLinkedAccessibility() {
            return this.noAdmissionCardLinkedAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeCardNoItemsRawContent)) {
                return false;
            }
            HawkeyeCardNoItemsRawContent hawkeyeCardNoItemsRawContent = (HawkeyeCardNoItemsRawContent) other;
            return Intrinsics.areEqual(this.assetId, hawkeyeCardNoItemsRawContent.assetId) && Intrinsics.areEqual(this.noAdmissionCardLinkedAccessibility, hawkeyeCardNoItemsRawContent.noAdmissionCardLinkedAccessibility) && Intrinsics.areEqual(this.text, hawkeyeCardNoItemsRawContent.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeCardNoItemsRawContent.textAccessibility);
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.noAdmissionCardLinkedAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.text;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.textAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeCardNoItemsRawContent(assetId=" + this.assetId + ", noAdmissionCardLinkedAccessibility=" + this.noAdmissionCardLinkedAccessibility + ", text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    @Nullable
    public final Map<String, HawkeyeManageScreenSectionRawContent> a() {
        return this.activationState;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final HawkeyeManageScreenSectionRawContent getCardInPossessionSection() {
        return this.cardInPossessionSection;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getCardNameAccessibility() {
        return this.cardNameAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getCardPositionText() {
        return this.cardPositionText;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getDateAddedPrefix() {
        return this.dateAddedPrefix;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeRawAdmissionTabBarContent)) {
            return false;
        }
        HawkeyeRawAdmissionTabBarContent hawkeyeRawAdmissionTabBarContent = (HawkeyeRawAdmissionTabBarContent) other;
        return Intrinsics.areEqual(this.loadingText, hawkeyeRawAdmissionTabBarContent.loadingText) && Intrinsics.areEqual(this.loadingTextAccessibility, hawkeyeRawAdmissionTabBarContent.loadingTextAccessibility) && Intrinsics.areEqual(this.cardPositionText, hawkeyeRawAdmissionTabBarContent.cardPositionText) && Intrinsics.areEqual(this.linkCtaType, hawkeyeRawAdmissionTabBarContent.linkCtaType) && Intrinsics.areEqual(this.dateAddedPrefix, hawkeyeRawAdmissionTabBarContent.dateAddedPrefix) && Intrinsics.areEqual(this.dateAddedPrefixAccessibility, hawkeyeRawAdmissionTabBarContent.dateAddedPrefixAccessibility) && Intrinsics.areEqual(this.noItems, hawkeyeRawAdmissionTabBarContent.noItems) && Intrinsics.areEqual(this.activationState, hawkeyeRawAdmissionTabBarContent.activationState) && Intrinsics.areEqual(this.cardInPossessionSection, hawkeyeRawAdmissionTabBarContent.cardInPossessionSection) && Intrinsics.areEqual(this.reportCardFoundSection, hawkeyeRawAdmissionTabBarContent.reportCardFoundSection) && Intrinsics.areEqual(this.loaderMessageForAction, hawkeyeRawAdmissionTabBarContent.loaderMessageForAction) && Intrinsics.areEqual(this.selectedActivatedCardAccessibility, hawkeyeRawAdmissionTabBarContent.selectedActivatedCardAccessibility) && Intrinsics.areEqual(this.selectedDeactivatedCardAccessibility, hawkeyeRawAdmissionTabBarContent.selectedDeactivatedCardAccessibility) && Intrinsics.areEqual(this.unselectedActivatedCardAccessibility, hawkeyeRawAdmissionTabBarContent.unselectedActivatedCardAccessibility) && Intrinsics.areEqual(this.unselectedDeactivatedCardAccessibility, hawkeyeRawAdmissionTabBarContent.unselectedDeactivatedCardAccessibility) && Intrinsics.areEqual(this.idAccessibility, hawkeyeRawAdmissionTabBarContent.idAccessibility) && Intrinsics.areEqual(this.cardNameAccessibility, hawkeyeRawAdmissionTabBarContent.cardNameAccessibility) && Intrinsics.areEqual(this.fetchingProductError, hawkeyeRawAdmissionTabBarContent.fetchingProductError);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getDateAddedPrefixAccessibility() {
        return this.dateAddedPrefixAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final RawProductFetchError getFetchingProductError() {
        return this.fetchingProductError;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getIdAccessibility() {
        return this.idAccessibility;
    }

    public int hashCode() {
        String str = this.loadingText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.loadingTextAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.cardPositionText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LinkCtaTypeRawContent linkCtaTypeRawContent = this.linkCtaType;
        int iHashCode4 = (iHashCode3 + (linkCtaTypeRawContent == null ? 0 : linkCtaTypeRawContent.hashCode())) * 31;
        String str4 = this.dateAddedPrefix;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dateAddedPrefixAccessibility;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        HawkeyeCardNoItemsRawContent hawkeyeCardNoItemsRawContent = this.noItems;
        int iHashCode7 = (iHashCode6 + (hawkeyeCardNoItemsRawContent == null ? 0 : hawkeyeCardNoItemsRawContent.hashCode())) * 31;
        Map<String, HawkeyeManageScreenSectionRawContent> map = this.activationState;
        int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        HawkeyeManageScreenSectionRawContent hawkeyeManageScreenSectionRawContent = this.cardInPossessionSection;
        int iHashCode9 = (iHashCode8 + (hawkeyeManageScreenSectionRawContent == null ? 0 : hawkeyeManageScreenSectionRawContent.hashCode())) * 31;
        HawkeyeManageScreenSectionRawContent hawkeyeManageScreenSectionRawContent2 = this.reportCardFoundSection;
        int iHashCode10 = (iHashCode9 + (hawkeyeManageScreenSectionRawContent2 == null ? 0 : hawkeyeManageScreenSectionRawContent2.hashCode())) * 31;
        Map<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage> map2 = this.loaderMessageForAction;
        int iHashCode11 = (iHashCode10 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str6 = this.selectedActivatedCardAccessibility;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.selectedDeactivatedCardAccessibility;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.unselectedActivatedCardAccessibility;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.unselectedDeactivatedCardAccessibility;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.idAccessibility;
        int iHashCode16 = (iHashCode15 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.cardNameAccessibility;
        int iHashCode17 = (iHashCode16 + (str11 == null ? 0 : str11.hashCode())) * 31;
        RawProductFetchError rawProductFetchError = this.fetchingProductError;
        return iHashCode17 + (rawProductFetchError != null ? rawProductFetchError.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final LinkCtaTypeRawContent getLinkCtaType() {
        return this.linkCtaType;
    }

    @Nullable
    public final Map<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage> j() {
        return this.loaderMessageForAction;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getLoadingText() {
        return this.loadingText;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getLoadingTextAccessibility() {
        return this.loadingTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final HawkeyeCardNoItemsRawContent getNoItems() {
        return this.noItems;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final HawkeyeManageScreenSectionRawContent getReportCardFoundSection() {
        return this.reportCardFoundSection;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getSelectedActivatedCardAccessibility() {
        return this.selectedActivatedCardAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getSelectedDeactivatedCardAccessibility() {
        return this.selectedDeactivatedCardAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getUnselectedActivatedCardAccessibility() {
        return this.unselectedActivatedCardAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getUnselectedDeactivatedCardAccessibility() {
        return this.unselectedDeactivatedCardAccessibility;
    }

    @NotNull
    public String toString() {
        return "HawkeyeRawAdmissionTabBarContent(loadingText=" + this.loadingText + ", loadingTextAccessibility=" + this.loadingTextAccessibility + ", cardPositionText=" + this.cardPositionText + ", linkCtaType=" + this.linkCtaType + ", dateAddedPrefix=" + this.dateAddedPrefix + ", dateAddedPrefixAccessibility=" + this.dateAddedPrefixAccessibility + ", noItems=" + this.noItems + ", activationState=" + this.activationState + ", cardInPossessionSection=" + this.cardInPossessionSection + ", reportCardFoundSection=" + this.reportCardFoundSection + ", loaderMessageForAction=" + this.loaderMessageForAction + ", selectedActivatedCardAccessibility=" + this.selectedActivatedCardAccessibility + ", selectedDeactivatedCardAccessibility=" + this.selectedDeactivatedCardAccessibility + ", unselectedActivatedCardAccessibility=" + this.unselectedActivatedCardAccessibility + ", unselectedDeactivatedCardAccessibility=" + this.unselectedDeactivatedCardAccessibility + ", idAccessibility=" + this.idAccessibility + ", cardNameAccessibility=" + this.cardNameAccessibility + ", fetchingProductError=" + this.fetchingProductError + ")";
    }
}
