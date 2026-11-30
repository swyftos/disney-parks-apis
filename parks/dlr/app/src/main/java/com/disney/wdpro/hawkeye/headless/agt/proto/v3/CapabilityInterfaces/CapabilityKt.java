package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass;
import com.google.protobuf.v2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/CapabilityKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CapabilityKt {

    @NotNull
    public static final CapabilityKt INSTANCE = new CapabilityKt();

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 D2\u00020\u0001:\u0001DB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000bJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u000bJ\r\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u000bJ\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0011J\r\u0010\u0015\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u000bJ\r\u0010\u0016\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u000bJ\r\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R$\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010%\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020 8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010(\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020 8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R$\u0010.\u001a\u00020)2\u0006\u0010\u001a\u001a\u00020)8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00101\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020 8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u0010\"\"\u0004\b0\u0010$R$\u00107\u001a\u0002022\u0006\u0010\u001a\u001a\u0002028G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010=\u001a\u0002082\u0006\u0010\u001a\u001a\u0002088G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010C\u001a\u00020>2\u0006\u0010\u001a\u001a\u00020>8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/CapabilityKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability;", StringUtils.EMPTY, "clearType", "()V", "clearInterface_", "clearVersion", "clearProperties", StringUtils.EMPTY, "hasProperties", "()Z", "clearInstance", "clearCapabilityResources", "hasCapabilityResources", "clearAdditionalFields", "clearSemantics", "hasSemantics", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability$Builder;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability$Type;", "value", "getType", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability$Type;", "setType", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability$Type;)V", "type", StringUtils.EMPTY, "getInterface_", "()Ljava/lang/String;", "setInterface_", "(Ljava/lang/String;)V", "interface_", "getVersion", "setVersion", "version", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties;", "getProperties", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties;", "setProperties", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties;)V", "properties", "getInstance", "setInstance", "instance", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityResources;", "getCapabilityResources", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityResources;", "setCapabilityResources", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$CapabilityResources;)V", "capabilityResources", "Lcom/google/protobuf/j;", "getAdditionalFields", "()Lcom/google/protobuf/j;", "setAdditionalFields", "(Lcom/google/protobuf/j;)V", "additionalFields", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics;", "getSemantics", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics;", "setSemantics", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/SemanticsOuterClass$Semantics;)V", "semantics", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final AlexaDiscovery.Capability.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/CapabilityKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/CapabilityKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaDiscovery.Capability.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(AlexaDiscovery.Capability.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ AlexaDiscovery.Capability _build() throws v2 {
            AlexaDiscovery.Capability capabilityM6698build = this._builder.m6698build();
            Intrinsics.checkNotNullExpressionValue(capabilityM6698build, "build(...)");
            return capabilityM6698build;
        }

        public final void clearAdditionalFields() {
            this._builder.clearAdditionalFields();
        }

        public final void clearCapabilityResources() {
            this._builder.clearCapabilityResources();
        }

        public final void clearInstance() {
            this._builder.clearInstance();
        }

        public final void clearInterface_() {
            this._builder.clearInterface();
        }

        public final void clearProperties() {
            this._builder.clearProperties();
        }

        public final void clearSemantics() {
            this._builder.clearSemantics();
        }

        public final void clearType() {
            this._builder.clearType();
        }

        public final void clearVersion() {
            this._builder.clearVersion();
        }

        @JvmName(name = "getAdditionalFields")
        @NotNull
        public final com.google.protobuf.j getAdditionalFields() {
            com.google.protobuf.j additionalFields = this._builder.getAdditionalFields();
            Intrinsics.checkNotNullExpressionValue(additionalFields, "getAdditionalFields(...)");
            return additionalFields;
        }

        @JvmName(name = "getCapabilityResources")
        @NotNull
        public final AlexaDiscovery.CapabilityResources getCapabilityResources() {
            AlexaDiscovery.CapabilityResources capabilityResources = this._builder.getCapabilityResources();
            Intrinsics.checkNotNullExpressionValue(capabilityResources, "getCapabilityResources(...)");
            return capabilityResources;
        }

        @JvmName(name = "getInstance")
        @NotNull
        public final String getInstance() {
            String builder = this._builder.getInstance();
            Intrinsics.checkNotNullExpressionValue(builder, "getInstance(...)");
            return builder;
        }

        @JvmName(name = "getInterface_")
        @NotNull
        public final String getInterface_() {
            String str = this._builder.getInterface();
            Intrinsics.checkNotNullExpressionValue(str, "getInterface(...)");
            return str;
        }

        @JvmName(name = "getProperties")
        @NotNull
        public final AlexaDiscovery.Properties getProperties() {
            AlexaDiscovery.Properties properties = this._builder.getProperties();
            Intrinsics.checkNotNullExpressionValue(properties, "getProperties(...)");
            return properties;
        }

        @JvmName(name = "getSemantics")
        @NotNull
        public final SemanticsOuterClass.Semantics getSemantics() {
            SemanticsOuterClass.Semantics semantics = this._builder.getSemantics();
            Intrinsics.checkNotNullExpressionValue(semantics, "getSemantics(...)");
            return semantics;
        }

        @JvmName(name = "getType")
        @NotNull
        public final AlexaDiscovery.Capability.Type getType() {
            AlexaDiscovery.Capability.Type type = this._builder.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            return type;
        }

        @JvmName(name = "getVersion")
        @NotNull
        public final String getVersion() {
            String version = this._builder.getVersion();
            Intrinsics.checkNotNullExpressionValue(version, "getVersion(...)");
            return version;
        }

        public final boolean hasCapabilityResources() {
            return this._builder.hasCapabilityResources();
        }

        public final boolean hasProperties() {
            return this._builder.hasProperties();
        }

        public final boolean hasSemantics() {
            return this._builder.hasSemantics();
        }

        @JvmName(name = "setAdditionalFields")
        public final void setAdditionalFields(@NotNull com.google.protobuf.j jVar) {
            Intrinsics.checkNotNullParameter(jVar, "value");
            this._builder.setAdditionalFields(jVar);
        }

        @JvmName(name = "setCapabilityResources")
        public final void setCapabilityResources(@NotNull AlexaDiscovery.CapabilityResources capabilityResources) {
            Intrinsics.checkNotNullParameter(capabilityResources, "value");
            this._builder.setCapabilityResources(capabilityResources);
        }

        @JvmName(name = "setInstance")
        public final void setInstance(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setInstance(str);
        }

        @JvmName(name = "setInterface_")
        public final void setInterface_(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setInterface(str);
        }

        @JvmName(name = "setProperties")
        public final void setProperties(@NotNull AlexaDiscovery.Properties properties) {
            Intrinsics.checkNotNullParameter(properties, "value");
            this._builder.setProperties(properties);
        }

        @JvmName(name = "setSemantics")
        public final void setSemantics(@NotNull SemanticsOuterClass.Semantics semantics) {
            Intrinsics.checkNotNullParameter(semantics, "value");
            this._builder.setSemantics(semantics);
        }

        @JvmName(name = "setType")
        public final void setType(@NotNull AlexaDiscovery.Capability.Type type) {
            Intrinsics.checkNotNullParameter(type, "value");
            this._builder.setType(type);
        }

        @JvmName(name = "setVersion")
        public final void setVersion(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setVersion(str);
        }

        private Dsl(AlexaDiscovery.Capability.Builder builder) {
            this._builder = builder;
        }
    }

    private CapabilityKt() {
    }
}
