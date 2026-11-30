package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.v2;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/PropertiesKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PropertiesKt {

    @NotNull
    public static final PropertiesKt INSTANCE = new PropertiesKt();

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u0000 52\u00020\u0001:\u000256B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\f\u001a\u00020\nH\u0087\n¢\u0006\u0004\b\u0011\u0010\u000fJ-\u0010\u0017\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0012\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0013H\u0087\n¢\u0006\u0004\b\u0018\u0010\u0016J0\u0010\u001d\u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\nH\u0087\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\r*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010!\u001a\u00020\r¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\r¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00020\r¢\u0006\u0004\b$\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u001d\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t8F¢\u0006\u0006\u001a\u0004\b&\u0010'R$\u0010.\u001a\u00020)2\u0006\u0010\f\u001a\u00020)8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u00101\u001a\u00020)2\u0006\u0010\f\u001a\u00020)8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b/\u0010+\"\u0004\b0\u0010-R$\u00104\u001a\u00020)2\u0006\u0010\f\u001a\u00020)8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b2\u0010+\"\u0004\b3\u0010-¨\u00067"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/PropertiesKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties;", "Lyc0/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$SupportedProperty;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/PropertiesKt$Dsl$SupportedProxy;", "value", StringUtils.EMPTY, "addSupported", "(Lyc0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$SupportedProperty;)V", "add", "plusAssignSupported", "plusAssign", StringUtils.EMPTY, "values", "addAllSupported", "(Lyc0/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllSupported", StringUtils.EMPTY, "index", "setSupported", "(Lyc0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$SupportedProperty;)V", "set", "clearSupported", "(Lyc0/a;)V", "clear", "clearProactivelyReported", "()V", "clearRetrievable", "clearNonControllable", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties$Builder;", "getSupported", "()Lyc0/a;", "supported", StringUtils.EMPTY, "getProactivelyReported", "()Z", "setProactivelyReported", "(Z)V", "proactivelyReported", "getRetrievable", "setRetrievable", "retrievable", "getNonControllable", "setNonControllable", "nonControllable", "Companion", "SupportedProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final AlexaDiscovery.Properties.Builder _builder;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/PropertiesKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/PropertiesKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Properties$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaDiscovery.Properties.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/PropertiesKt$Dsl$SupportedProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class SupportedProxy extends yc0.c {
            private SupportedProxy() {
            }
        }

        public /* synthetic */ Dsl(AlexaDiscovery.Properties.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ AlexaDiscovery.Properties _build() throws v2 {
            AlexaDiscovery.Properties propertiesM6992build = this._builder.m6992build();
            Intrinsics.checkNotNullExpressionValue(propertiesM6992build, "build(...)");
            return propertiesM6992build;
        }

        @JvmName(name = "addAllSupported")
        public final /* synthetic */ void addAllSupported(yc0.a aVar, Iterable iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            this._builder.addAllSupported(iterable);
        }

        @JvmName(name = "addSupported")
        public final /* synthetic */ void addSupported(yc0.a aVar, AlexaDiscovery.SupportedProperty supportedProperty) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(supportedProperty, "value");
            this._builder.addSupported(supportedProperty);
        }

        public final void clearNonControllable() {
            this._builder.clearNonControllable();
        }

        public final void clearProactivelyReported() {
            this._builder.clearProactivelyReported();
        }

        public final void clearRetrievable() {
            this._builder.clearRetrievable();
        }

        @JvmName(name = "clearSupported")
        public final /* synthetic */ void clearSupported(yc0.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            this._builder.clearSupported();
        }

        @JvmName(name = "getNonControllable")
        public final boolean getNonControllable() {
            return this._builder.getNonControllable();
        }

        @JvmName(name = "getProactivelyReported")
        public final boolean getProactivelyReported() {
            return this._builder.getProactivelyReported();
        }

        @JvmName(name = "getRetrievable")
        public final boolean getRetrievable() {
            return this._builder.getRetrievable();
        }

        public final /* synthetic */ yc0.a getSupported() {
            List<AlexaDiscovery.SupportedProperty> supportedList = this._builder.getSupportedList();
            Intrinsics.checkNotNullExpressionValue(supportedList, "getSupportedList(...)");
            return new yc0.a(supportedList);
        }

        @JvmName(name = "plusAssignAllSupported")
        public final /* synthetic */ void plusAssignAllSupported(yc0.a<AlexaDiscovery.SupportedProperty, SupportedProxy> aVar, Iterable<AlexaDiscovery.SupportedProperty> iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            addAllSupported(aVar, iterable);
        }

        @JvmName(name = "plusAssignSupported")
        public final /* synthetic */ void plusAssignSupported(yc0.a<AlexaDiscovery.SupportedProperty, SupportedProxy> aVar, AlexaDiscovery.SupportedProperty supportedProperty) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(supportedProperty, "value");
            addSupported(aVar, supportedProperty);
        }

        @JvmName(name = "setNonControllable")
        public final void setNonControllable(boolean z) {
            this._builder.setNonControllable(z);
        }

        @JvmName(name = "setProactivelyReported")
        public final void setProactivelyReported(boolean z) {
            this._builder.setProactivelyReported(z);
        }

        @JvmName(name = "setRetrievable")
        public final void setRetrievable(boolean z) {
            this._builder.setRetrievable(z);
        }

        @JvmName(name = "setSupported")
        public final /* synthetic */ void setSupported(yc0.a aVar, int i, AlexaDiscovery.SupportedProperty supportedProperty) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(supportedProperty, "value");
            this._builder.setSupported(i, supportedProperty);
        }

        private Dsl(AlexaDiscovery.Properties.Builder builder) {
            this._builder = builder;
        }
    }

    private PropertiesKt() {
    }
}
