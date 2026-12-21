package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslProxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PropertiesKt.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/PropertiesKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PropertiesKt {
    public static final PropertiesKt INSTANCE = new PropertiesKt();

    /* JADX INFO: compiled from: PropertiesKt.kt */
    @Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u0000 -2\u00020\u0001:\u0002-.B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0018\u001a\u00020\u0019H\u0001J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u001bJ\u0006\u0010\u001d\u001a\u00020\u001bJ%\u0010\u001e\u001a\u00020\u001b*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0005\u001a\u00020\u0014H\u0007¢\u0006\u0002\b\u001fJ+\u0010 \u001a\u00020\u001b*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\"H\u0007¢\u0006\u0002\b#J\u001d\u0010$\u001a\u00020\u001b*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0007¢\u0006\u0002\b%J&\u0010&\u001a\u00020\u001b*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0005\u001a\u00020\u0014H\u0087\n¢\u0006\u0002\b'J,\u0010&\u001a\u00020\u001b*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\"H\u0087\n¢\u0006\u0002\b(J.\u0010)\u001a\u00020\u001b*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010*\u001a\u00020+2\u0006\u0010\u0005\u001a\u00020\u0014H\u0087\u0002¢\u0006\u0002\b,R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000bR\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00138F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006/"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/PropertiesKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties$Builder;)V", "value", "", "nonControllable", "getNonControllable", "()Z", "setNonControllable", "(Z)V", "proactivelyReported", "getProactivelyReported", "setProactivelyReported", "retrievable", "getRetrievable", "setRetrievable", "supported", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$SupportedProperty;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/PropertiesKt$Dsl$SupportedProxy;", "getSupported", "()Lcom/google/protobuf/kotlin/DslList;", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties;", "clearNonControllable", "", "clearProactivelyReported", "clearRetrievable", "add", "addSupported", "addAll", "values", "", "addAllSupported", "clear", "clearSupported", "plusAssign", "plusAssignSupported", "plusAssignAllSupported", "set", "index", "", "setSupported", "Companion", "SupportedProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final AlexaDiscovery.Properties.Builder _builder;

        public /* synthetic */ Dsl(AlexaDiscovery.Properties.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(AlexaDiscovery.Properties.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: PropertiesKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/PropertiesKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/PropertiesKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaDiscovery.Properties.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
        @PublishedApi
        public final /* synthetic */ AlexaDiscovery.Properties _build() throws UninitializedMessageException {
            AlexaDiscovery.Properties propertiesM7222build = this._builder.m7222build();
            Intrinsics.checkNotNullExpressionValue(propertiesM7222build, "_builder.build()");
            return propertiesM7222build;
        }

        /* JADX INFO: compiled from: PropertiesKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/PropertiesKt$Dsl$SupportedProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class SupportedProxy extends DslProxy {
            private SupportedProxy() {
            }
        }

        public final /* synthetic */ DslList getSupported() {
            List<AlexaDiscovery.SupportedProperty> supportedList = this._builder.getSupportedList();
            Intrinsics.checkNotNullExpressionValue(supportedList, "_builder.getSupportedList()");
            return new DslList(supportedList);
        }

        @JvmName(name = "addSupported")
        public final /* synthetic */ void addSupported(DslList dslList, AlexaDiscovery.SupportedProperty value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addSupported(value);
        }

        @JvmName(name = "plusAssignSupported")
        public final /* synthetic */ void plusAssignSupported(DslList<AlexaDiscovery.SupportedProperty, SupportedProxy> dslList, AlexaDiscovery.SupportedProperty value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addSupported(dslList, value);
        }

        @JvmName(name = "addAllSupported")
        public final /* synthetic */ void addAllSupported(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllSupported(values);
        }

        @JvmName(name = "plusAssignAllSupported")
        public final /* synthetic */ void plusAssignAllSupported(DslList<AlexaDiscovery.SupportedProperty, SupportedProxy> dslList, Iterable<AlexaDiscovery.SupportedProperty> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllSupported(dslList, values);
        }

        @JvmName(name = "setSupported")
        public final /* synthetic */ void setSupported(DslList dslList, int i, AlexaDiscovery.SupportedProperty value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setSupported(i, value);
        }

        @JvmName(name = "clearSupported")
        public final /* synthetic */ void clearSupported(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearSupported();
        }

        @JvmName(name = "getProactivelyReported")
        public final boolean getProactivelyReported() {
            return this._builder.getProactivelyReported();
        }

        @JvmName(name = "setProactivelyReported")
        public final void setProactivelyReported(boolean z) {
            this._builder.setProactivelyReported(z);
        }

        public final void clearProactivelyReported() {
            this._builder.clearProactivelyReported();
        }

        @JvmName(name = "getRetrievable")
        public final boolean getRetrievable() {
            return this._builder.getRetrievable();
        }

        @JvmName(name = "setRetrievable")
        public final void setRetrievable(boolean z) {
            this._builder.setRetrievable(z);
        }

        public final void clearRetrievable() {
            this._builder.clearRetrievable();
        }

        @JvmName(name = "getNonControllable")
        public final boolean getNonControllable() {
            return this._builder.getNonControllable();
        }

        @JvmName(name = "setNonControllable")
        public final void setNonControllable(boolean z) {
            this._builder.setNonControllable(z);
        }

        public final void clearNonControllable() {
            this._builder.clearNonControllable();
        }
    }

    private PropertiesKt() {
    }
}
