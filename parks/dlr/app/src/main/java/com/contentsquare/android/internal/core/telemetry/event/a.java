package com.contentsquare.android.internal.core.telemetry.event;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Serializable
public interface a {

    @NotNull
    public static final C0125a Companion = C0125a.a;

    /* JADX INFO: renamed from: com.contentsquare.android.internal.core.telemetry.event.a$a, reason: collision with other inner class name */
    public static final class C0125a {
        public static final /* synthetic */ C0125a a = new C0125a();

        @NotNull
        public final KSerializer<a> serializer() {
            return new SealedClassSerializer("com.contentsquare.android.internal.core.telemetry.event.TelemetryEvent", Reflection.getOrCreateKotlinClass(a.class), new KClass[]{Reflection.getOrCreateKotlinClass(ApiUsageEvent.class), Reflection.getOrCreateKotlinClass(AppLifeCycleEvent.class), Reflection.getOrCreateKotlinClass(CustomEvent.class)}, new KSerializer[]{ApiUsageEvent$$serializer.INSTANCE, AppLifeCycleEvent$$serializer.INSTANCE, CustomEvent$$serializer.INSTANCE}, new Annotation[0]);
        }
    }

    void a(@NotNull JSONObject jSONObject);

    @NotNull
    a b(@NotNull a aVar);

    @NotNull
    String getKey();
}
