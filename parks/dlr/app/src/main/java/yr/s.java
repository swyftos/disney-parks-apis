package yr;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u000f\bJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u0007\u001a\u0004\b\u000b\u0010\tR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\tR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\tR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\tR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0007\u001a\u0004\b\u001a\u0010\tR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0007\u001a\u0004\b\u001c\u0010\tR%\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lyr/s;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "isValid", "()Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", StringUtils.EMPTY, "screenTitle", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "screenTitleAccessibility", "c", "Lyr/s$a;", "linkCtaType", "Lyr/s$a;", "a", "()Lyr/s$a;", "selectedGuestAccessibility", "d", "unselectedGuestAccessibility", "g", "selectedTabAccessibility", "e", "unselectedTabAccessibility", "h", "loadingText", "getLoadingText", "loadingTextAccessibility", "getLoadingTextAccessibility", StringUtils.EMPTY, "Lyr/s$b;", "tabBarTypes", "Ljava/util/Map;", "f", "()Ljava/util/Map;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class s implements MagicAccessDocumentValidation {

    @Nullable
    private final HawkeyeRawHeaderLinkCtaType linkCtaType;

    @Nullable
    private final String loadingText;

    @Nullable
    private final String loadingTextAccessibility;

    @Nullable
    private final String screenTitle;

    @Nullable
    private final String screenTitleAccessibility;

    @Nullable
    private final String selectedGuestAccessibility;

    @Nullable
    private final String selectedTabAccessibility;

    @Nullable
    private final Map<String, HawkeyeRawTabBarTypeContent> tabBarTypes;

    @Nullable
    private final String unselectedGuestAccessibility;

    @Nullable
    private final String unselectedTabAccessibility;

    /* JADX INFO: renamed from: yr.s$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lyr/s$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "assetID", "Ljava/lang/String;", "a", "ctaDeeplinkId", "b", "linkButtonAccessibility", "c", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawHeaderLinkCtaType {

        @Nullable
        private final String assetID;

        @Nullable
        private final String ctaDeeplinkId;

        @Nullable
        private final String linkButtonAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetID() {
            return this.assetID;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCtaDeeplinkId() {
            return this.ctaDeeplinkId;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getLinkButtonAccessibility() {
            return this.linkButtonAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawHeaderLinkCtaType)) {
                return false;
            }
            HawkeyeRawHeaderLinkCtaType hawkeyeRawHeaderLinkCtaType = (HawkeyeRawHeaderLinkCtaType) other;
            return Intrinsics.areEqual(this.assetID, hawkeyeRawHeaderLinkCtaType.assetID) && Intrinsics.areEqual(this.ctaDeeplinkId, hawkeyeRawHeaderLinkCtaType.ctaDeeplinkId) && Intrinsics.areEqual(this.linkButtonAccessibility, hawkeyeRawHeaderLinkCtaType.linkButtonAccessibility);
        }

        public int hashCode() {
            String str = this.assetID;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.ctaDeeplinkId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.linkButtonAccessibility;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawHeaderLinkCtaType(assetID=" + this.assetID + ", ctaDeeplinkId=" + this.ctaDeeplinkId + ", linkButtonAccessibility=" + this.linkButtonAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.s$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004¨\u0006\u0013"}, d2 = {"Lyr/s$b;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "b", "titleAccessibility", "c", "lottieAssetUrl", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawTabBarTypeContent {

        @Nullable
        private final String lottieAssetUrl;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLottieAssetUrl() {
            return this.lottieAssetUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawTabBarTypeContent)) {
                return false;
            }
            HawkeyeRawTabBarTypeContent hawkeyeRawTabBarTypeContent = (HawkeyeRawTabBarTypeContent) other;
            return Intrinsics.areEqual(this.title, hawkeyeRawTabBarTypeContent.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeRawTabBarTypeContent.titleAccessibility) && Intrinsics.areEqual(this.lottieAssetUrl, hawkeyeRawTabBarTypeContent.lottieAssetUrl);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.lottieAssetUrl;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawTabBarTypeContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", lottieAssetUrl=" + this.lottieAssetUrl + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeRawHeaderLinkCtaType getLinkCtaType() {
        return this.linkCtaType;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getScreenTitle() {
        return this.screenTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getScreenTitleAccessibility() {
        return this.screenTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSelectedGuestAccessibility() {
        return this.selectedGuestAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSelectedTabAccessibility() {
        return this.selectedTabAccessibility;
    }

    @Nullable
    public final Map<String, HawkeyeRawTabBarTypeContent> f() {
        return this.tabBarTypes;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getUnselectedGuestAccessibility() {
        return this.unselectedGuestAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getUnselectedTabAccessibility() {
        return this.unselectedTabAccessibility;
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        return MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }
}
