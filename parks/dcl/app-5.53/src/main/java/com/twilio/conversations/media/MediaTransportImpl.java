package com.twilio.conversations.media;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.twilio.util.ErrorReason;
import com.twilio.util.InternalUtilsKt;
import com.twilio.voice.EventKeys;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.forms.FormBuilder;
import io.ktor.client.request.forms.FormDslKt;
import io.ktor.client.request.forms.MultiPartFormDataContent;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.ContentType;
import io.ktor.http.HeaderValueWithParametersKt;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.util.reflect.TypeInfoJvmKt;
import io.ktor.utils.io.core.Input;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.TypesJVMKt;

/* JADX INFO: compiled from: MediaTransport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ0\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H\u0096@¢\u0006\u0002\u0010\u001aJ\u0016\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0003H\u0096@¢\u0006\u0002\u0010\u001dJ(\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030#H\u0096@¢\u0006\u0002\u0010$J\b\u0010%\u001a\u00020\u0012H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010¢\u0006\u0002\b\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/twilio/conversations/media/MediaTransportImpl;", "Lcom/twilio/conversations/media/MediaTransport;", "token", "", "serviceUrl", "mediaSetUrl", "productId", "httpClient", "Lio/ktor/client/HttpClient;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/ktor/client/HttpClient;)V", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "buildHeaders", "Lkotlin/Function1;", "Lio/ktor/client/request/HttpRequestBuilder;", "", "Lkotlin/ExtensionFunctionType;", "uploadFile", "filename", AnalyticsAttribute.CONTENT_TYPE_ATTRIBUTE, AnalyticsAttribute.EVENT_CATEGORY_ATTRIBUTE, "fileInput", "Lio/ktor/utils/io/core/Input;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/ktor/utils/io/core/Input;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadFileAsText", EventKeys.URL, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTemporaryContentUrl", "mediaSid", "getTemporaryContentUrlList", "", "mediaSids", "", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shutdown", "convo-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMediaTransport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaTransport.kt\ncom/twilio/conversations/media/MediaTransportImpl\n+ 2 Headers.kt\nio/ktor/http/Headers$Companion\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 formBuilders.kt\nio/ktor/client/request/forms/FormBuildersKt\n+ 5 builders.kt\nio/ktor/client/request/BuildersKt\n+ 6 RequestBody.kt\nio/ktor/client/request/RequestBodyKt\n+ 7 TypeInfoJvm.kt\nio/ktor/util/reflect/TypeInfoJvmKt\n+ 8 HttpClientCall.kt\nio/ktor/client/call/HttpClientCallKt\n+ 9 InternalUtils.kt\ncom/twilio/util/InternalUtilsKt\n+ 10 builders.kt\nio/ktor/client/request/BuildersKt$get$4\n+ 11 buildersWithUrl.kt\nio/ktor/client/request/BuildersWithUrlKt\n+ 12 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,143:1\n24#2:144\n1#3:145\n78#4:146\n63#4:147\n64#4,2:149\n66#4:168\n79#4,3:169\n67#4:172\n37#5:148\n22#5:173\n329#5,4:183\n225#5:187\n99#5,2:189\n22#5:191\n225#5:193\n99#5,2:197\n22#5:199\n343#5:212\n233#5:213\n109#5,2:235\n22#5:237\n16#6,4:151\n21#6,10:158\n16#6,4:218\n21#6,10:225\n17#7,3:155\n17#7,3:201\n17#7,3:222\n17#7,3:239\n156#8:174\n156#8:200\n156#8:238\n103#9,8:175\n103#9,8:204\n103#9,8:242\n331#10:188\n20#11:192\n21#11,3:194\n1557#12:214\n1628#12,3:215\n1557#12:250\n1628#12,3:251\n1187#12,2:254\n1261#12,4:256\n*S KotlinDebug\n*F\n+ 1 MediaTransport.kt\ncom/twilio/conversations/media/MediaTransportImpl\n*L\n97#1:144\n108#1:146\n108#1:147\n108#1:149,2\n108#1:168\n108#1:169,3\n108#1:172\n108#1:148\n108#1:173\n115#1:183,4\n115#1:187\n115#1:189,2\n115#1:191\n122#1:193\n122#1:197,2\n122#1:199\n129#1:212\n129#1:213\n129#1:235,2\n129#1:237\n108#1:151,4\n108#1:158,10\n132#1:218,4\n132#1:225,10\n108#1:155,3\n122#1:201,3\n132#1:222,3\n133#1:239,3\n108#1:174\n122#1:200\n133#1:238\n111#1:175,8\n123#1:204,8\n135#1:242,8\n115#1:188\n122#1:192\n122#1:194,3\n132#1:214\n132#1:215,3\n137#1:250\n137#1:251,3\n138#1:254,2\n138#1:256,4\n*E\n"})
public final class MediaTransportImpl implements MediaTransport {
    private final Function1<HttpRequestBuilder, Unit> buildHeaders;
    private final HttpClient httpClient;
    private final String mediaSetUrl;
    private final String productId;
    private final String serviceUrl;
    private String token;

    /* JADX INFO: renamed from: com.twilio.conversations.media.MediaTransportImpl$downloadFileAsText$1, reason: invalid class name */
    /* JADX INFO: compiled from: MediaTransport.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.media.MediaTransportImpl", f = "MediaTransport.kt", i = {}, l = {152, 115}, m = "downloadFileAsText", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaTransportImpl.this.downloadFileAsText(null, this);
        }
    }

    /* JADX INFO: renamed from: com.twilio.conversations.media.MediaTransportImpl$getTemporaryContentUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaTransport.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.media.MediaTransportImpl", f = "MediaTransport.kt", i = {}, l = {152, 153, 163}, m = "getTemporaryContentUrl", n = {}, s = {})
    static final class C01951 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01951(Continuation<? super C01951> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaTransportImpl.this.getTemporaryContentUrl(null, this);
        }
    }

    /* JADX INFO: renamed from: com.twilio.conversations.media.MediaTransportImpl$getTemporaryContentUrlList$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaTransport.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.media.MediaTransportImpl", f = "MediaTransport.kt", i = {}, l = {169, 170, 180}, m = "getTemporaryContentUrlList", n = {}, s = {})
    static final class C01961 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01961(Continuation<? super C01961> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaTransportImpl.this.getTemporaryContentUrlList(null, this);
        }
    }

    /* JADX INFO: renamed from: com.twilio.conversations.media.MediaTransportImpl$uploadFile$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MediaTransport.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.twilio.conversations.media.MediaTransportImpl", f = "MediaTransport.kt", i = {}, l = {173, 174, 181}, m = "uploadFile", n = {}, s = {})
    static final class C01971 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C01971(Continuation<? super C01971> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MediaTransportImpl.this.uploadFile(null, null, null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Input uploadFile$lambda$5$lambda$4(Input input) {
        Intrinsics.checkNotNullParameter(input, "$fileInput");
        return input;
    }

    public MediaTransportImpl(String str, String str2, String str3, String str4, HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(str, "token");
        Intrinsics.checkNotNullParameter(str2, "serviceUrl");
        Intrinsics.checkNotNullParameter(str3, "mediaSetUrl");
        Intrinsics.checkNotNullParameter(str4, "productId");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.token = str;
        this.serviceUrl = str2;
        this.mediaSetUrl = str3;
        this.productId = str4;
        this.httpClient = httpClient;
        this.buildHeaders = new Function1() { // from class: com.twilio.conversations.media.MediaTransportImpl$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return MediaTransportImpl.buildHeaders$lambda$1(this.f$0, (HttpRequestBuilder) obj);
            }
        };
    }

    @Override // com.twilio.conversations.media.MediaTransport
    public String getToken() {
        return this.token;
    }

    @Override // com.twilio.conversations.media.MediaTransport
    public void setToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.token = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildHeaders$lambda$1(final MediaTransportImpl mediaTransportImpl, HttpRequestBuilder httpRequestBuilder) {
        Intrinsics.checkNotNullParameter(mediaTransportImpl, "this$0");
        Intrinsics.checkNotNullParameter(httpRequestBuilder, "<this>");
        HttpRequestKt.headers(httpRequestBuilder, new Function1() { // from class: com.twilio.conversations.media.MediaTransportImpl$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return MediaTransportImpl.buildHeaders$lambda$1$lambda$0(this.f$0, (HeadersBuilder) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit buildHeaders$lambda$1$lambda$0(MediaTransportImpl mediaTransportImpl, HeadersBuilder headersBuilder) {
        Intrinsics.checkNotNullParameter(mediaTransportImpl, "this$0");
        Intrinsics.checkNotNullParameter(headersBuilder, "$this$headers");
        headersBuilder.append("X-Twilio-Token", mediaTransportImpl.getToken());
        headersBuilder.append("X-Twilio-Product-Id", mediaTransportImpl.productId);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0112 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:16:0x003e, B:32:0x0112, B:33:0x0119, B:34:0x0120, B:19:0x0046, B:28:0x00f1, B:25:0x0091), top: B:45:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0119 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:16:0x003e, B:32:0x0112, B:33:0x0119, B:34:0x0120, B:19:0x0046, B:28:0x00f1, B:25:0x0091), top: B:45:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0133  */
    /* JADX WARN: Code duplicated, block: B:40:0x013a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0140, code lost:
    
        if (r1 == r4) goto L42;
     */
    @Override // com.twilio.conversations.media.MediaTransport
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object uploadFile(String str, String str2, String str3, final Input input, Continuation<? super String> continuation) throws Throwable {
        C01971 c01971;
        Object obj;
        ErrorReason errorReason;
        Throwable th;
        if (continuation instanceof C01971) {
            c01971 = (C01971) continuation;
            int i = c01971.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01971.label = i - Integer.MIN_VALUE;
            } else {
                c01971 = new C01971(continuation);
            }
        } else {
            c01971 = new C01971(continuation);
        }
        Object twilioException = c01971.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01971.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    ResultKt.throwOnFailure(twilioException);
                } else if (i2 == 2) {
                    ResultKt.throwOnFailure(twilioException);
                    if (twilioException != null) {
                        obj = Result.constructor-impl((MediaResponse) twilioException);
                        errorReason = ErrorReason.MediaUploadError;
                        th = Result.exceptionOrNull-impl(obj);
                        if (th == null) {
                            c01971.label = 3;
                            twilioException = InternalUtilsKt.toTwilioException(th, errorReason, c01971);
                        } else {
                            return ((MediaResponse) obj).getSid();
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.twilio.conversations.media.MediaResponse");
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(twilioException);
                }
                throw ((Throwable) twilioException);
            }
            ResultKt.throwOnFailure(twilioException);
            Headers.Companion companion = Headers.Companion;
            HeadersBuilder headersBuilder = new HeadersBuilder(0, 1, (DefaultConstructorMarker) null);
            if (str != null) {
                headersBuilder.append(HttpHeaders.INSTANCE.getContentDisposition(), "filename=" + HeaderValueWithParametersKt.escapeIfNeeded(str));
            }
            headersBuilder.append(HttpHeaders.INSTANCE.getContentType(), str2);
            final Headers headersBuild = headersBuilder.build();
            List listFormData = FormDslKt.formData(new Function1() { // from class: com.twilio.conversations.media.MediaTransportImpl$$ExternalSyntheticLambda1
                public final Object invoke(Object obj2) {
                    return MediaTransportImpl.uploadFile$lambda$5(headersBuild, input, (FormBuilder) obj2);
                }
            });
            Result.Companion companion2 = Result.Companion;
            String str4 = this.serviceUrl + "?Category=" + HeaderValueWithParametersKt.escapeIfNeeded(str3);
            HttpClient httpClient = this.httpClient;
            Function1<HttpRequestBuilder, Unit> function1 = this.buildHeaders;
            HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
            httpRequestBuilder.setMethod(HttpMethod.Companion.getPost());
            httpRequestBuilder.setBody(new MultiPartFormDataContent(listFormData, (String) null, (ContentType) null, 6, (DefaultConstructorMarker) null));
            httpRequestBuilder.setBodyType((TypeInfo) null);
            HttpRequestKt.url(httpRequestBuilder, str4);
            function1.invoke(httpRequestBuilder);
            HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
            c01971.label = 1;
            twilioException = httpStatement.execute(c01971);
            if (twilioException == coroutine_suspended) {
            }
            return coroutine_suspended;
            HttpClientCall call = ((HttpResponse) twilioException).getCall();
            KType kTypeTypeOf = Reflection.typeOf(MediaResponse.class);
            TypeInfo typeInfoTypeInfoImpl = TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf), Reflection.getOrCreateKotlinClass(MediaResponse.class), kTypeTypeOf);
            c01971.label = 2;
            twilioException = call.bodyNullable(typeInfoTypeInfoImpl, c01971);
            if (twilioException != coroutine_suspended) {
                if (twilioException != null) {
                    obj = Result.constructor-impl((MediaResponse) twilioException);
                    errorReason = ErrorReason.MediaUploadError;
                    th = Result.exceptionOrNull-impl(obj);
                    if (th == null) {
                        c01971.label = 3;
                        twilioException = InternalUtilsKt.toTwilioException(th, errorReason, c01971);
                    } else {
                        return ((MediaResponse) obj).getSid();
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.twilio.conversations.media.MediaResponse");
                }
            }
        } catch (Throwable th2) {
            Result.Companion companion3 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit uploadFile$lambda$5(Headers headers, final Input input, FormBuilder formBuilder) {
        Intrinsics.checkNotNullParameter(headers, "$fileHeaders");
        Intrinsics.checkNotNullParameter(input, "$fileInput");
        Intrinsics.checkNotNullParameter(formBuilder, "$this$formData");
        FormBuilder.appendInput$default(formBuilder, "file", headers, (Long) null, new Function0() { // from class: com.twilio.conversations.media.MediaTransportImpl$$ExternalSyntheticLambda2
            public final Object invoke() {
                return MediaTransportImpl.uploadFile$lambda$5$lambda$4(input);
            }
        }, 4, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.twilio.conversations.media.MediaTransport
    public Object downloadFileAsText(String str, Continuation<? super String> continuation) {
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
        Object objExecute = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecute);
            HttpClient httpClient = this.httpClient;
            HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
            HttpRequestKt.url(httpRequestBuilder, str);
            httpRequestBuilder.setMethod(HttpMethod.Companion.getGet());
            HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
            anonymousClass1.label = 1;
            objExecute = httpStatement.execute(anonymousClass1);
            if (objExecute != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objExecute);
            return objExecute;
        }
        ResultKt.throwOnFailure(objExecute);
        anonymousClass1.label = 2;
        Object objBodyAsText$default = HttpResponseKt.bodyAsText$default((HttpResponse) objExecute, (Charset) null, anonymousClass1, 1, (Object) null);
        return objBodyAsText$default == coroutine_suspended ? coroutine_suspended : objBodyAsText$default;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a9 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:16:0x003a, B:29:0x00a9, B:30:0x00b0, B:31:0x00b7, B:19:0x0041, B:25:0x0088, B:22:0x005c), top: B:42:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b0 A[Catch: all -> 0x003e, TryCatch #0 {all -> 0x003e, blocks: (B:16:0x003a, B:29:0x00a9, B:30:0x00b0, B:31:0x00b7, B:19:0x0041, B:25:0x0088, B:22:0x005c), top: B:42:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00db, code lost:
    
        if (r10 == r2) goto L39;
     */
    @Override // com.twilio.conversations.media.MediaTransport
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getTemporaryContentUrl(String str, Continuation<? super String> continuation) throws Throwable {
        C01951 c01951;
        Object obj;
        ErrorReason errorReason;
        Throwable th;
        if (continuation instanceof C01951) {
            c01951 = (C01951) continuation;
            int i = c01951.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01951.label = i - Integer.MIN_VALUE;
            } else {
                c01951 = new C01951(continuation);
            }
        } else {
            c01951 = new C01951(continuation);
        }
        Object twilioException = c01951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01951.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    ResultKt.throwOnFailure(twilioException);
                } else if (i2 == 2) {
                    ResultKt.throwOnFailure(twilioException);
                    if (twilioException != null) {
                        obj = Result.constructor-impl((MediaResponse) twilioException);
                        errorReason = ErrorReason.MediaFetchError;
                        th = Result.exceptionOrNull-impl(obj);
                        if (th == null) {
                            c01951.label = 3;
                            twilioException = InternalUtilsKt.toTwilioException(th, errorReason, c01951);
                        } else {
                            return ((MediaResponse) obj).getLinks().getTemporaryContentUrl();
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type com.twilio.conversations.media.MediaResponse");
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(twilioException);
                }
                throw ((Throwable) twilioException);
            }
            ResultKt.throwOnFailure(twilioException);
            Url urlBuild = URLBuilderKt.appendPathSegments$default(URLUtilsKt.URLBuilder(this.serviceUrl), new String[]{str}, false, 2, (Object) null).build();
            Result.Companion companion = Result.Companion;
            HttpClient httpClient = this.httpClient;
            Function1<HttpRequestBuilder, Unit> function1 = this.buildHeaders;
            HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
            URLUtilsKt.takeFrom(httpRequestBuilder.getUrl(), urlBuild);
            function1.invoke(httpRequestBuilder);
            httpRequestBuilder.setMethod(HttpMethod.Companion.getGet());
            HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
            c01951.label = 1;
            twilioException = httpStatement.execute(c01951);
            if (twilioException == coroutine_suspended) {
            }
            return coroutine_suspended;
            HttpClientCall call = ((HttpResponse) twilioException).getCall();
            KType kTypeTypeOf = Reflection.typeOf(MediaResponse.class);
            TypeInfo typeInfoTypeInfoImpl = TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf), Reflection.getOrCreateKotlinClass(MediaResponse.class), kTypeTypeOf);
            c01951.label = 2;
            twilioException = call.bodyNullable(typeInfoTypeInfoImpl, c01951);
            if (twilioException != coroutine_suspended) {
                if (twilioException != null) {
                    obj = Result.constructor-impl((MediaResponse) twilioException);
                    errorReason = ErrorReason.MediaFetchError;
                    th = Result.exceptionOrNull-impl(obj);
                    if (th == null) {
                        c01951.label = 3;
                        twilioException = InternalUtilsKt.toTwilioException(th, errorReason, c01951);
                    } else {
                        return ((MediaResponse) obj).getLinks().getTemporaryContentUrl();
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.twilio.conversations.media.MediaResponse");
                }
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ef A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:16:0x003e, B:33:0x00ef, B:34:0x00f6, B:35:0x00fd, B:19:0x0046, B:29:0x00c1, B:22:0x004d, B:23:0x0078, B:25:0x007e, B:26:0x008d), top: B:53:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00f6 A[Catch: all -> 0x0043, TryCatch #0 {all -> 0x0043, blocks: (B:16:0x003e, B:33:0x00ef, B:34:0x00f6, B:35:0x00fd, B:19:0x0046, B:29:0x00c1, B:22:0x004d, B:23:0x0078, B:25:0x007e, B:26:0x008d), top: B:53:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0110  */
    /* JADX WARN: Code duplicated, block: B:42:0x0127 A[LOOP:0: B:40:0x0121->B:42:0x0127, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x0152 A[LOOP:1: B:44:0x014c->B:46:0x0152, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x0175  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x017b, code lost:
    
        if (r13 == r3) goto L50;
     */
    @Override // com.twilio.conversations.media.MediaTransport
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object getTemporaryContentUrlList(List<String> list, Continuation<? super Map<String, String>> continuation) throws Throwable {
        C01961 c01961;
        Object obj;
        ErrorReason errorReason;
        Throwable th;
        ArrayList<MediaResponse> arrayList;
        Iterator it;
        LinkedHashMap linkedHashMap;
        if (continuation instanceof C01961) {
            c01961 = (C01961) continuation;
            int i = c01961.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01961.label = i - Integer.MIN_VALUE;
            } else {
                c01961 = new C01961(continuation);
            }
        } else {
            c01961 = new C01961(continuation);
        }
        Object twilioException = c01961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01961.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(twilioException);
                Result.Companion companion = Result.Companion;
                HttpClient httpClient = this.httpClient;
                String str = this.mediaSetUrl;
                HttpRequestBuilder httpRequestBuilder = new HttpRequestBuilder();
                HttpRequestKt.url(httpRequestBuilder, str);
                this.buildHeaders.invoke(httpRequestBuilder);
                HttpMessagePropertiesKt.contentType(httpRequestBuilder, ContentType.Application.INSTANCE.getJson());
                List<String> list2 = list;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new MediaSid((String) it2.next()));
                }
                httpRequestBuilder.setBody(new MediaSetCommand((String) null, arrayList2, 1, (DefaultConstructorMarker) null));
                KType kTypeTypeOf = Reflection.typeOf(MediaSetCommand.class);
                httpRequestBuilder.setBodyType(TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf), Reflection.getOrCreateKotlinClass(MediaSetCommand.class), kTypeTypeOf));
                httpRequestBuilder.setMethod(HttpMethod.Companion.getPost());
                HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                c01961.label = 1;
                twilioException = httpStatement.execute(c01961);
                if (twilioException == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                ResultKt.throwOnFailure(twilioException);
            } else if (i2 == 2) {
                ResultKt.throwOnFailure(twilioException);
                if (twilioException != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.twilio.conversations.media.MediaSetItem>");
                }
                obj = Result.constructor-impl((List) twilioException);
                errorReason = ErrorReason.MediaFetchError;
                th = Result.exceptionOrNull-impl(obj);
                if (th == null) {
                    List list3 = (List) obj;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                    it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((MediaSetItem) it.next()).getMediaResponse());
                    }
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
                    for (MediaResponse mediaResponse : arrayList) {
                        Pair pair = TuplesKt.to(mediaResponse.getSid(), mediaResponse.getLinks().getTemporaryContentUrl());
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    return linkedHashMap;
                }
                c01961.label = 3;
                twilioException = InternalUtilsKt.toTwilioException(th, errorReason, c01961);
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(twilioException);
            }
            throw ((Throwable) twilioException);
            HttpClientCall call = ((HttpResponse) twilioException).getCall();
            KType kTypeTypeOf2 = Reflection.typeOf(List.class, KTypeProjection.Companion.invariant(Reflection.typeOf(MediaSetItem.class)));
            TypeInfo typeInfoTypeInfoImpl = TypeInfoJvmKt.typeInfoImpl(TypesJVMKt.getJavaType(kTypeTypeOf2), Reflection.getOrCreateKotlinClass(List.class), kTypeTypeOf2);
            c01961.label = 2;
            twilioException = call.bodyNullable(typeInfoTypeInfoImpl, c01961);
            if (twilioException != coroutine_suspended) {
                if (twilioException != null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<com.twilio.conversations.media.MediaSetItem>");
                }
                obj = Result.constructor-impl((List) twilioException);
                errorReason = ErrorReason.MediaFetchError;
                th = Result.exceptionOrNull-impl(obj);
                if (th == null) {
                    List list4 = (List) obj;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                    it = list4.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((MediaSetItem) it.next()).getMediaResponse());
                    }
                    linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
                    while (r11.hasNext()) {
                        Pair pair2 = TuplesKt.to(mediaResponse.getSid(), mediaResponse.getLinks().getTemporaryContentUrl());
                        linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
                    }
                    return linkedHashMap;
                }
                c01961.label = 3;
                twilioException = InternalUtilsKt.toTwilioException(th, errorReason, c01961);
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        return coroutine_suspended;
    }

    @Override // com.twilio.conversations.media.MediaTransport
    public void shutdown() {
        this.httpClient.close();
    }
}
