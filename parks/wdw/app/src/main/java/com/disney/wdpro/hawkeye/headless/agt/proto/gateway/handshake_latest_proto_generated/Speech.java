package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.h1;
import com.google.protobuf.k;
import com.google.protobuf.k0;
import com.google.protobuf.k1;
import com.google.protobuf.l2;
import com.google.protobuf.m;
import com.google.protobuf.m0;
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
public final class Speech {
    private static q.h descriptor = q.h.q(new String[]{"\n\fspeech.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\u001a\fcommon.proto\"»\u0003\n\u000fSpeechInitiator\u0012x\n\u0004type\u0018\u0001 \u0001(\u000e2j.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SpeechInitiator.Type\u0012\u0081\u0001\n\twake_word\u0018\u0002 \u0001(\u000b2n.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SpeechInitiator.WakeWord\u001am\n\bWakeWord\u0012\u001e\n\u0016start_index_in_samples\u0018\u0001 \u0001(\r\u0012\u001c\n\u0014end_index_in_samples\u0018\u0002 \u0001(\r\u0012\u0011\n\tnear_miss\u0018\u0003 \u0001(\b\u0012\u0010\n\bmetadata\u0018\u0004 \u0001(\f\";\n\u0004Type\u0012\b\n\u0004NONE\u0010\u0000\u0012\u0012\n\u000ePRESS_AND_HOLD\u0010\u0001\u0012\u0007\n\u0003TAP\u0010\u0003\u0012\f\n\bWAKEWORD\u0010\u0004\"ý\u0002\n\u000eSpeechSettings\u0012y\n\raudio_profile\u0018\u0001 \u0001(\u000e2b.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.AudioProfile\u0012w\n\faudio_format\u0018\u0002 \u0001(\u000e2a.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.AudioFormat\u0012w\n\faudio_source\u0018\u0003 \u0001(\u000e2a.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.AudioSource\"\u0014\n\u0006Dialog\u0012\n\n\u0002id\u0018\u0001 \u0001(\r\"ý\u0001\n\u000eSpeechProvider\u0012}\n\u000fspeech_settings\u0018\u0001 \u0001(\u000b2d.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SpeechSettings\u0012l\n\u0006dialog\u0018\u0002 \u0001(\u000b2\\.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Dialog\"ª\u0003\n\u000bStartSpeech\u0012v\n\bsettings\u0018\u0001 \u0001(\u000b2d.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SpeechSettings\u0012x\n\tinitiator\u0018\u0002 \u0001(\u000b2e.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SpeechInitiator\u0012l\n\u0006dialog\u0018\u0003 \u0001(\u000b2\\.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Dialog\u0012\u001e\n\u0016suppressEndpointEarcon\u0018\u0004 \u0001(\b\u0012\u001b\n\u0013suppressStartEarcon\u0018\u0005 \u0001(\b\"}\n\rProvideSpeech\u0012l\n\u0006dialog\u0018\u0001 \u0001(\u000b2\\.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Dialog\"ï\u0001\n\nStopSpeech\u0012s\n\nerror_code\u0018\u0001 \u0001(\u000e2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ErrorCode\u0012l\n\u0006dialog\u0018\u0002 \u0001(\u000b2\\.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Dialog\"~\n\u000eEndpointSpeech\u0012l\n\u0006dialog\u0018\u0001 \u0001(\u000b2\\.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Dialog\"\u0085\u0001\n\u0011NotifySpeechState\u0012p\n\u0005state\u0018\u0001 \u0001(\u000e2a.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SpeechState*,\n\u000bAudioSource\u0012\n\n\u0006STREAM\u0010\u0000\u0012\u0011\n\rBLUETOOTH_SCO\u0010\u0001*=\n\fAudioProfile\u0012\u000e\n\nCLOSE_TALK\u0010\u0000\u0012\u000e\n\nNEAR_FIELD\u0010\u0001\u0012\r\n\tFAR_FIELD\u0010\u0002*s\n\u000bAudioFormat\u0012\u0016\n\u0012PCM_L16_16KHZ_MONO\u0010\u0000\u0012 \n\u001cOPUS_16KHZ_32KBPS_CBR_0_20MS\u0010\u0001\u0012 \n\u001cOPUS_16KHZ_16KBPS_CBR_0_20MS\u0010\u0002\u0012\b\n\u0004MSBC\u0010\u0003*D\n\u000bSpeechState\u0012\b\n\u0004IDLE\u0010\u0000\u0012\r\n\tLISTENING\u0010\u0001\u0012\u000e\n\nPROCESSING\u0010\u0002\u0012\f\n\bSPEAKING\u0010\u0003b\u0006proto3"}, new q.h[]{Common.getDescriptor()});
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_fieldAccessorTable;

    public enum AudioFormat implements m0.c {
        PCM_L16_16KHZ_MONO(0),
        OPUS_16KHZ_32KBPS_CBR_0_20MS(1),
        OPUS_16KHZ_16KBPS_CBR_0_20MS(2),
        MSBC(3),
        UNRECOGNIZED(-1);

        public static final int MSBC_VALUE = 3;
        public static final int OPUS_16KHZ_16KBPS_CBR_0_20MS_VALUE = 2;
        public static final int OPUS_16KHZ_32KBPS_CBR_0_20MS_VALUE = 1;
        public static final int PCM_L16_16KHZ_MONO_VALUE = 0;
        private final int value;
        private static final m0.d<AudioFormat> internalValueMap = new a();
        private static final AudioFormat[] VALUES = values();

        class a implements m0.d<AudioFormat> {
            a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AudioFormat findValueByNumber(int i) {
                return AudioFormat.forNumber(i);
            }
        }

        AudioFormat(int i) {
            this.value = i;
        }

        public static AudioFormat forNumber(int i) {
            if (i == 0) {
                return PCM_L16_16KHZ_MONO;
            }
            if (i == 1) {
                return OPUS_16KHZ_32KBPS_CBR_0_20MS;
            }
            if (i == 2) {
                return OPUS_16KHZ_16KBPS_CBR_0_20MS;
            }
            if (i != 3) {
                return null;
            }
            return MSBC;
        }

        public static final q.e getDescriptor() {
            return (q.e) Speech.getDescriptor().i().get(2);
        }

        public static m0.d<AudioFormat> internalGetValueMap() {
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
        public static AudioFormat valueOf(int i) {
            return forNumber(i);
        }

        public static AudioFormat valueOf(q.f fVar) {
            if (fVar.g() == getDescriptor()) {
                if (fVar.f() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[fVar.f()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public enum AudioProfile implements m0.c {
        CLOSE_TALK(0),
        NEAR_FIELD(1),
        FAR_FIELD(2),
        UNRECOGNIZED(-1);

        public static final int CLOSE_TALK_VALUE = 0;
        public static final int FAR_FIELD_VALUE = 2;
        public static final int NEAR_FIELD_VALUE = 1;
        private final int value;
        private static final m0.d<AudioProfile> internalValueMap = new a();
        private static final AudioProfile[] VALUES = values();

        class a implements m0.d<AudioProfile> {
            a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AudioProfile findValueByNumber(int i) {
                return AudioProfile.forNumber(i);
            }
        }

        AudioProfile(int i) {
            this.value = i;
        }

        public static AudioProfile forNumber(int i) {
            if (i == 0) {
                return CLOSE_TALK;
            }
            if (i == 1) {
                return NEAR_FIELD;
            }
            if (i != 2) {
                return null;
            }
            return FAR_FIELD;
        }

        public static final q.e getDescriptor() {
            return (q.e) Speech.getDescriptor().i().get(1);
        }

        public static m0.d<AudioProfile> internalGetValueMap() {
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
        public static AudioProfile valueOf(int i) {
            return forNumber(i);
        }

        public static AudioProfile valueOf(q.f fVar) {
            if (fVar.g() == getDescriptor()) {
                if (fVar.f() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[fVar.f()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public enum AudioSource implements m0.c {
        STREAM(0),
        BLUETOOTH_SCO(1),
        UNRECOGNIZED(-1);

        public static final int BLUETOOTH_SCO_VALUE = 1;
        public static final int STREAM_VALUE = 0;
        private final int value;
        private static final m0.d<AudioSource> internalValueMap = new a();
        private static final AudioSource[] VALUES = values();

        class a implements m0.d<AudioSource> {
            a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public AudioSource findValueByNumber(int i) {
                return AudioSource.forNumber(i);
            }
        }

        AudioSource(int i) {
            this.value = i;
        }

        public static AudioSource forNumber(int i) {
            if (i == 0) {
                return STREAM;
            }
            if (i != 1) {
                return null;
            }
            return BLUETOOTH_SCO;
        }

        public static final q.e getDescriptor() {
            return (q.e) Speech.getDescriptor().i().get(0);
        }

        public static m0.d<AudioSource> internalGetValueMap() {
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
        public static AudioSource valueOf(int i) {
            return forNumber(i);
        }

        public static AudioSource valueOf(q.f fVar) {
            if (fVar.g() == getDescriptor()) {
                if (fVar.f() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[fVar.f()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public static final class Dialog extends k0 implements DialogOrBuilder {
        public static final int ID_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int id_;
        private byte memoizedIsInitialized;
        private static final Dialog DEFAULT_INSTANCE = new Dialog();
        private static final y1<Dialog> PARSER = new a();

        class a extends com.google.protobuf.c<Dialog> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Dialog j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Dialog.newBuilder();
                try {
                    builderNewBuilder.m4988mergeFrom(kVar, zVar);
                    return builderNewBuilder.m4967buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m4967buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m4967buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m4967buildPartial());
                }
            }
        }

        public static Dialog getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4961toBuilder();
        }

        public static Dialog parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static Dialog parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Dialog) PARSER.i(byteBuffer);
        }

        public static y1<Dialog> parser() {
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
            if (!(obj instanceof Dialog)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            Dialog dialog = (Dialog) obj;
            return getId() == dialog.getId() && getUnknownFields().equals(dialog.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.DialogOrBuilder
        public int getId() {
            return this.id_;
        }

        public y1<Dialog> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.id_;
            int iX = (i2 != 0 ? m.X(1, i2) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iX;
            return iX;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.DialogOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getId()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.DialogOrBuilder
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
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_fieldAccessorTable.d(Dialog.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.id_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new Dialog();
        }

        public static final class Builder extends k0.b<Builder> implements DialogOrBuilder {
            private int id_;

            public static final q.b getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_descriptor;
            }

            public Builder clearId() {
                this.id_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.DialogOrBuilder
            public q.b getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.DialogOrBuilder
            public int getId() {
                return this.id_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.DialogOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_fieldAccessorTable.d(Dialog.class, Builder.class);
            }

            public Builder setId(int i) {
                this.id_ = i;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4963addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Dialog m4965build() throws v2 {
                Dialog dialogM4967buildPartial = m4967buildPartial();
                if (dialogM4967buildPartial.isInitialized()) {
                    return dialogM4967buildPartial;
                }
                throw com.google.protobuf.a.a.k(dialogM4967buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Dialog m4967buildPartial() {
                Dialog dialog = new Dialog(this);
                dialog.id_ = this.id_;
                y();
                return dialog;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4973clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.DialogOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Dialog mo4957getDefaultInstanceForType() {
                return Dialog.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4993setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4995setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4997setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4976clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4991mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4971clear() {
                super.clear();
                this.id_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4982clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4986mergeFrom(h1 h1Var) {
                if (h1Var instanceof Dialog) {
                    return mergeFrom((Dialog) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(Dialog dialog) {
                if (dialog == Dialog.getDefaultInstance()) {
                    return this;
                }
                if (dialog.getId() != 0) {
                    setId(dialog.getId());
                }
                m4991mergeUnknownFields(dialog.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4988mergeFrom(k kVar, z zVar) throws IOException {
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
                                    this.id_ = kVar.M();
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

        private Dialog(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Dialog dialog) {
            return DEFAULT_INSTANCE.m4961toBuilder().mergeFrom(dialog);
        }

        public static Dialog parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Dialog) PARSER.l(byteBuffer, zVar);
        }

        public static Dialog parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static Dialog parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Dialog) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.DialogOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Dialog mo4957getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4959newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4961toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Dialog() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Dialog parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Dialog) PARSER.b(jVar, zVar);
        }

        public static Dialog parseFrom(byte[] bArr) throws n0 {
            return (Dialog) PARSER.a(bArr);
        }

        public static Dialog parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Dialog) PARSER.m(bArr, zVar);
        }

        public static Dialog parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static Dialog parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static Dialog parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static Dialog parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface DialogOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo4957getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo4957getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        int getId();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class EndpointSpeech extends k0 implements EndpointSpeechOrBuilder {
        public static final int DIALOG_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private Dialog dialog_;
        private byte memoizedIsInitialized;
        private static final EndpointSpeech DEFAULT_INSTANCE = new EndpointSpeech();
        private static final y1<EndpointSpeech> PARSER = new a();

        class a extends com.google.protobuf.c<EndpointSpeech> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public EndpointSpeech j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = EndpointSpeech.newBuilder();
                try {
                    builderNewBuilder.m5030mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5009buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5009buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5009buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5009buildPartial());
                }
            }
        }

        public static EndpointSpeech getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5003toBuilder();
        }

        public static EndpointSpeech parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static EndpointSpeech parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (EndpointSpeech) PARSER.i(byteBuffer);
        }

        public static y1<EndpointSpeech> parser() {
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
            if (!(obj instanceof EndpointSpeech)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            EndpointSpeech endpointSpeech = (EndpointSpeech) obj;
            if (hasDialog() != endpointSpeech.hasDialog()) {
                return false;
            }
            return (!hasDialog() || getDialog().equals(endpointSpeech.getDialog())) && getUnknownFields().equals(endpointSpeech.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
        public Dialog getDialog() {
            Dialog dialog = this.dialog_;
            return dialog == null ? Dialog.getDefaultInstance() : dialog;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
        public DialogOrBuilder getDialogOrBuilder() {
            return getDialog();
        }

        public y1<EndpointSpeech> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = (this.dialog_ != null ? m.G(1, getDialog()) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iG;
            return iG;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
        public boolean hasDialog() {
            return this.dialog_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasDialog()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getDialog().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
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
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_fieldAccessorTable.d(EndpointSpeech.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.dialog_ != null) {
                mVar.J0(1, getDialog());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new EndpointSpeech();
        }

        public static final class Builder extends k0.b<Builder> implements EndpointSpeechOrBuilder {
            private l2<Dialog, Dialog.Builder, DialogOrBuilder> dialogBuilder_;
            private Dialog dialog_;

            private l2<Dialog, Dialog.Builder, DialogOrBuilder> C() {
                if (this.dialogBuilder_ == null) {
                    this.dialogBuilder_ = new l2<>(getDialog(), p(), w());
                    this.dialog_ = null;
                }
                return this.dialogBuilder_;
            }

            public static final q.b getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_descriptor;
            }

            public Builder clearDialog() {
                if (this.dialogBuilder_ == null) {
                    this.dialog_ = null;
                    z();
                    return this;
                }
                this.dialog_ = null;
                this.dialogBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
            public q.b getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
            public Dialog getDialog() {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                Dialog dialog = this.dialog_;
                return dialog == null ? Dialog.getDefaultInstance() : dialog;
            }

            public Dialog.Builder getDialogBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
            public DialogOrBuilder getDialogOrBuilder() {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    return (DialogOrBuilder) l2Var.g();
                }
                Dialog dialog = this.dialog_;
                return dialog == null ? Dialog.getDefaultInstance() : dialog;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
            public boolean hasDialog() {
                return (this.dialogBuilder_ == null && this.dialog_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeDialog(Dialog dialog) {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    l2Var.h(dialog);
                    return this;
                }
                Dialog dialog2 = this.dialog_;
                if (dialog2 != null) {
                    this.dialog_ = Dialog.newBuilder(dialog2).mergeFrom(dialog).m4967buildPartial();
                } else {
                    this.dialog_ = dialog;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_fieldAccessorTable.d(EndpointSpeech.class, Builder.class);
            }

            public Builder setDialog(Dialog dialog) {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    l2Var.j(dialog);
                    return this;
                }
                dialog.getClass();
                this.dialog_ = dialog;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5005addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public EndpointSpeech m5007build() throws v2 {
                EndpointSpeech endpointSpeechM5009buildPartial = m5009buildPartial();
                if (endpointSpeechM5009buildPartial.isInitialized()) {
                    return endpointSpeechM5009buildPartial;
                }
                throw com.google.protobuf.a.a.k(endpointSpeechM5009buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public EndpointSpeech m5009buildPartial() {
                EndpointSpeech endpointSpeech = new EndpointSpeech(this);
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var == null) {
                    endpointSpeech.dialog_ = this.dialog_;
                } else {
                    endpointSpeech.dialog_ = l2Var.b();
                }
                y();
                return endpointSpeech;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5015clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public EndpointSpeech mo4999getDefaultInstanceForType() {
                return EndpointSpeech.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5035setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5037setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5039setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5018clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5033mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5013clear() {
                super.clear();
                if (this.dialogBuilder_ == null) {
                    this.dialog_ = null;
                    return this;
                }
                this.dialog_ = null;
                this.dialogBuilder_ = null;
                return this;
            }

            public Builder setDialog(Dialog.Builder builder) {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var == null) {
                    this.dialog_ = builder.m4965build();
                    z();
                    return this;
                }
                l2Var.j(builder.m4965build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5024clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5028mergeFrom(h1 h1Var) {
                if (h1Var instanceof EndpointSpeech) {
                    return mergeFrom((EndpointSpeech) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(EndpointSpeech endpointSpeech) {
                if (endpointSpeech == EndpointSpeech.getDefaultInstance()) {
                    return this;
                }
                if (endpointSpeech.hasDialog()) {
                    mergeDialog(endpointSpeech.getDialog());
                }
                m5033mergeUnknownFields(endpointSpeech.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5030mergeFrom(k kVar, z zVar) throws IOException {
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

        private EndpointSpeech(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(EndpointSpeech endpointSpeech) {
            return DEFAULT_INSTANCE.m5003toBuilder().mergeFrom(endpointSpeech);
        }

        public static EndpointSpeech parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (EndpointSpeech) PARSER.l(byteBuffer, zVar);
        }

        public static EndpointSpeech parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static EndpointSpeech parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (EndpointSpeech) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public EndpointSpeech mo4999getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5001newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5003toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private EndpointSpeech() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static EndpointSpeech parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (EndpointSpeech) PARSER.b(jVar, zVar);
        }

        public static EndpointSpeech parseFrom(byte[] bArr) throws n0 {
            return (EndpointSpeech) PARSER.a(bArr);
        }

        public static EndpointSpeech parseFrom(byte[] bArr, z zVar) throws n0 {
            return (EndpointSpeech) PARSER.m(bArr, zVar);
        }

        public static EndpointSpeech parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static EndpointSpeech parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static EndpointSpeech parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static EndpointSpeech parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface EndpointSpeechOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo4999getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo4999getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        Dialog getDialog();

        DialogOrBuilder getDialogOrBuilder();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        boolean hasDialog();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class NotifySpeechState extends k0 implements NotifySpeechStateOrBuilder {
        private static final NotifySpeechState DEFAULT_INSTANCE = new NotifySpeechState();
        private static final y1<NotifySpeechState> PARSER = new a();
        public static final int STATE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int state_;

        class a extends com.google.protobuf.c<NotifySpeechState> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public NotifySpeechState j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = NotifySpeechState.newBuilder();
                try {
                    builderNewBuilder.m5072mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5051buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5051buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5051buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5051buildPartial());
                }
            }
        }

        public static NotifySpeechState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5045toBuilder();
        }

        public static NotifySpeechState parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static NotifySpeechState parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (NotifySpeechState) PARSER.i(byteBuffer);
        }

        public static y1<NotifySpeechState> parser() {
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
            if (!(obj instanceof NotifySpeechState)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            NotifySpeechState notifySpeechState = (NotifySpeechState) obj;
            return this.state_ == notifySpeechState.state_ && getUnknownFields().equals(notifySpeechState.getUnknownFields());
        }

        public y1<NotifySpeechState> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.state_ != SpeechState.IDLE.getNumber() ? m.l(1, this.state_) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iL;
            return iL;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.NotifySpeechStateOrBuilder
        public SpeechState getState() {
            SpeechState speechStateValueOf = SpeechState.valueOf(this.state_);
            return speechStateValueOf == null ? SpeechState.UNRECOGNIZED : speechStateValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.NotifySpeechStateOrBuilder
        public int getStateValue() {
            return this.state_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.NotifySpeechStateOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.state_) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.NotifySpeechStateOrBuilder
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
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_fieldAccessorTable.d(NotifySpeechState.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.state_ != SpeechState.IDLE.getNumber()) {
                mVar.t0(1, this.state_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new NotifySpeechState();
        }

        public static final class Builder extends k0.b<Builder> implements NotifySpeechStateOrBuilder {
            private int state_;

            public static final q.b getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_descriptor;
            }

            public Builder clearState() {
                this.state_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.NotifySpeechStateOrBuilder
            public q.b getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.NotifySpeechStateOrBuilder
            public SpeechState getState() {
                SpeechState speechStateValueOf = SpeechState.valueOf(this.state_);
                return speechStateValueOf == null ? SpeechState.UNRECOGNIZED : speechStateValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.NotifySpeechStateOrBuilder
            public int getStateValue() {
                return this.state_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.NotifySpeechStateOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_fieldAccessorTable.d(NotifySpeechState.class, Builder.class);
            }

            public Builder setState(SpeechState speechState) {
                speechState.getClass();
                this.state_ = speechState.getNumber();
                z();
                return this;
            }

            public Builder setStateValue(int i) {
                this.state_ = i;
                z();
                return this;
            }

            private Builder() {
                this.state_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5047addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifySpeechState m5049build() throws v2 {
                NotifySpeechState notifySpeechStateM5051buildPartial = m5051buildPartial();
                if (notifySpeechStateM5051buildPartial.isInitialized()) {
                    return notifySpeechStateM5051buildPartial;
                }
                throw com.google.protobuf.a.a.k(notifySpeechStateM5051buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifySpeechState m5051buildPartial() {
                NotifySpeechState notifySpeechState = new NotifySpeechState(this);
                notifySpeechState.state_ = this.state_;
                y();
                return notifySpeechState;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5057clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.NotifySpeechStateOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifySpeechState mo5041getDefaultInstanceForType() {
                return NotifySpeechState.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5077setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5079setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5081setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5060clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5075mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.state_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5055clear() {
                super.clear();
                this.state_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5066clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5070mergeFrom(h1 h1Var) {
                if (h1Var instanceof NotifySpeechState) {
                    return mergeFrom((NotifySpeechState) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(NotifySpeechState notifySpeechState) {
                if (notifySpeechState == NotifySpeechState.getDefaultInstance()) {
                    return this;
                }
                if (notifySpeechState.state_ != 0) {
                    setStateValue(notifySpeechState.getStateValue());
                }
                m5075mergeUnknownFields(notifySpeechState.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5072mergeFrom(k kVar, z zVar) throws IOException {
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
                                    this.state_ = kVar.u();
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

        private NotifySpeechState(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(NotifySpeechState notifySpeechState) {
            return DEFAULT_INSTANCE.m5045toBuilder().mergeFrom(notifySpeechState);
        }

        public static NotifySpeechState parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (NotifySpeechState) PARSER.l(byteBuffer, zVar);
        }

        public static NotifySpeechState parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static NotifySpeechState parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (NotifySpeechState) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.NotifySpeechStateOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public NotifySpeechState mo5041getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5043newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5045toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private NotifySpeechState() {
            this.memoizedIsInitialized = (byte) -1;
            this.state_ = 0;
        }

        public static NotifySpeechState parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (NotifySpeechState) PARSER.b(jVar, zVar);
        }

        public static NotifySpeechState parseFrom(byte[] bArr) throws n0 {
            return (NotifySpeechState) PARSER.a(bArr);
        }

        public static NotifySpeechState parseFrom(byte[] bArr, z zVar) throws n0 {
            return (NotifySpeechState) PARSER.m(bArr, zVar);
        }

        public static NotifySpeechState parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static NotifySpeechState parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static NotifySpeechState parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static NotifySpeechState parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface NotifySpeechStateOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5041getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5041getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        SpeechState getState();

        int getStateValue();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class ProvideSpeech extends k0 implements ProvideSpeechOrBuilder {
        public static final int DIALOG_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private Dialog dialog_;
        private byte memoizedIsInitialized;
        private static final ProvideSpeech DEFAULT_INSTANCE = new ProvideSpeech();
        private static final y1<ProvideSpeech> PARSER = new a();

        class a extends com.google.protobuf.c<ProvideSpeech> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public ProvideSpeech j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = ProvideSpeech.newBuilder();
                try {
                    builderNewBuilder.m5114mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5093buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5093buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5093buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5093buildPartial());
                }
            }
        }

        public static ProvideSpeech getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5087toBuilder();
        }

        public static ProvideSpeech parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static ProvideSpeech parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ProvideSpeech) PARSER.i(byteBuffer);
        }

        public static y1<ProvideSpeech> parser() {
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
            if (!(obj instanceof ProvideSpeech)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            ProvideSpeech provideSpeech = (ProvideSpeech) obj;
            if (hasDialog() != provideSpeech.hasDialog()) {
                return false;
            }
            return (!hasDialog() || getDialog().equals(provideSpeech.getDialog())) && getUnknownFields().equals(provideSpeech.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
        public Dialog getDialog() {
            Dialog dialog = this.dialog_;
            return dialog == null ? Dialog.getDefaultInstance() : dialog;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
        public DialogOrBuilder getDialogOrBuilder() {
            return getDialog();
        }

        public y1<ProvideSpeech> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = (this.dialog_ != null ? m.G(1, getDialog()) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iG;
            return iG;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
        public boolean hasDialog() {
            return this.dialog_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasDialog()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getDialog().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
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
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_fieldAccessorTable.d(ProvideSpeech.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.dialog_ != null) {
                mVar.J0(1, getDialog());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new ProvideSpeech();
        }

        public static final class Builder extends k0.b<Builder> implements ProvideSpeechOrBuilder {
            private l2<Dialog, Dialog.Builder, DialogOrBuilder> dialogBuilder_;
            private Dialog dialog_;

            private l2<Dialog, Dialog.Builder, DialogOrBuilder> C() {
                if (this.dialogBuilder_ == null) {
                    this.dialogBuilder_ = new l2<>(getDialog(), p(), w());
                    this.dialog_ = null;
                }
                return this.dialogBuilder_;
            }

            public static final q.b getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_descriptor;
            }

            public Builder clearDialog() {
                if (this.dialogBuilder_ == null) {
                    this.dialog_ = null;
                    z();
                    return this;
                }
                this.dialog_ = null;
                this.dialogBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
            public q.b getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
            public Dialog getDialog() {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                Dialog dialog = this.dialog_;
                return dialog == null ? Dialog.getDefaultInstance() : dialog;
            }

            public Dialog.Builder getDialogBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
            public DialogOrBuilder getDialogOrBuilder() {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    return (DialogOrBuilder) l2Var.g();
                }
                Dialog dialog = this.dialog_;
                return dialog == null ? Dialog.getDefaultInstance() : dialog;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
            public boolean hasDialog() {
                return (this.dialogBuilder_ == null && this.dialog_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeDialog(Dialog dialog) {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    l2Var.h(dialog);
                    return this;
                }
                Dialog dialog2 = this.dialog_;
                if (dialog2 != null) {
                    this.dialog_ = Dialog.newBuilder(dialog2).mergeFrom(dialog).m4967buildPartial();
                } else {
                    this.dialog_ = dialog;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_fieldAccessorTable.d(ProvideSpeech.class, Builder.class);
            }

            public Builder setDialog(Dialog dialog) {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    l2Var.j(dialog);
                    return this;
                }
                dialog.getClass();
                this.dialog_ = dialog;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5089addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ProvideSpeech m5091build() throws v2 {
                ProvideSpeech provideSpeechM5093buildPartial = m5093buildPartial();
                if (provideSpeechM5093buildPartial.isInitialized()) {
                    return provideSpeechM5093buildPartial;
                }
                throw com.google.protobuf.a.a.k(provideSpeechM5093buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ProvideSpeech m5093buildPartial() {
                ProvideSpeech provideSpeech = new ProvideSpeech(this);
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var == null) {
                    provideSpeech.dialog_ = this.dialog_;
                } else {
                    provideSpeech.dialog_ = l2Var.b();
                }
                y();
                return provideSpeech;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5099clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ProvideSpeech mo5083getDefaultInstanceForType() {
                return ProvideSpeech.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5119setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5121setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5123setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5102clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5117mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5097clear() {
                super.clear();
                if (this.dialogBuilder_ == null) {
                    this.dialog_ = null;
                    return this;
                }
                this.dialog_ = null;
                this.dialogBuilder_ = null;
                return this;
            }

            public Builder setDialog(Dialog.Builder builder) {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var == null) {
                    this.dialog_ = builder.m4965build();
                    z();
                    return this;
                }
                l2Var.j(builder.m4965build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5108clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5112mergeFrom(h1 h1Var) {
                if (h1Var instanceof ProvideSpeech) {
                    return mergeFrom((ProvideSpeech) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(ProvideSpeech provideSpeech) {
                if (provideSpeech == ProvideSpeech.getDefaultInstance()) {
                    return this;
                }
                if (provideSpeech.hasDialog()) {
                    mergeDialog(provideSpeech.getDialog());
                }
                m5117mergeUnknownFields(provideSpeech.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5114mergeFrom(k kVar, z zVar) throws IOException {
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

        private ProvideSpeech(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(ProvideSpeech provideSpeech) {
            return DEFAULT_INSTANCE.m5087toBuilder().mergeFrom(provideSpeech);
        }

        public static ProvideSpeech parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ProvideSpeech) PARSER.l(byteBuffer, zVar);
        }

        public static ProvideSpeech parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static ProvideSpeech parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ProvideSpeech) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ProvideSpeech mo5083getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5085newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5087toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private ProvideSpeech() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ProvideSpeech parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (ProvideSpeech) PARSER.b(jVar, zVar);
        }

        public static ProvideSpeech parseFrom(byte[] bArr) throws n0 {
            return (ProvideSpeech) PARSER.a(bArr);
        }

        public static ProvideSpeech parseFrom(byte[] bArr, z zVar) throws n0 {
            return (ProvideSpeech) PARSER.m(bArr, zVar);
        }

        public static ProvideSpeech parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static ProvideSpeech parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static ProvideSpeech parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static ProvideSpeech parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface ProvideSpeechOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5083getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5083getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        Dialog getDialog();

        DialogOrBuilder getDialogOrBuilder();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        boolean hasDialog();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class SpeechInitiator extends k0 implements SpeechInitiatorOrBuilder {
        private static final SpeechInitiator DEFAULT_INSTANCE = new SpeechInitiator();
        private static final y1<SpeechInitiator> PARSER = new a();
        public static final int TYPE_FIELD_NUMBER = 1;
        public static final int WAKE_WORD_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int type_;
        private WakeWord wakeWord_;

        public enum Type implements m0.c {
            NONE(0),
            PRESS_AND_HOLD(1),
            TAP(3),
            WAKEWORD(4),
            UNRECOGNIZED(-1);

            public static final int NONE_VALUE = 0;
            public static final int PRESS_AND_HOLD_VALUE = 1;
            public static final int TAP_VALUE = 3;
            public static final int WAKEWORD_VALUE = 4;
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
                    return NONE;
                }
                if (i == 1) {
                    return PRESS_AND_HOLD;
                }
                if (i == 3) {
                    return TAP;
                }
                if (i != 4) {
                    return null;
                }
                return WAKEWORD;
            }

            public static final q.e getDescriptor() {
                return (q.e) SpeechInitiator.getDescriptor().j().get(0);
            }

            public static m0.d<Type> internalGetValueMap() {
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
            public static Type valueOf(int i) {
                return forNumber(i);
            }

            public static Type valueOf(q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    if (fVar.f() == -1) {
                        return UNRECOGNIZED;
                    }
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public static final class WakeWord extends k0 implements WakeWordOrBuilder {
            public static final int END_INDEX_IN_SAMPLES_FIELD_NUMBER = 2;
            public static final int METADATA_FIELD_NUMBER = 4;
            public static final int NEAR_MISS_FIELD_NUMBER = 3;
            public static final int START_INDEX_IN_SAMPLES_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private int endIndexInSamples_;
            private byte memoizedIsInitialized;
            private com.google.protobuf.j metadata_;
            private boolean nearMiss_;
            private int startIndexInSamples_;
            private static final WakeWord DEFAULT_INSTANCE = new WakeWord();
            private static final y1<WakeWord> PARSER = new a();

            class a extends com.google.protobuf.c<WakeWord> {
                a() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public WakeWord j(k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = WakeWord.newBuilder();
                    try {
                        builderNewBuilder.m5198mergeFrom(kVar, zVar);
                        return builderNewBuilder.m5177buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m5177buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m5177buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m5177buildPartial());
                    }
                }
            }

            public static WakeWord getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final q.b getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m5171toBuilder();
            }

            public static WakeWord parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.z(PARSER, inputStream);
            }

            public static WakeWord parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (WakeWord) PARSER.i(byteBuffer);
            }

            public static y1<WakeWord> parser() {
                return PARSER;
            }

            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
            public Builder x(k0.c cVar) {
                return new Builder(cVar);
            }

            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof WakeWord)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                WakeWord wakeWord = (WakeWord) obj;
                return getStartIndexInSamples() == wakeWord.getStartIndexInSamples() && getEndIndexInSamples() == wakeWord.getEndIndexInSamples() && getNearMiss() == wakeWord.getNearMiss() && getMetadata().equals(wakeWord.getMetadata()) && getUnknownFields().equals(wakeWord.getUnknownFields());
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
            public int getEndIndexInSamples() {
                return this.endIndexInSamples_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
            public com.google.protobuf.j getMetadata() {
                return this.metadata_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
            public boolean getNearMiss() {
                return this.nearMiss_;
            }

            public y1<WakeWord> getParserForType() {
                return PARSER;
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int i2 = this.startIndexInSamples_;
                int iX = i2 != 0 ? m.X(1, i2) : 0;
                int i3 = this.endIndexInSamples_;
                if (i3 != 0) {
                    iX += m.X(2, i3);
                }
                boolean z = this.nearMiss_;
                if (z) {
                    iX += m.e(3, z);
                }
                if (!this.metadata_.isEmpty()) {
                    iX += m.h(4, this.metadata_);
                }
                int serializedSize = iX + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
            public int getStartIndexInSamples() {
                return this.startIndexInSamples_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            public int hashCode() {
                int i = ((com.google.protobuf.b) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getStartIndexInSamples()) * 37) + 2) * 53) + getEndIndexInSamples()) * 37) + 3) * 53) + m0.c(getNearMiss())) * 37) + 4) * 53) + getMetadata().hashCode()) * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
                return iHashCode;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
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
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_fieldAccessorTable.d(WakeWord.class, Builder.class);
            }

            public void writeTo(m mVar) throws IOException {
                int i = this.startIndexInSamples_;
                if (i != 0) {
                    mVar.Z0(1, i);
                }
                int i2 = this.endIndexInSamples_;
                if (i2 != 0) {
                    mVar.Z0(2, i2);
                }
                boolean z = this.nearMiss_;
                if (z) {
                    mVar.l0(3, z);
                }
                if (!this.metadata_.isEmpty()) {
                    mVar.p0(4, this.metadata_);
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object y(k0.h hVar) {
                return new WakeWord();
            }

            public static final class Builder extends k0.b<Builder> implements WakeWordOrBuilder {
                private int endIndexInSamples_;
                private com.google.protobuf.j metadata_;
                private boolean nearMiss_;
                private int startIndexInSamples_;

                public static final q.b getDescriptor() {
                    return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_descriptor;
                }

                public Builder clearEndIndexInSamples() {
                    this.endIndexInSamples_ = 0;
                    z();
                    return this;
                }

                public Builder clearMetadata() {
                    this.metadata_ = WakeWord.getDefaultInstance().getMetadata();
                    z();
                    return this;
                }

                public Builder clearNearMiss() {
                    this.nearMiss_ = false;
                    z();
                    return this;
                }

                public Builder clearStartIndexInSamples() {
                    this.startIndexInSamples_ = 0;
                    z();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
                public q.b getDescriptorForType() {
                    return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
                public int getEndIndexInSamples() {
                    return this.endIndexInSamples_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
                public com.google.protobuf.j getMetadata() {
                    return this.metadata_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
                public boolean getNearMiss() {
                    return this.nearMiss_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
                public int getStartIndexInSamples() {
                    return this.startIndexInSamples_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                protected k0.g r() {
                    return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_fieldAccessorTable.d(WakeWord.class, Builder.class);
                }

                public Builder setEndIndexInSamples(int i) {
                    this.endIndexInSamples_ = i;
                    z();
                    return this;
                }

                public Builder setMetadata(com.google.protobuf.j jVar) {
                    jVar.getClass();
                    this.metadata_ = jVar;
                    z();
                    return this;
                }

                public Builder setNearMiss(boolean z) {
                    this.nearMiss_ = z;
                    z();
                    return this;
                }

                public Builder setStartIndexInSamples(int i) {
                    this.startIndexInSamples_ = i;
                    z();
                    return this;
                }

                private Builder() {
                    this.metadata_ = com.google.protobuf.j.b;
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5173addRepeatedField(q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public WakeWord m5175build() throws v2 {
                    WakeWord wakeWordM5177buildPartial = m5177buildPartial();
                    if (wakeWordM5177buildPartial.isInitialized()) {
                        return wakeWordM5177buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(wakeWordM5177buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public WakeWord m5177buildPartial() {
                    WakeWord wakeWord = new WakeWord(this);
                    wakeWord.startIndexInSamples_ = this.startIndexInSamples_;
                    wakeWord.endIndexInSamples_ = this.endIndexInSamples_;
                    wakeWord.nearMiss_ = this.nearMiss_;
                    wakeWord.metadata_ = this.metadata_;
                    y();
                    return wakeWord;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5183clearField(q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public WakeWord mo5167getDefaultInstanceForType() {
                    return WakeWord.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5203setField(q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5205setRepeatedField(q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m5207setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5186clearOneof(q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m5201mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                    this.metadata_ = com.google.protobuf.j.b;
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5181clear() {
                    super.clear();
                    this.startIndexInSamples_ = 0;
                    this.endIndexInSamples_ = 0;
                    this.nearMiss_ = false;
                    this.metadata_ = com.google.protobuf.j.b;
                    return this;
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5192clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5196mergeFrom(h1 h1Var) {
                    if (h1Var instanceof WakeWord) {
                        return mergeFrom((WakeWord) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder mergeFrom(WakeWord wakeWord) {
                    if (wakeWord == WakeWord.getDefaultInstance()) {
                        return this;
                    }
                    if (wakeWord.getStartIndexInSamples() != 0) {
                        setStartIndexInSamples(wakeWord.getStartIndexInSamples());
                    }
                    if (wakeWord.getEndIndexInSamples() != 0) {
                        setEndIndexInSamples(wakeWord.getEndIndexInSamples());
                    }
                    if (wakeWord.getNearMiss()) {
                        setNearMiss(wakeWord.getNearMiss());
                    }
                    if (wakeWord.getMetadata() != com.google.protobuf.j.b) {
                        setMetadata(wakeWord.getMetadata());
                    }
                    m5201mergeUnknownFields(wakeWord.getUnknownFields());
                    z();
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5198mergeFrom(k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 8) {
                                        this.startIndexInSamples_ = kVar.M();
                                    } else if (iL == 16) {
                                        this.endIndexInSamples_ = kVar.M();
                                    } else if (iL == 24) {
                                        this.nearMiss_ = kVar.r();
                                    } else if (iL != 34) {
                                        if (!super.A(kVar, zVar, iL)) {
                                        }
                                    } else {
                                        this.metadata_ = kVar.s();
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

            private WakeWord(k0.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(WakeWord wakeWord) {
                return DEFAULT_INSTANCE.m5171toBuilder().mergeFrom(wakeWord);
            }

            public static WakeWord parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (WakeWord) PARSER.l(byteBuffer, zVar);
            }

            public static WakeWord parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.A(PARSER, inputStream, zVar);
            }

            public static WakeWord parseFrom(com.google.protobuf.j jVar) throws n0 {
                return (WakeWord) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public WakeWord mo5167getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5169newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5171toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            private WakeWord() {
                this.memoizedIsInitialized = (byte) -1;
                this.metadata_ = com.google.protobuf.j.b;
            }

            public static WakeWord parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
                return (WakeWord) PARSER.b(jVar, zVar);
            }

            public static WakeWord parseFrom(byte[] bArr) throws n0 {
                return (WakeWord) PARSER.a(bArr);
            }

            public static WakeWord parseFrom(byte[] bArr, z zVar) throws n0 {
                return (WakeWord) PARSER.m(bArr, zVar);
            }

            public static WakeWord parseFrom(InputStream inputStream) throws IOException {
                return k0.D(PARSER, inputStream);
            }

            public static WakeWord parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.E(PARSER, inputStream, zVar);
            }

            public static WakeWord parseFrom(k kVar) throws IOException {
                return k0.B(PARSER, kVar);
            }

            public static WakeWord parseFrom(k kVar, z zVar) throws IOException {
                return k0.C(PARSER, kVar, zVar);
            }
        }

        public interface WakeWordOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo5167getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo5167getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ q.b getDescriptorForType();

            int getEndIndexInSamples();

            /* synthetic */ Object getField(q.g gVar);

            /* synthetic */ String getInitializationErrorString();

            com.google.protobuf.j getMetadata();

            boolean getNearMiss();

            /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

            /* synthetic */ Object getRepeatedField(q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(q.g gVar);

            int getStartIndexInSamples();

            /* synthetic */ x2 getUnknownFields();

            /* synthetic */ boolean hasField(q.g gVar);

            /* synthetic */ boolean hasOneof(q.l lVar);

            /* synthetic */ boolean isInitialized();
        }

        class a extends com.google.protobuf.c<SpeechInitiator> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SpeechInitiator j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SpeechInitiator.newBuilder();
                try {
                    builderNewBuilder.m5156mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5135buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5135buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5135buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5135buildPartial());
                }
            }
        }

        public static SpeechInitiator getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5129toBuilder();
        }

        public static SpeechInitiator parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static SpeechInitiator parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SpeechInitiator) PARSER.i(byteBuffer);
        }

        public static y1<SpeechInitiator> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SpeechInitiator)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SpeechInitiator speechInitiator = (SpeechInitiator) obj;
            if (this.type_ == speechInitiator.type_ && hasWakeWord() == speechInitiator.hasWakeWord()) {
                return (!hasWakeWord() || getWakeWord().equals(speechInitiator.getWakeWord())) && getUnknownFields().equals(speechInitiator.getUnknownFields());
            }
            return false;
        }

        public y1<SpeechInitiator> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = this.type_ != Type.NONE.getNumber() ? m.l(1, this.type_) : 0;
            if (this.wakeWord_ != null) {
                iL += m.G(2, getWakeWord());
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
        public Type getType() {
            Type typeValueOf = Type.valueOf(this.type_);
            return typeValueOf == null ? Type.UNRECOGNIZED : typeValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
        public WakeWord getWakeWord() {
            WakeWord wakeWord = this.wakeWord_;
            return wakeWord == null ? WakeWord.getDefaultInstance() : wakeWord;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
        public WakeWordOrBuilder getWakeWordOrBuilder() {
            return getWakeWord();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
        public boolean hasWakeWord() {
            return this.wakeWord_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.type_;
            if (hasWakeWord()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getWakeWord().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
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
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_fieldAccessorTable.d(SpeechInitiator.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.type_ != Type.NONE.getNumber()) {
                mVar.t0(1, this.type_);
            }
            if (this.wakeWord_ != null) {
                mVar.J0(2, getWakeWord());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new SpeechInitiator();
        }

        public static final class Builder extends k0.b<Builder> implements SpeechInitiatorOrBuilder {
            private int type_;
            private l2<WakeWord, WakeWord.Builder, WakeWordOrBuilder> wakeWordBuilder_;
            private WakeWord wakeWord_;

            private l2<WakeWord, WakeWord.Builder, WakeWordOrBuilder> C() {
                if (this.wakeWordBuilder_ == null) {
                    this.wakeWordBuilder_ = new l2<>(getWakeWord(), p(), w());
                    this.wakeWord_ = null;
                }
                return this.wakeWordBuilder_;
            }

            public static final q.b getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_descriptor;
            }

            public Builder clearType() {
                this.type_ = 0;
                z();
                return this;
            }

            public Builder clearWakeWord() {
                if (this.wakeWordBuilder_ == null) {
                    this.wakeWord_ = null;
                    z();
                    return this;
                }
                this.wakeWord_ = null;
                this.wakeWordBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
            public q.b getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
            public Type getType() {
                Type typeValueOf = Type.valueOf(this.type_);
                return typeValueOf == null ? Type.UNRECOGNIZED : typeValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
            public int getTypeValue() {
                return this.type_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
            public WakeWord getWakeWord() {
                l2<WakeWord, WakeWord.Builder, WakeWordOrBuilder> l2Var = this.wakeWordBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                WakeWord wakeWord = this.wakeWord_;
                return wakeWord == null ? WakeWord.getDefaultInstance() : wakeWord;
            }

            public WakeWord.Builder getWakeWordBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
            public WakeWordOrBuilder getWakeWordOrBuilder() {
                l2<WakeWord, WakeWord.Builder, WakeWordOrBuilder> l2Var = this.wakeWordBuilder_;
                if (l2Var != null) {
                    return (WakeWordOrBuilder) l2Var.g();
                }
                WakeWord wakeWord = this.wakeWord_;
                return wakeWord == null ? WakeWord.getDefaultInstance() : wakeWord;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
            public boolean hasWakeWord() {
                return (this.wakeWordBuilder_ == null && this.wakeWord_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeWakeWord(WakeWord wakeWord) {
                l2<WakeWord, WakeWord.Builder, WakeWordOrBuilder> l2Var = this.wakeWordBuilder_;
                if (l2Var != null) {
                    l2Var.h(wakeWord);
                    return this;
                }
                WakeWord wakeWord2 = this.wakeWord_;
                if (wakeWord2 != null) {
                    this.wakeWord_ = WakeWord.newBuilder(wakeWord2).mergeFrom(wakeWord).m5177buildPartial();
                } else {
                    this.wakeWord_ = wakeWord;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_fieldAccessorTable.d(SpeechInitiator.class, Builder.class);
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

            public Builder setWakeWord(WakeWord wakeWord) {
                l2<WakeWord, WakeWord.Builder, WakeWordOrBuilder> l2Var = this.wakeWordBuilder_;
                if (l2Var != null) {
                    l2Var.j(wakeWord);
                    return this;
                }
                wakeWord.getClass();
                this.wakeWord_ = wakeWord;
                z();
                return this;
            }

            private Builder() {
                this.type_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5131addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SpeechInitiator m5133build() throws v2 {
                SpeechInitiator speechInitiatorM5135buildPartial = m5135buildPartial();
                if (speechInitiatorM5135buildPartial.isInitialized()) {
                    return speechInitiatorM5135buildPartial;
                }
                throw com.google.protobuf.a.a.k(speechInitiatorM5135buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SpeechInitiator m5135buildPartial() {
                SpeechInitiator speechInitiator = new SpeechInitiator(this);
                speechInitiator.type_ = this.type_;
                l2<WakeWord, WakeWord.Builder, WakeWordOrBuilder> l2Var = this.wakeWordBuilder_;
                if (l2Var == null) {
                    speechInitiator.wakeWord_ = this.wakeWord_;
                } else {
                    speechInitiator.wakeWord_ = l2Var.b();
                }
                y();
                return speechInitiator;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5141clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SpeechInitiator mo5125getDefaultInstanceForType() {
                return SpeechInitiator.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5161setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5163setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5165setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5144clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5159mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.type_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5139clear() {
                super.clear();
                this.type_ = 0;
                if (this.wakeWordBuilder_ == null) {
                    this.wakeWord_ = null;
                    return this;
                }
                this.wakeWord_ = null;
                this.wakeWordBuilder_ = null;
                return this;
            }

            public Builder setWakeWord(WakeWord.Builder builder) {
                l2<WakeWord, WakeWord.Builder, WakeWordOrBuilder> l2Var = this.wakeWordBuilder_;
                if (l2Var == null) {
                    this.wakeWord_ = builder.m5175build();
                    z();
                    return this;
                }
                l2Var.j(builder.m5175build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5150clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5154mergeFrom(h1 h1Var) {
                if (h1Var instanceof SpeechInitiator) {
                    return mergeFrom((SpeechInitiator) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SpeechInitiator speechInitiator) {
                if (speechInitiator == SpeechInitiator.getDefaultInstance()) {
                    return this;
                }
                if (speechInitiator.type_ != 0) {
                    setTypeValue(speechInitiator.getTypeValue());
                }
                if (speechInitiator.hasWakeWord()) {
                    mergeWakeWord(speechInitiator.getWakeWord());
                }
                m5159mergeUnknownFields(speechInitiator.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5156mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.type_ = kVar.u();
                                } else if (iL != 18) {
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

        private SpeechInitiator(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SpeechInitiator speechInitiator) {
            return DEFAULT_INSTANCE.m5129toBuilder().mergeFrom(speechInitiator);
        }

        public static SpeechInitiator parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SpeechInitiator) PARSER.l(byteBuffer, zVar);
        }

        public static SpeechInitiator parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static SpeechInitiator parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SpeechInitiator) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SpeechInitiator mo5125getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5127newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5129toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SpeechInitiator() {
            this.memoizedIsInitialized = (byte) -1;
            this.type_ = 0;
        }

        public static SpeechInitiator parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SpeechInitiator) PARSER.b(jVar, zVar);
        }

        public static SpeechInitiator parseFrom(byte[] bArr) throws n0 {
            return (SpeechInitiator) PARSER.a(bArr);
        }

        public static SpeechInitiator parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SpeechInitiator) PARSER.m(bArr, zVar);
        }

        public static SpeechInitiator parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static SpeechInitiator parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static SpeechInitiator parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static SpeechInitiator parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface SpeechInitiatorOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5125getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5125getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        SpeechInitiator.Type getType();

        int getTypeValue();

        /* synthetic */ x2 getUnknownFields();

        SpeechInitiator.WakeWord getWakeWord();

        SpeechInitiator.WakeWordOrBuilder getWakeWordOrBuilder();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        boolean hasWakeWord();

        /* synthetic */ boolean isInitialized();
    }

    public static final class SpeechProvider extends k0 implements SpeechProviderOrBuilder {
        public static final int DIALOG_FIELD_NUMBER = 2;
        public static final int SPEECH_SETTINGS_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private Dialog dialog_;
        private byte memoizedIsInitialized;
        private SpeechSettings speechSettings_;
        private static final SpeechProvider DEFAULT_INSTANCE = new SpeechProvider();
        private static final y1<SpeechProvider> PARSER = new a();

        class a extends com.google.protobuf.c<SpeechProvider> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SpeechProvider j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SpeechProvider.newBuilder();
                try {
                    builderNewBuilder.m5240mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5219buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5219buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5219buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5219buildPartial());
                }
            }
        }

        public static SpeechProvider getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5213toBuilder();
        }

        public static SpeechProvider parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static SpeechProvider parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SpeechProvider) PARSER.i(byteBuffer);
        }

        public static y1<SpeechProvider> parser() {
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
            if (!(obj instanceof SpeechProvider)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SpeechProvider speechProvider = (SpeechProvider) obj;
            if (hasSpeechSettings() != speechProvider.hasSpeechSettings()) {
                return false;
            }
            if ((!hasSpeechSettings() || getSpeechSettings().equals(speechProvider.getSpeechSettings())) && hasDialog() == speechProvider.hasDialog()) {
                return (!hasDialog() || getDialog().equals(speechProvider.getDialog())) && getUnknownFields().equals(speechProvider.getUnknownFields());
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
        public Dialog getDialog() {
            Dialog dialog = this.dialog_;
            return dialog == null ? Dialog.getDefaultInstance() : dialog;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
        public DialogOrBuilder getDialogOrBuilder() {
            return getDialog();
        }

        public y1<SpeechProvider> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = this.speechSettings_ != null ? m.G(1, getSpeechSettings()) : 0;
            if (this.dialog_ != null) {
                iG += m.G(2, getDialog());
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
        public SpeechSettings getSpeechSettings() {
            SpeechSettings speechSettings = this.speechSettings_;
            return speechSettings == null ? SpeechSettings.getDefaultInstance() : speechSettings;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
        public SpeechSettingsOrBuilder getSpeechSettingsOrBuilder() {
            return getSpeechSettings();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
        public boolean hasDialog() {
            return this.dialog_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
        public boolean hasSpeechSettings() {
            return this.speechSettings_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasSpeechSettings()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getSpeechSettings().hashCode();
            }
            if (hasDialog()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getDialog().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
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
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_fieldAccessorTable.d(SpeechProvider.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.speechSettings_ != null) {
                mVar.J0(1, getSpeechSettings());
            }
            if (this.dialog_ != null) {
                mVar.J0(2, getDialog());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new SpeechProvider();
        }

        public static final class Builder extends k0.b<Builder> implements SpeechProviderOrBuilder {
            private l2<Dialog, Dialog.Builder, DialogOrBuilder> dialogBuilder_;
            private Dialog dialog_;
            private l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> speechSettingsBuilder_;
            private SpeechSettings speechSettings_;

            private l2<Dialog, Dialog.Builder, DialogOrBuilder> C() {
                if (this.dialogBuilder_ == null) {
                    this.dialogBuilder_ = new l2<>(getDialog(), p(), w());
                    this.dialog_ = null;
                }
                return this.dialogBuilder_;
            }

            private l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> D() {
                if (this.speechSettingsBuilder_ == null) {
                    this.speechSettingsBuilder_ = new l2<>(getSpeechSettings(), p(), w());
                    this.speechSettings_ = null;
                }
                return this.speechSettingsBuilder_;
            }

            public static final q.b getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_descriptor;
            }

            public Builder clearDialog() {
                if (this.dialogBuilder_ == null) {
                    this.dialog_ = null;
                    z();
                    return this;
                }
                this.dialog_ = null;
                this.dialogBuilder_ = null;
                return this;
            }

            public Builder clearSpeechSettings() {
                if (this.speechSettingsBuilder_ == null) {
                    this.speechSettings_ = null;
                    z();
                    return this;
                }
                this.speechSettings_ = null;
                this.speechSettingsBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
            public q.b getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
            public Dialog getDialog() {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                Dialog dialog = this.dialog_;
                return dialog == null ? Dialog.getDefaultInstance() : dialog;
            }

            public Dialog.Builder getDialogBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
            public DialogOrBuilder getDialogOrBuilder() {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    return (DialogOrBuilder) l2Var.g();
                }
                Dialog dialog = this.dialog_;
                return dialog == null ? Dialog.getDefaultInstance() : dialog;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
            public SpeechSettings getSpeechSettings() {
                l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> l2Var = this.speechSettingsBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                SpeechSettings speechSettings = this.speechSettings_;
                return speechSettings == null ? SpeechSettings.getDefaultInstance() : speechSettings;
            }

            public SpeechSettings.Builder getSpeechSettingsBuilder() {
                z();
                return D().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
            public SpeechSettingsOrBuilder getSpeechSettingsOrBuilder() {
                l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> l2Var = this.speechSettingsBuilder_;
                if (l2Var != null) {
                    return (SpeechSettingsOrBuilder) l2Var.g();
                }
                SpeechSettings speechSettings = this.speechSettings_;
                return speechSettings == null ? SpeechSettings.getDefaultInstance() : speechSettings;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
            public boolean hasDialog() {
                return (this.dialogBuilder_ == null && this.dialog_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
            public boolean hasSpeechSettings() {
                return (this.speechSettingsBuilder_ == null && this.speechSettings_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeDialog(Dialog dialog) {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    l2Var.h(dialog);
                    return this;
                }
                Dialog dialog2 = this.dialog_;
                if (dialog2 != null) {
                    this.dialog_ = Dialog.newBuilder(dialog2).mergeFrom(dialog).m4967buildPartial();
                } else {
                    this.dialog_ = dialog;
                }
                z();
                return this;
            }

            public Builder mergeSpeechSettings(SpeechSettings speechSettings) {
                l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> l2Var = this.speechSettingsBuilder_;
                if (l2Var != null) {
                    l2Var.h(speechSettings);
                    return this;
                }
                SpeechSettings speechSettings2 = this.speechSettings_;
                if (speechSettings2 != null) {
                    this.speechSettings_ = SpeechSettings.newBuilder(speechSettings2).mergeFrom(speechSettings).m5261buildPartial();
                } else {
                    this.speechSettings_ = speechSettings;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_fieldAccessorTable.d(SpeechProvider.class, Builder.class);
            }

            public Builder setDialog(Dialog dialog) {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    l2Var.j(dialog);
                    return this;
                }
                dialog.getClass();
                this.dialog_ = dialog;
                z();
                return this;
            }

            public Builder setSpeechSettings(SpeechSettings speechSettings) {
                l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> l2Var = this.speechSettingsBuilder_;
                if (l2Var != null) {
                    l2Var.j(speechSettings);
                    return this;
                }
                speechSettings.getClass();
                this.speechSettings_ = speechSettings;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5215addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SpeechProvider m5217build() throws v2 {
                SpeechProvider speechProviderM5219buildPartial = m5219buildPartial();
                if (speechProviderM5219buildPartial.isInitialized()) {
                    return speechProviderM5219buildPartial;
                }
                throw com.google.protobuf.a.a.k(speechProviderM5219buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SpeechProvider m5219buildPartial() {
                SpeechProvider speechProvider = new SpeechProvider(this);
                l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> l2Var = this.speechSettingsBuilder_;
                if (l2Var == null) {
                    speechProvider.speechSettings_ = this.speechSettings_;
                } else {
                    speechProvider.speechSettings_ = l2Var.b();
                }
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var2 = this.dialogBuilder_;
                if (l2Var2 == null) {
                    speechProvider.dialog_ = this.dialog_;
                } else {
                    speechProvider.dialog_ = l2Var2.b();
                }
                y();
                return speechProvider;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5225clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SpeechProvider mo5209getDefaultInstanceForType() {
                return SpeechProvider.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5245setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5247setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5249setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5228clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5243mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5223clear() {
                super.clear();
                if (this.speechSettingsBuilder_ == null) {
                    this.speechSettings_ = null;
                } else {
                    this.speechSettings_ = null;
                    this.speechSettingsBuilder_ = null;
                }
                if (this.dialogBuilder_ == null) {
                    this.dialog_ = null;
                    return this;
                }
                this.dialog_ = null;
                this.dialogBuilder_ = null;
                return this;
            }

            public Builder setDialog(Dialog.Builder builder) {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var == null) {
                    this.dialog_ = builder.m4965build();
                    z();
                    return this;
                }
                l2Var.j(builder.m4965build());
                return this;
            }

            public Builder setSpeechSettings(SpeechSettings.Builder builder) {
                l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> l2Var = this.speechSettingsBuilder_;
                if (l2Var == null) {
                    this.speechSettings_ = builder.m5259build();
                    z();
                    return this;
                }
                l2Var.j(builder.m5259build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5234clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5238mergeFrom(h1 h1Var) {
                if (h1Var instanceof SpeechProvider) {
                    return mergeFrom((SpeechProvider) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SpeechProvider speechProvider) {
                if (speechProvider == SpeechProvider.getDefaultInstance()) {
                    return this;
                }
                if (speechProvider.hasSpeechSettings()) {
                    mergeSpeechSettings(speechProvider.getSpeechSettings());
                }
                if (speechProvider.hasDialog()) {
                    mergeDialog(speechProvider.getDialog());
                }
                m5243mergeUnknownFields(speechProvider.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5240mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    kVar.C(D().e(), zVar);
                                } else if (iL != 18) {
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

        private SpeechProvider(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SpeechProvider speechProvider) {
            return DEFAULT_INSTANCE.m5213toBuilder().mergeFrom(speechProvider);
        }

        public static SpeechProvider parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SpeechProvider) PARSER.l(byteBuffer, zVar);
        }

        public static SpeechProvider parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static SpeechProvider parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SpeechProvider) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SpeechProvider mo5209getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5211newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5213toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SpeechProvider() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static SpeechProvider parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SpeechProvider) PARSER.b(jVar, zVar);
        }

        public static SpeechProvider parseFrom(byte[] bArr) throws n0 {
            return (SpeechProvider) PARSER.a(bArr);
        }

        public static SpeechProvider parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SpeechProvider) PARSER.m(bArr, zVar);
        }

        public static SpeechProvider parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static SpeechProvider parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static SpeechProvider parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static SpeechProvider parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface SpeechProviderOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5209getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5209getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        Dialog getDialog();

        DialogOrBuilder getDialogOrBuilder();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        SpeechSettings getSpeechSettings();

        SpeechSettingsOrBuilder getSpeechSettingsOrBuilder();

        /* synthetic */ x2 getUnknownFields();

        boolean hasDialog();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        boolean hasSpeechSettings();

        /* synthetic */ boolean isInitialized();
    }

    public static final class SpeechSettings extends k0 implements SpeechSettingsOrBuilder {
        public static final int AUDIO_FORMAT_FIELD_NUMBER = 2;
        public static final int AUDIO_PROFILE_FIELD_NUMBER = 1;
        public static final int AUDIO_SOURCE_FIELD_NUMBER = 3;
        private static final SpeechSettings DEFAULT_INSTANCE = new SpeechSettings();
        private static final y1<SpeechSettings> PARSER = new a();
        private static final long serialVersionUID = 0;
        private int audioFormat_;
        private int audioProfile_;
        private int audioSource_;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<SpeechSettings> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public SpeechSettings j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = SpeechSettings.newBuilder();
                try {
                    builderNewBuilder.m5282mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5261buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5261buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5261buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5261buildPartial());
                }
            }
        }

        public static SpeechSettings getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5255toBuilder();
        }

        public static SpeechSettings parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static SpeechSettings parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (SpeechSettings) PARSER.i(byteBuffer);
        }

        public static y1<SpeechSettings> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SpeechSettings)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            SpeechSettings speechSettings = (SpeechSettings) obj;
            return this.audioProfile_ == speechSettings.audioProfile_ && this.audioFormat_ == speechSettings.audioFormat_ && this.audioSource_ == speechSettings.audioSource_ && getUnknownFields().equals(speechSettings.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
        public AudioFormat getAudioFormat() {
            AudioFormat audioFormatValueOf = AudioFormat.valueOf(this.audioFormat_);
            return audioFormatValueOf == null ? AudioFormat.UNRECOGNIZED : audioFormatValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
        public int getAudioFormatValue() {
            return this.audioFormat_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
        public AudioProfile getAudioProfile() {
            AudioProfile audioProfileValueOf = AudioProfile.valueOf(this.audioProfile_);
            return audioProfileValueOf == null ? AudioProfile.UNRECOGNIZED : audioProfileValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
        public int getAudioProfileValue() {
            return this.audioProfile_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
        public AudioSource getAudioSource() {
            AudioSource audioSourceValueOf = AudioSource.valueOf(this.audioSource_);
            return audioSourceValueOf == null ? AudioSource.UNRECOGNIZED : audioSourceValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
        public int getAudioSourceValue() {
            return this.audioSource_;
        }

        public y1<SpeechSettings> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = this.audioProfile_ != AudioProfile.CLOSE_TALK.getNumber() ? m.l(1, this.audioProfile_) : 0;
            if (this.audioFormat_ != AudioFormat.PCM_L16_16KHZ_MONO.getNumber()) {
                iL += m.l(2, this.audioFormat_);
            }
            if (this.audioSource_ != AudioSource.STREAM.getNumber()) {
                iL += m.l(3, this.audioSource_);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.audioProfile_) * 37) + 2) * 53) + this.audioFormat_) * 37) + 3) * 53) + this.audioSource_) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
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
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_fieldAccessorTable.d(SpeechSettings.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.audioProfile_ != AudioProfile.CLOSE_TALK.getNumber()) {
                mVar.t0(1, this.audioProfile_);
            }
            if (this.audioFormat_ != AudioFormat.PCM_L16_16KHZ_MONO.getNumber()) {
                mVar.t0(2, this.audioFormat_);
            }
            if (this.audioSource_ != AudioSource.STREAM.getNumber()) {
                mVar.t0(3, this.audioSource_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new SpeechSettings();
        }

        public static final class Builder extends k0.b<Builder> implements SpeechSettingsOrBuilder {
            private int audioFormat_;
            private int audioProfile_;
            private int audioSource_;

            public static final q.b getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_descriptor;
            }

            public Builder clearAudioFormat() {
                this.audioFormat_ = 0;
                z();
                return this;
            }

            public Builder clearAudioProfile() {
                this.audioProfile_ = 0;
                z();
                return this;
            }

            public Builder clearAudioSource() {
                this.audioSource_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
            public AudioFormat getAudioFormat() {
                AudioFormat audioFormatValueOf = AudioFormat.valueOf(this.audioFormat_);
                return audioFormatValueOf == null ? AudioFormat.UNRECOGNIZED : audioFormatValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
            public int getAudioFormatValue() {
                return this.audioFormat_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
            public AudioProfile getAudioProfile() {
                AudioProfile audioProfileValueOf = AudioProfile.valueOf(this.audioProfile_);
                return audioProfileValueOf == null ? AudioProfile.UNRECOGNIZED : audioProfileValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
            public int getAudioProfileValue() {
                return this.audioProfile_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
            public AudioSource getAudioSource() {
                AudioSource audioSourceValueOf = AudioSource.valueOf(this.audioSource_);
                return audioSourceValueOf == null ? AudioSource.UNRECOGNIZED : audioSourceValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
            public int getAudioSourceValue() {
                return this.audioSource_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
            public q.b getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_fieldAccessorTable.d(SpeechSettings.class, Builder.class);
            }

            public Builder setAudioFormat(AudioFormat audioFormat) {
                audioFormat.getClass();
                this.audioFormat_ = audioFormat.getNumber();
                z();
                return this;
            }

            public Builder setAudioFormatValue(int i) {
                this.audioFormat_ = i;
                z();
                return this;
            }

            public Builder setAudioProfile(AudioProfile audioProfile) {
                audioProfile.getClass();
                this.audioProfile_ = audioProfile.getNumber();
                z();
                return this;
            }

            public Builder setAudioProfileValue(int i) {
                this.audioProfile_ = i;
                z();
                return this;
            }

            public Builder setAudioSource(AudioSource audioSource) {
                audioSource.getClass();
                this.audioSource_ = audioSource.getNumber();
                z();
                return this;
            }

            public Builder setAudioSourceValue(int i) {
                this.audioSource_ = i;
                z();
                return this;
            }

            private Builder() {
                this.audioProfile_ = 0;
                this.audioFormat_ = 0;
                this.audioSource_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5257addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SpeechSettings m5259build() throws v2 {
                SpeechSettings speechSettingsM5261buildPartial = m5261buildPartial();
                if (speechSettingsM5261buildPartial.isInitialized()) {
                    return speechSettingsM5261buildPartial;
                }
                throw com.google.protobuf.a.a.k(speechSettingsM5261buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SpeechSettings m5261buildPartial() {
                SpeechSettings speechSettings = new SpeechSettings(this);
                speechSettings.audioProfile_ = this.audioProfile_;
                speechSettings.audioFormat_ = this.audioFormat_;
                speechSettings.audioSource_ = this.audioSource_;
                y();
                return speechSettings;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5267clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public SpeechSettings mo5251getDefaultInstanceForType() {
                return SpeechSettings.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5287setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5289setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5291setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5270clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5285mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5265clear() {
                super.clear();
                this.audioProfile_ = 0;
                this.audioFormat_ = 0;
                this.audioSource_ = 0;
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.audioProfile_ = 0;
                this.audioFormat_ = 0;
                this.audioSource_ = 0;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5276clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5280mergeFrom(h1 h1Var) {
                if (h1Var instanceof SpeechSettings) {
                    return mergeFrom((SpeechSettings) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(SpeechSettings speechSettings) {
                if (speechSettings == SpeechSettings.getDefaultInstance()) {
                    return this;
                }
                if (speechSettings.audioProfile_ != 0) {
                    setAudioProfileValue(speechSettings.getAudioProfileValue());
                }
                if (speechSettings.audioFormat_ != 0) {
                    setAudioFormatValue(speechSettings.getAudioFormatValue());
                }
                if (speechSettings.audioSource_ != 0) {
                    setAudioSourceValue(speechSettings.getAudioSourceValue());
                }
                m5285mergeUnknownFields(speechSettings.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5282mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.audioProfile_ = kVar.u();
                                } else if (iL == 16) {
                                    this.audioFormat_ = kVar.u();
                                } else if (iL != 24) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.audioSource_ = kVar.u();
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

        private SpeechSettings(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(SpeechSettings speechSettings) {
            return DEFAULT_INSTANCE.m5255toBuilder().mergeFrom(speechSettings);
        }

        public static SpeechSettings parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (SpeechSettings) PARSER.l(byteBuffer, zVar);
        }

        public static SpeechSettings parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static SpeechSettings parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (SpeechSettings) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public SpeechSettings mo5251getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5253newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5255toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private SpeechSettings() {
            this.memoizedIsInitialized = (byte) -1;
            this.audioProfile_ = 0;
            this.audioFormat_ = 0;
            this.audioSource_ = 0;
        }

        public static SpeechSettings parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (SpeechSettings) PARSER.b(jVar, zVar);
        }

        public static SpeechSettings parseFrom(byte[] bArr) throws n0 {
            return (SpeechSettings) PARSER.a(bArr);
        }

        public static SpeechSettings parseFrom(byte[] bArr, z zVar) throws n0 {
            return (SpeechSettings) PARSER.m(bArr, zVar);
        }

        public static SpeechSettings parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static SpeechSettings parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static SpeechSettings parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static SpeechSettings parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface SpeechSettingsOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        AudioFormat getAudioFormat();

        int getAudioFormatValue();

        AudioProfile getAudioProfile();

        int getAudioProfileValue();

        AudioSource getAudioSource();

        int getAudioSourceValue();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5251getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5251getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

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

    public enum SpeechState implements m0.c {
        IDLE(0),
        LISTENING(1),
        PROCESSING(2),
        SPEAKING(3),
        UNRECOGNIZED(-1);

        public static final int IDLE_VALUE = 0;
        public static final int LISTENING_VALUE = 1;
        public static final int PROCESSING_VALUE = 2;
        public static final int SPEAKING_VALUE = 3;
        private final int value;
        private static final m0.d<SpeechState> internalValueMap = new a();
        private static final SpeechState[] VALUES = values();

        class a implements m0.d<SpeechState> {
            a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public SpeechState findValueByNumber(int i) {
                return SpeechState.forNumber(i);
            }
        }

        SpeechState(int i) {
            this.value = i;
        }

        public static SpeechState forNumber(int i) {
            if (i == 0) {
                return IDLE;
            }
            if (i == 1) {
                return LISTENING;
            }
            if (i == 2) {
                return PROCESSING;
            }
            if (i != 3) {
                return null;
            }
            return SPEAKING;
        }

        public static final q.e getDescriptor() {
            return (q.e) Speech.getDescriptor().i().get(3);
        }

        public static m0.d<SpeechState> internalGetValueMap() {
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
        public static SpeechState valueOf(int i) {
            return forNumber(i);
        }

        public static SpeechState valueOf(q.f fVar) {
            if (fVar.g() == getDescriptor()) {
                if (fVar.f() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[fVar.f()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public static final class StartSpeech extends k0 implements StartSpeechOrBuilder {
        public static final int DIALOG_FIELD_NUMBER = 3;
        public static final int INITIATOR_FIELD_NUMBER = 2;
        public static final int SETTINGS_FIELD_NUMBER = 1;
        public static final int SUPPRESSENDPOINTEARCON_FIELD_NUMBER = 4;
        public static final int SUPPRESSSTARTEARCON_FIELD_NUMBER = 5;
        private static final long serialVersionUID = 0;
        private Dialog dialog_;
        private SpeechInitiator initiator_;
        private byte memoizedIsInitialized;
        private SpeechSettings settings_;
        private boolean suppressEndpointEarcon_;
        private boolean suppressStartEarcon_;
        private static final StartSpeech DEFAULT_INSTANCE = new StartSpeech();
        private static final y1<StartSpeech> PARSER = new a();

        class a extends com.google.protobuf.c<StartSpeech> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public StartSpeech j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = StartSpeech.newBuilder();
                try {
                    builderNewBuilder.m5324mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5303buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5303buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5303buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5303buildPartial());
                }
            }
        }

        public static StartSpeech getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5297toBuilder();
        }

        public static StartSpeech parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static StartSpeech parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (StartSpeech) PARSER.i(byteBuffer);
        }

        public static y1<StartSpeech> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StartSpeech)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            StartSpeech startSpeech = (StartSpeech) obj;
            if (hasSettings() != startSpeech.hasSettings()) {
                return false;
            }
            if ((hasSettings() && !getSettings().equals(startSpeech.getSettings())) || hasInitiator() != startSpeech.hasInitiator()) {
                return false;
            }
            if ((!hasInitiator() || getInitiator().equals(startSpeech.getInitiator())) && hasDialog() == startSpeech.hasDialog()) {
                return (!hasDialog() || getDialog().equals(startSpeech.getDialog())) && getSuppressEndpointEarcon() == startSpeech.getSuppressEndpointEarcon() && getSuppressStartEarcon() == startSpeech.getSuppressStartEarcon() && getUnknownFields().equals(startSpeech.getUnknownFields());
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public Dialog getDialog() {
            Dialog dialog = this.dialog_;
            return dialog == null ? Dialog.getDefaultInstance() : dialog;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public DialogOrBuilder getDialogOrBuilder() {
            return getDialog();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public SpeechInitiator getInitiator() {
            SpeechInitiator speechInitiator = this.initiator_;
            return speechInitiator == null ? SpeechInitiator.getDefaultInstance() : speechInitiator;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public SpeechInitiatorOrBuilder getInitiatorOrBuilder() {
            return getInitiator();
        }

        public y1<StartSpeech> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = this.settings_ != null ? m.G(1, getSettings()) : 0;
            if (this.initiator_ != null) {
                iG += m.G(2, getInitiator());
            }
            if (this.dialog_ != null) {
                iG += m.G(3, getDialog());
            }
            boolean z = this.suppressEndpointEarcon_;
            if (z) {
                iG += m.e(4, z);
            }
            boolean z2 = this.suppressStartEarcon_;
            if (z2) {
                iG += m.e(5, z2);
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public SpeechSettings getSettings() {
            SpeechSettings speechSettings = this.settings_;
            return speechSettings == null ? SpeechSettings.getDefaultInstance() : speechSettings;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public SpeechSettingsOrBuilder getSettingsOrBuilder() {
            return getSettings();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public boolean getSuppressEndpointEarcon() {
            return this.suppressEndpointEarcon_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public boolean getSuppressStartEarcon() {
            return this.suppressStartEarcon_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public boolean hasDialog() {
            return this.dialog_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public boolean hasInitiator() {
            return this.initiator_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public boolean hasSettings() {
            return this.settings_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasSettings()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getSettings().hashCode();
            }
            if (hasInitiator()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getInitiator().hashCode();
            }
            if (hasDialog()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getDialog().hashCode();
            }
            int iC = (((((((((iHashCode * 37) + 4) * 53) + m0.c(getSuppressEndpointEarcon())) * 37) + 5) * 53) + m0.c(getSuppressStartEarcon())) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iC;
            return iC;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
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
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_fieldAccessorTable.d(StartSpeech.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.settings_ != null) {
                mVar.J0(1, getSettings());
            }
            if (this.initiator_ != null) {
                mVar.J0(2, getInitiator());
            }
            if (this.dialog_ != null) {
                mVar.J0(3, getDialog());
            }
            boolean z = this.suppressEndpointEarcon_;
            if (z) {
                mVar.l0(4, z);
            }
            boolean z2 = this.suppressStartEarcon_;
            if (z2) {
                mVar.l0(5, z2);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new StartSpeech();
        }

        public static final class Builder extends k0.b<Builder> implements StartSpeechOrBuilder {
            private l2<Dialog, Dialog.Builder, DialogOrBuilder> dialogBuilder_;
            private Dialog dialog_;
            private l2<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> initiatorBuilder_;
            private SpeechInitiator initiator_;
            private l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> settingsBuilder_;
            private SpeechSettings settings_;
            private boolean suppressEndpointEarcon_;
            private boolean suppressStartEarcon_;

            private l2<Dialog, Dialog.Builder, DialogOrBuilder> C() {
                if (this.dialogBuilder_ == null) {
                    this.dialogBuilder_ = new l2<>(getDialog(), p(), w());
                    this.dialog_ = null;
                }
                return this.dialogBuilder_;
            }

            private l2<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> D() {
                if (this.initiatorBuilder_ == null) {
                    this.initiatorBuilder_ = new l2<>(getInitiator(), p(), w());
                    this.initiator_ = null;
                }
                return this.initiatorBuilder_;
            }

            private l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> E() {
                if (this.settingsBuilder_ == null) {
                    this.settingsBuilder_ = new l2<>(getSettings(), p(), w());
                    this.settings_ = null;
                }
                return this.settingsBuilder_;
            }

            public static final q.b getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_descriptor;
            }

            public Builder clearDialog() {
                if (this.dialogBuilder_ == null) {
                    this.dialog_ = null;
                    z();
                    return this;
                }
                this.dialog_ = null;
                this.dialogBuilder_ = null;
                return this;
            }

            public Builder clearInitiator() {
                if (this.initiatorBuilder_ == null) {
                    this.initiator_ = null;
                    z();
                    return this;
                }
                this.initiator_ = null;
                this.initiatorBuilder_ = null;
                return this;
            }

            public Builder clearSettings() {
                if (this.settingsBuilder_ == null) {
                    this.settings_ = null;
                    z();
                    return this;
                }
                this.settings_ = null;
                this.settingsBuilder_ = null;
                return this;
            }

            public Builder clearSuppressEndpointEarcon() {
                this.suppressEndpointEarcon_ = false;
                z();
                return this;
            }

            public Builder clearSuppressStartEarcon() {
                this.suppressStartEarcon_ = false;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public q.b getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public Dialog getDialog() {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                Dialog dialog = this.dialog_;
                return dialog == null ? Dialog.getDefaultInstance() : dialog;
            }

            public Dialog.Builder getDialogBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public DialogOrBuilder getDialogOrBuilder() {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    return (DialogOrBuilder) l2Var.g();
                }
                Dialog dialog = this.dialog_;
                return dialog == null ? Dialog.getDefaultInstance() : dialog;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public SpeechInitiator getInitiator() {
                l2<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> l2Var = this.initiatorBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                SpeechInitiator speechInitiator = this.initiator_;
                return speechInitiator == null ? SpeechInitiator.getDefaultInstance() : speechInitiator;
            }

            public SpeechInitiator.Builder getInitiatorBuilder() {
                z();
                return D().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public SpeechInitiatorOrBuilder getInitiatorOrBuilder() {
                l2<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> l2Var = this.initiatorBuilder_;
                if (l2Var != null) {
                    return (SpeechInitiatorOrBuilder) l2Var.g();
                }
                SpeechInitiator speechInitiator = this.initiator_;
                return speechInitiator == null ? SpeechInitiator.getDefaultInstance() : speechInitiator;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public SpeechSettings getSettings() {
                l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> l2Var = this.settingsBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                SpeechSettings speechSettings = this.settings_;
                return speechSettings == null ? SpeechSettings.getDefaultInstance() : speechSettings;
            }

            public SpeechSettings.Builder getSettingsBuilder() {
                z();
                return E().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public SpeechSettingsOrBuilder getSettingsOrBuilder() {
                l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> l2Var = this.settingsBuilder_;
                if (l2Var != null) {
                    return (SpeechSettingsOrBuilder) l2Var.g();
                }
                SpeechSettings speechSettings = this.settings_;
                return speechSettings == null ? SpeechSettings.getDefaultInstance() : speechSettings;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public boolean getSuppressEndpointEarcon() {
                return this.suppressEndpointEarcon_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public boolean getSuppressStartEarcon() {
                return this.suppressStartEarcon_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public boolean hasDialog() {
                return (this.dialogBuilder_ == null && this.dialog_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public boolean hasInitiator() {
                return (this.initiatorBuilder_ == null && this.initiator_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public boolean hasSettings() {
                return (this.settingsBuilder_ == null && this.settings_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeDialog(Dialog dialog) {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    l2Var.h(dialog);
                    return this;
                }
                Dialog dialog2 = this.dialog_;
                if (dialog2 != null) {
                    this.dialog_ = Dialog.newBuilder(dialog2).mergeFrom(dialog).m4967buildPartial();
                } else {
                    this.dialog_ = dialog;
                }
                z();
                return this;
            }

            public Builder mergeInitiator(SpeechInitiator speechInitiator) {
                l2<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> l2Var = this.initiatorBuilder_;
                if (l2Var != null) {
                    l2Var.h(speechInitiator);
                    return this;
                }
                SpeechInitiator speechInitiator2 = this.initiator_;
                if (speechInitiator2 != null) {
                    this.initiator_ = SpeechInitiator.newBuilder(speechInitiator2).mergeFrom(speechInitiator).m5135buildPartial();
                } else {
                    this.initiator_ = speechInitiator;
                }
                z();
                return this;
            }

            public Builder mergeSettings(SpeechSettings speechSettings) {
                l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> l2Var = this.settingsBuilder_;
                if (l2Var != null) {
                    l2Var.h(speechSettings);
                    return this;
                }
                SpeechSettings speechSettings2 = this.settings_;
                if (speechSettings2 != null) {
                    this.settings_ = SpeechSettings.newBuilder(speechSettings2).mergeFrom(speechSettings).m5261buildPartial();
                } else {
                    this.settings_ = speechSettings;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_fieldAccessorTable.d(StartSpeech.class, Builder.class);
            }

            public Builder setDialog(Dialog dialog) {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    l2Var.j(dialog);
                    return this;
                }
                dialog.getClass();
                this.dialog_ = dialog;
                z();
                return this;
            }

            public Builder setInitiator(SpeechInitiator speechInitiator) {
                l2<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> l2Var = this.initiatorBuilder_;
                if (l2Var != null) {
                    l2Var.j(speechInitiator);
                    return this;
                }
                speechInitiator.getClass();
                this.initiator_ = speechInitiator;
                z();
                return this;
            }

            public Builder setSettings(SpeechSettings speechSettings) {
                l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> l2Var = this.settingsBuilder_;
                if (l2Var != null) {
                    l2Var.j(speechSettings);
                    return this;
                }
                speechSettings.getClass();
                this.settings_ = speechSettings;
                z();
                return this;
            }

            public Builder setSuppressEndpointEarcon(boolean z) {
                this.suppressEndpointEarcon_ = z;
                z();
                return this;
            }

            public Builder setSuppressStartEarcon(boolean z) {
                this.suppressStartEarcon_ = z;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5299addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StartSpeech m5301build() throws v2 {
                StartSpeech startSpeechM5303buildPartial = m5303buildPartial();
                if (startSpeechM5303buildPartial.isInitialized()) {
                    return startSpeechM5303buildPartial;
                }
                throw com.google.protobuf.a.a.k(startSpeechM5303buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StartSpeech m5303buildPartial() {
                StartSpeech startSpeech = new StartSpeech(this);
                l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> l2Var = this.settingsBuilder_;
                if (l2Var == null) {
                    startSpeech.settings_ = this.settings_;
                } else {
                    startSpeech.settings_ = l2Var.b();
                }
                l2<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> l2Var2 = this.initiatorBuilder_;
                if (l2Var2 == null) {
                    startSpeech.initiator_ = this.initiator_;
                } else {
                    startSpeech.initiator_ = l2Var2.b();
                }
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var3 = this.dialogBuilder_;
                if (l2Var3 == null) {
                    startSpeech.dialog_ = this.dialog_;
                } else {
                    startSpeech.dialog_ = l2Var3.b();
                }
                startSpeech.suppressEndpointEarcon_ = this.suppressEndpointEarcon_;
                startSpeech.suppressStartEarcon_ = this.suppressStartEarcon_;
                y();
                return startSpeech;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5309clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StartSpeech mo5293getDefaultInstanceForType() {
                return StartSpeech.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5329setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5331setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5333setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5312clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5327mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5307clear() {
                super.clear();
                if (this.settingsBuilder_ == null) {
                    this.settings_ = null;
                } else {
                    this.settings_ = null;
                    this.settingsBuilder_ = null;
                }
                if (this.initiatorBuilder_ == null) {
                    this.initiator_ = null;
                } else {
                    this.initiator_ = null;
                    this.initiatorBuilder_ = null;
                }
                if (this.dialogBuilder_ == null) {
                    this.dialog_ = null;
                } else {
                    this.dialog_ = null;
                    this.dialogBuilder_ = null;
                }
                this.suppressEndpointEarcon_ = false;
                this.suppressStartEarcon_ = false;
                return this;
            }

            public Builder setDialog(Dialog.Builder builder) {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var == null) {
                    this.dialog_ = builder.m4965build();
                    z();
                    return this;
                }
                l2Var.j(builder.m4965build());
                return this;
            }

            public Builder setInitiator(SpeechInitiator.Builder builder) {
                l2<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> l2Var = this.initiatorBuilder_;
                if (l2Var == null) {
                    this.initiator_ = builder.m5133build();
                    z();
                    return this;
                }
                l2Var.j(builder.m5133build());
                return this;
            }

            public Builder setSettings(SpeechSettings.Builder builder) {
                l2<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> l2Var = this.settingsBuilder_;
                if (l2Var == null) {
                    this.settings_ = builder.m5259build();
                    z();
                    return this;
                }
                l2Var.j(builder.m5259build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5318clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5322mergeFrom(h1 h1Var) {
                if (h1Var instanceof StartSpeech) {
                    return mergeFrom((StartSpeech) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(StartSpeech startSpeech) {
                if (startSpeech == StartSpeech.getDefaultInstance()) {
                    return this;
                }
                if (startSpeech.hasSettings()) {
                    mergeSettings(startSpeech.getSettings());
                }
                if (startSpeech.hasInitiator()) {
                    mergeInitiator(startSpeech.getInitiator());
                }
                if (startSpeech.hasDialog()) {
                    mergeDialog(startSpeech.getDialog());
                }
                if (startSpeech.getSuppressEndpointEarcon()) {
                    setSuppressEndpointEarcon(startSpeech.getSuppressEndpointEarcon());
                }
                if (startSpeech.getSuppressStartEarcon()) {
                    setSuppressStartEarcon(startSpeech.getSuppressStartEarcon());
                }
                m5327mergeUnknownFields(startSpeech.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5324mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    kVar.C(E().e(), zVar);
                                } else if (iL == 18) {
                                    kVar.C(D().e(), zVar);
                                } else if (iL == 26) {
                                    kVar.C(C().e(), zVar);
                                } else if (iL == 32) {
                                    this.suppressEndpointEarcon_ = kVar.r();
                                } else if (iL != 40) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.suppressStartEarcon_ = kVar.r();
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

        private StartSpeech(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(StartSpeech startSpeech) {
            return DEFAULT_INSTANCE.m5297toBuilder().mergeFrom(startSpeech);
        }

        public static StartSpeech parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (StartSpeech) PARSER.l(byteBuffer, zVar);
        }

        public static StartSpeech parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static StartSpeech parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (StartSpeech) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public StartSpeech mo5293getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5295newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5297toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private StartSpeech() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static StartSpeech parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (StartSpeech) PARSER.b(jVar, zVar);
        }

        public static StartSpeech parseFrom(byte[] bArr) throws n0 {
            return (StartSpeech) PARSER.a(bArr);
        }

        public static StartSpeech parseFrom(byte[] bArr, z zVar) throws n0 {
            return (StartSpeech) PARSER.m(bArr, zVar);
        }

        public static StartSpeech parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static StartSpeech parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static StartSpeech parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static StartSpeech parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface StartSpeechOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5293getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5293getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        Dialog getDialog();

        DialogOrBuilder getDialogOrBuilder();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        SpeechInitiator getInitiator();

        SpeechInitiatorOrBuilder getInitiatorOrBuilder();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        SpeechSettings getSettings();

        SpeechSettingsOrBuilder getSettingsOrBuilder();

        boolean getSuppressEndpointEarcon();

        boolean getSuppressStartEarcon();

        /* synthetic */ x2 getUnknownFields();

        boolean hasDialog();

        /* synthetic */ boolean hasField(q.g gVar);

        boolean hasInitiator();

        /* synthetic */ boolean hasOneof(q.l lVar);

        boolean hasSettings();

        /* synthetic */ boolean isInitialized();
    }

    public static final class StopSpeech extends k0 implements StopSpeechOrBuilder {
        public static final int DIALOG_FIELD_NUMBER = 2;
        public static final int ERROR_CODE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private Dialog dialog_;
        private int errorCode_;
        private byte memoizedIsInitialized;
        private static final StopSpeech DEFAULT_INSTANCE = new StopSpeech();
        private static final y1<StopSpeech> PARSER = new a();

        class a extends com.google.protobuf.c<StopSpeech> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public StopSpeech j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = StopSpeech.newBuilder();
                try {
                    builderNewBuilder.m5366mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5345buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5345buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5345buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5345buildPartial());
                }
            }
        }

        public static StopSpeech getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5339toBuilder();
        }

        public static StopSpeech parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.z(PARSER, inputStream);
        }

        public static StopSpeech parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (StopSpeech) PARSER.i(byteBuffer);
        }

        public static y1<StopSpeech> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public Builder x(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StopSpeech)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            StopSpeech stopSpeech = (StopSpeech) obj;
            if (this.errorCode_ == stopSpeech.errorCode_ && hasDialog() == stopSpeech.hasDialog()) {
                return (!hasDialog() || getDialog().equals(stopSpeech.getDialog())) && getUnknownFields().equals(stopSpeech.getUnknownFields());
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
        public Dialog getDialog() {
            Dialog dialog = this.dialog_;
            return dialog == null ? Dialog.getDefaultInstance() : dialog;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
        public DialogOrBuilder getDialogOrBuilder() {
            return getDialog();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
        public Common.ErrorCode getErrorCode() {
            Common.ErrorCode errorCodeValueOf = Common.ErrorCode.valueOf(this.errorCode_);
            return errorCodeValueOf == null ? Common.ErrorCode.UNRECOGNIZED : errorCodeValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
        public int getErrorCodeValue() {
            return this.errorCode_;
        }

        public y1<StopSpeech> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber() ? m.l(1, this.errorCode_) : 0;
            if (this.dialog_ != null) {
                iL += m.G(2, getDialog());
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
        public boolean hasDialog() {
            return this.dialog_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.errorCode_;
            if (hasDialog()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getDialog().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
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
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_fieldAccessorTable.d(StopSpeech.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber()) {
                mVar.t0(1, this.errorCode_);
            }
            if (this.dialog_ != null) {
                mVar.J0(2, getDialog());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object y(k0.h hVar) {
            return new StopSpeech();
        }

        public static final class Builder extends k0.b<Builder> implements StopSpeechOrBuilder {
            private l2<Dialog, Dialog.Builder, DialogOrBuilder> dialogBuilder_;
            private Dialog dialog_;
            private int errorCode_;

            private l2<Dialog, Dialog.Builder, DialogOrBuilder> C() {
                if (this.dialogBuilder_ == null) {
                    this.dialogBuilder_ = new l2<>(getDialog(), p(), w());
                    this.dialog_ = null;
                }
                return this.dialogBuilder_;
            }

            public static final q.b getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_descriptor;
            }

            public Builder clearDialog() {
                if (this.dialogBuilder_ == null) {
                    this.dialog_ = null;
                    z();
                    return this;
                }
                this.dialog_ = null;
                this.dialogBuilder_ = null;
                return this;
            }

            public Builder clearErrorCode() {
                this.errorCode_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
            public q.b getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
            public Dialog getDialog() {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                Dialog dialog = this.dialog_;
                return dialog == null ? Dialog.getDefaultInstance() : dialog;
            }

            public Dialog.Builder getDialogBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
            public DialogOrBuilder getDialogOrBuilder() {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    return (DialogOrBuilder) l2Var.g();
                }
                Dialog dialog = this.dialog_;
                return dialog == null ? Dialog.getDefaultInstance() : dialog;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
            public Common.ErrorCode getErrorCode() {
                Common.ErrorCode errorCodeValueOf = Common.ErrorCode.valueOf(this.errorCode_);
                return errorCodeValueOf == null ? Common.ErrorCode.UNRECOGNIZED : errorCodeValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
            public int getErrorCodeValue() {
                return this.errorCode_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
            public boolean hasDialog() {
                return (this.dialogBuilder_ == null && this.dialog_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeDialog(Dialog dialog) {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    l2Var.h(dialog);
                    return this;
                }
                Dialog dialog2 = this.dialog_;
                if (dialog2 != null) {
                    this.dialog_ = Dialog.newBuilder(dialog2).mergeFrom(dialog).m4967buildPartial();
                } else {
                    this.dialog_ = dialog;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_fieldAccessorTable.d(StopSpeech.class, Builder.class);
            }

            public Builder setDialog(Dialog dialog) {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var != null) {
                    l2Var.j(dialog);
                    return this;
                }
                dialog.getClass();
                this.dialog_ = dialog;
                z();
                return this;
            }

            public Builder setErrorCode(Common.ErrorCode errorCode) {
                errorCode.getClass();
                this.errorCode_ = errorCode.getNumber();
                z();
                return this;
            }

            public Builder setErrorCodeValue(int i) {
                this.errorCode_ = i;
                z();
                return this;
            }

            private Builder() {
                this.errorCode_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5341addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StopSpeech m5343build() throws v2 {
                StopSpeech stopSpeechM5345buildPartial = m5345buildPartial();
                if (stopSpeechM5345buildPartial.isInitialized()) {
                    return stopSpeechM5345buildPartial;
                }
                throw com.google.protobuf.a.a.k(stopSpeechM5345buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StopSpeech m5345buildPartial() {
                StopSpeech stopSpeech = new StopSpeech(this);
                stopSpeech.errorCode_ = this.errorCode_;
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var == null) {
                    stopSpeech.dialog_ = this.dialog_;
                } else {
                    stopSpeech.dialog_ = l2Var.b();
                }
                y();
                return stopSpeech;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5351clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StopSpeech mo5335getDefaultInstanceForType() {
                return StopSpeech.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5371setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5373setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5375setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5354clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5369mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.errorCode_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5349clear() {
                super.clear();
                this.errorCode_ = 0;
                if (this.dialogBuilder_ == null) {
                    this.dialog_ = null;
                    return this;
                }
                this.dialog_ = null;
                this.dialogBuilder_ = null;
                return this;
            }

            public Builder setDialog(Dialog.Builder builder) {
                l2<Dialog, Dialog.Builder, DialogOrBuilder> l2Var = this.dialogBuilder_;
                if (l2Var == null) {
                    this.dialog_ = builder.m4965build();
                    z();
                    return this;
                }
                l2Var.j(builder.m4965build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5360clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5364mergeFrom(h1 h1Var) {
                if (h1Var instanceof StopSpeech) {
                    return mergeFrom((StopSpeech) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(StopSpeech stopSpeech) {
                if (stopSpeech == StopSpeech.getDefaultInstance()) {
                    return this;
                }
                if (stopSpeech.errorCode_ != 0) {
                    setErrorCodeValue(stopSpeech.getErrorCodeValue());
                }
                if (stopSpeech.hasDialog()) {
                    mergeDialog(stopSpeech.getDialog());
                }
                m5369mergeUnknownFields(stopSpeech.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5366mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.errorCode_ = kVar.u();
                                } else if (iL != 18) {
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

        private StopSpeech(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(StopSpeech stopSpeech) {
            return DEFAULT_INSTANCE.m5339toBuilder().mergeFrom(stopSpeech);
        }

        public static StopSpeech parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (StopSpeech) PARSER.l(byteBuffer, zVar);
        }

        public static StopSpeech parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.A(PARSER, inputStream, zVar);
        }

        public static StopSpeech parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (StopSpeech) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public StopSpeech mo5335getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5337newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5339toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private StopSpeech() {
            this.memoizedIsInitialized = (byte) -1;
            this.errorCode_ = 0;
        }

        public static StopSpeech parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (StopSpeech) PARSER.b(jVar, zVar);
        }

        public static StopSpeech parseFrom(byte[] bArr) throws n0 {
            return (StopSpeech) PARSER.a(bArr);
        }

        public static StopSpeech parseFrom(byte[] bArr, z zVar) throws n0 {
            return (StopSpeech) PARSER.m(bArr, zVar);
        }

        public static StopSpeech parseFrom(InputStream inputStream) throws IOException {
            return k0.D(PARSER, inputStream);
        }

        public static StopSpeech parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.E(PARSER, inputStream, zVar);
        }

        public static StopSpeech parseFrom(k kVar) throws IOException {
            return k0.B(PARSER, kVar);
        }

        public static StopSpeech parseFrom(k kVar, z zVar) throws IOException {
            return k0.C(PARSER, kVar, zVar);
        }
    }

    public interface StopSpeechOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5335getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5335getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        Dialog getDialog();

        DialogOrBuilder getDialogOrBuilder();

        Common.ErrorCode getErrorCode();

        int getErrorCodeValue();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        boolean hasDialog();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_fieldAccessorTable = new k0.g(bVar, new String[]{"Type", "WakeWord"});
        q.b bVar2 = (q.b) bVar.n().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_fieldAccessorTable = new k0.g(bVar2, new String[]{"StartIndexInSamples", "EndIndexInSamples", "NearMiss", "Metadata"});
        q.b bVar3 = (q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_fieldAccessorTable = new k0.g(bVar3, new String[]{"AudioProfile", "AudioFormat", "AudioSource"});
        q.b bVar4 = (q.b) getDescriptor().j().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_descriptor = bVar4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_fieldAccessorTable = new k0.g(bVar4, new String[]{"Id"});
        q.b bVar5 = (q.b) getDescriptor().j().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_descriptor = bVar5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_fieldAccessorTable = new k0.g(bVar5, new String[]{"SpeechSettings", "Dialog"});
        q.b bVar6 = (q.b) getDescriptor().j().get(4);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_descriptor = bVar6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_fieldAccessorTable = new k0.g(bVar6, new String[]{"Settings", "Initiator", "Dialog", "SuppressEndpointEarcon", "SuppressStartEarcon"});
        q.b bVar7 = (q.b) getDescriptor().j().get(5);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_descriptor = bVar7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_fieldAccessorTable = new k0.g(bVar7, new String[]{"Dialog"});
        q.b bVar8 = (q.b) getDescriptor().j().get(6);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_descriptor = bVar8;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_fieldAccessorTable = new k0.g(bVar8, new String[]{"ErrorCode", "Dialog"});
        q.b bVar9 = (q.b) getDescriptor().j().get(7);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_descriptor = bVar9;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_fieldAccessorTable = new k0.g(bVar9, new String[]{"Dialog"});
        q.b bVar10 = (q.b) getDescriptor().j().get(8);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_descriptor = bVar10;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_fieldAccessorTable = new k0.g(bVar10, new String[]{com.disney.wdpro.async_messaging.salesforce.b.KEY_STATE});
        Common.getDescriptor();
    }

    private Speech() {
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
