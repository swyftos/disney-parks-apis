package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.v2;
import fp.Breadcrumb;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt;", StringUtils.EMPTY, "<init>", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class EndpointKt {

    @NotNull
    public static final EndpointKt INSTANCE = new EndpointKt();

    @Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 w2\u00020\u0001:\u0005wxyz{B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000bJ\r\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u000e\u0010\u000bJ\r\u0010\u000f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000bJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0016\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010\u0016\u001a\u00020\u0014H\u0087\n¢\u0006\u0004\b\u001a\u0010\u0018J-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00140\u001cH\u0087\n¢\u0006\u0004\b!\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020\u0014H\u0087\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0007¢\u0006\u0004\b'\u0010(J'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0\u00132\u0006\u0010\u0016\u001a\u00020*H\u0007¢\u0006\u0004\b,\u0010-J(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0\u00132\u0006\u0010\u0016\u001a\u00020*H\u0087\n¢\u0006\u0004\b.\u0010-J-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020*0\u001cH\u0007¢\u0006\u0004\b/\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020*0\u001cH\u0087\n¢\u0006\u0004\b0\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020*H\u0087\u0002¢\u0006\u0004\b1\u00102J\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0\u0013H\u0007¢\u0006\u0004\b3\u0010(J5\u0010:\u001a\u00020\t*\u0014\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000206042\u0006\u00107\u001a\u0002052\u0006\u0010\u0016\u001a\u000205H\u0007¢\u0006\u0004\b8\u00109J6\u0010&\u001a\u00020\t*\u0014\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000206042\u0006\u00107\u001a\u0002052\u0006\u0010\u0016\u001a\u000205H\u0087\n¢\u0006\u0004\b;\u00109J-\u0010>\u001a\u00020\t*\u0014\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000206042\u0006\u00107\u001a\u000205H\u0007¢\u0006\u0004\b<\u0010=J9\u0010C\u001a\u00020\t*\u0014\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000206042\u0012\u0010@\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u0002050?H\u0007¢\u0006\u0004\bA\u0010BJ%\u0010)\u001a\u00020\t*\u0014\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020604H\u0007¢\u0006\u0004\bD\u0010EJ'\u0010\u0019\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020G0\u00132\u0006\u0010\u0016\u001a\u00020FH\u0007¢\u0006\u0004\bH\u0010IJ(\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020G0\u00132\u0006\u0010\u0016\u001a\u00020FH\u0087\n¢\u0006\u0004\bJ\u0010IJ-\u0010 \u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020G0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020F0\u001cH\u0007¢\u0006\u0004\bK\u0010\u001fJ.\u0010\u001b\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020G0\u00132\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020F0\u001cH\u0087\n¢\u0006\u0004\bL\u0010\u001fJ0\u0010&\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020G0\u00132\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u0016\u001a\u00020FH\u0087\u0002¢\u0006\u0004\bM\u0010NJ\u001f\u0010)\u001a\u00020\t*\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020G0\u0013H\u0007¢\u0006\u0004\bO\u0010(J\r\u0010P\u001a\u00020\t¢\u0006\u0004\bP\u0010\u000bJ\r\u0010Q\u001a\u00020\u0010¢\u0006\u0004\bQ\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010RR$\u0010W\u001a\u0002052\u0006\u0010\u0016\u001a\u0002058G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR$\u0010Z\u001a\u0002052\u0006\u0010\u0016\u001a\u0002058G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bX\u0010T\"\u0004\bY\u0010VR$\u0010]\u001a\u0002052\u0006\u0010\u0016\u001a\u0002058G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u0010T\"\u0004\b\\\u0010VR$\u0010`\u001a\u0002052\u0006\u0010\u0016\u001a\u0002058G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u0010T\"\u0004\b_\u0010VR$\u0010f\u001a\u00020a2\u0006\u0010\u0016\u001a\u00020a8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u001d\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00138F¢\u0006\u0006\u001a\u0004\bg\u0010hR\u001d\u0010k\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020+0\u00138F¢\u0006\u0006\u001a\u0004\bj\u0010hR#\u0010n\u001a\u0014\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u000206048G¢\u0006\u0006\u001a\u0004\bl\u0010mR\u001d\u0010p\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020G0\u00138F¢\u0006\u0006\u001a\u0004\bo\u0010hR$\u0010v\u001a\u00020q2\u0006\u0010\u0016\u001a\u00020q8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\br\u0010s\"\u0004\bt\u0010u¨\u0006|"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint$Builder;", "_builder", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint$Builder;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint;", "_build", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint;", StringUtils.EMPTY, "clearId", "()V", "clearManufacturerName", "clearDescription", "clearFriendlyName", "clearAdditionalAttributes", StringUtils.EMPTY, "hasAdditionalAttributes", "()Z", "Lyc0/a;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint$DisplayCategory;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$DisplayCategoriesProxy;", "value", "addDisplayCategories", "(Lyc0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint$DisplayCategory;)V", "add", "plusAssignDisplayCategories", "plusAssign", StringUtils.EMPTY, "values", "addAllDisplayCategories", "(Lyc0/a;Ljava/lang/Iterable;)V", "addAll", "plusAssignAllDisplayCategories", StringUtils.EMPTY, "index", "setDisplayCategories", "(Lyc0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint$DisplayCategory;)V", "set", "clearDisplayCategories", "(Lyc0/a;)V", "clear", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$CapabilitiesProxy;", "addCapabilities", "(Lyc0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability;)V", "plusAssignCapabilities", "addAllCapabilities", "plusAssignAllCapabilities", "setCapabilities", "(Lyc0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability;)V", "clearCapabilities", "Lyc0/b;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$CookieProxy;", "key", "putCookie", "(Lyc0/b;Ljava/lang/String;Ljava/lang/String;)V", "put", "setCookie", "removeCookie", "(Lyc0/b;Ljava/lang/String;)V", "remove", StringUtils.EMPTY, "map", "putAllCookie", "(Lyc0/b;Ljava/util/Map;)V", "putAll", "clearCookie", "(Lyc0/b;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Connection;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$ConnectionsProxy;", "addConnections", "(Lyc0/a;Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Connection;)V", "plusAssignConnections", "addAllConnections", "plusAssignAllConnections", "setConnections", "(Lyc0/a;ILcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Connection;)V", "clearConnections", "clearRegistration", "hasRegistration", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint$Builder;", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "id", "getManufacturerName", "setManufacturerName", "manufacturerName", "getDescription", "setDescription", Breadcrumb.ERROR_DESCRIPTION_KEY, "getFriendlyName", "setFriendlyName", "friendlyName", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes;", "getAdditionalAttributes", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes;", "setAdditionalAttributes", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes;)V", "additionalAttributes", "getDisplayCategories", "()Lyc0/a;", "displayCategories", "getCapabilities", "capabilities", "getCookieMap", "()Lyc0/b;", "cookie", "getConnections", "connections", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Registration;", "getRegistration", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Registration;", "setRegistration", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Registration;)V", "registration", "Companion", "DisplayCategoriesProxy", "CapabilitiesProxy", "CookieProxy", "ConnectionsProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private final AlexaDiscovery.Endpoint.Builder _builder;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$CapabilitiesProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class CapabilitiesProxy extends yc0.c {
            private CapabilitiesProxy() {
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$Companion;", StringUtils.EMPTY, "<init>", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaDiscovery.Endpoint.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$ConnectionsProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class ConnectionsProxy extends yc0.c {
            private ConnectionsProxy() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$CookieProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class CookieProxy extends yc0.c {
            private CookieProxy() {
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$DisplayCategoriesProxy;", "Lyc0/c;", "<init>", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class DisplayCategoriesProxy extends yc0.c {
            private DisplayCategoriesProxy() {
            }
        }

        public /* synthetic */ Dsl(AlexaDiscovery.Endpoint.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
        @PublishedApi
        public final /* synthetic */ AlexaDiscovery.Endpoint _build() throws v2 {
            AlexaDiscovery.Endpoint endpointM6950build = this._builder.m6950build();
            Intrinsics.checkNotNullExpressionValue(endpointM6950build, "build(...)");
            return endpointM6950build;
        }

        @JvmName(name = "addAllCapabilities")
        public final /* synthetic */ void addAllCapabilities(yc0.a aVar, Iterable iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            this._builder.addAllCapabilities(iterable);
        }

        @JvmName(name = "addAllConnections")
        public final /* synthetic */ void addAllConnections(yc0.a aVar, Iterable iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            this._builder.addAllConnections(iterable);
        }

        @JvmName(name = "addAllDisplayCategories")
        public final /* synthetic */ void addAllDisplayCategories(yc0.a aVar, Iterable iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            this._builder.addAllDisplayCategories(iterable);
        }

        @JvmName(name = "addCapabilities")
        public final /* synthetic */ void addCapabilities(yc0.a aVar, AlexaDiscovery.Capability capability) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(capability, "value");
            this._builder.addCapabilities(capability);
        }

        @JvmName(name = "addConnections")
        public final /* synthetic */ void addConnections(yc0.a aVar, AlexaDiscovery.Connection connection) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(connection, "value");
            this._builder.addConnections(connection);
        }

        @JvmName(name = "addDisplayCategories")
        public final /* synthetic */ void addDisplayCategories(yc0.a aVar, AlexaDiscovery.Endpoint.DisplayCategory displayCategory) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(displayCategory, "value");
            this._builder.addDisplayCategories(displayCategory);
        }

        public final void clearAdditionalAttributes() {
            this._builder.clearAdditionalAttributes();
        }

        @JvmName(name = "clearCapabilities")
        public final /* synthetic */ void clearCapabilities(yc0.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            this._builder.clearCapabilities();
        }

        @JvmName(name = "clearConnections")
        public final /* synthetic */ void clearConnections(yc0.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            this._builder.clearConnections();
        }

        @JvmName(name = "clearCookie")
        public final /* synthetic */ void clearCookie(yc0.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "<this>");
            this._builder.clearCookie();
        }

        public final void clearDescription() {
            this._builder.clearDescription();
        }

        @JvmName(name = "clearDisplayCategories")
        public final /* synthetic */ void clearDisplayCategories(yc0.a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            this._builder.clearDisplayCategories();
        }

        public final void clearFriendlyName() {
            this._builder.clearFriendlyName();
        }

        public final void clearId() {
            this._builder.clearId();
        }

        public final void clearManufacturerName() {
            this._builder.clearManufacturerName();
        }

        public final void clearRegistration() {
            this._builder.clearRegistration();
        }

        @JvmName(name = "getAdditionalAttributes")
        @NotNull
        public final AlexaDiscovery.AdditionalAttributes getAdditionalAttributes() {
            AlexaDiscovery.AdditionalAttributes additionalAttributes = this._builder.getAdditionalAttributes();
            Intrinsics.checkNotNullExpressionValue(additionalAttributes, "getAdditionalAttributes(...)");
            return additionalAttributes;
        }

        public final /* synthetic */ yc0.a getCapabilities() {
            List<AlexaDiscovery.Capability> capabilitiesList = this._builder.getCapabilitiesList();
            Intrinsics.checkNotNullExpressionValue(capabilitiesList, "getCapabilitiesList(...)");
            return new yc0.a(capabilitiesList);
        }

        public final /* synthetic */ yc0.a getConnections() {
            List<AlexaDiscovery.Connection> connectionsList = this._builder.getConnectionsList();
            Intrinsics.checkNotNullExpressionValue(connectionsList, "getConnectionsList(...)");
            return new yc0.a(connectionsList);
        }

        @JvmName(name = "getCookieMap")
        public final /* synthetic */ yc0.b getCookieMap() {
            Map<String, String> cookieMap = this._builder.getCookieMap();
            Intrinsics.checkNotNullExpressionValue(cookieMap, "getCookieMap(...)");
            return new yc0.b(cookieMap);
        }

        @JvmName(name = "getDescription")
        @NotNull
        public final String getDescription() {
            String description = this._builder.getDescription();
            Intrinsics.checkNotNullExpressionValue(description, "getDescription(...)");
            return description;
        }

        public final /* synthetic */ yc0.a getDisplayCategories() {
            List<AlexaDiscovery.Endpoint.DisplayCategory> displayCategoriesList = this._builder.getDisplayCategoriesList();
            Intrinsics.checkNotNullExpressionValue(displayCategoriesList, "getDisplayCategoriesList(...)");
            return new yc0.a(displayCategoriesList);
        }

        @JvmName(name = "getFriendlyName")
        @NotNull
        public final String getFriendlyName() {
            String friendlyName = this._builder.getFriendlyName();
            Intrinsics.checkNotNullExpressionValue(friendlyName, "getFriendlyName(...)");
            return friendlyName;
        }

        @JvmName(name = "getId")
        @NotNull
        public final String getId() {
            String id = this._builder.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            return id;
        }

        @JvmName(name = "getManufacturerName")
        @NotNull
        public final String getManufacturerName() {
            String manufacturerName = this._builder.getManufacturerName();
            Intrinsics.checkNotNullExpressionValue(manufacturerName, "getManufacturerName(...)");
            return manufacturerName;
        }

        @JvmName(name = "getRegistration")
        @NotNull
        public final AlexaDiscovery.Registration getRegistration() {
            AlexaDiscovery.Registration registration = this._builder.getRegistration();
            Intrinsics.checkNotNullExpressionValue(registration, "getRegistration(...)");
            return registration;
        }

        public final boolean hasAdditionalAttributes() {
            return this._builder.hasAdditionalAttributes();
        }

        public final boolean hasRegistration() {
            return this._builder.hasRegistration();
        }

        @JvmName(name = "plusAssignAllCapabilities")
        public final /* synthetic */ void plusAssignAllCapabilities(yc0.a<AlexaDiscovery.Capability, CapabilitiesProxy> aVar, Iterable<AlexaDiscovery.Capability> iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            addAllCapabilities(aVar, iterable);
        }

        @JvmName(name = "plusAssignAllConnections")
        public final /* synthetic */ void plusAssignAllConnections(yc0.a<AlexaDiscovery.Connection, ConnectionsProxy> aVar, Iterable<AlexaDiscovery.Connection> iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            addAllConnections(aVar, iterable);
        }

        @JvmName(name = "plusAssignAllDisplayCategories")
        public final /* synthetic */ void plusAssignAllDisplayCategories(yc0.a<AlexaDiscovery.Endpoint.DisplayCategory, DisplayCategoriesProxy> aVar, Iterable<? extends AlexaDiscovery.Endpoint.DisplayCategory> iterable) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(iterable, "values");
            addAllDisplayCategories(aVar, iterable);
        }

        @JvmName(name = "plusAssignCapabilities")
        public final /* synthetic */ void plusAssignCapabilities(yc0.a<AlexaDiscovery.Capability, CapabilitiesProxy> aVar, AlexaDiscovery.Capability capability) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(capability, "value");
            addCapabilities(aVar, capability);
        }

        @JvmName(name = "plusAssignConnections")
        public final /* synthetic */ void plusAssignConnections(yc0.a<AlexaDiscovery.Connection, ConnectionsProxy> aVar, AlexaDiscovery.Connection connection) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(connection, "value");
            addConnections(aVar, connection);
        }

        @JvmName(name = "plusAssignDisplayCategories")
        public final /* synthetic */ void plusAssignDisplayCategories(yc0.a<AlexaDiscovery.Endpoint.DisplayCategory, DisplayCategoriesProxy> aVar, AlexaDiscovery.Endpoint.DisplayCategory displayCategory) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(displayCategory, "value");
            addDisplayCategories(aVar, displayCategory);
        }

        @JvmName(name = "putAllCookie")
        public final /* synthetic */ void putAllCookie(yc0.b bVar, Map map) {
            Intrinsics.checkNotNullParameter(bVar, "<this>");
            Intrinsics.checkNotNullParameter(map, "map");
            this._builder.putAllCookie(map);
        }

        @JvmName(name = "putCookie")
        public final void putCookie(@NotNull yc0.b<String, String, CookieProxy> bVar, @NotNull String str, @NotNull String str2) {
            Intrinsics.checkNotNullParameter(bVar, "<this>");
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(str2, "value");
            this._builder.putCookie(str, str2);
        }

        @JvmName(name = "removeCookie")
        public final /* synthetic */ void removeCookie(yc0.b bVar, String str) {
            Intrinsics.checkNotNullParameter(bVar, "<this>");
            Intrinsics.checkNotNullParameter(str, "key");
            this._builder.removeCookie(str);
        }

        @JvmName(name = "setAdditionalAttributes")
        public final void setAdditionalAttributes(@NotNull AlexaDiscovery.AdditionalAttributes additionalAttributes) {
            Intrinsics.checkNotNullParameter(additionalAttributes, "value");
            this._builder.setAdditionalAttributes(additionalAttributes);
        }

        @JvmName(name = "setCapabilities")
        public final /* synthetic */ void setCapabilities(yc0.a aVar, int i, AlexaDiscovery.Capability capability) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(capability, "value");
            this._builder.setCapabilities(i, capability);
        }

        @JvmName(name = "setConnections")
        public final /* synthetic */ void setConnections(yc0.a aVar, int i, AlexaDiscovery.Connection connection) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(connection, "value");
            this._builder.setConnections(i, connection);
        }

        @JvmName(name = "setCookie")
        public final /* synthetic */ void setCookie(yc0.b<String, String, CookieProxy> bVar, String str, String str2) {
            Intrinsics.checkNotNullParameter(bVar, "<this>");
            Intrinsics.checkNotNullParameter(str, "key");
            Intrinsics.checkNotNullParameter(str2, "value");
            putCookie(bVar, str, str2);
        }

        @JvmName(name = "setDescription")
        public final void setDescription(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setDescription(str);
        }

        @JvmName(name = "setDisplayCategories")
        public final /* synthetic */ void setDisplayCategories(yc0.a aVar, int i, AlexaDiscovery.Endpoint.DisplayCategory displayCategory) {
            Intrinsics.checkNotNullParameter(aVar, "<this>");
            Intrinsics.checkNotNullParameter(displayCategory, "value");
            this._builder.setDisplayCategories(i, displayCategory);
        }

        @JvmName(name = "setFriendlyName")
        public final void setFriendlyName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setFriendlyName(str);
        }

        @JvmName(name = "setId")
        public final void setId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setId(str);
        }

        @JvmName(name = "setManufacturerName")
        public final void setManufacturerName(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "value");
            this._builder.setManufacturerName(str);
        }

        @JvmName(name = "setRegistration")
        public final void setRegistration(@NotNull AlexaDiscovery.Registration registration) {
            Intrinsics.checkNotNullParameter(registration, "value");
            this._builder.setRegistration(registration);
        }

        private Dsl(AlexaDiscovery.Endpoint.Builder builder) {
            this._builder = builder;
        }
    }

    private EndpointKt() {
    }
}
