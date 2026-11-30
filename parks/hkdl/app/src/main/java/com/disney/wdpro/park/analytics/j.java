package com.disney.wdpro.park.analytics;

import android.app.Application;
import android.content.Context;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveConfiguration;
import apptentive.com.android.feedback.EngagementCallback;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/park/analytics/j;", "Lcom/disney/wdpro/park/analytics/n;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lqm/n;", "crashHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/n;Lqm/n;)V", "Landroid/app/Application;", "application", "", "a", "(Landroid/app/Application;)V", "", "key", "value", "e", "(Ljava/lang/String;Ljava/lang/String;)V", "d", "(Ljava/lang/String;)V", "action", "", "", "customData", "c", "(Ljava/lang/String;Ljava/util/Map;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/commons/n;", "Lqm/n;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class j implements n {
    private final Context context;
    private final qm.n crashHelper;
    private final com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public j(Context context, com.disney.wdpro.commons.n nVar, qm.n nVar2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(nVar2, "crashHelper");
        this.context = context;
        this.parkAppConfiguration = nVar;
        this.crashHelper = nVar2;
    }

    @Override // com.disney.wdpro.park.analytics.n
    public void a(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        y20.a aVarA = this.parkAppConfiguration.a();
        Intrinsics.checkNotNull(aVarA, "null cannot be cast to non-null type com.disney.wdpro.park.settings.ApptentiveBuildConfig");
        y20.a aVar = aVarA;
        LogInstrumentation.i("buildVariantConfig", aVar.c());
        System.out.println((Object) ("buildVariantConfig: " + aVar.c()));
        if (aVar.a().length() == 0) {
            this.crashHelper.recordHandledException(new NullPointerException("apptentiveConfig.getAppTemptiveKey() is null, class " + j.class.getName()));
            return;
        }
        if (aVar.b().length() != 0) {
            ApptentiveConfiguration apptentiveConfiguration = new ApptentiveConfiguration(aVar.a(), aVar.b());
            StringsKt.takeLast(aVar.a(), 4);
            if (this.parkAppConfiguration.j()) {
                apptentiveConfiguration.setShouldEncryptStorage(true);
            }
            Apptentive.register$default(Apptentive.INSTANCE, application, apptentiveConfiguration, (Function1) null, 4, (Object) null);
            return;
        }
        this.crashHelper.recordHandledException(new NullPointerException("apptentiveConfig.getAppTemptiveSignature() is null, class " + j.class.getName()));
    }

    @Override // com.disney.wdpro.park.analytics.n
    public void c(String action, Map<String, ? extends Object> customData) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(customData, "customData");
        Apptentive.engage(action, customData, (EngagementCallback) null);
    }

    @Override // com.disney.wdpro.park.analytics.n
    public void d(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Apptentive.removeCustomPersonData(key);
    }

    @Override // com.disney.wdpro.park.analytics.n
    public void e(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Apptentive.addCustomPersonData(key, value);
    }
}
