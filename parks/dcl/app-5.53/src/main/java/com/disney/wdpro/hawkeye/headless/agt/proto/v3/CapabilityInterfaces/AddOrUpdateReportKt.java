package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AddOrUpdateReportKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AddOrUpdateReportKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AddOrUpdateReportKt {
    public static final AddOrUpdateReportKt INSTANCE = new AddOrUpdateReportKt();

    /* JADX INFO: compiled from: AddOrUpdateReportKt.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00020\u0001:\u0002'(B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0012\u001a\u00020\u0013H\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0017J%\u0010\u0018\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\u0019J+\u0010\u001a\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cH\u0007¢\u0006\u0002\b\u001dJ\u001d\u0010\u001e\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0002\b\u001fJ&\u0010 \u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u000b\u001a\u00020\u0007H\u0087\n¢\u0006\u0002\b!J,\u0010 \u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001cH\u0087\n¢\u0006\u0002\b\"J.\u0010#\u001a\u00020\u0015*\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010$\u001a\u00020%2\u0006\u0010\u000b\u001a\u00020\u0007H\u0087\u0002¢\u0006\u0002\b&R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR$\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006)"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AddOrUpdateReportKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AddOrUpdateReport$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AddOrUpdateReport$Builder;)V", "endpoints", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AddOrUpdateReportKt$Dsl$EndpointsProxy;", "getEndpoints", "()Lcom/google/protobuf/kotlin/DslList;", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "scope", "getScope", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;", "setScope", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/ScopeOuterClass$Scope;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AddOrUpdateReport;", "clearScope", "", "hasScope", "", "add", "addEndpoints", "addAll", "values", "", "addAllEndpoints", "clear", "clearEndpoints", "plusAssign", "plusAssignEndpoints", "plusAssignAllEndpoints", "set", "index", "", "setEndpoints", "Companion", "EndpointsProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final AlexaDiscovery.AddOrUpdateReport.Builder _builder;

        public /* synthetic */ Dsl(AlexaDiscovery.AddOrUpdateReport.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(AlexaDiscovery.AddOrUpdateReport.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: AddOrUpdateReportKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AddOrUpdateReportKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AddOrUpdateReportKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AddOrUpdateReport$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaDiscovery.AddOrUpdateReport.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ AlexaDiscovery.AddOrUpdateReport _build() throws UninitializedMessageException {
            AlexaDiscovery.AddOrUpdateReport addOrUpdateReportM6823build = this._builder.m6823build();
            Intrinsics.checkNotNullExpressionValue(addOrUpdateReportM6823build, "_builder.build()");
            return addOrUpdateReportM6823build;
        }

        /* JADX INFO: compiled from: AddOrUpdateReportKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AddOrUpdateReportKt$Dsl$EndpointsProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class EndpointsProxy extends DslProxy {
            private EndpointsProxy() {
            }
        }

        public final /* synthetic */ DslList getEndpoints() {
            List<AlexaDiscovery.Endpoint> endpointsList = this._builder.getEndpointsList();
            Intrinsics.checkNotNullExpressionValue(endpointsList, "_builder.getEndpointsList()");
            return new DslList(endpointsList);
        }

        @JvmName(name = "addEndpoints")
        public final /* synthetic */ void addEndpoints(DslList dslList, AlexaDiscovery.Endpoint value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addEndpoints(value);
        }

        @JvmName(name = "plusAssignEndpoints")
        public final /* synthetic */ void plusAssignEndpoints(DslList<AlexaDiscovery.Endpoint, EndpointsProxy> dslList, AlexaDiscovery.Endpoint value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addEndpoints(dslList, value);
        }

        @JvmName(name = "addAllEndpoints")
        public final /* synthetic */ void addAllEndpoints(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllEndpoints(values);
        }

        @JvmName(name = "plusAssignAllEndpoints")
        public final /* synthetic */ void plusAssignAllEndpoints(DslList<AlexaDiscovery.Endpoint, EndpointsProxy> dslList, Iterable<AlexaDiscovery.Endpoint> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllEndpoints(dslList, values);
        }

        @JvmName(name = "setEndpoints")
        public final /* synthetic */ void setEndpoints(DslList dslList, int i, AlexaDiscovery.Endpoint value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setEndpoints(i, value);
        }

        @JvmName(name = "clearEndpoints")
        public final /* synthetic */ void clearEndpoints(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearEndpoints();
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
    }

    private AddOrUpdateReportKt() {
    }
}
