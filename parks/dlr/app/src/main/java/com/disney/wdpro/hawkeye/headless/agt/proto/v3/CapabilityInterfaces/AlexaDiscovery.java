package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass;
import com.google.protobuf.a1;
import com.google.protobuf.e3;
import com.google.protobuf.g2;
import com.google.protobuf.h1;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
import com.google.protobuf.l2;
import com.google.protobuf.m0;
import com.google.protobuf.n0;
import com.google.protobuf.n1;
import com.google.protobuf.v2;
import com.google.protobuf.x;
import com.google.protobuf.x2;
import com.google.protobuf.y0;
import com.google.protobuf.y1;
import com.google.protobuf.z;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class AlexaDiscovery {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n\u0014AlexaDiscovery.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\u001a\u000bScope.proto\u001a\u000fResources.proto\u001a\u000fSemantics.proto\"Þ\b\n\bEndpoint\u0012\n\n\u0002id\u0018\u0001 \u0001(\t\u0012\u0018\n\u0010manufacturerName\u0018\u0002 \u0001(\t\u0012\u0013\n\u000bdescription\u0018\u0003 \u0001(\t\u0012\u0014\n\ffriendlyName\u0018\u0004 \u0001(\t\u0012w\n\u0014additionalAttributes\u0018\u0005 \u0001(\u000b2Y.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AdditionalAttributes\u0012x\n\u0011displayCategories\u0018\u0006 \u0003(\u000e2].com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Endpoint.DisplayCategory\u0012e\n\fcapabilities\u0018\u0007 \u0003(\u000b2O.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Capability\u0012i\n\u0006cookie\u0018\b \u0003(\u000b2Y.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Endpoint.CookieEntry\u0012d\n\u000bconnections\u0018\t \u0003(\u000b2O.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Connection\u0012g\n\fregistration\u0018\n \u0001(\u000b2Q.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Registration\u001a-\n\u000bCookieEntry\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\t\u0012\r\n\u0005value\u0018\u0002 \u0001(\t:\u00028\u0001\"½\u0002\n\u000fDisplayCategory\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\u0014\n\u0010ACTIVITY_TRIGGER\u0010\u0001\u0012\n\n\u0006CAMERA\u0010\u0002\u0012\u0012\n\u000eCONTACT_SENSOR\u0010\u0003\u0012\b\n\u0004DOOR\u0010\u0004\u0012\f\n\bDOORBELL\u0010\u0005\u0012\t\n\u0005LIGHT\u0010\u0006\u0012\r\n\tMICROWAVE\u0010\u0007\u0012\u0011\n\rMOTION_SENSOR\u0010\b\u0012\t\n\u0005OTHER\u0010\t\u0012\u0011\n\rSCENE_TRIGGER\u0010\n\u0012\u0012\n\u000eSECURITY_PANEL\u0010\u000b\u0012\r\n\tSMARTLOCK\u0010\f\u0012\r\n\tSMARTPLUG\u0010\r\u0012\u000b\n\u0007SPEAKER\u0010\u000e\u0012\n\n\u0006SWITCH\u0010\u000f\u0012\u0016\n\u0012TEMPERATURE_SENSOR\u0010\u0010\u0012\u000e\n\nTHERMOSTAT\u0010\u0011\u0012\u0006\n\u0002TV\u0010\u0012\"R\n\fRegistration\u0012\u001a\n\u0012deviceSerialNumber\u0018\u0001 \u0001(\t\u0012\u0011\n\tproductId\u0018\u0002 \u0001(\t\u0012\u0013\n\u000bdeviceToken\u0018\u0003 \u0001(\t\"\u009d\u0001\n\u0014AdditionalAttributes\u0012\u0014\n\fmanufacturer\u0018\u0001 \u0001(\t\u0012\r\n\u0005model\u0018\u0002 \u0001(\t\u0012\u0014\n\fserialNumber\u0018\u0003 \u0001(\t\u0012\u0017\n\u000ffirmwareVersion\u0018\u0004 \u0001(\t\u0012\u0017\n\u000fsoftwareVersion\u0018\u0005 \u0001(\t\u0012\u0018\n\u0010customIdentifier\u0018\u0006 \u0001(\t\"\u009f\u0004\n\nCapability\u0012b\n\u0004type\u0018\u0001 \u0001(\u000e2T.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Capability.Type\u0012\u0011\n\tinterface\u0018\u0002 \u0001(\t\u0012\u000f\n\u0007version\u0018\u0003 \u0001(\t\u0012c\n\nproperties\u0018\u0004 \u0001(\u000b2O.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Properties\u0012\u0010\n\binstance\u0018\u0005 \u0001(\t\u0012u\n\u0013capabilityResources\u0018\u0006 \u0001(\u000b2X.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.CapabilityResources\u0012\u0018\n\u0010additionalFields\u0018\u0007 \u0001(\f\u0012L\n\tsemantics\u0018\b \u0001(\u000b29.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Semantics\"3\n\u0004Type\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\u0013\n\u000fALEXA_INTERFACE\u0010\u0001\"Â\u0001\n\nProperties\u0012i\n\tsupported\u0018\u0001 \u0003(\u000b2V.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.SupportedProperty\u0012\u001b\n\u0013proactivelyReported\u0018\u0002 \u0001(\b\u0012\u0013\n\u000bretrievable\u0018\u0003 \u0001(\b\u0012\u0017\n\u000fnonControllable\u0018\u0004 \u0001(\b\"!\n\u0011SupportedProperty\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\"c\n\u0013CapabilityResources\u0012L\n\rfriendlyNames\u0018\u0001 \u0003(\u000b25.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Label\"\u009b\u0002\n\nConnection\u0012b\n\u0004type\u0018\u0001 \u0001(\u000e2T.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Connection.Type\u0012\u0012\n\nmacAddress\u0018\u0002 \u0001(\t\u0012\u000e\n\u0006homeId\u0018\u0003 \u0001(\t\u0012\u000e\n\u0006nodeId\u0018\u0004 \u0001(\t\u0012\r\n\u0005value\u0018\u0005 \u0001(\t\"f\n\u0004Type\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\n\n\u0006TCP_IP\u0010\u0001\u0012\n\n\u0006ZIGBEE\u0010\u0002\u0012\t\n\u0005ZWAVE\u0010\u0003\u0012\u000b\n\u0007UNKNOWN\u0010\u0004\u0012\r\n\tBLUETOOTH\u0010\u0005\u0012\u0007\n\u0003USB\u0010\u0006\"P\n\bDiscover\u0012D\n\u0005scope\u0018\u0001 \u0001(\u000b25.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Scope\"t\n\u0010DiscoverResponse\u0012`\n\tendpoints\u0018\u0001 \u0003(\u000b2M.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Endpoint\"»\u0001\n\u0011AddOrUpdateReport\u0012`\n\tendpoints\u0018\u0001 \u0003(\u000b2M.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Endpoint\u0012D\n\u0005scope\u0018\u0002 \u0001(\u000b25.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Scope\"¶\u0001\n\fDeleteReport\u0012`\n\tendpoints\u0018\u0001 \u0003(\u000b2M.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Endpoint\u0012D\n\u0005scope\u0018\u0002 \u0001(\u000b25.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Scopeb\u0006proto3"}, new com.google.protobuf.q.h[]{ScopeOuterClass.getDescriptor(), Resources.getDescriptor(), SemanticsOuterClass.getDescriptor()});
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_CookieEntry_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_CookieEntry_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_fieldAccessorTable;

    public static final class AddOrUpdateReport extends k0 implements AddOrUpdateReportOrBuilder {
        public static final int ENDPOINTS_FIELD_NUMBER = 1;
        public static final int SCOPE_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private List<Endpoint> endpoints_;
        private byte memoizedIsInitialized;
        private ScopeOuterClass.Scope scope_;
        private static final AddOrUpdateReport DEFAULT_INSTANCE = new AddOrUpdateReport();
        private static final y1<AddOrUpdateReport> PARSER = new a();

        class a extends com.google.protobuf.c<AddOrUpdateReport> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public AddOrUpdateReport j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = AddOrUpdateReport.newBuilder();
                try {
                    builderNewBuilder.m6637mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6616buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6616buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6616buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6616buildPartial());
                }
            }
        }

        public static AddOrUpdateReport getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6610toBuilder();
        }

        public static AddOrUpdateReport parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static AddOrUpdateReport parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (AddOrUpdateReport) PARSER.i(byteBuffer);
        }

        public static y1<AddOrUpdateReport> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AddOrUpdateReport)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            AddOrUpdateReport addOrUpdateReport = (AddOrUpdateReport) obj;
            if (getEndpointsList().equals(addOrUpdateReport.getEndpointsList()) && hasScope() == addOrUpdateReport.hasScope()) {
                return (!hasScope() || getScope().equals(addOrUpdateReport.getScope())) && getUnknownFields().equals(addOrUpdateReport.getUnknownFields());
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public Endpoint getEndpoints(int i) {
            return this.endpoints_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public int getEndpointsCount() {
            return this.endpoints_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public List<Endpoint> getEndpointsList() {
            return this.endpoints_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public EndpointOrBuilder getEndpointsOrBuilder(int i) {
            return this.endpoints_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public List<? extends EndpointOrBuilder> getEndpointsOrBuilderList() {
            return this.endpoints_;
        }

        public y1<AddOrUpdateReport> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public ScopeOuterClass.Scope getScope() {
            ScopeOuterClass.Scope scope = this.scope_;
            return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
            return getScope();
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = 0;
            for (int i2 = 0; i2 < this.endpoints_.size(); i2++) {
                iG += com.google.protobuf.m.G(1, this.endpoints_.get(i2));
            }
            if (this.scope_ != null) {
                iG += com.google.protobuf.m.G(2, getScope());
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public boolean hasScope() {
            return this.scope_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getEndpointsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getEndpointsList().hashCode();
            }
            if (hasScope()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getScope().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_fieldAccessorTable.d(AddOrUpdateReport.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            for (int i = 0; i < this.endpoints_.size(); i++) {
                mVar.J0(1, this.endpoints_.get(i));
            }
            if (this.scope_ != null) {
                mVar.J0(2, getScope());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new AddOrUpdateReport();
        }

        public static final class Builder extends k0.b<Builder> implements AddOrUpdateReportOrBuilder {
            private int bitField0_;
            private g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> endpointsBuilder_;
            private List<Endpoint> endpoints_;
            private l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> scopeBuilder_;
            private ScopeOuterClass.Scope scope_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.endpoints_ = new ArrayList(this.endpoints_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> E() {
                if (this.endpointsBuilder_ == null) {
                    this.endpointsBuilder_ = new g2<>(this.endpoints_, (this.bitField0_ & 1) != 0, p(), w());
                    this.endpoints_ = null;
                }
                return this.endpointsBuilder_;
            }

            private l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> F() {
                if (this.scopeBuilder_ == null) {
                    this.scopeBuilder_ = new l2<>(getScope(), p(), w());
                    this.scope_ = null;
                }
                return this.scopeBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_descriptor;
            }

            public Builder addAllEndpoints(Iterable<? extends Endpoint> iterable) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.endpoints_);
                z();
                return this;
            }

            public Builder addEndpoints(Endpoint endpoint) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var != null) {
                    g2Var.f(endpoint);
                    return this;
                }
                endpoint.getClass();
                C();
                this.endpoints_.add(endpoint);
                z();
                return this;
            }

            public Endpoint.Builder addEndpointsBuilder() {
                return E().d(Endpoint.getDefaultInstance());
            }

            public Builder clearEndpoints() {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.endpoints_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            public Builder clearScope() {
                if (this.scopeBuilder_ == null) {
                    this.scope_ = null;
                    z();
                    return this;
                }
                this.scope_ = null;
                this.scopeBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public Endpoint getEndpoints(int i) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                return g2Var == null ? this.endpoints_.get(i) : g2Var.o(i);
            }

            public Endpoint.Builder getEndpointsBuilder(int i) {
                return E().l(i);
            }

            public List<Endpoint.Builder> getEndpointsBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public int getEndpointsCount() {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                return g2Var == null ? this.endpoints_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public List<Endpoint> getEndpointsList() {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.endpoints_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public EndpointOrBuilder getEndpointsOrBuilder(int i) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                return g2Var == null ? this.endpoints_.get(i) : (EndpointOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public List<? extends EndpointOrBuilder> getEndpointsOrBuilderList() {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.endpoints_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public ScopeOuterClass.Scope getScope() {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                ScopeOuterClass.Scope scope = this.scope_;
                return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
            }

            public ScopeOuterClass.Scope.Builder getScopeBuilder() {
                z();
                return F().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    return (ScopeOuterClass.ScopeOrBuilder) l2Var.g();
                }
                ScopeOuterClass.Scope scope = this.scope_;
                return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public boolean hasScope() {
                return (this.scopeBuilder_ == null && this.scope_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeScope(ScopeOuterClass.Scope scope) {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    l2Var.h(scope);
                    return this;
                }
                ScopeOuterClass.Scope scope2 = this.scope_;
                if (scope2 != null) {
                    this.scope_ = ScopeOuterClass.Scope.newBuilder(scope2).mergeFrom(scope).m9127buildPartial();
                } else {
                    this.scope_ = scope;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_fieldAccessorTable.d(AddOrUpdateReport.class, Builder.class);
            }

            public Builder removeEndpoints(int i) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.endpoints_.remove(i);
                z();
                return this;
            }

            public Builder setEndpoints(int i, Endpoint endpoint) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, endpoint);
                    return this;
                }
                endpoint.getClass();
                C();
                this.endpoints_.set(i, endpoint);
                z();
                return this;
            }

            public Builder setScope(ScopeOuterClass.Scope scope) {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    l2Var.j(scope);
                    return this;
                }
                scope.getClass();
                this.scope_ = scope;
                z();
                return this;
            }

            private Builder() {
                this.endpoints_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6612addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AddOrUpdateReport m6614build() throws v2 {
                AddOrUpdateReport addOrUpdateReportM6616buildPartial = m6616buildPartial();
                if (addOrUpdateReportM6616buildPartial.isInitialized()) {
                    return addOrUpdateReportM6616buildPartial;
                }
                throw com.google.protobuf.a.a.k(addOrUpdateReportM6616buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AddOrUpdateReport m6616buildPartial() {
                AddOrUpdateReport addOrUpdateReport = new AddOrUpdateReport(this);
                int i = this.bitField0_;
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    if ((i & 1) != 0) {
                        this.endpoints_ = Collections.unmodifiableList(this.endpoints_);
                        this.bitField0_ &= -2;
                    }
                    addOrUpdateReport.endpoints_ = this.endpoints_;
                } else {
                    addOrUpdateReport.endpoints_ = g2Var.g();
                }
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var == null) {
                    addOrUpdateReport.scope_ = this.scope_;
                } else {
                    addOrUpdateReport.scope_ = l2Var.b();
                }
                y();
                return addOrUpdateReport;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6622clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AddOrUpdateReport mo6606getDefaultInstanceForType() {
                return AddOrUpdateReport.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6642setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6644setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6646setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public Endpoint.Builder addEndpointsBuilder(int i) {
                return E().c(i, Endpoint.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6625clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6640mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.endpoints_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6620clear() {
                super.clear();
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    this.endpoints_ = Collections.EMPTY_LIST;
                } else {
                    this.endpoints_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                if (this.scopeBuilder_ == null) {
                    this.scope_ = null;
                    return this;
                }
                this.scope_ = null;
                this.scopeBuilder_ = null;
                return this;
            }

            public Builder setScope(ScopeOuterClass.Scope.Builder builder) {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var == null) {
                    this.scope_ = builder.m9125build();
                    z();
                    return this;
                }
                l2Var.j(builder.m9125build());
                return this;
            }

            public Builder addEndpoints(int i, Endpoint endpoint) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    endpoint.getClass();
                    C();
                    this.endpoints_.add(i, endpoint);
                    z();
                    return this;
                }
                g2Var.e(i, endpoint);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6631clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6635mergeFrom(h1 h1Var) {
                if (h1Var instanceof AddOrUpdateReport) {
                    return mergeFrom((AddOrUpdateReport) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setEndpoints(int i, Endpoint.Builder builder) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    C();
                    this.endpoints_.set(i, builder.m6950build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m6950build());
                return this;
            }

            public Builder mergeFrom(AddOrUpdateReport addOrUpdateReport) {
                if (addOrUpdateReport == AddOrUpdateReport.getDefaultInstance()) {
                    return this;
                }
                if (this.endpointsBuilder_ == null) {
                    if (!addOrUpdateReport.endpoints_.isEmpty()) {
                        if (this.endpoints_.isEmpty()) {
                            this.endpoints_ = addOrUpdateReport.endpoints_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.endpoints_.addAll(addOrUpdateReport.endpoints_);
                        }
                        z();
                    }
                } else if (!addOrUpdateReport.endpoints_.isEmpty()) {
                    if (this.endpointsBuilder_.u()) {
                        this.endpointsBuilder_.i();
                        this.endpointsBuilder_ = null;
                        this.endpoints_ = addOrUpdateReport.endpoints_;
                        this.bitField0_ &= -2;
                        this.endpointsBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.endpointsBuilder_.b(addOrUpdateReport.endpoints_);
                    }
                }
                if (addOrUpdateReport.hasScope()) {
                    mergeScope(addOrUpdateReport.getScope());
                }
                m6640mergeUnknownFields(addOrUpdateReport.getUnknownFields());
                z();
                return this;
            }

            public Builder addEndpoints(Endpoint.Builder builder) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    C();
                    this.endpoints_.add(builder.m6950build());
                    z();
                    return this;
                }
                g2Var.f(builder.m6950build());
                return this;
            }

            public Builder addEndpoints(int i, Endpoint.Builder builder) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    C();
                    this.endpoints_.add(i, builder.m6950build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m6950build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6637mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    Endpoint endpointB = kVar.B(Endpoint.parser(), zVar);
                                    g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.endpoints_.add(endpointB);
                                    } else {
                                        g2Var.f(endpointB);
                                    }
                                } else if (iL != 18) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    kVar.C(F().e(), zVar);
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private AddOrUpdateReport(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(AddOrUpdateReport addOrUpdateReport) {
            return DEFAULT_INSTANCE.m6610toBuilder().mergeFrom(addOrUpdateReport);
        }

        public static AddOrUpdateReport parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (AddOrUpdateReport) PARSER.l(byteBuffer, zVar);
        }

        public static AddOrUpdateReport parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static AddOrUpdateReport parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (AddOrUpdateReport) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public AddOrUpdateReport mo6606getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6608newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6610toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private AddOrUpdateReport() {
            this.memoizedIsInitialized = (byte) -1;
            this.endpoints_ = Collections.EMPTY_LIST;
        }

        public static AddOrUpdateReport parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (AddOrUpdateReport) PARSER.b(jVar, zVar);
        }

        public static AddOrUpdateReport parseFrom(byte[] bArr) throws n0 {
            return (AddOrUpdateReport) PARSER.a(bArr);
        }

        public static AddOrUpdateReport parseFrom(byte[] bArr, z zVar) throws n0 {
            return (AddOrUpdateReport) PARSER.m(bArr, zVar);
        }

        public static AddOrUpdateReport parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static AddOrUpdateReport parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static AddOrUpdateReport parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static AddOrUpdateReport parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface AddOrUpdateReportOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6606getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6606getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        Endpoint getEndpoints(int i);

        int getEndpointsCount();

        List<Endpoint> getEndpointsList();

        EndpointOrBuilder getEndpointsOrBuilder(int i);

        List<? extends EndpointOrBuilder> getEndpointsOrBuilderList();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        ScopeOuterClass.Scope getScope();

        ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        boolean hasScope();

        /* synthetic */ boolean isInitialized();
    }

    public static final class AdditionalAttributes extends k0 implements AdditionalAttributesOrBuilder {
        public static final int CUSTOMIDENTIFIER_FIELD_NUMBER = 6;
        public static final int FIRMWAREVERSION_FIELD_NUMBER = 4;
        public static final int MANUFACTURER_FIELD_NUMBER = 1;
        public static final int MODEL_FIELD_NUMBER = 2;
        public static final int SERIALNUMBER_FIELD_NUMBER = 3;
        public static final int SOFTWAREVERSION_FIELD_NUMBER = 5;
        private static final long serialVersionUID = 0;
        private volatile Object customIdentifier_;
        private volatile Object firmwareVersion_;
        private volatile Object manufacturer_;
        private byte memoizedIsInitialized;
        private volatile Object model_;
        private volatile Object serialNumber_;
        private volatile Object softwareVersion_;
        private static final AdditionalAttributes DEFAULT_INSTANCE = new AdditionalAttributes();
        private static final y1<AdditionalAttributes> PARSER = new a();

        class a extends com.google.protobuf.c<AdditionalAttributes> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public AdditionalAttributes j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = AdditionalAttributes.newBuilder();
                try {
                    builderNewBuilder.m6679mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6658buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6658buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6658buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6658buildPartial());
                }
            }
        }

        public static AdditionalAttributes getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6652toBuilder();
        }

        public static AdditionalAttributes parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static AdditionalAttributes parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (AdditionalAttributes) PARSER.i(byteBuffer);
        }

        public static y1<AdditionalAttributes> parser() {
            return PARSER;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AdditionalAttributes)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            AdditionalAttributes additionalAttributes = (AdditionalAttributes) obj;
            return getManufacturer().equals(additionalAttributes.getManufacturer()) && getModel().equals(additionalAttributes.getModel()) && getSerialNumber().equals(additionalAttributes.getSerialNumber()) && getFirmwareVersion().equals(additionalAttributes.getFirmwareVersion()) && getSoftwareVersion().equals(additionalAttributes.getSoftwareVersion()) && getCustomIdentifier().equals(additionalAttributes.getCustomIdentifier()) && getUnknownFields().equals(additionalAttributes.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public String getCustomIdentifier() {
            Object obj = this.customIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.customIdentifier_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public com.google.protobuf.j getCustomIdentifierBytes() {
            Object obj = this.customIdentifier_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.customIdentifier_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public String getFirmwareVersion() {
            Object obj = this.firmwareVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.firmwareVersion_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public com.google.protobuf.j getFirmwareVersionBytes() {
            Object obj = this.firmwareVersion_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.firmwareVersion_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public String getManufacturer() {
            Object obj = this.manufacturer_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.manufacturer_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public com.google.protobuf.j getManufacturerBytes() {
            Object obj = this.manufacturer_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.manufacturer_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public String getModel() {
            Object obj = this.model_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.model_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public com.google.protobuf.j getModelBytes() {
            Object obj = this.model_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.model_ = jVarQ;
            return jVarQ;
        }

        public y1<AdditionalAttributes> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public String getSerialNumber() {
            Object obj = this.serialNumber_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.serialNumber_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public com.google.protobuf.j getSerialNumberBytes() {
            Object obj = this.serialNumber_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.serialNumber_ = jVarQ;
            return jVarQ;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = !k0.v(this.manufacturer_) ? k0.l(1, this.manufacturer_) : 0;
            if (!k0.v(this.model_)) {
                iL += k0.l(2, this.model_);
            }
            if (!k0.v(this.serialNumber_)) {
                iL += k0.l(3, this.serialNumber_);
            }
            if (!k0.v(this.firmwareVersion_)) {
                iL += k0.l(4, this.firmwareVersion_);
            }
            if (!k0.v(this.softwareVersion_)) {
                iL += k0.l(5, this.softwareVersion_);
            }
            if (!k0.v(this.customIdentifier_)) {
                iL += k0.l(6, this.customIdentifier_);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public String getSoftwareVersion() {
            Object obj = this.softwareVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.softwareVersion_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public com.google.protobuf.j getSoftwareVersionBytes() {
            Object obj = this.softwareVersion_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.softwareVersion_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getManufacturer().hashCode()) * 37) + 2) * 53) + getModel().hashCode()) * 37) + 3) * 53) + getSerialNumber().hashCode()) * 37) + 4) * 53) + getFirmwareVersion().hashCode()) * 37) + 5) * 53) + getSoftwareVersion().hashCode()) * 37) + 6) * 53) + getCustomIdentifier().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_fieldAccessorTable.d(AdditionalAttributes.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (!k0.v(this.manufacturer_)) {
                k0.J(mVar, 1, this.manufacturer_);
            }
            if (!k0.v(this.model_)) {
                k0.J(mVar, 2, this.model_);
            }
            if (!k0.v(this.serialNumber_)) {
                k0.J(mVar, 3, this.serialNumber_);
            }
            if (!k0.v(this.firmwareVersion_)) {
                k0.J(mVar, 4, this.firmwareVersion_);
            }
            if (!k0.v(this.softwareVersion_)) {
                k0.J(mVar, 5, this.softwareVersion_);
            }
            if (!k0.v(this.customIdentifier_)) {
                k0.J(mVar, 6, this.customIdentifier_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new AdditionalAttributes();
        }

        public static final class Builder extends k0.b<Builder> implements AdditionalAttributesOrBuilder {
            private Object customIdentifier_;
            private Object firmwareVersion_;
            private Object manufacturer_;
            private Object model_;
            private Object serialNumber_;
            private Object softwareVersion_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_descriptor;
            }

            public Builder clearCustomIdentifier() {
                this.customIdentifier_ = AdditionalAttributes.getDefaultInstance().getCustomIdentifier();
                z();
                return this;
            }

            public Builder clearFirmwareVersion() {
                this.firmwareVersion_ = AdditionalAttributes.getDefaultInstance().getFirmwareVersion();
                z();
                return this;
            }

            public Builder clearManufacturer() {
                this.manufacturer_ = AdditionalAttributes.getDefaultInstance().getManufacturer();
                z();
                return this;
            }

            public Builder clearModel() {
                this.model_ = AdditionalAttributes.getDefaultInstance().getModel();
                z();
                return this;
            }

            public Builder clearSerialNumber() {
                this.serialNumber_ = AdditionalAttributes.getDefaultInstance().getSerialNumber();
                z();
                return this;
            }

            public Builder clearSoftwareVersion() {
                this.softwareVersion_ = AdditionalAttributes.getDefaultInstance().getSoftwareVersion();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public String getCustomIdentifier() {
                Object obj = this.customIdentifier_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.customIdentifier_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public com.google.protobuf.j getCustomIdentifierBytes() {
                Object obj = this.customIdentifier_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.customIdentifier_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public String getFirmwareVersion() {
                Object obj = this.firmwareVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.firmwareVersion_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public com.google.protobuf.j getFirmwareVersionBytes() {
                Object obj = this.firmwareVersion_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.firmwareVersion_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public String getManufacturer() {
                Object obj = this.manufacturer_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.manufacturer_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public com.google.protobuf.j getManufacturerBytes() {
                Object obj = this.manufacturer_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.manufacturer_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public String getModel() {
                Object obj = this.model_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.model_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public com.google.protobuf.j getModelBytes() {
                Object obj = this.model_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.model_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public String getSerialNumber() {
                Object obj = this.serialNumber_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.serialNumber_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public com.google.protobuf.j getSerialNumberBytes() {
                Object obj = this.serialNumber_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.serialNumber_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public String getSoftwareVersion() {
                Object obj = this.softwareVersion_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.softwareVersion_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public com.google.protobuf.j getSoftwareVersionBytes() {
                Object obj = this.softwareVersion_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.softwareVersion_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_fieldAccessorTable.d(AdditionalAttributes.class, Builder.class);
            }

            public Builder setCustomIdentifier(String str) {
                str.getClass();
                this.customIdentifier_ = str;
                z();
                return this;
            }

            public Builder setCustomIdentifierBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.customIdentifier_ = jVar;
                z();
                return this;
            }

            public Builder setFirmwareVersion(String str) {
                str.getClass();
                this.firmwareVersion_ = str;
                z();
                return this;
            }

            public Builder setFirmwareVersionBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.firmwareVersion_ = jVar;
                z();
                return this;
            }

            public Builder setManufacturer(String str) {
                str.getClass();
                this.manufacturer_ = str;
                z();
                return this;
            }

            public Builder setManufacturerBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.manufacturer_ = jVar;
                z();
                return this;
            }

            public Builder setModel(String str) {
                str.getClass();
                this.model_ = str;
                z();
                return this;
            }

            public Builder setModelBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.model_ = jVar;
                z();
                return this;
            }

            public Builder setSerialNumber(String str) {
                str.getClass();
                this.serialNumber_ = str;
                z();
                return this;
            }

            public Builder setSerialNumberBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.serialNumber_ = jVar;
                z();
                return this;
            }

            public Builder setSoftwareVersion(String str) {
                str.getClass();
                this.softwareVersion_ = str;
                z();
                return this;
            }

            public Builder setSoftwareVersionBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.softwareVersion_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.manufacturer_ = StringUtils.EMPTY;
                this.model_ = StringUtils.EMPTY;
                this.serialNumber_ = StringUtils.EMPTY;
                this.firmwareVersion_ = StringUtils.EMPTY;
                this.softwareVersion_ = StringUtils.EMPTY;
                this.customIdentifier_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6654addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdditionalAttributes m6656build() throws v2 {
                AdditionalAttributes additionalAttributesM6658buildPartial = m6658buildPartial();
                if (additionalAttributesM6658buildPartial.isInitialized()) {
                    return additionalAttributesM6658buildPartial;
                }
                throw com.google.protobuf.a.a.k(additionalAttributesM6658buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdditionalAttributes m6658buildPartial() {
                AdditionalAttributes additionalAttributes = new AdditionalAttributes(this);
                additionalAttributes.manufacturer_ = this.manufacturer_;
                additionalAttributes.model_ = this.model_;
                additionalAttributes.serialNumber_ = this.serialNumber_;
                additionalAttributes.firmwareVersion_ = this.firmwareVersion_;
                additionalAttributes.softwareVersion_ = this.softwareVersion_;
                additionalAttributes.customIdentifier_ = this.customIdentifier_;
                y();
                return additionalAttributes;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6664clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public AdditionalAttributes mo6648getDefaultInstanceForType() {
                return AdditionalAttributes.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6684setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6686setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6688setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6667clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6682mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6662clear() {
                super.clear();
                this.manufacturer_ = StringUtils.EMPTY;
                this.model_ = StringUtils.EMPTY;
                this.serialNumber_ = StringUtils.EMPTY;
                this.firmwareVersion_ = StringUtils.EMPTY;
                this.softwareVersion_ = StringUtils.EMPTY;
                this.customIdentifier_ = StringUtils.EMPTY;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6673clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6677mergeFrom(h1 h1Var) {
                if (h1Var instanceof AdditionalAttributes) {
                    return mergeFrom((AdditionalAttributes) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.manufacturer_ = StringUtils.EMPTY;
                this.model_ = StringUtils.EMPTY;
                this.serialNumber_ = StringUtils.EMPTY;
                this.firmwareVersion_ = StringUtils.EMPTY;
                this.softwareVersion_ = StringUtils.EMPTY;
                this.customIdentifier_ = StringUtils.EMPTY;
            }

            public Builder mergeFrom(AdditionalAttributes additionalAttributes) {
                if (additionalAttributes == AdditionalAttributes.getDefaultInstance()) {
                    return this;
                }
                if (!additionalAttributes.getManufacturer().isEmpty()) {
                    this.manufacturer_ = additionalAttributes.manufacturer_;
                    z();
                }
                if (!additionalAttributes.getModel().isEmpty()) {
                    this.model_ = additionalAttributes.model_;
                    z();
                }
                if (!additionalAttributes.getSerialNumber().isEmpty()) {
                    this.serialNumber_ = additionalAttributes.serialNumber_;
                    z();
                }
                if (!additionalAttributes.getFirmwareVersion().isEmpty()) {
                    this.firmwareVersion_ = additionalAttributes.firmwareVersion_;
                    z();
                }
                if (!additionalAttributes.getSoftwareVersion().isEmpty()) {
                    this.softwareVersion_ = additionalAttributes.softwareVersion_;
                    z();
                }
                if (!additionalAttributes.getCustomIdentifier().isEmpty()) {
                    this.customIdentifier_ = additionalAttributes.customIdentifier_;
                    z();
                }
                m6682mergeUnknownFields(additionalAttributes.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6679mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.manufacturer_ = kVar.K();
                                } else if (iL == 18) {
                                    this.model_ = kVar.K();
                                } else if (iL == 26) {
                                    this.serialNumber_ = kVar.K();
                                } else if (iL == 34) {
                                    this.firmwareVersion_ = kVar.K();
                                } else if (iL == 42) {
                                    this.softwareVersion_ = kVar.K();
                                } else if (iL != 50) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.customIdentifier_ = kVar.K();
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private AdditionalAttributes(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(AdditionalAttributes additionalAttributes) {
            return DEFAULT_INSTANCE.m6652toBuilder().mergeFrom(additionalAttributes);
        }

        public static AdditionalAttributes parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (AdditionalAttributes) PARSER.l(byteBuffer, zVar);
        }

        public static AdditionalAttributes parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static AdditionalAttributes parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (AdditionalAttributes) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public AdditionalAttributes mo6648getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6650newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6652toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private AdditionalAttributes() {
            this.memoizedIsInitialized = (byte) -1;
            this.manufacturer_ = StringUtils.EMPTY;
            this.model_ = StringUtils.EMPTY;
            this.serialNumber_ = StringUtils.EMPTY;
            this.firmwareVersion_ = StringUtils.EMPTY;
            this.softwareVersion_ = StringUtils.EMPTY;
            this.customIdentifier_ = StringUtils.EMPTY;
        }

        public static AdditionalAttributes parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (AdditionalAttributes) PARSER.b(jVar, zVar);
        }

        public static AdditionalAttributes parseFrom(byte[] bArr) throws n0 {
            return (AdditionalAttributes) PARSER.a(bArr);
        }

        public static AdditionalAttributes parseFrom(byte[] bArr, z zVar) throws n0 {
            return (AdditionalAttributes) PARSER.m(bArr, zVar);
        }

        public static AdditionalAttributes parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static AdditionalAttributes parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static AdditionalAttributes parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static AdditionalAttributes parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface AdditionalAttributesOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        String getCustomIdentifier();

        com.google.protobuf.j getCustomIdentifierBytes();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6648getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6648getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        String getFirmwareVersion();

        com.google.protobuf.j getFirmwareVersionBytes();

        /* synthetic */ String getInitializationErrorString();

        String getManufacturer();

        com.google.protobuf.j getManufacturerBytes();

        String getModel();

        com.google.protobuf.j getModelBytes();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        String getSerialNumber();

        com.google.protobuf.j getSerialNumberBytes();

        String getSoftwareVersion();

        com.google.protobuf.j getSoftwareVersionBytes();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class Capability extends k0 implements CapabilityOrBuilder {
        public static final int ADDITIONALFIELDS_FIELD_NUMBER = 7;
        public static final int CAPABILITYRESOURCES_FIELD_NUMBER = 6;
        public static final int INSTANCE_FIELD_NUMBER = 5;
        public static final int INTERFACE_FIELD_NUMBER = 2;
        public static final int PROPERTIES_FIELD_NUMBER = 4;
        public static final int SEMANTICS_FIELD_NUMBER = 8;
        public static final int TYPE_FIELD_NUMBER = 1;
        public static final int VERSION_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private com.google.protobuf.j additionalFields_;
        private CapabilityResources capabilityResources_;
        private volatile Object instance_;
        private volatile Object interface_;
        private byte memoizedIsInitialized;
        private Properties properties_;
        private SemanticsOuterClass.Semantics semantics_;
        private int type_;
        private volatile Object version_;
        private static final Capability DEFAULT_INSTANCE = new Capability();
        private static final y1<Capability> PARSER = new a();

        public enum Type implements m0.c {
            INVALID_ENUM_VALUE(0),
            ALEXA_INTERFACE(1),
            UNRECOGNIZED(-1);

            public static final int ALEXA_INTERFACE_VALUE = 1;
            public static final int INVALID_ENUM_VALUE_VALUE = 0;
            private final int value;
            private static final m0.d<Type> internalValueMap = new a();
            private static final Type[] VALUES = values();

            class a implements m0.d<Type> {
                a() {
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Type findValueByNumber(int i) {
                    return Type.forNumber(i);
                }
            }

            Type(int i) {
                this.value = i;
            }

            public static Type forNumber(int i) {
                if (i == 0) {
                    return INVALID_ENUM_VALUE;
                }
                if (i != 1) {
                    return null;
                }
                return ALEXA_INTERFACE;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return (com.google.protobuf.q.e) Capability.getDescriptor().j().get(0);
            }

            public static m0.d<Type> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                if (this != UNRECOGNIZED) {
                    return (com.google.protobuf.q.f) getDescriptor().j().get(ordinal());
                }
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }

            @Deprecated
            public static Type valueOf(int i) {
                return forNumber(i);
            }

            public static Type valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    if (fVar.f() == -1) {
                        return UNRECOGNIZED;
                    }
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        class a extends com.google.protobuf.c<Capability> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Capability j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Capability.newBuilder();
                try {
                    builderNewBuilder.m6721mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6700buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6700buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6700buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6700buildPartial());
                }
            }
        }

        public static Capability getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6694toBuilder();
        }

        public static Capability parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Capability parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Capability) PARSER.i(byteBuffer);
        }

        public static y1<Capability> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Capability)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Capability capability = (Capability) obj;
            if (this.type_ != capability.type_ || !getInterface().equals(capability.getInterface()) || !getVersion().equals(capability.getVersion()) || hasProperties() != capability.hasProperties()) {
                return false;
            }
            if ((hasProperties() && !getProperties().equals(capability.getProperties())) || !getInstance().equals(capability.getInstance()) || hasCapabilityResources() != capability.hasCapabilityResources()) {
                return false;
            }
            if ((!hasCapabilityResources() || getCapabilityResources().equals(capability.getCapabilityResources())) && getAdditionalFields().equals(capability.getAdditionalFields()) && hasSemantics() == capability.hasSemantics()) {
                return (!hasSemantics() || getSemantics().equals(capability.getSemantics())) && getUnknownFields().equals(capability.getUnknownFields());
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public com.google.protobuf.j getAdditionalFields() {
            return this.additionalFields_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public CapabilityResources getCapabilityResources() {
            CapabilityResources capabilityResources = this.capabilityResources_;
            return capabilityResources == null ? CapabilityResources.getDefaultInstance() : capabilityResources;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public CapabilityResourcesOrBuilder getCapabilityResourcesOrBuilder() {
            return getCapabilityResources();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public String getInstance() {
            Object obj = this.instance_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.instance_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public com.google.protobuf.j getInstanceBytes() {
            Object obj = this.instance_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.instance_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public String getInterface() {
            Object obj = this.interface_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.interface_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public com.google.protobuf.j getInterfaceBytes() {
            Object obj = this.interface_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.interface_ = jVarQ;
            return jVarQ;
        }

        public y1<Capability> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public Properties getProperties() {
            Properties properties = this.properties_;
            return properties == null ? Properties.getDefaultInstance() : properties;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public PropertiesOrBuilder getPropertiesOrBuilder() {
            return getProperties();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public SemanticsOuterClass.Semantics getSemantics() {
            SemanticsOuterClass.Semantics semantics = this.semantics_;
            return semantics == null ? SemanticsOuterClass.Semantics.getDefaultInstance() : semantics;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public SemanticsOuterClass.SemanticsOrBuilder getSemanticsOrBuilder() {
            return getSemantics();
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = this.type_ != Type.INVALID_ENUM_VALUE.getNumber() ? com.google.protobuf.m.l(1, this.type_) : 0;
            if (!k0.v(this.interface_)) {
                iL += k0.l(2, this.interface_);
            }
            if (!k0.v(this.version_)) {
                iL += k0.l(3, this.version_);
            }
            if (this.properties_ != null) {
                iL += com.google.protobuf.m.G(4, getProperties());
            }
            if (!k0.v(this.instance_)) {
                iL += k0.l(5, this.instance_);
            }
            if (this.capabilityResources_ != null) {
                iL += com.google.protobuf.m.G(6, getCapabilityResources());
            }
            if (!this.additionalFields_.isEmpty()) {
                iL += com.google.protobuf.m.h(7, this.additionalFields_);
            }
            if (this.semantics_ != null) {
                iL += com.google.protobuf.m.G(8, getSemantics());
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public Type getType() {
            Type typeValueOf = Type.valueOf(this.type_);
            return typeValueOf == null ? Type.UNRECOGNIZED : typeValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public String getVersion() {
            Object obj = this.version_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.version_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public com.google.protobuf.j getVersionBytes() {
            Object obj = this.version_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.version_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public boolean hasCapabilityResources() {
            return this.capabilityResources_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public boolean hasProperties() {
            return this.properties_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public boolean hasSemantics() {
            return this.semantics_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.type_) * 37) + 2) * 53) + getInterface().hashCode()) * 37) + 3) * 53) + getVersion().hashCode();
            if (hasProperties()) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + getProperties().hashCode();
            }
            int iHashCode2 = (((iHashCode * 37) + 5) * 53) + getInstance().hashCode();
            if (hasCapabilityResources()) {
                iHashCode2 = (((iHashCode2 * 37) + 6) * 53) + getCapabilityResources().hashCode();
            }
            int iHashCode3 = (((iHashCode2 * 37) + 7) * 53) + getAdditionalFields().hashCode();
            if (hasSemantics()) {
                iHashCode3 = (((iHashCode3 * 37) + 8) * 53) + getSemantics().hashCode();
            }
            int iHashCode4 = (iHashCode3 * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode4;
            return iHashCode4;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_fieldAccessorTable.d(Capability.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.type_ != Type.INVALID_ENUM_VALUE.getNumber()) {
                mVar.t0(1, this.type_);
            }
            if (!k0.v(this.interface_)) {
                k0.J(mVar, 2, this.interface_);
            }
            if (!k0.v(this.version_)) {
                k0.J(mVar, 3, this.version_);
            }
            if (this.properties_ != null) {
                mVar.J0(4, getProperties());
            }
            if (!k0.v(this.instance_)) {
                k0.J(mVar, 5, this.instance_);
            }
            if (this.capabilityResources_ != null) {
                mVar.J0(6, getCapabilityResources());
            }
            if (!this.additionalFields_.isEmpty()) {
                mVar.p0(7, this.additionalFields_);
            }
            if (this.semantics_ != null) {
                mVar.J0(8, getSemantics());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Capability();
        }

        public static final class Builder extends k0.b<Builder> implements CapabilityOrBuilder {
            private com.google.protobuf.j additionalFields_;
            private l2<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> capabilityResourcesBuilder_;
            private CapabilityResources capabilityResources_;
            private Object instance_;
            private Object interface_;
            private l2<Properties, Properties.Builder, PropertiesOrBuilder> propertiesBuilder_;
            private Properties properties_;
            private l2<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> semanticsBuilder_;
            private SemanticsOuterClass.Semantics semantics_;
            private int type_;
            private Object version_;

            private l2<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> C() {
                if (this.capabilityResourcesBuilder_ == null) {
                    this.capabilityResourcesBuilder_ = new l2<>(getCapabilityResources(), p(), w());
                    this.capabilityResources_ = null;
                }
                return this.capabilityResourcesBuilder_;
            }

            private l2<Properties, Properties.Builder, PropertiesOrBuilder> E() {
                if (this.propertiesBuilder_ == null) {
                    this.propertiesBuilder_ = new l2<>(getProperties(), p(), w());
                    this.properties_ = null;
                }
                return this.propertiesBuilder_;
            }

            private l2<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> F() {
                if (this.semanticsBuilder_ == null) {
                    this.semanticsBuilder_ = new l2<>(getSemantics(), p(), w());
                    this.semantics_ = null;
                }
                return this.semanticsBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_descriptor;
            }

            public Builder clearAdditionalFields() {
                this.additionalFields_ = Capability.getDefaultInstance().getAdditionalFields();
                z();
                return this;
            }

            public Builder clearCapabilityResources() {
                if (this.capabilityResourcesBuilder_ == null) {
                    this.capabilityResources_ = null;
                    z();
                    return this;
                }
                this.capabilityResources_ = null;
                this.capabilityResourcesBuilder_ = null;
                return this;
            }

            public Builder clearInstance() {
                this.instance_ = Capability.getDefaultInstance().getInstance();
                z();
                return this;
            }

            public Builder clearInterface() {
                this.interface_ = Capability.getDefaultInstance().getInterface();
                z();
                return this;
            }

            public Builder clearProperties() {
                if (this.propertiesBuilder_ == null) {
                    this.properties_ = null;
                    z();
                    return this;
                }
                this.properties_ = null;
                this.propertiesBuilder_ = null;
                return this;
            }

            public Builder clearSemantics() {
                if (this.semanticsBuilder_ == null) {
                    this.semantics_ = null;
                    z();
                    return this;
                }
                this.semantics_ = null;
                this.semanticsBuilder_ = null;
                return this;
            }

            public Builder clearType() {
                this.type_ = 0;
                z();
                return this;
            }

            public Builder clearVersion() {
                this.version_ = Capability.getDefaultInstance().getVersion();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public com.google.protobuf.j getAdditionalFields() {
                return this.additionalFields_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public CapabilityResources getCapabilityResources() {
                l2<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> l2Var = this.capabilityResourcesBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                CapabilityResources capabilityResources = this.capabilityResources_;
                return capabilityResources == null ? CapabilityResources.getDefaultInstance() : capabilityResources;
            }

            public CapabilityResources.Builder getCapabilityResourcesBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public CapabilityResourcesOrBuilder getCapabilityResourcesOrBuilder() {
                l2<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> l2Var = this.capabilityResourcesBuilder_;
                if (l2Var != null) {
                    return (CapabilityResourcesOrBuilder) l2Var.g();
                }
                CapabilityResources capabilityResources = this.capabilityResources_;
                return capabilityResources == null ? CapabilityResources.getDefaultInstance() : capabilityResources;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public String getInstance() {
                Object obj = this.instance_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.instance_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public com.google.protobuf.j getInstanceBytes() {
                Object obj = this.instance_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.instance_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public String getInterface() {
                Object obj = this.interface_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.interface_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public com.google.protobuf.j getInterfaceBytes() {
                Object obj = this.interface_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.interface_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public Properties getProperties() {
                l2<Properties, Properties.Builder, PropertiesOrBuilder> l2Var = this.propertiesBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                Properties properties = this.properties_;
                return properties == null ? Properties.getDefaultInstance() : properties;
            }

            public Properties.Builder getPropertiesBuilder() {
                z();
                return E().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public PropertiesOrBuilder getPropertiesOrBuilder() {
                l2<Properties, Properties.Builder, PropertiesOrBuilder> l2Var = this.propertiesBuilder_;
                if (l2Var != null) {
                    return (PropertiesOrBuilder) l2Var.g();
                }
                Properties properties = this.properties_;
                return properties == null ? Properties.getDefaultInstance() : properties;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public SemanticsOuterClass.Semantics getSemantics() {
                l2<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> l2Var = this.semanticsBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                SemanticsOuterClass.Semantics semantics = this.semantics_;
                return semantics == null ? SemanticsOuterClass.Semantics.getDefaultInstance() : semantics;
            }

            public SemanticsOuterClass.Semantics.Builder getSemanticsBuilder() {
                z();
                return F().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public SemanticsOuterClass.SemanticsOrBuilder getSemanticsOrBuilder() {
                l2<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> l2Var = this.semanticsBuilder_;
                if (l2Var != null) {
                    return (SemanticsOuterClass.SemanticsOrBuilder) l2Var.g();
                }
                SemanticsOuterClass.Semantics semantics = this.semantics_;
                return semantics == null ? SemanticsOuterClass.Semantics.getDefaultInstance() : semantics;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public Type getType() {
                Type typeValueOf = Type.valueOf(this.type_);
                return typeValueOf == null ? Type.UNRECOGNIZED : typeValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public int getTypeValue() {
                return this.type_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public String getVersion() {
                Object obj = this.version_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.version_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public com.google.protobuf.j getVersionBytes() {
                Object obj = this.version_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.version_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public boolean hasCapabilityResources() {
                return (this.capabilityResourcesBuilder_ == null && this.capabilityResources_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public boolean hasProperties() {
                return (this.propertiesBuilder_ == null && this.properties_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public boolean hasSemantics() {
                return (this.semanticsBuilder_ == null && this.semantics_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeCapabilityResources(CapabilityResources capabilityResources) {
                l2<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> l2Var = this.capabilityResourcesBuilder_;
                if (l2Var != null) {
                    l2Var.h(capabilityResources);
                    return this;
                }
                CapabilityResources capabilityResources2 = this.capabilityResources_;
                if (capabilityResources2 != null) {
                    this.capabilityResources_ = CapabilityResources.newBuilder(capabilityResources2).mergeFrom(capabilityResources).m6742buildPartial();
                } else {
                    this.capabilityResources_ = capabilityResources;
                }
                z();
                return this;
            }

            public Builder mergeProperties(Properties properties) {
                l2<Properties, Properties.Builder, PropertiesOrBuilder> l2Var = this.propertiesBuilder_;
                if (l2Var != null) {
                    l2Var.h(properties);
                    return this;
                }
                Properties properties2 = this.properties_;
                if (properties2 != null) {
                    this.properties_ = Properties.newBuilder(properties2).mergeFrom(properties).m6994buildPartial();
                } else {
                    this.properties_ = properties;
                }
                z();
                return this;
            }

            public Builder mergeSemantics(SemanticsOuterClass.Semantics semantics) {
                l2<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> l2Var = this.semanticsBuilder_;
                if (l2Var != null) {
                    l2Var.h(semantics);
                    return this;
                }
                SemanticsOuterClass.Semantics semantics2 = this.semantics_;
                if (semantics2 != null) {
                    this.semantics_ = SemanticsOuterClass.Semantics.newBuilder(semantics2).mergeFrom(semantics).m9258buildPartial();
                } else {
                    this.semantics_ = semantics;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_fieldAccessorTable.d(Capability.class, Builder.class);
            }

            public Builder setAdditionalFields(com.google.protobuf.j jVar) {
                jVar.getClass();
                this.additionalFields_ = jVar;
                z();
                return this;
            }

            public Builder setCapabilityResources(CapabilityResources capabilityResources) {
                l2<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> l2Var = this.capabilityResourcesBuilder_;
                if (l2Var != null) {
                    l2Var.j(capabilityResources);
                    return this;
                }
                capabilityResources.getClass();
                this.capabilityResources_ = capabilityResources;
                z();
                return this;
            }

            public Builder setInstance(String str) {
                str.getClass();
                this.instance_ = str;
                z();
                return this;
            }

            public Builder setInstanceBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.instance_ = jVar;
                z();
                return this;
            }

            public Builder setInterface(String str) {
                str.getClass();
                this.interface_ = str;
                z();
                return this;
            }

            public Builder setInterfaceBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.interface_ = jVar;
                z();
                return this;
            }

            public Builder setProperties(Properties properties) {
                l2<Properties, Properties.Builder, PropertiesOrBuilder> l2Var = this.propertiesBuilder_;
                if (l2Var != null) {
                    l2Var.j(properties);
                    return this;
                }
                properties.getClass();
                this.properties_ = properties;
                z();
                return this;
            }

            public Builder setSemantics(SemanticsOuterClass.Semantics semantics) {
                l2<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> l2Var = this.semanticsBuilder_;
                if (l2Var != null) {
                    l2Var.j(semantics);
                    return this;
                }
                semantics.getClass();
                this.semantics_ = semantics;
                z();
                return this;
            }

            public Builder setType(Type type) {
                type.getClass();
                this.type_ = type.getNumber();
                z();
                return this;
            }

            public Builder setTypeValue(int i) {
                this.type_ = i;
                z();
                return this;
            }

            public Builder setVersion(String str) {
                str.getClass();
                this.version_ = str;
                z();
                return this;
            }

            public Builder setVersionBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.version_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.type_ = 0;
                this.interface_ = StringUtils.EMPTY;
                this.version_ = StringUtils.EMPTY;
                this.instance_ = StringUtils.EMPTY;
                this.additionalFields_ = com.google.protobuf.j.b;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6696addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Capability m6698build() throws v2 {
                Capability capabilityM6700buildPartial = m6700buildPartial();
                if (capabilityM6700buildPartial.isInitialized()) {
                    return capabilityM6700buildPartial;
                }
                throw com.google.protobuf.a.a.k(capabilityM6700buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Capability m6700buildPartial() {
                Capability capability = new Capability(this);
                capability.type_ = this.type_;
                capability.interface_ = this.interface_;
                capability.version_ = this.version_;
                l2<Properties, Properties.Builder, PropertiesOrBuilder> l2Var = this.propertiesBuilder_;
                if (l2Var == null) {
                    capability.properties_ = this.properties_;
                } else {
                    capability.properties_ = l2Var.b();
                }
                capability.instance_ = this.instance_;
                l2<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> l2Var2 = this.capabilityResourcesBuilder_;
                if (l2Var2 == null) {
                    capability.capabilityResources_ = this.capabilityResources_;
                } else {
                    capability.capabilityResources_ = l2Var2.b();
                }
                capability.additionalFields_ = this.additionalFields_;
                l2<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> l2Var3 = this.semanticsBuilder_;
                if (l2Var3 == null) {
                    capability.semantics_ = this.semantics_;
                } else {
                    capability.semantics_ = l2Var3.b();
                }
                y();
                return capability;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6706clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Capability mo6690getDefaultInstanceForType() {
                return Capability.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6726setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6728setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6730setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6709clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6724mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6704clear() {
                super.clear();
                this.type_ = 0;
                this.interface_ = StringUtils.EMPTY;
                this.version_ = StringUtils.EMPTY;
                if (this.propertiesBuilder_ == null) {
                    this.properties_ = null;
                } else {
                    this.properties_ = null;
                    this.propertiesBuilder_ = null;
                }
                this.instance_ = StringUtils.EMPTY;
                if (this.capabilityResourcesBuilder_ == null) {
                    this.capabilityResources_ = null;
                } else {
                    this.capabilityResources_ = null;
                    this.capabilityResourcesBuilder_ = null;
                }
                this.additionalFields_ = com.google.protobuf.j.b;
                if (this.semanticsBuilder_ == null) {
                    this.semantics_ = null;
                    return this;
                }
                this.semantics_ = null;
                this.semanticsBuilder_ = null;
                return this;
            }

            public Builder setCapabilityResources(CapabilityResources.Builder builder) {
                l2<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> l2Var = this.capabilityResourcesBuilder_;
                if (l2Var == null) {
                    this.capabilityResources_ = builder.m6740build();
                    z();
                    return this;
                }
                l2Var.j(builder.m6740build());
                return this;
            }

            public Builder setProperties(Properties.Builder builder) {
                l2<Properties, Properties.Builder, PropertiesOrBuilder> l2Var = this.propertiesBuilder_;
                if (l2Var == null) {
                    this.properties_ = builder.m6992build();
                    z();
                    return this;
                }
                l2Var.j(builder.m6992build());
                return this;
            }

            public Builder setSemantics(SemanticsOuterClass.Semantics.Builder builder) {
                l2<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> l2Var = this.semanticsBuilder_;
                if (l2Var == null) {
                    this.semantics_ = builder.m9256build();
                    z();
                    return this;
                }
                l2Var.j(builder.m9256build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6715clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6719mergeFrom(h1 h1Var) {
                if (h1Var instanceof Capability) {
                    return mergeFrom((Capability) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.type_ = 0;
                this.interface_ = StringUtils.EMPTY;
                this.version_ = StringUtils.EMPTY;
                this.instance_ = StringUtils.EMPTY;
                this.additionalFields_ = com.google.protobuf.j.b;
            }

            public Builder mergeFrom(Capability capability) {
                if (capability == Capability.getDefaultInstance()) {
                    return this;
                }
                if (capability.type_ != 0) {
                    setTypeValue(capability.getTypeValue());
                }
                if (!capability.getInterface().isEmpty()) {
                    this.interface_ = capability.interface_;
                    z();
                }
                if (!capability.getVersion().isEmpty()) {
                    this.version_ = capability.version_;
                    z();
                }
                if (capability.hasProperties()) {
                    mergeProperties(capability.getProperties());
                }
                if (!capability.getInstance().isEmpty()) {
                    this.instance_ = capability.instance_;
                    z();
                }
                if (capability.hasCapabilityResources()) {
                    mergeCapabilityResources(capability.getCapabilityResources());
                }
                if (capability.getAdditionalFields() != com.google.protobuf.j.b) {
                    setAdditionalFields(capability.getAdditionalFields());
                }
                if (capability.hasSemantics()) {
                    mergeSemantics(capability.getSemantics());
                }
                m6724mergeUnknownFields(capability.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6721mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.type_ = kVar.u();
                                } else if (iL == 18) {
                                    this.interface_ = kVar.K();
                                } else if (iL == 26) {
                                    this.version_ = kVar.K();
                                } else if (iL == 34) {
                                    kVar.C(E().e(), zVar);
                                } else if (iL == 42) {
                                    this.instance_ = kVar.K();
                                } else if (iL == 50) {
                                    kVar.C(C().e(), zVar);
                                } else if (iL == 58) {
                                    this.additionalFields_ = kVar.s();
                                } else if (iL != 66) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    kVar.C(F().e(), zVar);
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private Capability(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Capability capability) {
            return DEFAULT_INSTANCE.m6694toBuilder().mergeFrom(capability);
        }

        public static Capability parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Capability) PARSER.l(byteBuffer, zVar);
        }

        public static Capability parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Capability parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Capability) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Capability mo6690getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6692newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6694toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Capability() {
            this.memoizedIsInitialized = (byte) -1;
            this.type_ = 0;
            this.interface_ = StringUtils.EMPTY;
            this.version_ = StringUtils.EMPTY;
            this.instance_ = StringUtils.EMPTY;
            this.additionalFields_ = com.google.protobuf.j.b;
        }

        public static Capability parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Capability) PARSER.b(jVar, zVar);
        }

        public static Capability parseFrom(byte[] bArr) throws n0 {
            return (Capability) PARSER.a(bArr);
        }

        public static Capability parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Capability) PARSER.m(bArr, zVar);
        }

        public static Capability parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Capability parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Capability parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Capability parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface CapabilityOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        com.google.protobuf.j getAdditionalFields();

        /* synthetic */ Map getAllFields();

        CapabilityResources getCapabilityResources();

        CapabilityResourcesOrBuilder getCapabilityResourcesOrBuilder();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6690getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6690getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        String getInstance();

        com.google.protobuf.j getInstanceBytes();

        String getInterface();

        com.google.protobuf.j getInterfaceBytes();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        Properties getProperties();

        PropertiesOrBuilder getPropertiesOrBuilder();

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        SemanticsOuterClass.Semantics getSemantics();

        SemanticsOuterClass.SemanticsOrBuilder getSemanticsOrBuilder();

        Capability.Type getType();

        int getTypeValue();

        /* synthetic */ x2 getUnknownFields();

        String getVersion();

        com.google.protobuf.j getVersionBytes();

        boolean hasCapabilityResources();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        boolean hasProperties();

        boolean hasSemantics();

        /* synthetic */ boolean isInitialized();
    }

    public static final class CapabilityResources extends k0 implements CapabilityResourcesOrBuilder {
        public static final int FRIENDLYNAMES_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private List<Resources.Label> friendlyNames_;
        private byte memoizedIsInitialized;
        private static final CapabilityResources DEFAULT_INSTANCE = new CapabilityResources();
        private static final y1<CapabilityResources> PARSER = new a();

        class a extends com.google.protobuf.c<CapabilityResources> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public CapabilityResources j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = CapabilityResources.newBuilder();
                try {
                    builderNewBuilder.m6763mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6742buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6742buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6742buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6742buildPartial());
                }
            }
        }

        public static CapabilityResources getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6736toBuilder();
        }

        public static CapabilityResources parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static CapabilityResources parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (CapabilityResources) PARSER.i(byteBuffer);
        }

        public static y1<CapabilityResources> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CapabilityResources)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            CapabilityResources capabilityResources = (CapabilityResources) obj;
            return getFriendlyNamesList().equals(capabilityResources.getFriendlyNamesList()) && getUnknownFields().equals(capabilityResources.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
        public Resources.Label getFriendlyNames(int i) {
            return this.friendlyNames_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
        public int getFriendlyNamesCount() {
            return this.friendlyNames_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
        public List<Resources.Label> getFriendlyNamesList() {
            return this.friendlyNames_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
        public Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i) {
            return this.friendlyNames_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
        public List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList() {
            return this.friendlyNames_;
        }

        public y1<CapabilityResources> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = 0;
            for (int i2 = 0; i2 < this.friendlyNames_.size(); i2++) {
                iG += com.google.protobuf.m.G(1, this.friendlyNames_.get(i2));
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getFriendlyNamesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getFriendlyNamesList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_fieldAccessorTable.d(CapabilityResources.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            for (int i = 0; i < this.friendlyNames_.size(); i++) {
                mVar.J0(1, this.friendlyNames_.get(i));
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new CapabilityResources();
        }

        public static final class Builder extends k0.b<Builder> implements CapabilityResourcesOrBuilder {
            private int bitField0_;
            private g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> friendlyNamesBuilder_;
            private List<Resources.Label> friendlyNames_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.friendlyNames_ = new ArrayList(this.friendlyNames_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> E() {
                if (this.friendlyNamesBuilder_ == null) {
                    this.friendlyNamesBuilder_ = new g2<>(this.friendlyNames_, (this.bitField0_ & 1) != 0, p(), w());
                    this.friendlyNames_ = null;
                }
                return this.friendlyNamesBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_descriptor;
            }

            public Builder addAllFriendlyNames(Iterable<? extends Resources.Label> iterable) {
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.friendlyNames_);
                z();
                return this;
            }

            public Builder addFriendlyNames(Resources.Label label) {
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                if (g2Var != null) {
                    g2Var.f(label);
                    return this;
                }
                label.getClass();
                C();
                this.friendlyNames_.add(label);
                z();
                return this;
            }

            public Resources.Label.Builder addFriendlyNamesBuilder() {
                return E().d(Resources.Label.getDefaultInstance());
            }

            public Builder clearFriendlyNames() {
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.friendlyNames_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
            public Resources.Label getFriendlyNames(int i) {
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                return g2Var == null ? this.friendlyNames_.get(i) : g2Var.o(i);
            }

            public Resources.Label.Builder getFriendlyNamesBuilder(int i) {
                return E().l(i);
            }

            public List<Resources.Label.Builder> getFriendlyNamesBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
            public int getFriendlyNamesCount() {
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                return g2Var == null ? this.friendlyNames_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
            public List<Resources.Label> getFriendlyNamesList() {
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.friendlyNames_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
            public Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i) {
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                return g2Var == null ? this.friendlyNames_.get(i) : (Resources.LabelOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
            public List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList() {
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.friendlyNames_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_fieldAccessorTable.d(CapabilityResources.class, Builder.class);
            }

            public Builder removeFriendlyNames(int i) {
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.friendlyNames_.remove(i);
                z();
                return this;
            }

            public Builder setFriendlyNames(int i, Resources.Label label) {
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, label);
                    return this;
                }
                label.getClass();
                C();
                this.friendlyNames_.set(i, label);
                z();
                return this;
            }

            private Builder() {
                this.friendlyNames_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6738addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CapabilityResources m6740build() throws v2 {
                CapabilityResources capabilityResourcesM6742buildPartial = m6742buildPartial();
                if (capabilityResourcesM6742buildPartial.isInitialized()) {
                    return capabilityResourcesM6742buildPartial;
                }
                throw com.google.protobuf.a.a.k(capabilityResourcesM6742buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CapabilityResources m6742buildPartial() {
                CapabilityResources capabilityResources = new CapabilityResources(this);
                int i = this.bitField0_;
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                if (g2Var == null) {
                    if ((i & 1) != 0) {
                        this.friendlyNames_ = Collections.unmodifiableList(this.friendlyNames_);
                        this.bitField0_ &= -2;
                    }
                    capabilityResources.friendlyNames_ = this.friendlyNames_;
                } else {
                    capabilityResources.friendlyNames_ = g2Var.g();
                }
                y();
                return capabilityResources;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6748clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CapabilityResources mo6732getDefaultInstanceForType() {
                return CapabilityResources.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6768setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6770setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6772setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public Resources.Label.Builder addFriendlyNamesBuilder(int i) {
                return E().c(i, Resources.Label.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6751clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6766mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.friendlyNames_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6746clear() {
                super.clear();
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                if (g2Var == null) {
                    this.friendlyNames_ = Collections.EMPTY_LIST;
                } else {
                    this.friendlyNames_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                return this;
            }

            public Builder addFriendlyNames(int i, Resources.Label label) {
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                if (g2Var == null) {
                    label.getClass();
                    C();
                    this.friendlyNames_.add(i, label);
                    z();
                    return this;
                }
                g2Var.e(i, label);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6757clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6761mergeFrom(h1 h1Var) {
                if (h1Var instanceof CapabilityResources) {
                    return mergeFrom((CapabilityResources) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setFriendlyNames(int i, Resources.Label.Builder builder) {
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                if (g2Var == null) {
                    C();
                    this.friendlyNames_.set(i, builder.m8954build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m8954build());
                return this;
            }

            public Builder mergeFrom(CapabilityResources capabilityResources) {
                if (capabilityResources == CapabilityResources.getDefaultInstance()) {
                    return this;
                }
                if (this.friendlyNamesBuilder_ == null) {
                    if (!capabilityResources.friendlyNames_.isEmpty()) {
                        if (this.friendlyNames_.isEmpty()) {
                            this.friendlyNames_ = capabilityResources.friendlyNames_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.friendlyNames_.addAll(capabilityResources.friendlyNames_);
                        }
                        z();
                    }
                } else if (!capabilityResources.friendlyNames_.isEmpty()) {
                    if (this.friendlyNamesBuilder_.u()) {
                        this.friendlyNamesBuilder_.i();
                        this.friendlyNamesBuilder_ = null;
                        this.friendlyNames_ = capabilityResources.friendlyNames_;
                        this.bitField0_ &= -2;
                        this.friendlyNamesBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.friendlyNamesBuilder_.b(capabilityResources.friendlyNames_);
                    }
                }
                m6766mergeUnknownFields(capabilityResources.getUnknownFields());
                z();
                return this;
            }

            public Builder addFriendlyNames(Resources.Label.Builder builder) {
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                if (g2Var == null) {
                    C();
                    this.friendlyNames_.add(builder.m8954build());
                    z();
                    return this;
                }
                g2Var.f(builder.m8954build());
                return this;
            }

            public Builder addFriendlyNames(int i, Resources.Label.Builder builder) {
                g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                if (g2Var == null) {
                    C();
                    this.friendlyNames_.add(i, builder.m8954build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m8954build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6763mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL != 10) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    Resources.Label labelB = kVar.B(Resources.Label.parser(), zVar);
                                    g2<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> g2Var = this.friendlyNamesBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.friendlyNames_.add(labelB);
                                    } else {
                                        g2Var.f(labelB);
                                    }
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private CapabilityResources(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(CapabilityResources capabilityResources) {
            return DEFAULT_INSTANCE.m6736toBuilder().mergeFrom(capabilityResources);
        }

        public static CapabilityResources parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (CapabilityResources) PARSER.l(byteBuffer, zVar);
        }

        public static CapabilityResources parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static CapabilityResources parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (CapabilityResources) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public CapabilityResources mo6732getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6734newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6736toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private CapabilityResources() {
            this.memoizedIsInitialized = (byte) -1;
            this.friendlyNames_ = Collections.EMPTY_LIST;
        }

        public static CapabilityResources parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (CapabilityResources) PARSER.b(jVar, zVar);
        }

        public static CapabilityResources parseFrom(byte[] bArr) throws n0 {
            return (CapabilityResources) PARSER.a(bArr);
        }

        public static CapabilityResources parseFrom(byte[] bArr, z zVar) throws n0 {
            return (CapabilityResources) PARSER.m(bArr, zVar);
        }

        public static CapabilityResources parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static CapabilityResources parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static CapabilityResources parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static CapabilityResources parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface CapabilityResourcesOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6732getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6732getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        Resources.Label getFriendlyNames(int i);

        int getFriendlyNamesCount();

        List<Resources.Label> getFriendlyNamesList();

        Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i);

        List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class Connection extends k0 implements ConnectionOrBuilder {
        public static final int HOMEID_FIELD_NUMBER = 3;
        public static final int MACADDRESS_FIELD_NUMBER = 2;
        public static final int NODEID_FIELD_NUMBER = 4;
        public static final int TYPE_FIELD_NUMBER = 1;
        public static final int VALUE_FIELD_NUMBER = 5;
        private static final long serialVersionUID = 0;
        private volatile Object homeId_;
        private volatile Object macAddress_;
        private byte memoizedIsInitialized;
        private volatile Object nodeId_;
        private int type_;
        private volatile Object value_;
        private static final Connection DEFAULT_INSTANCE = new Connection();
        private static final y1<Connection> PARSER = new a();

        public enum Type implements m0.c {
            INVALID_ENUM_VALUE(0),
            TCP_IP(1),
            ZIGBEE(2),
            ZWAVE(3),
            UNKNOWN(4),
            BLUETOOTH(5),
            USB(6),
            UNRECOGNIZED(-1);

            public static final int BLUETOOTH_VALUE = 5;
            public static final int INVALID_ENUM_VALUE_VALUE = 0;
            public static final int TCP_IP_VALUE = 1;
            public static final int UNKNOWN_VALUE = 4;
            public static final int USB_VALUE = 6;
            public static final int ZIGBEE_VALUE = 2;
            public static final int ZWAVE_VALUE = 3;
            private final int value;
            private static final m0.d<Type> internalValueMap = new a();
            private static final Type[] VALUES = values();

            class a implements m0.d<Type> {
                a() {
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Type findValueByNumber(int i) {
                    return Type.forNumber(i);
                }
            }

            Type(int i) {
                this.value = i;
            }

            public static Type forNumber(int i) {
                switch (i) {
                    case 0:
                        return INVALID_ENUM_VALUE;
                    case 1:
                        return TCP_IP;
                    case 2:
                        return ZIGBEE;
                    case 3:
                        return ZWAVE;
                    case 4:
                        return UNKNOWN;
                    case 5:
                        return BLUETOOTH;
                    case 6:
                        return USB;
                    default:
                        return null;
                }
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return (com.google.protobuf.q.e) Connection.getDescriptor().j().get(0);
            }

            public static m0.d<Type> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                if (this != UNRECOGNIZED) {
                    return (com.google.protobuf.q.f) getDescriptor().j().get(ordinal());
                }
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }

            @Deprecated
            public static Type valueOf(int i) {
                return forNumber(i);
            }

            public static Type valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    if (fVar.f() == -1) {
                        return UNRECOGNIZED;
                    }
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        class a extends com.google.protobuf.c<Connection> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Connection j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Connection.newBuilder();
                try {
                    builderNewBuilder.m6805mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6784buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6784buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6784buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6784buildPartial());
                }
            }
        }

        public static Connection getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6778toBuilder();
        }

        public static Connection parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Connection parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Connection) PARSER.i(byteBuffer);
        }

        public static y1<Connection> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Connection)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Connection connection = (Connection) obj;
            return this.type_ == connection.type_ && getMacAddress().equals(connection.getMacAddress()) && getHomeId().equals(connection.getHomeId()) && getNodeId().equals(connection.getNodeId()) && getValue().equals(connection.getValue()) && getUnknownFields().equals(connection.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public String getHomeId() {
            Object obj = this.homeId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.homeId_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public com.google.protobuf.j getHomeIdBytes() {
            Object obj = this.homeId_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.homeId_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public String getMacAddress() {
            Object obj = this.macAddress_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.macAddress_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public com.google.protobuf.j getMacAddressBytes() {
            Object obj = this.macAddress_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.macAddress_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public String getNodeId() {
            Object obj = this.nodeId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.nodeId_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public com.google.protobuf.j getNodeIdBytes() {
            Object obj = this.nodeId_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.nodeId_ = jVarQ;
            return jVarQ;
        }

        public y1<Connection> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = this.type_ != Type.INVALID_ENUM_VALUE.getNumber() ? com.google.protobuf.m.l(1, this.type_) : 0;
            if (!k0.v(this.macAddress_)) {
                iL += k0.l(2, this.macAddress_);
            }
            if (!k0.v(this.homeId_)) {
                iL += k0.l(3, this.homeId_);
            }
            if (!k0.v(this.nodeId_)) {
                iL += k0.l(4, this.nodeId_);
            }
            if (!k0.v(this.value_)) {
                iL += k0.l(5, this.value_);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public Type getType() {
            Type typeValueOf = Type.valueOf(this.type_);
            return typeValueOf == null ? Type.UNRECOGNIZED : typeValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public String getValue() {
            Object obj = this.value_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.value_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public com.google.protobuf.j getValueBytes() {
            Object obj = this.value_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.value_ = jVarQ;
            return jVarQ;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.type_) * 37) + 2) * 53) + getMacAddress().hashCode()) * 37) + 3) * 53) + getHomeId().hashCode()) * 37) + 4) * 53) + getNodeId().hashCode()) * 37) + 5) * 53) + getValue().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_fieldAccessorTable.d(Connection.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.type_ != Type.INVALID_ENUM_VALUE.getNumber()) {
                mVar.t0(1, this.type_);
            }
            if (!k0.v(this.macAddress_)) {
                k0.J(mVar, 2, this.macAddress_);
            }
            if (!k0.v(this.homeId_)) {
                k0.J(mVar, 3, this.homeId_);
            }
            if (!k0.v(this.nodeId_)) {
                k0.J(mVar, 4, this.nodeId_);
            }
            if (!k0.v(this.value_)) {
                k0.J(mVar, 5, this.value_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Connection();
        }

        public static final class Builder extends k0.b<Builder> implements ConnectionOrBuilder {
            private Object homeId_;
            private Object macAddress_;
            private Object nodeId_;
            private int type_;
            private Object value_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_descriptor;
            }

            public Builder clearHomeId() {
                this.homeId_ = Connection.getDefaultInstance().getHomeId();
                z();
                return this;
            }

            public Builder clearMacAddress() {
                this.macAddress_ = Connection.getDefaultInstance().getMacAddress();
                z();
                return this;
            }

            public Builder clearNodeId() {
                this.nodeId_ = Connection.getDefaultInstance().getNodeId();
                z();
                return this;
            }

            public Builder clearType() {
                this.type_ = 0;
                z();
                return this;
            }

            public Builder clearValue() {
                this.value_ = Connection.getDefaultInstance().getValue();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public String getHomeId() {
                Object obj = this.homeId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.homeId_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public com.google.protobuf.j getHomeIdBytes() {
                Object obj = this.homeId_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.homeId_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public String getMacAddress() {
                Object obj = this.macAddress_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.macAddress_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public com.google.protobuf.j getMacAddressBytes() {
                Object obj = this.macAddress_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.macAddress_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public String getNodeId() {
                Object obj = this.nodeId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.nodeId_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public com.google.protobuf.j getNodeIdBytes() {
                Object obj = this.nodeId_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.nodeId_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public Type getType() {
                Type typeValueOf = Type.valueOf(this.type_);
                return typeValueOf == null ? Type.UNRECOGNIZED : typeValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public int getTypeValue() {
                return this.type_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public String getValue() {
                Object obj = this.value_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.value_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public com.google.protobuf.j getValueBytes() {
                Object obj = this.value_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.value_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_fieldAccessorTable.d(Connection.class, Builder.class);
            }

            public Builder setHomeId(String str) {
                str.getClass();
                this.homeId_ = str;
                z();
                return this;
            }

            public Builder setHomeIdBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.homeId_ = jVar;
                z();
                return this;
            }

            public Builder setMacAddress(String str) {
                str.getClass();
                this.macAddress_ = str;
                z();
                return this;
            }

            public Builder setMacAddressBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.macAddress_ = jVar;
                z();
                return this;
            }

            public Builder setNodeId(String str) {
                str.getClass();
                this.nodeId_ = str;
                z();
                return this;
            }

            public Builder setNodeIdBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.nodeId_ = jVar;
                z();
                return this;
            }

            public Builder setType(Type type) {
                type.getClass();
                this.type_ = type.getNumber();
                z();
                return this;
            }

            public Builder setTypeValue(int i) {
                this.type_ = i;
                z();
                return this;
            }

            public Builder setValue(String str) {
                str.getClass();
                this.value_ = str;
                z();
                return this;
            }

            public Builder setValueBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.value_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.type_ = 0;
                this.macAddress_ = StringUtils.EMPTY;
                this.homeId_ = StringUtils.EMPTY;
                this.nodeId_ = StringUtils.EMPTY;
                this.value_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6780addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Connection m6782build() throws v2 {
                Connection connectionM6784buildPartial = m6784buildPartial();
                if (connectionM6784buildPartial.isInitialized()) {
                    return connectionM6784buildPartial;
                }
                throw com.google.protobuf.a.a.k(connectionM6784buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Connection m6784buildPartial() {
                Connection connection = new Connection(this);
                connection.type_ = this.type_;
                connection.macAddress_ = this.macAddress_;
                connection.homeId_ = this.homeId_;
                connection.nodeId_ = this.nodeId_;
                connection.value_ = this.value_;
                y();
                return connection;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6790clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Connection mo6774getDefaultInstanceForType() {
                return Connection.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6810setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6812setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6814setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6793clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6808mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6788clear() {
                super.clear();
                this.type_ = 0;
                this.macAddress_ = StringUtils.EMPTY;
                this.homeId_ = StringUtils.EMPTY;
                this.nodeId_ = StringUtils.EMPTY;
                this.value_ = StringUtils.EMPTY;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6799clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6803mergeFrom(h1 h1Var) {
                if (h1Var instanceof Connection) {
                    return mergeFrom((Connection) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.type_ = 0;
                this.macAddress_ = StringUtils.EMPTY;
                this.homeId_ = StringUtils.EMPTY;
                this.nodeId_ = StringUtils.EMPTY;
                this.value_ = StringUtils.EMPTY;
            }

            public Builder mergeFrom(Connection connection) {
                if (connection == Connection.getDefaultInstance()) {
                    return this;
                }
                if (connection.type_ != 0) {
                    setTypeValue(connection.getTypeValue());
                }
                if (!connection.getMacAddress().isEmpty()) {
                    this.macAddress_ = connection.macAddress_;
                    z();
                }
                if (!connection.getHomeId().isEmpty()) {
                    this.homeId_ = connection.homeId_;
                    z();
                }
                if (!connection.getNodeId().isEmpty()) {
                    this.nodeId_ = connection.nodeId_;
                    z();
                }
                if (!connection.getValue().isEmpty()) {
                    this.value_ = connection.value_;
                    z();
                }
                m6808mergeUnknownFields(connection.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6805mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.type_ = kVar.u();
                                } else if (iL == 18) {
                                    this.macAddress_ = kVar.K();
                                } else if (iL == 26) {
                                    this.homeId_ = kVar.K();
                                } else if (iL == 34) {
                                    this.nodeId_ = kVar.K();
                                } else if (iL != 42) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.value_ = kVar.K();
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private Connection(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Connection connection) {
            return DEFAULT_INSTANCE.m6778toBuilder().mergeFrom(connection);
        }

        public static Connection parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Connection) PARSER.l(byteBuffer, zVar);
        }

        public static Connection parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Connection parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Connection) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Connection mo6774getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6776newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6778toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Connection() {
            this.memoizedIsInitialized = (byte) -1;
            this.type_ = 0;
            this.macAddress_ = StringUtils.EMPTY;
            this.homeId_ = StringUtils.EMPTY;
            this.nodeId_ = StringUtils.EMPTY;
            this.value_ = StringUtils.EMPTY;
        }

        public static Connection parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Connection) PARSER.b(jVar, zVar);
        }

        public static Connection parseFrom(byte[] bArr) throws n0 {
            return (Connection) PARSER.a(bArr);
        }

        public static Connection parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Connection) PARSER.m(bArr, zVar);
        }

        public static Connection parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Connection parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Connection parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Connection parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ConnectionOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6774getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6774getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        String getHomeId();

        com.google.protobuf.j getHomeIdBytes();

        /* synthetic */ String getInitializationErrorString();

        String getMacAddress();

        com.google.protobuf.j getMacAddressBytes();

        String getNodeId();

        com.google.protobuf.j getNodeIdBytes();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        Connection.Type getType();

        int getTypeValue();

        /* synthetic */ x2 getUnknownFields();

        String getValue();

        com.google.protobuf.j getValueBytes();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class DeleteReport extends k0 implements DeleteReportOrBuilder {
        public static final int ENDPOINTS_FIELD_NUMBER = 1;
        public static final int SCOPE_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private List<Endpoint> endpoints_;
        private byte memoizedIsInitialized;
        private ScopeOuterClass.Scope scope_;
        private static final DeleteReport DEFAULT_INSTANCE = new DeleteReport();
        private static final y1<DeleteReport> PARSER = new a();

        class a extends com.google.protobuf.c<DeleteReport> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public DeleteReport j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = DeleteReport.newBuilder();
                try {
                    builderNewBuilder.m6847mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6826buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6826buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6826buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6826buildPartial());
                }
            }
        }

        public static DeleteReport getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6820toBuilder();
        }

        public static DeleteReport parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static DeleteReport parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (DeleteReport) PARSER.i(byteBuffer);
        }

        public static y1<DeleteReport> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeleteReport)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            DeleteReport deleteReport = (DeleteReport) obj;
            if (getEndpointsList().equals(deleteReport.getEndpointsList()) && hasScope() == deleteReport.hasScope()) {
                return (!hasScope() || getScope().equals(deleteReport.getScope())) && getUnknownFields().equals(deleteReport.getUnknownFields());
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public Endpoint getEndpoints(int i) {
            return this.endpoints_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public int getEndpointsCount() {
            return this.endpoints_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public List<Endpoint> getEndpointsList() {
            return this.endpoints_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public EndpointOrBuilder getEndpointsOrBuilder(int i) {
            return this.endpoints_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public List<? extends EndpointOrBuilder> getEndpointsOrBuilderList() {
            return this.endpoints_;
        }

        public y1<DeleteReport> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public ScopeOuterClass.Scope getScope() {
            ScopeOuterClass.Scope scope = this.scope_;
            return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
            return getScope();
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = 0;
            for (int i2 = 0; i2 < this.endpoints_.size(); i2++) {
                iG += com.google.protobuf.m.G(1, this.endpoints_.get(i2));
            }
            if (this.scope_ != null) {
                iG += com.google.protobuf.m.G(2, getScope());
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public boolean hasScope() {
            return this.scope_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getEndpointsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getEndpointsList().hashCode();
            }
            if (hasScope()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getScope().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_fieldAccessorTable.d(DeleteReport.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            for (int i = 0; i < this.endpoints_.size(); i++) {
                mVar.J0(1, this.endpoints_.get(i));
            }
            if (this.scope_ != null) {
                mVar.J0(2, getScope());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new DeleteReport();
        }

        public static final class Builder extends k0.b<Builder> implements DeleteReportOrBuilder {
            private int bitField0_;
            private g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> endpointsBuilder_;
            private List<Endpoint> endpoints_;
            private l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> scopeBuilder_;
            private ScopeOuterClass.Scope scope_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.endpoints_ = new ArrayList(this.endpoints_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> E() {
                if (this.endpointsBuilder_ == null) {
                    this.endpointsBuilder_ = new g2<>(this.endpoints_, (this.bitField0_ & 1) != 0, p(), w());
                    this.endpoints_ = null;
                }
                return this.endpointsBuilder_;
            }

            private l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> F() {
                if (this.scopeBuilder_ == null) {
                    this.scopeBuilder_ = new l2<>(getScope(), p(), w());
                    this.scope_ = null;
                }
                return this.scopeBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_descriptor;
            }

            public Builder addAllEndpoints(Iterable<? extends Endpoint> iterable) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.endpoints_);
                z();
                return this;
            }

            public Builder addEndpoints(Endpoint endpoint) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var != null) {
                    g2Var.f(endpoint);
                    return this;
                }
                endpoint.getClass();
                C();
                this.endpoints_.add(endpoint);
                z();
                return this;
            }

            public Endpoint.Builder addEndpointsBuilder() {
                return E().d(Endpoint.getDefaultInstance());
            }

            public Builder clearEndpoints() {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.endpoints_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            public Builder clearScope() {
                if (this.scopeBuilder_ == null) {
                    this.scope_ = null;
                    z();
                    return this;
                }
                this.scope_ = null;
                this.scopeBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public Endpoint getEndpoints(int i) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                return g2Var == null ? this.endpoints_.get(i) : g2Var.o(i);
            }

            public Endpoint.Builder getEndpointsBuilder(int i) {
                return E().l(i);
            }

            public List<Endpoint.Builder> getEndpointsBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public int getEndpointsCount() {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                return g2Var == null ? this.endpoints_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public List<Endpoint> getEndpointsList() {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.endpoints_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public EndpointOrBuilder getEndpointsOrBuilder(int i) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                return g2Var == null ? this.endpoints_.get(i) : (EndpointOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public List<? extends EndpointOrBuilder> getEndpointsOrBuilderList() {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.endpoints_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public ScopeOuterClass.Scope getScope() {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                ScopeOuterClass.Scope scope = this.scope_;
                return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
            }

            public ScopeOuterClass.Scope.Builder getScopeBuilder() {
                z();
                return F().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    return (ScopeOuterClass.ScopeOrBuilder) l2Var.g();
                }
                ScopeOuterClass.Scope scope = this.scope_;
                return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public boolean hasScope() {
                return (this.scopeBuilder_ == null && this.scope_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeScope(ScopeOuterClass.Scope scope) {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    l2Var.h(scope);
                    return this;
                }
                ScopeOuterClass.Scope scope2 = this.scope_;
                if (scope2 != null) {
                    this.scope_ = ScopeOuterClass.Scope.newBuilder(scope2).mergeFrom(scope).m9127buildPartial();
                } else {
                    this.scope_ = scope;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_fieldAccessorTable.d(DeleteReport.class, Builder.class);
            }

            public Builder removeEndpoints(int i) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.endpoints_.remove(i);
                z();
                return this;
            }

            public Builder setEndpoints(int i, Endpoint endpoint) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, endpoint);
                    return this;
                }
                endpoint.getClass();
                C();
                this.endpoints_.set(i, endpoint);
                z();
                return this;
            }

            public Builder setScope(ScopeOuterClass.Scope scope) {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    l2Var.j(scope);
                    return this;
                }
                scope.getClass();
                this.scope_ = scope;
                z();
                return this;
            }

            private Builder() {
                this.endpoints_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6822addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeleteReport m6824build() throws v2 {
                DeleteReport deleteReportM6826buildPartial = m6826buildPartial();
                if (deleteReportM6826buildPartial.isInitialized()) {
                    return deleteReportM6826buildPartial;
                }
                throw com.google.protobuf.a.a.k(deleteReportM6826buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeleteReport m6826buildPartial() {
                DeleteReport deleteReport = new DeleteReport(this);
                int i = this.bitField0_;
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    if ((i & 1) != 0) {
                        this.endpoints_ = Collections.unmodifiableList(this.endpoints_);
                        this.bitField0_ &= -2;
                    }
                    deleteReport.endpoints_ = this.endpoints_;
                } else {
                    deleteReport.endpoints_ = g2Var.g();
                }
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var == null) {
                    deleteReport.scope_ = this.scope_;
                } else {
                    deleteReport.scope_ = l2Var.b();
                }
                y();
                return deleteReport;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6832clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeleteReport mo6816getDefaultInstanceForType() {
                return DeleteReport.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6852setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6854setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6856setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public Endpoint.Builder addEndpointsBuilder(int i) {
                return E().c(i, Endpoint.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6835clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6850mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.endpoints_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6830clear() {
                super.clear();
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    this.endpoints_ = Collections.EMPTY_LIST;
                } else {
                    this.endpoints_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                if (this.scopeBuilder_ == null) {
                    this.scope_ = null;
                    return this;
                }
                this.scope_ = null;
                this.scopeBuilder_ = null;
                return this;
            }

            public Builder setScope(ScopeOuterClass.Scope.Builder builder) {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var == null) {
                    this.scope_ = builder.m9125build();
                    z();
                    return this;
                }
                l2Var.j(builder.m9125build());
                return this;
            }

            public Builder addEndpoints(int i, Endpoint endpoint) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    endpoint.getClass();
                    C();
                    this.endpoints_.add(i, endpoint);
                    z();
                    return this;
                }
                g2Var.e(i, endpoint);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6841clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6845mergeFrom(h1 h1Var) {
                if (h1Var instanceof DeleteReport) {
                    return mergeFrom((DeleteReport) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setEndpoints(int i, Endpoint.Builder builder) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    C();
                    this.endpoints_.set(i, builder.m6950build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m6950build());
                return this;
            }

            public Builder mergeFrom(DeleteReport deleteReport) {
                if (deleteReport == DeleteReport.getDefaultInstance()) {
                    return this;
                }
                if (this.endpointsBuilder_ == null) {
                    if (!deleteReport.endpoints_.isEmpty()) {
                        if (this.endpoints_.isEmpty()) {
                            this.endpoints_ = deleteReport.endpoints_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.endpoints_.addAll(deleteReport.endpoints_);
                        }
                        z();
                    }
                } else if (!deleteReport.endpoints_.isEmpty()) {
                    if (this.endpointsBuilder_.u()) {
                        this.endpointsBuilder_.i();
                        this.endpointsBuilder_ = null;
                        this.endpoints_ = deleteReport.endpoints_;
                        this.bitField0_ &= -2;
                        this.endpointsBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.endpointsBuilder_.b(deleteReport.endpoints_);
                    }
                }
                if (deleteReport.hasScope()) {
                    mergeScope(deleteReport.getScope());
                }
                m6850mergeUnknownFields(deleteReport.getUnknownFields());
                z();
                return this;
            }

            public Builder addEndpoints(Endpoint.Builder builder) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    C();
                    this.endpoints_.add(builder.m6950build());
                    z();
                    return this;
                }
                g2Var.f(builder.m6950build());
                return this;
            }

            public Builder addEndpoints(int i, Endpoint.Builder builder) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    C();
                    this.endpoints_.add(i, builder.m6950build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m6950build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6847mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    Endpoint endpointB = kVar.B(Endpoint.parser(), zVar);
                                    g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.endpoints_.add(endpointB);
                                    } else {
                                        g2Var.f(endpointB);
                                    }
                                } else if (iL != 18) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    kVar.C(F().e(), zVar);
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private DeleteReport(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(DeleteReport deleteReport) {
            return DEFAULT_INSTANCE.m6820toBuilder().mergeFrom(deleteReport);
        }

        public static DeleteReport parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (DeleteReport) PARSER.l(byteBuffer, zVar);
        }

        public static DeleteReport parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static DeleteReport parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (DeleteReport) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DeleteReport mo6816getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6818newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6820toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private DeleteReport() {
            this.memoizedIsInitialized = (byte) -1;
            this.endpoints_ = Collections.EMPTY_LIST;
        }

        public static DeleteReport parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (DeleteReport) PARSER.b(jVar, zVar);
        }

        public static DeleteReport parseFrom(byte[] bArr) throws n0 {
            return (DeleteReport) PARSER.a(bArr);
        }

        public static DeleteReport parseFrom(byte[] bArr, z zVar) throws n0 {
            return (DeleteReport) PARSER.m(bArr, zVar);
        }

        public static DeleteReport parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static DeleteReport parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static DeleteReport parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static DeleteReport parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface DeleteReportOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6816getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6816getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        Endpoint getEndpoints(int i);

        int getEndpointsCount();

        List<Endpoint> getEndpointsList();

        EndpointOrBuilder getEndpointsOrBuilder(int i);

        List<? extends EndpointOrBuilder> getEndpointsOrBuilderList();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        ScopeOuterClass.Scope getScope();

        ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        boolean hasScope();

        /* synthetic */ boolean isInitialized();
    }

    public static final class Discover extends k0 implements DiscoverOrBuilder {
        private static final Discover DEFAULT_INSTANCE = new Discover();
        private static final y1<Discover> PARSER = new a();
        public static final int SCOPE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private ScopeOuterClass.Scope scope_;

        class a extends com.google.protobuf.c<Discover> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Discover j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Discover.newBuilder();
                try {
                    builderNewBuilder.m6889mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6868buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6868buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6868buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6868buildPartial());
                }
            }
        }

        public static Discover getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6862toBuilder();
        }

        public static Discover parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Discover parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Discover) PARSER.i(byteBuffer);
        }

        public static y1<Discover> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Discover)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Discover discover = (Discover) obj;
            if (hasScope() != discover.hasScope()) {
                return false;
            }
            return (!hasScope() || getScope().equals(discover.getScope())) && getUnknownFields().equals(discover.getUnknownFields());
        }

        public y1<Discover> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
        public ScopeOuterClass.Scope getScope() {
            ScopeOuterClass.Scope scope = this.scope_;
            return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
        public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
            return getScope();
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = (this.scope_ != null ? com.google.protobuf.m.G(1, getScope()) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iG;
            return iG;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
        public boolean hasScope() {
            return this.scope_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasScope()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getScope().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_fieldAccessorTable.d(Discover.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.scope_ != null) {
                mVar.J0(1, getScope());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Discover();
        }

        public static final class Builder extends k0.b<Builder> implements DiscoverOrBuilder {
            private l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> scopeBuilder_;
            private ScopeOuterClass.Scope scope_;

            private l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> C() {
                if (this.scopeBuilder_ == null) {
                    this.scopeBuilder_ = new l2<>(getScope(), p(), w());
                    this.scope_ = null;
                }
                return this.scopeBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_descriptor;
            }

            public Builder clearScope() {
                if (this.scopeBuilder_ == null) {
                    this.scope_ = null;
                    z();
                    return this;
                }
                this.scope_ = null;
                this.scopeBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
            public ScopeOuterClass.Scope getScope() {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                ScopeOuterClass.Scope scope = this.scope_;
                return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
            }

            public ScopeOuterClass.Scope.Builder getScopeBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
            public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    return (ScopeOuterClass.ScopeOrBuilder) l2Var.g();
                }
                ScopeOuterClass.Scope scope = this.scope_;
                return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
            public boolean hasScope() {
                return (this.scopeBuilder_ == null && this.scope_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeScope(ScopeOuterClass.Scope scope) {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    l2Var.h(scope);
                    return this;
                }
                ScopeOuterClass.Scope scope2 = this.scope_;
                if (scope2 != null) {
                    this.scope_ = ScopeOuterClass.Scope.newBuilder(scope2).mergeFrom(scope).m9127buildPartial();
                } else {
                    this.scope_ = scope;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_fieldAccessorTable.d(Discover.class, Builder.class);
            }

            public Builder setScope(ScopeOuterClass.Scope scope) {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var != null) {
                    l2Var.j(scope);
                    return this;
                }
                scope.getClass();
                this.scope_ = scope;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6864addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Discover m6866build() throws v2 {
                Discover discoverM6868buildPartial = m6868buildPartial();
                if (discoverM6868buildPartial.isInitialized()) {
                    return discoverM6868buildPartial;
                }
                throw com.google.protobuf.a.a.k(discoverM6868buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Discover m6868buildPartial() {
                Discover discover = new Discover(this);
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var == null) {
                    discover.scope_ = this.scope_;
                } else {
                    discover.scope_ = l2Var.b();
                }
                y();
                return discover;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6874clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Discover mo6858getDefaultInstanceForType() {
                return Discover.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6894setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6896setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6898setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6877clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6892mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6872clear() {
                super.clear();
                if (this.scopeBuilder_ == null) {
                    this.scope_ = null;
                    return this;
                }
                this.scope_ = null;
                this.scopeBuilder_ = null;
                return this;
            }

            public Builder setScope(ScopeOuterClass.Scope.Builder builder) {
                l2<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> l2Var = this.scopeBuilder_;
                if (l2Var == null) {
                    this.scope_ = builder.m9125build();
                    z();
                    return this;
                }
                l2Var.j(builder.m9125build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6883clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6887mergeFrom(h1 h1Var) {
                if (h1Var instanceof Discover) {
                    return mergeFrom((Discover) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(Discover discover) {
                if (discover == Discover.getDefaultInstance()) {
                    return this;
                }
                if (discover.hasScope()) {
                    mergeScope(discover.getScope());
                }
                m6892mergeUnknownFields(discover.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6889mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL != 10) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    kVar.C(C().e(), zVar);
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private Discover(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Discover discover) {
            return DEFAULT_INSTANCE.m6862toBuilder().mergeFrom(discover);
        }

        public static Discover parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Discover) PARSER.l(byteBuffer, zVar);
        }

        public static Discover parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Discover parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Discover) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Discover mo6858getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6860newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6862toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Discover() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Discover parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Discover) PARSER.b(jVar, zVar);
        }

        public static Discover parseFrom(byte[] bArr) throws n0 {
            return (Discover) PARSER.a(bArr);
        }

        public static Discover parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Discover) PARSER.m(bArr, zVar);
        }

        public static Discover parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Discover parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Discover parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Discover parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface DiscoverOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6858getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6858getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        ScopeOuterClass.Scope getScope();

        ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        boolean hasScope();

        /* synthetic */ boolean isInitialized();
    }

    public static final class DiscoverResponse extends k0 implements DiscoverResponseOrBuilder {
        public static final int ENDPOINTS_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private List<Endpoint> endpoints_;
        private byte memoizedIsInitialized;
        private static final DiscoverResponse DEFAULT_INSTANCE = new DiscoverResponse();
        private static final y1<DiscoverResponse> PARSER = new a();

        class a extends com.google.protobuf.c<DiscoverResponse> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public DiscoverResponse j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = DiscoverResponse.newBuilder();
                try {
                    builderNewBuilder.m6931mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6910buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6910buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6910buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6910buildPartial());
                }
            }
        }

        public static DiscoverResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6904toBuilder();
        }

        public static DiscoverResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static DiscoverResponse parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (DiscoverResponse) PARSER.i(byteBuffer);
        }

        public static y1<DiscoverResponse> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DiscoverResponse)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            DiscoverResponse discoverResponse = (DiscoverResponse) obj;
            return getEndpointsList().equals(discoverResponse.getEndpointsList()) && getUnknownFields().equals(discoverResponse.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
        public Endpoint getEndpoints(int i) {
            return this.endpoints_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
        public int getEndpointsCount() {
            return this.endpoints_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
        public List<Endpoint> getEndpointsList() {
            return this.endpoints_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
        public EndpointOrBuilder getEndpointsOrBuilder(int i) {
            return this.endpoints_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
        public List<? extends EndpointOrBuilder> getEndpointsOrBuilderList() {
            return this.endpoints_;
        }

        public y1<DiscoverResponse> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = 0;
            for (int i2 = 0; i2 < this.endpoints_.size(); i2++) {
                iG += com.google.protobuf.m.G(1, this.endpoints_.get(i2));
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getEndpointsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getEndpointsList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_fieldAccessorTable.d(DiscoverResponse.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            for (int i = 0; i < this.endpoints_.size(); i++) {
                mVar.J0(1, this.endpoints_.get(i));
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new DiscoverResponse();
        }

        public static final class Builder extends k0.b<Builder> implements DiscoverResponseOrBuilder {
            private int bitField0_;
            private g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> endpointsBuilder_;
            private List<Endpoint> endpoints_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.endpoints_ = new ArrayList(this.endpoints_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> E() {
                if (this.endpointsBuilder_ == null) {
                    this.endpointsBuilder_ = new g2<>(this.endpoints_, (this.bitField0_ & 1) != 0, p(), w());
                    this.endpoints_ = null;
                }
                return this.endpointsBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_descriptor;
            }

            public Builder addAllEndpoints(Iterable<? extends Endpoint> iterable) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.endpoints_);
                z();
                return this;
            }

            public Builder addEndpoints(Endpoint endpoint) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var != null) {
                    g2Var.f(endpoint);
                    return this;
                }
                endpoint.getClass();
                C();
                this.endpoints_.add(endpoint);
                z();
                return this;
            }

            public Endpoint.Builder addEndpointsBuilder() {
                return E().d(Endpoint.getDefaultInstance());
            }

            public Builder clearEndpoints() {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.endpoints_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
            public Endpoint getEndpoints(int i) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                return g2Var == null ? this.endpoints_.get(i) : g2Var.o(i);
            }

            public Endpoint.Builder getEndpointsBuilder(int i) {
                return E().l(i);
            }

            public List<Endpoint.Builder> getEndpointsBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
            public int getEndpointsCount() {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                return g2Var == null ? this.endpoints_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
            public List<Endpoint> getEndpointsList() {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.endpoints_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
            public EndpointOrBuilder getEndpointsOrBuilder(int i) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                return g2Var == null ? this.endpoints_.get(i) : (EndpointOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
            public List<? extends EndpointOrBuilder> getEndpointsOrBuilderList() {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.endpoints_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_fieldAccessorTable.d(DiscoverResponse.class, Builder.class);
            }

            public Builder removeEndpoints(int i) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.endpoints_.remove(i);
                z();
                return this;
            }

            public Builder setEndpoints(int i, Endpoint endpoint) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, endpoint);
                    return this;
                }
                endpoint.getClass();
                C();
                this.endpoints_.set(i, endpoint);
                z();
                return this;
            }

            private Builder() {
                this.endpoints_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6906addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DiscoverResponse m6908build() throws v2 {
                DiscoverResponse discoverResponseM6910buildPartial = m6910buildPartial();
                if (discoverResponseM6910buildPartial.isInitialized()) {
                    return discoverResponseM6910buildPartial;
                }
                throw com.google.protobuf.a.a.k(discoverResponseM6910buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DiscoverResponse m6910buildPartial() {
                DiscoverResponse discoverResponse = new DiscoverResponse(this);
                int i = this.bitField0_;
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    if ((i & 1) != 0) {
                        this.endpoints_ = Collections.unmodifiableList(this.endpoints_);
                        this.bitField0_ &= -2;
                    }
                    discoverResponse.endpoints_ = this.endpoints_;
                } else {
                    discoverResponse.endpoints_ = g2Var.g();
                }
                y();
                return discoverResponse;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6916clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DiscoverResponse mo6900getDefaultInstanceForType() {
                return DiscoverResponse.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6936setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6938setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6940setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public Endpoint.Builder addEndpointsBuilder(int i) {
                return E().c(i, Endpoint.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6919clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6934mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.endpoints_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6914clear() {
                super.clear();
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    this.endpoints_ = Collections.EMPTY_LIST;
                } else {
                    this.endpoints_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                return this;
            }

            public Builder addEndpoints(int i, Endpoint endpoint) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    endpoint.getClass();
                    C();
                    this.endpoints_.add(i, endpoint);
                    z();
                    return this;
                }
                g2Var.e(i, endpoint);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6925clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6929mergeFrom(h1 h1Var) {
                if (h1Var instanceof DiscoverResponse) {
                    return mergeFrom((DiscoverResponse) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setEndpoints(int i, Endpoint.Builder builder) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    C();
                    this.endpoints_.set(i, builder.m6950build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m6950build());
                return this;
            }

            public Builder mergeFrom(DiscoverResponse discoverResponse) {
                if (discoverResponse == DiscoverResponse.getDefaultInstance()) {
                    return this;
                }
                if (this.endpointsBuilder_ == null) {
                    if (!discoverResponse.endpoints_.isEmpty()) {
                        if (this.endpoints_.isEmpty()) {
                            this.endpoints_ = discoverResponse.endpoints_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.endpoints_.addAll(discoverResponse.endpoints_);
                        }
                        z();
                    }
                } else if (!discoverResponse.endpoints_.isEmpty()) {
                    if (this.endpointsBuilder_.u()) {
                        this.endpointsBuilder_.i();
                        this.endpointsBuilder_ = null;
                        this.endpoints_ = discoverResponse.endpoints_;
                        this.bitField0_ &= -2;
                        this.endpointsBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.endpointsBuilder_.b(discoverResponse.endpoints_);
                    }
                }
                m6934mergeUnknownFields(discoverResponse.getUnknownFields());
                z();
                return this;
            }

            public Builder addEndpoints(Endpoint.Builder builder) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    C();
                    this.endpoints_.add(builder.m6950build());
                    z();
                    return this;
                }
                g2Var.f(builder.m6950build());
                return this;
            }

            public Builder addEndpoints(int i, Endpoint.Builder builder) {
                g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                if (g2Var == null) {
                    C();
                    this.endpoints_.add(i, builder.m6950build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m6950build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6931mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL != 10) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    Endpoint endpointB = kVar.B(Endpoint.parser(), zVar);
                                    g2<Endpoint, Endpoint.Builder, EndpointOrBuilder> g2Var = this.endpointsBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.endpoints_.add(endpointB);
                                    } else {
                                        g2Var.f(endpointB);
                                    }
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private DiscoverResponse(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(DiscoverResponse discoverResponse) {
            return DEFAULT_INSTANCE.m6904toBuilder().mergeFrom(discoverResponse);
        }

        public static DiscoverResponse parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (DiscoverResponse) PARSER.l(byteBuffer, zVar);
        }

        public static DiscoverResponse parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static DiscoverResponse parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (DiscoverResponse) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DiscoverResponse mo6900getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6902newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6904toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private DiscoverResponse() {
            this.memoizedIsInitialized = (byte) -1;
            this.endpoints_ = Collections.EMPTY_LIST;
        }

        public static DiscoverResponse parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (DiscoverResponse) PARSER.b(jVar, zVar);
        }

        public static DiscoverResponse parseFrom(byte[] bArr) throws n0 {
            return (DiscoverResponse) PARSER.a(bArr);
        }

        public static DiscoverResponse parseFrom(byte[] bArr, z zVar) throws n0 {
            return (DiscoverResponse) PARSER.m(bArr, zVar);
        }

        public static DiscoverResponse parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static DiscoverResponse parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static DiscoverResponse parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static DiscoverResponse parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface DiscoverResponseOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6900getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6900getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        Endpoint getEndpoints(int i);

        int getEndpointsCount();

        List<Endpoint> getEndpointsList();

        EndpointOrBuilder getEndpointsOrBuilder(int i);

        List<? extends EndpointOrBuilder> getEndpointsOrBuilderList();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class Endpoint extends k0 implements EndpointOrBuilder {
        public static final int ADDITIONALATTRIBUTES_FIELD_NUMBER = 5;
        public static final int CAPABILITIES_FIELD_NUMBER = 7;
        public static final int CONNECTIONS_FIELD_NUMBER = 9;
        public static final int COOKIE_FIELD_NUMBER = 8;
        public static final int DESCRIPTION_FIELD_NUMBER = 3;
        public static final int DISPLAYCATEGORIES_FIELD_NUMBER = 6;
        public static final int FRIENDLYNAME_FIELD_NUMBER = 4;
        public static final int ID_FIELD_NUMBER = 1;
        public static final int MANUFACTURERNAME_FIELD_NUMBER = 2;
        public static final int REGISTRATION_FIELD_NUMBER = 10;
        private static final long serialVersionUID = 0;
        private AdditionalAttributes additionalAttributes_;
        private List<Capability> capabilities_;
        private List<Connection> connections_;
        private a1<String, String> cookie_;
        private volatile Object description_;
        private int displayCategoriesMemoizedSerializedSize;
        private List<Integer> displayCategories_;
        private volatile Object friendlyName_;
        private volatile Object id_;
        private volatile Object manufacturerName_;
        private byte memoizedIsInitialized;
        private Registration registration_;
        private static final m0.h.a<Integer, DisplayCategory> displayCategories_converter_ = new a();
        private static final Endpoint DEFAULT_INSTANCE = new Endpoint();
        private static final y1<Endpoint> PARSER = new b();

        public enum DisplayCategory implements m0.c {
            INVALID_ENUM_VALUE(0),
            ACTIVITY_TRIGGER(1),
            CAMERA(2),
            CONTACT_SENSOR(3),
            DOOR(4),
            DOORBELL(5),
            LIGHT(6),
            MICROWAVE(7),
            MOTION_SENSOR(8),
            OTHER(9),
            SCENE_TRIGGER(10),
            SECURITY_PANEL(11),
            SMARTLOCK(12),
            SMARTPLUG(13),
            SPEAKER(14),
            SWITCH(15),
            TEMPERATURE_SENSOR(16),
            THERMOSTAT(17),
            TV(18),
            UNRECOGNIZED(-1);

            public static final int ACTIVITY_TRIGGER_VALUE = 1;
            public static final int CAMERA_VALUE = 2;
            public static final int CONTACT_SENSOR_VALUE = 3;
            public static final int DOORBELL_VALUE = 5;
            public static final int DOOR_VALUE = 4;
            public static final int INVALID_ENUM_VALUE_VALUE = 0;
            public static final int LIGHT_VALUE = 6;
            public static final int MICROWAVE_VALUE = 7;
            public static final int MOTION_SENSOR_VALUE = 8;
            public static final int OTHER_VALUE = 9;
            public static final int SCENE_TRIGGER_VALUE = 10;
            public static final int SECURITY_PANEL_VALUE = 11;
            public static final int SMARTLOCK_VALUE = 12;
            public static final int SMARTPLUG_VALUE = 13;
            public static final int SPEAKER_VALUE = 14;
            public static final int SWITCH_VALUE = 15;
            public static final int TEMPERATURE_SENSOR_VALUE = 16;
            public static final int THERMOSTAT_VALUE = 17;
            public static final int TV_VALUE = 18;
            private final int value;
            private static final m0.d<DisplayCategory> internalValueMap = new a();
            private static final DisplayCategory[] VALUES = values();

            class a implements m0.d<DisplayCategory> {
                a() {
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public DisplayCategory findValueByNumber(int i) {
                    return DisplayCategory.forNumber(i);
                }
            }

            DisplayCategory(int i) {
                this.value = i;
            }

            public static DisplayCategory forNumber(int i) {
                switch (i) {
                    case 0:
                        return INVALID_ENUM_VALUE;
                    case 1:
                        return ACTIVITY_TRIGGER;
                    case 2:
                        return CAMERA;
                    case 3:
                        return CONTACT_SENSOR;
                    case 4:
                        return DOOR;
                    case 5:
                        return DOORBELL;
                    case 6:
                        return LIGHT;
                    case 7:
                        return MICROWAVE;
                    case 8:
                        return MOTION_SENSOR;
                    case 9:
                        return OTHER;
                    case 10:
                        return SCENE_TRIGGER;
                    case 11:
                        return SECURITY_PANEL;
                    case 12:
                        return SMARTLOCK;
                    case 13:
                        return SMARTPLUG;
                    case 14:
                        return SPEAKER;
                    case 15:
                        return SWITCH;
                    case 16:
                        return TEMPERATURE_SENSOR;
                    case 17:
                        return THERMOSTAT;
                    case 18:
                        return TV;
                    default:
                        return null;
                }
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return (com.google.protobuf.q.e) Endpoint.getDescriptor().j().get(0);
            }

            public static m0.d<DisplayCategory> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                if (this != UNRECOGNIZED) {
                    return (com.google.protobuf.q.f) getDescriptor().j().get(ordinal());
                }
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }

            @Deprecated
            public static DisplayCategory valueOf(int i) {
                return forNumber(i);
            }

            public static DisplayCategory valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    if (fVar.f() == -1) {
                        return UNRECOGNIZED;
                    }
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        class a implements m0.h.a<Integer, DisplayCategory> {
            a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public DisplayCategory convert(Integer num) {
                DisplayCategory displayCategoryValueOf = DisplayCategory.valueOf(num.intValue());
                return displayCategoryValueOf == null ? DisplayCategory.UNRECOGNIZED : displayCategoryValueOf;
            }
        }

        class b extends com.google.protobuf.c<Endpoint> {
            b() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Endpoint j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Endpoint.newBuilder();
                try {
                    builderNewBuilder.m6973mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6952buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6952buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6952buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6952buildPartial());
                }
            }
        }

        private static final class c {
            static final y0<String, String> defaultEntry;

            static {
                com.google.protobuf.q.b bVar = AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_CookieEntry_descriptor;
                e3.b bVar2 = e3.b.STRING;
                defaultEntry = y0.s(bVar, bVar2, StringUtils.EMPTY, bVar2, StringUtils.EMPTY);
            }
        }

        public static Endpoint getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6946toBuilder();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a1<String, String> p0() {
            a1<String, String> a1Var = this.cookie_;
            return a1Var == null ? a1.k(c.defaultEntry) : a1Var;
        }

        public static Endpoint parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Endpoint parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Endpoint) PARSER.i(byteBuffer);
        }

        public static y1<Endpoint> parser() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public boolean containsCookie(String str) {
            if (str != null) {
                return p0().l().containsKey(str);
            }
            throw new NullPointerException("map key");
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Endpoint)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Endpoint endpoint = (Endpoint) obj;
            if (!getId().equals(endpoint.getId()) || !getManufacturerName().equals(endpoint.getManufacturerName()) || !getDescription().equals(endpoint.getDescription()) || !getFriendlyName().equals(endpoint.getFriendlyName()) || hasAdditionalAttributes() != endpoint.hasAdditionalAttributes()) {
                return false;
            }
            if ((!hasAdditionalAttributes() || getAdditionalAttributes().equals(endpoint.getAdditionalAttributes())) && this.displayCategories_.equals(endpoint.displayCategories_) && getCapabilitiesList().equals(endpoint.getCapabilitiesList()) && p0().equals(endpoint.p0()) && getConnectionsList().equals(endpoint.getConnectionsList()) && hasRegistration() == endpoint.hasRegistration()) {
                return (!hasRegistration() || getRegistration().equals(endpoint.getRegistration())) && getUnknownFields().equals(endpoint.getUnknownFields());
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public AdditionalAttributes getAdditionalAttributes() {
            AdditionalAttributes additionalAttributes = this.additionalAttributes_;
            return additionalAttributes == null ? AdditionalAttributes.getDefaultInstance() : additionalAttributes;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public AdditionalAttributesOrBuilder getAdditionalAttributesOrBuilder() {
            return getAdditionalAttributes();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public Capability getCapabilities(int i) {
            return this.capabilities_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public int getCapabilitiesCount() {
            return this.capabilities_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public List<Capability> getCapabilitiesList() {
            return this.capabilities_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public CapabilityOrBuilder getCapabilitiesOrBuilder(int i) {
            return this.capabilities_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public List<? extends CapabilityOrBuilder> getCapabilitiesOrBuilderList() {
            return this.capabilities_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public Connection getConnections(int i) {
            return this.connections_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public int getConnectionsCount() {
            return this.connections_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public List<Connection> getConnectionsList() {
            return this.connections_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public ConnectionOrBuilder getConnectionsOrBuilder(int i) {
            return this.connections_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public List<? extends ConnectionOrBuilder> getConnectionsOrBuilderList() {
            return this.connections_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        @Deprecated
        public Map<String, String> getCookie() {
            return getCookieMap();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public int getCookieCount() {
            return p0().l().size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public Map<String, String> getCookieMap() {
            return p0().l();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public String getCookieOrDefault(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("map key");
            }
            Map mapL = p0().l();
            return mapL.containsKey(str) ? (String) mapL.get(str) : str2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public String getCookieOrThrow(String str) {
            if (str == null) {
                throw new NullPointerException("map key");
            }
            Map mapL = p0().l();
            if (mapL.containsKey(str)) {
                return (String) mapL.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public String getDescription() {
            Object obj = this.description_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.description_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public com.google.protobuf.j getDescriptionBytes() {
            Object obj = this.description_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.description_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public DisplayCategory getDisplayCategories(int i) {
            return (DisplayCategory) displayCategories_converter_.convert(this.displayCategories_.get(i));
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public int getDisplayCategoriesCount() {
            return this.displayCategories_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public List<DisplayCategory> getDisplayCategoriesList() {
            return new m0.h(this.displayCategories_, displayCategories_converter_);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public int getDisplayCategoriesValue(int i) {
            return this.displayCategories_.get(i).intValue();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public List<Integer> getDisplayCategoriesValueList() {
            return this.displayCategories_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public String getFriendlyName() {
            Object obj = this.friendlyName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.friendlyName_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public com.google.protobuf.j getFriendlyNameBytes() {
            Object obj = this.friendlyName_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.friendlyName_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public String getId() {
            Object obj = this.id_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.id_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public com.google.protobuf.j getIdBytes() {
            Object obj = this.id_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.id_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public String getManufacturerName() {
            Object obj = this.manufacturerName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.manufacturerName_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public com.google.protobuf.j getManufacturerNameBytes() {
            Object obj = this.manufacturerName_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.manufacturerName_ = jVarQ;
            return jVarQ;
        }

        public y1<Endpoint> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public Registration getRegistration() {
            Registration registration = this.registration_;
            return registration == null ? Registration.getDefaultInstance() : registration;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public RegistrationOrBuilder getRegistrationOrBuilder() {
            return getRegistration();
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = !k0.v(this.id_) ? k0.l(1, this.id_) : 0;
            if (!k0.v(this.manufacturerName_)) {
                iL += k0.l(2, this.manufacturerName_);
            }
            if (!k0.v(this.description_)) {
                iL += k0.l(3, this.description_);
            }
            if (!k0.v(this.friendlyName_)) {
                iL += k0.l(4, this.friendlyName_);
            }
            if (this.additionalAttributes_ != null) {
                iL += com.google.protobuf.m.G(5, getAdditionalAttributes());
            }
            int iM = 0;
            for (int i2 = 0; i2 < this.displayCategories_.size(); i2++) {
                iM += com.google.protobuf.m.m(this.displayCategories_.get(i2).intValue());
            }
            int iG = iL + iM;
            if (!getDisplayCategoriesList().isEmpty()) {
                iG = iG + 1 + com.google.protobuf.m.Y(iM);
            }
            this.displayCategoriesMemoizedSerializedSize = iM;
            for (int i3 = 0; i3 < this.capabilities_.size(); i3++) {
                iG += com.google.protobuf.m.G(7, this.capabilities_.get(i3));
            }
            for (Map.Entry entry : p0().l().entrySet()) {
                iG += com.google.protobuf.m.G(8, c.defaultEntry.r().A((String) entry.getKey()).C((String) entry.getValue()).o());
            }
            for (int i4 = 0; i4 < this.connections_.size(); i4++) {
                iG += com.google.protobuf.m.G(9, this.connections_.get(i4));
            }
            if (this.registration_ != null) {
                iG += com.google.protobuf.m.G(10, getRegistration());
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public boolean hasAdditionalAttributes() {
            return this.additionalAttributes_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public boolean hasRegistration() {
            return this.registration_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getId().hashCode()) * 37) + 2) * 53) + getManufacturerName().hashCode()) * 37) + 3) * 53) + getDescription().hashCode()) * 37) + 4) * 53) + getFriendlyName().hashCode();
            if (hasAdditionalAttributes()) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + getAdditionalAttributes().hashCode();
            }
            if (getDisplayCategoriesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + this.displayCategories_.hashCode();
            }
            if (getCapabilitiesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + getCapabilitiesList().hashCode();
            }
            if (!p0().l().isEmpty()) {
                iHashCode = (((iHashCode * 37) + 8) * 53) + p0().hashCode();
            }
            if (getConnectionsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 9) * 53) + getConnectionsList().hashCode();
            }
            if (hasRegistration()) {
                iHashCode = (((iHashCode * 37) + 10) * 53) + getRegistration().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public final boolean isInitialized() {
            byte b2 = this.memoizedIsInitialized;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        protected k0.g r() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_fieldAccessorTable.d(Endpoint.class, Builder.class);
        }

        protected a1 s(int i) {
            if (i == 8) {
                return p0();
            }
            throw new RuntimeException("Invalid map field number: " + i);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            getSerializedSize();
            if (!k0.v(this.id_)) {
                k0.J(mVar, 1, this.id_);
            }
            if (!k0.v(this.manufacturerName_)) {
                k0.J(mVar, 2, this.manufacturerName_);
            }
            if (!k0.v(this.description_)) {
                k0.J(mVar, 3, this.description_);
            }
            if (!k0.v(this.friendlyName_)) {
                k0.J(mVar, 4, this.friendlyName_);
            }
            if (this.additionalAttributes_ != null) {
                mVar.J0(5, getAdditionalAttributes());
            }
            if (getDisplayCategoriesList().size() > 0) {
                mVar.a1(50);
                mVar.a1(this.displayCategoriesMemoizedSerializedSize);
            }
            for (int i = 0; i < this.displayCategories_.size(); i++) {
                mVar.u0(this.displayCategories_.get(i).intValue());
            }
            for (int i2 = 0; i2 < this.capabilities_.size(); i2++) {
                mVar.J0(7, this.capabilities_.get(i2));
            }
            k0.I(mVar, p0(), c.defaultEntry, 8);
            for (int i3 = 0; i3 < this.connections_.size(); i3++) {
                mVar.J0(9, this.connections_.get(i3));
            }
            if (this.registration_ != null) {
                mVar.J0(10, getRegistration());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Endpoint();
        }

        public static final class Builder extends k0.b<Builder> implements EndpointOrBuilder {
            private l2<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> additionalAttributesBuilder_;
            private AdditionalAttributes additionalAttributes_;
            private int bitField0_;
            private g2<Capability, Capability.Builder, CapabilityOrBuilder> capabilitiesBuilder_;
            private List<Capability> capabilities_;
            private g2<Connection, Connection.Builder, ConnectionOrBuilder> connectionsBuilder_;
            private List<Connection> connections_;
            private a1<String, String> cookie_;
            private Object description_;
            private List<Integer> displayCategories_;
            private Object friendlyName_;
            private Object id_;
            private Object manufacturerName_;
            private l2<Registration, Registration.Builder, RegistrationOrBuilder> registrationBuilder_;
            private Registration registration_;

            private void C() {
                if ((this.bitField0_ & 2) == 0) {
                    this.capabilities_ = new ArrayList(this.capabilities_);
                    this.bitField0_ |= 2;
                }
            }

            private void E() {
                if ((this.bitField0_ & 8) == 0) {
                    this.connections_ = new ArrayList(this.connections_);
                    this.bitField0_ |= 8;
                }
            }

            private void F() {
                if ((this.bitField0_ & 1) == 0) {
                    this.displayCategories_ = new ArrayList(this.displayCategories_);
                    this.bitField0_ |= 1;
                }
            }

            private l2<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> G() {
                if (this.additionalAttributesBuilder_ == null) {
                    this.additionalAttributesBuilder_ = new l2<>(getAdditionalAttributes(), p(), w());
                    this.additionalAttributes_ = null;
                }
                return this.additionalAttributesBuilder_;
            }

            private g2<Capability, Capability.Builder, CapabilityOrBuilder> I() {
                if (this.capabilitiesBuilder_ == null) {
                    this.capabilitiesBuilder_ = new g2<>(this.capabilities_, (this.bitField0_ & 2) != 0, p(), w());
                    this.capabilities_ = null;
                }
                return this.capabilitiesBuilder_;
            }

            private g2<Connection, Connection.Builder, ConnectionOrBuilder> J() {
                if (this.connectionsBuilder_ == null) {
                    this.connectionsBuilder_ = new g2<>(this.connections_, (this.bitField0_ & 8) != 0, p(), w());
                    this.connections_ = null;
                }
                return this.connectionsBuilder_;
            }

            private l2<Registration, Registration.Builder, RegistrationOrBuilder> K() {
                if (this.registrationBuilder_ == null) {
                    this.registrationBuilder_ = new l2<>(getRegistration(), p(), w());
                    this.registration_ = null;
                }
                return this.registrationBuilder_;
            }

            private a1<String, String> L() {
                a1<String, String> a1Var = this.cookie_;
                return a1Var == null ? a1.k(c.defaultEntry) : a1Var;
            }

            private a1<String, String> M() {
                z();
                if (this.cookie_ == null) {
                    this.cookie_ = a1.q(c.defaultEntry);
                }
                if (!this.cookie_.n()) {
                    this.cookie_ = this.cookie_.j();
                }
                return this.cookie_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_descriptor;
            }

            public Builder addAllCapabilities(Iterable<? extends Capability> iterable) {
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.capabilities_);
                z();
                return this;
            }

            public Builder addAllConnections(Iterable<? extends Connection> iterable) {
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var = this.connectionsBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                E();
                com.google.protobuf.b.a.a(iterable, this.connections_);
                z();
                return this;
            }

            public Builder addAllDisplayCategories(Iterable<? extends DisplayCategory> iterable) {
                F();
                Iterator<? extends DisplayCategory> it = iterable.iterator();
                while (it.hasNext()) {
                    this.displayCategories_.add(Integer.valueOf(it.next().getNumber()));
                }
                z();
                return this;
            }

            public Builder addAllDisplayCategoriesValue(Iterable<Integer> iterable) {
                F();
                for (Integer num : iterable) {
                    num.intValue();
                    this.displayCategories_.add(num);
                }
                z();
                return this;
            }

            public Builder addCapabilities(Capability capability) {
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                if (g2Var != null) {
                    g2Var.f(capability);
                    return this;
                }
                capability.getClass();
                C();
                this.capabilities_.add(capability);
                z();
                return this;
            }

            public Capability.Builder addCapabilitiesBuilder() {
                return I().d(Capability.getDefaultInstance());
            }

            public Builder addConnections(Connection connection) {
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var = this.connectionsBuilder_;
                if (g2Var != null) {
                    g2Var.f(connection);
                    return this;
                }
                connection.getClass();
                E();
                this.connections_.add(connection);
                z();
                return this;
            }

            public Connection.Builder addConnectionsBuilder() {
                return J().d(Connection.getDefaultInstance());
            }

            public Builder addDisplayCategories(DisplayCategory displayCategory) {
                displayCategory.getClass();
                F();
                this.displayCategories_.add(Integer.valueOf(displayCategory.getNumber()));
                z();
                return this;
            }

            public Builder addDisplayCategoriesValue(int i) {
                F();
                this.displayCategories_.add(Integer.valueOf(i));
                z();
                return this;
            }

            public Builder clearAdditionalAttributes() {
                if (this.additionalAttributesBuilder_ == null) {
                    this.additionalAttributes_ = null;
                    z();
                    return this;
                }
                this.additionalAttributes_ = null;
                this.additionalAttributesBuilder_ = null;
                return this;
            }

            public Builder clearCapabilities() {
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.capabilities_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -3;
                z();
                return this;
            }

            public Builder clearConnections() {
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var = this.connectionsBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.connections_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -9;
                z();
                return this;
            }

            public Builder clearCookie() {
                M().m().clear();
                return this;
            }

            public Builder clearDescription() {
                this.description_ = Endpoint.getDefaultInstance().getDescription();
                z();
                return this;
            }

            public Builder clearDisplayCategories() {
                this.displayCategories_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            public Builder clearFriendlyName() {
                this.friendlyName_ = Endpoint.getDefaultInstance().getFriendlyName();
                z();
                return this;
            }

            public Builder clearId() {
                this.id_ = Endpoint.getDefaultInstance().getId();
                z();
                return this;
            }

            public Builder clearManufacturerName() {
                this.manufacturerName_ = Endpoint.getDefaultInstance().getManufacturerName();
                z();
                return this;
            }

            public Builder clearRegistration() {
                if (this.registrationBuilder_ == null) {
                    this.registration_ = null;
                    z();
                    return this;
                }
                this.registration_ = null;
                this.registrationBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public boolean containsCookie(String str) {
                if (str != null) {
                    return L().l().containsKey(str);
                }
                throw new NullPointerException("map key");
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public AdditionalAttributes getAdditionalAttributes() {
                l2<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> l2Var = this.additionalAttributesBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                AdditionalAttributes additionalAttributes = this.additionalAttributes_;
                return additionalAttributes == null ? AdditionalAttributes.getDefaultInstance() : additionalAttributes;
            }

            public AdditionalAttributes.Builder getAdditionalAttributesBuilder() {
                z();
                return G().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public AdditionalAttributesOrBuilder getAdditionalAttributesOrBuilder() {
                l2<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> l2Var = this.additionalAttributesBuilder_;
                if (l2Var != null) {
                    return (AdditionalAttributesOrBuilder) l2Var.g();
                }
                AdditionalAttributes additionalAttributes = this.additionalAttributes_;
                return additionalAttributes == null ? AdditionalAttributes.getDefaultInstance() : additionalAttributes;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public Capability getCapabilities(int i) {
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                return g2Var == null ? this.capabilities_.get(i) : g2Var.o(i);
            }

            public Capability.Builder getCapabilitiesBuilder(int i) {
                return I().l(i);
            }

            public List<Capability.Builder> getCapabilitiesBuilderList() {
                return I().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public int getCapabilitiesCount() {
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                return g2Var == null ? this.capabilities_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public List<Capability> getCapabilitiesList() {
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.capabilities_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public CapabilityOrBuilder getCapabilitiesOrBuilder(int i) {
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                return g2Var == null ? this.capabilities_.get(i) : (CapabilityOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public List<? extends CapabilityOrBuilder> getCapabilitiesOrBuilderList() {
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.capabilities_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public Connection getConnections(int i) {
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var = this.connectionsBuilder_;
                return g2Var == null ? this.connections_.get(i) : g2Var.o(i);
            }

            public Connection.Builder getConnectionsBuilder(int i) {
                return J().l(i);
            }

            public List<Connection.Builder> getConnectionsBuilderList() {
                return J().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public int getConnectionsCount() {
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var = this.connectionsBuilder_;
                return g2Var == null ? this.connections_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public List<Connection> getConnectionsList() {
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var = this.connectionsBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.connections_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public ConnectionOrBuilder getConnectionsOrBuilder(int i) {
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var = this.connectionsBuilder_;
                return g2Var == null ? this.connections_.get(i) : (ConnectionOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public List<? extends ConnectionOrBuilder> getConnectionsOrBuilderList() {
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var = this.connectionsBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.connections_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            @Deprecated
            public Map<String, String> getCookie() {
                return getCookieMap();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public int getCookieCount() {
                return L().l().size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public Map<String, String> getCookieMap() {
                return L().l();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public String getCookieOrDefault(String str, String str2) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                Map mapL = L().l();
                return mapL.containsKey(str) ? (String) mapL.get(str) : str2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public String getCookieOrThrow(String str) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                Map mapL = L().l();
                if (mapL.containsKey(str)) {
                    return (String) mapL.get(str);
                }
                throw new IllegalArgumentException();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public String getDescription() {
                Object obj = this.description_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.description_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public com.google.protobuf.j getDescriptionBytes() {
                Object obj = this.description_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.description_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public DisplayCategory getDisplayCategories(int i) {
                return (DisplayCategory) Endpoint.displayCategories_converter_.convert(this.displayCategories_.get(i));
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public int getDisplayCategoriesCount() {
                return this.displayCategories_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public List<DisplayCategory> getDisplayCategoriesList() {
                return new m0.h(this.displayCategories_, Endpoint.displayCategories_converter_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public int getDisplayCategoriesValue(int i) {
                return this.displayCategories_.get(i).intValue();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public List<Integer> getDisplayCategoriesValueList() {
                return Collections.unmodifiableList(this.displayCategories_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public String getFriendlyName() {
                Object obj = this.friendlyName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.friendlyName_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public com.google.protobuf.j getFriendlyNameBytes() {
                Object obj = this.friendlyName_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.friendlyName_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public String getId() {
                Object obj = this.id_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.id_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public com.google.protobuf.j getIdBytes() {
                Object obj = this.id_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.id_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public String getManufacturerName() {
                Object obj = this.manufacturerName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.manufacturerName_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public com.google.protobuf.j getManufacturerNameBytes() {
                Object obj = this.manufacturerName_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.manufacturerName_ = jVarQ;
                return jVarQ;
            }

            @Deprecated
            public Map<String, String> getMutableCookie() {
                return M().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public Registration getRegistration() {
                l2<Registration, Registration.Builder, RegistrationOrBuilder> l2Var = this.registrationBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                Registration registration = this.registration_;
                return registration == null ? Registration.getDefaultInstance() : registration;
            }

            public Registration.Builder getRegistrationBuilder() {
                z();
                return K().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public RegistrationOrBuilder getRegistrationOrBuilder() {
                l2<Registration, Registration.Builder, RegistrationOrBuilder> l2Var = this.registrationBuilder_;
                if (l2Var != null) {
                    return (RegistrationOrBuilder) l2Var.g();
                }
                Registration registration = this.registration_;
                return registration == null ? Registration.getDefaultInstance() : registration;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public boolean hasAdditionalAttributes() {
                return (this.additionalAttributesBuilder_ == null && this.additionalAttributes_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public boolean hasRegistration() {
                return (this.registrationBuilder_ == null && this.registration_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeAdditionalAttributes(AdditionalAttributes additionalAttributes) {
                l2<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> l2Var = this.additionalAttributesBuilder_;
                if (l2Var != null) {
                    l2Var.h(additionalAttributes);
                    return this;
                }
                AdditionalAttributes additionalAttributes2 = this.additionalAttributes_;
                if (additionalAttributes2 != null) {
                    this.additionalAttributes_ = AdditionalAttributes.newBuilder(additionalAttributes2).mergeFrom(additionalAttributes).m6658buildPartial();
                } else {
                    this.additionalAttributes_ = additionalAttributes;
                }
                z();
                return this;
            }

            public Builder mergeRegistration(Registration registration) {
                l2<Registration, Registration.Builder, RegistrationOrBuilder> l2Var = this.registrationBuilder_;
                if (l2Var != null) {
                    l2Var.h(registration);
                    return this;
                }
                Registration registration2 = this.registration_;
                if (registration2 != null) {
                    this.registration_ = Registration.newBuilder(registration2).mergeFrom(registration).m7036buildPartial();
                } else {
                    this.registration_ = registration;
                }
                z();
                return this;
            }

            public Builder putAllCookie(Map<String, String> map) {
                M().m().putAll(map);
                return this;
            }

            public Builder putCookie(String str, String str2) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                if (str2 == null) {
                    throw new NullPointerException("map value");
                }
                M().m().put(str, str2);
                return this;
            }

            protected k0.g r() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_fieldAccessorTable.d(Endpoint.class, Builder.class);
            }

            public Builder removeCapabilities(int i) {
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.capabilities_.remove(i);
                z();
                return this;
            }

            public Builder removeConnections(int i) {
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var = this.connectionsBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                E();
                this.connections_.remove(i);
                z();
                return this;
            }

            public Builder removeCookie(String str) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                M().m().remove(str);
                return this;
            }

            protected a1 s(int i) {
                if (i == 8) {
                    return L();
                }
                throw new RuntimeException("Invalid map field number: " + i);
            }

            public Builder setAdditionalAttributes(AdditionalAttributes additionalAttributes) {
                l2<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> l2Var = this.additionalAttributesBuilder_;
                if (l2Var != null) {
                    l2Var.j(additionalAttributes);
                    return this;
                }
                additionalAttributes.getClass();
                this.additionalAttributes_ = additionalAttributes;
                z();
                return this;
            }

            public Builder setCapabilities(int i, Capability capability) {
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, capability);
                    return this;
                }
                capability.getClass();
                C();
                this.capabilities_.set(i, capability);
                z();
                return this;
            }

            public Builder setConnections(int i, Connection connection) {
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var = this.connectionsBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, connection);
                    return this;
                }
                connection.getClass();
                E();
                this.connections_.set(i, connection);
                z();
                return this;
            }

            public Builder setDescription(String str) {
                str.getClass();
                this.description_ = str;
                z();
                return this;
            }

            public Builder setDescriptionBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.description_ = jVar;
                z();
                return this;
            }

            public Builder setDisplayCategories(int i, DisplayCategory displayCategory) {
                displayCategory.getClass();
                F();
                this.displayCategories_.set(i, Integer.valueOf(displayCategory.getNumber()));
                z();
                return this;
            }

            public Builder setDisplayCategoriesValue(int i, int i2) {
                F();
                this.displayCategories_.set(i, Integer.valueOf(i2));
                z();
                return this;
            }

            public Builder setFriendlyName(String str) {
                str.getClass();
                this.friendlyName_ = str;
                z();
                return this;
            }

            public Builder setFriendlyNameBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.friendlyName_ = jVar;
                z();
                return this;
            }

            public Builder setId(String str) {
                str.getClass();
                this.id_ = str;
                z();
                return this;
            }

            public Builder setIdBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.id_ = jVar;
                z();
                return this;
            }

            public Builder setManufacturerName(String str) {
                str.getClass();
                this.manufacturerName_ = str;
                z();
                return this;
            }

            public Builder setManufacturerNameBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.manufacturerName_ = jVar;
                z();
                return this;
            }

            public Builder setRegistration(Registration registration) {
                l2<Registration, Registration.Builder, RegistrationOrBuilder> l2Var = this.registrationBuilder_;
                if (l2Var != null) {
                    l2Var.j(registration);
                    return this;
                }
                registration.getClass();
                this.registration_ = registration;
                z();
                return this;
            }

            protected a1 u(int i) {
                if (i == 8) {
                    return M();
                }
                throw new RuntimeException("Invalid map field number: " + i);
            }

            private Builder() {
                this.id_ = StringUtils.EMPTY;
                this.manufacturerName_ = StringUtils.EMPTY;
                this.description_ = StringUtils.EMPTY;
                this.friendlyName_ = StringUtils.EMPTY;
                List list = Collections.EMPTY_LIST;
                this.displayCategories_ = list;
                this.capabilities_ = list;
                this.connections_ = list;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6948addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Endpoint m6950build() throws v2 {
                Endpoint endpointM6952buildPartial = m6952buildPartial();
                if (endpointM6952buildPartial.isInitialized()) {
                    return endpointM6952buildPartial;
                }
                throw com.google.protobuf.a.a.k(endpointM6952buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Endpoint m6952buildPartial() {
                Endpoint endpoint = new Endpoint(this);
                endpoint.id_ = this.id_;
                endpoint.manufacturerName_ = this.manufacturerName_;
                endpoint.description_ = this.description_;
                endpoint.friendlyName_ = this.friendlyName_;
                l2<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> l2Var = this.additionalAttributesBuilder_;
                if (l2Var == null) {
                    endpoint.additionalAttributes_ = this.additionalAttributes_;
                } else {
                    endpoint.additionalAttributes_ = l2Var.b();
                }
                if ((this.bitField0_ & 1) != 0) {
                    this.displayCategories_ = Collections.unmodifiableList(this.displayCategories_);
                    this.bitField0_ &= -2;
                }
                endpoint.displayCategories_ = this.displayCategories_;
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                if (g2Var == null) {
                    if ((this.bitField0_ & 2) != 0) {
                        this.capabilities_ = Collections.unmodifiableList(this.capabilities_);
                        this.bitField0_ &= -3;
                    }
                    endpoint.capabilities_ = this.capabilities_;
                } else {
                    endpoint.capabilities_ = g2Var.g();
                }
                endpoint.cookie_ = L();
                endpoint.cookie_.o();
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var2 = this.connectionsBuilder_;
                if (g2Var2 == null) {
                    if ((this.bitField0_ & 8) != 0) {
                        this.connections_ = Collections.unmodifiableList(this.connections_);
                        this.bitField0_ &= -9;
                    }
                    endpoint.connections_ = this.connections_;
                } else {
                    endpoint.connections_ = g2Var2.g();
                }
                l2<Registration, Registration.Builder, RegistrationOrBuilder> l2Var2 = this.registrationBuilder_;
                if (l2Var2 == null) {
                    endpoint.registration_ = this.registration_;
                } else {
                    endpoint.registration_ = l2Var2.b();
                }
                y();
                return endpoint;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6958clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Endpoint mo6942getDefaultInstanceForType() {
                return Endpoint.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6978setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6980setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6982setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public Capability.Builder addCapabilitiesBuilder(int i) {
                return I().c(i, Capability.getDefaultInstance());
            }

            public Connection.Builder addConnectionsBuilder(int i) {
                return J().c(i, Connection.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6961clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6976mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6956clear() {
                super.clear();
                this.id_ = StringUtils.EMPTY;
                this.manufacturerName_ = StringUtils.EMPTY;
                this.description_ = StringUtils.EMPTY;
                this.friendlyName_ = StringUtils.EMPTY;
                if (this.additionalAttributesBuilder_ == null) {
                    this.additionalAttributes_ = null;
                } else {
                    this.additionalAttributes_ = null;
                    this.additionalAttributesBuilder_ = null;
                }
                List list = Collections.EMPTY_LIST;
                this.displayCategories_ = list;
                this.bitField0_ &= -2;
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                if (g2Var == null) {
                    this.capabilities_ = list;
                } else {
                    this.capabilities_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -3;
                M().e();
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var2 = this.connectionsBuilder_;
                if (g2Var2 == null) {
                    this.connections_ = list;
                } else {
                    this.connections_ = null;
                    g2Var2.h();
                }
                this.bitField0_ &= -9;
                if (this.registrationBuilder_ == null) {
                    this.registration_ = null;
                    return this;
                }
                this.registration_ = null;
                this.registrationBuilder_ = null;
                return this;
            }

            public Builder setAdditionalAttributes(AdditionalAttributes.Builder builder) {
                l2<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> l2Var = this.additionalAttributesBuilder_;
                if (l2Var == null) {
                    this.additionalAttributes_ = builder.m6656build();
                    z();
                    return this;
                }
                l2Var.j(builder.m6656build());
                return this;
            }

            public Builder setRegistration(Registration.Builder builder) {
                l2<Registration, Registration.Builder, RegistrationOrBuilder> l2Var = this.registrationBuilder_;
                if (l2Var == null) {
                    this.registration_ = builder.m7034build();
                    z();
                    return this;
                }
                l2Var.j(builder.m7034build());
                return this;
            }

            public Builder addCapabilities(int i, Capability capability) {
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                if (g2Var == null) {
                    capability.getClass();
                    C();
                    this.capabilities_.add(i, capability);
                    z();
                    return this;
                }
                g2Var.e(i, capability);
                return this;
            }

            public Builder addConnections(int i, Connection connection) {
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var = this.connectionsBuilder_;
                if (g2Var == null) {
                    connection.getClass();
                    E();
                    this.connections_.add(i, connection);
                    z();
                    return this;
                }
                g2Var.e(i, connection);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6967clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6971mergeFrom(h1 h1Var) {
                if (h1Var instanceof Endpoint) {
                    return mergeFrom((Endpoint) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setCapabilities(int i, Capability.Builder builder) {
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                if (g2Var == null) {
                    C();
                    this.capabilities_.set(i, builder.m6698build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m6698build());
                return this;
            }

            public Builder setConnections(int i, Connection.Builder builder) {
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var = this.connectionsBuilder_;
                if (g2Var == null) {
                    E();
                    this.connections_.set(i, builder.m6782build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m6782build());
                return this;
            }

            public Builder mergeFrom(Endpoint endpoint) {
                if (endpoint == Endpoint.getDefaultInstance()) {
                    return this;
                }
                if (!endpoint.getId().isEmpty()) {
                    this.id_ = endpoint.id_;
                    z();
                }
                if (!endpoint.getManufacturerName().isEmpty()) {
                    this.manufacturerName_ = endpoint.manufacturerName_;
                    z();
                }
                if (!endpoint.getDescription().isEmpty()) {
                    this.description_ = endpoint.description_;
                    z();
                }
                if (!endpoint.getFriendlyName().isEmpty()) {
                    this.friendlyName_ = endpoint.friendlyName_;
                    z();
                }
                if (endpoint.hasAdditionalAttributes()) {
                    mergeAdditionalAttributes(endpoint.getAdditionalAttributes());
                }
                if (!endpoint.displayCategories_.isEmpty()) {
                    if (this.displayCategories_.isEmpty()) {
                        this.displayCategories_ = endpoint.displayCategories_;
                        this.bitField0_ &= -2;
                    } else {
                        F();
                        this.displayCategories_.addAll(endpoint.displayCategories_);
                    }
                    z();
                }
                if (this.capabilitiesBuilder_ == null) {
                    if (!endpoint.capabilities_.isEmpty()) {
                        if (this.capabilities_.isEmpty()) {
                            this.capabilities_ = endpoint.capabilities_;
                            this.bitField0_ &= -3;
                        } else {
                            C();
                            this.capabilities_.addAll(endpoint.capabilities_);
                        }
                        z();
                    }
                } else if (!endpoint.capabilities_.isEmpty()) {
                    if (this.capabilitiesBuilder_.u()) {
                        this.capabilitiesBuilder_.i();
                        this.capabilitiesBuilder_ = null;
                        this.capabilities_ = endpoint.capabilities_;
                        this.bitField0_ &= -3;
                        this.capabilitiesBuilder_ = k0.alwaysUseFieldBuilders ? I() : null;
                    } else {
                        this.capabilitiesBuilder_.b(endpoint.capabilities_);
                    }
                }
                M().p(endpoint.p0());
                if (this.connectionsBuilder_ == null) {
                    if (!endpoint.connections_.isEmpty()) {
                        if (this.connections_.isEmpty()) {
                            this.connections_ = endpoint.connections_;
                            this.bitField0_ &= -9;
                        } else {
                            E();
                            this.connections_.addAll(endpoint.connections_);
                        }
                        z();
                    }
                } else if (!endpoint.connections_.isEmpty()) {
                    if (this.connectionsBuilder_.u()) {
                        this.connectionsBuilder_.i();
                        this.connectionsBuilder_ = null;
                        this.connections_ = endpoint.connections_;
                        this.bitField0_ &= -9;
                        this.connectionsBuilder_ = k0.alwaysUseFieldBuilders ? J() : null;
                    } else {
                        this.connectionsBuilder_.b(endpoint.connections_);
                    }
                }
                if (endpoint.hasRegistration()) {
                    mergeRegistration(endpoint.getRegistration());
                }
                m6976mergeUnknownFields(endpoint.getUnknownFields());
                z();
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.id_ = StringUtils.EMPTY;
                this.manufacturerName_ = StringUtils.EMPTY;
                this.description_ = StringUtils.EMPTY;
                this.friendlyName_ = StringUtils.EMPTY;
                List list = Collections.EMPTY_LIST;
                this.displayCategories_ = list;
                this.capabilities_ = list;
                this.connections_ = list;
            }

            public Builder addCapabilities(Capability.Builder builder) {
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                if (g2Var == null) {
                    C();
                    this.capabilities_.add(builder.m6698build());
                    z();
                    return this;
                }
                g2Var.f(builder.m6698build());
                return this;
            }

            public Builder addConnections(Connection.Builder builder) {
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var = this.connectionsBuilder_;
                if (g2Var == null) {
                    E();
                    this.connections_.add(builder.m6782build());
                    z();
                    return this;
                }
                g2Var.f(builder.m6782build());
                return this;
            }

            public Builder addCapabilities(int i, Capability.Builder builder) {
                g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                if (g2Var == null) {
                    C();
                    this.capabilities_.add(i, builder.m6698build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m6698build());
                return this;
            }

            public Builder addConnections(int i, Connection.Builder builder) {
                g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var = this.connectionsBuilder_;
                if (g2Var == null) {
                    E();
                    this.connections_.add(i, builder.m6782build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m6782build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6973mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            switch (iL) {
                                case 0:
                                    break;
                                case 10:
                                    this.id_ = kVar.K();
                                    continue;
                                case 18:
                                    this.manufacturerName_ = kVar.K();
                                    continue;
                                case 26:
                                    this.description_ = kVar.K();
                                    continue;
                                case 34:
                                    this.friendlyName_ = kVar.K();
                                    continue;
                                case ut.a.MULC_PAGE_COUNT_ALT /* 42 */:
                                    kVar.C(G().e(), zVar);
                                    continue;
                                case 48:
                                    int iU = kVar.u();
                                    F();
                                    this.displayCategories_.add(Integer.valueOf(iU));
                                    continue;
                                case 50:
                                    int iQ = kVar.q(kVar.D());
                                    while (kVar.e() > 0) {
                                        int iU2 = kVar.u();
                                        F();
                                        this.displayCategories_.add(Integer.valueOf(iU2));
                                    }
                                    kVar.p(iQ);
                                    continue;
                                case 58:
                                    Capability capabilityB = kVar.B(Capability.parser(), zVar);
                                    g2<Capability, Capability.Builder, CapabilityOrBuilder> g2Var = this.capabilitiesBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.capabilities_.add(capabilityB);
                                    } else {
                                        g2Var.f(capabilityB);
                                        continue;
                                    }
                                    break;
                                case 66:
                                    y0 y0VarB = kVar.B(c.defaultEntry.getParserForType(), zVar);
                                    M().m().put((String) y0VarB.n(), (String) y0VarB.p());
                                    continue;
                                case 74:
                                    Connection connectionB = kVar.B(Connection.parser(), zVar);
                                    g2<Connection, Connection.Builder, ConnectionOrBuilder> g2Var2 = this.connectionsBuilder_;
                                    if (g2Var2 == null) {
                                        E();
                                        this.connections_.add(connectionB);
                                    } else {
                                        g2Var2.f(connectionB);
                                        continue;
                                    }
                                    break;
                                case 82:
                                    kVar.C(K().e(), zVar);
                                    continue;
                                default:
                                    if (!super.A(kVar, zVar, iL)) {
                                        break;
                                    }
                                    break;
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private Endpoint(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Endpoint endpoint) {
            return DEFAULT_INSTANCE.m6946toBuilder().mergeFrom(endpoint);
        }

        public static Endpoint parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Endpoint) PARSER.l(byteBuffer, zVar);
        }

        public static Endpoint parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Endpoint parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Endpoint) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Endpoint mo6942getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6944newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6946toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Endpoint() {
            this.memoizedIsInitialized = (byte) -1;
            this.id_ = StringUtils.EMPTY;
            this.manufacturerName_ = StringUtils.EMPTY;
            this.description_ = StringUtils.EMPTY;
            this.friendlyName_ = StringUtils.EMPTY;
            List list = Collections.EMPTY_LIST;
            this.displayCategories_ = list;
            this.capabilities_ = list;
            this.connections_ = list;
        }

        public static Endpoint parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Endpoint) PARSER.b(jVar, zVar);
        }

        public static Endpoint parseFrom(byte[] bArr) throws n0 {
            return (Endpoint) PARSER.a(bArr);
        }

        public static Endpoint parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Endpoint) PARSER.m(bArr, zVar);
        }

        public static Endpoint parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Endpoint parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Endpoint parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Endpoint parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface EndpointOrBuilder extends n1 {
        boolean containsCookie(String str);

        /* synthetic */ List findInitializationErrors();

        AdditionalAttributes getAdditionalAttributes();

        AdditionalAttributesOrBuilder getAdditionalAttributesOrBuilder();

        /* synthetic */ Map getAllFields();

        Capability getCapabilities(int i);

        int getCapabilitiesCount();

        List<Capability> getCapabilitiesList();

        CapabilityOrBuilder getCapabilitiesOrBuilder(int i);

        List<? extends CapabilityOrBuilder> getCapabilitiesOrBuilderList();

        Connection getConnections(int i);

        int getConnectionsCount();

        List<Connection> getConnectionsList();

        ConnectionOrBuilder getConnectionsOrBuilder(int i);

        List<? extends ConnectionOrBuilder> getConnectionsOrBuilderList();

        @Deprecated
        Map<String, String> getCookie();

        int getCookieCount();

        Map<String, String> getCookieMap();

        String getCookieOrDefault(String str, String str2);

        String getCookieOrThrow(String str);

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6942getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6942getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        String getDescription();

        com.google.protobuf.j getDescriptionBytes();

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        Endpoint.DisplayCategory getDisplayCategories(int i);

        int getDisplayCategoriesCount();

        List<Endpoint.DisplayCategory> getDisplayCategoriesList();

        int getDisplayCategoriesValue(int i);

        List<Integer> getDisplayCategoriesValueList();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        String getFriendlyName();

        com.google.protobuf.j getFriendlyNameBytes();

        String getId();

        com.google.protobuf.j getIdBytes();

        /* synthetic */ String getInitializationErrorString();

        String getManufacturerName();

        com.google.protobuf.j getManufacturerNameBytes();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        Registration getRegistration();

        RegistrationOrBuilder getRegistrationOrBuilder();

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        boolean hasAdditionalAttributes();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        boolean hasRegistration();

        /* synthetic */ boolean isInitialized();
    }

    public static final class Properties extends k0 implements PropertiesOrBuilder {
        public static final int NONCONTROLLABLE_FIELD_NUMBER = 4;
        public static final int PROACTIVELYREPORTED_FIELD_NUMBER = 2;
        public static final int RETRIEVABLE_FIELD_NUMBER = 3;
        public static final int SUPPORTED_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private boolean nonControllable_;
        private boolean proactivelyReported_;
        private boolean retrievable_;
        private List<SupportedProperty> supported_;
        private static final Properties DEFAULT_INSTANCE = new Properties();
        private static final y1<Properties> PARSER = new a();

        class a extends com.google.protobuf.c<Properties> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Properties j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Properties.newBuilder();
                try {
                    builderNewBuilder.m7015mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6994buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6994buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6994buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6994buildPartial());
                }
            }
        }

        public static Properties getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6988toBuilder();
        }

        public static Properties parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Properties parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Properties) PARSER.i(byteBuffer);
        }

        public static y1<Properties> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Properties)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Properties properties = (Properties) obj;
            return getSupportedList().equals(properties.getSupportedList()) && getProactivelyReported() == properties.getProactivelyReported() && getRetrievable() == properties.getRetrievable() && getNonControllable() == properties.getNonControllable() && getUnknownFields().equals(properties.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public boolean getNonControllable() {
            return this.nonControllable_;
        }

        public y1<Properties> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public boolean getProactivelyReported() {
            return this.proactivelyReported_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public boolean getRetrievable() {
            return this.retrievable_;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iE = 0;
            for (int i2 = 0; i2 < this.supported_.size(); i2++) {
                iE += com.google.protobuf.m.G(1, this.supported_.get(i2));
            }
            boolean z = this.proactivelyReported_;
            if (z) {
                iE += com.google.protobuf.m.e(2, z);
            }
            boolean z2 = this.retrievable_;
            if (z2) {
                iE += com.google.protobuf.m.e(3, z2);
            }
            boolean z3 = this.nonControllable_;
            if (z3) {
                iE += com.google.protobuf.m.e(4, z3);
            }
            int serializedSize = iE + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public SupportedProperty getSupported(int i) {
            return this.supported_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public int getSupportedCount() {
            return this.supported_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public List<SupportedProperty> getSupportedList() {
            return this.supported_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public SupportedPropertyOrBuilder getSupportedOrBuilder(int i) {
            return this.supported_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public List<? extends SupportedPropertyOrBuilder> getSupportedOrBuilderList() {
            return this.supported_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getSupportedCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getSupportedList().hashCode();
            }
            int iC = (((((((((((((iHashCode * 37) + 2) * 53) + m0.c(getProactivelyReported())) * 37) + 3) * 53) + m0.c(getRetrievable())) * 37) + 4) * 53) + m0.c(getNonControllable())) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iC;
            return iC;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_fieldAccessorTable.d(Properties.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            for (int i = 0; i < this.supported_.size(); i++) {
                mVar.J0(1, this.supported_.get(i));
            }
            boolean z = this.proactivelyReported_;
            if (z) {
                mVar.l0(2, z);
            }
            boolean z2 = this.retrievable_;
            if (z2) {
                mVar.l0(3, z2);
            }
            boolean z3 = this.nonControllable_;
            if (z3) {
                mVar.l0(4, z3);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Properties();
        }

        public static final class Builder extends k0.b<Builder> implements PropertiesOrBuilder {
            private int bitField0_;
            private boolean nonControllable_;
            private boolean proactivelyReported_;
            private boolean retrievable_;
            private g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> supportedBuilder_;
            private List<SupportedProperty> supported_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.supported_ = new ArrayList(this.supported_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> E() {
                if (this.supportedBuilder_ == null) {
                    this.supportedBuilder_ = new g2<>(this.supported_, (this.bitField0_ & 1) != 0, p(), w());
                    this.supported_ = null;
                }
                return this.supportedBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_descriptor;
            }

            public Builder addAllSupported(Iterable<? extends SupportedProperty> iterable) {
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.supported_);
                z();
                return this;
            }

            public Builder addSupported(SupportedProperty supportedProperty) {
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                if (g2Var != null) {
                    g2Var.f(supportedProperty);
                    return this;
                }
                supportedProperty.getClass();
                C();
                this.supported_.add(supportedProperty);
                z();
                return this;
            }

            public SupportedProperty.Builder addSupportedBuilder() {
                return E().d(SupportedProperty.getDefaultInstance());
            }

            public Builder clearNonControllable() {
                this.nonControllable_ = false;
                z();
                return this;
            }

            public Builder clearProactivelyReported() {
                this.proactivelyReported_ = false;
                z();
                return this;
            }

            public Builder clearRetrievable() {
                this.retrievable_ = false;
                z();
                return this;
            }

            public Builder clearSupported() {
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.supported_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public boolean getNonControllable() {
                return this.nonControllable_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public boolean getProactivelyReported() {
                return this.proactivelyReported_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public boolean getRetrievable() {
                return this.retrievable_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public SupportedProperty getSupported(int i) {
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                return g2Var == null ? this.supported_.get(i) : g2Var.o(i);
            }

            public SupportedProperty.Builder getSupportedBuilder(int i) {
                return E().l(i);
            }

            public List<SupportedProperty.Builder> getSupportedBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public int getSupportedCount() {
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                return g2Var == null ? this.supported_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public List<SupportedProperty> getSupportedList() {
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.supported_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public SupportedPropertyOrBuilder getSupportedOrBuilder(int i) {
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                return g2Var == null ? this.supported_.get(i) : (SupportedPropertyOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public List<? extends SupportedPropertyOrBuilder> getSupportedOrBuilderList() {
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.supported_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_fieldAccessorTable.d(Properties.class, Builder.class);
            }

            public Builder removeSupported(int i) {
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.supported_.remove(i);
                z();
                return this;
            }

            public Builder setNonControllable(boolean z) {
                this.nonControllable_ = z;
                z();
                return this;
            }

            public Builder setProactivelyReported(boolean z) {
                this.proactivelyReported_ = z;
                z();
                return this;
            }

            public Builder setRetrievable(boolean z) {
                this.retrievable_ = z;
                z();
                return this;
            }

            public Builder setSupported(int i, SupportedProperty supportedProperty) {
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, supportedProperty);
                    return this;
                }
                supportedProperty.getClass();
                C();
                this.supported_.set(i, supportedProperty);
                z();
                return this;
            }

            private Builder() {
                this.supported_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6990addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Properties m6992build() throws v2 {
                Properties propertiesM6994buildPartial = m6994buildPartial();
                if (propertiesM6994buildPartial.isInitialized()) {
                    return propertiesM6994buildPartial;
                }
                throw com.google.protobuf.a.a.k(propertiesM6994buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Properties m6994buildPartial() {
                Properties properties = new Properties(this);
                int i = this.bitField0_;
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                if (g2Var == null) {
                    if ((i & 1) != 0) {
                        this.supported_ = Collections.unmodifiableList(this.supported_);
                        this.bitField0_ &= -2;
                    }
                    properties.supported_ = this.supported_;
                } else {
                    properties.supported_ = g2Var.g();
                }
                properties.proactivelyReported_ = this.proactivelyReported_;
                properties.retrievable_ = this.retrievable_;
                properties.nonControllable_ = this.nonControllable_;
                y();
                return properties;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7000clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Properties mo6984getDefaultInstanceForType() {
                return Properties.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7020setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7022setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7024setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public SupportedProperty.Builder addSupportedBuilder(int i) {
                return E().c(i, SupportedProperty.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7003clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7018mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.supported_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6998clear() {
                super.clear();
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                if (g2Var == null) {
                    this.supported_ = Collections.EMPTY_LIST;
                } else {
                    this.supported_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                this.proactivelyReported_ = false;
                this.retrievable_ = false;
                this.nonControllable_ = false;
                return this;
            }

            public Builder addSupported(int i, SupportedProperty supportedProperty) {
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                if (g2Var == null) {
                    supportedProperty.getClass();
                    C();
                    this.supported_.add(i, supportedProperty);
                    z();
                    return this;
                }
                g2Var.e(i, supportedProperty);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7009clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7013mergeFrom(h1 h1Var) {
                if (h1Var instanceof Properties) {
                    return mergeFrom((Properties) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setSupported(int i, SupportedProperty.Builder builder) {
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                if (g2Var == null) {
                    C();
                    this.supported_.set(i, builder.m7076build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m7076build());
                return this;
            }

            public Builder mergeFrom(Properties properties) {
                if (properties == Properties.getDefaultInstance()) {
                    return this;
                }
                if (this.supportedBuilder_ == null) {
                    if (!properties.supported_.isEmpty()) {
                        if (this.supported_.isEmpty()) {
                            this.supported_ = properties.supported_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.supported_.addAll(properties.supported_);
                        }
                        z();
                    }
                } else if (!properties.supported_.isEmpty()) {
                    if (this.supportedBuilder_.u()) {
                        this.supportedBuilder_.i();
                        this.supportedBuilder_ = null;
                        this.supported_ = properties.supported_;
                        this.bitField0_ &= -2;
                        this.supportedBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.supportedBuilder_.b(properties.supported_);
                    }
                }
                if (properties.getProactivelyReported()) {
                    setProactivelyReported(properties.getProactivelyReported());
                }
                if (properties.getRetrievable()) {
                    setRetrievable(properties.getRetrievable());
                }
                if (properties.getNonControllable()) {
                    setNonControllable(properties.getNonControllable());
                }
                m7018mergeUnknownFields(properties.getUnknownFields());
                z();
                return this;
            }

            public Builder addSupported(SupportedProperty.Builder builder) {
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                if (g2Var == null) {
                    C();
                    this.supported_.add(builder.m7076build());
                    z();
                    return this;
                }
                g2Var.f(builder.m7076build());
                return this;
            }

            public Builder addSupported(int i, SupportedProperty.Builder builder) {
                g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                if (g2Var == null) {
                    C();
                    this.supported_.add(i, builder.m7076build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m7076build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7015mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    SupportedProperty supportedPropertyB = kVar.B(SupportedProperty.parser(), zVar);
                                    g2<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> g2Var = this.supportedBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.supported_.add(supportedPropertyB);
                                    } else {
                                        g2Var.f(supportedPropertyB);
                                    }
                                } else if (iL == 16) {
                                    this.proactivelyReported_ = kVar.r();
                                } else if (iL == 24) {
                                    this.retrievable_ = kVar.r();
                                } else if (iL != 32) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.nonControllable_ = kVar.r();
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private Properties(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Properties properties) {
            return DEFAULT_INSTANCE.m6988toBuilder().mergeFrom(properties);
        }

        public static Properties parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Properties) PARSER.l(byteBuffer, zVar);
        }

        public static Properties parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Properties parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Properties) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Properties mo6984getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6986newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6988toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Properties() {
            this.memoizedIsInitialized = (byte) -1;
            this.supported_ = Collections.EMPTY_LIST;
        }

        public static Properties parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Properties) PARSER.b(jVar, zVar);
        }

        public static Properties parseFrom(byte[] bArr) throws n0 {
            return (Properties) PARSER.a(bArr);
        }

        public static Properties parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Properties) PARSER.m(bArr, zVar);
        }

        public static Properties parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Properties parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Properties parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Properties parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface PropertiesOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6984getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6984getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        boolean getNonControllable();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        boolean getProactivelyReported();

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        boolean getRetrievable();

        SupportedProperty getSupported(int i);

        int getSupportedCount();

        List<SupportedProperty> getSupportedList();

        SupportedPropertyOrBuilder getSupportedOrBuilder(int i);

        List<? extends SupportedPropertyOrBuilder> getSupportedOrBuilderList();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class Registration extends k0 implements RegistrationOrBuilder {
        public static final int DEVICESERIALNUMBER_FIELD_NUMBER = 1;
        public static final int DEVICETOKEN_FIELD_NUMBER = 3;
        public static final int PRODUCTID_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private volatile Object deviceSerialNumber_;
        private volatile Object deviceToken_;
        private byte memoizedIsInitialized;
        private volatile Object productId_;
        private static final Registration DEFAULT_INSTANCE = new Registration();
        private static final y1<Registration> PARSER = new a();

        class a extends com.google.protobuf.c<Registration> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Registration j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Registration.newBuilder();
                try {
                    builderNewBuilder.m7057mergeFrom(kVar, zVar);
                    return builderNewBuilder.m7036buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m7036buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m7036buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m7036buildPartial());
                }
            }
        }

        public static Registration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7030toBuilder();
        }

        public static Registration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Registration parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Registration) PARSER.i(byteBuffer);
        }

        public static y1<Registration> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Registration)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Registration registration = (Registration) obj;
            return getDeviceSerialNumber().equals(registration.getDeviceSerialNumber()) && getProductId().equals(registration.getProductId()) && getDeviceToken().equals(registration.getDeviceToken()) && getUnknownFields().equals(registration.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
        public String getDeviceSerialNumber() {
            Object obj = this.deviceSerialNumber_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.deviceSerialNumber_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
        public com.google.protobuf.j getDeviceSerialNumberBytes() {
            Object obj = this.deviceSerialNumber_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.deviceSerialNumber_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
        public String getDeviceToken() {
            Object obj = this.deviceToken_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.deviceToken_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
        public com.google.protobuf.j getDeviceTokenBytes() {
            Object obj = this.deviceToken_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.deviceToken_ = jVarQ;
            return jVarQ;
        }

        public y1<Registration> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
        public String getProductId() {
            Object obj = this.productId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.productId_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
        public com.google.protobuf.j getProductIdBytes() {
            Object obj = this.productId_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.productId_ = jVarQ;
            return jVarQ;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = !k0.v(this.deviceSerialNumber_) ? k0.l(1, this.deviceSerialNumber_) : 0;
            if (!k0.v(this.productId_)) {
                iL += k0.l(2, this.productId_);
            }
            if (!k0.v(this.deviceToken_)) {
                iL += k0.l(3, this.deviceToken_);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getDeviceSerialNumber().hashCode()) * 37) + 2) * 53) + getProductId().hashCode()) * 37) + 3) * 53) + getDeviceToken().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_fieldAccessorTable.d(Registration.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (!k0.v(this.deviceSerialNumber_)) {
                k0.J(mVar, 1, this.deviceSerialNumber_);
            }
            if (!k0.v(this.productId_)) {
                k0.J(mVar, 2, this.productId_);
            }
            if (!k0.v(this.deviceToken_)) {
                k0.J(mVar, 3, this.deviceToken_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Registration();
        }

        public static final class Builder extends k0.b<Builder> implements RegistrationOrBuilder {
            private Object deviceSerialNumber_;
            private Object deviceToken_;
            private Object productId_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_descriptor;
            }

            public Builder clearDeviceSerialNumber() {
                this.deviceSerialNumber_ = Registration.getDefaultInstance().getDeviceSerialNumber();
                z();
                return this;
            }

            public Builder clearDeviceToken() {
                this.deviceToken_ = Registration.getDefaultInstance().getDeviceToken();
                z();
                return this;
            }

            public Builder clearProductId() {
                this.productId_ = Registration.getDefaultInstance().getProductId();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
            public String getDeviceSerialNumber() {
                Object obj = this.deviceSerialNumber_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.deviceSerialNumber_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
            public com.google.protobuf.j getDeviceSerialNumberBytes() {
                Object obj = this.deviceSerialNumber_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.deviceSerialNumber_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
            public String getDeviceToken() {
                Object obj = this.deviceToken_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.deviceToken_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
            public com.google.protobuf.j getDeviceTokenBytes() {
                Object obj = this.deviceToken_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.deviceToken_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
            public String getProductId() {
                Object obj = this.productId_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.productId_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
            public com.google.protobuf.j getProductIdBytes() {
                Object obj = this.productId_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.productId_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_fieldAccessorTable.d(Registration.class, Builder.class);
            }

            public Builder setDeviceSerialNumber(String str) {
                str.getClass();
                this.deviceSerialNumber_ = str;
                z();
                return this;
            }

            public Builder setDeviceSerialNumberBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.deviceSerialNumber_ = jVar;
                z();
                return this;
            }

            public Builder setDeviceToken(String str) {
                str.getClass();
                this.deviceToken_ = str;
                z();
                return this;
            }

            public Builder setDeviceTokenBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.deviceToken_ = jVar;
                z();
                return this;
            }

            public Builder setProductId(String str) {
                str.getClass();
                this.productId_ = str;
                z();
                return this;
            }

            public Builder setProductIdBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.productId_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.deviceSerialNumber_ = StringUtils.EMPTY;
                this.productId_ = StringUtils.EMPTY;
                this.deviceToken_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7032addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Registration m7034build() throws v2 {
                Registration registrationM7036buildPartial = m7036buildPartial();
                if (registrationM7036buildPartial.isInitialized()) {
                    return registrationM7036buildPartial;
                }
                throw com.google.protobuf.a.a.k(registrationM7036buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Registration m7036buildPartial() {
                Registration registration = new Registration(this);
                registration.deviceSerialNumber_ = this.deviceSerialNumber_;
                registration.productId_ = this.productId_;
                registration.deviceToken_ = this.deviceToken_;
                y();
                return registration;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7042clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Registration mo7026getDefaultInstanceForType() {
                return Registration.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7062setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7064setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7066setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7045clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7060mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7040clear() {
                super.clear();
                this.deviceSerialNumber_ = StringUtils.EMPTY;
                this.productId_ = StringUtils.EMPTY;
                this.deviceToken_ = StringUtils.EMPTY;
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.deviceSerialNumber_ = StringUtils.EMPTY;
                this.productId_ = StringUtils.EMPTY;
                this.deviceToken_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7051clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7055mergeFrom(h1 h1Var) {
                if (h1Var instanceof Registration) {
                    return mergeFrom((Registration) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(Registration registration) {
                if (registration == Registration.getDefaultInstance()) {
                    return this;
                }
                if (!registration.getDeviceSerialNumber().isEmpty()) {
                    this.deviceSerialNumber_ = registration.deviceSerialNumber_;
                    z();
                }
                if (!registration.getProductId().isEmpty()) {
                    this.productId_ = registration.productId_;
                    z();
                }
                if (!registration.getDeviceToken().isEmpty()) {
                    this.deviceToken_ = registration.deviceToken_;
                    z();
                }
                m7060mergeUnknownFields(registration.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7057mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.deviceSerialNumber_ = kVar.K();
                                } else if (iL == 18) {
                                    this.productId_ = kVar.K();
                                } else if (iL != 26) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.deviceToken_ = kVar.K();
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private Registration(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Registration registration) {
            return DEFAULT_INSTANCE.m7030toBuilder().mergeFrom(registration);
        }

        public static Registration parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Registration) PARSER.l(byteBuffer, zVar);
        }

        public static Registration parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Registration parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Registration) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Registration mo7026getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7028newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7030toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Registration() {
            this.memoizedIsInitialized = (byte) -1;
            this.deviceSerialNumber_ = StringUtils.EMPTY;
            this.productId_ = StringUtils.EMPTY;
            this.deviceToken_ = StringUtils.EMPTY;
        }

        public static Registration parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Registration) PARSER.b(jVar, zVar);
        }

        public static Registration parseFrom(byte[] bArr) throws n0 {
            return (Registration) PARSER.a(bArr);
        }

        public static Registration parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Registration) PARSER.m(bArr, zVar);
        }

        public static Registration parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Registration parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Registration parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Registration parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface RegistrationOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo7026getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo7026getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        String getDeviceSerialNumber();

        com.google.protobuf.j getDeviceSerialNumberBytes();

        String getDeviceToken();

        com.google.protobuf.j getDeviceTokenBytes();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        String getProductId();

        com.google.protobuf.j getProductIdBytes();

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class SupportedProperty extends k0 implements SupportedPropertyOrBuilder {
        public static final int NAME_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private static final SupportedProperty DEFAULT_INSTANCE = new SupportedProperty();
        private static final y1<SupportedProperty> PARSER = new a();

        class a extends com.google.protobuf.c<SupportedProperty> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SupportedProperty j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SupportedProperty.newBuilder();
                try {
                    builderNewBuilder.m7099mergeFrom(kVar, zVar);
                    return builderNewBuilder.m7078buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m7078buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m7078buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m7078buildPartial());
                }
            }
        }

        public static SupportedProperty getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7072toBuilder();
        }

        public static SupportedProperty parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static SupportedProperty parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SupportedProperty) PARSER.i(byteBuffer);
        }

        public static y1<SupportedProperty> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SupportedProperty)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SupportedProperty supportedProperty = (SupportedProperty) obj;
            return getName().equals(supportedProperty.getName()) && getUnknownFields().equals(supportedProperty.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.SupportedPropertyOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.name_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.SupportedPropertyOrBuilder
        public com.google.protobuf.j getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.name_ = jVarQ;
            return jVarQ;
        }

        public y1<SupportedProperty> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (!k0.v(this.name_) ? k0.l(1, this.name_) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iL;
            return iL;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.SupportedPropertyOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.SupportedPropertyOrBuilder
        public final boolean isInitialized() {
            byte b = this.memoizedIsInitialized;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            this.memoizedIsInitialized = (byte) 1;
            return true;
        }

        protected k0.g r() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_fieldAccessorTable.d(SupportedProperty.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (!k0.v(this.name_)) {
                k0.J(mVar, 1, this.name_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new SupportedProperty();
        }

        public static final class Builder extends k0.b<Builder> implements SupportedPropertyOrBuilder {
            private Object name_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_descriptor;
            }

            public Builder clearName() {
                this.name_ = SupportedProperty.getDefaultInstance().getName();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.SupportedPropertyOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.SupportedPropertyOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.name_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.SupportedPropertyOrBuilder
            public com.google.protobuf.j getNameBytes() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.name_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.SupportedPropertyOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_fieldAccessorTable.d(SupportedProperty.class, Builder.class);
            }

            public Builder setName(String str) {
                str.getClass();
                this.name_ = str;
                z();
                return this;
            }

            public Builder setNameBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.name_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.name_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7074addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SupportedProperty m7076build() throws v2 {
                SupportedProperty supportedPropertyM7078buildPartial = m7078buildPartial();
                if (supportedPropertyM7078buildPartial.isInitialized()) {
                    return supportedPropertyM7078buildPartial;
                }
                throw com.google.protobuf.a.a.k(supportedPropertyM7078buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SupportedProperty m7078buildPartial() {
                SupportedProperty supportedProperty = new SupportedProperty(this);
                supportedProperty.name_ = this.name_;
                y();
                return supportedProperty;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7084clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.SupportedPropertyOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SupportedProperty mo7068getDefaultInstanceForType() {
                return SupportedProperty.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7104setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7106setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7108setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7087clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7102mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.name_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7082clear() {
                super.clear();
                this.name_ = StringUtils.EMPTY;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7093clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7097mergeFrom(h1 h1Var) {
                if (h1Var instanceof SupportedProperty) {
                    return mergeFrom((SupportedProperty) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SupportedProperty supportedProperty) {
                if (supportedProperty == SupportedProperty.getDefaultInstance()) {
                    return this;
                }
                if (!supportedProperty.getName().isEmpty()) {
                    this.name_ = supportedProperty.name_;
                    z();
                }
                m7102mergeUnknownFields(supportedProperty.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7099mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL != 10) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.name_ = kVar.K();
                                }
                            }
                            z = true;
                        } catch (n0 e) {
                            throw e.n();
                        }
                    } catch (Throwable th) {
                        z();
                        throw th;
                    }
                }
                z();
                return this;
            }
        }

        private SupportedProperty(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SupportedProperty supportedProperty) {
            return DEFAULT_INSTANCE.m7072toBuilder().mergeFrom(supportedProperty);
        }

        public static SupportedProperty parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SupportedProperty) PARSER.l(byteBuffer, zVar);
        }

        public static SupportedProperty parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static SupportedProperty parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SupportedProperty) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.SupportedPropertyOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SupportedProperty mo7068getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7070newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7072toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SupportedProperty() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = StringUtils.EMPTY;
        }

        public static SupportedProperty parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SupportedProperty) PARSER.b(jVar, zVar);
        }

        public static SupportedProperty parseFrom(byte[] bArr) throws n0 {
            return (SupportedProperty) PARSER.a(bArr);
        }

        public static SupportedProperty parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SupportedProperty) PARSER.m(bArr, zVar);
        }

        public static SupportedProperty parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static SupportedProperty parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static SupportedProperty parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static SupportedProperty parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface SupportedPropertyOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo7068getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo7068getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        String getName();

        com.google.protobuf.j getNameBytes();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        com.google.protobuf.q.b bVar = (com.google.protobuf.q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_fieldAccessorTable = new k0.g(bVar, new String[]{"Id", "ManufacturerName", "Description", "FriendlyName", "AdditionalAttributes", "DisplayCategories", "Capabilities", "Cookie", "Connections", "Registration"});
        com.google.protobuf.q.b bVar2 = (com.google.protobuf.q.b) bVar.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_CookieEntry_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_CookieEntry_fieldAccessorTable = new k0.g(bVar2, new String[]{"Key", "Value"});
        com.google.protobuf.q.b bVar3 = (com.google.protobuf.q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_fieldAccessorTable = new k0.g(bVar3, new String[]{"DeviceSerialNumber", "ProductId", "DeviceToken"});
        com.google.protobuf.q.b bVar4 = (com.google.protobuf.q.b) getDescriptor().j().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_descriptor = bVar4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_fieldAccessorTable = new k0.g(bVar4, new String[]{"Manufacturer", "Model", "SerialNumber", "FirmwareVersion", "SoftwareVersion", "CustomIdentifier"});
        com.google.protobuf.q.b bVar5 = (com.google.protobuf.q.b) getDescriptor().j().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_descriptor = bVar5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_fieldAccessorTable = new k0.g(bVar5, new String[]{"Type", "Interface", "Version", "Properties", "Instance", "CapabilityResources", "AdditionalFields", "Semantics"});
        com.google.protobuf.q.b bVar6 = (com.google.protobuf.q.b) getDescriptor().j().get(4);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_descriptor = bVar6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_fieldAccessorTable = new k0.g(bVar6, new String[]{"Supported", "ProactivelyReported", "Retrievable", "NonControllable"});
        com.google.protobuf.q.b bVar7 = (com.google.protobuf.q.b) getDescriptor().j().get(5);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_descriptor = bVar7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_fieldAccessorTable = new k0.g(bVar7, new String[]{"Name"});
        com.google.protobuf.q.b bVar8 = (com.google.protobuf.q.b) getDescriptor().j().get(6);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_descriptor = bVar8;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_fieldAccessorTable = new k0.g(bVar8, new String[]{"FriendlyNames"});
        com.google.protobuf.q.b bVar9 = (com.google.protobuf.q.b) getDescriptor().j().get(7);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_descriptor = bVar9;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_fieldAccessorTable = new k0.g(bVar9, new String[]{"Type", "MacAddress", "HomeId", "NodeId", "Value"});
        com.google.protobuf.q.b bVar10 = (com.google.protobuf.q.b) getDescriptor().j().get(8);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_descriptor = bVar10;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_fieldAccessorTable = new k0.g(bVar10, new String[]{"Scope"});
        com.google.protobuf.q.b bVar11 = (com.google.protobuf.q.b) getDescriptor().j().get(9);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_descriptor = bVar11;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_fieldAccessorTable = new k0.g(bVar11, new String[]{"Endpoints"});
        com.google.protobuf.q.b bVar12 = (com.google.protobuf.q.b) getDescriptor().j().get(10);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_descriptor = bVar12;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_fieldAccessorTable = new k0.g(bVar12, new String[]{"Endpoints", "Scope"});
        com.google.protobuf.q.b bVar13 = (com.google.protobuf.q.b) getDescriptor().j().get(11);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_descriptor = bVar13;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_fieldAccessorTable = new k0.g(bVar13, new String[]{"Endpoints", "Scope"});
        ScopeOuterClass.getDescriptor();
        Resources.getDescriptor();
        SemanticsOuterClass.getDescriptor();
    }

    private AlexaDiscovery() {
    }

    public static com.google.protobuf.q.h getDescriptor() {
        return descriptor;
    }

    public static void registerAllExtensions(z zVar) {
    }

    public static void registerAllExtensions(x xVar) {
        registerAllExtensions((z) xVar);
    }
}
