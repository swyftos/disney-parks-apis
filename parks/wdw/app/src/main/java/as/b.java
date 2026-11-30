package as;

import com.disney.wdpro.dine.couchbase.CBDineDetailConstants;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kr.HawkeyeErrorBannerScreenContent;
import kr.HawkeyeTextWithIcon;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, d2 = {"Las/b;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", CBDineDetailConstants.SUBTITLE, "saveCta", "updatingBand", "Lkr/e;", "bandSuccessfullyUpdated", "Lkr/c;", "fetchingError", "themeUpdateFailed", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lkr/e;Lkr/c;Lkr/c;)V", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "d", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "c", "b", "e", "Lkr/e;", "a", "()Lkr/e;", "Lkr/c;", "getFetchingError", "()Lkr/c;", "getThemeUpdateFailed", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {

    @NotNull
    private final HawkeyeTextWithIcon bandSuccessfullyUpdated;

    @NotNull
    private final HawkeyeErrorBannerScreenContent fetchingError;

    @NotNull
    private final TextWithAccessibility saveCta;

    @NotNull
    private final TextWithAccessibility subtitle;

    @NotNull
    private final HawkeyeErrorBannerScreenContent themeUpdateFailed;

    @NotNull
    private final TextWithAccessibility title;

    @NotNull
    private final TextWithAccessibility updatingBand;

    public b(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull HawkeyeTextWithIcon hawkeyeTextWithIcon, @NotNull HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent, @NotNull HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent2) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, CBDineDetailConstants.SUBTITLE);
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "saveCta");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "updatingBand");
        Intrinsics.checkNotNullParameter(hawkeyeTextWithIcon, "bandSuccessfullyUpdated");
        Intrinsics.checkNotNullParameter(hawkeyeErrorBannerScreenContent, "fetchingError");
        Intrinsics.checkNotNullParameter(hawkeyeErrorBannerScreenContent2, "themeUpdateFailed");
        this.title = textWithAccessibility;
        this.subtitle = textWithAccessibility2;
        this.saveCta = textWithAccessibility3;
        this.updatingBand = textWithAccessibility4;
        this.bandSuccessfullyUpdated = hawkeyeTextWithIcon;
        this.fetchingError = hawkeyeErrorBannerScreenContent;
        this.themeUpdateFailed = hawkeyeErrorBannerScreenContent2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeTextWithIcon getBandSuccessfullyUpdated() {
        return this.bandSuccessfullyUpdated;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextWithAccessibility getSaveCta() {
        return this.saveCta;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final TextWithAccessibility getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final TextWithAccessibility getUpdatingBand() {
        return this.updatingBand;
    }
}
