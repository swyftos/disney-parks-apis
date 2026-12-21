package com.adobe.marketing.mobile.campaignclassic.internal;

import android.app.Activity;
import android.app.RemoteInput;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationManagerCompat;
import com.adobe.marketing.mobile.CampaignClassic;
import com.adobe.marketing.mobile.notificationbuilder.NotificationBuilder;
import com.adobe.marketing.mobile.notificationbuilder.PushTemplateConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.services.ServiceProvider;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CampaignClassicPushTrackerActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u001c\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\u0012\u0010\u000e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0012\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0002J\u001a\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/adobe/marketing/mobile/campaignclassic/internal/CampaignClassicPushTrackerActivity;", "Landroid/app/Activity;", "()V", "SELF_TAG", "", "executePushAction", "", "intent", "Landroid/content/Intent;", "getTrackInfo", "", "handleDismissed", "handleInputReceived", "handlePushClicked", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "openApplication", "intentExtras", "openUri", "uri", "campaignclassic_phoneRelease"}, k = 1, mv = {1, 5, 1}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nCampaignClassicPushTrackerActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CampaignClassicPushTrackerActivity.kt\ncom/adobe/marketing/mobile/campaignclassic/internal/CampaignClassicPushTrackerActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,274:1\n1#2:275\n*E\n"})
public final class CampaignClassicPushTrackerActivity extends Activity implements TraceFieldInterface {
    private final String SELF_TAG = "CampaignClassicPushTrackerActivity";
    public Trace _nr_trace;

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

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("CampaignClassicPushTrackerActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "CampaignClassicPushTrackerActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "CampaignClassicPushTrackerActivity#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        if (getIntent() == null) {
            Log.warning("CampaignClassicExtension", this.SELF_TAG, "Intent is null. Ignoring to track or take action on push notification interaction.", new Object[0]);
            finish();
            TraceMachine.exitMethod();
            return;
        }
        String action = getIntent().getAction();
        if (action == null || action.length() == 0) {
            Log.warning("CampaignClassicExtension", this.SELF_TAG, "Intent action is null or empty. Ignoring to track or take action on push notification interaction.", new Object[0]);
            finish();
            TraceMachine.exitMethod();
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != -112536652) {
            if (iHashCode != 498230770) {
                if (iHashCode == 1548010935 && action.equals(PushTemplateConstants.NotificationAction.INPUT_RECEIVED)) {
                    Intent intent = getIntent();
                    Intrinsics.checkNotNullExpressionValue(intent, "intent");
                    handleInputReceived(intent);
                }
            } else if (action.equals(PushTemplateConstants.NotificationAction.CLICKED)) {
                Intent intent2 = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent2, "intent");
                handlePushClicked(intent2);
            }
        } else if (action.equals(PushTemplateConstants.NotificationAction.DISMISSED)) {
            Intent intent3 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent3, "intent");
            handleDismissed(intent3);
        }
        finish();
        TraceMachine.exitMethod();
    }

    private final void handleDismissed(Intent intent) {
        CampaignClassic.trackNotificationClick(getTrackInfo(intent));
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        String stringExtra = intent.getStringExtra(PushTemplateConstants.PushPayloadKeys.TAG);
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(applicationContext);
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(context)");
        if (stringExtra == null || stringExtra.length() == 0) {
            Log.warning("CampaignClassicExtension", this.SELF_TAG, "Unable to remove notification for " + getApplication().getPackageName() + ", the tag is null or empty,", new Object[0]);
            return;
        }
        Log.trace("CampaignClassicExtension", this.SELF_TAG, "Removing notification with tag " + stringExtra, new Object[0]);
        notificationManagerCompatFrom.cancel(stringExtra.hashCode());
    }

    private final void handleInputReceived(Intent intent) {
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(applicationContext);
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(context)");
        Bundle extras = intent.getExtras();
        String string = extras != null ? extras.getString(PushTemplateConstants.PushPayloadKeys.TAG) : null;
        if (string == null || string.length() == 0) {
            Log.warning("CampaignClassicExtension", this.SELF_TAG, "Tag is null or empty for the notification with action " + intent.getAction() + ",default to removing all displayed notifications for " + getApplication().getPackageName(), new Object[0]);
            return;
        }
        Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
        if (resultsFromIntent != null) {
            String stringExtra = intent.getStringExtra(PushTemplateConstants.PushPayloadKeys.INPUT_BOX_RECEIVER_NAME);
            CharSequence charSequence = resultsFromIntent.getCharSequence(stringExtra);
            Log.trace("CampaignClassicExtension", this.SELF_TAG, "Input " + ((Object) charSequence) + " received for notification with tag " + string + '.', new Object[0]);
            Bundle bundle = new Bundle();
            bundle.putString(stringExtra, String.valueOf(charSequence));
            openApplication(bundle);
        }
        Log.trace("CampaignClassicExtension", this.SELF_TAG, "Recreating notification with tag " + string + '.', new Object[0]);
        notificationManagerCompatFrom.notify(string.hashCode(), NotificationBuilder.constructNotificationBuilder(intent, (Class<? extends Activity>) CampaignClassicPushTrackerActivity.class, (Class<? extends BroadcastReceiver>) CampaignClassicPushBroadcastReceiver.class).build());
    }

    private final void handlePushClicked(Intent intent) {
        CampaignClassic.trackNotificationClick(getTrackInfo(intent));
        executePushAction(intent);
    }

    private final Map<String, String> getTrackInfo(Intent intent) {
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

    private final void executePushAction(Intent intent) {
        String stringExtra = intent.getStringExtra(PushTemplateConstants.TrackingKeys.ACTION_URI);
        if (stringExtra == null || stringExtra.length() == 0) {
            openApplication(intent.getExtras());
        } else {
            openUri(stringExtra, intent.getExtras());
        }
        String stringExtra2 = intent.getStringExtra(PushTemplateConstants.PushPayloadKeys.STICKY);
        boolean z = stringExtra2 != null ? Boolean.parseBoolean(stringExtra2) : false;
        String stringExtra3 = intent.getStringExtra(PushTemplateConstants.PushPayloadKeys.TAG);
        if (z) {
            Log.trace("CampaignClassicExtension", this.SELF_TAG, "the sticky notification setting is true, will not remove the notification with tag " + stringExtra3 + '.', new Object[0]);
            return;
        }
        Context applicationContext = ServiceProvider.getInstance().getAppContextService().getApplicationContext();
        if (applicationContext == null) {
            return;
        }
        NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(applicationContext);
        Intrinsics.checkNotNullExpressionValue(notificationManagerCompatFrom, "from(context)");
        if (stringExtra3 == null || stringExtra3.length() == 0) {
            Log.warning("CampaignClassicExtension", this.SELF_TAG, "the sticky notification setting is false but the tag is null or empty, default to removing all displayed notifications for " + getApplication().getPackageName(), new Object[0]);
            return;
        }
        Log.trace("CampaignClassicExtension", this.SELF_TAG, "the sticky notification setting is false, removing notification with tag " + stringExtra3, new Object[0]);
        notificationManagerCompatFrom.cancel(stringExtra3.hashCode());
    }

    private final void openApplication(Bundle intentExtras) {
        Intent launchIntentForPackage;
        Activity currentActivity = ServiceProvider.getInstance().getAppContextService().getCurrentActivity();
        if (currentActivity != null) {
            launchIntentForPackage = new Intent(currentActivity, currentActivity.getClass());
        } else {
            Log.debug("CampaignClassicExtension", this.SELF_TAG, "There is no active activity. Starting the launcher Activity.", new Object[0]);
            launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        }
        if (launchIntentForPackage != null) {
            launchIntentForPackage.setFlags(603979776);
            if (intentExtras != null) {
                launchIntentForPackage.putExtras(intentExtras);
            }
            startActivity(launchIntentForPackage);
            return;
        }
        Log.warning("CampaignClassicExtension", this.SELF_TAG, "Unable to create an intent to open the application from the notification interaction.", new Object[0]);
    }

    private final void openUri(String uri, Bundle intentExtras) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(uri));
            intent.setFlags(603979776);
            if (intentExtras != null) {
                intent.putExtras(intentExtras);
            }
            startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Log.warning("CampaignClassicExtension", this.SELF_TAG, "Unable to open the URI from the notification interaction. URI: " + uri, new Object[0]);
        }
    }
}
