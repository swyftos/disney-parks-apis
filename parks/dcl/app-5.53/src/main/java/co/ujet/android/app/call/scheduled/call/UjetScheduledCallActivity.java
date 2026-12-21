package co.ujet.android.app.call.scheduled.call;

import android.content.Context;
import android.os.Bundle;
import co.ujet.android.activity.UjetActivity;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.common.util.WebViewUtil;
import co.ujet.android.libs.logger.Logger;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/call/scheduled/call/UjetScheduledCallActivity;", "Lco/ujet/android/clean/presentation/UjetBaseActivity;", "Lco/ujet/android/app/call/scheduled/call/ScheduledCallDialogFragment$OnScheduledCallListener;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class UjetScheduledCallActivity extends UjetBaseActivity implements ScheduledCallDialogFragment.OnScheduledCallListener {
    public Bundle g;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/call/scheduled/call/UjetScheduledCallActivity$Companion;", "", "", "EXTRA_UJET_ACTIVITY_EXTRAS", "Ljava/lang/String;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.app.call.scheduled.call.ScheduledCallDialogFragment.OnScheduledCallListener
    public final void I() {
        finish();
        Bundle bundle = this.g;
        if (bundle == null) {
            return;
        }
        UjetActivity.Companion.a((Context) this, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void g2() {
        if (WebViewUtil.b(getApplicationContext())) {
            Logger.f("Web view is disabled", new Object[0]);
            WebViewUtil.a(getApplicationContext());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        this.g = extras != null ? extras.getBundle("ujet_activity_extras") : null;
        if (FragmentHelper.a(this)) {
            new ScheduledCallDialogFragment().show(getSupportFragmentManager(), "ScheduledCallDialogFragment");
        }
    }
}
