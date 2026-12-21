package com.disney.cruise.disneycruise.feature.dmuster;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.OnBackPressedCallback;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.activities.DclFoundationParentActivity;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MusterLandingActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u000eH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingActivity;", "Lcom/go/disney/disneycruise/onboard/app/DclOnBoardActivity;", "<init>", "()V", "fragment", "Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingFragment;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", "intent", "Landroid/content/Intent;", "shouldOverrideTheme", "", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MusterLandingActivity extends DclOnBoardActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private MusterLandingFragment fragment;

    protected boolean shouldOverrideTheme() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setLightStatusBarMode();
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            getSupportFragmentManager().popBackStackImmediate(getSupportFragmentManager().getBackStackEntryAt(0).getName(), 1);
        } else {
            MusterLandingFragment musterLandingFragmentNewInstance = MusterLandingFragment.INSTANCE.newInstance(getIntent().getBooleanExtra("REFRESH", false), "stack");
            this.fragment = musterLandingFragmentNewInstance;
            Intrinsics.checkNotNull(musterLandingFragmentNewInstance);
            addFragment(musterLandingFragmentNewInstance);
        }
        findViewById(R.id.header_view).setVisibility(8);
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.disney.cruise.disneycruise.feature.dmuster.MusterLandingActivity.onCreate.1
            {
                super(true);
            }

            public void handleOnBackPressed() {
                if (MusterLandingActivity.this.getSupportFragmentManager().getBackStackEntryCount() == 0) {
                    Bundle extras = MusterLandingActivity.this.getIntent().getExtras();
                    Intrinsics.checkNotNull(extras);
                    if (Intrinsics.areEqual("stack", extras.getString("presentation"))) {
                        MusterLandingActivity.this.startActivity(new Intent((Context) MusterLandingActivity.this, (Class<?>) DclFoundationParentActivity.class));
                        MusterLandingActivity.this.finish();
                        return;
                    }
                }
                setEnabled(false);
                MusterLandingActivity.this.getOnBackPressedDispatcher().onBackPressed();
                setEnabled(true);
            }
        });
    }

    protected void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super/*androidx.activity.ComponentActivity*/.onNewIntent(intent);
        MusterLandingFragment musterLandingFragment = this.fragment;
        if (musterLandingFragment != null) {
            musterLandingFragment.onNewIntent();
        }
    }

    /* JADX INFO: compiled from: MusterLandingActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/cruise/disneycruise/feature/dmuster/MusterLandingActivity$Companion;", "", "<init>", "()V", "PRESENTATION", "", "REFRESH", "getNavigationEntry", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Type inference failed for: r3v15, types: [com.disney.wdpro.aligator.IntentNavigationEntry, java.lang.Object] */
        @JvmStatic
        public final IntentNavigationEntry getNavigationEntry(Context context, Uri uri) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            String queryParameter = uri.getQueryParameter("source");
            String queryParameter2 = uri.getQueryParameter("presentation");
            if (queryParameter2 == null) {
                queryParameter2 = "stack";
            }
            if (Intrinsics.areEqual(queryParameter, "vga")) {
                queryParameter2 = "stepToRight";
            }
            String queryParameter3 = uri.getQueryParameter("refresh");
            if (queryParameter3 == null) {
                queryParameter3 = "";
            }
            Intent intent = new Intent(context, (Class<?>) MusterLandingActivity.class);
            intent.putExtra("PRESENTATION", queryParameter2);
            intent.putExtra("REFRESH", Boolean.parseBoolean(queryParameter3));
            intent.putExtra("level2Flag", true);
            NavigationEntry.CustomAnimations customAnimations = new NavigationEntry.CustomAnimations(R$anim.pull_up_from_bottom, R$anim.do_nothing);
            if (Intrinsics.areEqual(queryParameter2, "stepToRight")) {
                customAnimations = new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left);
            }
            ?? Build2 = new IntentNavigationEntry.Builder(intent).withAnimations(customAnimations).build2();
            Intrinsics.checkNotNullExpressionValue((Object) Build2, "build(...)");
            return Build2;
        }
    }
}
