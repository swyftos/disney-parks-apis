package com.disney.wdpro.fnb.commons.geolocation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.disney.wdpro.fnb.commons.geolocation.model.LocationValidatorParams;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/LocationValidatorActivity;", "Landroidx/appcompat/app/d;", "<init>", "()V", "Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", "params", "", "g1", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lpq/a;", "binding", "Lpq/a;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", "Lqq/d;", "locationValidatorSubComponent", "Lqq/d;", "f1", "()Lqq/d;", "h1", "(Lqq/d;)V", "Companion", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class LocationValidatorActivity extends androidx.appcompat.app.d implements TraceFieldInterface {
    public Trace _nr_trace;
    private pq.a binding;
    public qq.d locationValidatorSubComponent;

    @Nullable
    private LocationValidatorParams params;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.geolocation.LocationValidatorActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/LocationValidatorActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", "locationValidatorParams", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;)Landroid/content/Intent;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent a(@NotNull Context context, @NotNull LocationValidatorParams locationValidatorParams) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(locationValidatorParams, "locationValidatorParams");
            Intent intent = new Intent(context, (Class<?>) LocationValidatorActivity.class);
            intent.putExtra("aligator_extra_activity_type", (Serializable) com.disney.wdpro.aligator.d.STACK);
            intent.putExtra(j.LOCATION_VALIDATOR_PARAMS, locationValidatorParams);
            return intent;
        }

        private Companion() {
        }
    }

    private final void g1(LocationValidatorParams params) {
        getSupportFragmentManager().r().v(com.disney.wdpro.fnb.commons.f.fragment_container, j.INSTANCE.a(params)).k();
    }

    @NotNull
    public final qq.d f1() {
        qq.d dVar = this.locationValidatorSubComponent;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("locationValidatorSubComponent");
        return null;
    }

    public final void h1(@NotNull qq.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "<set-?>");
        this.locationValidatorSubComponent = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("LocationValidatorActivity");
        pq.a aVar = null;
        try {
            TraceMachine.enterMethod(this._nr_trace, "LocationValidatorActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "LocationValidatorActivity#onCreate", null);
        }
        Bundle extras = getIntent().getExtras();
        LocationValidatorParams locationValidatorParams = extras != null ? (LocationValidatorParams) extras.getParcelable(j.LOCATION_VALIDATOR_PARAMS) : null;
        this.params = locationValidatorParams;
        if (locationValidatorParams != null && locationValidatorParams.getTransparentActivity()) {
            setTheme(com.disney.wdpro.fnb.commons.i.AndroidFnbCommons_ActivityNoAnimation_Transparent);
        }
        super/*androidx.fragment.app.r*/.onCreate(savedInstanceState);
        Object applicationContext = getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type com.disney.wdpro.fnb.commons.di.FnbCommonsComponentProvider");
        h1(((qq.c) applicationContext).k().b());
        f1().a(new l());
        f1().c(this);
        pq.a aVarC = pq.a.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(aVarC, "inflate(...)");
        this.binding = aVarC;
        if (aVarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            aVarC = null;
        }
        setContentView(aVarC.getRoot());
        LocationValidatorParams locationValidatorParams2 = this.params;
        if (locationValidatorParams2 != null && locationValidatorParams2.getTransparentActivity()) {
            pq.a aVar2 = this.binding;
            if (aVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                aVar = aVar2;
            }
            aVar.fragmentContainer.setBackgroundColor(0);
        }
        LocationValidatorParams locationValidatorParams3 = this.params;
        if (locationValidatorParams3 != null) {
            g1(locationValidatorParams3);
        }
        TraceMachine.exitMethod();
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
