package wq;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: wq.d, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lwq/d;", StringUtils.EMPTY, "Lwq/e;", "backgroundError", "Lwq/c;", "errorBanner", "<init>", "(Lwq/e;Lwq/c;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lwq/e;", "a", "()Lwq/e;", "Lwq/c;", "b", "()Lwq/c;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeFullScreenErrorState {

    @NotNull
    private final HawkeyeTextWithIcon backgroundError;

    @NotNull
    private final HawkeyeErrorBannerScreenContent errorBanner;

    public HawkeyeFullScreenErrorState(@NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon, @NotNull HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent) {
        Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "backgroundError");
        Intrinsics.checkNotNullParameter(hawkeyeErrorBannerScreenContent, "errorBanner");
        this.backgroundError = hawkeyeTextWithIcon;
        this.errorBanner = hawkeyeErrorBannerScreenContent;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeTextWithIcon getBackgroundError() {
        return this.backgroundError;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final HawkeyeErrorBannerScreenContent getErrorBanner() {
        return this.errorBanner;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeFullScreenErrorState)) {
            return false;
        }
        HawkeyeFullScreenErrorState hawkeyeFullScreenErrorState = (HawkeyeFullScreenErrorState) other;
        return Intrinsics.areEqual(this.backgroundError, hawkeyeFullScreenErrorState.backgroundError) && Intrinsics.areEqual(this.errorBanner, hawkeyeFullScreenErrorState.errorBanner);
    }

    public int hashCode() {
        return (this.backgroundError.hashCode() * 31) + this.errorBanner.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeFullScreenErrorState(backgroundError=" + this.backgroundError + ", errorBanner=" + this.errorBanner + ")";
    }
}
