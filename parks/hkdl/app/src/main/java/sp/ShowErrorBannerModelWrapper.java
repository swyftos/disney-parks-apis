package sp;

import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: sp.c, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010\u0011\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lsp/c;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "d", "message", "c", "enableRetry", "Z", "a", "()Z", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "listener", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "b", "()Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ShowErrorBannerModelWrapper {
    private final boolean enableRetry;
    private final ErrorBannerFragment.d listener;
    private final String message;
    private final String title;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getEnableRetry() {
        return this.enableRetry;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ErrorBannerFragment.d getListener() {
        return this.listener;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowErrorBannerModelWrapper)) {
            return false;
        }
        ShowErrorBannerModelWrapper showErrorBannerModelWrapper = (ShowErrorBannerModelWrapper) other;
        return Intrinsics.areEqual(this.title, showErrorBannerModelWrapper.title) && Intrinsics.areEqual(this.message, showErrorBannerModelWrapper.message) && this.enableRetry == showErrorBannerModelWrapper.enableRetry && Intrinsics.areEqual(this.listener, showErrorBannerModelWrapper.listener);
    }

    public int hashCode() {
        int iHashCode = ((((this.title.hashCode() * 31) + this.message.hashCode()) * 31) + Boolean.hashCode(this.enableRetry)) * 31;
        ErrorBannerFragment.d dVar = this.listener;
        return iHashCode + (dVar == null ? 0 : dVar.hashCode());
    }

    public String toString() {
        return "ShowErrorBannerModelWrapper(title=" + this.title + ", message=" + this.message + ", enableRetry=" + this.enableRetry + ", listener=" + this.listener + ")";
    }
}
