package io.ktor.client.plugins;

import com.couchbase.lite.internal.core.C4Constants;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.http.ContentType;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.TextContent;
import io.ktor.util.ByteChannelsKt;
import io.ktor.util.PlatformUtils;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelKt;
import io.ktor.utils.io.CoroutinesKt;
import io.ktor.utils.io.WriterJob;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.Input;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import org.slf4j.Logger;

/* JADX INFO: compiled from: DefaultTransform.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005\"\u0012\u0010\u0000\u001a\u00060\u0001j\u0002`\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"LOGGER", "Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", "defaultTransformers", "", "Lio/ktor/client/HttpClient;", "ktor-client-core"}, k = 2, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DefaultTransformKt {
    private static final Logger LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.defaultTransformers");

    /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1, reason: invalid class name */
    /* JADX INFO: compiled from: DefaultTransform.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "body"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1", f = "DefaultTransform.kt", i = {}, l = {57}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function3<PipelineContext<Object, HttpRequestBuilder>, Object, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = pipelineContext;
            anonymousClass1.L$1 = obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            OutgoingContent outgoingContentPlatformRequestDefaultTransform;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final PipelineContext pipelineContext = (PipelineContext) this.L$0;
                final Object obj2 = this.L$1;
                HeadersBuilder headers = ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders();
                HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
                if (headers.get(httpHeaders.getAccept()) == null) {
                    ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders().append(httpHeaders.getAccept(), "*/*");
                }
                final ContentType contentType = HttpMessagePropertiesKt.contentType((HttpMessageBuilder) pipelineContext.getContext());
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    if (contentType == null) {
                        contentType = ContentType.Text.INSTANCE.getPlain();
                    }
                    outgoingContentPlatformRequestDefaultTransform = new TextContent(str, contentType, null, 4, null);
                } else if (obj2 instanceof byte[]) {
                    outgoingContentPlatformRequestDefaultTransform = new OutgoingContent.ByteArrayContent(contentType, obj2) { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$content$1
                        final /* synthetic */ Object $body;
                        private final long contentLength;
                        private final ContentType contentType;

                        {
                            this.$body = obj2;
                            this.contentType = contentType == null ? ContentType.Application.INSTANCE.getOctetStream() : contentType;
                            this.contentLength = ((byte[]) obj2).length;
                        }

                        @Override // io.ktor.http.content.OutgoingContent
                        public ContentType getContentType() {
                            return this.contentType;
                        }

                        @Override // io.ktor.http.content.OutgoingContent
                        public Long getContentLength() {
                            return Long.valueOf(this.contentLength);
                        }

                        @Override // io.ktor.http.content.OutgoingContent.ByteArrayContent
                        /* JADX INFO: renamed from: bytes */
                        public byte[] getBytes() {
                            return (byte[]) this.$body;
                        }
                    };
                } else if (obj2 instanceof ByteReadChannel) {
                    outgoingContentPlatformRequestDefaultTransform = new OutgoingContent.ReadChannelContent(pipelineContext, contentType, obj2) { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$content$2
                        final /* synthetic */ Object $body;
                        private final Long contentLength;
                        private final ContentType contentType;

                        {
                            this.$body = obj2;
                            String str2 = pipelineContext.getContext().getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
                            this.contentLength = str2 != null ? Long.valueOf(Long.parseLong(str2)) : null;
                            this.contentType = contentType == null ? ContentType.Application.INSTANCE.getOctetStream() : contentType;
                        }

                        @Override // io.ktor.http.content.OutgoingContent
                        public Long getContentLength() {
                            return this.contentLength;
                        }

                        @Override // io.ktor.http.content.OutgoingContent
                        public ContentType getContentType() {
                            return this.contentType;
                        }

                        @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
                        /* JADX INFO: renamed from: readFrom */
                        public ByteReadChannel getChannel() {
                            return (ByteReadChannel) this.$body;
                        }
                    };
                } else {
                    outgoingContentPlatformRequestDefaultTransform = obj2 instanceof OutgoingContent ? (OutgoingContent) obj2 : DefaultTransformersJvmKt.platformRequestDefaultTransform(contentType, (HttpRequestBuilder) pipelineContext.getContext(), obj2);
                }
                if ((outgoingContentPlatformRequestDefaultTransform != null ? outgoingContentPlatformRequestDefaultTransform.getContentType() : null) != null) {
                    ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders().remove(httpHeaders.getContentType());
                    DefaultTransformKt.LOGGER.trace("Transformed with default transformers request body for " + ((HttpRequestBuilder) pipelineContext.getContext()).getUrl() + " from " + Reflection.getOrCreateKotlinClass(obj2.getClass()));
                    this.L$0 = null;
                    this.label = 1;
                    if (pipelineContext.proceedWith(outgoingContentPlatformRequestDefaultTransform, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public static final void defaultTransformers(HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(httpClient, "<this>");
        httpClient.getRequestPipeline().intercept(HttpRequestPipeline.INSTANCE.getRender(), new AnonymousClass1(null));
        httpClient.getResponsePipeline().intercept(HttpResponsePipeline.INSTANCE.getParse(), new AnonymousClass2(null));
        DefaultTransformersJvmKt.platformResponseDefaultTransformers(httpClient);
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2, reason: invalid class name */
    /* JADX INFO: compiled from: DefaultTransform.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "<name for destructuring parameter 0>"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2", f = "DefaultTransform.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 5, 6, 6, 7, 7, 8, 8}, l = {68, 72, 72, 78, 78, 82, 90, 116, 121}, m = "invokeSuspend", n = {"$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info", "response", "$this$intercept", "info", "$this$intercept", "info", "$this$intercept", "info"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nDefaultTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultTransform.kt\nio/ktor/client/plugins/DefaultTransformKt$defaultTransformers$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1#2:145\n*E\n"})
    static final class AnonymousClass2 extends SuspendLambda implements Function3<PipelineContext<HttpResponseContainer, HttpClientCall>, HttpResponseContainer, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
        }

        public final Object invoke(PipelineContext<HttpResponseContainer, HttpClientCall> pipelineContext, HttpResponseContainer httpResponseContainer, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = pipelineContext;
            anonymousClass2.L$1 = httpResponseContainer;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x015e  */
        /* JADX WARN: Code duplicated, block: B:51:0x01b4  */
        /* JADX WARN: Code duplicated, block: B:64:0x01f9  */
        /* JADX WARN: Code duplicated, block: B:73:0x022a  */
        /* JADX WARN: Code duplicated, block: B:76:0x022e  */
        /* JADX WARN: Code duplicated, block: B:81:0x0268  */
        /* JADX WARN: Code duplicated, block: B:98:0x02f1  */
        /* JADX WARN: Instruction removed from duplicated block: B:76:0x022e, please report this as an issue */
        /* JADX WARN: Instruction removed from duplicated block: B:98:0x02f1, please report this as an issue */
        public final Object invokeSuspend(Object obj) {
            PipelineContext pipelineContext;
            TypeInfo expectedType;
            HttpResponse response;
            Object objProceedWith;
            PipelineContext pipelineContext2;
            Object objProceedWith2;
            Object byteArray;
            PipelineContext pipelineContext3;
            Object remaining$default;
            PipelineContext pipelineContext4;
            PipelineContext pipelineContext5;
            TypeInfo typeInfo;
            Object remaining$default2;
            PipelineContext pipelineContext6;
            PipelineContext pipelineContext7;
            Object objProceedWith3;
            Object objProceedWith4;
            PipelineContext pipelineContext8;
            Object objProceedWith5;
            byte[] bArr;
            Long lContentLength;
            boolean z;
            Object objProceedWith6;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            HttpResponseContainer httpResponseContainer = null;
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    pipelineContext = (PipelineContext) this.L$0;
                    HttpResponseContainer httpResponseContainer2 = (HttpResponseContainer) this.L$1;
                    expectedType = httpResponseContainer2.getExpectedType();
                    Object response2 = httpResponseContainer2.getResponse();
                    if (!(response2 instanceof ByteReadChannel)) {
                        return Unit.INSTANCE;
                    }
                    response = ((HttpClientCall) pipelineContext.getContext()).getResponse();
                    KClass<?> type = expectedType.getType();
                    if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(Unit.class))) {
                        ByteReadChannelKt.cancel((ByteReadChannel) response2);
                        HttpResponseContainer httpResponseContainer3 = new HttpResponseContainer(expectedType, Unit.INSTANCE);
                        this.L$0 = pipelineContext;
                        this.L$1 = expectedType;
                        this.label = 1;
                        objProceedWith3 = pipelineContext.proceedWith(httpResponseContainer3, this);
                        if (objProceedWith3 != coroutine_suspended) {
                            pipelineContext2 = pipelineContext;
                            httpResponseContainer = (HttpResponseContainer) objProceedWith3;
                            pipelineContext = pipelineContext2;
                            if (httpResponseContainer != null) {
                                DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                            }
                            return Unit.INSTANCE;
                        }
                    } else if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                        this.L$0 = pipelineContext;
                        this.L$1 = expectedType;
                        this.L$2 = pipelineContext;
                        this.L$3 = expectedType;
                        this.label = 2;
                        remaining$default2 = ByteReadChannel.DefaultImpls.readRemaining$default((ByteReadChannel) response2, 0L, this, 1, null);
                        if (remaining$default2 != coroutine_suspended) {
                            pipelineContext6 = pipelineContext;
                            pipelineContext7 = pipelineContext6;
                            typeInfo = expectedType;
                            HttpResponseContainer httpResponseContainer4 = new HttpResponseContainer(expectedType, Boxing.boxInt(Integer.parseInt(Input.readText$default((Input) remaining$default2, 0, 0, 3, null))));
                            this.L$0 = pipelineContext7;
                            this.L$1 = typeInfo;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 3;
                            objProceedWith4 = pipelineContext6.proceedWith(httpResponseContainer4, this);
                            if (objProceedWith4 != coroutine_suspended) {
                                pipelineContext8 = pipelineContext7;
                                httpResponseContainer = (HttpResponseContainer) objProceedWith4;
                                pipelineContext = pipelineContext8;
                                expectedType = typeInfo;
                                if (httpResponseContainer != null) {
                                    DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    } else {
                        if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(ByteReadPacket.class)) ? true : Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(Input.class))) {
                            this.L$0 = pipelineContext;
                            this.L$1 = expectedType;
                            this.L$2 = pipelineContext;
                            this.L$3 = expectedType;
                            this.label = 4;
                            remaining$default = ByteReadChannel.DefaultImpls.readRemaining$default((ByteReadChannel) response2, 0L, this, 1, null);
                            if (remaining$default != coroutine_suspended) {
                                pipelineContext4 = pipelineContext;
                                pipelineContext5 = pipelineContext4;
                                typeInfo = expectedType;
                                HttpResponseContainer httpResponseContainer5 = new HttpResponseContainer(expectedType, remaining$default);
                                this.L$0 = pipelineContext5;
                                this.L$1 = typeInfo;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.label = 5;
                                objProceedWith5 = pipelineContext4.proceedWith(httpResponseContainer5, this);
                                if (objProceedWith5 != coroutine_suspended) {
                                    pipelineContext8 = pipelineContext5;
                                    httpResponseContainer = (HttpResponseContainer) objProceedWith5;
                                    pipelineContext = pipelineContext8;
                                    expectedType = typeInfo;
                                    if (httpResponseContainer != null) {
                                        DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        } else if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(byte[].class))) {
                            this.L$0 = pipelineContext;
                            this.L$1 = expectedType;
                            this.L$2 = response;
                            this.label = 6;
                            byteArray = ByteChannelsKt.toByteArray((ByteReadChannel) response2, this);
                            if (byteArray != coroutine_suspended) {
                                pipelineContext3 = pipelineContext;
                                bArr = (byte[]) byteArray;
                                lContentLength = HttpMessagePropertiesKt.contentLength(response);
                                if (PlatformUtils.INSTANCE.getIS_BROWSER() && response.getHeaders().get(HttpHeaders.INSTANCE.getContentEncoding()) == null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                boolean zAreEqual = Intrinsics.areEqual(((HttpClientCall) pipelineContext3.getContext()).getRequest().getMethod(), HttpMethod.INSTANCE.getHead());
                                if (z && !zAreEqual && lContentLength != null && lContentLength.longValue() > 0) {
                                    if (!(bArr.length == ((int) lContentLength.longValue()))) {
                                        throw new IllegalStateException(("Expected " + lContentLength + ", actual " + bArr.length).toString());
                                    }
                                }
                                HttpResponseContainer httpResponseContainer6 = new HttpResponseContainer(expectedType, bArr);
                                this.L$0 = pipelineContext3;
                                this.L$1 = expectedType;
                                this.L$2 = null;
                                this.label = 7;
                                objProceedWith6 = pipelineContext3.proceedWith(httpResponseContainer6, this);
                                if (objProceedWith6 != coroutine_suspended) {
                                    pipelineContext2 = pipelineContext3;
                                    httpResponseContainer = (HttpResponseContainer) objProceedWith6;
                                    pipelineContext = pipelineContext2;
                                    if (httpResponseContainer != null) {
                                        DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        } else {
                            if (!Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(ByteReadChannel.class))) {
                                if (Intrinsics.areEqual(type, Reflection.getOrCreateKotlinClass(HttpStatusCode.class))) {
                                    ByteReadChannelKt.cancel((ByteReadChannel) response2);
                                    HttpResponseContainer httpResponseContainer7 = new HttpResponseContainer(expectedType, response.getStatus());
                                    this.L$0 = pipelineContext;
                                    this.L$1 = expectedType;
                                    this.label = 9;
                                    objProceedWith = pipelineContext.proceedWith(httpResponseContainer7, this);
                                    if (objProceedWith != coroutine_suspended) {
                                        pipelineContext2 = pipelineContext;
                                        httpResponseContainer = (HttpResponseContainer) objProceedWith;
                                        pipelineContext = pipelineContext2;
                                    }
                                }
                                if (httpResponseContainer != null) {
                                    DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                                }
                                return Unit.INSTANCE;
                            }
                            final CompletableJob completableJobJob = JobKt.Job(response.getCoroutineContext().get(Job.Key));
                            WriterJob writerJobWriter$default = CoroutinesKt.writer$default((CoroutineScope) pipelineContext, response.getCoroutineContext(), false, (Function2) new DefaultTransformKt$defaultTransformers$2$result$channel$1(response2, response, null), 2, (Object) null);
                            writerJobWriter$default.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2$result$channel$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                    invoke((Throwable) obj2);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Throwable th) {
                                    completableJobJob.complete();
                                }
                            });
                            HttpResponseContainer httpResponseContainer8 = new HttpResponseContainer(expectedType, writerJobWriter$default.getChannel());
                            this.L$0 = pipelineContext;
                            this.L$1 = expectedType;
                            this.label = 8;
                            objProceedWith2 = pipelineContext.proceedWith(httpResponseContainer8, this);
                            if (objProceedWith2 != coroutine_suspended) {
                                pipelineContext2 = pipelineContext;
                                httpResponseContainer = (HttpResponseContainer) objProceedWith2;
                                pipelineContext = pipelineContext2;
                                if (httpResponseContainer != null) {
                                    DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                                }
                                return Unit.INSTANCE;
                            }
                        }
                    }
                    return coroutine_suspended;
                case 1:
                    TypeInfo typeInfo2 = (TypeInfo) this.L$1;
                    pipelineContext2 = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    expectedType = typeInfo2;
                    objProceedWith3 = obj;
                    httpResponseContainer = (HttpResponseContainer) objProceedWith3;
                    pipelineContext = pipelineContext2;
                    if (httpResponseContainer != null) {
                        DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                    }
                    return Unit.INSTANCE;
                case 2:
                    TypeInfo typeInfo3 = (TypeInfo) this.L$3;
                    pipelineContext6 = (PipelineContext) this.L$2;
                    typeInfo = (TypeInfo) this.L$1;
                    pipelineContext7 = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    expectedType = typeInfo3;
                    remaining$default2 = obj;
                    HttpResponseContainer httpResponseContainer9 = new HttpResponseContainer(expectedType, Boxing.boxInt(Integer.parseInt(Input.readText$default((Input) remaining$default2, 0, 0, 3, null))));
                    this.L$0 = pipelineContext7;
                    this.L$1 = typeInfo;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 3;
                    objProceedWith4 = pipelineContext6.proceedWith(httpResponseContainer9, this);
                    if (objProceedWith4 != coroutine_suspended) {
                        pipelineContext8 = pipelineContext7;
                        httpResponseContainer = (HttpResponseContainer) objProceedWith4;
                        pipelineContext = pipelineContext8;
                        expectedType = typeInfo;
                        if (httpResponseContainer != null) {
                            DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                case 3:
                    TypeInfo typeInfo4 = (TypeInfo) this.L$1;
                    pipelineContext8 = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    typeInfo = typeInfo4;
                    objProceedWith4 = obj;
                    httpResponseContainer = (HttpResponseContainer) objProceedWith4;
                    pipelineContext = pipelineContext8;
                    expectedType = typeInfo;
                    if (httpResponseContainer != null) {
                        DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                    }
                    return Unit.INSTANCE;
                case 4:
                    TypeInfo typeInfo5 = (TypeInfo) this.L$3;
                    pipelineContext4 = (PipelineContext) this.L$2;
                    typeInfo = (TypeInfo) this.L$1;
                    pipelineContext5 = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    expectedType = typeInfo5;
                    remaining$default = obj;
                    HttpResponseContainer httpResponseContainer10 = new HttpResponseContainer(expectedType, remaining$default);
                    this.L$0 = pipelineContext5;
                    this.L$1 = typeInfo;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 5;
                    objProceedWith5 = pipelineContext4.proceedWith(httpResponseContainer10, this);
                    if (objProceedWith5 != coroutine_suspended) {
                        pipelineContext8 = pipelineContext5;
                        httpResponseContainer = (HttpResponseContainer) objProceedWith5;
                        pipelineContext = pipelineContext8;
                        expectedType = typeInfo;
                        if (httpResponseContainer != null) {
                            DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                case 5:
                    TypeInfo typeInfo6 = (TypeInfo) this.L$1;
                    pipelineContext8 = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    typeInfo = typeInfo6;
                    objProceedWith5 = obj;
                    httpResponseContainer = (HttpResponseContainer) objProceedWith5;
                    pipelineContext = pipelineContext8;
                    expectedType = typeInfo;
                    if (httpResponseContainer != null) {
                        DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                    }
                    return Unit.INSTANCE;
                case 6:
                    HttpResponse httpResponse = (HttpResponse) this.L$2;
                    TypeInfo typeInfo7 = (TypeInfo) this.L$1;
                    pipelineContext3 = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    expectedType = typeInfo7;
                    response = httpResponse;
                    byteArray = obj;
                    bArr = (byte[]) byteArray;
                    lContentLength = HttpMessagePropertiesKt.contentLength(response);
                    if (PlatformUtils.INSTANCE.getIS_BROWSER()) {
                        z = false;
                    } else {
                        z = false;
                    }
                    boolean zAreEqual2 = Intrinsics.areEqual(((HttpClientCall) pipelineContext3.getContext()).getRequest().getMethod(), HttpMethod.INSTANCE.getHead());
                    if (z) {
                        if (!(bArr.length == ((int) lContentLength.longValue()))) {
                            throw new IllegalStateException(("Expected " + lContentLength + ", actual " + bArr.length).toString());
                        }
                    }
                    HttpResponseContainer httpResponseContainer11 = new HttpResponseContainer(expectedType, bArr);
                    this.L$0 = pipelineContext3;
                    this.L$1 = expectedType;
                    this.L$2 = null;
                    this.label = 7;
                    objProceedWith6 = pipelineContext3.proceedWith(httpResponseContainer11, this);
                    if (objProceedWith6 != coroutine_suspended) {
                        pipelineContext2 = pipelineContext3;
                        httpResponseContainer = (HttpResponseContainer) objProceedWith6;
                        pipelineContext = pipelineContext2;
                        if (httpResponseContainer != null) {
                            DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                        }
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                case 7:
                    TypeInfo typeInfo8 = (TypeInfo) this.L$1;
                    pipelineContext2 = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    expectedType = typeInfo8;
                    objProceedWith6 = obj;
                    httpResponseContainer = (HttpResponseContainer) objProceedWith6;
                    pipelineContext = pipelineContext2;
                    if (httpResponseContainer != null) {
                        DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                    }
                    return Unit.INSTANCE;
                case 8:
                    TypeInfo typeInfo9 = (TypeInfo) this.L$1;
                    pipelineContext2 = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    expectedType = typeInfo9;
                    objProceedWith2 = obj;
                    httpResponseContainer = (HttpResponseContainer) objProceedWith2;
                    pipelineContext = pipelineContext2;
                    if (httpResponseContainer != null) {
                        DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                    }
                    return Unit.INSTANCE;
                case 9:
                    TypeInfo typeInfo10 = (TypeInfo) this.L$1;
                    pipelineContext2 = (PipelineContext) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    expectedType = typeInfo10;
                    objProceedWith = obj;
                    httpResponseContainer = (HttpResponseContainer) objProceedWith;
                    pipelineContext = pipelineContext2;
                    if (httpResponseContainer != null) {
                        DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }
}
