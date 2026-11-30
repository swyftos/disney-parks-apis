package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.h1;
import com.google.protobuf.k;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
import com.google.protobuf.m;
import com.google.protobuf.n0;
import com.google.protobuf.n1;
import com.google.protobuf.q;
import com.google.protobuf.v2;
import com.google.protobuf.x;
import com.google.protobuf.x2;
import com.google.protobuf.y1;
import com.google.protobuf.z;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public final class Transport {
    private static q.h descriptor = q.h.q(new String[]{"\n\u000ftransport.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\u001a\fcommon.proto\"'\n\u0011ConnectionDetails\u0012\u0012\n\nidentifier\u0018\u0001 \u0001(\f\"\u0086\u0001\n\u0010UpgradeTransport\u0012r\n\ttransport\u0018\u0001 \u0001(\u000e2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport\"\u0089\u0001\n\u000fSwitchTransport\u0012v\n\rnew_transport\u0018\u0001 \u0001(\u000e2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transportb\u0006proto3"}, new q.h[]{Common.getDescriptor()});
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ConnectionDetails_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ConnectionDetails_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchTransport_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchTransport_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpgradeTransport_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpgradeTransport_fieldAccessorTable;

    public static final class ConnectionDetails extends k0 implements ConnectionDetailsOrBuilder {
        public static final int IDENTIFIER_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private com.google.protobuf.j identifier_;
        private byte memoizedIsInitialized;
        private static final ConnectionDetails DEFAULT_INSTANCE = new ConnectionDetails();
        private static final y1<ConnectionDetails> PARSER = new a();

        class a extends com.google.protobuf.c<ConnectionDetails> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public ConnectionDetails j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = ConnectionDetails.newBuilder();
                try {
                    builderNewBuilder.m6177mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6156buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6156buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6156buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6156buildPartial());
                }
            }
        }

        public static ConnectionDetails getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Transport.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ConnectionDetails_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6150toBuilder();
        }

        public static ConnectionDetails parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static ConnectionDetails parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ConnectionDetails) PARSER.i(byteBuffer);
        }

        public static y1<ConnectionDetails> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ConnectionDetails)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            ConnectionDetails connectionDetails = (ConnectionDetails) obj;
            return getIdentifier().equals(connectionDetails.getIdentifier()) && getUnknownFields().equals(connectionDetails.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.ConnectionDetailsOrBuilder
        public com.google.protobuf.j getIdentifier() {
            return this.identifier_;
        }

        public y1<ConnectionDetails> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iH = (!this.identifier_.isEmpty() ? m.h(1, this.identifier_) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iH;
            return iH;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.ConnectionDetailsOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getIdentifier().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.ConnectionDetailsOrBuilder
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
            return Transport.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ConnectionDetails_fieldAccessorTable.d(ConnectionDetails.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!this.identifier_.isEmpty()) {
                mVar.p0(1, this.identifier_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new ConnectionDetails();
        }

        public static final class Builder extends k0.b<Builder> implements ConnectionDetailsOrBuilder {
            private com.google.protobuf.j identifier_;

            public static final q.b getDescriptor() {
                return Transport.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ConnectionDetails_descriptor;
            }

            public Builder clearIdentifier() {
                this.identifier_ = ConnectionDetails.getDefaultInstance().getIdentifier();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.ConnectionDetailsOrBuilder
            public q.b getDescriptorForType() {
                return Transport.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ConnectionDetails_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.ConnectionDetailsOrBuilder
            public com.google.protobuf.j getIdentifier() {
                return this.identifier_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.ConnectionDetailsOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Transport.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ConnectionDetails_fieldAccessorTable.d(ConnectionDetails.class, Builder.class);
            }

            public Builder setIdentifier(com.google.protobuf.j jVar) {
                jVar.getClass();
                this.identifier_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.identifier_ = com.google.protobuf.j.b;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6152addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ConnectionDetails m6154build() throws v2 {
                ConnectionDetails connectionDetailsM6156buildPartial = m6156buildPartial();
                if (connectionDetailsM6156buildPartial.isInitialized()) {
                    return connectionDetailsM6156buildPartial;
                }
                throw com.google.protobuf.a.a.k(connectionDetailsM6156buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ConnectionDetails m6156buildPartial() {
                ConnectionDetails connectionDetails = new ConnectionDetails(this);
                connectionDetails.identifier_ = this.identifier_;
                y();
                return connectionDetails;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6162clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.ConnectionDetailsOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ConnectionDetails mo6146getDefaultInstanceForType() {
                return ConnectionDetails.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6182setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6184setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6186setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6165clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6180mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.identifier_ = com.google.protobuf.j.b;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6160clear() {
                super.clear();
                this.identifier_ = com.google.protobuf.j.b;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6171clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6175mergeFrom(h1 h1Var) {
                if (h1Var instanceof ConnectionDetails) {
                    return mergeFrom((ConnectionDetails) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(ConnectionDetails connectionDetails) {
                if (connectionDetails == ConnectionDetails.getDefaultInstance()) {
                    return this;
                }
                if (connectionDetails.getIdentifier() != com.google.protobuf.j.b) {
                    setIdentifier(connectionDetails.getIdentifier());
                }
                m6180mergeUnknownFields(connectionDetails.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6177mergeFrom(k kVar, z zVar) throws IOException {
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
                                    this.identifier_ = kVar.s();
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

        private ConnectionDetails(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(ConnectionDetails connectionDetails) {
            return DEFAULT_INSTANCE.m6150toBuilder().mergeFrom(connectionDetails);
        }

        public static ConnectionDetails parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ConnectionDetails) PARSER.l(byteBuffer, zVar);
        }

        public static ConnectionDetails parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static ConnectionDetails parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ConnectionDetails) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.ConnectionDetailsOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ConnectionDetails mo6146getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6148newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6150toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private ConnectionDetails() {
            this.memoizedIsInitialized = (byte) -1;
            this.identifier_ = com.google.protobuf.j.b;
        }

        public static ConnectionDetails parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (ConnectionDetails) PARSER.b(jVar, zVar);
        }

        public static ConnectionDetails parseFrom(byte[] bArr) throws n0 {
            return (ConnectionDetails) PARSER.a(bArr);
        }

        public static ConnectionDetails parseFrom(byte[] bArr, z zVar) throws n0 {
            return (ConnectionDetails) PARSER.m(bArr, zVar);
        }

        public static ConnectionDetails parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static ConnectionDetails parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static ConnectionDetails parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static ConnectionDetails parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface ConnectionDetailsOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6146getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6146getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        com.google.protobuf.j getIdentifier();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class SwitchTransport extends k0 implements SwitchTransportOrBuilder {
        public static final int NEW_TRANSPORT_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int newTransport_;
        private static final SwitchTransport DEFAULT_INSTANCE = new SwitchTransport();
        private static final y1<SwitchTransport> PARSER = new a();

        class a extends com.google.protobuf.c<SwitchTransport> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SwitchTransport j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SwitchTransport.newBuilder();
                try {
                    builderNewBuilder.m6219mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6198buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6198buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6198buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6198buildPartial());
                }
            }
        }

        public static SwitchTransport getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Transport.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchTransport_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6192toBuilder();
        }

        public static SwitchTransport parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static SwitchTransport parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SwitchTransport) PARSER.i(byteBuffer);
        }

        public static y1<SwitchTransport> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SwitchTransport)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SwitchTransport switchTransport = (SwitchTransport) obj;
            return this.newTransport_ == switchTransport.newTransport_ && getUnknownFields().equals(switchTransport.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.SwitchTransportOrBuilder
        public Common.Transport getNewTransport() {
            Common.Transport transportValueOf = Common.Transport.valueOf(this.newTransport_);
            return transportValueOf == null ? Common.Transport.UNRECOGNIZED : transportValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.SwitchTransportOrBuilder
        public int getNewTransportValue() {
            return this.newTransport_;
        }

        public y1<SwitchTransport> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.newTransport_ != Common.Transport.BLUETOOTH_LOW_ENERGY.getNumber() ? m.l(1, this.newTransport_) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iL;
            return iL;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.SwitchTransportOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.newTransport_) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.SwitchTransportOrBuilder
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
            return Transport.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchTransport_fieldAccessorTable.d(SwitchTransport.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.newTransport_ != Common.Transport.BLUETOOTH_LOW_ENERGY.getNumber()) {
                mVar.t0(1, this.newTransport_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new SwitchTransport();
        }

        public static final class Builder extends k0.b<Builder> implements SwitchTransportOrBuilder {
            private int newTransport_;

            public static final q.b getDescriptor() {
                return Transport.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchTransport_descriptor;
            }

            public Builder clearNewTransport() {
                this.newTransport_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.SwitchTransportOrBuilder
            public q.b getDescriptorForType() {
                return Transport.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchTransport_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.SwitchTransportOrBuilder
            public Common.Transport getNewTransport() {
                Common.Transport transportValueOf = Common.Transport.valueOf(this.newTransport_);
                return transportValueOf == null ? Common.Transport.UNRECOGNIZED : transportValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.SwitchTransportOrBuilder
            public int getNewTransportValue() {
                return this.newTransport_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.SwitchTransportOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Transport.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchTransport_fieldAccessorTable.d(SwitchTransport.class, Builder.class);
            }

            public Builder setNewTransport(Common.Transport transport) {
                transport.getClass();
                this.newTransport_ = transport.getNumber();
                z();
                return this;
            }

            public Builder setNewTransportValue(int i) {
                this.newTransport_ = i;
                z();
                return this;
            }

            private Builder() {
                this.newTransport_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6194addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SwitchTransport m6196build() throws v2 {
                SwitchTransport switchTransportM6198buildPartial = m6198buildPartial();
                if (switchTransportM6198buildPartial.isInitialized()) {
                    return switchTransportM6198buildPartial;
                }
                throw com.google.protobuf.a.a.k(switchTransportM6198buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SwitchTransport m6198buildPartial() {
                SwitchTransport switchTransport = new SwitchTransport(this);
                switchTransport.newTransport_ = this.newTransport_;
                y();
                return switchTransport;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6204clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.SwitchTransportOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SwitchTransport mo6188getDefaultInstanceForType() {
                return SwitchTransport.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6224setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6226setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6228setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6207clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6222mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.newTransport_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6202clear() {
                super.clear();
                this.newTransport_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6213clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6217mergeFrom(h1 h1Var) {
                if (h1Var instanceof SwitchTransport) {
                    return mergeFrom((SwitchTransport) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SwitchTransport switchTransport) {
                if (switchTransport == SwitchTransport.getDefaultInstance()) {
                    return this;
                }
                if (switchTransport.newTransport_ != 0) {
                    setNewTransportValue(switchTransport.getNewTransportValue());
                }
                m6222mergeUnknownFields(switchTransport.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6219mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL != 8) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.newTransport_ = kVar.u();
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

        private SwitchTransport(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SwitchTransport switchTransport) {
            return DEFAULT_INSTANCE.m6192toBuilder().mergeFrom(switchTransport);
        }

        public static SwitchTransport parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SwitchTransport) PARSER.l(byteBuffer, zVar);
        }

        public static SwitchTransport parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static SwitchTransport parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SwitchTransport) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.SwitchTransportOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SwitchTransport mo6188getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6190newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6192toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SwitchTransport() {
            this.memoizedIsInitialized = (byte) -1;
            this.newTransport_ = 0;
        }

        public static SwitchTransport parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SwitchTransport) PARSER.b(jVar, zVar);
        }

        public static SwitchTransport parseFrom(byte[] bArr) throws n0 {
            return (SwitchTransport) PARSER.a(bArr);
        }

        public static SwitchTransport parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SwitchTransport) PARSER.m(bArr, zVar);
        }

        public static SwitchTransport parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static SwitchTransport parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static SwitchTransport parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static SwitchTransport parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface SwitchTransportOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6188getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6188getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        Common.Transport getNewTransport();

        int getNewTransportValue();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class UpgradeTransport extends k0 implements UpgradeTransportOrBuilder {
        private static final UpgradeTransport DEFAULT_INSTANCE = new UpgradeTransport();
        private static final y1<UpgradeTransport> PARSER = new a();
        public static final int TRANSPORT_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int transport_;

        class a extends com.google.protobuf.c<UpgradeTransport> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public UpgradeTransport j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = UpgradeTransport.newBuilder();
                try {
                    builderNewBuilder.m6261mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6240buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6240buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6240buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6240buildPartial());
                }
            }
        }

        public static UpgradeTransport getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Transport.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpgradeTransport_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6234toBuilder();
        }

        public static UpgradeTransport parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static UpgradeTransport parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (UpgradeTransport) PARSER.i(byteBuffer);
        }

        public static y1<UpgradeTransport> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpgradeTransport)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            UpgradeTransport upgradeTransport = (UpgradeTransport) obj;
            return this.transport_ == upgradeTransport.transport_ && getUnknownFields().equals(upgradeTransport.getUnknownFields());
        }

        public y1<UpgradeTransport> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.transport_ != Common.Transport.BLUETOOTH_LOW_ENERGY.getNumber() ? m.l(1, this.transport_) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iL;
            return iL;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.UpgradeTransportOrBuilder
        public Common.Transport getTransport() {
            Common.Transport transportValueOf = Common.Transport.valueOf(this.transport_);
            return transportValueOf == null ? Common.Transport.UNRECOGNIZED : transportValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.UpgradeTransportOrBuilder
        public int getTransportValue() {
            return this.transport_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.UpgradeTransportOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.transport_) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.UpgradeTransportOrBuilder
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
            return Transport.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpgradeTransport_fieldAccessorTable.d(UpgradeTransport.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.transport_ != Common.Transport.BLUETOOTH_LOW_ENERGY.getNumber()) {
                mVar.t0(1, this.transport_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new UpgradeTransport();
        }

        public static final class Builder extends k0.b<Builder> implements UpgradeTransportOrBuilder {
            private int transport_;

            public static final q.b getDescriptor() {
                return Transport.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpgradeTransport_descriptor;
            }

            public Builder clearTransport() {
                this.transport_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.UpgradeTransportOrBuilder
            public q.b getDescriptorForType() {
                return Transport.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpgradeTransport_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.UpgradeTransportOrBuilder
            public Common.Transport getTransport() {
                Common.Transport transportValueOf = Common.Transport.valueOf(this.transport_);
                return transportValueOf == null ? Common.Transport.UNRECOGNIZED : transportValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.UpgradeTransportOrBuilder
            public int getTransportValue() {
                return this.transport_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.UpgradeTransportOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Transport.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpgradeTransport_fieldAccessorTable.d(UpgradeTransport.class, Builder.class);
            }

            public Builder setTransport(Common.Transport transport) {
                transport.getClass();
                this.transport_ = transport.getNumber();
                z();
                return this;
            }

            public Builder setTransportValue(int i) {
                this.transport_ = i;
                z();
                return this;
            }

            private Builder() {
                this.transport_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6236addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeTransport m6238build() throws v2 {
                UpgradeTransport upgradeTransportM6240buildPartial = m6240buildPartial();
                if (upgradeTransportM6240buildPartial.isInitialized()) {
                    return upgradeTransportM6240buildPartial;
                }
                throw com.google.protobuf.a.a.k(upgradeTransportM6240buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeTransport m6240buildPartial() {
                UpgradeTransport upgradeTransport = new UpgradeTransport(this);
                upgradeTransport.transport_ = this.transport_;
                y();
                return upgradeTransport;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6246clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.UpgradeTransportOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeTransport mo6230getDefaultInstanceForType() {
                return UpgradeTransport.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6266setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6268setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6270setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6249clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6264mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.transport_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6244clear() {
                super.clear();
                this.transport_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6255clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6259mergeFrom(h1 h1Var) {
                if (h1Var instanceof UpgradeTransport) {
                    return mergeFrom((UpgradeTransport) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(UpgradeTransport upgradeTransport) {
                if (upgradeTransport == UpgradeTransport.getDefaultInstance()) {
                    return this;
                }
                if (upgradeTransport.transport_ != 0) {
                    setTransportValue(upgradeTransport.getTransportValue());
                }
                m6264mergeUnknownFields(upgradeTransport.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6261mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL != 8) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.transport_ = kVar.u();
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

        private UpgradeTransport(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(UpgradeTransport upgradeTransport) {
            return DEFAULT_INSTANCE.m6234toBuilder().mergeFrom(upgradeTransport);
        }

        public static UpgradeTransport parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (UpgradeTransport) PARSER.l(byteBuffer, zVar);
        }

        public static UpgradeTransport parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static UpgradeTransport parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (UpgradeTransport) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.UpgradeTransportOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public UpgradeTransport mo6230getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6232newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6234toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private UpgradeTransport() {
            this.memoizedIsInitialized = (byte) -1;
            this.transport_ = 0;
        }

        public static UpgradeTransport parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (UpgradeTransport) PARSER.b(jVar, zVar);
        }

        public static UpgradeTransport parseFrom(byte[] bArr) throws n0 {
            return (UpgradeTransport) PARSER.a(bArr);
        }

        public static UpgradeTransport parseFrom(byte[] bArr, z zVar) throws n0 {
            return (UpgradeTransport) PARSER.m(bArr, zVar);
        }

        public static UpgradeTransport parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static UpgradeTransport parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static UpgradeTransport parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static UpgradeTransport parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface UpgradeTransportOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6230getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6230getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        Common.Transport getTransport();

        int getTransportValue();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ConnectionDetails_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ConnectionDetails_fieldAccessorTable = new k0.g(bVar, new String[]{"Identifier"});
        q.b bVar2 = (q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpgradeTransport_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpgradeTransport_fieldAccessorTable = new k0.g(bVar2, new String[]{"Transport"});
        q.b bVar3 = (q.b) getDescriptor().j().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchTransport_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SwitchTransport_fieldAccessorTable = new k0.g(bVar3, new String[]{"NewTransport"});
        Common.getDescriptor();
    }

    private Transport() {
    }

    public static q.h getDescriptor() {
        return descriptor;
    }

    public static void registerAllExtensions(z zVar) {
    }

    public static void registerAllExtensions(x xVar) {
        registerAllExtensions((z) xVar);
    }
}
