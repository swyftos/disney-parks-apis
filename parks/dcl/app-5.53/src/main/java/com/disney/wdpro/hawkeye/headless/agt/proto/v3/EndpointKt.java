package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.kotlin.DslMap;
import com.google.protobuf.kotlin.DslProxy;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EndpointKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EndpointKt {
    public static final EndpointKt INSTANCE = new EndpointKt();

    /* JADX INFO: compiled from: EndpointKt.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\b\b\u0007\u0018\u0000 +2\u00020\u0001:\u0002+,B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0017\u001a\u00020\u0018H\u0001J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010\u001c\u001a\u00020\u001dJ#\u0010\u001e\u001a\u00020\u001a*\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0002\b\u001fJ3\u0010 \u001a\u00020\u001a*\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\"J7\u0010#\u001a\u00020\u001a*\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070%H\u0007¢\u0006\u0002\b&J+\u0010'\u001a\u00020\u001a*\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010!\u001a\u00020\u0007H\u0007¢\u0006\u0002\b(J4\u0010)\u001a\u00020\u001a*\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H\u0087\n¢\u0006\u0002\b*R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR$\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00078G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00118G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006-"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$Endpoint$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$Endpoint$Builder;)V", "cookie", "Lcom/google/protobuf/kotlin/DslMap;", "", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKt$Dsl$CookieProxy;", "getCookieMap", "()Lcom/google/protobuf/kotlin/DslMap;", "value", "id", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "scope", "getScope", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "setScope", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$Endpoint;", "clearId", "", "clearScope", "hasScope", "", "clear", "clearCookie", "put", "key", "putCookie", "putAll", "map", "", "putAllCookie", "remove", "removeCookie", "set", "setCookie", "Companion", "CookieProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final EndpointOuterClass.Endpoint.Builder _builder;

        public /* synthetic */ Dsl(EndpointOuterClass.Endpoint.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(EndpointOuterClass.Endpoint.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: EndpointKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointOuterClass$Endpoint$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(EndpointOuterClass.Endpoint.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ EndpointOuterClass.Endpoint _build() throws UninitializedMessageException {
            EndpointOuterClass.Endpoint endpointM9008build = this._builder.m9008build();
            Intrinsics.checkNotNullExpressionValue(endpointM9008build, "_builder.build()");
            return endpointM9008build;
        }

        @JvmName(name = "getId")
        public final String getId() {
            String id = this._builder.getId();
            Intrinsics.checkNotNullExpressionValue(id, "_builder.getId()");
            return id;
        }

        @JvmName(name = "setId")
        public final void setId(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setId(value);
        }

        public final void clearId() {
            this._builder.clearId();
        }

        @JvmName(name = "getScope")
        public final ScopeOuterClass.Scope getScope() {
            ScopeOuterClass.Scope scope = this._builder.getScope();
            Intrinsics.checkNotNullExpressionValue(scope, "_builder.getScope()");
            return scope;
        }

        @JvmName(name = "setScope")
        public final void setScope(ScopeOuterClass.Scope value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setScope(value);
        }

        public final void clearScope() {
            this._builder.clearScope();
        }

        public final boolean hasScope() {
            return this._builder.hasScope();
        }

        /* JADX INFO: compiled from: EndpointKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/EndpointKt$Dsl$CookieProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class CookieProxy extends DslProxy {
            private CookieProxy() {
            }
        }

        @JvmName(name = "getCookieMap")
        public final /* synthetic */ DslMap getCookieMap() {
            Map<String, String> cookieMap = this._builder.getCookieMap();
            Intrinsics.checkNotNullExpressionValue(cookieMap, "_builder.getCookieMap()");
            return new DslMap(cookieMap);
        }

        @JvmName(name = "putCookie")
        public final void putCookie(DslMap<String, String, CookieProxy> dslMap, String key, String value) {
            Intrinsics.checkNotNullParameter(dslMap, "<this>");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.putCookie(key, value);
        }

        @JvmName(name = "setCookie")
        public final /* synthetic */ void setCookie(DslMap<String, String, CookieProxy> dslMap, String key, String value) {
            Intrinsics.checkNotNullParameter(dslMap, "<this>");
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            putCookie(dslMap, key, value);
        }

        @JvmName(name = "removeCookie")
        public final /* synthetic */ void removeCookie(DslMap dslMap, String key) {
            Intrinsics.checkNotNullParameter(dslMap, "<this>");
            Intrinsics.checkNotNullParameter(key, "key");
            this._builder.removeCookie(key);
        }

        @JvmName(name = "putAllCookie")
        public final /* synthetic */ void putAllCookie(DslMap dslMap, Map map) {
            Intrinsics.checkNotNullParameter(dslMap, "<this>");
            Intrinsics.checkNotNullParameter(map, "map");
            this._builder.putAllCookie(map);
        }

        @JvmName(name = "clearCookie")
        public final /* synthetic */ void clearCookie(DslMap dslMap) {
            Intrinsics.checkNotNullParameter(dslMap, "<this>");
            this._builder.clearCookie();
        }
    }

    private EndpointKt() {
    }
}
