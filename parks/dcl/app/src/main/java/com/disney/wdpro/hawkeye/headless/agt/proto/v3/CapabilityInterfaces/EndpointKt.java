package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.protobuf.kotlin.DslList;
import com.google.protobuf.kotlin.DslMap;
import com.google.protobuf.kotlin.DslProxy;
import com.twilio.voice.EventGroupType;
import com.twilio.voice.EventKeys;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jivesoftware.smackx.message_fastening.element.FasteningElement;

/* JADX INFO: compiled from: EndpointKt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt;", "", "()V", "Dsl", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EndpointKt {
    public static final EndpointKt INSTANCE = new EndpointKt();

    /* JADX INFO: compiled from: EndpointKt.kt */
    @Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u001c\n\u0002\b\u0014\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u0000 g2\u00020\u0001:\u0005fghijB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u00104\u001a\u000205H\u0001J\u0006\u00106\u001a\u000207J\u0006\u00108\u001a\u000207J\u0006\u00109\u001a\u000207J\u0006\u0010:\u001a\u000207J\u0006\u0010;\u001a\u000207J\u0006\u0010<\u001a\u000207J\u0006\u0010=\u001a\u00020>J\u0006\u0010?\u001a\u00020>J%\u0010@\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0007¢\u0006\u0002\bAJ%\u0010@\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\r2\u0006\u0010\u0005\u001a\u00020\u0013H\u0007¢\u0006\u0002\bBJ%\u0010@\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\r2\u0006\u0010\u0005\u001a\u00020\"H\u0007¢\u0006\u0002\bCJ+\u0010D\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000e0FH\u0007¢\u0006\u0002\bGJ+\u0010D\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\r2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00130FH\u0007¢\u0006\u0002\bHJ+\u0010D\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\r2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\"0FH\u0007¢\u0006\u0002\bIJ\u001d\u0010J\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0007¢\u0006\u0002\bKJ\u001d\u0010J\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\rH\u0007¢\u0006\u0002\bLJ\u001d\u0010J\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\rH\u0007¢\u0006\u0002\bMJ#\u0010J\u001a\u000207*\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u0017H\u0007¢\u0006\u0002\bNJ&\u0010O\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0005\u001a\u00020\u000eH\u0087\n¢\u0006\u0002\bPJ,\u0010O\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u000e0FH\u0087\n¢\u0006\u0002\bQJ&\u0010O\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\r2\u0006\u0010\u0005\u001a\u00020\u0013H\u0087\n¢\u0006\u0002\bRJ,\u0010O\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\r2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00130FH\u0087\n¢\u0006\u0002\bSJ&\u0010O\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\r2\u0006\u0010\u0005\u001a\u00020\"H\u0087\n¢\u0006\u0002\bTJ,\u0010O\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\r2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\"0FH\u0087\n¢\u0006\u0002\bUJ3\u0010V\u001a\u000207*\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010W\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0018H\u0007¢\u0006\u0002\bXJ7\u0010Y\u001a\u000207*\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0012\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180[H\u0007¢\u0006\u0002\b\\J+\u0010]\u001a\u000207*\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010W\u001a\u00020\u0018H\u0007¢\u0006\u0002\b^J.\u0010_\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010`\u001a\u00020a2\u0006\u0010\u0005\u001a\u00020\u000eH\u0087\u0002¢\u0006\u0002\bbJ.\u0010_\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\r2\u0006\u0010`\u001a\u00020a2\u0006\u0010\u0005\u001a\u00020\u0013H\u0087\u0002¢\u0006\u0002\bcJ.\u0010_\u001a\u000207*\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\r2\u0006\u0010`\u001a\u00020a2\u0006\u0010\u0005\u001a\u00020\"H\u0087\u0002¢\u0006\u0002\bdJ4\u0010_\u001a\u000207*\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010W\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0018H\u0087\n¢\u0006\u0002\beR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001d\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\r8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R#\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001d\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\r8F¢\u0006\u0006\u001a\u0004\b$\u0010\u0011R$\u0010%\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b&\u0010\u001e\"\u0004\b'\u0010 R$\u0010(\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010 R$\u0010+\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00188G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b,\u0010\u001e\"\u0004\b-\u0010 R$\u0010/\u001a\u00020.2\u0006\u0010\u0005\u001a\u00020.8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006k"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl;", "", "_builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint$Builder;", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint$Builder;)V", "value", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes;", "additionalAttributes", "getAdditionalAttributes", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes;", "setAdditionalAttributes", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$AdditionalAttributes;)V", "capabilities", "Lcom/google/protobuf/kotlin/DslList;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Capability;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$CapabilitiesProxy;", "getCapabilities", "()Lcom/google/protobuf/kotlin/DslList;", "connections", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Connection;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$ConnectionsProxy;", "getConnections", "cookie", "Lcom/google/protobuf/kotlin/DslMap;", "", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$CookieProxy;", "getCookieMap", "()Lcom/google/protobuf/kotlin/DslMap;", "description", "getDescription", "()Ljava/lang/String;", "setDescription", "(Ljava/lang/String;)V", "displayCategories", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint$DisplayCategory;", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$DisplayCategoriesProxy;", "getDisplayCategories", "friendlyName", "getFriendlyName", "setFriendlyName", "id", "getId", "setId", "manufacturerName", "getManufacturerName", "setManufacturerName", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Registration;", EventGroupType.REGISTRATION_EVENT_GROUP, "getRegistration", "()Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Registration;", "setRegistration", "(Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Registration;)V", "_build", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint;", "clearAdditionalAttributes", "", "clearDescription", "clearFriendlyName", "clearId", "clearManufacturerName", "clearRegistration", "hasAdditionalAttributes", "", "hasRegistration", ProductAction.ACTION_ADD, "addCapabilities", "addConnections", "addDisplayCategories", "addAll", EventKeys.VALUES_KEY, "", "addAllCapabilities", "addAllConnections", "addAllDisplayCategories", FasteningElement.ATTR_CLEAR, "clearCapabilities", "clearConnections", "clearDisplayCategories", "clearCookie", "plusAssign", "plusAssignCapabilities", "plusAssignAllCapabilities", "plusAssignConnections", "plusAssignAllConnections", "plusAssignDisplayCategories", "plusAssignAllDisplayCategories", "put", "key", "putCookie", "putAll", AnalyticsConstants.DISNEY_PORT_MAP_STATE_SUFFIX, "", "putAllCookie", "remove", "removeCookie", "set", "index", "", "setCapabilities", "setConnections", "setDisplayCategories", "setCookie", "CapabilitiesProxy", "Companion", "ConnectionsProxy", "CookieProxy", "DisplayCategoriesProxy", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final AlexaDiscovery.Endpoint.Builder _builder;

        public /* synthetic */ Dsl(AlexaDiscovery.Endpoint.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        private Dsl(AlexaDiscovery.Endpoint.Builder builder) {
            this._builder = builder;
        }

        /* JADX INFO: compiled from: EndpointKt.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$Companion;", "", "()V", "_create", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl;", "builder", "Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/AlexaDiscovery$Endpoint$Builder;", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            @PublishedApi
            public final /* synthetic */ Dsl _create(AlexaDiscovery.Endpoint.Builder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                return new Dsl(builder, null);
            }
        }

        @PublishedApi
        public final /* synthetic */ AlexaDiscovery.Endpoint _build() {
            AlexaDiscovery.Endpoint endpointBuild = this._builder.build();
            Intrinsics.checkNotNullExpressionValue(endpointBuild, "_builder.build()");
            return endpointBuild;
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

        @JvmName(name = "getManufacturerName")
        public final String getManufacturerName() {
            String manufacturerName = this._builder.getManufacturerName();
            Intrinsics.checkNotNullExpressionValue(manufacturerName, "_builder.getManufacturerName()");
            return manufacturerName;
        }

        @JvmName(name = "setManufacturerName")
        public final void setManufacturerName(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setManufacturerName(value);
        }

        public final void clearManufacturerName() {
            this._builder.clearManufacturerName();
        }

        @JvmName(name = "getDescription")
        public final String getDescription() {
            String description = this._builder.getDescription();
            Intrinsics.checkNotNullExpressionValue(description, "_builder.getDescription()");
            return description;
        }

        @JvmName(name = "setDescription")
        public final void setDescription(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setDescription(value);
        }

        public final void clearDescription() {
            this._builder.clearDescription();
        }

        @JvmName(name = "getFriendlyName")
        public final String getFriendlyName() {
            String friendlyName = this._builder.getFriendlyName();
            Intrinsics.checkNotNullExpressionValue(friendlyName, "_builder.getFriendlyName()");
            return friendlyName;
        }

        @JvmName(name = "setFriendlyName")
        public final void setFriendlyName(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setFriendlyName(value);
        }

        public final void clearFriendlyName() {
            this._builder.clearFriendlyName();
        }

        @JvmName(name = "getAdditionalAttributes")
        public final AlexaDiscovery.AdditionalAttributes getAdditionalAttributes() {
            AlexaDiscovery.AdditionalAttributes additionalAttributes = this._builder.getAdditionalAttributes();
            Intrinsics.checkNotNullExpressionValue(additionalAttributes, "_builder.getAdditionalAttributes()");
            return additionalAttributes;
        }

        @JvmName(name = "setAdditionalAttributes")
        public final void setAdditionalAttributes(AlexaDiscovery.AdditionalAttributes value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setAdditionalAttributes(value);
        }

        public final void clearAdditionalAttributes() {
            this._builder.clearAdditionalAttributes();
        }

        public final boolean hasAdditionalAttributes() {
            return this._builder.hasAdditionalAttributes();
        }

        /* JADX INFO: compiled from: EndpointKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$DisplayCategoriesProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class DisplayCategoriesProxy extends DslProxy {
            private DisplayCategoriesProxy() {
            }
        }

        public final /* synthetic */ DslList getDisplayCategories() {
            List<AlexaDiscovery.Endpoint.DisplayCategory> displayCategoriesList = this._builder.getDisplayCategoriesList();
            Intrinsics.checkNotNullExpressionValue(displayCategoriesList, "_builder.getDisplayCategoriesList()");
            return new DslList(displayCategoriesList);
        }

        @JvmName(name = "addDisplayCategories")
        public final /* synthetic */ void addDisplayCategories(DslList dslList, AlexaDiscovery.Endpoint.DisplayCategory value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addDisplayCategories(value);
        }

        @JvmName(name = "plusAssignDisplayCategories")
        public final /* synthetic */ void plusAssignDisplayCategories(DslList<AlexaDiscovery.Endpoint.DisplayCategory, DisplayCategoriesProxy> dslList, AlexaDiscovery.Endpoint.DisplayCategory value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addDisplayCategories(dslList, value);
        }

        @JvmName(name = "addAllDisplayCategories")
        public final /* synthetic */ void addAllDisplayCategories(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllDisplayCategories(values);
        }

        @JvmName(name = "plusAssignAllDisplayCategories")
        public final /* synthetic */ void plusAssignAllDisplayCategories(DslList<AlexaDiscovery.Endpoint.DisplayCategory, DisplayCategoriesProxy> dslList, Iterable<? extends AlexaDiscovery.Endpoint.DisplayCategory> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllDisplayCategories(dslList, values);
        }

        @JvmName(name = "setDisplayCategories")
        public final /* synthetic */ void setDisplayCategories(DslList dslList, int i, AlexaDiscovery.Endpoint.DisplayCategory value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setDisplayCategories(i, value);
        }

        @JvmName(name = "clearDisplayCategories")
        public final /* synthetic */ void clearDisplayCategories(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearDisplayCategories();
        }

        /* JADX INFO: compiled from: EndpointKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$CapabilitiesProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class CapabilitiesProxy extends DslProxy {
            private CapabilitiesProxy() {
            }
        }

        public final /* synthetic */ DslList getCapabilities() {
            List<AlexaDiscovery.Capability> capabilitiesList = this._builder.getCapabilitiesList();
            Intrinsics.checkNotNullExpressionValue(capabilitiesList, "_builder.getCapabilitiesList()");
            return new DslList(capabilitiesList);
        }

        @JvmName(name = "addCapabilities")
        public final /* synthetic */ void addCapabilities(DslList dslList, AlexaDiscovery.Capability value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addCapabilities(value);
        }

        @JvmName(name = "plusAssignCapabilities")
        public final /* synthetic */ void plusAssignCapabilities(DslList<AlexaDiscovery.Capability, CapabilitiesProxy> dslList, AlexaDiscovery.Capability value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addCapabilities(dslList, value);
        }

        @JvmName(name = "addAllCapabilities")
        public final /* synthetic */ void addAllCapabilities(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllCapabilities(values);
        }

        @JvmName(name = "plusAssignAllCapabilities")
        public final /* synthetic */ void plusAssignAllCapabilities(DslList<AlexaDiscovery.Capability, CapabilitiesProxy> dslList, Iterable<AlexaDiscovery.Capability> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllCapabilities(dslList, values);
        }

        @JvmName(name = "setCapabilities")
        public final /* synthetic */ void setCapabilities(DslList dslList, int i, AlexaDiscovery.Capability value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setCapabilities(i, value);
        }

        @JvmName(name = "clearCapabilities")
        public final /* synthetic */ void clearCapabilities(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearCapabilities();
        }

        /* JADX INFO: compiled from: EndpointKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$CookieProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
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

        /* JADX INFO: compiled from: EndpointKt.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/agt/proto/v3/CapabilityInterfaces/EndpointKt$Dsl$ConnectionsProxy;", "Lcom/google/protobuf/kotlin/DslProxy;", "()V", "hawkeye-headless-agt_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
        public static final class ConnectionsProxy extends DslProxy {
            private ConnectionsProxy() {
            }
        }

        public final /* synthetic */ DslList getConnections() {
            List<AlexaDiscovery.Connection> connectionsList = this._builder.getConnectionsList();
            Intrinsics.checkNotNullExpressionValue(connectionsList, "_builder.getConnectionsList()");
            return new DslList(connectionsList);
        }

        @JvmName(name = "addConnections")
        public final /* synthetic */ void addConnections(DslList dslList, AlexaDiscovery.Connection value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.addConnections(value);
        }

        @JvmName(name = "plusAssignConnections")
        public final /* synthetic */ void plusAssignConnections(DslList<AlexaDiscovery.Connection, ConnectionsProxy> dslList, AlexaDiscovery.Connection value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            addConnections(dslList, value);
        }

        @JvmName(name = "addAllConnections")
        public final /* synthetic */ void addAllConnections(DslList dslList, Iterable values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            this._builder.addAllConnections(values);
        }

        @JvmName(name = "plusAssignAllConnections")
        public final /* synthetic */ void plusAssignAllConnections(DslList<AlexaDiscovery.Connection, ConnectionsProxy> dslList, Iterable<AlexaDiscovery.Connection> values) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(values, "values");
            addAllConnections(dslList, values);
        }

        @JvmName(name = "setConnections")
        public final /* synthetic */ void setConnections(DslList dslList, int i, AlexaDiscovery.Connection value) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setConnections(i, value);
        }

        @JvmName(name = "clearConnections")
        public final /* synthetic */ void clearConnections(DslList dslList) {
            Intrinsics.checkNotNullParameter(dslList, "<this>");
            this._builder.clearConnections();
        }

        @JvmName(name = "getRegistration")
        public final AlexaDiscovery.Registration getRegistration() {
            AlexaDiscovery.Registration registration = this._builder.getRegistration();
            Intrinsics.checkNotNullExpressionValue(registration, "_builder.getRegistration()");
            return registration;
        }

        @JvmName(name = "setRegistration")
        public final void setRegistration(AlexaDiscovery.Registration value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this._builder.setRegistration(value);
        }

        public final void clearRegistration() {
            this._builder.clearRegistration();
        }

        public final boolean hasRegistration() {
            return this._builder.hasRegistration();
        }
    }

    private EndpointKt() {
    }
}
