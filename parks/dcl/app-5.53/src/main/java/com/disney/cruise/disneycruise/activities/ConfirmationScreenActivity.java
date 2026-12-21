package com.disney.cruise.disneycruise.activities;

import android.os.Bundle;
import android.view.KeyEvent;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.fragments.ConfirmationScreenFragment;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.util.OneTrustEmbarkInitializer;
import com.go.disney.disneycruise.util.OneTrustEmbarkInitializerProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConfirmationScreenActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014J\b\u0010\b\u001a\u00020\u0005H\u0014J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/ConfirmationScreenActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onKeyDown", "", "keyCode", "", "event", "Landroid/view/KeyEvent;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ConfirmationScreenActivity extends DclActivity {
    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        OneTrustEmbarkInitializer oneTrustEmbarkInitializerProvideOneTrustEmbarkInitializer;
        super.onCreate(savedInstanceState);
        OneTrustEmbarkInitializerProvider application = getApplication();
        OneTrustEmbarkInitializerProvider oneTrustEmbarkInitializerProvider = application instanceof OneTrustEmbarkInitializerProvider ? application : null;
        if (oneTrustEmbarkInitializerProvider != null && (oneTrustEmbarkInitializerProvideOneTrustEmbarkInitializer = oneTrustEmbarkInitializerProvider.provideOneTrustEmbarkInitializer()) != null) {
            oneTrustEmbarkInitializerProvideOneTrustEmbarkInitializer.onOnboardExperienceStarted();
        }
        applyWhiteStatusBar();
        addFragment(ConfirmationScreenFragment.INSTANCE.newInstance());
    }

    protected void onResume() {
        super/*com.go.disney.disneycruise.app.navigation.DclBaseActivity*/.onResume();
        applyWhiteStatusBar();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (keyCode == 4) {
            moveTaskToBack(true);
            return true;
        }
        return super/*androidx.appcompat.app.AppCompatActivity*/.onKeyDown(keyCode, event);
    }
}
