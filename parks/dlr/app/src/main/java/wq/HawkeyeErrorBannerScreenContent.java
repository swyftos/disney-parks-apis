package wq;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import fp.Breadcrumb;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: wq.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013¨\u0006\u0016"}, d2 = {"Lwq/c;", StringUtils.EMPTY, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "title", Breadcrumb.MESSAGE_KEY, "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "b", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "Companion", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeErrorBannerScreenContent {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final TextWithAccessibility message;

    @NotNull
    private final TextWithAccessibility title;

    /* JADX INFO: renamed from: wq.c$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lwq/c$a;", StringUtils.EMPTY, "<init>", "()V", StringUtils.EMPTY, "title", "titleAccessibility", Breadcrumb.MESSAGE_KEY, "messageAccessibility", "Lwq/c;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lwq/c;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HawkeyeErrorBannerScreenContent a(@Nullable String title, @Nullable String titleAccessibility, @Nullable String message, @Nullable String messageAccessibility) {
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            return new HawkeyeErrorBannerScreenContent(companion.toAccessibilityText(title, titleAccessibility), companion.toAccessibilityText(message, messageAccessibility));
        }

        private Companion() {
        }
    }

    public HawkeyeErrorBannerScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, Breadcrumb.MESSAGE_KEY);
        this.title = textWithAccessibility;
        this.message = textWithAccessibility2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextWithAccessibility getMessage() {
        return this.message;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final TextWithAccessibility getTitle() {
        return this.title;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeErrorBannerScreenContent)) {
            return false;
        }
        HawkeyeErrorBannerScreenContent hawkeyeErrorBannerScreenContent = (HawkeyeErrorBannerScreenContent) other;
        return Intrinsics.areEqual(this.title, hawkeyeErrorBannerScreenContent.title) && Intrinsics.areEqual(this.message, hawkeyeErrorBannerScreenContent.message);
    }

    public int hashCode() {
        return (this.title.hashCode() * 31) + this.message.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeErrorBannerScreenContent(title=" + this.title + ", message=" + this.message + ")";
    }
}
