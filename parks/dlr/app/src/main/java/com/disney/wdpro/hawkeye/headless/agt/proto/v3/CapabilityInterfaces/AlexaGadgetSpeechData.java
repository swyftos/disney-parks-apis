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
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class AlexaGadgetSpeechData {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n\u001bAlexaGadgetSpeechData.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\"ª\u0002\n SpeechmarksDirectivePayloadProto\u0012\"\n\u001aplayerOffsetInMilliseconds\u0018\u0001 \u0001(\u0005\u0012\u008e\u0001\n\u000fspeechmarksData\u0018\u0002 \u0003(\u000b2u.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.SpeechmarksDirectivePayloadProto.SpeechmarksData\u001aQ\n\u000fSpeechmarksData\u0012!\n\u0019startOffsetInMilliSeconds\u0018\u0003 \u0001(\u0005\u0012\f\n\u0004type\u0018\u0002 \u0001(\t\u0012\r\n\u0005value\u0018\u0001 \u0001(\tb\u0006proto3"}, new com.google.protobuf.q.h[0]);
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_fieldAccessorTable;

    public static final class SpeechmarksDirectivePayloadProto extends k0 implements SpeechmarksDirectivePayloadProtoOrBuilder {
        private static final SpeechmarksDirectivePayloadProto DEFAULT_INSTANCE = new SpeechmarksDirectivePayloadProto();
        private static final y1<SpeechmarksDirectivePayloadProto> PARSER = new a();
        public static final int PLAYEROFFSETINMILLISECONDS_FIELD_NUMBER = 1;
        public static final int SPEECHMARKSDATA_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int playerOffsetInMilliseconds_;
        private List<SpeechmarksData> speechmarksData_;

        public static final class SpeechmarksData extends k0 implements SpeechmarksDataOrBuilder {
            private static final SpeechmarksData DEFAULT_INSTANCE = new SpeechmarksData();
            private static final y1<SpeechmarksData> PARSER = new a();
            public static final int STARTOFFSETINMILLISECONDS_FIELD_NUMBER = 3;
            public static final int TYPE_FIELD_NUMBER = 2;
            public static final int VALUE_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private byte memoizedIsInitialized;
            private int startOffsetInMilliSeconds_;
            private volatile Object type_;
            private volatile Object value_;

            class a extends com.google.protobuf.c<SpeechmarksData> {
                a() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public SpeechmarksData j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = SpeechmarksData.newBuilder();
                    try {
                        builderNewBuilder.m7604mergeFrom(kVar, zVar);
                        return builderNewBuilder.m7583buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m7583buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m7583buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m7583buildPartial());
                    }
                }
            }

            public static SpeechmarksData getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m7577toBuilder();
            }

            public static SpeechmarksData parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.A(PARSER, inputStream);
            }

            public static SpeechmarksData parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (SpeechmarksData) PARSER.i(byteBuffer);
            }

            public static y1<SpeechmarksData> parser() {
                return PARSER;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public Builder y(k0.c cVar) {
                return new Builder(cVar);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof SpeechmarksData)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                SpeechmarksData speechmarksData = (SpeechmarksData) obj;
                return getStartOffsetInMilliSeconds() == speechmarksData.getStartOffsetInMilliSeconds() && getType().equals(speechmarksData.getType()) && getValue().equals(speechmarksData.getValue()) && getUnknownFields().equals(speechmarksData.getUnknownFields());
            }

            public y1<SpeechmarksData> getParserForType() {
                return PARSER;
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iL = !k0.v(this.value_) ? k0.l(1, this.value_) : 0;
                if (!k0.v(this.type_)) {
                    iL += k0.l(2, this.type_);
                }
                int i2 = this.startOffsetInMilliSeconds_;
                if (i2 != 0) {
                    iL += com.google.protobuf.m.x(3, i2);
                }
                int serializedSize = iL + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
            public int getStartOffsetInMilliSeconds() {
                return this.startOffsetInMilliSeconds_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
            public String getType() {
                Object obj = this.type_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.type_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
            public com.google.protobuf.j getTypeBytes() {
                Object obj = this.type_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.type_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
            public String getValue() {
                Object obj = this.value_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.value_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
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
                int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 3) * 53) + getStartOffsetInMilliSeconds()) * 37) + 2) * 53) + getType().hashCode()) * 37) + 1) * 53) + getValue().hashCode()) * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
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
                return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_fieldAccessorTable.d(SpeechmarksData.class, Builder.class);
            }

            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                if (!k0.v(this.value_)) {
                    k0.J(mVar, 1, this.value_);
                }
                if (!k0.v(this.type_)) {
                    k0.J(mVar, 2, this.type_);
                }
                int i = this.startOffsetInMilliSeconds_;
                if (i != 0) {
                    mVar.F0(3, i);
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object z(k0.h hVar) {
                return new SpeechmarksData();
            }

            public static final class Builder extends k0.b<Builder> implements SpeechmarksDataOrBuilder {
                private int startOffsetInMilliSeconds_;
                private Object type_;
                private Object value_;

                public static final com.google.protobuf.q.b getDescriptor() {
                    return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_descriptor;
                }

                public Builder clearStartOffsetInMilliSeconds() {
                    this.startOffsetInMilliSeconds_ = 0;
                    z();
                    return this;
                }

                public Builder clearType() {
                    this.type_ = SpeechmarksData.getDefaultInstance().getType();
                    z();
                    return this;
                }

                public Builder clearValue() {
                    this.value_ = SpeechmarksData.getDefaultInstance().getValue();
                    z();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
                public com.google.protobuf.q.b getDescriptorForType() {
                    return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
                public int getStartOffsetInMilliSeconds() {
                    return this.startOffsetInMilliSeconds_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
                public String getType() {
                    Object obj = this.type_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strM = ((com.google.protobuf.j) obj).M();
                    this.type_ = strM;
                    return strM;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
                public com.google.protobuf.j getTypeBytes() {
                    Object obj = this.type_;
                    if (!(obj instanceof String)) {
                        return (com.google.protobuf.j) obj;
                    }
                    com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                    this.type_ = jVarQ;
                    return jVarQ;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
                public String getValue() {
                    Object obj = this.value_;
                    if (obj instanceof String) {
                        return (String) obj;
                    }
                    String strM = ((com.google.protobuf.j) obj).M();
                    this.value_ = strM;
                    return strM;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
                public com.google.protobuf.j getValueBytes() {
                    Object obj = this.value_;
                    if (!(obj instanceof String)) {
                        return (com.google.protobuf.j) obj;
                    }
                    com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                    this.value_ = jVarQ;
                    return jVarQ;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                protected k0.g r() {
                    return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_fieldAccessorTable.d(SpeechmarksData.class, Builder.class);
                }

                public Builder setStartOffsetInMilliSeconds(int i) {
                    this.startOffsetInMilliSeconds_ = i;
                    z();
                    return this;
                }

                public Builder setType(String str) {
                    str.getClass();
                    this.type_ = str;
                    z();
                    return this;
                }

                public Builder setTypeBytes(com.google.protobuf.j jVar) {
                    jVar.getClass();
                    com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                    this.type_ = jVar;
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
                    this.type_ = StringUtils.EMPTY;
                    this.value_ = StringUtils.EMPTY;
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7579addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public SpeechmarksData m7581build() throws v2 {
                    SpeechmarksData speechmarksDataM7583buildPartial = m7583buildPartial();
                    if (speechmarksDataM7583buildPartial.isInitialized()) {
                        return speechmarksDataM7583buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(speechmarksDataM7583buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public SpeechmarksData m7583buildPartial() {
                    SpeechmarksData speechmarksData = new SpeechmarksData(this);
                    speechmarksData.startOffsetInMilliSeconds_ = this.startOffsetInMilliSeconds_;
                    speechmarksData.type_ = this.type_;
                    speechmarksData.value_ = this.value_;
                    y();
                    return speechmarksData;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7589clearField(com.google.protobuf.q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public SpeechmarksData mo7573getDefaultInstanceForType() {
                    return SpeechmarksData.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7609setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7611setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7613setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7592clearOneof(com.google.protobuf.q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m7607mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7587clear() {
                    super.clear();
                    this.startOffsetInMilliSeconds_ = 0;
                    this.type_ = StringUtils.EMPTY;
                    this.value_ = StringUtils.EMPTY;
                    return this;
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                    this.type_ = StringUtils.EMPTY;
                    this.value_ = StringUtils.EMPTY;
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7598clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7602mergeFrom(h1 h1Var) {
                    if (h1Var instanceof SpeechmarksData) {
                        return mergeFrom((SpeechmarksData) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder mergeFrom(SpeechmarksData speechmarksData) {
                    if (speechmarksData == SpeechmarksData.getDefaultInstance()) {
                        return this;
                    }
                    if (speechmarksData.getStartOffsetInMilliSeconds() != 0) {
                        setStartOffsetInMilliSeconds(speechmarksData.getStartOffsetInMilliSeconds());
                    }
                    if (!speechmarksData.getType().isEmpty()) {
                        this.type_ = speechmarksData.type_;
                        z();
                    }
                    if (!speechmarksData.getValue().isEmpty()) {
                        this.value_ = speechmarksData.value_;
                        z();
                    }
                    m7607mergeUnknownFields(speechmarksData.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m7604mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 10) {
                                        this.value_ = kVar.K();
                                    } else if (iL == 18) {
                                        this.type_ = kVar.K();
                                    } else if (iL != 24) {
                                        if (!super.A(kVar, zVar, iL)) {
                                        }
                                    } else {
                                        this.startOffsetInMilliSeconds_ = kVar.z();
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

            private SpeechmarksData(k0.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(SpeechmarksData speechmarksData) {
                return DEFAULT_INSTANCE.m7577toBuilder().mergeFrom(speechmarksData);
            }

            public static SpeechmarksData parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (SpeechmarksData) PARSER.l(byteBuffer, zVar);
            }

            public static SpeechmarksData parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.B(PARSER, inputStream, zVar);
            }

            public static SpeechmarksData parseFrom(com.google.protobuf.j jVar) throws n0 {
                return (SpeechmarksData) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public SpeechmarksData mo7573getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7575newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7577toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            private SpeechmarksData() {
                this.memoizedIsInitialized = (byte) -1;
                this.type_ = StringUtils.EMPTY;
                this.value_ = StringUtils.EMPTY;
            }

            public static SpeechmarksData parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
                return (SpeechmarksData) PARSER.b(jVar, zVar);
            }

            public static SpeechmarksData parseFrom(byte[] bArr) throws n0 {
                return (SpeechmarksData) PARSER.a(bArr);
            }

            public static SpeechmarksData parseFrom(byte[] bArr, z zVar) throws n0 {
                return (SpeechmarksData) PARSER.m(bArr, zVar);
            }

            public static SpeechmarksData parseFrom(InputStream inputStream) throws IOException {
                return k0.E(PARSER, inputStream);
            }

            public static SpeechmarksData parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.F(PARSER, inputStream, zVar);
            }

            public static SpeechmarksData parseFrom(com.google.protobuf.k kVar) throws IOException {
                return k0.C(PARSER, kVar);
            }

            public static SpeechmarksData parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                return k0.D(PARSER, kVar, zVar);
            }
        }

        public interface SpeechmarksDataOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo7573getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo7573getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

            /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

            /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

            int getStartOffsetInMilliSeconds();

            String getType();

            com.google.protobuf.j getTypeBytes();

            /* synthetic */ x2 getUnknownFields();

            String getValue();

            com.google.protobuf.j getValueBytes();

            /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

            /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

            /* synthetic */ boolean isInitialized();
        }

        class a extends com.google.protobuf.c<SpeechmarksDirectivePayloadProto> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SpeechmarksDirectivePayloadProto j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SpeechmarksDirectivePayloadProto.newBuilder();
                try {
                    builderNewBuilder.m7562mergeFrom(kVar, zVar);
                    return builderNewBuilder.m7541buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m7541buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m7541buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m7541buildPartial());
                }
            }
        }

        public static SpeechmarksDirectivePayloadProto getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m7535toBuilder();
        }

        public static SpeechmarksDirectivePayloadProto parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SpeechmarksDirectivePayloadProto) PARSER.i(byteBuffer);
        }

        public static y1<SpeechmarksDirectivePayloadProto> parser() {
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
            if (!(obj instanceof SpeechmarksDirectivePayloadProto)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProto = (SpeechmarksDirectivePayloadProto) obj;
            return getPlayerOffsetInMilliseconds() == speechmarksDirectivePayloadProto.getPlayerOffsetInMilliseconds() && getSpeechmarksDataList().equals(speechmarksDirectivePayloadProto.getSpeechmarksDataList()) && getUnknownFields().equals(speechmarksDirectivePayloadProto.getUnknownFields());
        }

        public y1<SpeechmarksDirectivePayloadProto> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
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
            for (int i3 = 0; i3 < this.speechmarksData_.size(); i3++) {
                iX += com.google.protobuf.m.G(2, this.speechmarksData_.get(i3));
            }
            int serializedSize = iX + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
        public SpeechmarksData getSpeechmarksData(int i) {
            return this.speechmarksData_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
        public int getSpeechmarksDataCount() {
            return this.speechmarksData_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
        public List<SpeechmarksData> getSpeechmarksDataList() {
            return this.speechmarksData_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
        public SpeechmarksDataOrBuilder getSpeechmarksDataOrBuilder(int i) {
            return this.speechmarksData_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
        public List<? extends SpeechmarksDataOrBuilder> getSpeechmarksDataOrBuilderList() {
            return this.speechmarksData_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getPlayerOffsetInMilliseconds();
            if (getSpeechmarksDataCount() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getSpeechmarksDataList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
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
            return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_fieldAccessorTable.d(SpeechmarksDirectivePayloadProto.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            int i = this.playerOffsetInMilliseconds_;
            if (i != 0) {
                mVar.F0(1, i);
            }
            for (int i2 = 0; i2 < this.speechmarksData_.size(); i2++) {
                mVar.J0(2, this.speechmarksData_.get(i2));
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new SpeechmarksDirectivePayloadProto();
        }

        public static final class Builder extends k0.b<Builder> implements SpeechmarksDirectivePayloadProtoOrBuilder {
            private int bitField0_;
            private int playerOffsetInMilliseconds_;
            private g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> speechmarksDataBuilder_;
            private List<SpeechmarksData> speechmarksData_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.speechmarksData_ = new ArrayList(this.speechmarksData_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> E() {
                if (this.speechmarksDataBuilder_ == null) {
                    this.speechmarksDataBuilder_ = new g2<>(this.speechmarksData_, (this.bitField0_ & 1) != 0, p(), w());
                    this.speechmarksData_ = null;
                }
                return this.speechmarksDataBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_descriptor;
            }

            public Builder addAllSpeechmarksData(Iterable<? extends SpeechmarksData> iterable) {
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.speechmarksData_);
                z();
                return this;
            }

            public Builder addSpeechmarksData(SpeechmarksData speechmarksData) {
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                if (g2Var != null) {
                    g2Var.f(speechmarksData);
                    return this;
                }
                speechmarksData.getClass();
                C();
                this.speechmarksData_.add(speechmarksData);
                z();
                return this;
            }

            public SpeechmarksData.Builder addSpeechmarksDataBuilder() {
                return E().d(SpeechmarksData.getDefaultInstance());
            }

            public Builder clearPlayerOffsetInMilliseconds() {
                this.playerOffsetInMilliseconds_ = 0;
                z();
                return this;
            }

            public Builder clearSpeechmarksData() {
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.speechmarksData_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
            public int getPlayerOffsetInMilliseconds() {
                return this.playerOffsetInMilliseconds_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
            public SpeechmarksData getSpeechmarksData(int i) {
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                return g2Var == null ? this.speechmarksData_.get(i) : g2Var.o(i);
            }

            public SpeechmarksData.Builder getSpeechmarksDataBuilder(int i) {
                return E().l(i);
            }

            public List<SpeechmarksData.Builder> getSpeechmarksDataBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
            public int getSpeechmarksDataCount() {
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                return g2Var == null ? this.speechmarksData_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
            public List<SpeechmarksData> getSpeechmarksDataList() {
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.speechmarksData_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
            public SpeechmarksDataOrBuilder getSpeechmarksDataOrBuilder(int i) {
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                return g2Var == null ? this.speechmarksData_.get(i) : (SpeechmarksDataOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
            public List<? extends SpeechmarksDataOrBuilder> getSpeechmarksDataOrBuilderList() {
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.speechmarksData_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return AlexaGadgetSpeechData.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_fieldAccessorTable.d(SpeechmarksDirectivePayloadProto.class, Builder.class);
            }

            public Builder removeSpeechmarksData(int i) {
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.speechmarksData_.remove(i);
                z();
                return this;
            }

            public Builder setPlayerOffsetInMilliseconds(int i) {
                this.playerOffsetInMilliseconds_ = i;
                z();
                return this;
            }

            public Builder setSpeechmarksData(int i, SpeechmarksData speechmarksData) {
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, speechmarksData);
                    return this;
                }
                speechmarksData.getClass();
                C();
                this.speechmarksData_.set(i, speechmarksData);
                z();
                return this;
            }

            private Builder() {
                this.speechmarksData_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7537addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SpeechmarksDirectivePayloadProto m7539build() throws v2 {
                SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProtoM7541buildPartial = m7541buildPartial();
                if (speechmarksDirectivePayloadProtoM7541buildPartial.isInitialized()) {
                    return speechmarksDirectivePayloadProtoM7541buildPartial;
                }
                throw com.google.protobuf.a.a.k(speechmarksDirectivePayloadProtoM7541buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SpeechmarksDirectivePayloadProto m7541buildPartial() {
                SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProto = new SpeechmarksDirectivePayloadProto(this);
                speechmarksDirectivePayloadProto.playerOffsetInMilliseconds_ = this.playerOffsetInMilliseconds_;
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                if (g2Var == null) {
                    if ((this.bitField0_ & 1) != 0) {
                        this.speechmarksData_ = Collections.unmodifiableList(this.speechmarksData_);
                        this.bitField0_ &= -2;
                    }
                    speechmarksDirectivePayloadProto.speechmarksData_ = this.speechmarksData_;
                } else {
                    speechmarksDirectivePayloadProto.speechmarksData_ = g2Var.g();
                }
                y();
                return speechmarksDirectivePayloadProto;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7547clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SpeechmarksDirectivePayloadProto mo7531getDefaultInstanceForType() {
                return SpeechmarksDirectivePayloadProto.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7567setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7569setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7571setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public SpeechmarksData.Builder addSpeechmarksDataBuilder(int i) {
                return E().c(i, SpeechmarksData.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7550clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m7565mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.speechmarksData_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7545clear() {
                super.clear();
                this.playerOffsetInMilliseconds_ = 0;
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                if (g2Var == null) {
                    this.speechmarksData_ = Collections.EMPTY_LIST;
                } else {
                    this.speechmarksData_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                return this;
            }

            public Builder addSpeechmarksData(int i, SpeechmarksData speechmarksData) {
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                if (g2Var == null) {
                    speechmarksData.getClass();
                    C();
                    this.speechmarksData_.add(i, speechmarksData);
                    z();
                    return this;
                }
                g2Var.e(i, speechmarksData);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7556clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7560mergeFrom(h1 h1Var) {
                if (h1Var instanceof SpeechmarksDirectivePayloadProto) {
                    return mergeFrom((SpeechmarksDirectivePayloadProto) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setSpeechmarksData(int i, SpeechmarksData.Builder builder) {
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                if (g2Var == null) {
                    C();
                    this.speechmarksData_.set(i, builder.m7581build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m7581build());
                return this;
            }

            public Builder mergeFrom(SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProto) {
                if (speechmarksDirectivePayloadProto == SpeechmarksDirectivePayloadProto.getDefaultInstance()) {
                    return this;
                }
                if (speechmarksDirectivePayloadProto.getPlayerOffsetInMilliseconds() != 0) {
                    setPlayerOffsetInMilliseconds(speechmarksDirectivePayloadProto.getPlayerOffsetInMilliseconds());
                }
                if (this.speechmarksDataBuilder_ == null) {
                    if (!speechmarksDirectivePayloadProto.speechmarksData_.isEmpty()) {
                        if (this.speechmarksData_.isEmpty()) {
                            this.speechmarksData_ = speechmarksDirectivePayloadProto.speechmarksData_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.speechmarksData_.addAll(speechmarksDirectivePayloadProto.speechmarksData_);
                        }
                        z();
                    }
                } else if (!speechmarksDirectivePayloadProto.speechmarksData_.isEmpty()) {
                    if (this.speechmarksDataBuilder_.u()) {
                        this.speechmarksDataBuilder_.i();
                        this.speechmarksDataBuilder_ = null;
                        this.speechmarksData_ = speechmarksDirectivePayloadProto.speechmarksData_;
                        this.bitField0_ &= -2;
                        this.speechmarksDataBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.speechmarksDataBuilder_.b(speechmarksDirectivePayloadProto.speechmarksData_);
                    }
                }
                m7565mergeUnknownFields(speechmarksDirectivePayloadProto.getUnknownFields());
                z();
                return this;
            }

            public Builder addSpeechmarksData(SpeechmarksData.Builder builder) {
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                if (g2Var == null) {
                    C();
                    this.speechmarksData_.add(builder.m7581build());
                    z();
                    return this;
                }
                g2Var.f(builder.m7581build());
                return this;
            }

            public Builder addSpeechmarksData(int i, SpeechmarksData.Builder builder) {
                g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                if (g2Var == null) {
                    C();
                    this.speechmarksData_.add(i, builder.m7581build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m7581build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m7562mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    SpeechmarksData speechmarksDataB = kVar.B(SpeechmarksData.parser(), zVar);
                                    g2<SpeechmarksData, SpeechmarksData.Builder, SpeechmarksDataOrBuilder> g2Var = this.speechmarksDataBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.speechmarksData_.add(speechmarksDataB);
                                    } else {
                                        g2Var.f(speechmarksDataB);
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

        private SpeechmarksDirectivePayloadProto(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SpeechmarksDirectivePayloadProto speechmarksDirectivePayloadProto) {
            return DEFAULT_INSTANCE.m7535toBuilder().mergeFrom(speechmarksDirectivePayloadProto);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SpeechmarksDirectivePayloadProto) PARSER.l(byteBuffer, zVar);
        }

        public static SpeechmarksDirectivePayloadProto parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SpeechmarksDirectivePayloadProto) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaGadgetSpeechData.SpeechmarksDirectivePayloadProtoOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SpeechmarksDirectivePayloadProto mo7531getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7533newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m7535toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SpeechmarksDirectivePayloadProto() {
            this.memoizedIsInitialized = (byte) -1;
            this.speechmarksData_ = Collections.EMPTY_LIST;
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SpeechmarksDirectivePayloadProto) PARSER.b(jVar, zVar);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(byte[] bArr) throws n0 {
            return (SpeechmarksDirectivePayloadProto) PARSER.a(bArr);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SpeechmarksDirectivePayloadProto) PARSER.m(bArr, zVar);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static SpeechmarksDirectivePayloadProto parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface SpeechmarksDirectivePayloadProtoOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo7531getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo7531getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        int getPlayerOffsetInMilliseconds();

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        SpeechmarksDirectivePayloadProto.SpeechmarksData getSpeechmarksData(int i);

        int getSpeechmarksDataCount();

        List<SpeechmarksDirectivePayloadProto.SpeechmarksData> getSpeechmarksDataList();

        SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder getSpeechmarksDataOrBuilder(int i);

        List<? extends SpeechmarksDirectivePayloadProto.SpeechmarksDataOrBuilder> getSpeechmarksDataOrBuilderList();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        com.google.protobuf.q.b bVar = (com.google.protobuf.q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_fieldAccessorTable = new k0.g(bVar, new String[]{"PlayerOffsetInMilliseconds", "SpeechmarksData"});
        com.google.protobuf.q.b bVar2 = (com.google.protobuf.q.b) bVar.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SpeechmarksDirectivePayloadProto_SpeechmarksData_fieldAccessorTable = new k0.g(bVar2, new String[]{"StartOffsetInMilliSeconds", "Type", "Value"});
    }

    private AlexaGadgetSpeechData() {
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
