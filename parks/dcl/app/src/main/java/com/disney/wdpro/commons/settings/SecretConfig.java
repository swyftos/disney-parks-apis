package com.disney.wdpro.commons.settings;

import android.content.Context;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.commons.R$string;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.twilio.voice.EventGroupType;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SecretConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u0000 \u00192\u00020\u0001:\u0002\u0019\u001aB\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u00020\u000e8\u0012@\u0012X\u0092\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R*\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\r\"\u0004\b\u0014\u0010\u0015R*\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/commons/settings/SecretConfig;", "", "Landroid/content/Context;", "context", "", "preferencesName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/lang/String;", "getPreferencesName", "()Ljava/lang/String;", "Lcom/disney/wdpro/commons/settings/SecretConfig$Log;", AssuranceConstants.AssuranceEventType.LOG, "Lcom/disney/wdpro/commons/settings/SecretConfig$Log;", "value", "selectedEnvironment", "getSelectedEnvironment", "setSelectedEnvironment", "(Ljava/lang/String;)V", "localCouchbaseUrl", "getLocalCouchbaseUrl", "setLocalCouchbaseUrl", "Companion", "Log", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
public class SecretConfig {
    private final transient Context context;
    private String localCouchbaseUrl;
    private Log log;
    private final transient String preferencesName;
    private String selectedEnvironment;

    /* JADX INFO: compiled from: SecretConfig.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/commons/settings/SecretConfig$Log;", "", "<init>", "()V", "android-ref-commons_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class Log {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public SecretConfig(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @JvmOverloads
    public SecretConfig(Context context, String preferencesName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preferencesName, "preferencesName");
        this.context = context;
        this.preferencesName = preferencesName;
        this.log = new Log();
        this.selectedEnvironment = "";
        String string = getContext().getString(R$string.default_couchbase_url);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.string.default_couchbase_url)");
        this.localCouchbaseUrl = string;
    }

    public Context getContext() {
        return this.context;
    }

    public /* synthetic */ SecretConfig(Context context, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? EventGroupType.SETTINGS_GROUP : str);
    }
}
