package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.a1;
import com.google.protobuf.e3;
import com.google.protobuf.g2;
import com.google.protobuf.h1;
import com.google.protobuf.k;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
import com.google.protobuf.m;
import com.google.protobuf.m0;
import com.google.protobuf.n0;
import com.google.protobuf.n1;
import com.google.protobuf.q;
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
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class Metrics {
    private static q.h descriptor = q.h.q(new String[]{"\n\rmetrics.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\"w\n\u000bMetricValue\u0012\u0012\n\baBoolean\u0018\u0001 \u0001(\bH\u0000\u0012\u0011\n\u0007aString\u0018\u0002 \u0001(\tH\u0000\u0012\u0013\n\tanInteger\u0018\u0003 \u0001(\rH\u0000\u0012\u0010\n\u0006aFloat\u0018\u0004 \u0001(\u0002H\u0000\u0012\u0011\n\u0007aDouble\u0018\u0005 \u0001(\u0001H\u0000B\u0007\n\u0005value\"º\u0001\n\fMetricsEvent\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\r\u0012\u0014\n\ftimestamp_hi\u0018\u0002 \u0001(\r\u0012\u0014\n\ftimestamp_lo\u0018\u0003 \u0001(\r\u0012q\n\u0006values\u0018\u0004 \u0003(\u000b2a.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.MetricValue\"\u0081\u0001\n\u000bPushMetrics\u0012r\n\u0006events\u0018\u0001 \u0003(\u000b2b.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.MetricsEvent\"¥\u0001\n\u0010MetricDescriptor\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012n\n\u0004type\u0018\u0002 \u0001(\u000e2`.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.MetricType\u0012\u0013\n\u000bdestination\u0018\u0003 \u0001(\r\"¥\u0002\n\u0010UpdateMetricsMap\u0012|\n\u0003map\u0018\u0001 \u0003(\u000b2o.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.UpdateMetricsMap.MapEntry\u001a\u0092\u0001\n\bMapEntry\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\r\u0012u\n\u0005value\u0018\u0002 \u0001(\u000b2f.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.MetricDescriptor:\u00028\u0001*$\n\nMetricType\u0012\u000b\n\u0007COUNTER\u0010\u0000\u0012\t\n\u0005TIMER\u0010\u0001b\u0006proto3"}, new q.h[0]);
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_MapEntry_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_MapEntry_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_fieldAccessorTable;

    public static final class MetricDescriptor extends k0 implements MetricDescriptorOrBuilder {
        public static final int DESTINATION_FIELD_NUMBER = 3;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int TYPE_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int destination_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private int type_;
        private static final MetricDescriptor DEFAULT_INSTANCE = new MetricDescriptor();
        private static final y1<MetricDescriptor> PARSER = new a();

        class a extends com.google.protobuf.c<MetricDescriptor> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public MetricDescriptor j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = MetricDescriptor.newBuilder();
                try {
                    builderNewBuilder.m4246mergeFrom(kVar, zVar);
                    return builderNewBuilder.m4225buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m4225buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m4225buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m4225buildPartial());
                }
            }
        }

        public static MetricDescriptor getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4219toBuilder();
        }

        public static MetricDescriptor parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static MetricDescriptor parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (MetricDescriptor) PARSER.i(byteBuffer);
        }

        public static y1<MetricDescriptor> parser() {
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
            if (!(obj instanceof MetricDescriptor)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            MetricDescriptor metricDescriptor = (MetricDescriptor) obj;
            return getName().equals(metricDescriptor.getName()) && this.type_ == metricDescriptor.type_ && getDestination() == metricDescriptor.getDestination() && getUnknownFields().equals(metricDescriptor.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
        public int getDestination() {
            return this.destination_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.name_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
        public com.google.protobuf.j getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.name_ = jVarQ;
            return jVarQ;
        }

        public y1<MetricDescriptor> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = !k0.v(this.name_) ? k0.l(1, this.name_) : 0;
            if (this.type_ != MetricType.COUNTER.getNumber()) {
                iL += m.l(2, this.type_);
            }
            int i2 = this.destination_;
            if (i2 != 0) {
                iL += m.X(3, i2);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
        public MetricType getType() {
            MetricType metricTypeValueOf = MetricType.valueOf(this.type_);
            return metricTypeValueOf == null ? MetricType.UNRECOGNIZED : metricTypeValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 37) + 2) * 53) + this.type_) * 37) + 3) * 53) + getDestination()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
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
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_fieldAccessorTable.d(MetricDescriptor.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!k0.v(this.name_)) {
                k0.J(mVar, 1, this.name_);
            }
            if (this.type_ != MetricType.COUNTER.getNumber()) {
                mVar.t0(2, this.type_);
            }
            int i = this.destination_;
            if (i != 0) {
                mVar.Z0(3, i);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new MetricDescriptor();
        }

        public static final class Builder extends k0.b<Builder> implements MetricDescriptorOrBuilder {
            private int destination_;
            private Object name_;
            private int type_;

            public static final q.b getDescriptor() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_descriptor;
            }

            public Builder clearDestination() {
                this.destination_ = 0;
                z();
                return this;
            }

            public Builder clearName() {
                this.name_ = MetricDescriptor.getDefaultInstance().getName();
                z();
                return this;
            }

            public Builder clearType() {
                this.type_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            public q.b getDescriptorForType() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            public int getDestination() {
                return this.destination_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.name_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            public com.google.protobuf.j getNameBytes() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.name_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            public MetricType getType() {
                MetricType metricTypeValueOf = MetricType.valueOf(this.type_);
                return metricTypeValueOf == null ? MetricType.UNRECOGNIZED : metricTypeValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            public int getTypeValue() {
                return this.type_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_fieldAccessorTable.d(MetricDescriptor.class, Builder.class);
            }

            public Builder setDestination(int i) {
                this.destination_ = i;
                z();
                return this;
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

            public Builder setType(MetricType metricType) {
                metricType.getClass();
                this.type_ = metricType.getNumber();
                z();
                return this;
            }

            public Builder setTypeValue(int i) {
                this.type_ = i;
                z();
                return this;
            }

            private Builder() {
                this.name_ = StringUtils.EMPTY;
                this.type_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4221addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricDescriptor m4223build() throws v2 {
                MetricDescriptor metricDescriptorM4225buildPartial = m4225buildPartial();
                if (metricDescriptorM4225buildPartial.isInitialized()) {
                    return metricDescriptorM4225buildPartial;
                }
                throw com.google.protobuf.a.a.k(metricDescriptorM4225buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricDescriptor m4225buildPartial() {
                MetricDescriptor metricDescriptor = new MetricDescriptor(this);
                metricDescriptor.name_ = this.name_;
                metricDescriptor.type_ = this.type_;
                metricDescriptor.destination_ = this.destination_;
                y();
                return metricDescriptor;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4231clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricDescriptor mo4215getDefaultInstanceForType() {
                return MetricDescriptor.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4251setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4253setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4255setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4234clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4249mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4229clear() {
                super.clear();
                this.name_ = StringUtils.EMPTY;
                this.type_ = 0;
                this.destination_ = 0;
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.name_ = StringUtils.EMPTY;
                this.type_ = 0;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4240clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4244mergeFrom(h1 h1Var) {
                if (h1Var instanceof MetricDescriptor) {
                    return mergeFrom((MetricDescriptor) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(MetricDescriptor metricDescriptor) {
                if (metricDescriptor == MetricDescriptor.getDefaultInstance()) {
                    return this;
                }
                if (!metricDescriptor.getName().isEmpty()) {
                    this.name_ = metricDescriptor.name_;
                    z();
                }
                if (metricDescriptor.type_ != 0) {
                    setTypeValue(metricDescriptor.getTypeValue());
                }
                if (metricDescriptor.getDestination() != 0) {
                    setDestination(metricDescriptor.getDestination());
                }
                m4249mergeUnknownFields(metricDescriptor.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4246mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.name_ = kVar.K();
                                } else if (iL == 16) {
                                    this.type_ = kVar.u();
                                } else if (iL != 24) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.destination_ = kVar.M();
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

        private MetricDescriptor(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(MetricDescriptor metricDescriptor) {
            return DEFAULT_INSTANCE.m4219toBuilder().mergeFrom(metricDescriptor);
        }

        public static MetricDescriptor parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (MetricDescriptor) PARSER.l(byteBuffer, zVar);
        }

        public static MetricDescriptor parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static MetricDescriptor parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (MetricDescriptor) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public MetricDescriptor mo4215getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4217newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4219toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private MetricDescriptor() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = StringUtils.EMPTY;
            this.type_ = 0;
        }

        public static MetricDescriptor parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (MetricDescriptor) PARSER.b(jVar, zVar);
        }

        public static MetricDescriptor parseFrom(byte[] bArr) throws n0 {
            return (MetricDescriptor) PARSER.a(bArr);
        }

        public static MetricDescriptor parseFrom(byte[] bArr, z zVar) throws n0 {
            return (MetricDescriptor) PARSER.m(bArr, zVar);
        }

        public static MetricDescriptor parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static MetricDescriptor parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static MetricDescriptor parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static MetricDescriptor parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface MetricDescriptorOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo4215getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo4215getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        int getDestination();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        String getName();

        com.google.protobuf.j getNameBytes();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        MetricType getType();

        int getTypeValue();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public enum MetricType implements m0.c {
        COUNTER(0),
        TIMER(1),
        UNRECOGNIZED(-1);

        public static final int COUNTER_VALUE = 0;
        public static final int TIMER_VALUE = 1;
        private final int value;
        private static final m0.d<MetricType> internalValueMap = new a();
        private static final MetricType[] VALUES = values();

        class a implements m0.d<MetricType> {
            a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public MetricType findValueByNumber(int i) {
                return MetricType.forNumber(i);
            }
        }

        MetricType(int i) {
            this.value = i;
        }

        public static MetricType forNumber(int i) {
            if (i == 0) {
                return COUNTER;
            }
            if (i != 1) {
                return null;
            }
            return TIMER;
        }

        public static final q.e getDescriptor() {
            return (q.e) Metrics.getDescriptor().i().get(0);
        }

        public static m0.d<MetricType> internalGetValueMap() {
            return internalValueMap;
        }

        public final q.e getDescriptorForType() {
            return getDescriptor();
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        public final q.f getValueDescriptor() {
            if (this != UNRECOGNIZED) {
                return (q.f) getDescriptor().j().get(ordinal());
            }
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
        }

        @Deprecated
        public static MetricType valueOf(int i) {
            return forNumber(i);
        }

        public static MetricType valueOf(q.f fVar) {
            if (fVar.g() == getDescriptor()) {
                if (fVar.f() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[fVar.f()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public static final class MetricValue extends k0 implements MetricValueOrBuilder {
        public static final int ABOOLEAN_FIELD_NUMBER = 1;
        public static final int ADOUBLE_FIELD_NUMBER = 5;
        public static final int AFLOAT_FIELD_NUMBER = 4;
        public static final int ANINTEGER_FIELD_NUMBER = 3;
        public static final int ASTRING_FIELD_NUMBER = 2;
        private static final MetricValue DEFAULT_INSTANCE = new MetricValue();
        private static final y1<MetricValue> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int valueCase_;
        private Object value_;

        public enum ValueCase implements m0.c {
            ABOOLEAN(1),
            ASTRING(2),
            ANINTEGER(3),
            AFLOAT(4),
            ADOUBLE(5),
            VALUE_NOT_SET(0);

            private final int value;

            ValueCase(int i) {
                this.value = i;
            }

            public static ValueCase forNumber(int i) {
                if (i == 0) {
                    return VALUE_NOT_SET;
                }
                if (i == 1) {
                    return ABOOLEAN;
                }
                if (i == 2) {
                    return ASTRING;
                }
                if (i == 3) {
                    return ANINTEGER;
                }
                if (i == 4) {
                    return AFLOAT;
                }
                if (i != 5) {
                    return null;
                }
                return ADOUBLE;
            }

            public int getNumber() {
                return this.value;
            }

            @Deprecated
            public static ValueCase valueOf(int i) {
                return forNumber(i);
            }
        }

        class a extends com.google.protobuf.c<MetricValue> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public MetricValue j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = MetricValue.newBuilder();
                try {
                    builderNewBuilder.m4288mergeFrom(kVar, zVar);
                    return builderNewBuilder.m4267buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m4267buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m4267buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m4267buildPartial());
                }
            }
        }

        public static MetricValue getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4261toBuilder();
        }

        public static MetricValue parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static MetricValue parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (MetricValue) PARSER.i(byteBuffer);
        }

        public static y1<MetricValue> parser() {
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
            if (!(obj instanceof MetricValue)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            MetricValue metricValue = (MetricValue) obj;
            if (!getValueCase().equals(metricValue.getValueCase())) {
                return false;
            }
            int i = this.valueCase_;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5 && Double.doubleToLongBits(getADouble()) != Double.doubleToLongBits(metricValue.getADouble())) {
                                return false;
                            }
                        } else if (Float.floatToIntBits(getAFloat()) != Float.floatToIntBits(metricValue.getAFloat())) {
                            return false;
                        }
                    } else if (getAnInteger() != metricValue.getAnInteger()) {
                        return false;
                    }
                } else if (!getAString().equals(metricValue.getAString())) {
                    return false;
                }
            } else if (getABoolean() != metricValue.getABoolean()) {
                return false;
            }
            return getUnknownFields().equals(metricValue.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public boolean getABoolean() {
            if (this.valueCase_ == 1) {
                return ((Boolean) this.value_).booleanValue();
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public double getADouble() {
            if (this.valueCase_ == 5) {
                return ((Double) this.value_).doubleValue();
            }
            return 0.0d;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public float getAFloat() {
            if (this.valueCase_ == 4) {
                return ((Float) this.value_).floatValue();
            }
            return 0.0f;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public String getAString() {
            Object obj = this.valueCase_ == 2 ? this.value_ : StringUtils.EMPTY;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            if (this.valueCase_ == 2) {
                this.value_ = strM;
            }
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public com.google.protobuf.j getAStringBytes() {
            Object obj = this.valueCase_ == 2 ? this.value_ : StringUtils.EMPTY;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            if (this.valueCase_ == 2) {
                this.value_ = jVarQ;
            }
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public int getAnInteger() {
            if (this.valueCase_ == 3) {
                return ((Integer) this.value_).intValue();
            }
            return 0;
        }

        public y1<MetricValue> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iE = this.valueCase_ == 1 ? m.e(1, ((Boolean) this.value_).booleanValue()) : 0;
            if (this.valueCase_ == 2) {
                iE += k0.l(2, this.value_);
            }
            if (this.valueCase_ == 3) {
                iE += m.X(3, ((Integer) this.value_).intValue());
            }
            if (this.valueCase_ == 4) {
                iE += m.r(4, ((Float) this.value_).floatValue());
            }
            if (this.valueCase_ == 5) {
                iE += m.j(5, ((Double) this.value_).doubleValue());
            }
            int serializedSize = iE + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public ValueCase getValueCase() {
            return ValueCase.forNumber(this.valueCase_);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public boolean hasABoolean() {
            return this.valueCase_ == 1;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public boolean hasADouble() {
            return this.valueCase_ == 5;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public boolean hasAFloat() {
            return this.valueCase_ == 4;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public boolean hasAString() {
            return this.valueCase_ == 2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public boolean hasAnInteger() {
            return this.valueCase_ == 3;
        }

        public int hashCode() {
            int i;
            int iC;
            int i2 = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            int i3 = this.valueCase_;
            if (i3 == 1) {
                i = ((iHashCode * 37) + 1) * 53;
                iC = m0.c(getABoolean());
            } else if (i3 == 2) {
                i = ((iHashCode * 37) + 2) * 53;
                iC = getAString().hashCode();
            } else if (i3 == 3) {
                i = ((iHashCode * 37) + 3) * 53;
                iC = getAnInteger();
            } else {
                if (i3 != 4) {
                    if (i3 == 5) {
                        i = ((iHashCode * 37) + 5) * 53;
                        iC = m0.h(Double.doubleToLongBits(getADouble()));
                    }
                    int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                    ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
                    return iHashCode2;
                }
                i = ((iHashCode * 37) + 4) * 53;
                iC = Float.floatToIntBits(getAFloat());
            }
            iHashCode = i + iC;
            int iHashCode3 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode3;
            return iHashCode3;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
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
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_fieldAccessorTable.d(MetricValue.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.valueCase_ == 1) {
                mVar.l0(1, ((Boolean) this.value_).booleanValue());
            }
            if (this.valueCase_ == 2) {
                k0.J(mVar, 2, this.value_);
            }
            if (this.valueCase_ == 3) {
                mVar.Z0(3, ((Integer) this.value_).intValue());
            }
            if (this.valueCase_ == 4) {
                mVar.z0(4, ((Float) this.value_).floatValue());
            }
            if (this.valueCase_ == 5) {
                mVar.r0(5, ((Double) this.value_).doubleValue());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new MetricValue();
        }

        public static final class Builder extends k0.b<Builder> implements MetricValueOrBuilder {
            private int valueCase_;
            private Object value_;

            public static final q.b getDescriptor() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_descriptor;
            }

            public Builder clearABoolean() {
                if (this.valueCase_ == 1) {
                    this.valueCase_ = 0;
                    this.value_ = null;
                    z();
                }
                return this;
            }

            public Builder clearADouble() {
                if (this.valueCase_ == 5) {
                    this.valueCase_ = 0;
                    this.value_ = null;
                    z();
                }
                return this;
            }

            public Builder clearAFloat() {
                if (this.valueCase_ == 4) {
                    this.valueCase_ = 0;
                    this.value_ = null;
                    z();
                }
                return this;
            }

            public Builder clearAString() {
                if (this.valueCase_ == 2) {
                    this.valueCase_ = 0;
                    this.value_ = null;
                    z();
                }
                return this;
            }

            public Builder clearAnInteger() {
                if (this.valueCase_ == 3) {
                    this.valueCase_ = 0;
                    this.value_ = null;
                    z();
                }
                return this;
            }

            public Builder clearValue() {
                this.valueCase_ = 0;
                this.value_ = null;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public boolean getABoolean() {
                if (this.valueCase_ == 1) {
                    return ((Boolean) this.value_).booleanValue();
                }
                return false;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public double getADouble() {
                if (this.valueCase_ == 5) {
                    return ((Double) this.value_).doubleValue();
                }
                return 0.0d;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public float getAFloat() {
                if (this.valueCase_ == 4) {
                    return ((Float) this.value_).floatValue();
                }
                return 0.0f;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public String getAString() {
                Object obj = this.valueCase_ == 2 ? this.value_ : StringUtils.EMPTY;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                if (this.valueCase_ == 2) {
                    this.value_ = strM;
                }
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public com.google.protobuf.j getAStringBytes() {
                Object obj = this.valueCase_ == 2 ? this.value_ : StringUtils.EMPTY;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                if (this.valueCase_ == 2) {
                    this.value_ = jVarQ;
                }
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public int getAnInteger() {
                if (this.valueCase_ == 3) {
                    return ((Integer) this.value_).intValue();
                }
                return 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public q.b getDescriptorForType() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public ValueCase getValueCase() {
                return ValueCase.forNumber(this.valueCase_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public boolean hasABoolean() {
                return this.valueCase_ == 1;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public boolean hasADouble() {
                return this.valueCase_ == 5;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public boolean hasAFloat() {
                return this.valueCase_ == 4;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public boolean hasAString() {
                return this.valueCase_ == 2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public boolean hasAnInteger() {
                return this.valueCase_ == 3;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_fieldAccessorTable.d(MetricValue.class, Builder.class);
            }

            public Builder setABoolean(boolean z) {
                this.valueCase_ = 1;
                this.value_ = Boolean.valueOf(z);
                z();
                return this;
            }

            public Builder setADouble(double d) {
                this.valueCase_ = 5;
                this.value_ = Double.valueOf(d);
                z();
                return this;
            }

            public Builder setAFloat(float f) {
                this.valueCase_ = 4;
                this.value_ = Float.valueOf(f);
                z();
                return this;
            }

            public Builder setAString(String str) {
                str.getClass();
                this.valueCase_ = 2;
                this.value_ = str;
                z();
                return this;
            }

            public Builder setAStringBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.valueCase_ = 2;
                this.value_ = jVar;
                z();
                return this;
            }

            public Builder setAnInteger(int i) {
                this.valueCase_ = 3;
                this.value_ = Integer.valueOf(i);
                z();
                return this;
            }

            private Builder() {
                this.valueCase_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4263addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricValue m4265build() throws v2 {
                MetricValue metricValueM4267buildPartial = m4267buildPartial();
                if (metricValueM4267buildPartial.isInitialized()) {
                    return metricValueM4267buildPartial;
                }
                throw com.google.protobuf.a.a.k(metricValueM4267buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricValue m4267buildPartial() {
                MetricValue metricValue = new MetricValue(this);
                if (this.valueCase_ == 1) {
                    metricValue.value_ = this.value_;
                }
                if (this.valueCase_ == 2) {
                    metricValue.value_ = this.value_;
                }
                if (this.valueCase_ == 3) {
                    metricValue.value_ = this.value_;
                }
                if (this.valueCase_ == 4) {
                    metricValue.value_ = this.value_;
                }
                if (this.valueCase_ == 5) {
                    metricValue.value_ = this.value_;
                }
                metricValue.valueCase_ = this.valueCase_;
                y();
                return metricValue;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4273clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricValue mo4257getDefaultInstanceForType() {
                return MetricValue.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4293setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4295setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4297setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4276clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4291mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.valueCase_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4271clear() {
                super.clear();
                this.valueCase_ = 0;
                this.value_ = null;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4282clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4286mergeFrom(h1 h1Var) {
                if (h1Var instanceof MetricValue) {
                    return mergeFrom((MetricValue) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(MetricValue metricValue) {
                if (metricValue == MetricValue.getDefaultInstance()) {
                    return this;
                }
                int i = a.$SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Metrics$MetricValue$ValueCase[metricValue.getValueCase().ordinal()];
                if (i == 1) {
                    setABoolean(metricValue.getABoolean());
                } else if (i == 2) {
                    this.valueCase_ = 2;
                    this.value_ = metricValue.value_;
                    z();
                } else if (i == 3) {
                    setAnInteger(metricValue.getAnInteger());
                } else if (i == 4) {
                    setAFloat(metricValue.getAFloat());
                } else if (i == 5) {
                    setADouble(metricValue.getADouble());
                }
                m4291mergeUnknownFields(metricValue.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4288mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.value_ = Boolean.valueOf(kVar.r());
                                    this.valueCase_ = 1;
                                } else if (iL == 18) {
                                    String strK = kVar.K();
                                    this.valueCase_ = 2;
                                    this.value_ = strK;
                                } else if (iL == 24) {
                                    this.value_ = Integer.valueOf(kVar.M());
                                    this.valueCase_ = 3;
                                } else if (iL == 37) {
                                    this.value_ = Float.valueOf(kVar.x());
                                    this.valueCase_ = 4;
                                } else if (iL != 41) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.value_ = Double.valueOf(kVar.t());
                                    this.valueCase_ = 5;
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

        private MetricValue(k0.b<?> bVar) {
            super(bVar);
            this.valueCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(MetricValue metricValue) {
            return DEFAULT_INSTANCE.m4261toBuilder().mergeFrom(metricValue);
        }

        public static MetricValue parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (MetricValue) PARSER.l(byteBuffer, zVar);
        }

        public static MetricValue parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static MetricValue parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (MetricValue) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public MetricValue mo4257getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4259newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4261toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        public static MetricValue parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (MetricValue) PARSER.b(jVar, zVar);
        }

        private MetricValue() {
            this.valueCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static MetricValue parseFrom(byte[] bArr) throws n0 {
            return (MetricValue) PARSER.a(bArr);
        }

        public static MetricValue parseFrom(byte[] bArr, z zVar) throws n0 {
            return (MetricValue) PARSER.m(bArr, zVar);
        }

        public static MetricValue parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static MetricValue parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static MetricValue parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static MetricValue parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface MetricValueOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        boolean getABoolean();

        double getADouble();

        float getAFloat();

        String getAString();

        com.google.protobuf.j getAStringBytes();

        /* synthetic */ Map getAllFields();

        int getAnInteger();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo4257getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo4257getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        MetricValue.ValueCase getValueCase();

        boolean hasABoolean();

        boolean hasADouble();

        boolean hasAFloat();

        boolean hasAString();

        boolean hasAnInteger();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class MetricsEvent extends k0 implements MetricsEventOrBuilder {
        public static final int KEY_FIELD_NUMBER = 1;
        public static final int TIMESTAMP_HI_FIELD_NUMBER = 2;
        public static final int TIMESTAMP_LO_FIELD_NUMBER = 3;
        public static final int VALUES_FIELD_NUMBER = 4;
        private static final long serialVersionUID = 0;
        private int key_;
        private byte memoizedIsInitialized;
        private int timestampHi_;
        private int timestampLo_;
        private List<MetricValue> values_;
        private static final MetricsEvent DEFAULT_INSTANCE = new MetricsEvent();
        private static final y1<MetricsEvent> PARSER = new a();

        class a extends com.google.protobuf.c<MetricsEvent> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public MetricsEvent j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = MetricsEvent.newBuilder();
                try {
                    builderNewBuilder.m4330mergeFrom(kVar, zVar);
                    return builderNewBuilder.m4309buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m4309buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m4309buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m4309buildPartial());
                }
            }
        }

        public static MetricsEvent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4303toBuilder();
        }

        public static MetricsEvent parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static MetricsEvent parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (MetricsEvent) PARSER.i(byteBuffer);
        }

        public static y1<MetricsEvent> parser() {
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
            if (!(obj instanceof MetricsEvent)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            MetricsEvent metricsEvent = (MetricsEvent) obj;
            return getKey() == metricsEvent.getKey() && getTimestampHi() == metricsEvent.getTimestampHi() && getTimestampLo() == metricsEvent.getTimestampLo() && getValuesList().equals(metricsEvent.getValuesList()) && getUnknownFields().equals(metricsEvent.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        public int getKey() {
            return this.key_;
        }

        public y1<MetricsEvent> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.key_;
            int iX = i2 != 0 ? m.X(1, i2) : 0;
            int i3 = this.timestampHi_;
            if (i3 != 0) {
                iX += m.X(2, i3);
            }
            int i4 = this.timestampLo_;
            if (i4 != 0) {
                iX += m.X(3, i4);
            }
            for (int i5 = 0; i5 < this.values_.size(); i5++) {
                iX += m.G(4, this.values_.get(i5));
            }
            int serializedSize = iX + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        public int getTimestampHi() {
            return this.timestampHi_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        public int getTimestampLo() {
            return this.timestampLo_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        public MetricValue getValues(int i) {
            return this.values_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        public int getValuesCount() {
            return this.values_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        public List<MetricValue> getValuesList() {
            return this.values_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        public MetricValueOrBuilder getValuesOrBuilder(int i) {
            return this.values_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        public List<? extends MetricValueOrBuilder> getValuesOrBuilderList() {
            return this.values_;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getKey()) * 37) + 2) * 53) + getTimestampHi()) * 37) + 3) * 53) + getTimestampLo();
            if (getValuesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + getValuesList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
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
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_fieldAccessorTable.d(MetricsEvent.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.key_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            int i2 = this.timestampHi_;
            if (i2 != 0) {
                mVar.Z0(2, i2);
            }
            int i3 = this.timestampLo_;
            if (i3 != 0) {
                mVar.Z0(3, i3);
            }
            for (int i4 = 0; i4 < this.values_.size(); i4++) {
                mVar.J0(4, this.values_.get(i4));
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new MetricsEvent();
        }

        public static final class Builder extends k0.b<Builder> implements MetricsEventOrBuilder {
            private int bitField0_;
            private int key_;
            private int timestampHi_;
            private int timestampLo_;
            private g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> valuesBuilder_;
            private List<MetricValue> values_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.values_ = new ArrayList(this.values_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> E() {
                if (this.valuesBuilder_ == null) {
                    this.valuesBuilder_ = new g2<>(this.values_, (this.bitField0_ & 1) != 0, p(), w());
                    this.values_ = null;
                }
                return this.valuesBuilder_;
            }

            public static final q.b getDescriptor() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_descriptor;
            }

            public Builder addAllValues(Iterable<? extends MetricValue> iterable) {
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.values_);
                z();
                return this;
            }

            public Builder addValues(MetricValue metricValue) {
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                if (g2Var != null) {
                    g2Var.f(metricValue);
                    return this;
                }
                metricValue.getClass();
                C();
                this.values_.add(metricValue);
                z();
                return this;
            }

            public MetricValue.Builder addValuesBuilder() {
                return E().d(MetricValue.getDefaultInstance());
            }

            public Builder clearKey() {
                this.key_ = 0;
                z();
                return this;
            }

            public Builder clearTimestampHi() {
                this.timestampHi_ = 0;
                z();
                return this;
            }

            public Builder clearTimestampLo() {
                this.timestampLo_ = 0;
                z();
                return this;
            }

            public Builder clearValues() {
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.values_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public q.b getDescriptorForType() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public int getKey() {
                return this.key_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public int getTimestampHi() {
                return this.timestampHi_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public int getTimestampLo() {
                return this.timestampLo_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public MetricValue getValues(int i) {
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                return g2Var == null ? this.values_.get(i) : g2Var.o(i);
            }

            public MetricValue.Builder getValuesBuilder(int i) {
                return E().l(i);
            }

            public List<MetricValue.Builder> getValuesBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public int getValuesCount() {
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                return g2Var == null ? this.values_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public List<MetricValue> getValuesList() {
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.values_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public MetricValueOrBuilder getValuesOrBuilder(int i) {
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                return g2Var == null ? this.values_.get(i) : (MetricValueOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public List<? extends MetricValueOrBuilder> getValuesOrBuilderList() {
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.values_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_fieldAccessorTable.d(MetricsEvent.class, Builder.class);
            }

            public Builder removeValues(int i) {
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.values_.remove(i);
                z();
                return this;
            }

            public Builder setKey(int i) {
                this.key_ = i;
                z();
                return this;
            }

            public Builder setTimestampHi(int i) {
                this.timestampHi_ = i;
                z();
                return this;
            }

            public Builder setTimestampLo(int i) {
                this.timestampLo_ = i;
                z();
                return this;
            }

            public Builder setValues(int i, MetricValue metricValue) {
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, metricValue);
                    return this;
                }
                metricValue.getClass();
                C();
                this.values_.set(i, metricValue);
                z();
                return this;
            }

            private Builder() {
                this.values_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4305addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricsEvent m4307build() throws v2 {
                MetricsEvent metricsEventM4309buildPartial = m4309buildPartial();
                if (metricsEventM4309buildPartial.isInitialized()) {
                    return metricsEventM4309buildPartial;
                }
                throw com.google.protobuf.a.a.k(metricsEventM4309buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricsEvent m4309buildPartial() {
                MetricsEvent metricsEvent = new MetricsEvent(this);
                metricsEvent.key_ = this.key_;
                metricsEvent.timestampHi_ = this.timestampHi_;
                metricsEvent.timestampLo_ = this.timestampLo_;
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                if (g2Var == null) {
                    if ((this.bitField0_ & 1) != 0) {
                        this.values_ = Collections.unmodifiableList(this.values_);
                        this.bitField0_ &= -2;
                    }
                    metricsEvent.values_ = this.values_;
                } else {
                    metricsEvent.values_ = g2Var.g();
                }
                y();
                return metricsEvent;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4315clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricsEvent mo4299getDefaultInstanceForType() {
                return MetricsEvent.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4335setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4337setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4339setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public MetricValue.Builder addValuesBuilder(int i) {
                return E().c(i, MetricValue.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4318clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4333mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.values_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4313clear() {
                super.clear();
                this.key_ = 0;
                this.timestampHi_ = 0;
                this.timestampLo_ = 0;
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                if (g2Var == null) {
                    this.values_ = Collections.EMPTY_LIST;
                } else {
                    this.values_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                return this;
            }

            public Builder addValues(int i, MetricValue metricValue) {
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                if (g2Var == null) {
                    metricValue.getClass();
                    C();
                    this.values_.add(i, metricValue);
                    z();
                    return this;
                }
                g2Var.e(i, metricValue);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4324clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4328mergeFrom(h1 h1Var) {
                if (h1Var instanceof MetricsEvent) {
                    return mergeFrom((MetricsEvent) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setValues(int i, MetricValue.Builder builder) {
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                if (g2Var == null) {
                    C();
                    this.values_.set(i, builder.m4265build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m4265build());
                return this;
            }

            public Builder mergeFrom(MetricsEvent metricsEvent) {
                if (metricsEvent == MetricsEvent.getDefaultInstance()) {
                    return this;
                }
                if (metricsEvent.getKey() != 0) {
                    setKey(metricsEvent.getKey());
                }
                if (metricsEvent.getTimestampHi() != 0) {
                    setTimestampHi(metricsEvent.getTimestampHi());
                }
                if (metricsEvent.getTimestampLo() != 0) {
                    setTimestampLo(metricsEvent.getTimestampLo());
                }
                if (this.valuesBuilder_ == null) {
                    if (!metricsEvent.values_.isEmpty()) {
                        if (this.values_.isEmpty()) {
                            this.values_ = metricsEvent.values_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.values_.addAll(metricsEvent.values_);
                        }
                        z();
                    }
                } else if (!metricsEvent.values_.isEmpty()) {
                    if (this.valuesBuilder_.u()) {
                        this.valuesBuilder_.i();
                        this.valuesBuilder_ = null;
                        this.values_ = metricsEvent.values_;
                        this.bitField0_ &= -2;
                        this.valuesBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.valuesBuilder_.b(metricsEvent.values_);
                    }
                }
                m4333mergeUnknownFields(metricsEvent.getUnknownFields());
                z();
                return this;
            }

            public Builder addValues(MetricValue.Builder builder) {
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                if (g2Var == null) {
                    C();
                    this.values_.add(builder.m4265build());
                    z();
                    return this;
                }
                g2Var.f(builder.m4265build());
                return this;
            }

            public Builder addValues(int i, MetricValue.Builder builder) {
                g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                if (g2Var == null) {
                    C();
                    this.values_.add(i, builder.m4265build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m4265build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4330mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.key_ = kVar.M();
                                } else if (iL == 16) {
                                    this.timestampHi_ = kVar.M();
                                } else if (iL == 24) {
                                    this.timestampLo_ = kVar.M();
                                } else if (iL != 34) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    MetricValue metricValueB = kVar.B(MetricValue.parser(), zVar);
                                    g2<MetricValue, MetricValue.Builder, MetricValueOrBuilder> g2Var = this.valuesBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.values_.add(metricValueB);
                                    } else {
                                        g2Var.f(metricValueB);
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

        private MetricsEvent(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(MetricsEvent metricsEvent) {
            return DEFAULT_INSTANCE.m4303toBuilder().mergeFrom(metricsEvent);
        }

        public static MetricsEvent parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (MetricsEvent) PARSER.l(byteBuffer, zVar);
        }

        public static MetricsEvent parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static MetricsEvent parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (MetricsEvent) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public MetricsEvent mo4299getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4301newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4303toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private MetricsEvent() {
            this.memoizedIsInitialized = (byte) -1;
            this.values_ = Collections.EMPTY_LIST;
        }

        public static MetricsEvent parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (MetricsEvent) PARSER.b(jVar, zVar);
        }

        public static MetricsEvent parseFrom(byte[] bArr) throws n0 {
            return (MetricsEvent) PARSER.a(bArr);
        }

        public static MetricsEvent parseFrom(byte[] bArr, z zVar) throws n0 {
            return (MetricsEvent) PARSER.m(bArr, zVar);
        }

        public static MetricsEvent parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static MetricsEvent parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static MetricsEvent parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static MetricsEvent parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface MetricsEventOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo4299getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo4299getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        int getKey();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        int getTimestampHi();

        int getTimestampLo();

        /* synthetic */ x2 getUnknownFields();

        MetricValue getValues(int i);

        int getValuesCount();

        List<MetricValue> getValuesList();

        MetricValueOrBuilder getValuesOrBuilder(int i);

        List<? extends MetricValueOrBuilder> getValuesOrBuilderList();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class PushMetrics extends k0 implements PushMetricsOrBuilder {
        public static final int EVENTS_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private List<MetricsEvent> events_;
        private byte memoizedIsInitialized;
        private static final PushMetrics DEFAULT_INSTANCE = new PushMetrics();
        private static final y1<PushMetrics> PARSER = new a();

        class a extends com.google.protobuf.c<PushMetrics> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public PushMetrics j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = PushMetrics.newBuilder();
                try {
                    builderNewBuilder.m4372mergeFrom(kVar, zVar);
                    return builderNewBuilder.m4351buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m4351buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m4351buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m4351buildPartial());
                }
            }
        }

        public static PushMetrics getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4345toBuilder();
        }

        public static PushMetrics parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static PushMetrics parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (PushMetrics) PARSER.i(byteBuffer);
        }

        public static y1<PushMetrics> parser() {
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
            if (!(obj instanceof PushMetrics)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            PushMetrics pushMetrics = (PushMetrics) obj;
            return getEventsList().equals(pushMetrics.getEventsList()) && getUnknownFields().equals(pushMetrics.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
        public MetricsEvent getEvents(int i) {
            return this.events_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
        public int getEventsCount() {
            return this.events_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
        public List<MetricsEvent> getEventsList() {
            return this.events_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
        public MetricsEventOrBuilder getEventsOrBuilder(int i) {
            return this.events_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
        public List<? extends MetricsEventOrBuilder> getEventsOrBuilderList() {
            return this.events_;
        }

        public y1<PushMetrics> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = 0;
            for (int i2 = 0; i2 < this.events_.size(); i2++) {
                iG += m.G(1, this.events_.get(i2));
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getEventsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getEventsList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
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
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_fieldAccessorTable.d(PushMetrics.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            for (int i = 0; i < this.events_.size(); i++) {
                mVar.J0(1, this.events_.get(i));
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new PushMetrics();
        }

        public static final class Builder extends k0.b<Builder> implements PushMetricsOrBuilder {
            private int bitField0_;
            private g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> eventsBuilder_;
            private List<MetricsEvent> events_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.events_ = new ArrayList(this.events_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> E() {
                if (this.eventsBuilder_ == null) {
                    this.eventsBuilder_ = new g2<>(this.events_, (this.bitField0_ & 1) != 0, p(), w());
                    this.events_ = null;
                }
                return this.eventsBuilder_;
            }

            public static final q.b getDescriptor() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_descriptor;
            }

            public Builder addAllEvents(Iterable<? extends MetricsEvent> iterable) {
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.events_);
                z();
                return this;
            }

            public Builder addEvents(MetricsEvent metricsEvent) {
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                if (g2Var != null) {
                    g2Var.f(metricsEvent);
                    return this;
                }
                metricsEvent.getClass();
                C();
                this.events_.add(metricsEvent);
                z();
                return this;
            }

            public MetricsEvent.Builder addEventsBuilder() {
                return E().d(MetricsEvent.getDefaultInstance());
            }

            public Builder clearEvents() {
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.events_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            public q.b getDescriptorForType() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            public MetricsEvent getEvents(int i) {
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                return g2Var == null ? this.events_.get(i) : g2Var.o(i);
            }

            public MetricsEvent.Builder getEventsBuilder(int i) {
                return E().l(i);
            }

            public List<MetricsEvent.Builder> getEventsBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            public int getEventsCount() {
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                return g2Var == null ? this.events_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            public List<MetricsEvent> getEventsList() {
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.events_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            public MetricsEventOrBuilder getEventsOrBuilder(int i) {
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                return g2Var == null ? this.events_.get(i) : (MetricsEventOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            public List<? extends MetricsEventOrBuilder> getEventsOrBuilderList() {
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.events_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_fieldAccessorTable.d(PushMetrics.class, Builder.class);
            }

            public Builder removeEvents(int i) {
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.events_.remove(i);
                z();
                return this;
            }

            public Builder setEvents(int i, MetricsEvent metricsEvent) {
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, metricsEvent);
                    return this;
                }
                metricsEvent.getClass();
                C();
                this.events_.set(i, metricsEvent);
                z();
                return this;
            }

            private Builder() {
                this.events_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4347addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public PushMetrics m4349build() throws v2 {
                PushMetrics pushMetricsM4351buildPartial = m4351buildPartial();
                if (pushMetricsM4351buildPartial.isInitialized()) {
                    return pushMetricsM4351buildPartial;
                }
                throw com.google.protobuf.a.a.k(pushMetricsM4351buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public PushMetrics m4351buildPartial() {
                PushMetrics pushMetrics = new PushMetrics(this);
                int i = this.bitField0_;
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                if (g2Var == null) {
                    if ((i & 1) != 0) {
                        this.events_ = Collections.unmodifiableList(this.events_);
                        this.bitField0_ &= -2;
                    }
                    pushMetrics.events_ = this.events_;
                } else {
                    pushMetrics.events_ = g2Var.g();
                }
                y();
                return pushMetrics;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4357clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public PushMetrics mo4341getDefaultInstanceForType() {
                return PushMetrics.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4377setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4379setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4381setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public MetricsEvent.Builder addEventsBuilder(int i) {
                return E().c(i, MetricsEvent.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4360clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4375mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.events_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4355clear() {
                super.clear();
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                if (g2Var == null) {
                    this.events_ = Collections.EMPTY_LIST;
                } else {
                    this.events_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                return this;
            }

            public Builder addEvents(int i, MetricsEvent metricsEvent) {
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                if (g2Var == null) {
                    metricsEvent.getClass();
                    C();
                    this.events_.add(i, metricsEvent);
                    z();
                    return this;
                }
                g2Var.e(i, metricsEvent);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4366clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4370mergeFrom(h1 h1Var) {
                if (h1Var instanceof PushMetrics) {
                    return mergeFrom((PushMetrics) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setEvents(int i, MetricsEvent.Builder builder) {
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                if (g2Var == null) {
                    C();
                    this.events_.set(i, builder.m4307build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m4307build());
                return this;
            }

            public Builder mergeFrom(PushMetrics pushMetrics) {
                if (pushMetrics == PushMetrics.getDefaultInstance()) {
                    return this;
                }
                if (this.eventsBuilder_ == null) {
                    if (!pushMetrics.events_.isEmpty()) {
                        if (this.events_.isEmpty()) {
                            this.events_ = pushMetrics.events_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.events_.addAll(pushMetrics.events_);
                        }
                        z();
                    }
                } else if (!pushMetrics.events_.isEmpty()) {
                    if (this.eventsBuilder_.u()) {
                        this.eventsBuilder_.i();
                        this.eventsBuilder_ = null;
                        this.events_ = pushMetrics.events_;
                        this.bitField0_ &= -2;
                        this.eventsBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.eventsBuilder_.b(pushMetrics.events_);
                    }
                }
                m4375mergeUnknownFields(pushMetrics.getUnknownFields());
                z();
                return this;
            }

            public Builder addEvents(MetricsEvent.Builder builder) {
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                if (g2Var == null) {
                    C();
                    this.events_.add(builder.m4307build());
                    z();
                    return this;
                }
                g2Var.f(builder.m4307build());
                return this;
            }

            public Builder addEvents(int i, MetricsEvent.Builder builder) {
                g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                if (g2Var == null) {
                    C();
                    this.events_.add(i, builder.m4307build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m4307build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4372mergeFrom(k kVar, z zVar) throws IOException {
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
                                    MetricsEvent metricsEventB = kVar.B(MetricsEvent.parser(), zVar);
                                    g2<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> g2Var = this.eventsBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.events_.add(metricsEventB);
                                    } else {
                                        g2Var.f(metricsEventB);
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

        private PushMetrics(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(PushMetrics pushMetrics) {
            return DEFAULT_INSTANCE.m4345toBuilder().mergeFrom(pushMetrics);
        }

        public static PushMetrics parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (PushMetrics) PARSER.l(byteBuffer, zVar);
        }

        public static PushMetrics parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static PushMetrics parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (PushMetrics) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public PushMetrics mo4341getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4343newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4345toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private PushMetrics() {
            this.memoizedIsInitialized = (byte) -1;
            this.events_ = Collections.EMPTY_LIST;
        }

        public static PushMetrics parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (PushMetrics) PARSER.b(jVar, zVar);
        }

        public static PushMetrics parseFrom(byte[] bArr) throws n0 {
            return (PushMetrics) PARSER.a(bArr);
        }

        public static PushMetrics parseFrom(byte[] bArr, z zVar) throws n0 {
            return (PushMetrics) PARSER.m(bArr, zVar);
        }

        public static PushMetrics parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static PushMetrics parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static PushMetrics parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static PushMetrics parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface PushMetricsOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo4341getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo4341getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        MetricsEvent getEvents(int i);

        int getEventsCount();

        List<MetricsEvent> getEventsList();

        MetricsEventOrBuilder getEventsOrBuilder(int i);

        List<? extends MetricsEventOrBuilder> getEventsOrBuilderList();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class UpdateMetricsMap extends k0 implements UpdateMetricsMapOrBuilder {
        public static final int MAP_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private a1<Integer, MetricDescriptor> map_;
        private byte memoizedIsInitialized;
        private static final UpdateMetricsMap DEFAULT_INSTANCE = new UpdateMetricsMap();
        private static final y1<UpdateMetricsMap> PARSER = new a();

        class a extends com.google.protobuf.c<UpdateMetricsMap> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public UpdateMetricsMap j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = UpdateMetricsMap.newBuilder();
                try {
                    builderNewBuilder.m4414mergeFrom(kVar, zVar);
                    return builderNewBuilder.m4393buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m4393buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m4393buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m4393buildPartial());
                }
            }
        }

        private static final class b {
            static final y0<Integer, MetricDescriptor> defaultEntry = y0.s(Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_MapEntry_descriptor, e3.b.UINT32, 0, e3.b.MESSAGE, MetricDescriptor.getDefaultInstance());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a1<Integer, MetricDescriptor> O() {
            a1<Integer, MetricDescriptor> a1Var = this.map_;
            return a1Var == null ? a1.k(b.defaultEntry) : a1Var;
        }

        public static UpdateMetricsMap getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4387toBuilder();
        }

        public static UpdateMetricsMap parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static UpdateMetricsMap parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (UpdateMetricsMap) PARSER.i(byteBuffer);
        }

        public static y1<UpdateMetricsMap> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        public boolean containsMap(int i) {
            return O().l().containsKey(Integer.valueOf(i));
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpdateMetricsMap)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            UpdateMetricsMap updateMetricsMap = (UpdateMetricsMap) obj;
            return O().equals(updateMetricsMap.O()) && getUnknownFields().equals(updateMetricsMap.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        @Deprecated
        public Map<Integer, MetricDescriptor> getMap() {
            return getMapMap();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        public int getMapCount() {
            return O().l().size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        public Map<Integer, MetricDescriptor> getMapMap() {
            return O().l();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        public MetricDescriptor getMapOrDefault(int i, MetricDescriptor metricDescriptor) {
            Map mapL = O().l();
            return mapL.containsKey(Integer.valueOf(i)) ? (MetricDescriptor) mapL.get(Integer.valueOf(i)) : metricDescriptor;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        public MetricDescriptor getMapOrThrow(int i) {
            Map mapL = O().l();
            if (mapL.containsKey(Integer.valueOf(i))) {
                return (MetricDescriptor) mapL.get(Integer.valueOf(i));
            }
            throw new IllegalArgumentException();
        }

        public y1<UpdateMetricsMap> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = 0;
            for (Map.Entry entry : O().l().entrySet()) {
                iG += m.G(1, b.defaultEntry.r().A((Integer) entry.getKey()).C((MetricDescriptor) entry.getValue()).o());
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (!O().l().isEmpty()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + O().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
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

        protected k0.g r() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_fieldAccessorTable.d(UpdateMetricsMap.class, Builder.class);
        }

        protected a1 s(int i) {
            if (i == 1) {
                return O();
            }
            throw new RuntimeException("Invalid map field number: " + i);
        }

        public void writeTo(m mVar) throws IOException {
            k0.G(mVar, O(), b.defaultEntry, 1);
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new UpdateMetricsMap();
        }

        public static final class Builder extends k0.b<Builder> implements UpdateMetricsMapOrBuilder {
            private int bitField0_;
            private a1<Integer, MetricDescriptor> map_;

            private a1<Integer, MetricDescriptor> C() {
                a1<Integer, MetricDescriptor> a1Var = this.map_;
                return a1Var == null ? a1.k(b.defaultEntry) : a1Var;
            }

            private a1<Integer, MetricDescriptor> E() {
                z();
                if (this.map_ == null) {
                    this.map_ = a1.q(b.defaultEntry);
                }
                if (!this.map_.n()) {
                    this.map_ = this.map_.j();
                }
                return this.map_;
            }

            public static final q.b getDescriptor() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_descriptor;
            }

            public Builder clearMap() {
                E().m().clear();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            public boolean containsMap(int i) {
                return C().l().containsKey(Integer.valueOf(i));
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            public q.b getDescriptorForType() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            @Deprecated
            public Map<Integer, MetricDescriptor> getMap() {
                return getMapMap();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            public int getMapCount() {
                return C().l().size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            public Map<Integer, MetricDescriptor> getMapMap() {
                return C().l();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            public MetricDescriptor getMapOrDefault(int i, MetricDescriptor metricDescriptor) {
                Map mapL = C().l();
                return mapL.containsKey(Integer.valueOf(i)) ? (MetricDescriptor) mapL.get(Integer.valueOf(i)) : metricDescriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            public MetricDescriptor getMapOrThrow(int i) {
                Map mapL = C().l();
                if (mapL.containsKey(Integer.valueOf(i))) {
                    return (MetricDescriptor) mapL.get(Integer.valueOf(i));
                }
                throw new IllegalArgumentException();
            }

            @Deprecated
            public Map<Integer, MetricDescriptor> getMutableMap() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder putAllMap(Map<Integer, MetricDescriptor> map) {
                E().m().putAll(map);
                return this;
            }

            public Builder putMap(int i, MetricDescriptor metricDescriptor) {
                if (metricDescriptor == null) {
                    throw new NullPointerException("map value");
                }
                E().m().put(Integer.valueOf(i), metricDescriptor);
                return this;
            }

            protected k0.g r() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_fieldAccessorTable.d(UpdateMetricsMap.class, Builder.class);
            }

            public Builder removeMap(int i) {
                E().m().remove(Integer.valueOf(i));
                return this;
            }

            protected a1 s(int i) {
                if (i == 1) {
                    return C();
                }
                throw new RuntimeException("Invalid map field number: " + i);
            }

            protected a1 u(int i) {
                if (i == 1) {
                    return E();
                }
                throw new RuntimeException("Invalid map field number: " + i);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4389addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateMetricsMap m4391build() throws v2 {
                UpdateMetricsMap updateMetricsMapM4393buildPartial = m4393buildPartial();
                if (updateMetricsMapM4393buildPartial.isInitialized()) {
                    return updateMetricsMapM4393buildPartial;
                }
                throw com.google.protobuf.a.a.k(updateMetricsMapM4393buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateMetricsMap m4393buildPartial() {
                UpdateMetricsMap updateMetricsMap = new UpdateMetricsMap(this);
                updateMetricsMap.map_ = C();
                updateMetricsMap.map_.o();
                y();
                return updateMetricsMap;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4399clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateMetricsMap mo4383getDefaultInstanceForType() {
                return UpdateMetricsMap.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4419setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4421setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4423setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4402clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4417mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4397clear() {
                super.clear();
                E().e();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4408clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4412mergeFrom(h1 h1Var) {
                if (h1Var instanceof UpdateMetricsMap) {
                    return mergeFrom((UpdateMetricsMap) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(UpdateMetricsMap updateMetricsMap) {
                if (updateMetricsMap == UpdateMetricsMap.getDefaultInstance()) {
                    return this;
                }
                E().p(updateMetricsMap.O());
                m4417mergeUnknownFields(updateMetricsMap.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4414mergeFrom(k kVar, z zVar) throws IOException {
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
                                    y0 y0VarB = kVar.B(b.defaultEntry.getParserForType(), zVar);
                                    E().m().put((Integer) y0VarB.n(), (MetricDescriptor) y0VarB.p());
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

        private UpdateMetricsMap(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(UpdateMetricsMap updateMetricsMap) {
            return DEFAULT_INSTANCE.m4387toBuilder().mergeFrom(updateMetricsMap);
        }

        public static UpdateMetricsMap parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (UpdateMetricsMap) PARSER.l(byteBuffer, zVar);
        }

        public static UpdateMetricsMap parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static UpdateMetricsMap parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (UpdateMetricsMap) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public UpdateMetricsMap mo4383getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4385newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4387toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private UpdateMetricsMap() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static UpdateMetricsMap parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (UpdateMetricsMap) PARSER.b(jVar, zVar);
        }

        public static UpdateMetricsMap parseFrom(byte[] bArr) throws n0 {
            return (UpdateMetricsMap) PARSER.a(bArr);
        }

        public static UpdateMetricsMap parseFrom(byte[] bArr, z zVar) throws n0 {
            return (UpdateMetricsMap) PARSER.m(bArr, zVar);
        }

        public static UpdateMetricsMap parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static UpdateMetricsMap parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static UpdateMetricsMap parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static UpdateMetricsMap parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface UpdateMetricsMapOrBuilder extends n1 {
        boolean containsMap(int i);

        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo4383getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo4383getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        @Deprecated
        Map<Integer, MetricDescriptor> getMap();

        int getMapCount();

        Map<Integer, MetricDescriptor> getMapMap();

        MetricDescriptor getMapOrDefault(int i, MetricDescriptor metricDescriptor);

        MetricDescriptor getMapOrThrow(int i);

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Metrics$MetricValue$ValueCase;

        static {
            int[] iArr = new int[MetricValue.ValueCase.values().length];
            $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Metrics$MetricValue$ValueCase = iArr;
            try {
                iArr[MetricValue.ValueCase.ABOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Metrics$MetricValue$ValueCase[MetricValue.ValueCase.ASTRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Metrics$MetricValue$ValueCase[MetricValue.ValueCase.ANINTEGER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Metrics$MetricValue$ValueCase[MetricValue.ValueCase.AFLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Metrics$MetricValue$ValueCase[MetricValue.ValueCase.ADOUBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Metrics$MetricValue$ValueCase[MetricValue.ValueCase.VALUE_NOT_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_fieldAccessorTable = new k0.g(bVar, new String[]{"ABoolean", "AString", "AnInteger", "AFloat", "ADouble", "Value"});
        q.b bVar2 = (q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_fieldAccessorTable = new k0.g(bVar2, new String[]{"Key", "TimestampHi", "TimestampLo", "Values"});
        q.b bVar3 = (q.b) getDescriptor().j().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_fieldAccessorTable = new k0.g(bVar3, new String[]{"Events"});
        q.b bVar4 = (q.b) getDescriptor().j().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_descriptor = bVar4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_fieldAccessorTable = new k0.g(bVar4, new String[]{"Name", "Type", "Destination"});
        q.b bVar5 = (q.b) getDescriptor().j().get(4);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_descriptor = bVar5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_fieldAccessorTable = new k0.g(bVar5, new String[]{"Map"});
        q.b bVar6 = (q.b) bVar5.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_MapEntry_descriptor = bVar6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_MapEntry_fieldAccessorTable = new k0.g(bVar6, new String[]{"Key", "Value"});
    }

    private Metrics() {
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
