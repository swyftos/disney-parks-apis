package com.disney.cruise.disneycruise.activities;

import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.core.content.ContextCompat;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.fragments.ThanksForSailingWithUsFragment;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.DclActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostVoyageActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\b\u0010\n\u001a\u00020\u0007H\u0014J\b\u0010\u000b\u001a\u00020\u0007H\u0002J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016¨\u0006\u0011"}, d2 = {"Lcom/disney/cruise/disneycruise/activities/PostVoyageActivity;", "Lcom/go/disney/disneycruise/app/DclActivity;", "<init>", "()V", "shouldOverrideTheme", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "applyPostVoyageStatusBar", "onKeyDown", "keyCode", "", "event", "Landroid/view/KeyEvent;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class PostVoyageActivity extends DclActivity {
    protected boolean shouldOverrideTheme() {
        return false;
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyPostVoyageStatusBar();
        showHeader(8);
        addFragment(ThanksForSailingWithUsFragment.INSTANCE.newInstance());
    }

    protected void onResume() {
        super/*com.go.disney.disneycruise.app.navigation.DclBaseActivity*/.onResume();
        DclApplication.getInstance().clearAppDataGracefully();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void applyPostVoyageStatusBar() {
        applyTopSystemBarInset();
        getWindow().addFlags(Integer.MIN_VALUE);
        int color = ContextCompat.getColor(this, R.color.thanks_for_sailing_status_bar_color);
        if (Build.VERSION.SDK_INT >= 36) {
            getWindow().setStatusBarColor(color);
        } else {
            setStatusBarColor(R.color.thanks_for_sailing_status_bar_color);
        }
        setDarkStatusBarMode();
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
