package yr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.d, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u0014\u0019J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lyr/d;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "c", "titleAccessibility", "d", "Lyr/d$b;", "pairedState", "Lyr/d$b;", "b", "()Lyr/d$b;", "Lyr/d$a;", "notPairedState", "Lyr/d$a;", "a", "()Lyr/d$a;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeManageBluetoothSectionRawContent {

    @Nullable
    private final NotPairedState notPairedState;

    @Nullable
    private final PairedState pairedState;

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    /* JADX INFO: renamed from: yr.d$a, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u0004R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u0004¨\u0006\u001e"}, d2 = {"Lyr/d$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "subtitle", "Ljava/lang/String;", "d", "subtitleAccessibility", "e", "ctaText", "a", "ctaTextAccessibility", "b", "Lyr/z;", "secondaryCta", "Lyr/z;", "c", "()Lyr/z;", "supportingText", "f", "supportingTextAccessibility", "g", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class NotPairedState {

        @Nullable
        private final String ctaText;

        @Nullable
        private final String ctaTextAccessibility;

        @Nullable
        private final HawkeyeRawSecondaryCta secondaryCta;

        @Nullable
        private final String subtitle;

        @Nullable
        private final String subtitleAccessibility;

        @Nullable
        private final String supportingText;

        @Nullable
        private final String supportingTextAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCtaText() {
            return this.ctaText;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCtaTextAccessibility() {
            return this.ctaTextAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeRawSecondaryCta getSecondaryCta() {
            return this.secondaryCta;
        }

        @Nullable
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getSubtitleAccessibility() {
            return this.subtitleAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NotPairedState)) {
                return false;
            }
            NotPairedState notPairedState = (NotPairedState) other;
            return Intrinsics.areEqual(this.subtitle, notPairedState.subtitle) && Intrinsics.areEqual(this.subtitleAccessibility, notPairedState.subtitleAccessibility) && Intrinsics.areEqual(this.ctaText, notPairedState.ctaText) && Intrinsics.areEqual(this.ctaTextAccessibility, notPairedState.ctaTextAccessibility) && Intrinsics.areEqual(this.secondaryCta, notPairedState.secondaryCta) && Intrinsics.areEqual(this.supportingText, notPairedState.supportingText) && Intrinsics.areEqual(this.supportingTextAccessibility, notPairedState.supportingTextAccessibility);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getSupportingText() {
            return this.supportingText;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getSupportingTextAccessibility() {
            return this.supportingTextAccessibility;
        }

        public int hashCode() {
            String str = this.subtitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.subtitleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ctaText;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.ctaTextAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            HawkeyeRawSecondaryCta hawkeyeRawSecondaryCta = this.secondaryCta;
            int iHashCode5 = (iHashCode4 + (hawkeyeRawSecondaryCta == null ? 0 : hawkeyeRawSecondaryCta.hashCode())) * 31;
            String str5 = this.supportingText;
            int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.supportingTextAccessibility;
            return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "NotPairedState(subtitle=" + this.subtitle + ", subtitleAccessibility=" + this.subtitleAccessibility + ", ctaText=" + this.ctaText + ", ctaTextAccessibility=" + this.ctaTextAccessibility + ", secondaryCta=" + this.secondaryCta + ", supportingText=" + this.supportingText + ", supportingTextAccessibility=" + this.supportingTextAccessibility + ")";
        }
    }

    /* JADX INFO: renamed from: yr.d$b, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004¨\u0006\u001b"}, d2 = {"Lyr/d$b;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "subtitle", "Ljava/lang/String;", "f", "subtitleAccessibility", "g", "statusText", "d", "statusTextAccessibility", "e", "assetId", "a", "ctaText", "b", "ctaTextAccessibility", "c", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class PairedState {

        @Nullable
        private final String assetId;

        @Nullable
        private final String ctaText;

        @Nullable
        private final String ctaTextAccessibility;

        @Nullable
        private final String statusText;

        @Nullable
        private final String statusTextAccessibility;

        @Nullable
        private final String subtitle;

        @Nullable
        private final String subtitleAccessibility;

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
        public final String getStatusText() {
            return this.statusText;
        }

        @Nullable
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getStatusTextAccessibility() {
            return this.statusTextAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PairedState)) {
                return false;
            }
            PairedState pairedState = (PairedState) other;
            return Intrinsics.areEqual(this.subtitle, pairedState.subtitle) && Intrinsics.areEqual(this.subtitleAccessibility, pairedState.subtitleAccessibility) && Intrinsics.areEqual(this.statusText, pairedState.statusText) && Intrinsics.areEqual(this.statusTextAccessibility, pairedState.statusTextAccessibility) && Intrinsics.areEqual(this.assetId, pairedState.assetId) && Intrinsics.areEqual(this.ctaText, pairedState.ctaText) && Intrinsics.areEqual(this.ctaTextAccessibility, pairedState.ctaTextAccessibility);
        }

        @Nullable
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        @Nullable
        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getSubtitleAccessibility() {
            return this.subtitleAccessibility;
        }

        public int hashCode() {
            String str = this.subtitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.subtitleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.statusText;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.statusTextAccessibility;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.assetId;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.ctaText;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.ctaTextAccessibility;
            return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PairedState(subtitle=" + this.subtitle + ", subtitleAccessibility=" + this.subtitleAccessibility + ", statusText=" + this.statusText + ", statusTextAccessibility=" + this.statusTextAccessibility + ", assetId=" + this.assetId + ", ctaText=" + this.ctaText + ", ctaTextAccessibility=" + this.ctaTextAccessibility + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final NotPairedState getNotPairedState() {
        return this.notPairedState;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final PairedState getPairedState() {
        return this.pairedState;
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
        if (!(other instanceof HawkeyeManageBluetoothSectionRawContent)) {
            return false;
        }
        HawkeyeManageBluetoothSectionRawContent hawkeyeManageBluetoothSectionRawContent = (HawkeyeManageBluetoothSectionRawContent) other;
        return Intrinsics.areEqual(this.title, hawkeyeManageBluetoothSectionRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeManageBluetoothSectionRawContent.titleAccessibility) && Intrinsics.areEqual(this.pairedState, hawkeyeManageBluetoothSectionRawContent.pairedState) && Intrinsics.areEqual(this.notPairedState, hawkeyeManageBluetoothSectionRawContent.notPairedState);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PairedState pairedState = this.pairedState;
        int iHashCode3 = (iHashCode2 + (pairedState == null ? 0 : pairedState.hashCode())) * 31;
        NotPairedState notPairedState = this.notPairedState;
        return iHashCode3 + (notPairedState != null ? notPairedState.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HawkeyeManageBluetoothSectionRawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", pairedState=" + this.pairedState + ", notPairedState=" + this.notPairedState + ")";
    }
}
