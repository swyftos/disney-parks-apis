package com.contentsquare.android.internal.core.telemetry.event;

import ch.qos.logback.core.joran.action.Action;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
@Serializable
public final class AppLifeCycleEvent implements com.contentsquare.android.internal.core.telemetry.event.a {

    @NotNull
    public static final a Companion = new a();

    @NotNull
    public final String a;
    public final long b;

    public static final class a {
        @NotNull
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
    public final void a(@NotNull JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "jsonObject");
        jSONObject.put(this.a, this.b);
    }

    @Override // com.contentsquare.android.internal.core.telemetry.event.a
    @NotNull
    public final String getKey() {
        return this.a;
    }

    public AppLifeCycleEvent(@NotNull String str, long j) {
        Intrinsics.checkNotNullParameter(str, Action.KEY_ATTRIBUTE);
        this.a = str;
        this.b = j;
    }

    @Override // com.contentsquare.android.internal.core.telemetry.event.a
    @NotNull
    public final com.contentsquare.android.internal.core.telemetry.event.a a(@NotNull com.contentsquare.android.internal.core.telemetry.event.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "other");
        return aVar instanceof AppLifeCycleEvent ? new AppLifeCycleEvent(this.a, this.b + ((AppLifeCycleEvent) aVar).b) : this;
    }
}
