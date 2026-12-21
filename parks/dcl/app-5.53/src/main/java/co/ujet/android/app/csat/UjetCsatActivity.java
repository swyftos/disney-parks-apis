package co.ujet.android.app.csat;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import co.ujet.android.activity.UjetActivity;
import co.ujet.android.app.ActivityHelper;
import co.ujet.android.app.FragmentHelper;
import co.ujet.android.app.csat.rating.CsatRatingDialogFragment;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.common.util.WebViewUtil;
import co.ujet.android.libs.logger.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/csat/UjetCsatActivity;", "Lco/ujet/android/clean/presentation/UjetBaseActivity;", "Lco/ujet/android/app/csat/OnCsatRatingListener;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class UjetCsatActivity extends UjetBaseActivity implements OnCsatRatingListener {
    public static final /* synthetic */ int i = 0;
    public Bundle g;
    public boolean h;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lco/ujet/android/app/csat/UjetCsatActivity$Companion;", "", "", "EXTRA_NEW_COMM_STATE", "Ljava/lang/String;", "EXTRA_UJET_ACTIVITY_EXTRAS", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
        public static void a(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intent intent = new Intent(activity, (Class<?>) UjetCsatActivity.class);
            intent.addFlags(268435456);
            intent.addFlags(131072);
            Bundle extras = activity.getIntent().getExtras();
            if (extras != null) {
                intent.putExtra("ujet_activity_extras", extras);
            }
            activity.startActivity(intent);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.app.csat.OnCsatRatingListener
    public final void S1() {
        ActivityHelper.a(this);
        if (this.h) {
            UjetActivity.Companion.a(this);
        }
        Bundle bundle = this.g;
        if (bundle != null) {
            UjetActivity.Companion.a((Context) this, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.app.csat.OnCsatRatingListener
    public final void U1() {
        ActivityHelper.a(this);
        if (this.h) {
            UjetActivity.Companion.a(this);
        }
        Bundle bundle = this.g;
        if (bundle != null) {
            UjetActivity.Companion.a((Context) this, bundle);
        }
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
        Bundle extras;
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.h = intent != null ? intent.getBooleanExtra("new_comm_state", false) : false;
        Intent intent2 = getIntent();
        this.g = (intent2 == null || (extras = intent2.getExtras()) == null) ? null : extras.getBundle("ujet_activity_extras");
        if (FragmentHelper.a(this)) {
            new CsatRatingDialogFragment().show(getSupportFragmentManager(), "CsatRatingDialogFragment");
        }
    }
}
