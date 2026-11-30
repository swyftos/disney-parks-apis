package yr;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.r, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u00011J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u0004R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u0004R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u0004R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\r\u001a\u0004\b\u001f\u0010\u0004R\u0019\u0010 \u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\r\u001a\u0004\b!\u0010\u0004R\u0019\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\r\u001a\u0004\b#\u0010\u0004R\u0019\u0010$\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\r\u001a\u0004\b%\u0010\u0004R\u0019\u0010&\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\r\u001a\u0004\b'\u0010\u0004R\u0019\u0010)\u001a\u0004\u0018\u00010(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R%\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020.\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u00103\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u00107\u001a\u0004\u0018\u00010.8\u0006¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b8\u00106R%\u0010:\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000209\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b;\u00102R\u0019\u0010=\u001a\u0004\u0018\u00010<8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@¨\u0006A"}, d2 = {"Lyr/r;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "loadingText", "Ljava/lang/String;", "k", "loadingTextAccessibility", "l", "bandPositionText", "d", "Lyr/f0;", "linkCtaType", "Lyr/f0;", "i", "()Lyr/f0;", "dateAddedPrefix", "e", "dateAddedPrefixAccessibility", "f", "selectedActivatedBandAccessibility", "o", "unselectedActivatedBandAccessibility", "q", "selectedDeactivatedBandAccessibility", "p", "unselectedDeactivatedBandAccessibility", "r", "bandAccessibility", "b", "idAccessibility", "h", "Lyr/r$a;", "noItems", "Lyr/r$a;", "m", "()Lyr/r$a;", StringUtils.EMPTY, "Lyr/f;", "activationState", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "bandInPossessionSection", "Lyr/f;", "c", "()Lyr/f;", "reportBandFoundSection", "n", "Lyr/d0$a;", "loaderMessageForAction", "j", "Lyr/g0;", "fetchingProductError", "Lyr/g0;", "g", "()Lyr/g0;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeRawMagicBandTabBarContent {

    @Nullable
    private final Map<String, HawkeyeManageScreenSectionRawContent> activationState;

    @Nullable
    private final String bandAccessibility;

    @Nullable
    private final HawkeyeManageScreenSectionRawContent bandInPossessionSection;

    @Nullable
    private final String bandPositionText;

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
    private final HawkeyeMagicBandNoItemsRawContent noItems;

    @Nullable
    private final HawkeyeManageScreenSectionRawContent reportBandFoundSection;

    @Nullable
    private final String selectedActivatedBandAccessibility;

    @Nullable
    private final String selectedDeactivatedBandAccessibility;

    @Nullable
    private final String unselectedActivatedBandAccessibility;

    @Nullable
    private final String unselectedDeactivatedBandAccessibility;

    /* JADX INFO: renamed from: yr.r$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0015"}, d2 = {"Lyr/r$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "assetId", "Ljava/lang/String;", "getAssetId", "noMagicBandLinkedAccessibility", "a", "text", "b", "textAccessibility", "c", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMagicBandNoItemsRawContent {

        @Nullable
        private final String assetId;

        @Nullable
        private final String noMagicBandLinkedAccessibility;

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getNoMagicBandLinkedAccessibility() {
            return this.noMagicBandLinkedAccessibility;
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
            if (!(other instanceof HawkeyeMagicBandNoItemsRawContent)) {
                return false;
            }
            HawkeyeMagicBandNoItemsRawContent hawkeyeMagicBandNoItemsRawContent = (HawkeyeMagicBandNoItemsRawContent) other;
            return Intrinsics.areEqual(this.assetId, hawkeyeMagicBandNoItemsRawContent.assetId) && Intrinsics.areEqual(this.noMagicBandLinkedAccessibility, hawkeyeMagicBandNoItemsRawContent.noMagicBandLinkedAccessibility) && Intrinsics.areEqual(this.text, hawkeyeMagicBandNoItemsRawContent.text) && Intrinsics.areEqual(this.textAccessibility, hawkeyeMagicBandNoItemsRawContent.textAccessibility);
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.noMagicBandLinkedAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.text;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.textAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeMagicBandNoItemsRawContent(assetId=" + this.assetId + ", noMagicBandLinkedAccessibility=" + this.noMagicBandLinkedAccessibility + ", text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    @Nullable
    public final Map<String, HawkeyeManageScreenSectionRawContent> a() {
        return this.activationState;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getBandAccessibility() {
        return this.bandAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyeManageScreenSectionRawContent getBandInPossessionSection() {
        return this.bandInPossessionSection;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getBandPositionText() {
        return this.bandPositionText;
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
        if (!(other instanceof HawkeyeRawMagicBandTabBarContent)) {
            return false;
        }
        HawkeyeRawMagicBandTabBarContent hawkeyeRawMagicBandTabBarContent = (HawkeyeRawMagicBandTabBarContent) other;
        return Intrinsics.areEqual(this.loadingText, hawkeyeRawMagicBandTabBarContent.loadingText) && Intrinsics.areEqual(this.loadingTextAccessibility, hawkeyeRawMagicBandTabBarContent.loadingTextAccessibility) && Intrinsics.areEqual(this.bandPositionText, hawkeyeRawMagicBandTabBarContent.bandPositionText) && Intrinsics.areEqual(this.linkCtaType, hawkeyeRawMagicBandTabBarContent.linkCtaType) && Intrinsics.areEqual(this.dateAddedPrefix, hawkeyeRawMagicBandTabBarContent.dateAddedPrefix) && Intrinsics.areEqual(this.dateAddedPrefixAccessibility, hawkeyeRawMagicBandTabBarContent.dateAddedPrefixAccessibility) && Intrinsics.areEqual(this.selectedActivatedBandAccessibility, hawkeyeRawMagicBandTabBarContent.selectedActivatedBandAccessibility) && Intrinsics.areEqual(this.unselectedActivatedBandAccessibility, hawkeyeRawMagicBandTabBarContent.unselectedActivatedBandAccessibility) && Intrinsics.areEqual(this.selectedDeactivatedBandAccessibility, hawkeyeRawMagicBandTabBarContent.selectedDeactivatedBandAccessibility) && Intrinsics.areEqual(this.unselectedDeactivatedBandAccessibility, hawkeyeRawMagicBandTabBarContent.unselectedDeactivatedBandAccessibility) && Intrinsics.areEqual(this.bandAccessibility, hawkeyeRawMagicBandTabBarContent.bandAccessibility) && Intrinsics.areEqual(this.idAccessibility, hawkeyeRawMagicBandTabBarContent.idAccessibility) && Intrinsics.areEqual(this.noItems, hawkeyeRawMagicBandTabBarContent.noItems) && Intrinsics.areEqual(this.activationState, hawkeyeRawMagicBandTabBarContent.activationState) && Intrinsics.areEqual(this.bandInPossessionSection, hawkeyeRawMagicBandTabBarContent.bandInPossessionSection) && Intrinsics.areEqual(this.reportBandFoundSection, hawkeyeRawMagicBandTabBarContent.reportBandFoundSection) && Intrinsics.areEqual(this.loaderMessageForAction, hawkeyeRawMagicBandTabBarContent.loaderMessageForAction) && Intrinsics.areEqual(this.fetchingProductError, hawkeyeRawMagicBandTabBarContent.fetchingProductError);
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
        String str3 = this.bandPositionText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LinkCtaTypeRawContent linkCtaTypeRawContent = this.linkCtaType;
        int iHashCode4 = (iHashCode3 + (linkCtaTypeRawContent == null ? 0 : linkCtaTypeRawContent.hashCode())) * 31;
        String str4 = this.dateAddedPrefix;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dateAddedPrefixAccessibility;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.selectedActivatedBandAccessibility;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.unselectedActivatedBandAccessibility;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.selectedDeactivatedBandAccessibility;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.unselectedDeactivatedBandAccessibility;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.bandAccessibility;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.idAccessibility;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        HawkeyeMagicBandNoItemsRawContent hawkeyeMagicBandNoItemsRawContent = this.noItems;
        int iHashCode13 = (iHashCode12 + (hawkeyeMagicBandNoItemsRawContent == null ? 0 : hawkeyeMagicBandNoItemsRawContent.hashCode())) * 31;
        Map<String, HawkeyeManageScreenSectionRawContent> map = this.activationState;
        int iHashCode14 = (iHashCode13 + (map == null ? 0 : map.hashCode())) * 31;
        HawkeyeManageScreenSectionRawContent hawkeyeManageScreenSectionRawContent = this.bandInPossessionSection;
        int iHashCode15 = (iHashCode14 + (hawkeyeManageScreenSectionRawContent == null ? 0 : hawkeyeManageScreenSectionRawContent.hashCode())) * 31;
        HawkeyeManageScreenSectionRawContent hawkeyeManageScreenSectionRawContent2 = this.reportBandFoundSection;
        int iHashCode16 = (iHashCode15 + (hawkeyeManageScreenSectionRawContent2 == null ? 0 : hawkeyeManageScreenSectionRawContent2.hashCode())) * 31;
        Map<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage> map2 = this.loaderMessageForAction;
        int iHashCode17 = (iHashCode16 + (map2 == null ? 0 : map2.hashCode())) * 31;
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
    public final HawkeyeMagicBandNoItemsRawContent getNoItems() {
        return this.noItems;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final HawkeyeManageScreenSectionRawContent getReportBandFoundSection() {
        return this.reportBandFoundSection;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getSelectedActivatedBandAccessibility() {
        return this.selectedActivatedBandAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getSelectedDeactivatedBandAccessibility() {
        return this.selectedDeactivatedBandAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: q, reason: from getter */
    public final String getUnselectedActivatedBandAccessibility() {
        return this.unselectedActivatedBandAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: r, reason: from getter */
    public final String getUnselectedDeactivatedBandAccessibility() {
        return this.unselectedDeactivatedBandAccessibility;
    }

    @NotNull
    public String toString() {
        return "HawkeyeRawMagicBandTabBarContent(loadingText=" + this.loadingText + ", loadingTextAccessibility=" + this.loadingTextAccessibility + ", bandPositionText=" + this.bandPositionText + ", linkCtaType=" + this.linkCtaType + ", dateAddedPrefix=" + this.dateAddedPrefix + ", dateAddedPrefixAccessibility=" + this.dateAddedPrefixAccessibility + ", selectedActivatedBandAccessibility=" + this.selectedActivatedBandAccessibility + ", unselectedActivatedBandAccessibility=" + this.unselectedActivatedBandAccessibility + ", selectedDeactivatedBandAccessibility=" + this.selectedDeactivatedBandAccessibility + ", unselectedDeactivatedBandAccessibility=" + this.unselectedDeactivatedBandAccessibility + ", bandAccessibility=" + this.bandAccessibility + ", idAccessibility=" + this.idAccessibility + ", noItems=" + this.noItems + ", activationState=" + this.activationState + ", bandInPossessionSection=" + this.bandInPossessionSection + ", reportBandFoundSection=" + this.reportBandFoundSection + ", loaderMessageForAction=" + this.loaderMessageForAction + ", fetchingProductError=" + this.fetchingProductError + ")";
    }
}
