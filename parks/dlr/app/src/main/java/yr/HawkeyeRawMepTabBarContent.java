package yr;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.u, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001f\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004R\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001c\u0010\u0004R\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\r\u001a\u0004\b\u001e\u0010\u0004R\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u0004R\u0019\u0010!\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b\"\u0010\u0004R\u0019\u0010#\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\r\u001a\u0004\b$\u0010\u0004R\u0019\u0010%\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\r\u001a\u0004\b&\u0010\u0004R\u0019\u0010'\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\r\u001a\u0004\b(\u0010\u0004R%\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020*\u0018\u00010)8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010/\u001a\u0004\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u00103\u001a\u0004\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b3\u00100\u001a\u0004\b4\u00102R%\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u000205\u0018\u00010)8\u0006¢\u0006\f\n\u0004\b6\u0010,\u001a\u0004\b7\u0010.R\u0019\u00109\u001a\u0004\u0018\u0001088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<¨\u0006="}, d2 = {"Lyr/u;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "loadingText", "Ljava/lang/String;", "g", "loadingTextAccessibility", "h", "passPositionText", "l", "dateAddedPrefix", "b", "nameAccessibility", "i", "dateAddedPrefixAccessibility", "c", "deactivatingPass", "getDeactivatingPass", "deactivatingPassAccessibility", "getDeactivatingPassAccessibility", "selectedActivatedPassAccessibility", "m", "unselectedActivatedPassAccessibility", "o", "selectedDeactivatedPassAccessibility", "n", "unselectedDeactivatedPassAccessibility", "p", "bandAccessibility", "getBandAccessibility", "idAccessibility", "e", StringUtils.EMPTY, "Lyr/f;", "activationState", "Ljava/util/Map;", "a", "()Ljava/util/Map;", "passInPossessionSection", "Lyr/f;", "j", "()Lyr/f;", "passLost", "k", "Lyr/d0$a;", "loaderMessageForAction", "f", "Lyr/g0;", "fetchingProductError", "Lyr/g0;", "d", "()Lyr/g0;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeRawMepTabBarContent {

    @Nullable
    private final Map<String, HawkeyeManageScreenSectionRawContent> activationState;

    @Nullable
    private final String bandAccessibility;

    @Nullable
    private final String dateAddedPrefix;

    @Nullable
    private final String dateAddedPrefixAccessibility;

    @Nullable
    private final String deactivatingPass;

    @Nullable
    private final String deactivatingPassAccessibility;

    @Nullable
    private final RawProductFetchError fetchingProductError;

    @Nullable
    private final String idAccessibility;

    @Nullable
    private final Map<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage> loaderMessageForAction;

    @Nullable
    private final String loadingText;

    @Nullable
    private final String loadingTextAccessibility;

    @Nullable
    private final String nameAccessibility;

    @Nullable
    private final HawkeyeManageScreenSectionRawContent passInPossessionSection;

    @Nullable
    private final HawkeyeManageScreenSectionRawContent passLost;

    @Nullable
    private final String passPositionText;

    @Nullable
    private final String selectedActivatedPassAccessibility;

    @Nullable
    private final String selectedDeactivatedPassAccessibility;

    @Nullable
    private final String unselectedActivatedPassAccessibility;

    @Nullable
    private final String unselectedDeactivatedPassAccessibility;

    @Nullable
    public final Map<String, HawkeyeManageScreenSectionRawContent> a() {
        return this.activationState;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDateAddedPrefix() {
        return this.dateAddedPrefix;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDateAddedPrefixAccessibility() {
        return this.dateAddedPrefixAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final RawProductFetchError getFetchingProductError() {
        return this.fetchingProductError;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getIdAccessibility() {
        return this.idAccessibility;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeRawMepTabBarContent)) {
            return false;
        }
        HawkeyeRawMepTabBarContent hawkeyeRawMepTabBarContent = (HawkeyeRawMepTabBarContent) other;
        return Intrinsics.areEqual(this.loadingText, hawkeyeRawMepTabBarContent.loadingText) && Intrinsics.areEqual(this.loadingTextAccessibility, hawkeyeRawMepTabBarContent.loadingTextAccessibility) && Intrinsics.areEqual(this.passPositionText, hawkeyeRawMepTabBarContent.passPositionText) && Intrinsics.areEqual(this.dateAddedPrefix, hawkeyeRawMepTabBarContent.dateAddedPrefix) && Intrinsics.areEqual(this.nameAccessibility, hawkeyeRawMepTabBarContent.nameAccessibility) && Intrinsics.areEqual(this.dateAddedPrefixAccessibility, hawkeyeRawMepTabBarContent.dateAddedPrefixAccessibility) && Intrinsics.areEqual(this.deactivatingPass, hawkeyeRawMepTabBarContent.deactivatingPass) && Intrinsics.areEqual(this.deactivatingPassAccessibility, hawkeyeRawMepTabBarContent.deactivatingPassAccessibility) && Intrinsics.areEqual(this.selectedActivatedPassAccessibility, hawkeyeRawMepTabBarContent.selectedActivatedPassAccessibility) && Intrinsics.areEqual(this.unselectedActivatedPassAccessibility, hawkeyeRawMepTabBarContent.unselectedActivatedPassAccessibility) && Intrinsics.areEqual(this.selectedDeactivatedPassAccessibility, hawkeyeRawMepTabBarContent.selectedDeactivatedPassAccessibility) && Intrinsics.areEqual(this.unselectedDeactivatedPassAccessibility, hawkeyeRawMepTabBarContent.unselectedDeactivatedPassAccessibility) && Intrinsics.areEqual(this.bandAccessibility, hawkeyeRawMepTabBarContent.bandAccessibility) && Intrinsics.areEqual(this.idAccessibility, hawkeyeRawMepTabBarContent.idAccessibility) && Intrinsics.areEqual(this.activationState, hawkeyeRawMepTabBarContent.activationState) && Intrinsics.areEqual(this.passInPossessionSection, hawkeyeRawMepTabBarContent.passInPossessionSection) && Intrinsics.areEqual(this.passLost, hawkeyeRawMepTabBarContent.passLost) && Intrinsics.areEqual(this.loaderMessageForAction, hawkeyeRawMepTabBarContent.loaderMessageForAction) && Intrinsics.areEqual(this.fetchingProductError, hawkeyeRawMepTabBarContent.fetchingProductError);
    }

    @Nullable
    public final Map<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage> f() {
        return this.loaderMessageForAction;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getLoadingText() {
        return this.loadingText;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getLoadingTextAccessibility() {
        return this.loadingTextAccessibility;
    }

    public int hashCode() {
        String str = this.loadingText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.loadingTextAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.passPositionText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dateAddedPrefix;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.nameAccessibility;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.dateAddedPrefixAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.deactivatingPass;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.deactivatingPassAccessibility;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.selectedActivatedPassAccessibility;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.unselectedActivatedPassAccessibility;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.selectedDeactivatedPassAccessibility;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.unselectedDeactivatedPassAccessibility;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.bandAccessibility;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.idAccessibility;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Map<String, HawkeyeManageScreenSectionRawContent> map = this.activationState;
        int iHashCode15 = (iHashCode14 + (map == null ? 0 : map.hashCode())) * 31;
        HawkeyeManageScreenSectionRawContent hawkeyeManageScreenSectionRawContent = this.passInPossessionSection;
        int iHashCode16 = (iHashCode15 + (hawkeyeManageScreenSectionRawContent == null ? 0 : hawkeyeManageScreenSectionRawContent.hashCode())) * 31;
        HawkeyeManageScreenSectionRawContent hawkeyeManageScreenSectionRawContent2 = this.passLost;
        int iHashCode17 = (iHashCode16 + (hawkeyeManageScreenSectionRawContent2 == null ? 0 : hawkeyeManageScreenSectionRawContent2.hashCode())) * 31;
        Map<String, HawkeyeTabBarProductTypesContent.HawkeyeLoaderActionMessage> map2 = this.loaderMessageForAction;
        int iHashCode18 = (iHashCode17 + (map2 == null ? 0 : map2.hashCode())) * 31;
        RawProductFetchError rawProductFetchError = this.fetchingProductError;
        return iHashCode18 + (rawProductFetchError != null ? rawProductFetchError.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getNameAccessibility() {
        return this.nameAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final HawkeyeManageScreenSectionRawContent getPassInPossessionSection() {
        return this.passInPossessionSection;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final HawkeyeManageScreenSectionRawContent getPassLost() {
        return this.passLost;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getPassPositionText() {
        return this.passPositionText;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final String getSelectedActivatedPassAccessibility() {
        return this.selectedActivatedPassAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getSelectedDeactivatedPassAccessibility() {
        return this.selectedDeactivatedPassAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getUnselectedActivatedPassAccessibility() {
        return this.unselectedActivatedPassAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getUnselectedDeactivatedPassAccessibility() {
        return this.unselectedDeactivatedPassAccessibility;
    }

    @NotNull
    public String toString() {
        return "HawkeyeRawMepTabBarContent(loadingText=" + this.loadingText + ", loadingTextAccessibility=" + this.loadingTextAccessibility + ", passPositionText=" + this.passPositionText + ", dateAddedPrefix=" + this.dateAddedPrefix + ", nameAccessibility=" + this.nameAccessibility + ", dateAddedPrefixAccessibility=" + this.dateAddedPrefixAccessibility + ", deactivatingPass=" + this.deactivatingPass + ", deactivatingPassAccessibility=" + this.deactivatingPassAccessibility + ", selectedActivatedPassAccessibility=" + this.selectedActivatedPassAccessibility + ", unselectedActivatedPassAccessibility=" + this.unselectedActivatedPassAccessibility + ", selectedDeactivatedPassAccessibility=" + this.selectedDeactivatedPassAccessibility + ", unselectedDeactivatedPassAccessibility=" + this.unselectedDeactivatedPassAccessibility + ", bandAccessibility=" + this.bandAccessibility + ", idAccessibility=" + this.idAccessibility + ", activationState=" + this.activationState + ", passInPossessionSection=" + this.passInPossessionSection + ", passLost=" + this.passLost + ", loaderMessageForAction=" + this.loaderMessageForAction + ", fetchingProductError=" + this.fetchingProductError + ")";
    }
}
