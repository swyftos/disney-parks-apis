package com.disney.wdpro.commons.settings;

import android.content.Context;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.config.UniversalCheckoutConstants;
import com.google.gson.InstanceCreator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes35.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0015\b\u0007\u0018\u0000 )*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001*B-\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\n\u0010\u000bB?\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0017\u0010 \u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010(\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/disney/wdpro/commons/settings/b;", "", "T", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/commons/settings/f;", "secretConfig", "", "", "environmentsMap", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/settings/f;Ljava/util/Map;)V", "Ljava/lang/Class;", "envClass", "Lcom/google/gson/InstanceCreator;", "instanceCreator", "jsonEnvContent", "(Landroid/content/Context;Lcom/disney/wdpro/commons/settings/f;Ljava/lang/Class;Lcom/google/gson/InstanceCreator;Ljava/lang/String;)V", "newEnvironment", "", "b", "(Ljava/lang/String;)V", "", "d", "()Ljava/util/Set;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Lcom/disney/wdpro/commons/settings/f;", "getSecretConfig", "()Lcom/disney/wdpro/commons/settings/f;", "Ljava/util/Map;", UniversalCheckoutConstants.ANALYTICS_ENVIRONMENT, "Ljava/lang/Object;", "e", "()Ljava/lang/Object;", "environmentName$delegate", "Lkotlin/Lazy;", "f", "()Ljava/lang/String;", "environmentName", "Companion", "a", "android-ref-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b<T> {

    @NotNull
    public static final String PRODUCTION_ENVIRONMENT = "production";

    @NotNull
    private final Context context;

    @NotNull
    private final T environment;

    /* JADX INFO: renamed from: environmentName$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy environmentName;

    @NotNull
    private Map<String, ? extends T> environmentsMap;

    @NotNull
    private final f secretConfig;

    private b(Context context, f fVar, Map<String, ? extends T> map) {
        this.context = context;
        this.secretConfig = fVar;
        this.environmentsMap = map;
        T t = map.get(fVar.getSelectedEnvironment());
        Intrinsics.checkNotNull(t);
        this.environment = t;
        this.environmentName = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.commons.settings.a
            public final Object invoke() {
                return b.c(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String c(b bVar) {
        return bVar.secretConfig.getSelectedEnvironment();
    }

    public final void b(@NotNull String newEnvironment) {
        Intrinsics.checkNotNullParameter(newEnvironment, "newEnvironment");
        if (!this.environmentsMap.containsKey(newEnvironment)) {
            throw new IllegalArgumentException("Selected environment does not exist");
        }
        this.secretConfig.setSelectedEnvironment(newEnvironment);
    }

    @NotNull
    public final Set<String> d() {
        return this.environmentsMap.keySet();
    }

    @NotNull
    public final T e() {
        return this.environment;
    }

    @NotNull
    public final String f() {
        return (String) this.environmentName.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(@NotNull Context context, @NotNull f fVar, @NotNull Class<T> cls, @Nullable InstanceCreator<T> instanceCreator, @NotNull String str) {
        this(context, fVar, EnvironmentFactory.INSTANCE.b(cls, instanceCreator, str, fVar));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fVar, "secretConfig");
        Intrinsics.checkNotNullParameter(cls, "envClass");
        Intrinsics.checkNotNullParameter(str, "jsonEnvContent");
    }
}
