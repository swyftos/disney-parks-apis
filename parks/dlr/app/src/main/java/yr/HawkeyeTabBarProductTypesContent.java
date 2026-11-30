package yr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.d0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0019J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$¨\u0006%"}, d2 = {"Lyr/d0;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lyr/q;", "magicBandPlus", "Lyr/q;", "c", "()Lyr/q;", "Lyr/r;", "magicBand", "Lyr/r;", "b", "()Lyr/r;", "Lyr/g;", "admissionCard", "Lyr/g;", "a", "()Lyr/g;", "Lyr/u;", "mep", "Lyr/u;", "d", "()Lyr/u;", "Lyr/x;", "pin", "Lyr/x;", "e", "()Lyr/x;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeTabBarProductTypesContent {

    @Nullable
    private final HawkeyeRawAdmissionTabBarContent admissionCard;

    @Nullable
    private final HawkeyeRawMagicBandTabBarContent magicBand;

    @Nullable
    private final HawkeyeRawMagicBandPlusTabBarContent magicBandPlus;

    @Nullable
    private final HawkeyeRawMepTabBarContent mep;

    @Nullable
    private final HawkeyeRawPinTabBarContent pin;

    /* JADX INFO: renamed from: yr.d0$a, reason: from toString */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004¨\u0006\u0011"}, d2 = {"Lyr/d0$a;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "a", "titleAccessibility", "b", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeLoaderActionMessage {

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeLoaderActionMessage)) {
                return false;
            }
            HawkeyeLoaderActionMessage hawkeyeLoaderActionMessage = (HawkeyeLoaderActionMessage) other;
            return Intrinsics.areEqual(this.title, hawkeyeLoaderActionMessage.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeLoaderActionMessage.titleAccessibility);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "HawkeyeLoaderActionMessage(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ")";
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeRawAdmissionTabBarContent getAdmissionCard() {
        return this.admissionCard;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final HawkeyeRawMagicBandTabBarContent getMagicBand() {
        return this.magicBand;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyeRawMagicBandPlusTabBarContent getMagicBandPlus() {
        return this.magicBandPlus;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HawkeyeRawMepTabBarContent getMep() {
        return this.mep;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final HawkeyeRawPinTabBarContent getPin() {
        return this.pin;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeTabBarProductTypesContent)) {
            return false;
        }
        HawkeyeTabBarProductTypesContent hawkeyeTabBarProductTypesContent = (HawkeyeTabBarProductTypesContent) other;
        return Intrinsics.areEqual(this.magicBandPlus, hawkeyeTabBarProductTypesContent.magicBandPlus) && Intrinsics.areEqual(this.magicBand, hawkeyeTabBarProductTypesContent.magicBand) && Intrinsics.areEqual(this.admissionCard, hawkeyeTabBarProductTypesContent.admissionCard) && Intrinsics.areEqual(this.mep, hawkeyeTabBarProductTypesContent.mep) && Intrinsics.areEqual(this.pin, hawkeyeTabBarProductTypesContent.pin);
    }

    public int hashCode() {
        HawkeyeRawMagicBandPlusTabBarContent hawkeyeRawMagicBandPlusTabBarContent = this.magicBandPlus;
        int iHashCode = (hawkeyeRawMagicBandPlusTabBarContent == null ? 0 : hawkeyeRawMagicBandPlusTabBarContent.hashCode()) * 31;
        HawkeyeRawMagicBandTabBarContent hawkeyeRawMagicBandTabBarContent = this.magicBand;
        int iHashCode2 = (iHashCode + (hawkeyeRawMagicBandTabBarContent == null ? 0 : hawkeyeRawMagicBandTabBarContent.hashCode())) * 31;
        HawkeyeRawAdmissionTabBarContent hawkeyeRawAdmissionTabBarContent = this.admissionCard;
        int iHashCode3 = (iHashCode2 + (hawkeyeRawAdmissionTabBarContent == null ? 0 : hawkeyeRawAdmissionTabBarContent.hashCode())) * 31;
        HawkeyeRawMepTabBarContent hawkeyeRawMepTabBarContent = this.mep;
        int iHashCode4 = (iHashCode3 + (hawkeyeRawMepTabBarContent == null ? 0 : hawkeyeRawMepTabBarContent.hashCode())) * 31;
        HawkeyeRawPinTabBarContent hawkeyeRawPinTabBarContent = this.pin;
        return iHashCode4 + (hawkeyeRawPinTabBarContent != null ? hawkeyeRawPinTabBarContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HawkeyeTabBarProductTypesContent(magicBandPlus=" + this.magicBandPlus + ", magicBand=" + this.magicBand + ", admissionCard=" + this.admissionCard + ", mep=" + this.mep + ", pin=" + this.pin + ")";
    }
}
