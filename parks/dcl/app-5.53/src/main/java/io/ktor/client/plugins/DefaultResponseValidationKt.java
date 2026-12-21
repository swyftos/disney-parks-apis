package io.ktor.client.plugins;

import com.couchbase.lite.internal.core.C4Constants;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.call.SavedCallKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.util.AttributeKey;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.utils.io.charsets.MalformedInputException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;

/* JADX INFO: compiled from: DefaultResponseValidation.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006\"\u0018\u0010\t\u001a\u00060\u0007j\u0002`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/ktor/client/HttpClientConfig;", "", "addDefaultResponseValidation", "(Lio/ktor/client/HttpClientConfig;)V", "Lio/ktor/util/AttributeKey;", "ValidateMark", "Lio/ktor/util/AttributeKey;", "Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", "LOGGER", "Lorg/slf4j/Logger;", "ktor-client-core"}, k = 2, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DefaultResponseValidationKt {
    private static final AttributeKey<Unit> ValidateMark = new AttributeKey<>("ValidateMark");
    private static final Logger LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.DefaultResponseValidation");

    public static final void addDefaultResponseValidation(final HttpClientConfig<?> httpClientConfig) {
        Intrinsics.checkNotNullParameter(httpClientConfig, "<this>");
        HttpCallValidatorKt.HttpResponseValidator(httpClientConfig, new Function1<HttpCallValidator.Config, Unit>() { // from class: io.ktor.client.plugins.DefaultResponseValidationKt.addDefaultResponseValidation.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((HttpCallValidator.Config) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(HttpCallValidator.Config config) {
                Intrinsics.checkNotNullParameter(config, "$this$HttpResponseValidator");
                config.setExpectSuccess(httpClientConfig.getExpectSuccess());
                config.validateResponse(new C00441(null));
            }

            /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultResponseValidationKt$addDefaultResponseValidation$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: DefaultResponseValidation.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "response", "Lio/ktor/client/statement/HttpResponse;"}, k = 3, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
            @DebugMetadata(c = "io.ktor.client.plugins.DefaultResponseValidationKt$addDefaultResponseValidation$1$1", f = "DefaultResponseValidation.kt", i = {0, 0, 1, 1, 1}, l = {42, C4Constants.EnumeratorFlags.DEFAULT}, m = "invokeSuspend", n = {"response", "statusCode", "response", "exceptionResponse", "statusCode"}, s = {"L$0", "I$0", "L$0", "L$1", "I$0"})
            static final class C00441 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super Unit>, Object> {
                int I$0;
                /* synthetic */ Object L$0;
                Object L$1;
                int label;

                C00441(Continuation<? super C00441> continuation) {
                    super(2, continuation);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00441 c00441 = new C00441(continuation);
                    c00441.L$0 = obj;
                    return c00441;
                }

                public final Object invoke(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
                    return create(httpResponse, continuation).invokeSuspend(Unit.INSTANCE);
                }

                /* JADX WARN: Code duplicated, block: B:38:0x00e2  */
                /* JADX WARN: Code duplicated, block: B:40:0x00e6 A[ADDED_TO_REGION] */
                /* JADX WARN: Code duplicated, block: B:43:0x00ef A[DONT_INVERT] */
                /* JADX WARN: Code duplicated, block: B:44:0x00f1  */
                /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
                public final Object invokeSuspend(Object obj) throws Throwable {
                    HttpResponse httpResponse;
                    int value;
                    Object objSave;
                    HttpResponse response;
                    HttpResponse httpResponse2;
                    int i;
                    HttpResponse httpResponse3;
                    String str;
                    Throwable responseException;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i2 = this.label;
                    try {
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj);
                            httpResponse = (HttpResponse) this.L$0;
                            if (!((Boolean) httpResponse.getCall().getAttributes().get(HttpCallValidatorKt.getExpectSuccessAttributeKey())).booleanValue()) {
                                DefaultResponseValidationKt.LOGGER.trace("Skipping default response validation for " + httpResponse.getCall().getRequest().getUrl());
                                return Unit.INSTANCE;
                            }
                            value = httpResponse.getStatus().getValue();
                            HttpClientCall call = httpResponse.getCall();
                            if (value < 300 || call.getAttributes().contains(DefaultResponseValidationKt.ValidateMark)) {
                                return Unit.INSTANCE;
                            }
                            this.L$0 = httpResponse;
                            this.I$0 = value;
                            this.label = 1;
                            objSave = SavedCallKt.save(call, this);
                            if (objSave != coroutine_suspended) {
                            }
                            return coroutine_suspended;
                        }
                        if (i2 != 1) {
                            if (i2 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            i = this.I$0;
                            httpResponse3 = (HttpResponse) this.L$1;
                            httpResponse2 = (HttpResponse) this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                str = (String) obj;
                            } catch (MalformedInputException unused) {
                                str = "<body failed decoding>";
                            }
                            if (300 > i && i < 400) {
                                responseException = new RedirectResponseException(httpResponse3, str);
                            } else if (400 > i && i < 500) {
                                responseException = new ClientRequestException(httpResponse3, str);
                            } else if (500 > i && i < 600) {
                                responseException = new ServerResponseException(httpResponse3, str);
                            } else {
                                responseException = new ResponseException(httpResponse3, str);
                            }
                            DefaultResponseValidationKt.LOGGER.trace("Default response validation for " + httpResponse2.getCall().getRequest().getUrl() + " failed with " + responseException);
                            throw responseException;
                        }
                        value = this.I$0;
                        HttpResponse httpResponse4 = (HttpResponse) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objSave = obj;
                        httpResponse = httpResponse4;
                        this.L$0 = httpResponse;
                        this.L$1 = response;
                        this.I$0 = value;
                        this.label = 2;
                        Object objBodyAsText$default = HttpResponseKt.bodyAsText$default(response, null, this, 1, null);
                        if (objBodyAsText$default != coroutine_suspended) {
                            HttpResponse httpResponse5 = httpResponse;
                            obj = objBodyAsText$default;
                            httpResponse2 = httpResponse5;
                            i = value;
                            httpResponse3 = response;
                            str = (String) obj;
                            if (300 > i) {
                                if (400 > i) {
                                    if (500 > i) {
                                        responseException = new ResponseException(httpResponse3, str);
                                    } else {
                                        responseException = new ResponseException(httpResponse3, str);
                                    }
                                } else if (500 > i) {
                                    responseException = new ResponseException(httpResponse3, str);
                                } else {
                                    responseException = new ResponseException(httpResponse3, str);
                                }
                            } else if (400 > i) {
                                if (500 > i) {
                                    responseException = new ResponseException(httpResponse3, str);
                                } else {
                                    responseException = new ResponseException(httpResponse3, str);
                                }
                            } else if (500 > i) {
                                responseException = new ResponseException(httpResponse3, str);
                            } else {
                                responseException = new ResponseException(httpResponse3, str);
                            }
                            DefaultResponseValidationKt.LOGGER.trace("Default response validation for " + httpResponse2.getCall().getRequest().getUrl() + " failed with " + responseException);
                            throw responseException;
                        }
                        return coroutine_suspended;
                    } catch (MalformedInputException unused2) {
                        httpResponse2 = httpResponse;
                        i = value;
                        httpResponse3 = response;
                        str = "<body failed decoding>";
                    }
                    HttpClientCall httpClientCall = (HttpClientCall) objSave;
                    httpClientCall.getAttributes().put(DefaultResponseValidationKt.ValidateMark, Unit.INSTANCE);
                    response = httpClientCall.getResponse();
                }
            }
        });
    }
}
