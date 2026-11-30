package com.disney.myaulanimobile_goo;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.onetrust.otpublishers.headless.Public.OTCallback;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.Public.Response.OTResponse;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: OnetrustPreferenceCenterActivity.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0014R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/myaulanimobile_goo/OnetrustPreferenceCenterActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "initialFragmentTag", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "app_distributionRelease"}, k = 1, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class OnetrustPreferenceCenterActivity extends AppCompatActivity implements TraceFieldInterface {
    private static final String TAG = "OTPreferenceCenter";
    public Trace _nr_trace;
    private String initialFragmentTag;

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }

    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("OnetrustPreferenceCenterActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "OnetrustPreferenceCenterActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OnetrustPreferenceCenterActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: com.disney.myaulanimobile_goo.OnetrustPreferenceCenterActivity.onCreate.1
            public void onFragmentCreated(FragmentManager fm, Fragment f, Bundle savedInstanceState2) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentCreated(fm, f, savedInstanceState2);
                if (OnetrustPreferenceCenterActivity.this.initialFragmentTag == null) {
                    OnetrustPreferenceCenterActivity onetrustPreferenceCenterActivity = OnetrustPreferenceCenterActivity.this;
                    String tag = f.getTag();
                    if (tag == null) {
                        tag = f.getClass().getName();
                    }
                    onetrustPreferenceCenterActivity.initialFragmentTag = tag;
                }
            }

            public void onFragmentViewDestroyed(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentViewDestroyed(fm, f);
                String tag = f.getTag();
                if (tag == null) {
                    tag = f.getClass().getName();
                }
                if (Intrinsics.areEqual(tag, OnetrustPreferenceCenterActivity.this.initialFragmentTag)) {
                    OnetrustPreferenceCenterActivity.this.finish();
                }
            }
        }, true);
        final OTPublishersHeadlessSDK oTPublishersHeadlessSDK = new OTPublishersHeadlessSDK(getApplicationContext());
        JSONObject domainGroupData = oTPublishersHeadlessSDK.getDomainGroupData();
        Intrinsics.checkNotNullExpressionValue(domainGroupData, "getDomainGroupData(...)");
        if (domainGroupData.length() > 0) {
            oTPublishersHeadlessSDK.showPreferenceCenterUI(this);
        } else {
            String stringExtra = getIntent().getStringExtra("domainIdentifier");
            if (stringExtra == null) {
                stringExtra = "";
            }
            String str = stringExtra;
            String stringExtra2 = getIntent().getStringExtra("storageLocation");
            if (stringExtra2 == null) {
                stringExtra2 = "cdn.cookielaw.org";
            }
            oTPublishersHeadlessSDK.startSDK(stringExtra2, str, "en", null, new OTCallback() { // from class: com.disney.myaulanimobile_goo.OnetrustPreferenceCenterActivity.onCreate.2
                @Override // com.onetrust.otpublishers.headless.Public.OTCallback
                public void onSuccess(OTResponse response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    oTPublishersHeadlessSDK.showPreferenceCenterUI(this);
                }

                @Override // com.onetrust.otpublishers.headless.Public.OTCallback
                public void onFailure(OTResponse response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                    this.finish();
                }
            });
        }
        TraceMachine.exitMethod();
    }
}
