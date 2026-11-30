package yr;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.y, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0003\u0018\u0013\u000eJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lyr/y;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "guestNameAccessibility", "Ljava/lang/String;", "a", StringUtils.EMPTY, "Lyr/y$b;", "mediaTypes", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "Lyr/y$c;", "PIN", "Lyr/y$c;", "c", "()Lyr/y$c;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeRawProductMenuContent {

    @Nullable
    private final HawkeyeRawPinMenuItemContent PIN;

    @Nullable
    private final String guestNameAccessibility;

    @Nullable
    private final Map<String, HawkeyeRawMenuMediaType> mediaTypes;

    /* JADX INFO: renamed from: yr.y$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004¨\u0006\u0017"}, d2 = {"Lyr/y$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "descriptionText", "Ljava/lang/String;", "d", "descriptionTextAccessibility", "e", "ctaText", "c", "ctaAccessibility", "b", "assetId", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawMenuMediaState {

        @Nullable
        private final String assetId;

        @Nullable
        private final String ctaAccessibility;

        @Nullable
        private final String ctaText;

        @Nullable
        private final String descriptionText;

        @Nullable
        private final String descriptionTextAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCtaAccessibility() {
            return this.ctaAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getCtaText() {
            return this.ctaText;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getDescriptionText() {
            return this.descriptionText;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getDescriptionTextAccessibility() {
            return this.descriptionTextAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawMenuMediaState)) {
                return false;
            }
            HawkeyeRawMenuMediaState hawkeyeRawMenuMediaState = (HawkeyeRawMenuMediaState) other;
            return Intrinsics.areEqual(this.descriptionText, hawkeyeRawMenuMediaState.descriptionText) && Intrinsics.areEqual(this.descriptionTextAccessibility, hawkeyeRawMenuMediaState.descriptionTextAccessibility) && Intrinsics.areEqual(this.ctaText, hawkeyeRawMenuMediaState.ctaText) && Intrinsics.areEqual(this.ctaAccessibility, hawkeyeRawMenuMediaState.ctaAccessibility) && Intrinsics.areEqual(this.assetId, hawkeyeRawMenuMediaState.assetId);
        }

        public int hashCode() {
            String str = this.descriptionText;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.descriptionTextAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ctaText;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.ctaAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.assetId;
            return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawMenuMediaState(descriptionText=" + this.descriptionText + ", descriptionTextAccessibility=" + this.descriptionTextAccessibility + ", ctaText=" + this.ctaText + ", ctaAccessibility=" + this.ctaAccessibility + ", assetId=" + this.assetId + ")";
        }
    }

    /* JADX INFO: renamed from: yr.y$b, reason: from toString */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R%\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lyr/y$b;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "itemId", "Ljava/lang/String;", "a", "title", "c", "titleAccessibility", "d", StringUtils.EMPTY, "Lyr/y$a;", "states", "Ljava/util/Map;", "b", "()Ljava/util/Map;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawMenuMediaType {

        @Nullable
        private final String itemId;

        @Nullable
        private final Map<String, HawkeyeRawMenuMediaState> states;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        @Nullable
        public final Map<String, HawkeyeRawMenuMediaState> b() {
            return this.states;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawMenuMediaType)) {
                return false;
            }
            HawkeyeRawMenuMediaType hawkeyeRawMenuMediaType = (HawkeyeRawMenuMediaType) other;
            return Intrinsics.areEqual(this.itemId, hawkeyeRawMenuMediaType.itemId) && Intrinsics.areEqual(this.title, hawkeyeRawMenuMediaType.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeRawMenuMediaType.titleAccessibility) && Intrinsics.areEqual(this.states, hawkeyeRawMenuMediaType.states);
        }

        public int hashCode() {
            String str = this.itemId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.titleAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Map<String, HawkeyeRawMenuMediaState> map = this.states;
            return iHashCode3 + (map != null ? map.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawMenuMediaType(itemId=" + this.itemId + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", states=" + this.states + ")";
        }
    }

    /* JADX INFO: renamed from: yr.y$c, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004¨\u0006\u0019"}, d2 = {"Lyr/y$c;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "itemId", "Ljava/lang/String;", "d", "title", "e", "titleAccessibility", "f", "ctaText", "b", "ctaTextAccessibility", "c", "assetId", "a", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeRawPinMenuItemContent {

        @Nullable
        private final String assetId;

        @Nullable
        private final String ctaText;

        @Nullable
        private final String ctaTextAccessibility;

        @Nullable
        private final String itemId;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCtaText() {
            return this.ctaText;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getCtaTextAccessibility() {
            return this.ctaTextAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeRawPinMenuItemContent)) {
                return false;
            }
            HawkeyeRawPinMenuItemContent hawkeyeRawPinMenuItemContent = (HawkeyeRawPinMenuItemContent) other;
            return Intrinsics.areEqual(this.itemId, hawkeyeRawPinMenuItemContent.itemId) && Intrinsics.areEqual(this.title, hawkeyeRawPinMenuItemContent.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeRawPinMenuItemContent.titleAccessibility) && Intrinsics.areEqual(this.ctaText, hawkeyeRawPinMenuItemContent.ctaText) && Intrinsics.areEqual(this.ctaTextAccessibility, hawkeyeRawPinMenuItemContent.ctaTextAccessibility) && Intrinsics.areEqual(this.assetId, hawkeyeRawPinMenuItemContent.assetId);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public int hashCode() {
            String str = this.itemId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.title;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.titleAccessibility;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.ctaText;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.ctaTextAccessibility;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.assetId;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeRawPinMenuItemContent(itemId=" + this.itemId + ", title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", ctaText=" + this.ctaText + ", ctaTextAccessibility=" + this.ctaTextAccessibility + ", assetId=" + this.assetId + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getGuestNameAccessibility() {
        return this.guestNameAccessibility;
    }

    @Nullable
    public final Map<String, HawkeyeRawMenuMediaType> b() {
        return this.mediaTypes;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyeRawPinMenuItemContent getPIN() {
        return this.PIN;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeRawProductMenuContent)) {
            return false;
        }
        HawkeyeRawProductMenuContent hawkeyeRawProductMenuContent = (HawkeyeRawProductMenuContent) other;
        return Intrinsics.areEqual(this.guestNameAccessibility, hawkeyeRawProductMenuContent.guestNameAccessibility) && Intrinsics.areEqual(this.mediaTypes, hawkeyeRawProductMenuContent.mediaTypes) && Intrinsics.areEqual(this.PIN, hawkeyeRawProductMenuContent.PIN);
    }

    public int hashCode() {
        String str = this.guestNameAccessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, HawkeyeRawMenuMediaType> map = this.mediaTypes;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        HawkeyeRawPinMenuItemContent hawkeyeRawPinMenuItemContent = this.PIN;
        return iHashCode2 + (hawkeyeRawPinMenuItemContent != null ? hawkeyeRawPinMenuItemContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HawkeyeRawProductMenuContent(guestNameAccessibility=" + this.guestNameAccessibility + ", mediaTypes=" + this.mediaTypes + ", PIN=" + this.PIN + ")";
    }
}
