package com.disney.wdpro.commons.settings;

import android.content.Context;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.commons.Mockable;
import com.disney.wdpro.commons.R;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppSettings.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Mockable
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\b\u0017\u0018\u0000 $*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u0001$B/\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\b\b\u0003\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bB-\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eB+\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0002\u0010\u0011J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\rH\u0016J\u000e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\r0#H\u0016R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\r8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u00000\u0010X\u0092\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006%"}, d2 = {"Lcom/disney/wdpro/commons/settings/AppSettings;", "T", "", "context", "Landroid/content/Context;", "secretConfig", "Lcom/disney/wdpro/commons/settings/SecretConfig;", "envClass", "Ljava/lang/Class;", "envFile", "", "(Landroid/content/Context;Lcom/disney/wdpro/commons/settings/SecretConfig;Ljava/lang/Class;I)V", "jsonEnvContent", "", "(Landroid/content/Context;Lcom/disney/wdpro/commons/settings/SecretConfig;Ljava/lang/Class;Ljava/lang/String;)V", "environmentsMap", "", "(Landroid/content/Context;Lcom/disney/wdpro/commons/settings/SecretConfig;Ljava/util/Map;)V", "getContext", "()Landroid/content/Context;", AssuranceConstants.DataStoreKeys.ENVIRONMENT, "getEnvironment", "()Ljava/lang/Object;", "Ljava/lang/Object;", "environmentName", "getEnvironmentName", "()Ljava/lang/String;", "environmentName$delegate", "Lkotlin/Lazy;", "getSecretConfig", "()Lcom/disney/wdpro/commons/settings/SecretConfig;", "changeEnvironment", "", "newEnvironment", "getAvailableEnvironments", "", "Companion", "android-ref-commons_release"}, k = 1, mv = {1, OTResponseCode.CORRUPTED_DATA_RESPONSE, 1}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public class AppSettings<T> {
    public static final String PRODUCTION_ENVIRONMENT = "production";
    private final Context context;
    private final T environment;

    /* JADX INFO: renamed from: environmentName$delegate, reason: from kotlin metadata */
    private final Lazy environmentName;
    private Map<String, ? extends T> environmentsMap;
    private final SecretConfig secretConfig;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppSettings(Context context, SecretConfig secretConfig, Class<T> cls) {
        this(context, secretConfig, cls, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(secretConfig, "secretConfig");
        Intrinsics.checkNotNullParameter(cls, "envClass");
    }

    private AppSettings(Context context, SecretConfig secretConfig, Map<String, ? extends T> map) {
        this.context = context;
        this.secretConfig = secretConfig;
        this.environmentsMap = map;
        T t = map.get(getSecretConfig().getSelectedEnvironment());
        Intrinsics.checkNotNull(t);
        this.environment = t;
        this.environmentName = LazyKt.lazy(new Function0<String>(this) { // from class: com.disney.wdpro.commons.settings.AppSettings$environmentName$2
            final /* synthetic */ AppSettings<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            public final String invoke() {
                return this.this$0.getSecretConfig().getSelectedEnvironment();
            }
        });
    }

    public Context getContext() {
        return this.context;
    }

    public SecretConfig getSecretConfig() {
        return this.secretConfig;
    }

    public T getEnvironment() {
        return this.environment;
    }

    public /* synthetic */ AppSettings(Context context, SecretConfig secretConfig, Class cls, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, secretConfig, cls, (i2 & 8) != 0 ? R.raw.environments : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppSettings(Context context, SecretConfig secretConfig, Class<T> cls, int i) {
        this(context, secretConfig, EnvironmentFactory.INSTANCE.create(context, cls, i, secretConfig));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(secretConfig, "secretConfig");
        Intrinsics.checkNotNullParameter(cls, "envClass");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AppSettings(Context context, SecretConfig secretConfig, Class<T> cls, String str) {
        this(context, secretConfig, EnvironmentFactory.INSTANCE.create(cls, str, secretConfig));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(secretConfig, "secretConfig");
        Intrinsics.checkNotNullParameter(cls, "envClass");
        Intrinsics.checkNotNullParameter(str, "jsonEnvContent");
    }

    public String getEnvironmentName() {
        return (String) this.environmentName.getValue();
    }

    public void changeEnvironment(String newEnvironment) {
        Intrinsics.checkNotNullParameter(newEnvironment, "newEnvironment");
        if (this.environmentsMap.containsKey(newEnvironment)) {
            getSecretConfig().setSelectedEnvironment(newEnvironment);
            return;
        }
        throw new IllegalArgumentException("Selected environment does not exist");
    }

    public Set<String> getAvailableEnvironments() {
        return this.environmentsMap.keySet();
    }
}
