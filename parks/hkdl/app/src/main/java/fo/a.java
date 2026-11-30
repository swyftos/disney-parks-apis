package fo;

import android.content.Context;
import androidx.fragment.app.r;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commerce_hybrid_ui.dine.activities.DineHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.ticket_sales.activities.TicketSalesHybridActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;
import com.google.common.base.v;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import zm.f;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000f\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001f\u001a\u00020\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lfo/a;", "", "Landroidx/fragment/app/r;", "activity", "Lco/a;", "configuration", "Lkn/a;", "globalResourceManager", "", "helpDeskPhoneNumber", "<init>", "(Landroidx/fragment/app/r;Lco/a;Lkn/a;Ljava/lang/String;)V", "message", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "b", "(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;", "", "e", "()V", "d", "f", "Landroidx/fragment/app/r;", "Lco/a;", "Ljava/lang/String;", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "errorBannerFragment", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment;", "", "c", "()Z", "isErrorBannerDisplayed", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {
    private final r activity;
    private final co.a configuration;
    private ErrorBannerFragment errorBannerFragment;
    private final String helpDeskPhoneNumber;

    /* JADX INFO: renamed from: fo.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"fo/a$a", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "tag", "", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class C0073a implements ErrorBannerFragment.d {
        C0073a() {
        }

        public void onErrorBannerDismiss(String tag) {
        }

        public void onErrorBannerRetry(String tag) {
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"fo/a$b", "Lcom/disney/wdpro/support/dialog/ErrorBannerFragment$d;", "", "tag", "", "onErrorBannerRetry", "(Ljava/lang/String;)V", "onErrorBannerDismiss", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements ErrorBannerFragment.d {
        b() {
        }

        public void onErrorBannerDismiss(String tag) {
            a.this.activity.finish();
        }

        public void onErrorBannerRetry(String tag) {
        }
    }

    public a(r rVar, co.a aVar, kn.a aVar2, String str) {
        Intrinsics.checkNotNullParameter(rVar, "activity");
        Intrinsics.checkNotNullParameter(aVar, "configuration");
        this.activity = rVar;
        this.configuration = aVar;
        this.helpDeskPhoneNumber = str;
    }

    private final String b(String message, Context context) {
        String strE = v.e(message);
        if (v80.b.k(context).m()) {
            strE = context.getString(f.accessibility_error) + " " + strE;
        }
        Intrinsics.checkNotNull(strE);
        return strE;
    }

    public final boolean c() {
        ErrorBannerFragment errorBannerFragment = this.errorBannerFragment;
        if (errorBannerFragment == null) {
            return false;
        }
        Intrinsics.checkNotNull(errorBannerFragment);
        return errorBannerFragment.isVisible();
    }

    public final void d() {
        if (c()) {
            ErrorBannerFragment errorBannerFragment = this.errorBannerFragment;
            Intrinsics.checkNotNull(errorBannerFragment);
            errorBannerFragment.dismiss();
        }
        ErrorBannerFragment errorBannerFragmentE = c.i(this.activity).f().e();
        this.errorBannerFragment = errorBannerFragmentE;
        Intrinsics.checkNotNull(errorBannerFragmentE);
        errorBannerFragmentE.show(this.activity.getSupportFragmentManager(), this.activity.getLocalClassName());
    }

    public final void e() {
        if (c()) {
            return;
        }
        C0073a c0073a = new C0073a();
        String str = this.helpDeskPhoneNumber;
        if (str == null || str.length() == 0) {
            r rVar = this.activity;
            if (!(rVar instanceof DineHybridActivity) && !(rVar instanceof UniversalCheckoutActivity)) {
                boolean z = rVar instanceof TicketSalesHybridActivity;
            }
        }
        ErrorBannerFragment errorBannerFragmentE = c.f(b(null, this.activity), this.activity).f().c(c0073a).e();
        this.errorBannerFragment = errorBannerFragmentE;
        Intrinsics.checkNotNull(errorBannerFragmentE);
        errorBannerFragmentE.show(this.activity.getSupportFragmentManager(), this.activity.getLocalClassName());
    }

    public final void f() {
        if (c()) {
            return;
        }
        b bVar = new b();
        String str = this.helpDeskPhoneNumber;
        if (str == null || str.length() == 0) {
            r rVar = this.activity;
            if (!(rVar instanceof DineHybridActivity) && !(rVar instanceof UniversalCheckoutActivity)) {
                boolean z = rVar instanceof TicketSalesHybridActivity;
            }
        }
        ErrorBannerFragment errorBannerFragmentE = c.f(b(null, this.activity), this.activity).f().c(bVar).e();
        this.errorBannerFragment = errorBannerFragmentE;
        Intrinsics.checkNotNull(errorBannerFragmentE);
        errorBannerFragmentE.show(this.activity.getSupportFragmentManager(), this.activity.getLocalClassName());
    }
}
