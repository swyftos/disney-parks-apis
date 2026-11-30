package com.disney.wdpro.opp.dine.mvvm.core.data.api.base;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.h0;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.opp.dine.data.services.util.HttpApiClientExtKt;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yp.b;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b'\u0018\u00002\u00020\u0001:\u0002 !B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJA\u0010\u0010\u001a\f\u0012\u0004\u0012\u00028\u00000\u0014R\u00020\u0002\"\u0004\b\u0000\u0010\u000e*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0002¢\u0006\u0004\b\u0010\u0010\u0015J*\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018\"\u0004\b\u0000\u0010\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001f¨\u0006\""}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/httpclient/y;", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/h$a;", "decoder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "appVersionName", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lyp/b;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/httpclient/h$a;Ljava/lang/String;Lcom/disney/wdpro/analytics/o;Lyp/b;)V", "T", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$RequestMethod;", "requestMethod", "url", "Ljava/lang/Class;", "responseModel", "Lcom/disney/wdpro/httpclient/y$a;", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$RequestMethod;Ljava/lang/String;Ljava/lang/Class;)Lcom/disney/wdpro/httpclient/y$a;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$ApiRequestParams;", "params", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/OppResponse;", "makeRequest", "(Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$ApiRequestParams;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/httpclient/h$a;", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/o;", "Lyp/b;", "ApiRequestParams", "RequestMethod", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseApiRequest {
    public static final int $stable = 8;

    @NotNull
    private final String appVersionName;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final h.a decoder;

    @NotNull
    private final b dispatcherProvider;

    @NotNull
    private final y oAuthApiClient;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001 BI\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$ApiRequestParams;", "T", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "url", "Ljava/lang/Class;", "responseModel", "Lcom/disney/wdpro/httpclient/h0;", "errorModel", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$RequestMethod;", "requestMethod", "body", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "akamaiHeader", "<init>", "(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$RequestMethod;Ljava/lang/Object;Z)V", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "Ljava/lang/Class;", "getResponseModel", "()Ljava/lang/Class;", "getErrorModel", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$RequestMethod;", "getRequestMethod", "()Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$RequestMethod;", "Ljava/lang/Object;", "getBody", "()Ljava/lang/Object;", "Z", "getAkamaiHeader", "()Z", "Builder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class ApiRequestParams<T> {
        public static final int $stable = 8;
        private final boolean akamaiHeader;

        @Nullable
        private final Object body;

        @NotNull
        private final Class<? extends h0> errorModel;

        @NotNull
        private final RequestMethod requestMethod;

        @NotNull
        private final Class<T> responseModel;

        @NotNull
        private final String url;

        @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0016R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0017R\u001e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0017R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0018R\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$ApiRequestParams$Builder;", "T", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "url", "Ljava/lang/Class;", "responseModel", "<init>", "(Ljava/lang/String;Ljava/lang/Class;)V", "Lcom/disney/wdpro/httpclient/h0;", "errorModel", "(Ljava/lang/Class;)Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$ApiRequestParams$Builder;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$RequestMethod;", "requestMethod", "(Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$RequestMethod;)Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$ApiRequestParams$Builder;", "body", "(Ljava/lang/Object;)Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$ApiRequestParams$Builder;", "withAkamaiHeader", "()Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$ApiRequestParams$Builder;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$ApiRequestParams;", "build", "()Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$ApiRequestParams;", "Ljava/lang/String;", "Ljava/lang/Class;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$RequestMethod;", "Ljava/lang/Object;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "akamaiHeader", "Z", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nBaseApiRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseApiRequest.kt\ncom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$ApiRequestParams$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
        public static final class Builder<T> {
            public static final int $stable = 8;
            private boolean akamaiHeader;

            @Nullable
            private Object body;

            @NotNull
            private Class<? extends h0> errorModel;

            @NotNull
            private RequestMethod requestMethod;

            @NotNull
            private final Class<T> responseModel;

            @NotNull
            private final String url;

            public Builder(@NotNull String str, @NotNull Class<T> cls) {
                Intrinsics.checkNotNullParameter(str, "url");
                Intrinsics.checkNotNullParameter(cls, "responseModel");
                this.url = str;
                this.responseModel = cls;
                this.errorModel = i0.class;
                this.requestMethod = RequestMethod.GET;
            }

            @NotNull
            public final Builder<T> body(@Nullable Object body) {
                this.body = body;
                return this;
            }

            @NotNull
            public final ApiRequestParams<T> build() {
                return new ApiRequestParams<>(this.url, this.responseModel, this.errorModel, this.requestMethod, this.body, this.akamaiHeader, null);
            }

            @NotNull
            public final Builder<T> errorModel(@NotNull Class<? extends h0> errorModel) {
                Intrinsics.checkNotNullParameter(errorModel, "errorModel");
                this.errorModel = errorModel;
                return this;
            }

            @NotNull
            public final Builder<T> requestMethod(@NotNull RequestMethod requestMethod) {
                Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
                this.requestMethod = requestMethod;
                return this;
            }

            @NotNull
            public final Builder<T> withAkamaiHeader() {
                this.akamaiHeader = true;
                return this;
            }
        }

        public /* synthetic */ ApiRequestParams(String str, Class cls, Class cls2, RequestMethod requestMethod, Object obj, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, cls, cls2, requestMethod, obj, z);
        }

        public final boolean getAkamaiHeader() {
            return this.akamaiHeader;
        }

        @Nullable
        public final Object getBody() {
            return this.body;
        }

        @NotNull
        public final Class<? extends h0> getErrorModel() {
            return this.errorModel;
        }

        @NotNull
        public final RequestMethod getRequestMethod() {
            return this.requestMethod;
        }

        @NotNull
        public final Class<T> getResponseModel() {
            return this.responseModel;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        private ApiRequestParams(String str, Class<T> cls, Class<? extends h0> cls2, RequestMethod requestMethod, Object obj, boolean z) {
            this.url = str;
            this.responseModel = cls;
            this.errorModel = cls2;
            this.requestMethod = requestMethod;
            this.body = obj;
            this.akamaiHeader = z;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/BaseApiRequest$RequestMethod;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "POST", "GET", "PUT", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum RequestMethod {
        POST,
        GET,
        PUT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<RequestMethod> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RequestMethod.values().length];
            try {
                iArr[RequestMethod.POST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RequestMethod.GET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RequestMethod.PUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.core.data.api.base.BaseApiRequest$makeRequest$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/OppResponse;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/OppResponse;"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.core.data.api.base.BaseApiRequest$makeRequest$2", f = "BaseApiRequest.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2<T> extends SuspendLambda implements Function2<p0, Continuation<? super OppResponse<T>>, Object> {
        final /* synthetic */ ApiRequestParams<T> $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(ApiRequestParams<T> apiRequestParams, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$params = apiRequestParams;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BaseApiRequest.this.new AnonymousClass2(this.$params, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BaseApiRequest baseApiRequest = BaseApiRequest.this;
            f0 f0Var = null;
            l.d dVarR = y.a.d(baseApiRequest.requestMethod(baseApiRequest.oAuthApiClient, this.$params.getRequestMethod(), this.$params.getUrl(), this.$params.getResponseModel()), (List) null, 1, (Object) null).q(60000).v(60000).d().r(this.$params.getErrorModel());
            Intrinsics.checkNotNullExpressionValue(dVarR, "withErrorPayload(...)");
            Object body = this.$params.getBody();
            if (body != null) {
                dVarR.p(body);
            }
            if (this.$params.getAkamaiHeader()) {
                dVarR.o();
            }
            String currentSessionId = BaseApiRequest.this.crashHelper.getCurrentSessionId();
            Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
            HttpApiClientExtKt.setupMooRequestBuilder(HttpApiClientExtKt.withNewRelicHeader(dVarR, currentSessionId), BaseApiRequest.this.decoder, BaseApiRequest.this.appVersionName);
            try {
                f0 f0VarI = dVarR.i();
                e = null;
                f0Var = f0VarI;
            } catch (Exception e) {
                e = e;
                this.$params.getUrl();
            }
            return new OppResponse(f0Var, e);
        }

        public final Object invoke(p0 p0Var, Continuation<? super OppResponse<T>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public BaseApiRequest(@NotNull y yVar, @NotNull h.a aVar, @NotNull String str, @NotNull o oVar, @NotNull b bVar) {
        Intrinsics.checkNotNullParameter(yVar, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(aVar, "decoder");
        Intrinsics.checkNotNullParameter(str, "appVersionName");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        this.oAuthApiClient = yVar;
        this.decoder = aVar;
        this.appVersionName = str;
        this.crashHelper = oVar;
        this.dispatcherProvider = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final <T> y.a<T> requestMethod(y yVar, RequestMethod requestMethod, String str, Class<T> cls) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[requestMethod.ordinal()];
        if (i == 1) {
            return yVar.d(str, cls);
        }
        if (i == 2) {
            return yVar.c(str, cls);
        }
        if (i == 3) {
            return yVar.e(str, cls);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    public final <T> Object makeRequest(@NotNull ApiRequestParams<T> apiRequestParams, @NotNull Continuation<? super OppResponse<T>> continuation) {
        return i.g(this.dispatcherProvider.io(), new AnonymousClass2(apiRequestParams, null), continuation);
    }
}
