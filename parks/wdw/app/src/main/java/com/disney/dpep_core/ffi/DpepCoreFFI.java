package com.disney.dpep_core.ffi;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.n;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0012\u001a\u00020\u000b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/dpep_core/ffi/DpepCoreFFI;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "key", "Lcom/disney/dpep_core/ffi/DpepCoreFFI$FFIResult;", "configurationValue", "(Ljava/lang/String;)Lcom/disney/dpep_core/ffi/DpepCoreFFI$FFIResult;", "currentAppVersion", "()Lcom/disney/dpep_core/ffi/DpepCoreFFI$FFIResult;", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "remoteConfig", "Lcom/disney/wdpro/commons/n;", "parkAppConfig", C4Constants.LogDomain.DEFAULT, "initialize", "(Lcom/disney/wdpro/commons/config/RemoteConfiguration;Lcom/disney/wdpro/commons/n;)V", "remoteConfiguration", "Lcom/disney/wdpro/commons/config/RemoteConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/n;", "Lcom/google/gson/Gson;", "gson", "Lcom/google/gson/Gson;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "FFIResult", "dpep_core_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class DpepCoreFFI {

    @NotNull
    public static final DpepCoreFFI INSTANCE = new DpepCoreFFI();

    @NotNull
    private static final Gson gson = new Gson();

    @NotNull
    private static final AtomicBoolean isInitialized = new AtomicBoolean(false);
    private static n parkAppConfiguration;
    private static RemoteConfiguration remoteConfiguration;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/dpep_core/ffi/DpepCoreFFI$FFIResult;", C4Constants.LogDomain.DEFAULT, "data", C4Constants.LogDomain.DEFAULT, "errorMessage", UXProxyConstants.Telemetry.ERROR_CODE_KEY, "success", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getData", "()Ljava/lang/String;", "getErrorMessage", "getErrorCode", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "dpep_core_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* data */ class FFIResult {

        @Nullable
        private final String data;

        @Nullable
        private final String errorCode;

        @Nullable
        private final String errorMessage;
        private final boolean success;

        public FFIResult(@Nullable String str, @Nullable String str2, @Nullable String str3, boolean z) {
            this.data = str;
            this.errorMessage = str2;
            this.errorCode = str3;
            this.success = z;
        }

        public static /* synthetic */ FFIResult copy$default(FFIResult fFIResult, String str, String str2, String str3, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fFIResult.data;
            }
            if ((i & 2) != 0) {
                str2 = fFIResult.errorMessage;
            }
            if ((i & 4) != 0) {
                str3 = fFIResult.errorCode;
            }
            if ((i & 8) != 0) {
                z = fFIResult.success;
            }
            return fFIResult.copy(str, str2, str3, z);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getData() {
            return this.data;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getErrorCode() {
            return this.errorCode;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getSuccess() {
            return this.success;
        }

        @NotNull
        public final FFIResult copy(@Nullable String data, @Nullable String errorMessage, @Nullable String errorCode, boolean success) {
            return new FFIResult(data, errorMessage, errorCode, success);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FFIResult)) {
                return false;
            }
            FFIResult fFIResult = (FFIResult) other;
            return Intrinsics.areEqual(this.data, fFIResult.data) && Intrinsics.areEqual(this.errorMessage, fFIResult.errorMessage) && Intrinsics.areEqual(this.errorCode, fFIResult.errorCode) && this.success == fFIResult.success;
        }

        @Nullable
        public final String getData() {
            return this.data;
        }

        @Nullable
        public final String getErrorCode() {
            return this.errorCode;
        }

        @Nullable
        public final String getErrorMessage() {
            return this.errorMessage;
        }

        public final boolean getSuccess() {
            return this.success;
        }

        public int hashCode() {
            String str = this.data;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.errorMessage;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.errorCode;
            return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + Boolean.hashCode(this.success);
        }

        @NotNull
        public String toString() {
            return "FFIResult(data=" + this.data + ", errorMessage=" + this.errorMessage + ", errorCode=" + this.errorCode + ", success=" + this.success + ")";
        }
    }

    private DpepCoreFFI() {
    }

    @JvmStatic
    @NotNull
    public static final FFIResult configurationValue(@NotNull String key) {
        String json;
        Intrinsics.checkNotNullParameter(key, "key");
        if (!isInitialized.get()) {
            return new FFIResult(null, "DpepCoreFFI not initialized", InternalSDKError.ErrorCodeNames.NOT_INITIALIZED, false);
        }
        try {
            RemoteConfiguration remoteConfiguration2 = remoteConfiguration;
            if (remoteConfiguration2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("remoteConfiguration");
                remoteConfiguration2 = null;
            }
            Object asType = remoteConfiguration2.getAsType(key, Object.class);
            if (asType == null) {
                json = null;
            } else {
                Map mapMapOf = MapsKt.mapOf(TuplesKt.to("value", asType));
                Gson gson2 = gson;
                json = gson2 == null ? gson2.toJson(mapMapOf) : GsonInstrumentation.toJson(gson2, mapMapOf);
            }
            return new FFIResult(json, null, null, true);
        } catch (Exception e) {
            return new FFIResult(null, "Failed to get configuration: " + e.getMessage(), "CONFIG_ERROR", false);
        }
    }

    @JvmStatic
    @NotNull
    public static final FFIResult currentAppVersion() {
        if (!isInitialized.get()) {
            return new FFIResult(null, "DpepCoreFFI not initialized", InternalSDKError.ErrorCodeNames.NOT_INITIALIZED, false);
        }
        try {
            n nVar = parkAppConfiguration;
            if (nVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
                nVar = null;
            }
            return new FFIResult(nVar.f(), null, null, true);
        } catch (Exception e) {
            return new FFIResult(null, "Failed to get version: " + e.getMessage(), "VERSION_ERROR", false);
        }
    }

    public final void initialize(@NotNull RemoteConfiguration remoteConfig, @NotNull n parkAppConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(parkAppConfig, "parkAppConfig");
        remoteConfiguration = remoteConfig;
        parkAppConfiguration = parkAppConfig;
        isInitialized.set(true);
    }
}
