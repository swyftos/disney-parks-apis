package com.twilio.util;

import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.plugins.ResponseException;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.util.reflect.TypeInfoJvmKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KType;
import kotlin.reflect.TypesJVMKt;
import kotlin.text.StringsKt;
import kotlin.time.Duration;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: compiled from: InternalUtils.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0006\u0010\n\u001a\u00020\u0001\u001a\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f\u001a \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a \u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0013\u001a\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u0018\u001a\u00020\f\u001a+\u0010\u0019\u001a\u0002H\u001a\"\u0004\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u0002H\u001a0\u001b2\u0006\u0010\u001c\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010\u001f\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020 0\u001bH\u0086\b\u001a&\u0010!\u001a\u0002H\u001a\"\u0004\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u0002H\u001a0\"2\u0006\u0010#\u001a\u00020$H\u0086H¢\u0006\u0002\u0010%\u001a:\u0010!\u001a\u0002H\u001a\"\u0004\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u0002H\u001a0\"2\u0006\u0010#\u001a\u00020$2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020 0'H\u0086H¢\u0006\u0002\u0010)\u001a?\u0010*\u001a\u0002H\u001a\"\u0004\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u0002H\u001a0\"2\u0006\u0010#\u001a\u00020$2\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020 0'H\u0086\bø\u0001\u0001¢\u0006\u0002\u0010+\u001a\u0018\u0010,\u001a\b\u0012\u0004\u0012\u00020 0\"*\u00020-H\u0086\b¢\u0006\u0002\u0010.\u001a\u001c\u0010/\u001a\u00020(*\u0004\u0018\u00010\b2\u0006\u0010#\u001a\u00020$H\u0086@¢\u0006\u0002\u00100\u001a\u0014\u00101\u001a\u00020(*\u0004\u0018\u00010\b2\u0006\u0010#\u001a\u00020$\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0017\u0010\u0006\u001a\u00020\u0007*\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\t\u0082\u0002\u000e\n\u0005\b¡\u001e0\u0001\n\u0005\b\u009920\u0001¨\u00062"}, d2 = {"EmptyJsonObject", "Lkotlinx/serialization/json/JsonObject;", "json", "Lkotlinx/serialization/json/Json;", "getJson", "()Lkotlinx/serialization/json/Json;", "isClientShutdown", "", "", "(Ljava/lang/Throwable;)Z", "emptyJsonObject", "generateSID", "", "prefix", "max", "Lkotlin/time/Duration;", "a", "b", "max-QTBD994", "(JJ)J", "min", "min-QTBD994", "splitCertificates", "", "certificatesString", "await", "T", "Lkotlinx/coroutines/CompletableDeferred;", "timeout", "await-8Mi8wO0", "(Lkotlinx/coroutines/CompletableDeferred;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "complete", "", "getOrThrowTwilioException", "Lkotlin/Result;", "defaultReason", "Lcom/twilio/util/ErrorReason;", "(Ljava/lang/Object;Lcom/twilio/util/ErrorReason;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doAlso", "Lkotlin/Function1;", "Lcom/twilio/util/TwilioException;", "(Ljava/lang/Object;Lcom/twilio/util/ErrorReason;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrThrowTwilioExceptionSync", "(Ljava/lang/Object;Lcom/twilio/util/ErrorReason;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "success", "Lkotlin/Result$Companion;", "(Lkotlin/Result$Companion;)Ljava/lang/Object;", "toTwilioException", "(Ljava/lang/Throwable;Lcom/twilio/util/ErrorReason;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toTwilioExceptionSync", "shared-internal_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalUtils.kt\ncom/twilio/util/InternalUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 HttpClientCall.kt\nio/ktor/client/call/HttpClientCallKt\n+ 4 TypeInfoJvm.kt\nio/ktor/util/reflect/TypeInfoJvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,121:1\n103#1,8:133\n108#1,3:150\n1549#2:122\n1620#2,3:123\n766#2:126\n857#2,2:127\n1549#2:129\n1620#2,3:130\n156#3:141\n156#3:146\n17#4,3:142\n17#4,3:147\n1#5:145\n28#6,4:153\n*S KotlinDebug\n*F\n+ 1 InternalUtils.kt\ncom/twilio/util/InternalUtilsKt\n*L\n56#1:133,8\n103#1:150,3\n33#1:122\n33#1:123,3\n34#1:126\n34#1:127,2\n35#1:129\n35#1:130,3\n74#1:141\n76#1:146\n74#1:142,3\n76#1:147,3\n24#1:153,4\n*E\n"})
public final class InternalUtilsKt {
    private static final Json json = JsonKt.Json$default((Json) null, new Function1<JsonBuilder, Unit>() { // from class: com.twilio.util.InternalUtilsKt$json$1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JsonBuilder) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(JsonBuilder jsonBuilder) {
            Intrinsics.checkNotNullParameter(jsonBuilder, "$this$Json");
            jsonBuilder.setIgnoreUnknownKeys(true);
            jsonBuilder.setCoerceInputValues(true);
        }
    }, 1, (Object) null);
    private static final JsonObject EmptyJsonObject = new JsonObjectBuilder().build();

    /* JADX INFO: renamed from: com.twilio.util.InternalUtilsKt$getOrThrowTwilioException$1, reason: invalid class name */
    /* JADX INFO: compiled from: InternalUtils.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 176)
    @DebugMetadata(c = "com.twilio.util.InternalUtilsKt", f = "InternalUtils.kt", i = {}, l = {123}, m = "getOrThrowTwilioException", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nInternalUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalUtils.kt\ncom/twilio/util/InternalUtilsKt$getOrThrowTwilioException$1\n*L\n1#1,121:1\n*E\n"})
    static final class AnonymousClass1<T> extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InternalUtilsKt.getOrThrowTwilioException(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.twilio.util.InternalUtilsKt$getOrThrowTwilioException$3, reason: invalid class name */
    /* JADX INFO: compiled from: InternalUtils.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 176)
    @DebugMetadata(c = "com.twilio.util.InternalUtilsKt", f = "InternalUtils.kt", i = {0}, l = {OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_MOVED_REGION}, m = "getOrThrowTwilioException", n = {"doAlso"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nInternalUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalUtils.kt\ncom/twilio/util/InternalUtilsKt$getOrThrowTwilioException$3\n*L\n1#1,121:1\n*E\n"})
    static final class AnonymousClass3<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InternalUtilsKt.getOrThrowTwilioException(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.twilio.util.InternalUtilsKt$toTwilioException$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InternalUtils.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.util.InternalUtilsKt", f = "InternalUtils.kt", i = {0, 0, 1, 1}, l = {122, 127}, m = "toTwilioException", n = {"$this$toTwilioException", "defaultReason", "$this$toTwilioException", "defaultReason"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class C02191 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C02191(Continuation<? super C02191> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InternalUtilsKt.toTwilioException(null, null, this);
        }
    }

    public static final Json getJson() {
        return json;
    }

    public static final JsonObject emptyJsonObject() {
        return EmptyJsonObject;
    }

    public static final List<String> splitCertificates(String str) {
        Intrinsics.checkNotNullParameter(str, "certificatesString");
        List listSplit$default = StringsKt.split$default(StringsKt.trim(str).toString(), new String[]{"-----END CERTIFICATE-----"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.substringAfter$default((String) it.next(), "-----BEGIN CERTIFICATE-----", (String) null, 2, (Object) null));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add("-----BEGIN CERTIFICATE-----" + ((String) it2.next()) + "-----END CERTIFICATE-----");
        }
        return arrayList3;
    }

    public static final String generateSID(String str) {
        Intrinsics.checkNotNullParameter(str, "prefix");
        return str + StringsKt.replace$default(CommonUtilsAndroidKt.generateUUID(), "-", "", false, 4, (Object) null);
    }

    /* JADX INFO: renamed from: min-QTBD994, reason: not valid java name */
    public static final long m2361minQTBD994(long j, long j2) {
        return Duration.compareTo-LRDsOJo(j, j2) < 0 ? j : j2;
    }

    /* JADX INFO: renamed from: max-QTBD994, reason: not valid java name */
    public static final long m2360maxQTBD994(long j, long j2) {
        return Duration.compareTo-LRDsOJo(j, j2) > 0 ? j : j2;
    }

    public static final Object success(Result.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return Result.constructor-impl(Unit.INSTANCE);
    }

    public static final boolean complete(CompletableDeferred<Unit> completableDeferred) {
        Intrinsics.checkNotNullParameter(completableDeferred, "<this>");
        return completableDeferred.complete(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006c, code lost:
    
        if (r8 == r1) goto L31;
     */
    /* JADX INFO: renamed from: await-8Mi8wO0, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object m2359await8Mi8wO0(CompletableDeferred<T> completableDeferred, long j, Continuation<? super T> continuation) throws Throwable {
        InternalUtilsKt$await$1 internalUtilsKt$await$1;
        Object obj;
        if (continuation instanceof InternalUtilsKt$await$1) {
            internalUtilsKt$await$1 = (InternalUtilsKt$await$1) continuation;
            int i = internalUtilsKt$await$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                internalUtilsKt$await$1.label = i - Integer.MIN_VALUE;
            } else {
                internalUtilsKt$await$1 = new InternalUtilsKt$await$1(continuation);
            }
        } else {
            internalUtilsKt$await$1 = new InternalUtilsKt$await$1(continuation);
        }
        Object twilioException = internalUtilsKt$await$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = internalUtilsKt$await$1.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    ResultKt.throwOnFailure(twilioException);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(twilioException);
                }
                throw ((Throwable) twilioException);
            }
            ResultKt.throwOnFailure(twilioException);
            Result.Companion companion = Result.Companion;
            InternalUtilsKt$await$2$1 internalUtilsKt$await$2$1 = new InternalUtilsKt$await$2$1(completableDeferred, null);
            internalUtilsKt$await$1.label = 1;
            twilioException = TimeoutKt.withTimeout-KLykuaI(j, internalUtilsKt$await$2$1, internalUtilsKt$await$1);
            if (twilioException == coroutine_suspended) {
            }
            return coroutine_suspended;
            obj = Result.constructor-impl(twilioException);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        ErrorReason errorReason = ErrorReason.Timeout;
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 == null) {
            return obj;
        }
        internalUtilsKt$await$1.label = 2;
        twilioException = toTwilioException(th2, errorReason, internalUtilsKt$await$1);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e1 A[Catch: all -> 0x0037, TRY_ENTER, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0032, B:33:0x00e1, B:35:0x00e9, B:36:0x00f0), top: B:59:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e9 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0032, B:33:0x00e1, B:35:0x00e9, B:36:0x00f0), top: B:59:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0107  */
    /* JADX WARN: Code duplicated, block: B:50:0x0137  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object toTwilioException(Throwable th, ErrorReason errorReason, Continuation<? super TwilioException> continuation) {
        C02191 c02191;
        Throwable th2;
        StringBuilder sb;
        ErrorReason errorReason2;
        TwilioLogger twilioLogger;
        Throwable th3;
        ErrorReason errorReason3;
        Throwable th4;
        Object errorResponse;
        ErrorResponse errorResponse2;
        Params params;
        int code;
        Integer authServiceCode;
        if (continuation instanceof C02191) {
            c02191 = (C02191) continuation;
            int i = c02191.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02191.label = i - Integer.MIN_VALUE;
            } else {
                c02191 = new C02191(continuation);
            }
        } else {
            c02191 = new C02191(continuation);
        }
        Object objBodyNullable = c02191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02191.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objBodyNullable);
            if (!(th instanceof ResponseException)) {
                return toTwilioExceptionSync(th, errorReason);
            }
            TwilioLogger logger = TwilioLoggerKt.getLogger(th);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Request error with response: ");
            HttpClientCall call = ((ResponseException) th).getResponse().getCall();
            KType kTypeTypeOf = Reflection.typeOf(String.class);
            TypeInfo typeInfoTypeInfoImpl = TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf), Reflection.getOrCreateKotlinClass(String.class), kTypeTypeOf);
            c02191.L$0 = th;
            c02191.L$1 = errorReason;
            c02191.L$2 = logger;
            c02191.L$3 = sb2;
            c02191.label = 1;
            Object objBodyNullable2 = call.bodyNullable(typeInfoTypeInfoImpl, c02191);
            if (objBodyNullable2 != coroutine_suspended) {
                th2 = th;
                sb = sb2;
                errorReason2 = errorReason;
                twilioLogger = logger;
                objBodyNullable = objBodyNullable2;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            sb = (StringBuilder) c02191.L$3;
            twilioLogger = (TwilioLogger) c02191.L$2;
            errorReason2 = (ErrorReason) c02191.L$1;
            th2 = (Throwable) c02191.L$0;
            ResultKt.throwOnFailure(objBodyNullable);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            errorReason3 = (ErrorReason) c02191.L$1;
            th4 = (Throwable) c02191.L$0;
            try {
                ResultKt.throwOnFailure(objBodyNullable);
                if (objBodyNullable != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.twilio.util.ErrorResponse");
                }
                errorResponse = Result.constructor-impl((ErrorResponse) objBodyNullable);
                ErrorReason errorReason4 = errorReason3;
                if (Result.exceptionOrNull-impl(errorResponse) != null) {
                    errorResponse = new ErrorResponse((String) null, 0, (Params) null, 7, (DefaultConstructorMarker) null);
                }
                errorResponse2 = (ErrorResponse) errorResponse;
                int value = ((ResponseException) th4).getResponse().getStatus().getValue();
                params = errorResponse2.getParams();
                if (params != null || (authServiceCode = params.getAuthServiceCode()) == null) {
                    code = errorResponse2.getCode();
                } else {
                    code = authServiceCode.intValue();
                }
                return new TwilioException(new ErrorInfo(errorReason4, value, code, errorResponse2.getMessage(), (String) null, 16, (DefaultConstructorMarker) null), th4);
            } catch (Throwable th5) {
                th3 = th5;
                Result.Companion companion = Result.Companion;
                errorResponse = Result.constructor-impl(ResultKt.createFailure(th3));
            }
        }
        if (objBodyNullable == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        sb.append((String) objBodyNullable);
        TwilioLogger.e$default(twilioLogger, sb.toString(), (Throwable) null, 2, (Object) null);
        try {
            Result.Companion companion2 = Result.Companion;
            HttpClientCall call2 = ((ResponseException) th2).getResponse().getCall();
            KType kTypeTypeOf2 = Reflection.typeOf(ErrorResponse.class);
            TypeInfo typeInfoTypeInfoImpl2 = TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf2), Reflection.getOrCreateKotlinClass(ErrorResponse.class), kTypeTypeOf2);
            c02191.L$0 = th2;
            c02191.L$1 = errorReason2;
            c02191.L$2 = null;
            c02191.L$3 = null;
            c02191.label = 2;
            objBodyNullable = call2.bodyNullable(typeInfoTypeInfoImpl2, c02191);
            if (objBodyNullable != coroutine_suspended) {
                errorReason3 = errorReason2;
                th4 = th2;
                if (objBodyNullable != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.twilio.util.ErrorResponse");
                }
                errorResponse = Result.constructor-impl((ErrorResponse) objBodyNullable);
                ErrorReason errorReason5 = errorReason3;
                if (Result.exceptionOrNull-impl(errorResponse) != null) {
                    errorResponse = new ErrorResponse((String) null, 0, (Params) null, 7, (DefaultConstructorMarker) null);
                }
                errorResponse2 = (ErrorResponse) errorResponse;
                int value2 = ((ResponseException) th4).getResponse().getStatus().getValue();
                params = errorResponse2.getParams();
                if (params != null) {
                    code = errorResponse2.getCode();
                } else {
                    code = errorResponse2.getCode();
                }
                return new TwilioException(new ErrorInfo(errorReason5, value2, code, errorResponse2.getMessage(), (String) null, 16, (DefaultConstructorMarker) null), th4);
            }
            return coroutine_suspended;
        } catch (Throwable th6) {
            th3 = th6;
            errorReason3 = errorReason2;
            th4 = th2;
            Result.Companion companion3 = Result.Companion;
            errorResponse = Result.constructor-impl(ResultKt.createFailure(th3));
        }
    }

    public static final TwilioException toTwilioExceptionSync(Throwable th, ErrorReason errorReason) {
        Intrinsics.checkNotNullParameter(errorReason, "defaultReason");
        if (th instanceof TwilioException) {
            return (TwilioException) th;
        }
        return th instanceof CancellationException ? new TwilioException(new ErrorInfo(ErrorReason.Cancelled, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null), th) : new TwilioException(new ErrorInfo(errorReason, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null), th);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object getOrThrowTwilioException(Object obj, ErrorReason errorReason, Continuation<? super T> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object twilioException = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(twilioException);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th == null) {
                return obj;
            }
            anonymousClass1.label = 1;
            twilioException = toTwilioException(th, errorReason, anonymousClass1);
            if (twilioException == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(twilioException);
        }
        throw ((Throwable) twilioException);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object getOrThrowTwilioException(Object obj, ErrorReason errorReason, Function1<? super TwilioException, Unit> function1, Continuation<? super T> continuation) throws Throwable {
        AnonymousClass3 anonymousClass3;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            int i = anonymousClass3.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass3.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        } else {
            anonymousClass3 = new AnonymousClass3(continuation);
        }
        Object twilioException = anonymousClass3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass3.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(twilioException);
            Throwable th = Result.exceptionOrNull-impl(obj);
            if (th == null) {
                return obj;
            }
            anonymousClass3.L$0 = function1;
            anonymousClass3.label = 1;
            twilioException = toTwilioException(th, errorReason, anonymousClass3);
            if (twilioException == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function1 = (Function1) anonymousClass3.L$0;
            ResultKt.throwOnFailure(twilioException);
        }
        function1.invoke(twilioException);
        throw ((Throwable) twilioException);
    }

    private static final <T> Object getOrThrowTwilioException$$forInline(Object obj, ErrorReason errorReason, Continuation<? super T> continuation) throws Throwable {
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th == null) {
            return obj;
        }
        InlineMarker.mark(3);
        InlineMarker.mark(0);
        Object twilioException = toTwilioException(th, errorReason, null);
        InlineMarker.mark(1);
        Unit unit = Unit.INSTANCE;
        throw ((Throwable) twilioException);
    }

    private static final <T> Object getOrThrowTwilioException$$forInline(Object obj, ErrorReason errorReason, Function1<? super TwilioException, Unit> function1, Continuation<? super T> continuation) throws Throwable {
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th == null) {
            return obj;
        }
        InlineMarker.mark(3);
        InlineMarker.mark(0);
        Object twilioException = toTwilioException(th, errorReason, null);
        InlineMarker.mark(1);
        function1.invoke(twilioException);
        throw ((Throwable) twilioException);
    }

    public static /* synthetic */ Object getOrThrowTwilioExceptionSync$default(Object obj, ErrorReason errorReason, Function1 function1, int i, Object obj2) throws TwilioException {
        if ((i & 2) != 0) {
            function1 = new Function1<TwilioException, Unit>() { // from class: com.twilio.util.InternalUtilsKt.getOrThrowTwilioExceptionSync.1
                public final void invoke(TwilioException twilioException) {
                    Intrinsics.checkNotNullParameter(twilioException, "it");
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj3) {
                    invoke((TwilioException) obj3);
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(errorReason, "defaultReason");
        Intrinsics.checkNotNullParameter(function1, "doAlso");
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th == null) {
            return obj;
        }
        TwilioException twilioExceptionSync = toTwilioExceptionSync(th, errorReason);
        function1.invoke(twilioExceptionSync);
        throw twilioExceptionSync;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T getOrThrowTwilioExceptionSync(Object obj, ErrorReason errorReason, Function1<? super TwilioException, Unit> function1) throws TwilioException {
        Intrinsics.checkNotNullParameter(errorReason, "defaultReason");
        Intrinsics.checkNotNullParameter(function1, "doAlso");
        Throwable th = Result.exceptionOrNull-impl(obj);
        if (th == null) {
            return obj;
        }
        TwilioException twilioExceptionSync = toTwilioExceptionSync(th, errorReason);
        function1.invoke(twilioExceptionSync);
        throw twilioExceptionSync;
    }

    public static final boolean isClientShutdown(Throwable th) {
        return (th instanceof TwilioException) && ((TwilioException) th).getErrorInfo().getReason() == ErrorReason.ClientShutdown;
    }
}
