package com.contentsquare.android.internal.core.logmonitor.processing;

import ak.rm;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.json.JsonElement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wj.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Serializable
public final class LogContext {

    @NotNull
    public static final a Companion = new a();

    @NotNull
    public final String a;

    @Nullable
    public final JsonElement b;

    @NotNull
    public final String c;

    @NotNull
    public final String d;

    public static final class a {
        @NotNull
        public final KSerializer<LogContext> serializer() {
            return LogContext$$serializer.INSTANCE;
        }
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public LogContext(int i, String str, JsonElement jsonElement, @SerialName("screen_name") String str2, @SerialName("screen_url") String str3) {
        if ((i & 1) == 0) {
            this.a = "";
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = jsonElement;
        }
        if ((i & 4) == 0) {
            this.c = "";
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = "";
        } else {
            this.d = str3;
        }
        b bVarI = b.i();
        if (bVarI != null) {
            String str4 = ((rm) bVarI.h()).e;
            this.c = str4 == null ? "" : str4;
            String str5 = ((rm) bVarI.h()).d;
            this.d = str5 != null ? str5 : "";
        }
    }

    public LogContext(@NotNull String str, @Nullable JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(str, "description");
        this.a = str;
        this.b = jsonElement;
        this.c = "";
        this.d = "";
        b bVarI = b.i();
        if (bVarI != null) {
            String str2 = ((rm) bVarI.h()).e;
            this.c = str2 == null ? "" : str2;
            String str3 = ((rm) bVarI.h()).d;
            this.d = str3 != null ? str3 : "";
        }
    }

    public LogContext() {
        this("", null);
    }
}
