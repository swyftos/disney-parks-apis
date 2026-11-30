package com.contentsquare.android.internal.core.telemetry.event;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Serializable
public final class AppLifeCycleEvent implements com.contentsquare.android.internal.core.telemetry.event.a {
    public static final a Companion = new a();
    public final String a;
    public final long b;

    public static final class a {
        public final KSerializer<AppLifeCycleEvent> serializer() {
            return AppLifeCycleEvent$$serializer.INSTANCE;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public AppLifeCycleEvent(int i, String str, long j) {
        if (3 != (i & 3)) {
            AppLifeCycleEvent$$serializer.INSTANCE.getClass();
            PluginExceptionsKt.throwMissingFieldException(i, 3, AppLifeCycleEvent$$serializer.a);
        }
        this.a = str;
        this.b = j;
    }

    @Override // com.contentsquare.android.internal.core.telemetry.event.a
    public final void a(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        jSONObject.put(this.a, this.b);
    }

    @Override // com.contentsquare.android.internal.core.telemetry.event.a
    public final com.contentsquare.android.internal.core.telemetry.event.a b(com.contentsquare.android.internal.core.telemetry.event.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "other");
        return aVar instanceof AppLifeCycleEvent ? new AppLifeCycleEvent(this.a, this.b + ((AppLifeCycleEvent) aVar).b) : this;
    }

    @Override // com.contentsquare.android.internal.core.telemetry.event.a
    public final String getKey() {
        return this.a;
    }

    public AppLifeCycleEvent(String str, long j) {
        Intrinsics.checkNotNullParameter(str, "key");
        this.a = str;
        this.b = j;
    }
}
