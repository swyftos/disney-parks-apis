package com.disney.ix.sdk.api.core;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Guest;
import com.disney.ix.sdk.api.core.ApiResponsePayload;
import com.disney.ix.sdk.api.core.exception.IxExceptionResponse;
import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.Serializable;

/* JADX INFO: compiled from: ApiResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u0017*\f\b\u0000\u0010\u0002 \u0001*\u0004\u0018\u00010\u00012\u00020\u0003:\u0003\u0017\u0018\u0019B+\b\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00018\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000e\u0082\u0001\u0002\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/ix/sdk/api/core/ApiResponse;", "Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", "T", "", "", "success", "", "requestId", "command", Guest.DATA, "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lcom/disney/ix/sdk/api/core/ApiResponsePayload;)V", "Z", "getSuccess", "()Z", "Ljava/lang/String;", "getRequestId", "()Ljava/lang/String;", "getCommand", "Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", "getData", "()Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", "isSuccess", "Companion", "Fail", "Success", "Lcom/disney/ix/sdk/api/core/ApiResponse$Fail;", "Lcom/disney/ix/sdk/api/core/ApiResponse$Success;", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Serializable
public abstract class ApiResponse<T extends ApiResponsePayload> {
    private final String command;
    private final T data;
    private final String requestId;
    private final boolean success;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new Function0<KSerializer<Object>>() { // from class: com.disney.ix.sdk.api.core.ApiResponse.Companion.1
        public final KSerializer<Object> invoke() {
            return new SealedClassSerializer("com.disney.ix.sdk.api.core.ApiResponse", Reflection.getOrCreateKotlinClass(ApiResponse.class), new KClass[0], new KSerializer[0], new Annotation[0]);
        }
    });

    public /* synthetic */ ApiResponse(boolean z, String str, String str2, ApiResponsePayload apiResponsePayload, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, str, str2, apiResponsePayload);
    }

    /* JADX INFO: compiled from: ApiResponse.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J)\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00060\u00050\u0004\"\u0004\b\u0001\u0010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00060\u0004HÆ\u0001¨\u0006\b"}, d2 = {"Lcom/disney/ix/sdk/api/core/ApiResponse$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/disney/ix/sdk/api/core/ApiResponse;", "T0", "typeSerial0", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) ApiResponse.$cachedSerializer$delegate.getValue();
        }

        public final <T0> KSerializer<ApiResponse<T0>> serializer(KSerializer<T0> typeSerial0) {
            Intrinsics.checkNotNullParameter(typeSerial0, "typeSerial0");
            return get$cachedSerializer();
        }
    }

    private ApiResponse(boolean z, String str, String str2, T t) {
        this.success = z;
        this.requestId = str;
        this.command = str2;
        this.data = t;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getCommand() {
        return this.command;
    }

    public final T getData() {
        return this.data;
    }

    /* JADX INFO: compiled from: ApiResponse.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00018\u0001¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/ix/sdk/api/core/ApiResponse$Success;", "T", "Lcom/disney/ix/sdk/api/core/ApiResponsePayload;", "Lcom/disney/ix/sdk/api/core/ApiResponse;", "requestId", "", "command", Guest.DATA, "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/ix/sdk/api/core/ApiResponsePayload;)V", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Success<T extends ApiResponsePayload> extends ApiResponse<T> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(String str, String str2, T t) {
            super(true, str, str2, t, null);
            Intrinsics.checkNotNullParameter(str, "requestId");
            Intrinsics.checkNotNullParameter(str2, "command");
        }
    }

    /* JADX INFO: compiled from: ApiResponse.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/ix/sdk/api/core/ApiResponse$Fail;", "Lcom/disney/ix/sdk/api/core/ApiResponse;", "Lcom/disney/ix/sdk/api/core/exception/IxExceptionResponse;", "requestId", "", "command", Guest.DATA, "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/ix/sdk/api/core/exception/IxExceptionResponse;)V", "ix-container-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Fail extends ApiResponse<IxExceptionResponse> {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Fail(String str, String str2, IxExceptionResponse ixExceptionResponse) {
            super(false, str, str2, ixExceptionResponse, null);
            Intrinsics.checkNotNullParameter(str, "requestId");
            Intrinsics.checkNotNullParameter(str2, "command");
            Intrinsics.checkNotNullParameter(ixExceptionResponse, Guest.DATA);
        }
    }

    public final boolean isSuccess() {
        return !(this instanceof Fail);
    }
}
