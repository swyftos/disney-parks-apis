package com.contentsquare.android.internal.core.logmonitor.processing;

import ak.rm;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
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

/* JADX INFO: loaded from: classes13.dex */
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

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = ResidentOffersDataFactory.EMPTY_STRING, imports = {}))
    public LogContext(int i, String str, JsonElement jsonElement, @SerialName("screen_name") String str2, @SerialName("screen_url") String str3) {
        int i2 = i & 1;
        String str4 = ResidentOffersDataFactory.EMPTY_STRING;
        if (i2 == 0) {
            this.a = ResidentOffersDataFactory.EMPTY_STRING;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = jsonElement;
        }
        if ((i & 4) == 0) {
            this.c = ResidentOffersDataFactory.EMPTY_STRING;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = ResidentOffersDataFactory.EMPTY_STRING;
        } else {
            this.d = str3;
        }
        b bVarI = b.i();
        if (bVarI != null) {
            String str5 = ((rm) bVarI.h()).e;
            this.c = str5 == null ? ResidentOffersDataFactory.EMPTY_STRING : str5;
            String str6 = ((rm) bVarI.h()).d;
            this.d = str6 != null ? str6 : str4;
        }
    }

    public LogContext(@NotNull String str, @Nullable JsonElement jsonElement) {
        Intrinsics.checkNotNullParameter(str, "description");
        this.a = str;
        this.b = jsonElement;
        String str2 = ResidentOffersDataFactory.EMPTY_STRING;
        this.c = ResidentOffersDataFactory.EMPTY_STRING;
        this.d = ResidentOffersDataFactory.EMPTY_STRING;
        b bVarI = b.i();
        if (bVarI != null) {
            String str3 = ((rm) bVarI.h()).e;
            this.c = str3 == null ? ResidentOffersDataFactory.EMPTY_STRING : str3;
            String str4 = ((rm) bVarI.h()).d;
            this.d = str4 != null ? str4 : str2;
        }
    }

    public LogContext() {
        this(ResidentOffersDataFactory.EMPTY_STRING, null);
    }
}
