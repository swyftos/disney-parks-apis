package com.disney.wdpro.mblecore.services;

import android.content.SharedPreferences;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppLifecycleObserver.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u0000 $2\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010RR\u0010\u0017\u001a2\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\b0\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/disney/wdpro/mblecore/services/AppLifecycleObserver;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroid/content/SharedPreferences;", "sharedPreferences", "<init>", "(Landroid/content/SharedPreferences;)V", "", "process", "", "validateServiceProcess", "(Ljava/lang/String;)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "onResume", "(Landroidx/lifecycle/LifecycleOwner;)V", "onStop", "Landroid/content/SharedPreferences;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "advertiseAction", "requestCode", "actionService", "Lkotlin/jvm/functions/Function2;", "getActionService", "()Lkotlin/jvm/functions/Function2;", "setActionService", "(Lkotlin/jvm/functions/Function2;)V", "", "alreadyServiceStarted", "Z", "getAlreadyServiceStarted", "()Z", "setAlreadyServiceStarted", "(Z)V", "Companion", "magic-ble-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class AppLifecycleObserver implements DefaultLifecycleObserver {
    private Function2<? super Integer, ? super Integer, Unit> actionService;
    private boolean alreadyServiceStarted;
    private final SharedPreferences sharedPreferences;

    public AppLifecycleObserver(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.sharedPreferences = sharedPreferences;
        this.actionService = new Function2() { // from class: com.disney.wdpro.mblecore.services.AppLifecycleObserver$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return AppLifecycleObserver.actionService$lambda$0(((Integer) obj).intValue(), ((Integer) obj2).intValue());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit actionService$lambda$0(int i, int i2) {
        return Unit.INSTANCE;
    }

    public final void setActionService(Function2<? super Integer, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "<set-?>");
        this.actionService = function2;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onResume(owner);
        validateServiceProcess(AnalyticsConstants.APP_STATE_FOREGROUND);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onStop(owner);
        validateServiceProcess("background");
    }

    private final void validateServiceProcess(String process) {
        String string = this.sharedPreferences.getString("SERVICE_STATE", "NONE");
        if (Intrinsics.areEqual(string, "NONE")) {
            return;
        }
        int i = this.sharedPreferences.getInt("SERVICE_ACTION_VALUE", -1);
        if (string != null) {
            int i2 = this.sharedPreferences.getInt("SERVICE_ACTION_REQUEST_CODE", -1);
            if (MbleAdvertiserService.AdvertisingServiceState.INSTANCE.getName(string) == MbleAdvertiserService.AdvertisingServiceState.STOPPED && i2 != -1) {
                this.actionService.invoke(Integer.valueOf(i), Integer.valueOf(i2));
            }
        }
        if (this.alreadyServiceStarted) {
            LogInstrumentation.d("MbleAdvertiserService", "App " + process + " - Start Advertising advertiseAction: " + this.sharedPreferences.getInt("SERVICE_ACTION_VALUE", -1) + ", requestCode: " + this.sharedPreferences.getInt("SERVICE_ACTION_REQUEST_CODE", -1));
            return;
        }
        this.alreadyServiceStarted = true;
    }
}
