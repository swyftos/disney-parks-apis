package com.adobe.marketing.mobile.campaignclassic.internal;

import android.app.Activity;
import android.app.RemoteInput;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationManagerCompat;
import com.adobe.marketing.mobile.CampaignClassic;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import ed.a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld.k0;
import ld.t;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\bJ#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u0019\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010H\u0014¢\u0006\u0004\b\u0018\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\f8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/adobe/marketing/mobile/campaignclassic/internal/CampaignClassicPushTrackerActivity;", "Landroid/app/Activity;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "c", "(Landroid/content/Intent;)V", "d", "e", "", "", "b", "(Landroid/content/Intent;)Ljava/util/Map;", "a", "Landroid/os/Bundle;", "intentExtras", "f", "(Landroid/os/Bundle;)V", "uri", "g", "(Ljava/lang/String;Landroid/os/Bundle;)V", "savedInstanceState", "onCreate", "Ljava/lang/String;", "SELF_TAG", "campaignclassic_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nCampaignClassicPushTrackerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CampaignClassicPushTrackerActivity.kt\ncom/adobe/marketing/mobile/campaignclassic/internal/CampaignClassicPushTrackerActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,274:1\n1#2:275\n*E\n"})
public final class CampaignClassicPushTrackerActivity extends Activity implements TraceFieldInterface {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String SELF_TAG = "CampaignClassicPushTrackerActivity";
    public Trace b;

    private final void a(Intent intent) {
        String stringExtra = intent.getStringExtra("actionUri");
        if (stringExtra == null || stringExtra.length() == 0) {
            f(intent.getExtras());
        } else {
            g(stringExtra, intent.getExtras());
        }
        String stringExtra2 = intent.getStringExtra("adb_sticky");
        boolean z = stringExtra2 != null ? Boolean.parseBoolean(stringExtra2) : false;
        String stringExtra3 = intent.getStringExtra("adb_tag");
        if (z) {
            t.e("CampaignClassicExtension", this.SELF_TAG, "the sticky notification setting is true, will not remove the notification with tag " + stringExtra3 + '.', new Object[0]);
            return;
        }
        Context applicationContext = k0.f().a().getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(applicationContext);
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(context)");
        if (stringExtra3 == null || stringExtra3.length() == 0) {
            t.f("CampaignClassicExtension", this.SELF_TAG, "the sticky notification setting is false but the tag is null or empty, default to removing all displayed notifications for " + getApplication().getPackageName(), new Object[0]);
            return;
        }
        t.e("CampaignClassicExtension", this.SELF_TAG, "the sticky notification setting is false, removing notification with tag " + stringExtra3, new Object[0]);
        notificationManagerCompatFrom.cancel(stringExtra3.hashCode());
    }

    private final Map<String, String> b(Intent intent) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            for (String str : extras.keySet()) {
                String string = extras.getString(str);
                if (string != null) {
                    if (Intrinsics.areEqual(str, "_mId")) {
                        Intrinsics.checkNotNullExpressionValue(str, "key");
                        linkedHashMap.put(str, string);
                    } else if (Intrinsics.areEqual(str, "_dId")) {
                        Intrinsics.checkNotNullExpressionValue(str, "key");
                        linkedHashMap.put(str, string);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private final void c(Intent intent) {
        CampaignClassic.c(b(intent));
        Context applicationContext = k0.f().a().getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("adb_tag");
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(applicationContext);
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(context)");
        if (stringExtra == null || stringExtra.length() == 0) {
            t.f("CampaignClassicExtension", this.SELF_TAG, "Unable to remove notification for " + getApplication().getPackageName() + ", the tag is null or empty,", new Object[0]);
            return;
        }
        t.e("CampaignClassicExtension", this.SELF_TAG, "Removing notification with tag " + stringExtra, new Object[0]);
        notificationManagerCompatFrom.cancel(stringExtra.hashCode());
    }

    private final void d(Intent intent) {
        Context applicationContext = k0.f().a().getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(applicationContext);
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(context)");
        Bundle extras = intent.getExtras();
        String string = extras != null ? extras.getString("adb_tag") : null;
        if (string == null || string.length() == 0) {
            t.f("CampaignClassicExtension", this.SELF_TAG, "Tag is null or empty for the notification with action " + intent.getAction() + ",default to removing all displayed notifications for " + getApplication().getPackageName(), new Object[0]);
            return;
        }
        Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
        if (resultsFromIntent != null) {
            String stringExtra = intent.getStringExtra("adb_input_receiver");
            CharSequence charSequence = resultsFromIntent.getCharSequence(stringExtra);
            t.e("CampaignClassicExtension", this.SELF_TAG, "Input " + ((Object) charSequence) + " received for notification with tag " + string + '.', new Object[0]);
            Bundle bundle = new Bundle();
            bundle.putString(stringExtra, String.valueOf(charSequence));
            f(bundle);
        }
        t.e("CampaignClassicExtension", this.SELF_TAG, "Recreating notification with tag " + string + '.', new Object[0]);
        notificationManagerCompatFrom.notify(string.hashCode(), a.a(intent, CampaignClassicPushTrackerActivity.class, CampaignClassicPushBroadcastReceiver.class).build());
    }

    private final void e(Intent intent) {
        CampaignClassic.c(b(intent));
        a(intent);
    }

    private final void f(Bundle intentExtras) {
        Intent launchIntentForPackage;
        Activity activityC = k0.f().a().c();
        if (activityC != null) {
            launchIntentForPackage = new Intent(activityC, activityC.getClass());
        } else {
            t.a("CampaignClassicExtension", this.SELF_TAG, "There is no active activity. Starting the launcher Activity.", new Object[0]);
            launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        }
        if (launchIntentForPackage == null) {
            t.f("CampaignClassicExtension", this.SELF_TAG, "Unable to create an intent to open the application from the notification interaction.", new Object[0]);
            return;
        }
        launchIntentForPackage.setFlags(603979776);
        if (intentExtras != null) {
            launchIntentForPackage.putExtras(intentExtras);
        }
        startActivity(launchIntentForPackage);
    }

    private final void g(String uri, Bundle intentExtras) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(uri));
            intent.setFlags(603979776);
            if (intentExtras != null) {
                intent.putExtras(intentExtras);
            }
            startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            t.f("CampaignClassicExtension", this.SELF_TAG, "Unable to open the URI from the notification interaction. URI: " + uri, new Object[0]);
        }
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("CampaignClassicPushTrackerActivity");
        try {
            TraceMachine.enterMethod(this.b, "CampaignClassicPushTrackerActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "CampaignClassicPushTrackerActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        if (getIntent() == null) {
            t.f("CampaignClassicExtension", this.SELF_TAG, "Intent is null. Ignoring to track or take action on push notification interaction.", new Object[0]);
            finish();
            TraceMachine.exitMethod();
            return;
        }
        String action = getIntent().getAction();
        if (action == null || action.length() == 0) {
            t.f("CampaignClassicExtension", this.SELF_TAG, "Intent action is null or empty. Ignoring to track or take action on push notification interaction.", new Object[0]);
            finish();
            TraceMachine.exitMethod();
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != -112536652) {
            if (iHashCode != 498230770) {
                if (iHashCode == 1548010935 && action.equals("Input Received")) {
                    Intent intent = getIntent();
                    Intrinsics.checkNotNullExpressionValue(intent, "intent");
                    d(intent);
                }
            } else if (action.equals("Notification Clicked")) {
                Intent intent2 = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent2, "intent");
                e(intent2);
            }
        } else if (action.equals("Notification Dismissed")) {
            Intent intent3 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent3, "intent");
            c(intent3);
        }
        finish();
        TraceMachine.exitMethod();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }
}
