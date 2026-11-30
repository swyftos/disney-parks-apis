package com.twilio.util;

import com.couchbase.lite.internal.core.InternalCertAuthenticator;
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
import org.jivesoftware.smackx.json.packet.JsonPacketExtension;

/* JADX INFO: compiled from: InternalUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0006\u0010\n\u001a\u00020\u0001\u001a\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f\u001a \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a \u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000fø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0013\u001a\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u0018\u001a\u00020\f\u001a+\u0010\u0019\u001a\u0002H\u001a\"\u0004\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u0002H\u001a0\u001b2\u0006\u0010\u001c\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010\u001f\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020 0\u001bH\u0086\b\u001a&\u0010!\u001a\u0002H\u001a\"\u0004\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u0002H\u001a0\"2\u0006\u0010#\u001a\u00020$H\u0086H¢\u0006\u0002\u0010%\u001a:\u0010!\u001a\u0002H\u001a\"\u0004\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u0002H\u001a0\"2\u0006\u0010#\u001a\u00020$2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020 0'H\u0086H¢\u0006\u0002\u0010)\u001a?\u0010*\u001a\u0002H\u001a\"\u0004\b\u0000\u0010\u001a*\b\u0012\u0004\u0012\u0002H\u001a0\"2\u0006\u0010#\u001a\u00020$2\u0014\b\u0002\u0010&\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020 0'H\u0086\bø\u0001\u0001¢\u0006\u0002\u0010+\u001a\u0018\u0010,\u001a\b\u0012\u0004\u0012\u00020 0\"*\u00020-H\u0086\b¢\u0006\u0002\u0010.\u001a\u001c\u0010/\u001a\u00020(*\u0004\u0018\u00010\b2\u0006\u0010#\u001a\u00020$H\u0086@¢\u0006\u0002\u00100\u001a\u0014\u00101\u001a\u00020(*\u0004\u0018\u00010\b2\u0006\u0010#\u001a\u00020$\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0017\u0010\u0006\u001a\u00020\u0007*\u0004\u0018\u00010\b8F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\t\u0082\u0002\u000e\n\u0005\b¡\u001e0\u0001\n\u0005\b\u009920\u0001¨\u00062"}, d2 = {"EmptyJsonObject", "Lkotlinx/serialization/json/JsonObject;", JsonPacketExtension.ELEMENT, "Lkotlinx/serialization/json/Json;", "getJson", "()Lkotlinx/serialization/json/Json;", "isClientShutdown", "", "", "(Ljava/lang/Throwable;)Z", "emptyJsonObject", "generateSID", "", "prefix", "max", "Lkotlin/time/Duration;", "a", "b", "max-QTBD994", "(JJ)J", "min", "min-QTBD994", "splitCertificates", "", "certificatesString", "await", "T", "Lkotlinx/coroutines/CompletableDeferred;", "timeout", "await-8Mi8wO0", "(Lkotlinx/coroutines/CompletableDeferred;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "complete", "", "getOrThrowTwilioException", "Lkotlin/Result;", "defaultReason", "Lcom/twilio/util/ErrorReason;", "(Ljava/lang/Object;Lcom/twilio/util/ErrorReason;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doAlso", "Lkotlin/Function1;", "Lcom/twilio/util/TwilioException;", "(Ljava/lang/Object;Lcom/twilio/util/ErrorReason;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrThrowTwilioExceptionSync", "(Ljava/lang/Object;Lcom/twilio/util/ErrorReason;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "success", "Lkotlin/Result$Companion;", "(Lkotlin/Result$Companion;)Ljava/lang/Object;", "toTwilioException", "(Ljava/lang/Throwable;Lcom/twilio/util/ErrorReason;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toTwilioExceptionSync", "shared-internal_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInternalUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalUtils.kt\ncom/twilio/util/InternalUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 HttpClientCall.kt\nio/ktor/client/call/HttpClientCallKt\n+ 4 TypeInfoJvm.kt\nio/ktor/util/reflect/TypeInfoJvmKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n*L\n1#1,121:1\n103#1,8:133\n108#1,3:150\n1549#2:122\n1620#2,3:123\n766#2:126\n857#2,2:127\n1549#2:129\n1620#2,3:130\n156#3:141\n156#3:146\n17#4,3:142\n17#4,3:147\n1#5:145\n28#6,4:153\n*S KotlinDebug\n*F\n+ 1 InternalUtils.kt\ncom/twilio/util/InternalUtilsKt\n*L\n56#1:133,8\n103#1:150,3\n33#1:122\n33#1:123,3\n34#1:126\n34#1:127,2\n35#1:129\n35#1:130,3\n74#1:141\n76#1:146\n74#1:142,3\n76#1:147,3\n24#1:153,4\n*E\n"})
public final class InternalUtilsKt {
    private static final Json json = JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.twilio.util.InternalUtilsKt$json$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
            invoke2(jsonBuilder);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(JsonBuilder Json) {
            Intrinsics.checkNotNullParameter(Json, "$this$Json");
            Json.setIgnoreUnknownKeys(true);
            Json.setCoerceInputValues(true);
        }
    }, 1, null);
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

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return InternalUtilsKt.getOrThrowTwilioException(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.twilio.util.InternalUtilsKt$getOrThrowTwilioException$3, reason: invalid class name */
    /* JADX INFO: compiled from: InternalUtils.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 176)
    @DebugMetadata(c = "com.twilio.util.InternalUtilsKt", f = "InternalUtils.kt", i = {0}, l = {109}, m = "getOrThrowTwilioException", n = {"doAlso"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nInternalUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InternalUtils.kt\ncom/twilio/util/InternalUtilsKt$getOrThrowTwilioException$3\n*L\n1#1,121:1\n*E\n"})
    static final class AnonymousClass3<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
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
    static final class C15131 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C15131(Continuation<? super C15131> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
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

    public static final List<String> splitCertificates(String certificatesString) {
        Intrinsics.checkNotNullParameter(certificatesString, "certificatesString");
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) certificatesString).toString(), new String[]{InternalCertAuthenticator.END_CERT}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.substringAfter$default((String) it.next(), InternalCertAuthenticator.BEGIN_CERT, (String) null, 2, (Object) null));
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
            arrayList3.add(InternalCertAuthenticator.BEGIN_CERT + ((String) it2.next()) + InternalCertAuthenticator.END_CERT);
        }
        return arrayList3;
    }

    public static final String generateSID(String prefix) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        return prefix + StringsKt.replace$default(CommonUtilsAndroidKt.generateUUID(), "-", "", false, 4, (Object) null);
    }

    /* JADX INFO: renamed from: min-QTBD994, reason: not valid java name */
    public static final long m7138minQTBD994(long j, long j2) {
        return Duration.m8770compareToLRDsOJo(j, j2) < 0 ? j : j2;
    }

    /* JADX INFO: renamed from: max-QTBD994, reason: not valid java name */
    public static final long m7137maxQTBD994(long j, long j2) {
        return Duration.m8770compareToLRDsOJo(j, j2) > 0 ? j : j2;
    }

    public static final Object success(Result.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return Result.m7411constructorimpl(Unit.INSTANCE);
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
    public static final <T> Object m7136await8Mi8wO0(CompletableDeferred<T> completableDeferred, long j, Continuation<? super T> continuation) throws Throwable {
        InternalUtilsKt$await$1 internalUtilsKt$await$1;
        Object objM7411constructorimpl;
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
            Result.Companion companion = Result.INSTANCE;
            InternalUtilsKt$await$2$1 internalUtilsKt$await$2$1 = new InternalUtilsKt$await$2$1(completableDeferred, null);
            internalUtilsKt$await$1.label = 1;
            twilioException = TimeoutKt.m8911withTimeoutKLykuaI(j, internalUtilsKt$await$2$1, internalUtilsKt$await$1);
            if (twilioException == coroutine_suspended) {
            }
            return coroutine_suspended;
            objM7411constructorimpl = Result.m7411constructorimpl(twilioException);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th));
        }
        ErrorReason errorReason = ErrorReason.Timeout;
        Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(objM7411constructorimpl);
        if (thM7414exceptionOrNullimpl == null) {
            return objM7411constructorimpl;
        }
        internalUtilsKt$await$1.label = 2;
        twilioException = toTwilioException(thM7414exceptionOrNullimpl, errorReason, internalUtilsKt$await$1);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e1 A[Catch: all -> 0x0037, TRY_ENTER, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0032, B:33:0x00e1, B:35:0x00e9, B:36:0x00f0), top: B:59:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00e9 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:13:0x0032, B:33:0x00e1, B:35:0x00e9, B:36:0x00f0), top: B:59:0x0032 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0107  */
    /* JADX WARN: Code duplicated, block: B:50:0x0137  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public static final Object toTwilioException(Throwable th, ErrorReason errorReason, Continuation<? super TwilioException> continuation) {
        C15131 c15131;
        Throwable th2;
        StringBuilder sb;
        ErrorReason errorReason2;
        TwilioLogger twilioLogger;
        Throwable th3;
        ErrorReason errorReason3;
        Throwable th4;
        Object objM7411constructorimpl;
        ErrorResponse errorResponse;
        Params params;
        int code;
        Integer authServiceCode;
        if (continuation instanceof C15131) {
            c15131 = (C15131) continuation;
            int i = c15131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c15131.label = i - Integer.MIN_VALUE;
            } else {
                c15131 = new C15131(continuation);
            }
        } else {
            c15131 = new C15131(continuation);
        }
        Object objBodyNullable = c15131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c15131.label;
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
            c15131.L$0 = th;
            c15131.L$1 = errorReason;
            c15131.L$2 = logger;
            c15131.L$3 = sb2;
            c15131.label = 1;
            Object objBodyNullable2 = call.bodyNullable(typeInfoTypeInfoImpl, c15131);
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
            sb = (StringBuilder) c15131.L$3;
            twilioLogger = (TwilioLogger) c15131.L$2;
            errorReason2 = (ErrorReason) c15131.L$1;
            th2 = (Throwable) c15131.L$0;
            ResultKt.throwOnFailure(objBodyNullable);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            errorReason3 = (ErrorReason) c15131.L$1;
            th4 = (Throwable) c15131.L$0;
            try {
                ResultKt.throwOnFailure(objBodyNullable);
                if (objBodyNullable != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.twilio.util.ErrorResponse");
                }
                objM7411constructorimpl = Result.m7411constructorimpl((ErrorResponse) objBodyNullable);
                ErrorReason errorReason4 = errorReason3;
                if (Result.m7414exceptionOrNullimpl(objM7411constructorimpl) != null) {
                    objM7411constructorimpl = new ErrorResponse((String) null, 0, (Params) null, 7, (DefaultConstructorMarker) null);
                }
                errorResponse = (ErrorResponse) objM7411constructorimpl;
                int value = ((ResponseException) th4).getResponse().getStatus().getValue();
                params = errorResponse.getParams();
                if (params != null || (authServiceCode = params.getAuthServiceCode()) == null) {
                    code = errorResponse.getCode();
                } else {
                    code = authServiceCode.intValue();
                }
                return new TwilioException(new ErrorInfo(errorReason4, value, code, errorResponse.getMessage(), (String) null, 16, (DefaultConstructorMarker) null), th4);
            } catch (Throwable th5) {
                th3 = th5;
                Result.Companion companion = Result.INSTANCE;
                objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th3));
            }
        }
        if (objBodyNullable == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        sb.append((String) objBodyNullable);
        TwilioLogger.e$default(twilioLogger, sb.toString(), (Throwable) null, 2, (Object) null);
        try {
            Result.Companion companion2 = Result.INSTANCE;
            HttpClientCall call2 = ((ResponseException) th2).getResponse().getCall();
            KType kTypeTypeOf2 = Reflection.typeOf(ErrorResponse.class);
            TypeInfo typeInfoTypeInfoImpl2 = TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf2), Reflection.getOrCreateKotlinClass(ErrorResponse.class), kTypeTypeOf2);
            c15131.L$0 = th2;
            c15131.L$1 = errorReason2;
            c15131.L$2 = null;
            c15131.L$3 = null;
            c15131.label = 2;
            objBodyNullable = call2.bodyNullable(typeInfoTypeInfoImpl2, c15131);
            if (objBodyNullable != coroutine_suspended) {
                errorReason3 = errorReason2;
                th4 = th2;
                if (objBodyNullable != null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.twilio.util.ErrorResponse");
                }
                objM7411constructorimpl = Result.m7411constructorimpl((ErrorResponse) objBodyNullable);
                ErrorReason errorReason5 = errorReason3;
                if (Result.m7414exceptionOrNullimpl(objM7411constructorimpl) != null) {
                    objM7411constructorimpl = new ErrorResponse((String) null, 0, (Params) null, 7, (DefaultConstructorMarker) null);
                }
                errorResponse = (ErrorResponse) objM7411constructorimpl;
                int value2 = ((ResponseException) th4).getResponse().getStatus().getValue();
                params = errorResponse.getParams();
                if (params != null) {
                    code = errorResponse.getCode();
                } else {
                    code = errorResponse.getCode();
                }
                return new TwilioException(new ErrorInfo(errorReason5, value2, code, errorResponse.getMessage(), (String) null, 16, (DefaultConstructorMarker) null), th4);
            }
            return coroutine_suspended;
        } catch (Throwable th6) {
            th3 = th6;
            errorReason3 = errorReason2;
            th4 = th2;
            Result.Companion companion3 = Result.INSTANCE;
            objM7411constructorimpl = Result.m7411constructorimpl(ResultKt.createFailure(th3));
        }
    }

    public static final TwilioException toTwilioExceptionSync(Throwable th, ErrorReason defaultReason) {
        Intrinsics.checkNotNullParameter(defaultReason, "defaultReason");
        if (th instanceof TwilioException) {
            return (TwilioException) th;
        }
        return th instanceof CancellationException ? new TwilioException(new ErrorInfo(ErrorReason.Cancelled, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null), th) : new TwilioException(new ErrorInfo(defaultReason, 0, 0, (String) null, (String) null, 30, (DefaultConstructorMarker) null), th);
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
            Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(obj);
            if (thM7414exceptionOrNullimpl == null) {
                return obj;
            }
            anonymousClass1.label = 1;
            twilioException = toTwilioException(thM7414exceptionOrNullimpl, errorReason, anonymousClass1);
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
            Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(obj);
            if (thM7414exceptionOrNullimpl == null) {
                return obj;
            }
            anonymousClass3.L$0 = function1;
            anonymousClass3.label = 1;
            twilioException = toTwilioException(thM7414exceptionOrNullimpl, errorReason, anonymousClass3);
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
        Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(obj);
        if (thM7414exceptionOrNullimpl == null) {
            return obj;
        }
        InlineMarker.mark(3);
        InlineMarker.mark(0);
        Object twilioException = toTwilioException(thM7414exceptionOrNullimpl, errorReason, null);
        InlineMarker.mark(1);
        Unit unit = Unit.INSTANCE;
        throw ((Throwable) twilioException);
    }

    private static final <T> Object getOrThrowTwilioException$$forInline(Object obj, ErrorReason errorReason, Function1<? super TwilioException, Unit> function1, Continuation<? super T> continuation) throws Throwable {
        Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(obj);
        if (thM7414exceptionOrNullimpl == null) {
            return obj;
        }
        InlineMarker.mark(3);
        InlineMarker.mark(0);
        Object twilioException = toTwilioException(thM7414exceptionOrNullimpl, errorReason, null);
        InlineMarker.mark(1);
        function1.invoke(twilioException);
        throw ((Throwable) twilioException);
    }

    public static /* synthetic */ Object getOrThrowTwilioExceptionSync$default(Object obj, ErrorReason defaultReason, Function1 doAlso, int i, Object obj2) throws TwilioException {
        if ((i & 2) != 0) {
            doAlso = new Function1<TwilioException, Unit>() { // from class: com.twilio.util.InternalUtilsKt.getOrThrowTwilioExceptionSync.1
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(TwilioException it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TwilioException twilioException) {
                    invoke2(twilioException);
                    return Unit.INSTANCE;
                }
            };
        }
        Intrinsics.checkNotNullParameter(defaultReason, "defaultReason");
        Intrinsics.checkNotNullParameter(doAlso, "doAlso");
        Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(obj);
        if (thM7414exceptionOrNullimpl == null) {
            return obj;
        }
        TwilioException twilioExceptionSync = toTwilioExceptionSync(thM7414exceptionOrNullimpl, defaultReason);
        doAlso.invoke(twilioExceptionSync);
        throw twilioExceptionSync;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> T getOrThrowTwilioExceptionSync(Object obj, ErrorReason defaultReason, Function1<? super TwilioException, Unit> doAlso) throws TwilioException {
        Intrinsics.checkNotNullParameter(defaultReason, "defaultReason");
        Intrinsics.checkNotNullParameter(doAlso, "doAlso");
        Throwable thM7414exceptionOrNullimpl = Result.m7414exceptionOrNullimpl(obj);
        if (thM7414exceptionOrNullimpl == null) {
            return obj;
        }
        TwilioException twilioExceptionSync = toTwilioExceptionSync(thM7414exceptionOrNullimpl, defaultReason);
        doAlso.invoke(twilioExceptionSync);
        throw twilioExceptionSync;
    }

    public static final boolean isClientShutdown(Throwable th) {
        return (th instanceof TwilioException) && ((TwilioException) th).getErrorInfo().getReason() == ErrorReason.ClientShutdown;
    }
}
