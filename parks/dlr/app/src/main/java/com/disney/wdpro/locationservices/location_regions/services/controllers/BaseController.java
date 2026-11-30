package com.disney.wdpro.locationservices.location_regions.services.controllers;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.locationservices.location_regions.services.models.common.LocationServicesSDKClientVersion;
import com.disney.wdpro.ma_auth_http_client.HttpRequestBuilderExtensionKt;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0001/B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\r\u001a\u0016\u0012\u0004\u0012\u00028\u00010\nR\u00020\fj\b\u0012\u0004\u0012\u00028\u0001`\u000b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u000f\u001a\u0016\u0012\u0004\u0012\u00028\u00010\nR\u00020\fj\b\u0012\u0004\u0012\u00028\u0001`\u000b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ1\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00028\u00010\nR\u00020\fj\b\u0012\u0004\u0012\u00028\u0001`\u000b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ1\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00028\u00010\nR\u00020\fj\b\u0012\u0004\u0012\u00028\u0001`\u000b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ1\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00028\u00010\nR\u00020\fj\b\u0012\u0004\u0012\u00028\u0001`\u000b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J/\u0010\u0017\u001a\f\u0012\u0004\u0012\u00028\u00010\nR\u00020\f*\f\u0012\u0004\u0012\u00028\u00010\nR\u00020\f2\u0006\u0010\u0016\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J/\u0010\u0019\u001a\f\u0012\u0004\u0012\u00028\u00010\nR\u00020\f*\f\u0012\u0004\u0012\u00028\u00010\nR\u00020\f2\u0006\u0010\u0016\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J/\u0010\u001a\u001a\f\u0012\u0004\u0012\u00028\u00010\nR\u00020\f*\f\u0012\u0004\u0012\u00028\u00010\nR\u00020\f2\u0006\u0010\u0016\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u0018J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0012H&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0016\u001a\u00028\u0000H&¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010 2\u0006\u0010\u0016\u001a\u00028\u0000¢\u0006\u0004\b!\u0010\"J\u0019\u0010#\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b#\u0010$J#\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0%2\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b&\u0010'J#\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0%2\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b(\u0010'J#\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010 0)2\u0006\u0010\u0016\u001a\u00028\u0000¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController;", "P", "R", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;", "config", "<init>", "(Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;)V", "Ljava/lang/Class;", "clazz", "Lcom/disney/wdpro/httpclient/l$d;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/HttpRequestBuilder;", "Lcom/disney/wdpro/httpclient/l;", "get", "(Ljava/lang/Class;)Lcom/disney/wdpro/httpclient/l$d;", "post", "put", "delete", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType;", "restRequestType", "getRequestBuilders", "(Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType;)Lcom/disney/wdpro/httpclient/l$d;", "parameters", "appendHeaderParamsIfPresent", "(Lcom/disney/wdpro/httpclient/l$d;Ljava/lang/Object;)Lcom/disney/wdpro/httpclient/l$d;", "appendQueryParamsIfPresent", "appendRequestBodyIfPresent", "getRestRequestType", "()Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "endpoint", "(Ljava/lang/Object;)Ljava/lang/String;", "Lcom/disney/wdpro/httpclient/f0;", "execute", "(Ljava/lang/Object;)Lcom/disney/wdpro/httpclient/f0;", "getRequestBody", "(Ljava/lang/Object;)Ljava/lang/Object;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getHeaderParametersMap", "(Ljava/lang/Object;)Ljava/util/Map;", "getQueryParametersMap", "Ljava/util/concurrent/Future;", "async", "(Ljava/lang/Object;)Ljava/util/concurrent/Future;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;", "getConfig", "()Lcom/disney/wdpro/locationservices/location_regions/services/controllers/ControllerConfiguration;", "RestRequestType", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseController.kt\ncom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,101:1\n216#2,2:102\n216#2,2:104\n*S KotlinDebug\n*F\n+ 1 BaseController.kt\ncom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController\n*L\n62#1:102,2\n71#1:104,2\n*E\n"})
public abstract class BaseController<P, R> {

    @NotNull
    private final ControllerConfiguration config;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0004\b\u0002\u0010\u00012\u00020\u0002:\u0004\t\n\u000b\fB\u0017\b\u0004\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType;", "C", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "clazz", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "getClazz", "()Ljava/lang/Class;", "Get", "Post", "Put", "Delete", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType$Delete;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType$Get;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType$Post;", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType$Put;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class RestRequestType<C> {

        @NotNull
        private final Class<C> clazz;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0003\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00030\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00030\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType$Delete;", "C", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType;", "clazz", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "getClazz", "()Ljava/lang/Class;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Delete<C> extends RestRequestType<C> {

            @NotNull
            private final Class<C> clazz;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Delete(@NotNull Class<C> cls) {
                super(cls, null);
                Intrinsics.checkNotNullParameter(cls, "clazz");
                this.clazz = cls;
            }

            @Override // com.disney.wdpro.locationservices.location_regions.services.controllers.BaseController.RestRequestType
            @NotNull
            public Class<C> getClazz() {
                return this.clazz;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0003\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00030\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00030\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType$Get;", "C", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType;", "clazz", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "getClazz", "()Ljava/lang/Class;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Get<C> extends RestRequestType<C> {

            @NotNull
            private final Class<C> clazz;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Get(@NotNull Class<C> cls) {
                super(cls, null);
                Intrinsics.checkNotNullParameter(cls, "clazz");
                this.clazz = cls;
            }

            @Override // com.disney.wdpro.locationservices.location_regions.services.controllers.BaseController.RestRequestType
            @NotNull
            public Class<C> getClazz() {
                return this.clazz;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0003\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00030\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00030\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType$Post;", "C", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType;", "clazz", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "getClazz", "()Ljava/lang/Class;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Post<C> extends RestRequestType<C> {

            @NotNull
            private final Class<C> clazz;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Post(@NotNull Class<C> cls) {
                super(cls, null);
                Intrinsics.checkNotNullParameter(cls, "clazz");
                this.clazz = cls;
            }

            @Override // com.disney.wdpro.locationservices.location_regions.services.controllers.BaseController.RestRequestType
            @NotNull
            public Class<C> getClazz() {
                return this.clazz;
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0003\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00030\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00030\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType$Put;", "C", "Lcom/disney/wdpro/locationservices/location_regions/services/controllers/BaseController$RestRequestType;", "clazz", "Ljava/lang/Class;", "<init>", "(Ljava/lang/Class;)V", "getClazz", "()Ljava/lang/Class;", "location-regions_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Put<C> extends RestRequestType<C> {

            @NotNull
            private final Class<C> clazz;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Put(@NotNull Class<C> cls) {
                super(cls, null);
                Intrinsics.checkNotNullParameter(cls, "clazz");
                this.clazz = cls;
            }

            @Override // com.disney.wdpro.locationservices.location_regions.services.controllers.BaseController.RestRequestType
            @NotNull
            public Class<C> getClazz() {
                return this.clazz;
            }
        }

        public /* synthetic */ RestRequestType(Class cls, DefaultConstructorMarker defaultConstructorMarker) {
            this(cls);
        }

        @NotNull
        public Class<C> getClazz() {
            return this.clazz;
        }

        private RestRequestType(Class<C> cls) {
            this.clazz = cls;
        }
    }

    public BaseController(@NotNull ControllerConfiguration controllerConfiguration) {
        Intrinsics.checkNotNullParameter(controllerConfiguration, "config");
        this.config = controllerConfiguration;
    }

    private final l.d<R> appendHeaderParamsIfPresent(l.d<R> dVar, P p) {
        for (Map.Entry entry : MapsKt.plus(getHeaderParametersMap(p), new Pair(LocationServicesSDKClientVersion.SDK_VERSION_NAME, this.config.getSdkClientVersion().getVersion())).entrySet()) {
            dVar.t((String) entry.getKey(), (String) entry.getValue());
        }
        return dVar;
    }

    private final l.d<R> appendQueryParamsIfPresent(l.d<R> dVar, P p) {
        for (Map.Entry entry : MapsKt.plus(getQueryParametersMap(p), new Pair(LocationServicesSDKClientVersion.SDK_VERSION_NAME, this.config.getSdkClientVersion().getVersion())).entrySet()) {
            dVar.u((String) entry.getKey(), (String) entry.getValue());
        }
        return dVar;
    }

    private final l.d<R> appendRequestBodyIfPresent(l.d<R> dVar, P p) {
        Object requestBody = getRequestBody(p);
        if (requestBody == null) {
            return dVar;
        }
        l.d<R> dVarW = dVar.p(requestBody).w(this.config.getEncoder());
        Intrinsics.checkNotNullExpressionValue(dVarW, "withRequestEncoder(...)");
        return dVarW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l.d<R> delete(Class<R> clazz) {
        l.d<R> dVarF = this.config.getApiClient().f(this.config.getEnvironment().getLocationServicesBaseUrl(), clazz);
        Intrinsics.checkNotNullExpressionValue(dVarF, "delete(...)");
        return dVarF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l.d<R> get(Class<R> clazz) {
        l.d<R> dVarG = this.config.getApiClient().g(this.config.getEnvironment().getLocationServicesBaseUrl(), clazz);
        Intrinsics.checkNotNullExpressionValue(dVarG, "get(...)");
        return dVarG;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final l.d<R> getRequestBuilders(RestRequestType<R> restRequestType) throws NoWhenBranchMatchedException {
        Function1 baseController$getRequestBuilders$restFun$4;
        if (restRequestType instanceof RestRequestType.Get) {
            baseController$getRequestBuilders$restFun$4 = new BaseController$getRequestBuilders$restFun$1(this);
        } else if (restRequestType instanceof RestRequestType.Post) {
            baseController$getRequestBuilders$restFun$4 = new BaseController$getRequestBuilders$restFun$2(this);
        } else if (restRequestType instanceof RestRequestType.Put) {
            baseController$getRequestBuilders$restFun$4 = new BaseController$getRequestBuilders$restFun$3(this);
        } else {
            if (!(restRequestType instanceof RestRequestType.Delete)) {
                throw new NoWhenBranchMatchedException();
            }
            baseController$getRequestBuilders$restFun$4 = new BaseController$getRequestBuilders$restFun$4(this);
        }
        return (l.d) baseController$getRequestBuilders$restFun$4.invoke(restRequestType.getClazz());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l.d<R> post(Class<R> clazz) {
        l.d<R> dVarI = this.config.getApiClient().i(this.config.getEnvironment().getLocationServicesBaseUrl(), clazz);
        Intrinsics.checkNotNullExpressionValue(dVarI, "post(...)");
        return dVarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final l.d<R> put(Class<R> clazz) {
        l.d<R> dVarJ = this.config.getApiClient().j(this.config.getEnvironment().getLocationServicesBaseUrl(), clazz);
        Intrinsics.checkNotNullExpressionValue(dVarJ, "put(...)");
        return dVarJ;
    }

    @NotNull
    public final Future<f0<R>> async(P parameters) {
        l.d dVarF = HttpRequestBuilderExtensionKt.setInterceptor(getRequestBuilders(getRestRequestType()), this.config.getInterceptor()).f(endpoint(parameters));
        Intrinsics.checkNotNullExpressionValue(dVarF, "appendEncodedPath(...)");
        Future<f0<R>> futureJ = HttpRequestBuilderExtensionKt.asJson(dVarF).y(this.config.getDecoder()).j();
        Intrinsics.checkNotNullExpressionValue(futureJ, "executeAsync(...)");
        return futureJ;
    }

    @NotNull
    public abstract String endpoint(P parameters);

    @NotNull
    public final f0<R> execute(P parameters) {
        l.d dVarF = HttpRequestBuilderExtensionKt.setInterceptor(getRequestBuilders(getRestRequestType()), this.config.getInterceptor()).f(endpoint(parameters));
        Intrinsics.checkNotNullExpressionValue(dVarF, "appendEncodedPath(...)");
        l.d<R> dVarY = HttpRequestBuilderExtensionKt.asJson(dVarF).y(this.config.getDecoder());
        Intrinsics.checkNotNullExpressionValue(dVarY, "withResponseDecoder(...)");
        f0<R> f0VarI = appendRequestBodyIfPresent(appendQueryParamsIfPresent(appendHeaderParamsIfPresent(dVarY, parameters), parameters), parameters).i();
        Intrinsics.checkNotNullExpressionValue(f0VarI, "execute(...)");
        return f0VarI;
    }

    @NotNull
    public final ControllerConfiguration getConfig() {
        return this.config;
    }

    @NotNull
    public Map<String, String> getHeaderParametersMap(P parameters) {
        return MapsKt.emptyMap();
    }

    @NotNull
    public Map<String, String> getQueryParametersMap(P parameters) {
        return MapsKt.emptyMap();
    }

    @Nullable
    public Object getRequestBody(P parameters) {
        return null;
    }

    @NotNull
    public abstract RestRequestType<R> getRestRequestType();
}
