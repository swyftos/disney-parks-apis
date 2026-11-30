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

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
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
                    builderNewBuilder.m5660mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5639buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5639buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5639buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5639buildPartial());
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
            return DEFAULT_INSTANCE.m5633toBuilder();
        }

        public static ConnectionDetails parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static ConnectionDetails parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ConnectionDetails) PARSER.i(byteBuffer);
        }

        public static y1<ConnectionDetails> parser() {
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

        protected Object z(k0.h hVar) {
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
            public Builder m5635addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ConnectionDetails m5637build() throws v2 {
                ConnectionDetails connectionDetailsM5639buildPartial = m5639buildPartial();
                if (connectionDetailsM5639buildPartial.isInitialized()) {
                    return connectionDetailsM5639buildPartial;
                }
                throw com.google.protobuf.a.a.k(connectionDetailsM5639buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ConnectionDetails m5639buildPartial() {
                ConnectionDetails connectionDetails = new ConnectionDetails(this);
                connectionDetails.identifier_ = this.identifier_;
                y();
                return connectionDetails;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5645clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.ConnectionDetailsOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ConnectionDetails mo5629getDefaultInstanceForType() {
                return ConnectionDetails.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5665setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5667setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5669setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5648clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5663mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.identifier_ = com.google.protobuf.j.b;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5643clear() {
                super.clear();
                this.identifier_ = com.google.protobuf.j.b;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5654clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5658mergeFrom(h1 h1Var) {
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
                m5663mergeUnknownFields(connectionDetails.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5660mergeFrom(k kVar, z zVar) throws IOException {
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
            return DEFAULT_INSTANCE.m5633toBuilder().mergeFrom(connectionDetails);
        }

        public static ConnectionDetails parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ConnectionDetails) PARSER.l(byteBuffer, zVar);
        }

        public static ConnectionDetails parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static ConnectionDetails parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ConnectionDetails) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.ConnectionDetailsOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ConnectionDetails mo5629getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5631newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5633toBuilder() {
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
            return k0.E(PARSER, inputStream);
        }

        public static ConnectionDetails parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static ConnectionDetails parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static ConnectionDetails parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ConnectionDetailsOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5629getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5629getDefaultInstanceForType() {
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
                    builderNewBuilder.m5702mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5681buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5681buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5681buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5681buildPartial());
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
            return DEFAULT_INSTANCE.m5675toBuilder();
        }

        public static SwitchTransport parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static SwitchTransport parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SwitchTransport) PARSER.i(byteBuffer);
        }

        public static y1<SwitchTransport> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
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

        protected Object z(k0.h hVar) {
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
            public Builder m5677addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SwitchTransport m5679build() throws v2 {
                SwitchTransport switchTransportM5681buildPartial = m5681buildPartial();
                if (switchTransportM5681buildPartial.isInitialized()) {
                    return switchTransportM5681buildPartial;
                }
                throw com.google.protobuf.a.a.k(switchTransportM5681buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SwitchTransport m5681buildPartial() {
                SwitchTransport switchTransport = new SwitchTransport(this);
                switchTransport.newTransport_ = this.newTransport_;
                y();
                return switchTransport;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5687clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.SwitchTransportOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SwitchTransport mo5671getDefaultInstanceForType() {
                return SwitchTransport.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5707setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5709setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5711setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5690clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5705mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.newTransport_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5685clear() {
                super.clear();
                this.newTransport_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5696clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5700mergeFrom(h1 h1Var) {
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
                m5705mergeUnknownFields(switchTransport.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5702mergeFrom(k kVar, z zVar) throws IOException {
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
            return DEFAULT_INSTANCE.m5675toBuilder().mergeFrom(switchTransport);
        }

        public static SwitchTransport parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SwitchTransport) PARSER.l(byteBuffer, zVar);
        }

        public static SwitchTransport parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static SwitchTransport parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SwitchTransport) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.SwitchTransportOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SwitchTransport mo5671getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5673newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5675toBuilder() {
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
            return k0.E(PARSER, inputStream);
        }

        public static SwitchTransport parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static SwitchTransport parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static SwitchTransport parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface SwitchTransportOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5671getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5671getDefaultInstanceForType() {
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
                    builderNewBuilder.m5744mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5723buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5723buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5723buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5723buildPartial());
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
            return DEFAULT_INSTANCE.m5717toBuilder();
        }

        public static UpgradeTransport parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static UpgradeTransport parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (UpgradeTransport) PARSER.i(byteBuffer);
        }

        public static y1<UpgradeTransport> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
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

        protected Object z(k0.h hVar) {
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
            public Builder m5719addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeTransport m5721build() throws v2 {
                UpgradeTransport upgradeTransportM5723buildPartial = m5723buildPartial();
                if (upgradeTransportM5723buildPartial.isInitialized()) {
                    return upgradeTransportM5723buildPartial;
                }
                throw com.google.protobuf.a.a.k(upgradeTransportM5723buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeTransport m5723buildPartial() {
                UpgradeTransport upgradeTransport = new UpgradeTransport(this);
                upgradeTransport.transport_ = this.transport_;
                y();
                return upgradeTransport;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5729clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.UpgradeTransportOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpgradeTransport mo5713getDefaultInstanceForType() {
                return UpgradeTransport.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5749setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5751setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5753setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5732clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5747mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.transport_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5727clear() {
                super.clear();
                this.transport_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5738clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5742mergeFrom(h1 h1Var) {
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
                m5747mergeUnknownFields(upgradeTransport.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5744mergeFrom(k kVar, z zVar) throws IOException {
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
            return DEFAULT_INSTANCE.m5717toBuilder().mergeFrom(upgradeTransport);
        }

        public static UpgradeTransport parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (UpgradeTransport) PARSER.l(byteBuffer, zVar);
        }

        public static UpgradeTransport parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static UpgradeTransport parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (UpgradeTransport) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport.UpgradeTransportOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public UpgradeTransport mo5713getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5715newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5717toBuilder() {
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
            return k0.E(PARSER, inputStream);
        }

        public static UpgradeTransport parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static UpgradeTransport parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static UpgradeTransport parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface UpgradeTransportOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5713getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5713getDefaultInstanceForType() {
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
