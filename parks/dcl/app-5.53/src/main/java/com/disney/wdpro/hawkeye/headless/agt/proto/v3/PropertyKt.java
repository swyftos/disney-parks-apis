package com.disney.wdpro.hawkeye.headless.agt.proto.v3;

import com.google.protobuf.ByteString;
import com.google.protobuf.Timestamp;
import com.google.protobuf.UninitializedMessageException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PropertyKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PropertyKt {
    public static final PropertyKt INSTANCE = new PropertyKt();

    /* JADX INFO: compiled from: PropertyKt.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010#\u001a\u00020$H\u0001J\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020&J\u0006\u0010(\u001a\u00020&J\u0006\u0010)\u001a\u00020&J\u0006\u0010*\u001a\u00020&J\u0006\u0010+\u001a\u00020&J\u0006\u0010,\u001a\u00020-R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR$\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0005\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001e8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006/"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyOuterClass$Property$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyOuterClass$Property$Builder;)V", "value", "", "instance", "getInstance", "()Ljava/lang/String;", "setInstance", "(Ljava/lang/String;)V", "name", "getName", "setName", "namespace", "getNamespace", "setNamespace", "Lcom/google/protobuf/Timestamp;", "timeOfSample", "getTimeOfSample", "()Lcom/google/protobuf/Timestamp;", "setTimeOfSample", "(Lcom/google/protobuf/Timestamp;)V", "", "uncertaintyInMilliseconds", "getUncertaintyInMilliseconds", "()J", "setUncertaintyInMilliseconds", "(J)V", "Lcom/google/protobuf/ByteString;", "getValue", "()Lcom/google/protobuf/ByteString;", "setValue", "(Lcom/google/protobuf/ByteString;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyOuterClass$Property;", "clearInstance", "", "clearName", "clearNamespace", "clearTimeOfSample", "clearUncertaintyInMilliseconds", "clearValue", "hasTimeOfSample", "", "Companion", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final PropertyOuterClass.Property.Builder _builder;

        public /* synthetic */ Dsl(PropertyOuterClass.Property.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(PropertyOuterClass.Property.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: PropertyKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/PropertyOuterClass$Property$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(PropertyOuterClass.Property.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ PropertyOuterClass.Property _build() throws UninitializedMessageException {
            PropertyOuterClass.Property propertyM9191build = this._builder.m9191build();
            Intrinsics.checkNotNullExpressionValue(propertyM9191build, "_builder.build()");
            return propertyM9191build;
        }

        @JvmName(name = "getNamespace")
        public final String getNamespace() {
            String namespace = this._builder.getNamespace();
            Intrinsics.checkNotNullExpressionValue(namespace, "_builder.getNamespace()");
            return namespace;
        }

        @JvmName(name = "setNamespace")
        public final void setNamespace(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setNamespace(value);
        }

        public final void clearNamespace() {
            this._builder.clearNamespace();
        }

        @JvmName(name = "getName")
        public final String getName() {
            String name = this._builder.getName();
            Intrinsics.checkNotNullExpressionValue(name, "_builder.getName()");
            return name;
        }

        @JvmName(name = "setName")
        public final void setName(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setName(value);
        }

        public final void clearName() {
            this._builder.clearName();
        }

        @JvmName(name = "getValue")
        public final ByteString getValue() {
            ByteString value = this._builder.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "_builder.getValue()");
            return value;
        }

        @JvmName(name = "setValue")
        public final void setValue(ByteString value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setValue(value);
        }

        public final void clearValue() {
            this._builder.clearValue();
        }

        @JvmName(name = "getTimeOfSample")
        public final Timestamp getTimeOfSample() {
            Timestamp timeOfSample = this._builder.getTimeOfSample();
            Intrinsics.checkNotNullExpressionValue(timeOfSample, "_builder.getTimeOfSample()");
            return timeOfSample;
        }

        @JvmName(name = "setTimeOfSample")
        public final void setTimeOfSample(Timestamp value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setTimeOfSample(value);
        }

        public final void clearTimeOfSample() {
            this._builder.clearTimeOfSample();
        }

        public final boolean hasTimeOfSample() {
            return this._builder.hasTimeOfSample();
        }

        @JvmName(name = "getUncertaintyInMilliseconds")
        public final long getUncertaintyInMilliseconds() {
            return this._builder.getUncertaintyInMilliseconds();
        }

        @JvmName(name = "setUncertaintyInMilliseconds")
        public final void setUncertaintyInMilliseconds(long j) {
            this._builder.setUncertaintyInMilliseconds(j);
        }

        public final void clearUncertaintyInMilliseconds() {
            this._builder.clearUncertaintyInMilliseconds();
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
    }

    private PropertyKt() {
    }
}
