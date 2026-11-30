package com.disney.wdpro.park.analytics;

import android.app.Application;
import android.content.Context;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.ApptentiveConfiguration;
import apptentive.com.android.feedback.EngagementCallback;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/park/analytics/j;", "Lcom/disney/wdpro/park/analytics/n;", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/analytics/o;)V", "Landroid/app/Application;", "application", "", "a", "(Landroid/app/Application;)V", "", "key", "value", "d", "(Ljava/lang/String;Ljava/lang/String;)V", "b", "(Ljava/lang/String;)V", "action", "", "", "customData", "c", "(Ljava/lang/String;Ljava/util/Map;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/analytics/o;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class j implements n {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final com.disney.wdpro.analytics.o crashHelper;

    @NotNull
    private final com.disney.wdpro.commons.n parkAppConfiguration;

    @Inject
    public j(@NotNull Context context, @NotNull com.disney.wdpro.commons.n nVar, @NotNull com.disney.wdpro.analytics.o oVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.context = context;
        this.parkAppConfiguration = nVar;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.park.analytics.n
    public void a(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        com.disney.wdpro.park.settings.a aVarA = this.parkAppConfiguration.a();
        Intrinsics.checkNotNull(aVarA, "null cannot be cast to non-null type com.disney.wdpro.park.settings.ApptentiveBuildConfig");
        com.disney.wdpro.park.settings.a aVar = aVarA;
        LogInstrumentation.i("buildVariantConfig", aVar.getBuildVariantVersion());
        System.out.println((Object) ("buildVariantConfig: " + aVar.getBuildVariantVersion()));
        if (aVar.getAppTemptiveKey().length() == 0) {
            this.crashHelper.recordHandledException(new NullPointerException("apptentiveConfig.getAppTemptiveKey() is null, class " + j.class.getName()));
            return;
        }
        if (aVar.getAppTemptiveSignature().length() != 0) {
            ApptentiveConfiguration apptentiveConfiguration = new ApptentiveConfiguration(aVar.getAppTemptiveKey(), aVar.getAppTemptiveSignature());
            StringsKt.takeLast(aVar.getAppTemptiveKey(), 4);
            if (this.parkAppConfiguration.j()) {
                apptentiveConfiguration.setShouldEncryptStorage(true);
            }
            Apptentive.register$default(Apptentive.INSTANCE, application, apptentiveConfiguration, (Function1) null, 4, (Object) null);
            return;
        }
        this.crashHelper.recordHandledException(new NullPointerException("apptentiveConfig.getAppTemptiveSignature() is null, class " + j.class.getName()));
    }

    @Override // com.disney.wdpro.park.analytics.n
    public void b(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Apptentive.removeCustomPersonData(key);
    }

    @Override // com.disney.wdpro.park.analytics.n
    public void c(@NotNull String action, @NotNull Map<String, ? extends Object> customData) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(customData, "customData");
        Apptentive.engage(action, customData, (EngagementCallback) null);
    }

    @Override // com.disney.wdpro.park.analytics.n
    public void d(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Apptentive.addCustomPersonData(key, value);
    }
}
