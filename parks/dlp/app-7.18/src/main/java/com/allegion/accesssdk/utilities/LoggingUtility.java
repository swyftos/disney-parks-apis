package com.allegion.accesssdk.utilities;

import com.allegion.logging.AlLog;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/allegion/accesssdk/utilities/LoggingUtility;", "", "()V", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class LoggingUtility {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmStatic
    @JvmOverloads
    public static final void logMethodEntry(@NotNull String str) {
        INSTANCE.logMethodEntry(str);
    }

    @JvmStatic
    @JvmOverloads
    public static final void logMethodEntry(@NotNull String str, @NotNull Map<String, String> map) {
        INSTANCE.logMethodEntry(str, map);
    }

    @JvmStatic
    @JvmOverloads
    public static final void logMethodExit(@NotNull String str) {
        INSTANCE.logMethodExit(str);
    }

    @JvmStatic
    @JvmOverloads
    public static final void logMethodExit(@NotNull String str, @NotNull String str2) {
        INSTANCE.logMethodExit(str, str2);
    }

    @JvmStatic
    @JvmOverloads
    public static final void logMethodExit(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        INSTANCE.logMethodExit(str, str2, str3);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bH\u0007J$\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u0006H\u0007¨\u0006\f"}, d2 = {"Lcom/allegion/accesssdk/utilities/LoggingUtility$Companion;", "", "()V", "logMethodEntry", "", "methodName", "", "passParams", "", "logMethodExit", "returnResult", "additionalInformation", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLoggingUtility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoggingUtility.kt\ncom/allegion/accesssdk/utilities/LoggingUtility$Companion\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,49:1\n215#2,2:50\n*S KotlinDebug\n*F\n+ 1 LoggingUtility.kt\ncom/allegion/accesssdk/utilities/LoggingUtility$Companion\n*L\n20#1:50,2\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        public final void logMethodEntry(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "methodName");
            logMethodEntry$default(this, str, null, 2, null);
        }

        @JvmStatic
        @JvmOverloads
        public final void logMethodExit(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "methodName");
            logMethodExit$default(this, str, null, null, 6, null);
        }

        @JvmStatic
        @JvmOverloads
        public final void logMethodExit(@NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(str, "methodName");
            Intrinsics.checkNotNullParameter(str2, "returnResult");
            logMethodExit$default(this, str, str2, null, 4, null);
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void logMethodEntry$default(Companion companion, String str, Map map, int i, Object obj) {
            if ((i & 2) != 0) {
                map = MapsKt.emptyMap();
            }
            companion.logMethodEntry(str, map);
        }

        @JvmStatic
        @JvmOverloads
        public final void logMethodEntry(@NotNull String methodName, @NotNull Map<String, String> passParams) {
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            Intrinsics.checkNotNullParameter(passParams, "passParams");
            AlLog.i("Entering: " + methodName, new Object[0]);
            if (passParams.isEmpty()) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("With Params:");
            for (Map.Entry<String, String> entry : passParams.entrySet()) {
                sb.append(" ");
                sb.append(entry.getKey());
                sb.append(":[");
                sb.append(entry.getValue());
                sb.append("]");
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            AlLog.d(string, new Object[0]);
        }

        public static /* synthetic */ void logMethodExit$default(Companion companion, String str, String str2, String str3, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = "";
            }
            if ((i & 4) != 0) {
                str3 = "";
            }
            companion.logMethodExit(str, str2, str3);
        }

        @JvmStatic
        @JvmOverloads
        public final void logMethodExit(@NotNull String methodName, @NotNull String returnResult, @NotNull String additionalInformation) {
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            Intrinsics.checkNotNullParameter(returnResult, "returnResult");
            Intrinsics.checkNotNullParameter(additionalInformation, "additionalInformation");
            StringBuilder sb = new StringBuilder();
            sb.append("Exiting: " + methodName);
            if (additionalInformation.length() > 0) {
                sb.append(", additional information: " + additionalInformation);
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            AlLog.i(string, new Object[0]);
            if (returnResult.length() > 0) {
                AlLog.d("Returning Result: " + returnResult, new Object[0]);
            }
        }
    }
}
