package zr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ms.HawkeyeRawMagicBandPlusTabBarContent;
import ms.HawkeyeRawThemeSelectionContent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: zr.e, reason: from toString */
/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lzr/e;", "", "Lms/q;", "rawMbpTabContent", "Lms/a0;", "rawChangeThemeContent", "<init>", "(Lms/q;Lms/a0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lms/q;", "b", "()Lms/q;", "Lms/a0;", "a", "()Lms/a0;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeRawManageMagicBandPlusContentSources {

    @NotNull
    private final HawkeyeRawThemeSelectionContent rawChangeThemeContent;

    @NotNull
    private final HawkeyeRawMagicBandPlusTabBarContent rawMbpTabContent;

    public HawkeyeRawManageMagicBandPlusContentSources(@NotNull HawkeyeRawMagicBandPlusTabBarContent hawkeyeRawMagicBandPlusTabBarContent, @NotNull HawkeyeRawThemeSelectionContent hawkeyeRawThemeSelectionContent) {
        Intrinsics.checkNotNullParameter(hawkeyeRawMagicBandPlusTabBarContent, "rawMbpTabContent");
        Intrinsics.checkNotNullParameter(hawkeyeRawThemeSelectionContent, "rawChangeThemeContent");
        this.rawMbpTabContent = hawkeyeRawMagicBandPlusTabBarContent;
        this.rawChangeThemeContent = hawkeyeRawThemeSelectionContent;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeRawThemeSelectionContent getRawChangeThemeContent() {
        return this.rawChangeThemeContent;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final HawkeyeRawMagicBandPlusTabBarContent getRawMbpTabContent() {
        return this.rawMbpTabContent;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeRawManageMagicBandPlusContentSources)) {
            return false;
        }
        HawkeyeRawManageMagicBandPlusContentSources hawkeyeRawManageMagicBandPlusContentSources = (HawkeyeRawManageMagicBandPlusContentSources) other;
        return Intrinsics.areEqual(this.rawMbpTabContent, hawkeyeRawManageMagicBandPlusContentSources.rawMbpTabContent) && Intrinsics.areEqual(this.rawChangeThemeContent, hawkeyeRawManageMagicBandPlusContentSources.rawChangeThemeContent);
    }

    public int hashCode() {
        return (this.rawMbpTabContent.hashCode() * 31) + this.rawChangeThemeContent.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeRawManageMagicBandPlusContentSources(rawMbpTabContent=" + this.rawMbpTabContent + ", rawChangeThemeContent=" + this.rawChangeThemeContent + ")";
    }
}
