package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass;
import com.google.protobuf.ByteString;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CapabilityKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/CapabilityKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CapabilityKt {
    public static final CapabilityKt INSTANCE = new CapabilityKt();

    /* JADX INFO: compiled from: CapabilityKt.kt */
    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 ?2\u00020\u0001:\u0001?B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u00100\u001a\u000201H\u0001J\u0006\u00102\u001a\u000203J\u0006\u00104\u001a\u000203J\u0006\u00105\u001a\u000203J\u0006\u00106\u001a\u000203J\u0006\u00107\u001a\u000203J\u0006\u00108\u001a\u000203J\u0006\u00109\u001a\u000203J\u0006\u0010:\u001a\u000203J\u0006\u0010;\u001a\u00020<J\u0006\u0010=\u001a\u00020<J\u0006\u0010>\u001a\u00020<R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R$\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u001b8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020!8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010(\u001a\u00020'2\u0006\u0010\u0005\u001a\u00020'8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010-\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017¨\u0006@"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/CapabilityKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability$Builder;)V", "value", "Lcom/google/protobuf/ByteString;", "additionalFields", "getAdditionalFields", "()Lcom/google/protobuf/ByteString;", "setAdditionalFields", "(Lcom/google/protobuf/ByteString;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityResources;", "capabilityResources", "getCapabilityResources", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityResources;", "setCapabilityResources", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityResources;)V", "", "instance", "getInstance", "()Ljava/lang/String;", "setInstance", "(Ljava/lang/String;)V", "interface_", "getInterface_", "setInterface_", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties;", "properties", "getProperties", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties;", "setProperties", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics;", "semantics", "getSemantics", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics;", "setSemantics", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability$Type;", "type", "getType", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability$Type;", "setType", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability$Type;)V", "version", "getVersion", "setVersion", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability;", "clearAdditionalFields", "", "clearCapabilityResources", "clearInstance", "clearInterface_", "clearProperties", "clearSemantics", "clearType", "clearVersion", "hasCapabilityResources", "", "hasProperties", "hasSemantics", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final AlexaDiscovery.Capability.Builder _builder;

        public /* synthetic */ Dsl(AlexaDiscovery.Capability.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(AlexaDiscovery.Capability.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: CapabilityKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/CapabilityKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/CapabilityKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaDiscovery.Capability.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ AlexaDiscovery.Capability _build() throws UninitializedMessageException {
            AlexaDiscovery.Capability capabilityM6911build = this._builder.m6911build();
            Intrinsics.checkNotNullExpressionValue(capabilityM6911build, "_builder.build()");
            return capabilityM6911build;
        }

        @JvmName(name = "getType")
        public final AlexaDiscovery.Capability.Type getType() {
            AlexaDiscovery.Capability.Type type = this._builder.getType();
            Intrinsics.checkNotNullExpressionValue(type, "_builder.getType()");
            return type;
        }

        @JvmName(name = "setType")
        public final void setType(AlexaDiscovery.Capability.Type value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setType(value);
        }

        public final void clearType() {
            this._builder.clearType();
        }

        @JvmName(name = "getInterface_")
        public final String getInterface_() {
            String str = this._builder.getInterface();
            Intrinsics.checkNotNullExpressionValue(str, "_builder.getInterface()");
            return str;
        }

        @JvmName(name = "setInterface_")
        public final void setInterface_(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setInterface(value);
        }

        public final void clearInterface_() {
            this._builder.clearInterface();
        }

        @JvmName(name = "getVersion")
        public final String getVersion() {
            String version = this._builder.getVersion();
            Intrinsics.checkNotNullExpressionValue(version, "_builder.getVersion()");
            return version;
        }

        @JvmName(name = "setVersion")
        public final void setVersion(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setVersion(value);
        }

        public final void clearVersion() {
            this._builder.clearVersion();
        }

        @JvmName(name = "getProperties")
        public final AlexaDiscovery.Properties getProperties() {
            AlexaDiscovery.Properties properties = this._builder.getProperties();
            Intrinsics.checkNotNullExpressionValue(properties, "_builder.getProperties()");
            return properties;
        }

        @JvmName(name = "setProperties")
        public final void setProperties(AlexaDiscovery.Properties value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setProperties(value);
        }

        public final void clearProperties() {
            this._builder.clearProperties();
        }

        public final boolean hasProperties() {
            return this._builder.hasProperties();
        }

        @JvmName(name = "getInstance")
        public final String getInstance() {
            String builder = this._builder.getInstance();
            Intrinsics.checkNotNullExpressionValue(builder, "_builder.getInstance()");
            return builder;
        }

        @JvmName(name = "setInstance")
        public final void setInstance(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setInstance(value);
        }

        public final void clearInstance() {
            this._builder.clearInstance();
        }

        @JvmName(name = "getCapabilityResources")
        public final AlexaDiscovery.CapabilityResources getCapabilityResources() {
            AlexaDiscovery.CapabilityResources capabilityResources = this._builder.getCapabilityResources();
            Intrinsics.checkNotNullExpressionValue(capabilityResources, "_builder.getCapabilityResources()");
            return capabilityResources;
        }

        @JvmName(name = "setCapabilityResources")
        public final void setCapabilityResources(AlexaDiscovery.CapabilityResources value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setCapabilityResources(value);
        }

        public final void clearCapabilityResources() {
            this._builder.clearCapabilityResources();
        }

        public final boolean hasCapabilityResources() {
            return this._builder.hasCapabilityResources();
        }

        @JvmName(name = "getAdditionalFields")
        public final ByteString getAdditionalFields() {
            ByteString additionalFields = this._builder.getAdditionalFields();
            Intrinsics.checkNotNullExpressionValue(additionalFields, "_builder.getAdditionalFields()");
            return additionalFields;
        }

        @JvmName(name = "setAdditionalFields")
        public final void setAdditionalFields(ByteString value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setAdditionalFields(value);
        }

        public final void clearAdditionalFields() {
            this._builder.clearAdditionalFields();
        }

        @JvmName(name = "getSemantics")
        public final SemanticsOuterClass.Semantics getSemantics() {
            SemanticsOuterClass.Semantics semantics = this._builder.getSemantics();
            Intrinsics.checkNotNullExpressionValue(semantics, "_builder.getSemantics()");
            return semantics;
        }

        @JvmName(name = "setSemantics")
        public final void setSemantics(SemanticsOuterClass.Semantics value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setSemantics(value);
        }

        public final void clearSemantics() {
            this._builder.clearSemantics();
        }

        public final boolean hasSemantics() {
            return this._builder.hasSemantics();
        }
    }

    private CapabilityKt() {
    }
}
