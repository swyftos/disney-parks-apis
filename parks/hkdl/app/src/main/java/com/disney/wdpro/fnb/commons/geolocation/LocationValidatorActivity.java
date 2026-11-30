package com.disney.wdpro.fnb.commons.geolocation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.d;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.fnb.commons.geolocation.model.LocationValidatorParams;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import pu.g;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/LocationValidatorActivity;", "Landroidx/appcompat/app/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", UXProxyConstants.FlowControl.PARAMS_KEY, "Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", "Companion", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class LocationValidatorActivity extends d implements TraceFieldInterface {
    public Trace _nr_trace;
    private LocationValidatorParams params;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.geolocation.LocationValidatorActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/LocationValidatorActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", "locationValidatorParams", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;)Landroid/content/Intent;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, LocationValidatorParams locationValidatorParams) {
            Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
            Intrinsics.checkNotNullParameter(locationValidatorParams, "locationValidatorParams");
            Intent intent = new Intent(context, (Class<?>) LocationValidatorActivity.class);
            intent.putExtra("aligator_extra_activity_type", com.disney.wdpro.aligator.d.STACK);
            intent.putExtra("LOCATION_VALIDATOR_PARAMS", locationValidatorParams);
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("LocationValidatorActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "LocationValidatorActivity#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "LocationValidatorActivity#onCreate", (ArrayList) null);
        }
        Bundle extras = getIntent().getExtras();
        LocationValidatorParams locationValidatorParams = extras != null ? (LocationValidatorParams) extras.getParcelable("LOCATION_VALIDATOR_PARAMS") : null;
        this.params = locationValidatorParams;
        if (locationValidatorParams != null && locationValidatorParams.getTransparentActivity()) {
            setTheme(g.AndroidFnbCommons_ActivityNoAnimation_Transparent);
        }
        super/*androidx.fragment.app.r*/.onCreate(savedInstanceState);
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.fnb.commons.di.FnbCommonsComponentProvider");
        ((ev.b) applicationContext).a();
        throw null;
    }

    protected void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    protected void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped();
    }
}
