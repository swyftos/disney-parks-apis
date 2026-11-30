package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.google.protobuf.g2;
import com.google.protobuf.h1;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
import com.google.protobuf.n0;
import com.google.protobuf.n1;
import com.google.protobuf.v2;
import com.google.protobuf.x;
import com.google.protobuf.x2;
import com.google.protobuf.y1;
import com.google.protobuf.z;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class AlexaGadgetMusicData {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n\u001aAlexaGadgetMusicData.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"ý\u0001\n\u001aTempoDirectivePayloadProto\u0012\"\n\u001aplayerOffsetInMilliseconds\u0018\u0001 \u0001(\u0005\u0012|\n\ttempoData\u0018\u0002 \u0003(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.TempoDirectivePayloadProto.TempoData\u001a=\n\tTempoData\u0012!\n\u0019startOffsetInMilliseconds\u0018\u0002 \u0001(\u0005\u0012\r\n\u0005value\u0018\u0001 \u0001(\u0005b\u0006proto3"}, new com.google.protobuf.q.h[0]);
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_fieldAccessorTable;

    public static final class TempoDirectivePayloadProto extends k0 implements TempoDirectivePayloadProtoOrBuilder {
        private static final TempoDirectivePayloadProto DEFAULT_INSTANCE = new TempoDirectivePayloadProto();
        private static final y1<TempoDirectivePayloadProto> PARSER = new a();
        public static final int PLAYEROFFSETINMILLISECONDS_FIELD_NUMBER = 1;
        public static final int TEMPODATA_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int playerOffsetInMilliseconds_;
        private List<TempoData> tempoData_;

        public static final class TempoData extends k0 implements TempoDataOrBuilder {
            private static final TempoData DEFAULT_INSTANCE = new TempoData();
            private static final y1<TempoData> PARSER = new a();
            public static final int STARTOFFSETINMILLISECONDS_FIELD_NUMBER = 2;
            public static final int VALUE_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private int startOffsetInMilliseconds_;
            private int value_;

            class a extends com.google.protobuf.c<TempoData> {
                a() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public TempoData j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = TempoData.newBuilder();
                    try {
                        builderNewBuilder.m7394mergeFrom(kVar, zVar);
                        return builderNewBuilder.m7373buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m7373buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m7373buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m7373buildPartial());
                    }
                }
            }

            public static TempoData getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m7367toBuilder();
            }

            public static TempoData parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.A(PARSER, inputStream);
            }

            public static TempoData parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (TempoData) PARSER.i(byteBuffer);
            }

            public static y1<TempoData> parser() {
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
                if (!(obj instanceof TempoData)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                TempoData tempoData = (TempoData) obj;
                return getStartOffsetInMilliseconds() == tempoData.getStartOffsetInMilliseconds() && getValue() == tempoData.getValue() && getUnknownFields().equals(tempoData.getUnknownFields());
            }

            public y1<TempoData> getParserForType() {
                return PARSER;
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int i2 = this.value_;
                int iX = i2 != 0 ? com.google.protobuf.m.x(1, i2) : 0;
                int i3 = this.startOffsetInMilliseconds_;
                if (i3 != 0) {
                    iX += com.google.protobuf.m.x(2, i3);
                }
                int serializedSize = iX + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoDataOrBuilder
            public int getStartOffsetInMilliseconds() {
                return this.startOffsetInMilliseconds_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoDataOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoDataOrBuilder
            public int getValue() {
                return this.value_;
            }

            public int hashCode() {
                int i = ((com.google.protobuf.b) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 2) * 53) + getStartOffsetInMilliseconds()) * 37) + 1) * 53) + getValue()) * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoDataOrBuilder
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
                return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_fieldAccessorTable.d(TempoData.class, Builder.class);
            }

            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                int i = this.value_;
                if (i != 0) {
                    mVar.F0(1, i);
                }
                int i2 = this.startOffsetInMilliseconds_;
                if (i2 != 0) {
                    mVar.F0(2, i2);
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object z(k0.h hVar) {
                return new TempoData();
            }

            public static final class Builder extends k0.b<Builder> implements TempoDataOrBuilder {
                private int startOffsetInMilliseconds_;
                private int value_;

                public static final com.google.protobuf.q.b getDescriptor() {
                    return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_descriptor;
                }

                public Builder clearStartOffsetInMilliseconds() {
                    this.startOffsetInMilliseconds_ = 0;
                    z();
                    return this;
                }

                public Builder clearValue() {
                    this.value_ = 0;
                    z();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoDataOrBuilder
                public com.google.protobuf.q.b getDescriptorForType() {
                    return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoDataOrBuilder
                public int getStartOffsetInMilliseconds() {
                    return this.startOffsetInMilliseconds_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoDataOrBuilder
                public int getValue() {
                    return this.value_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoDataOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                protected k0.g r() {
                    return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_fieldAccessorTable.d(TempoData.class, Builder.class);
                }

                public Builder setStartOffsetInMilliseconds(int i) {
                    this.startOffsetInMilliseconds_ = i;
                    z();
                    return this;
                }

                public Builder setValue(int i) {
                    this.value_ = i;
                    z();
                    return this;
                }

                private Builder() {
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7369addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public TempoData m7371build() throws v2 {
                    TempoData tempoDataM7373buildPartial = m7373buildPartial();
                    if (tempoDataM7373buildPartial.isInitialized()) {
                        return tempoDataM7373buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(tempoDataM7373buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public TempoData m7373buildPartial() {
                    TempoData tempoData = new TempoData(this);
                    tempoData.startOffsetInMilliseconds_ = this.startOffsetInMilliseconds_;
                    tempoData.value_ = this.value_;
                    y();
                    return tempoData;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7379clearField(com.google.protobuf.q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoDataOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public TempoData mo7363getDefaultInstanceForType() {
                    return TempoData.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7399setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7401setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7403setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7382clearOneof(com.google.protobuf.q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7397mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7377clear() {
                    super.clear();
                    this.startOffsetInMilliseconds_ = 0;
                    this.value_ = 0;
                    return this;
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7388clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7392mergeFrom(h1 h1Var) {
                    if (h1Var instanceof TempoData) {
                        return mergeFrom((TempoData) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder mergeFrom(TempoData tempoData) {
                    if (tempoData == TempoData.getDefaultInstance()) {
                        return this;
                    }
                    if (tempoData.getStartOffsetInMilliseconds() != 0) {
                        setStartOffsetInMilliseconds(tempoData.getStartOffsetInMilliseconds());
                    }
                    if (tempoData.getValue() != 0) {
                        setValue(tempoData.getValue());
                    }
                    m7397mergeUnknownFields(tempoData.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7394mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 8) {
                                        this.value_ = kVar.z();
                                    } else if (iL != 16) {
                                        if (!super.A(kVar, zVar, iL)) {
                                        }
                                    } else {
                                        this.startOffsetInMilliseconds_ = kVar.z();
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

            private TempoData(k0.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(TempoData tempoData) {
                return DEFAULT_INSTANCE.m7367toBuilder().mergeFrom(tempoData);
            }

            public static TempoData parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (TempoData) PARSER.l(byteBuffer, zVar);
            }

            public static TempoData parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.B(PARSER, inputStream, zVar);
            }

            public static TempoData parseFrom(com.google.protobuf.j jVar) throws n0 {
                return (TempoData) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProto.TempoDataOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public TempoData mo7363getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7365newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7367toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            private TempoData() {
                this.memoizedIsInitialized = (byte) -1;
            }

            public static TempoData parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
                return (TempoData) PARSER.b(jVar, zVar);
            }

            public static TempoData parseFrom(byte[] bArr) throws n0 {
                return (TempoData) PARSER.a(bArr);
            }

            public static TempoData parseFrom(byte[] bArr, z zVar) throws n0 {
                return (TempoData) PARSER.m(bArr, zVar);
            }

            public static TempoData parseFrom(InputStream inputStream) throws IOException {
                return k0.E(PARSER, inputStream);
            }

            public static TempoData parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.F(PARSER, inputStream, zVar);
            }

            public static TempoData parseFrom(com.google.protobuf.k kVar) throws IOException {
                return k0.C(PARSER, kVar);
            }

            public static TempoData parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                return k0.D(PARSER, kVar, zVar);
            }
        }

        public interface TempoDataOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo7363getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo7363getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

            /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

            /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

            int getStartOffsetInMilliseconds();

            /* synthetic */ x2 getUnknownFields();

            int getValue();

            /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

            /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

            /* synthetic */ boolean isInitialized();
        }

        class a extends com.google.protobuf.c<TempoDirectivePayloadProto> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public TempoDirectivePayloadProto j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = TempoDirectivePayloadProto.newBuilder();
                try {
                    builderNewBuilder.m7352mergeFrom(kVar, zVar);
                    return builderNewBuilder.m7331buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m7331buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m7331buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m7331buildPartial());
                }
            }
        }

        public static TempoDirectivePayloadProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7325toBuilder();
        }

        public static TempoDirectivePayloadProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static TempoDirectivePayloadProto parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (TempoDirectivePayloadProto) PARSER.i(byteBuffer);
        }

        public static y1<TempoDirectivePayloadProto> parser() {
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
            if (!(obj instanceof TempoDirectivePayloadProto)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            TempoDirectivePayloadProto tempoDirectivePayloadProto = (TempoDirectivePayloadProto) obj;
            return getPlayerOffsetInMilliseconds() == tempoDirectivePayloadProto.getPlayerOffsetInMilliseconds() && getTempoDataList().equals(tempoDirectivePayloadProto.getTempoDataList()) && getUnknownFields().equals(tempoDirectivePayloadProto.getUnknownFields());
        }

        public y1<TempoDirectivePayloadProto> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
        public int getPlayerOffsetInMilliseconds() {
            return this.playerOffsetInMilliseconds_;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.playerOffsetInMilliseconds_;
            int iX = i2 != 0 ? com.google.protobuf.m.x(1, i2) : 0;
            for (int i3 = 0; i3 < this.tempoData_.size(); i3++) {
                iX += com.google.protobuf.m.G(2, this.tempoData_.get(i3));
            }
            int serializedSize = iX + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
        public TempoData getTempoData(int i) {
            return this.tempoData_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
        public int getTempoDataCount() {
            return this.tempoData_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
        public List<TempoData> getTempoDataList() {
            return this.tempoData_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
        public TempoDataOrBuilder getTempoDataOrBuilder(int i) {
            return this.tempoData_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
        public List<? extends TempoDataOrBuilder> getTempoDataOrBuilderList() {
            return this.tempoData_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getPlayerOffsetInMilliseconds();
            if (getTempoDataCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getTempoDataList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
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
            return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_fieldAccessorTable.d(TempoDirectivePayloadProto.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            int i = this.playerOffsetInMilliseconds_;
            if (i != 0) {
                mVar.F0(1, i);
            }
            for (int i2 = 0; i2 < this.tempoData_.size(); i2++) {
                mVar.J0(2, this.tempoData_.get(i2));
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new TempoDirectivePayloadProto();
        }

        public static final class Builder extends k0.b<Builder> implements TempoDirectivePayloadProtoOrBuilder {
            private int bitField0_;
            private int playerOffsetInMilliseconds_;
            private g2<TempoData, TempoData.Builder, TempoDataOrBuilder> tempoDataBuilder_;
            private List<TempoData> tempoData_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.tempoData_ = new ArrayList(this.tempoData_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<TempoData, TempoData.Builder, TempoDataOrBuilder> E() {
                if (this.tempoDataBuilder_ == null) {
                    this.tempoDataBuilder_ = new g2<>(this.tempoData_, (this.bitField0_ & 1) != 0, p(), w());
                    this.tempoData_ = null;
                }
                return this.tempoDataBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_descriptor;
            }

            public Builder addAllTempoData(Iterable<? extends TempoData> iterable) {
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.tempoData_);
                z();
                return this;
            }

            public Builder addTempoData(TempoData tempoData) {
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                if (g2Var != null) {
                    g2Var.f(tempoData);
                    return this;
                }
                tempoData.getClass();
                C();
                this.tempoData_.add(tempoData);
                z();
                return this;
            }

            public TempoData.Builder addTempoDataBuilder() {
                return E().d(TempoData.getDefaultInstance());
            }

            public Builder clearPlayerOffsetInMilliseconds() {
                this.playerOffsetInMilliseconds_ = 0;
                z();
                return this;
            }

            public Builder clearTempoData() {
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.tempoData_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
            public int getPlayerOffsetInMilliseconds() {
                return this.playerOffsetInMilliseconds_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
            public TempoData getTempoData(int i) {
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                return g2Var == null ? this.tempoData_.get(i) : g2Var.o(i);
            }

            public TempoData.Builder getTempoDataBuilder(int i) {
                return E().l(i);
            }

            public List<TempoData.Builder> getTempoDataBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
            public int getTempoDataCount() {
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                return g2Var == null ? this.tempoData_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
            public List<TempoData> getTempoDataList() {
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.tempoData_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
            public TempoDataOrBuilder getTempoDataOrBuilder(int i) {
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                return g2Var == null ? this.tempoData_.get(i) : (TempoDataOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
            public List<? extends TempoDataOrBuilder> getTempoDataOrBuilderList() {
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.tempoData_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaGadgetMusicData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_fieldAccessorTable.d(TempoDirectivePayloadProto.class, Builder.class);
            }

            public Builder removeTempoData(int i) {
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.tempoData_.remove(i);
                z();
                return this;
            }

            public Builder setPlayerOffsetInMilliseconds(int i) {
                this.playerOffsetInMilliseconds_ = i;
                z();
                return this;
            }

            public Builder setTempoData(int i, TempoData tempoData) {
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, tempoData);
                    return this;
                }
                tempoData.getClass();
                C();
                this.tempoData_.set(i, tempoData);
                z();
                return this;
            }

            private Builder() {
                this.tempoData_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7327addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TempoDirectivePayloadProto m7329build() throws v2 {
                TempoDirectivePayloadProto tempoDirectivePayloadProtoM7331buildPartial = m7331buildPartial();
                if (tempoDirectivePayloadProtoM7331buildPartial.isInitialized()) {
                    return tempoDirectivePayloadProtoM7331buildPartial;
                }
                throw com.google.protobuf.a.a.k(tempoDirectivePayloadProtoM7331buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TempoDirectivePayloadProto m7331buildPartial() {
                TempoDirectivePayloadProto tempoDirectivePayloadProto = new TempoDirectivePayloadProto(this);
                tempoDirectivePayloadProto.playerOffsetInMilliseconds_ = this.playerOffsetInMilliseconds_;
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                if (g2Var == null) {
                    if ((this.bitField0_ & 1) != 0) {
                        this.tempoData_ = Collections.unmodifiableList(this.tempoData_);
                        this.bitField0_ &= -2;
                    }
                    tempoDirectivePayloadProto.tempoData_ = this.tempoData_;
                } else {
                    tempoDirectivePayloadProto.tempoData_ = g2Var.g();
                }
                y();
                return tempoDirectivePayloadProto;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7337clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public TempoDirectivePayloadProto mo7321getDefaultInstanceForType() {
                return TempoDirectivePayloadProto.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7357setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7359setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7361setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public TempoData.Builder addTempoDataBuilder(int i) {
                return E().c(i, TempoData.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7340clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7355mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.tempoData_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7335clear() {
                super.clear();
                this.playerOffsetInMilliseconds_ = 0;
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                if (g2Var == null) {
                    this.tempoData_ = Collections.EMPTY_LIST;
                } else {
                    this.tempoData_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                return this;
            }

            public Builder addTempoData(int i, TempoData tempoData) {
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                if (g2Var == null) {
                    tempoData.getClass();
                    C();
                    this.tempoData_.add(i, tempoData);
                    z();
                    return this;
                }
                g2Var.e(i, tempoData);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7346clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7350mergeFrom(h1 h1Var) {
                if (h1Var instanceof TempoDirectivePayloadProto) {
                    return mergeFrom((TempoDirectivePayloadProto) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setTempoData(int i, TempoData.Builder builder) {
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                if (g2Var == null) {
                    C();
                    this.tempoData_.set(i, builder.m7371build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m7371build());
                return this;
            }

            public Builder mergeFrom(TempoDirectivePayloadProto tempoDirectivePayloadProto) {
                if (tempoDirectivePayloadProto == TempoDirectivePayloadProto.getDefaultInstance()) {
                    return this;
                }
                if (tempoDirectivePayloadProto.getPlayerOffsetInMilliseconds() != 0) {
                    setPlayerOffsetInMilliseconds(tempoDirectivePayloadProto.getPlayerOffsetInMilliseconds());
                }
                if (this.tempoDataBuilder_ == null) {
                    if (!tempoDirectivePayloadProto.tempoData_.isEmpty()) {
                        if (this.tempoData_.isEmpty()) {
                            this.tempoData_ = tempoDirectivePayloadProto.tempoData_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.tempoData_.addAll(tempoDirectivePayloadProto.tempoData_);
                        }
                        z();
                    }
                } else if (!tempoDirectivePayloadProto.tempoData_.isEmpty()) {
                    if (this.tempoDataBuilder_.u()) {
                        this.tempoDataBuilder_.i();
                        this.tempoDataBuilder_ = null;
                        this.tempoData_ = tempoDirectivePayloadProto.tempoData_;
                        this.bitField0_ &= -2;
                        this.tempoDataBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.tempoDataBuilder_.b(tempoDirectivePayloadProto.tempoData_);
                    }
                }
                m7355mergeUnknownFields(tempoDirectivePayloadProto.getUnknownFields());
                z();
                return this;
            }

            public Builder addTempoData(TempoData.Builder builder) {
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                if (g2Var == null) {
                    C();
                    this.tempoData_.add(builder.m7371build());
                    z();
                    return this;
                }
                g2Var.f(builder.m7371build());
                return this;
            }

            public Builder addTempoData(int i, TempoData.Builder builder) {
                g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                if (g2Var == null) {
                    C();
                    this.tempoData_.add(i, builder.m7371build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m7371build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7352mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.playerOffsetInMilliseconds_ = kVar.z();
                                } else if (iL != 18) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    TempoData tempoDataB = kVar.B(TempoData.parser(), zVar);
                                    g2<TempoData, TempoData.Builder, TempoDataOrBuilder> g2Var = this.tempoDataBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.tempoData_.add(tempoDataB);
                                    } else {
                                        g2Var.f(tempoDataB);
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

        private TempoDirectivePayloadProto(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(TempoDirectivePayloadProto tempoDirectivePayloadProto) {
            return DEFAULT_INSTANCE.m7325toBuilder().mergeFrom(tempoDirectivePayloadProto);
        }

        public static TempoDirectivePayloadProto parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (TempoDirectivePayloadProto) PARSER.l(byteBuffer, zVar);
        }

        public static TempoDirectivePayloadProto parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static TempoDirectivePayloadProto parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (TempoDirectivePayloadProto) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetMusicData.TempoDirectivePayloadProtoOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public TempoDirectivePayloadProto mo7321getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7323newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7325toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private TempoDirectivePayloadProto() {
            this.memoizedIsInitialized = (byte) -1;
            this.tempoData_ = Collections.EMPTY_LIST;
        }

        public static TempoDirectivePayloadProto parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (TempoDirectivePayloadProto) PARSER.b(jVar, zVar);
        }

        public static TempoDirectivePayloadProto parseFrom(byte[] bArr) throws n0 {
            return (TempoDirectivePayloadProto) PARSER.a(bArr);
        }

        public static TempoDirectivePayloadProto parseFrom(byte[] bArr, z zVar) throws n0 {
            return (TempoDirectivePayloadProto) PARSER.m(bArr, zVar);
        }

        public static TempoDirectivePayloadProto parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static TempoDirectivePayloadProto parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static TempoDirectivePayloadProto parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static TempoDirectivePayloadProto parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface TempoDirectivePayloadProtoOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo7321getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo7321getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        int getPlayerOffsetInMilliseconds();

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        TempoDirectivePayloadProto.TempoData getTempoData(int i);

        int getTempoDataCount();

        List<TempoDirectivePayloadProto.TempoData> getTempoDataList();

        TempoDirectivePayloadProto.TempoDataOrBuilder getTempoDataOrBuilder(int i);

        List<? extends TempoDirectivePayloadProto.TempoDataOrBuilder> getTempoDataOrBuilderList();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        com.google.protobuf.q.b bVar = (com.google.protobuf.q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_fieldAccessorTable = new k0.g(bVar, new String[]{"PlayerOffsetInMilliseconds", "TempoData"});
        com.google.protobuf.q.b bVar2 = (com.google.protobuf.q.b) bVar.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_TempoDirectivePayloadProto_TempoData_fieldAccessorTable = new k0.g(bVar2, new String[]{"StartOffsetInMilliseconds", "Value"});
    }

    private AlexaGadgetMusicData() {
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
