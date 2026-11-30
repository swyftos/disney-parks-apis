package pn;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\fR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0013\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lpn/a;", "", "Landroidx/fragment/app/r;", "activity", "Lkn/a;", "globalResourceManager", "<init>", "(Landroidx/fragment/app/r;Lkn/a;)V", "", "d", "()V", "c", "Landroidx/fragment/app/r;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "errorBannerFragment", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "", "b", "()Z", "isErrorBannerDisplayed", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    private final r activity;
    private ErrorBannerFragment errorBannerFragment;

    /* JADX INFO: renamed from: pn.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"pn/a$a", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "tag", "", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0111a implements ErrorBannerFragment.d {
        C0111a() {
        }

        public void onErrorBannerDismiss(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
            a.this.activity.finish();
        }

        public void onErrorBannerRetry(String tag) {
            Intrinsics.checkNotNullParameter(tag, "tag");
        }
    }

    public a(r rVar, kn.a aVar) {
        Intrinsics.checkNotNullParameter(rVar, "activity");
        Intrinsics.checkNotNullParameter(aVar, "globalResourceManager");
        this.activity = rVar;
    }

    public final boolean b() {
        Fragment fragment = this.errorBannerFragment;
        if (fragment == null) {
            return false;
        }
        if (fragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("errorBannerFragment");
            fragment = null;
        }
        return fragment.isAdded();
    }

    public final void c() {
        ErrorBannerFragment errorBannerFragment = null;
        if (b()) {
            ErrorBannerFragment errorBannerFragment2 = this.errorBannerFragment;
            if (errorBannerFragment2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorBannerFragment");
                errorBannerFragment2 = null;
            }
            errorBannerFragment2.dismiss();
        }
        ErrorBannerFragment errorBannerFragmentE = com.disney.wdpro.support.dialog.c.i(this.activity).f().e();
        Intrinsics.checkNotNullExpressionValue(errorBannerFragmentE, "build(...)");
        this.errorBannerFragment = errorBannerFragmentE;
        if (errorBannerFragmentE == null) {
            try {
                Intrinsics.throwUninitializedPropertyAccessException("errorBannerFragment");
            } catch (IllegalStateException e) {
                e.printStackTrace();
                return;
            }
        } else {
            errorBannerFragment = errorBannerFragmentE;
        }
        errorBannerFragment.show(this.activity.getSupportFragmentManager(), this.activity.getLocalClassName());
    }

    public final void d() {
        if (b()) {
            ErrorBannerFragment errorBannerFragment = this.errorBannerFragment;
            if (errorBannerFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("errorBannerFragment");
                errorBannerFragment = null;
            }
            errorBannerFragment.dismiss();
        }
        new C0111a();
        throw null;
    }
}
