package ir;

import android.os.Build;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yq.DeepLinkDestination;

/* JADX INFO: renamed from: ir.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0003,$\u0017BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b(\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b)\u0010\u0019R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b*\u0010\u0019R#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lir/a;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "screenTitle", "Lir/a$c;", "navBarLinkCta", StringUtils.EMPTY, "selectedGuestTabIndicatorAccessibility", "unselectedGuestTabIndicatorAccessibility", "selectedTabAccessibility", "unselectedTabAccessibility", StringUtils.EMPTY, "Lir/a$b;", "mediaTabs", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lir/a$c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "tabName", StringUtils.EMPTY, "index", "total", "e", "(Ljava/lang/String;II)Ljava/lang/String;", "guestName", "a", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Lir/a$c;", "c", "()Lir/a$c;", "Ljava/lang/String;", "getSelectedGuestTabIndicatorAccessibility", "getUnselectedGuestTabIndicatorAccessibility", "getSelectedTabAccessibility", "getUnselectedTabAccessibility", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "Companion", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeManageScreenContent {

    @NotNull
    private static final String DISPLAY_NAME_PLACEHOLDER = "{displayName}";

    @NotNull
    private static final String GUEST_NUMBER_PLACEHOLDER = "{guestNumber}";

    @NotNull
    private static final String ITEM_NUMBER_PLACEHOLDER = "{itemNumber}";

    @NotNull
    public static final String MANAGED_TAB_NAME_PLACEHOLDER = "{name}";

    @NotNull
    private static final String TAB_NAME_PLACEHOLDER = "{tabName}";

    @NotNull
    private static final String TOTAL_GUESTS_PLACEHOLDER = "{totalGuests}";

    @NotNull
    private static final String TOTAL_ITEMS_PLACEHOLDER = "{totalItems}";

    @NotNull
    private final Map<String, HawkeyeMediaTypeCtaContent> mediaTabs;

    @NotNull
    private final NavBarLinkCta navBarLinkCta;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final String selectedGuestTabIndicatorAccessibility;

    @NotNull
    private final String selectedTabAccessibility;

    @NotNull
    private final String unselectedGuestTabIndicatorAccessibility;

    @NotNull
    private final String unselectedTabAccessibility;

    /* JADX INFO: renamed from: ir.a$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, d2 = {"Lir/a$b;", StringUtils.EMPTY, StringUtils.EMPTY, "lottieUrl", "title", "titleAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLottieUrl", "a", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMediaTypeCtaContent {

        @Nullable
        private final String lottieUrl;

        @NotNull
        private final String title;

        @NotNull
        private final String titleAccessibility;

        public HawkeyeMediaTypeCtaContent(@Nullable String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str2, "title");
            Intrinsics.checkNotNullParameter(str3, "titleAccessibility");
            this.lottieUrl = str;
            this.title = str2;
            this.titleAccessibility = str3;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMediaTypeCtaContent)) {
                return false;
            }
            HawkeyeMediaTypeCtaContent hawkeyeMediaTypeCtaContent = (HawkeyeMediaTypeCtaContent) other;
            return Intrinsics.areEqual(this.lottieUrl, hawkeyeMediaTypeCtaContent.lottieUrl) && Intrinsics.areEqual(this.title, hawkeyeMediaTypeCtaContent.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeMediaTypeCtaContent.titleAccessibility);
        }

        public int hashCode() {
            String str = this.lottieUrl;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.title.hashCode()) * 31) + this.titleAccessibility.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeMediaTypeCtaContent(lottieUrl=" + this.lottieUrl + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: ir.a$c, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lir/a$c;", StringUtils.EMPTY, StringUtils.EMPTY, "accessibilityDescription", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "icon", "Lyq/a;", "deepLinkDestination", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lyq/a;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "c", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Lyq/a;", "b", "()Lyq/a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NavBarLinkCta {

        @NotNull
        private final String accessibilityDescription;

        @Nullable
        private final DeepLinkDestination deepLinkDestination;

        @NotNull
        private final MAAssetType icon;

        public NavBarLinkCta(@NotNull String str, @NotNull MAAssetType mAAssetType, @Nullable DeepLinkDestination deepLinkDestination) {
            Intrinsics.checkNotNullParameter(str, "accessibilityDescription");
            Intrinsics.checkNotNullParameter(mAAssetType, "icon");
            this.accessibilityDescription = str;
            this.icon = mAAssetType;
            this.deepLinkDestination = deepLinkDestination;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAccessibilityDescription() {
            return this.accessibilityDescription;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final DeepLinkDestination getDeepLinkDestination() {
            return this.deepLinkDestination;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final MAAssetType getIcon() {
            return this.icon;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavBarLinkCta)) {
                return false;
            }
            NavBarLinkCta navBarLinkCta = (NavBarLinkCta) other;
            return Intrinsics.areEqual(this.accessibilityDescription, navBarLinkCta.accessibilityDescription) && Intrinsics.areEqual(this.icon, navBarLinkCta.icon) && Intrinsics.areEqual(this.deepLinkDestination, navBarLinkCta.deepLinkDestination);
        }

        public int hashCode() {
            int iHashCode = ((this.accessibilityDescription.hashCode() * 31) + this.icon.hashCode()) * 31;
            DeepLinkDestination deepLinkDestination = this.deepLinkDestination;
            return iHashCode + (deepLinkDestination == null ? 0 : deepLinkDestination.hashCode());
        }

        @NotNull
        public String toString() {
            return "NavBarLinkCta(accessibilityDescription=" + this.accessibilityDescription + ", icon=" + this.icon + ", deepLinkDestination=" + this.deepLinkDestination + ")";
        }
    }

    public HawkeyeManageScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull NavBarLinkCta navBarLinkCta, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Map<String, HawkeyeMediaTypeCtaContent> map) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(navBarLinkCta, "navBarLinkCta");
        Intrinsics.checkNotNullParameter(str, "selectedGuestTabIndicatorAccessibility");
        Intrinsics.checkNotNullParameter(str2, "unselectedGuestTabIndicatorAccessibility");
        Intrinsics.checkNotNullParameter(str3, "selectedTabAccessibility");
        Intrinsics.checkNotNullParameter(str4, "unselectedTabAccessibility");
        Intrinsics.checkNotNullParameter(map, "mediaTabs");
        this.screenTitle = textWithAccessibility;
        this.navBarLinkCta = navBarLinkCta;
        this.selectedGuestTabIndicatorAccessibility = str;
        this.unselectedGuestTabIndicatorAccessibility = str2;
        this.selectedTabAccessibility = str3;
        this.unselectedTabAccessibility = str4;
        this.mediaTabs = map;
    }

    @NotNull
    public final String a(@NotNull String guestName, int index, int total) {
        Intrinsics.checkNotNullParameter(guestName, "guestName");
        return Build.VERSION.SDK_INT > 29 ? guestName : StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.unselectedGuestTabIndicatorAccessibility, DISPLAY_NAME_PLACEHOLDER, guestName, false, 4, (Object) null), GUEST_NUMBER_PLACEHOLDER, String.valueOf(index), false, 4, (Object) null), TOTAL_GUESTS_PLACEHOLDER, String.valueOf(total), false, 4, (Object) null);
    }

    @NotNull
    public final Map<String, HawkeyeMediaTypeCtaContent> b() {
        return this.mediaTabs;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final NavBarLinkCta getNavBarLinkCta() {
        return this.navBarLinkCta;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final String e(@NotNull String tabName, int index, int total) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        return Build.VERSION.SDK_INT > 29 ? tabName : StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(this.unselectedTabAccessibility, TAB_NAME_PLACEHOLDER, tabName, false, 4, (Object) null), ITEM_NUMBER_PLACEHOLDER, String.valueOf(index), false, 4, (Object) null), TOTAL_ITEMS_PLACEHOLDER, String.valueOf(total), false, 4, (Object) null);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeManageScreenContent)) {
            return false;
        }
        HawkeyeManageScreenContent hawkeyeManageScreenContent = (HawkeyeManageScreenContent) other;
        return Intrinsics.areEqual(this.screenTitle, hawkeyeManageScreenContent.screenTitle) && Intrinsics.areEqual(this.navBarLinkCta, hawkeyeManageScreenContent.navBarLinkCta) && Intrinsics.areEqual(this.selectedGuestTabIndicatorAccessibility, hawkeyeManageScreenContent.selectedGuestTabIndicatorAccessibility) && Intrinsics.areEqual(this.unselectedGuestTabIndicatorAccessibility, hawkeyeManageScreenContent.unselectedGuestTabIndicatorAccessibility) && Intrinsics.areEqual(this.selectedTabAccessibility, hawkeyeManageScreenContent.selectedTabAccessibility) && Intrinsics.areEqual(this.unselectedTabAccessibility, hawkeyeManageScreenContent.unselectedTabAccessibility) && Intrinsics.areEqual(this.mediaTabs, hawkeyeManageScreenContent.mediaTabs);
    }

    public int hashCode() {
        return (((((((((((this.screenTitle.hashCode() * 31) + this.navBarLinkCta.hashCode()) * 31) + this.selectedGuestTabIndicatorAccessibility.hashCode()) * 31) + this.unselectedGuestTabIndicatorAccessibility.hashCode()) * 31) + this.selectedTabAccessibility.hashCode()) * 31) + this.unselectedTabAccessibility.hashCode()) * 31) + this.mediaTabs.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeManageScreenContent(screenTitle=" + this.screenTitle + ", navBarLinkCta=" + this.navBarLinkCta + ", selectedGuestTabIndicatorAccessibility=" + this.selectedGuestTabIndicatorAccessibility + ", unselectedGuestTabIndicatorAccessibility=" + this.unselectedGuestTabIndicatorAccessibility + ", selectedTabAccessibility=" + this.selectedTabAccessibility + ", unselectedTabAccessibility=" + this.unselectedTabAccessibility + ", mediaTabs=" + this.mediaTabs + ")";
    }
}
