package co.ujet.android.app.call.inappivr.incall;

import android.os.Bundle;
import co.ujet.android.clean.presentation.UjetBaseActivity;
import co.ujet.android.common.util.WebViewUtil;
import co.ujet.android.libs.logger.Logger;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lco/ujet/android/app/call/inappivr/incall/UjetInAppIvrActivity;", "Lco/ujet/android/clean/presentation/UjetBaseActivity;", "<init>", "()V", "Companion", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class UjetInAppIvrActivity extends UjetBaseActivity {
    public static final /* synthetic */ int g = 0;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/app/call/inappivr/incall/UjetInAppIvrActivity$Companion;", "", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void g2() {
        if (WebViewUtil.b(getApplicationContext())) {
            Logger.f("Web view is disabled", new Object[0]);
            WebViewUtil.a(getApplicationContext());
        }
    }

    @Override // co.ujet.android.clean.presentation.UjetBaseActivity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getSupportFragmentManager().findFragmentByTag("InAppIvrCallDialogFragment") == null) {
            new InAppIvrCallDialogFragment().show(getSupportFragmentManager(), "InAppIvrCallDialogFragment");
        }
    }
}
