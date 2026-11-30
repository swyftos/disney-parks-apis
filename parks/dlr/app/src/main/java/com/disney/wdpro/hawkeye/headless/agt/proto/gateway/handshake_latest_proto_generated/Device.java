package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.d2;
import com.google.protobuf.g2;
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
import com.google.protobuf.t0;
import com.google.protobuf.u0;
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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class Device {
    private static q.h descriptor = q.h.q(new String[]{"\n\fdevice.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\u001a\fcommon.proto\"é\u0001\n\rDeviceBattery\u0012\r\n\u0005level\u0018\u0001 \u0001(\r\u0012\r\n\u0005scale\u0018\u0002 \u0001(\r\u0012z\n\u0006status\u0018\u0003 \u0001(\u000e2j.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceBattery.Status\">\n\u0006Status\u0012\u000b\n\u0007UNKNOWN\u0010\u0000\u0012\f\n\bCHARGING\u0010\u0001\u0012\u000f\n\u000bDISCHARGING\u0010\u0002\u0012\b\n\u0004FULL\u0010\u0003\"A\n\u0011FeatureProperties\u0012\u0012\n\nfeature_id\u0018\u0001 \u0001(\r\u0012\u0018\n\u0010envelope_version\u0018\u0002 \u0001(\r\"ò\u0002\n\fDeviceStatus\u0012t\n\u0004link\u0018\u0001 \u0001(\u000e2f.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ConnectionStatus\u0012t\n\u0004nfmi\u0018\u0002 \u0001(\u000e2f.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ConnectionStatus\u0012v\n\bpresence\u0018\u0003 \u0001(\u000e2d.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DevicePresence\"¬\u0005\n\u0011DeviceInformation\u0012\u0015\n\rserial_number\u0018\u0001 \u0001(\t\u0012\f\n\u0004name\u0018\u0002 \u0001(\t\u0012}\n\u0014supported_transports\u0018\u0003 \u0003(\u000e2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Transport\u0012\u0013\n\u000bdevice_type\u0018\u0004 \u0001(\t\u0012\u0011\n\tdevice_id\u0018\u0005 \u0001(\r\u0012t\n\u0007battery\u0018\u0006 \u0001(\u000b2c.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceBattery\u0012r\n\u0006status\u0018\u0007 \u0001(\u000b2b.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceStatus\u0012\u0015\n\rproduct_color\u0018\b \u0001(\r\u0012\u001a\n\u0012associated_devices\u0018\t \u0003(\r\u0012\u0090\u0001\n\u001csupported_speech_initiations\u0018\n \u0003(\u000e2j.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SpeechInitiationType\u0012\u001b\n\u0013supported_wakewords\u0018\u000b \u0003(\t\"L\n\u0013DeviceConfiguration\u0012 \n\u0018needs_assistant_override\u0018\u0001 \u0001(\b\u0012\u0013\n\u000bneeds_setup\u0018\u0002 \u0001(\b\")\n\u0014GetDeviceInformation\u0012\u0011\n\tdevice_id\u0018\u0001 \u0001(\r\"\u0018\n\u0016GetDeviceConfiguration\"\u0088\u0001\n\u0011OverrideAssistant\u0012s\n\nerror_code\u0018\u0001 \u0001(\u000e2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ErrorCode\"\f\n\nStartSetup\"\u0084\u0001\n\rCompleteSetup\u0012s\n\nerror_code\u0018\u0001 \u0001(\u000e2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ErrorCode\"¥\u0001\n\u0019NotifyDeviceConfiguration\u0012\u0087\u0001\n\u0014device_configuration\u0018\u0001 \u0001(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceConfiguration\":\n\u0017UpdateDeviceInformation\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u0011\n\tdevice_id\u0018\u0002 \u0001(\r\"\u009f\u0001\n\u0017NotifyDeviceInformation\u0012\u0083\u0001\n\u0012device_information\u0018\u0001 \u0001(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.DeviceInformation\"Ã\u0001\n\u000eDeviceFeatures\u0012\u0010\n\bfeatures\u0018\u0001 \u0001(\r\u0012\u0019\n\u0011device_attributes\u0018\u0002 \u0001(\r\u0012\u0083\u0001\n\u0012feature_properties\u0018\u0003 \u0003(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.FeatureProperties\"\u0013\n\u0011GetDeviceFeatures*v\n\u0010ConnectionStatus\u0012\u001d\n\u0019CONNECTION_STATUS_UNKNOWN\u0010\u0000\u0012\u001f\n\u001bCONNECTION_STATUS_CONNECTED\u0010\u0001\u0012\"\n\u001eCONNECTION_STATUS_DISCONNECTED\u0010\u0002*\u0087\u0001\n\u000eDevicePresence\u0012\u001b\n\u0017DEVICE_PRESENCE_UNKNOWN\u0010\u0000\u0012\u001a\n\u0016DEVICE_PRESENCE_ACTIVE\u0010\u0001\u0012\u001c\n\u0018DEVICE_PRESENCE_INACTIVE\u0010\u0002\u0012\u001e\n\u001aDEVICE_PRESENCE_ACCESSIBLE\u0010\u0003b\u0006proto3"}, new q.h[]{Common.getDescriptor()});
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_fieldAccessorTable;

    public static final class CompleteSetup extends k0 implements CompleteSetupOrBuilder {
        public static final int ERROR_CODE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int errorCode_;
        private byte memoizedIsInitialized;
        private static final CompleteSetup DEFAULT_INSTANCE = new CompleteSetup();
        private static final y1<CompleteSetup> PARSER = new a();

        class a extends com.google.protobuf.c<CompleteSetup> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public CompleteSetup j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = CompleteSetup.newBuilder();
                try {
                    builderNewBuilder.m3207mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3186buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3186buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3186buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3186buildPartial());
                }
            }
        }

        public static CompleteSetup getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3180toBuilder();
        }

        public static CompleteSetup parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static CompleteSetup parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (CompleteSetup) PARSER.i(byteBuffer);
        }

        public static y1<CompleteSetup> parser() {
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
            if (!(obj instanceof CompleteSetup)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            CompleteSetup completeSetup = (CompleteSetup) obj;
            return this.errorCode_ == completeSetup.errorCode_ && getUnknownFields().equals(completeSetup.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
        public Common.ErrorCode getErrorCode() {
            Common.ErrorCode errorCodeValueOf = Common.ErrorCode.valueOf(this.errorCode_);
            return errorCodeValueOf == null ? Common.ErrorCode.UNRECOGNIZED : errorCodeValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
        public int getErrorCodeValue() {
            return this.errorCode_;
        }

        public y1<CompleteSetup> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber() ? m.l(1, this.errorCode_) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iL;
            return iL;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.errorCode_) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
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
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_fieldAccessorTable.d(CompleteSetup.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber()) {
                mVar.t0(1, this.errorCode_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new CompleteSetup();
        }

        public static final class Builder extends k0.b<Builder> implements CompleteSetupOrBuilder {
            private int errorCode_;

            public static final q.b getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_descriptor;
            }

            public Builder clearErrorCode() {
                this.errorCode_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
            public q.b getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
            public Common.ErrorCode getErrorCode() {
                Common.ErrorCode errorCodeValueOf = Common.ErrorCode.valueOf(this.errorCode_);
                return errorCodeValueOf == null ? Common.ErrorCode.UNRECOGNIZED : errorCodeValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
            public int getErrorCodeValue() {
                return this.errorCode_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_fieldAccessorTable.d(CompleteSetup.class, Builder.class);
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
            public Builder m3182addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CompleteSetup m3184build() throws v2 {
                CompleteSetup completeSetupM3186buildPartial = m3186buildPartial();
                if (completeSetupM3186buildPartial.isInitialized()) {
                    return completeSetupM3186buildPartial;
                }
                throw com.google.protobuf.a.a.k(completeSetupM3186buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CompleteSetup m3186buildPartial() {
                CompleteSetup completeSetup = new CompleteSetup(this);
                completeSetup.errorCode_ = this.errorCode_;
                y();
                return completeSetup;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3192clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CompleteSetup mo3176getDefaultInstanceForType() {
                return CompleteSetup.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3212setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3214setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3216setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3195clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3210mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.errorCode_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3190clear() {
                super.clear();
                this.errorCode_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3201clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3205mergeFrom(h1 h1Var) {
                if (h1Var instanceof CompleteSetup) {
                    return mergeFrom((CompleteSetup) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(CompleteSetup completeSetup) {
                if (completeSetup == CompleteSetup.getDefaultInstance()) {
                    return this;
                }
                if (completeSetup.errorCode_ != 0) {
                    setErrorCodeValue(completeSetup.getErrorCodeValue());
                }
                m3210mergeUnknownFields(completeSetup.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3207mergeFrom(k kVar, z zVar) throws IOException {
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
                                    this.errorCode_ = kVar.u();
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

        private CompleteSetup(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(CompleteSetup completeSetup) {
            return DEFAULT_INSTANCE.m3180toBuilder().mergeFrom(completeSetup);
        }

        public static CompleteSetup parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (CompleteSetup) PARSER.l(byteBuffer, zVar);
        }

        public static CompleteSetup parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static CompleteSetup parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (CompleteSetup) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.CompleteSetupOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public CompleteSetup mo3176getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3178newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3180toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private CompleteSetup() {
            this.memoizedIsInitialized = (byte) -1;
            this.errorCode_ = 0;
        }

        public static CompleteSetup parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (CompleteSetup) PARSER.b(jVar, zVar);
        }

        public static CompleteSetup parseFrom(byte[] bArr) throws n0 {
            return (CompleteSetup) PARSER.a(bArr);
        }

        public static CompleteSetup parseFrom(byte[] bArr, z zVar) throws n0 {
            return (CompleteSetup) PARSER.m(bArr, zVar);
        }

        public static CompleteSetup parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static CompleteSetup parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static CompleteSetup parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static CompleteSetup parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface CompleteSetupOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3176getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3176getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        Common.ErrorCode getErrorCode();

        int getErrorCodeValue();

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

    public enum ConnectionStatus implements m0.c {
        CONNECTION_STATUS_UNKNOWN(0),
        CONNECTION_STATUS_CONNECTED(1),
        CONNECTION_STATUS_DISCONNECTED(2),
        UNRECOGNIZED(-1);

        public static final int CONNECTION_STATUS_CONNECTED_VALUE = 1;
        public static final int CONNECTION_STATUS_DISCONNECTED_VALUE = 2;
        public static final int CONNECTION_STATUS_UNKNOWN_VALUE = 0;
        private final int value;
        private static final m0.d<ConnectionStatus> internalValueMap = new a();
        private static final ConnectionStatus[] VALUES = values();

        class a implements m0.d<ConnectionStatus> {
            a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ConnectionStatus findValueByNumber(int i) {
                return ConnectionStatus.forNumber(i);
            }
        }

        ConnectionStatus(int i) {
            this.value = i;
        }

        public static ConnectionStatus forNumber(int i) {
            if (i == 0) {
                return CONNECTION_STATUS_UNKNOWN;
            }
            if (i == 1) {
                return CONNECTION_STATUS_CONNECTED;
            }
            if (i != 2) {
                return null;
            }
            return CONNECTION_STATUS_DISCONNECTED;
        }

        public static final q.e getDescriptor() {
            return (q.e) Device.getDescriptor().i().get(0);
        }

        public static m0.d<ConnectionStatus> internalGetValueMap() {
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
        public static ConnectionStatus valueOf(int i) {
            return forNumber(i);
        }

        public static ConnectionStatus valueOf(q.f fVar) {
            if (fVar.g() == getDescriptor()) {
                if (fVar.f() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[fVar.f()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public static final class DeviceBattery extends k0 implements DeviceBatteryOrBuilder {
        public static final int LEVEL_FIELD_NUMBER = 1;
        public static final int SCALE_FIELD_NUMBER = 2;
        public static final int STATUS_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int level_;
        private byte memoizedIsInitialized;
        private int scale_;
        private int status_;
        private static final DeviceBattery DEFAULT_INSTANCE = new DeviceBattery();
        private static final y1<DeviceBattery> PARSER = new a();

        public enum Status implements m0.c {
            UNKNOWN(0),
            CHARGING(1),
            DISCHARGING(2),
            FULL(3),
            UNRECOGNIZED(-1);

            public static final int CHARGING_VALUE = 1;
            public static final int DISCHARGING_VALUE = 2;
            public static final int FULL_VALUE = 3;
            public static final int UNKNOWN_VALUE = 0;
            private final int value;
            private static final m0.d<Status> internalValueMap = new a();
            private static final Status[] VALUES = values();

            class a implements m0.d<Status> {
                a() {
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Status findValueByNumber(int i) {
                    return Status.forNumber(i);
                }
            }

            Status(int i) {
                this.value = i;
            }

            public static Status forNumber(int i) {
                if (i == 0) {
                    return UNKNOWN;
                }
                if (i == 1) {
                    return CHARGING;
                }
                if (i == 2) {
                    return DISCHARGING;
                }
                if (i != 3) {
                    return null;
                }
                return FULL;
            }

            public static final q.e getDescriptor() {
                return (q.e) DeviceBattery.getDescriptor().j().get(0);
            }

            public static m0.d<Status> internalGetValueMap() {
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
            public static Status valueOf(int i) {
                return forNumber(i);
            }

            public static Status valueOf(q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    if (fVar.f() == -1) {
                        return UNRECOGNIZED;
                    }
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        class a extends com.google.protobuf.c<DeviceBattery> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public DeviceBattery j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = DeviceBattery.newBuilder();
                try {
                    builderNewBuilder.m3249mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3228buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3228buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3228buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3228buildPartial());
                }
            }
        }

        public static DeviceBattery getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3222toBuilder();
        }

        public static DeviceBattery parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static DeviceBattery parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (DeviceBattery) PARSER.i(byteBuffer);
        }

        public static y1<DeviceBattery> parser() {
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
            if (!(obj instanceof DeviceBattery)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            DeviceBattery deviceBattery = (DeviceBattery) obj;
            return getLevel() == deviceBattery.getLevel() && getScale() == deviceBattery.getScale() && this.status_ == deviceBattery.status_ && getUnknownFields().equals(deviceBattery.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
        public int getLevel() {
            return this.level_;
        }

        public y1<DeviceBattery> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
        public int getScale() {
            return this.scale_;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.level_;
            int iX = i2 != 0 ? m.X(1, i2) : 0;
            int i3 = this.scale_;
            if (i3 != 0) {
                iX += m.X(2, i3);
            }
            if (this.status_ != Status.UNKNOWN.getNumber()) {
                iX += m.l(3, this.status_);
            }
            int serializedSize = iX + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
        public Status getStatus() {
            Status statusValueOf = Status.valueOf(this.status_);
            return statusValueOf == null ? Status.UNRECOGNIZED : statusValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
        public int getStatusValue() {
            return this.status_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getLevel()) * 37) + 2) * 53) + getScale()) * 37) + 3) * 53) + this.status_) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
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
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_fieldAccessorTable.d(DeviceBattery.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.level_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            int i2 = this.scale_;
            if (i2 != 0) {
                mVar.Z0(2, i2);
            }
            if (this.status_ != Status.UNKNOWN.getNumber()) {
                mVar.t0(3, this.status_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new DeviceBattery();
        }

        public static final class Builder extends k0.b<Builder> implements DeviceBatteryOrBuilder {
            private int level_;
            private int scale_;
            private int status_;

            public static final q.b getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_descriptor;
            }

            public Builder clearLevel() {
                this.level_ = 0;
                z();
                return this;
            }

            public Builder clearScale() {
                this.scale_ = 0;
                z();
                return this;
            }

            public Builder clearStatus() {
                this.status_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
            public q.b getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
            public int getLevel() {
                return this.level_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
            public int getScale() {
                return this.scale_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
            public Status getStatus() {
                Status statusValueOf = Status.valueOf(this.status_);
                return statusValueOf == null ? Status.UNRECOGNIZED : statusValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
            public int getStatusValue() {
                return this.status_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_fieldAccessorTable.d(DeviceBattery.class, Builder.class);
            }

            public Builder setLevel(int i) {
                this.level_ = i;
                z();
                return this;
            }

            public Builder setScale(int i) {
                this.scale_ = i;
                z();
                return this;
            }

            public Builder setStatus(Status status) {
                status.getClass();
                this.status_ = status.getNumber();
                z();
                return this;
            }

            public Builder setStatusValue(int i) {
                this.status_ = i;
                z();
                return this;
            }

            private Builder() {
                this.status_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3224addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceBattery m3226build() throws v2 {
                DeviceBattery deviceBatteryM3228buildPartial = m3228buildPartial();
                if (deviceBatteryM3228buildPartial.isInitialized()) {
                    return deviceBatteryM3228buildPartial;
                }
                throw com.google.protobuf.a.a.k(deviceBatteryM3228buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceBattery m3228buildPartial() {
                DeviceBattery deviceBattery = new DeviceBattery(this);
                deviceBattery.level_ = this.level_;
                deviceBattery.scale_ = this.scale_;
                deviceBattery.status_ = this.status_;
                y();
                return deviceBattery;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3234clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceBattery mo3218getDefaultInstanceForType() {
                return DeviceBattery.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3254setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3256setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3258setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3237clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3252mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.status_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3232clear() {
                super.clear();
                this.level_ = 0;
                this.scale_ = 0;
                this.status_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3243clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3247mergeFrom(h1 h1Var) {
                if (h1Var instanceof DeviceBattery) {
                    return mergeFrom((DeviceBattery) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(DeviceBattery deviceBattery) {
                if (deviceBattery == DeviceBattery.getDefaultInstance()) {
                    return this;
                }
                if (deviceBattery.getLevel() != 0) {
                    setLevel(deviceBattery.getLevel());
                }
                if (deviceBattery.getScale() != 0) {
                    setScale(deviceBattery.getScale());
                }
                if (deviceBattery.status_ != 0) {
                    setStatusValue(deviceBattery.getStatusValue());
                }
                m3252mergeUnknownFields(deviceBattery.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3249mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.level_ = kVar.M();
                                } else if (iL == 16) {
                                    this.scale_ = kVar.M();
                                } else if (iL != 24) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.status_ = kVar.u();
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

        private DeviceBattery(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(DeviceBattery deviceBattery) {
            return DEFAULT_INSTANCE.m3222toBuilder().mergeFrom(deviceBattery);
        }

        public static DeviceBattery parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (DeviceBattery) PARSER.l(byteBuffer, zVar);
        }

        public static DeviceBattery parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static DeviceBattery parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (DeviceBattery) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceBatteryOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DeviceBattery mo3218getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3220newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3222toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private DeviceBattery() {
            this.memoizedIsInitialized = (byte) -1;
            this.status_ = 0;
        }

        public static DeviceBattery parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (DeviceBattery) PARSER.b(jVar, zVar);
        }

        public static DeviceBattery parseFrom(byte[] bArr) throws n0 {
            return (DeviceBattery) PARSER.a(bArr);
        }

        public static DeviceBattery parseFrom(byte[] bArr, z zVar) throws n0 {
            return (DeviceBattery) PARSER.m(bArr, zVar);
        }

        public static DeviceBattery parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static DeviceBattery parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static DeviceBattery parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static DeviceBattery parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface DeviceBatteryOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3218getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3218getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        int getLevel();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        int getScale();

        DeviceBattery.Status getStatus();

        int getStatusValue();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class DeviceConfiguration extends k0 implements DeviceConfigurationOrBuilder {
        public static final int NEEDS_ASSISTANT_OVERRIDE_FIELD_NUMBER = 1;
        public static final int NEEDS_SETUP_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private boolean needsAssistantOverride_;
        private boolean needsSetup_;
        private static final DeviceConfiguration DEFAULT_INSTANCE = new DeviceConfiguration();
        private static final y1<DeviceConfiguration> PARSER = new a();

        class a extends com.google.protobuf.c<DeviceConfiguration> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public DeviceConfiguration j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = DeviceConfiguration.newBuilder();
                try {
                    builderNewBuilder.m3291mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3270buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3270buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3270buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3270buildPartial());
                }
            }
        }

        public static DeviceConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3264toBuilder();
        }

        public static DeviceConfiguration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static DeviceConfiguration parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (DeviceConfiguration) PARSER.i(byteBuffer);
        }

        public static y1<DeviceConfiguration> parser() {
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
            if (!(obj instanceof DeviceConfiguration)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            DeviceConfiguration deviceConfiguration = (DeviceConfiguration) obj;
            return getNeedsAssistantOverride() == deviceConfiguration.getNeedsAssistantOverride() && getNeedsSetup() == deviceConfiguration.getNeedsSetup() && getUnknownFields().equals(deviceConfiguration.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
        public boolean getNeedsAssistantOverride() {
            return this.needsAssistantOverride_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
        public boolean getNeedsSetup() {
            return this.needsSetup_;
        }

        public y1<DeviceConfiguration> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            boolean z = this.needsAssistantOverride_;
            int iE = z ? m.e(1, z) : 0;
            boolean z2 = this.needsSetup_;
            if (z2) {
                iE += m.e(2, z2);
            }
            int serializedSize = iE + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + m0.c(getNeedsAssistantOverride())) * 37) + 2) * 53) + m0.c(getNeedsSetup())) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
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
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_fieldAccessorTable.d(DeviceConfiguration.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            boolean z = this.needsAssistantOverride_;
            if (z) {
                mVar.l0(1, z);
            }
            boolean z2 = this.needsSetup_;
            if (z2) {
                mVar.l0(2, z2);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new DeviceConfiguration();
        }

        public static final class Builder extends k0.b<Builder> implements DeviceConfigurationOrBuilder {
            private boolean needsAssistantOverride_;
            private boolean needsSetup_;

            public static final q.b getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_descriptor;
            }

            public Builder clearNeedsAssistantOverride() {
                this.needsAssistantOverride_ = false;
                z();
                return this;
            }

            public Builder clearNeedsSetup() {
                this.needsSetup_ = false;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
            public q.b getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
            public boolean getNeedsAssistantOverride() {
                return this.needsAssistantOverride_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
            public boolean getNeedsSetup() {
                return this.needsSetup_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_fieldAccessorTable.d(DeviceConfiguration.class, Builder.class);
            }

            public Builder setNeedsAssistantOverride(boolean z) {
                this.needsAssistantOverride_ = z;
                z();
                return this;
            }

            public Builder setNeedsSetup(boolean z) {
                this.needsSetup_ = z;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3266addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceConfiguration m3268build() throws v2 {
                DeviceConfiguration deviceConfigurationM3270buildPartial = m3270buildPartial();
                if (deviceConfigurationM3270buildPartial.isInitialized()) {
                    return deviceConfigurationM3270buildPartial;
                }
                throw com.google.protobuf.a.a.k(deviceConfigurationM3270buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceConfiguration m3270buildPartial() {
                DeviceConfiguration deviceConfiguration = new DeviceConfiguration(this);
                deviceConfiguration.needsAssistantOverride_ = this.needsAssistantOverride_;
                deviceConfiguration.needsSetup_ = this.needsSetup_;
                y();
                return deviceConfiguration;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3276clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceConfiguration mo3260getDefaultInstanceForType() {
                return DeviceConfiguration.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3296setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3298setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3300setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3279clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3294mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3274clear() {
                super.clear();
                this.needsAssistantOverride_ = false;
                this.needsSetup_ = false;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3285clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3289mergeFrom(h1 h1Var) {
                if (h1Var instanceof DeviceConfiguration) {
                    return mergeFrom((DeviceConfiguration) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(DeviceConfiguration deviceConfiguration) {
                if (deviceConfiguration == DeviceConfiguration.getDefaultInstance()) {
                    return this;
                }
                if (deviceConfiguration.getNeedsAssistantOverride()) {
                    setNeedsAssistantOverride(deviceConfiguration.getNeedsAssistantOverride());
                }
                if (deviceConfiguration.getNeedsSetup()) {
                    setNeedsSetup(deviceConfiguration.getNeedsSetup());
                }
                m3294mergeUnknownFields(deviceConfiguration.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3291mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.needsAssistantOverride_ = kVar.r();
                                } else if (iL != 16) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.needsSetup_ = kVar.r();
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

        private DeviceConfiguration(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(DeviceConfiguration deviceConfiguration) {
            return DEFAULT_INSTANCE.m3264toBuilder().mergeFrom(deviceConfiguration);
        }

        public static DeviceConfiguration parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (DeviceConfiguration) PARSER.l(byteBuffer, zVar);
        }

        public static DeviceConfiguration parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static DeviceConfiguration parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (DeviceConfiguration) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceConfigurationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DeviceConfiguration mo3260getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3262newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3264toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private DeviceConfiguration() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static DeviceConfiguration parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (DeviceConfiguration) PARSER.b(jVar, zVar);
        }

        public static DeviceConfiguration parseFrom(byte[] bArr) throws n0 {
            return (DeviceConfiguration) PARSER.a(bArr);
        }

        public static DeviceConfiguration parseFrom(byte[] bArr, z zVar) throws n0 {
            return (DeviceConfiguration) PARSER.m(bArr, zVar);
        }

        public static DeviceConfiguration parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static DeviceConfiguration parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static DeviceConfiguration parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static DeviceConfiguration parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface DeviceConfigurationOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3260getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3260getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        boolean getNeedsAssistantOverride();

        boolean getNeedsSetup();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class DeviceFeatures extends k0 implements DeviceFeaturesOrBuilder {
        public static final int DEVICE_ATTRIBUTES_FIELD_NUMBER = 2;
        public static final int FEATURES_FIELD_NUMBER = 1;
        public static final int FEATURE_PROPERTIES_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int deviceAttributes_;
        private List<FeatureProperties> featureProperties_;
        private int features_;
        private byte memoizedIsInitialized;
        private static final DeviceFeatures DEFAULT_INSTANCE = new DeviceFeatures();
        private static final y1<DeviceFeatures> PARSER = new a();

        class a extends com.google.protobuf.c<DeviceFeatures> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public DeviceFeatures j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = DeviceFeatures.newBuilder();
                try {
                    builderNewBuilder.m3333mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3312buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3312buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3312buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3312buildPartial());
                }
            }
        }

        public static DeviceFeatures getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3306toBuilder();
        }

        public static DeviceFeatures parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static DeviceFeatures parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (DeviceFeatures) PARSER.i(byteBuffer);
        }

        public static y1<DeviceFeatures> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceFeatures)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            DeviceFeatures deviceFeatures = (DeviceFeatures) obj;
            return getFeatures() == deviceFeatures.getFeatures() && getDeviceAttributes() == deviceFeatures.getDeviceAttributes() && getFeaturePropertiesList().equals(deviceFeatures.getFeaturePropertiesList()) && getUnknownFields().equals(deviceFeatures.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public int getDeviceAttributes() {
            return this.deviceAttributes_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public FeatureProperties getFeatureProperties(int i) {
            return this.featureProperties_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public int getFeaturePropertiesCount() {
            return this.featureProperties_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public List<FeatureProperties> getFeaturePropertiesList() {
            return this.featureProperties_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public FeaturePropertiesOrBuilder getFeaturePropertiesOrBuilder(int i) {
            return this.featureProperties_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public List<? extends FeaturePropertiesOrBuilder> getFeaturePropertiesOrBuilderList() {
            return this.featureProperties_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public int getFeatures() {
            return this.features_;
        }

        public y1<DeviceFeatures> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.features_;
            int iX = i2 != 0 ? m.X(1, i2) : 0;
            int i3 = this.deviceAttributes_;
            if (i3 != 0) {
                iX += m.X(2, i3);
            }
            for (int i4 = 0; i4 < this.featureProperties_.size(); i4++) {
                iX += m.G(3, this.featureProperties_.get(i4));
            }
            int serializedSize = iX + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getFeatures()) * 37) + 2) * 53) + getDeviceAttributes();
            if (getFeaturePropertiesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getFeaturePropertiesList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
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
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_fieldAccessorTable.d(DeviceFeatures.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.features_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            int i2 = this.deviceAttributes_;
            if (i2 != 0) {
                mVar.Z0(2, i2);
            }
            for (int i3 = 0; i3 < this.featureProperties_.size(); i3++) {
                mVar.J0(3, this.featureProperties_.get(i3));
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new DeviceFeatures();
        }

        public static final class Builder extends k0.b<Builder> implements DeviceFeaturesOrBuilder {
            private int bitField0_;
            private int deviceAttributes_;
            private g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> featurePropertiesBuilder_;
            private List<FeatureProperties> featureProperties_;
            private int features_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.featureProperties_ = new ArrayList(this.featureProperties_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> E() {
                if (this.featurePropertiesBuilder_ == null) {
                    this.featurePropertiesBuilder_ = new g2<>(this.featureProperties_, (this.bitField0_ & 1) != 0, p(), w());
                    this.featureProperties_ = null;
                }
                return this.featurePropertiesBuilder_;
            }

            public static final q.b getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_descriptor;
            }

            public Builder addAllFeatureProperties(Iterable<? extends FeatureProperties> iterable) {
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.featureProperties_);
                z();
                return this;
            }

            public Builder addFeatureProperties(FeatureProperties featureProperties) {
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                if (g2Var != null) {
                    g2Var.f(featureProperties);
                    return this;
                }
                featureProperties.getClass();
                C();
                this.featureProperties_.add(featureProperties);
                z();
                return this;
            }

            public FeatureProperties.Builder addFeaturePropertiesBuilder() {
                return E().d(FeatureProperties.getDefaultInstance());
            }

            public Builder clearDeviceAttributes() {
                this.deviceAttributes_ = 0;
                z();
                return this;
            }

            public Builder clearFeatureProperties() {
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.featureProperties_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            public Builder clearFeatures() {
                this.features_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public q.b getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public int getDeviceAttributes() {
                return this.deviceAttributes_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public FeatureProperties getFeatureProperties(int i) {
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                return g2Var == null ? this.featureProperties_.get(i) : g2Var.o(i);
            }

            public FeatureProperties.Builder getFeaturePropertiesBuilder(int i) {
                return E().l(i);
            }

            public List<FeatureProperties.Builder> getFeaturePropertiesBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public int getFeaturePropertiesCount() {
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                return g2Var == null ? this.featureProperties_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public List<FeatureProperties> getFeaturePropertiesList() {
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.featureProperties_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public FeaturePropertiesOrBuilder getFeaturePropertiesOrBuilder(int i) {
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                return g2Var == null ? this.featureProperties_.get(i) : (FeaturePropertiesOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public List<? extends FeaturePropertiesOrBuilder> getFeaturePropertiesOrBuilderList() {
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.featureProperties_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public int getFeatures() {
                return this.features_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_fieldAccessorTable.d(DeviceFeatures.class, Builder.class);
            }

            public Builder removeFeatureProperties(int i) {
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.featureProperties_.remove(i);
                z();
                return this;
            }

            public Builder setDeviceAttributes(int i) {
                this.deviceAttributes_ = i;
                z();
                return this;
            }

            public Builder setFeatureProperties(int i, FeatureProperties featureProperties) {
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, featureProperties);
                    return this;
                }
                featureProperties.getClass();
                C();
                this.featureProperties_.set(i, featureProperties);
                z();
                return this;
            }

            public Builder setFeatures(int i) {
                this.features_ = i;
                z();
                return this;
            }

            private Builder() {
                this.featureProperties_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3308addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceFeatures m3310build() throws v2 {
                DeviceFeatures deviceFeaturesM3312buildPartial = m3312buildPartial();
                if (deviceFeaturesM3312buildPartial.isInitialized()) {
                    return deviceFeaturesM3312buildPartial;
                }
                throw com.google.protobuf.a.a.k(deviceFeaturesM3312buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceFeatures m3312buildPartial() {
                DeviceFeatures deviceFeatures = new DeviceFeatures(this);
                deviceFeatures.features_ = this.features_;
                deviceFeatures.deviceAttributes_ = this.deviceAttributes_;
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                if (g2Var == null) {
                    if ((this.bitField0_ & 1) != 0) {
                        this.featureProperties_ = Collections.unmodifiableList(this.featureProperties_);
                        this.bitField0_ &= -2;
                    }
                    deviceFeatures.featureProperties_ = this.featureProperties_;
                } else {
                    deviceFeatures.featureProperties_ = g2Var.g();
                }
                y();
                return deviceFeatures;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3318clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceFeatures mo3302getDefaultInstanceForType() {
                return DeviceFeatures.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3338setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3340setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3342setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public FeatureProperties.Builder addFeaturePropertiesBuilder(int i) {
                return E().c(i, FeatureProperties.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3321clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3336mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.featureProperties_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3316clear() {
                super.clear();
                this.features_ = 0;
                this.deviceAttributes_ = 0;
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                if (g2Var == null) {
                    this.featureProperties_ = Collections.EMPTY_LIST;
                } else {
                    this.featureProperties_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                return this;
            }

            public Builder addFeatureProperties(int i, FeatureProperties featureProperties) {
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                if (g2Var == null) {
                    featureProperties.getClass();
                    C();
                    this.featureProperties_.add(i, featureProperties);
                    z();
                    return this;
                }
                g2Var.e(i, featureProperties);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3327clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3331mergeFrom(h1 h1Var) {
                if (h1Var instanceof DeviceFeatures) {
                    return mergeFrom((DeviceFeatures) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setFeatureProperties(int i, FeatureProperties.Builder builder) {
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                if (g2Var == null) {
                    C();
                    this.featureProperties_.set(i, builder.m3437build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m3437build());
                return this;
            }

            public Builder mergeFrom(DeviceFeatures deviceFeatures) {
                if (deviceFeatures == DeviceFeatures.getDefaultInstance()) {
                    return this;
                }
                if (deviceFeatures.getFeatures() != 0) {
                    setFeatures(deviceFeatures.getFeatures());
                }
                if (deviceFeatures.getDeviceAttributes() != 0) {
                    setDeviceAttributes(deviceFeatures.getDeviceAttributes());
                }
                if (this.featurePropertiesBuilder_ == null) {
                    if (!deviceFeatures.featureProperties_.isEmpty()) {
                        if (this.featureProperties_.isEmpty()) {
                            this.featureProperties_ = deviceFeatures.featureProperties_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.featureProperties_.addAll(deviceFeatures.featureProperties_);
                        }
                        z();
                    }
                } else if (!deviceFeatures.featureProperties_.isEmpty()) {
                    if (this.featurePropertiesBuilder_.u()) {
                        this.featurePropertiesBuilder_.i();
                        this.featurePropertiesBuilder_ = null;
                        this.featureProperties_ = deviceFeatures.featureProperties_;
                        this.bitField0_ &= -2;
                        this.featurePropertiesBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.featurePropertiesBuilder_.b(deviceFeatures.featureProperties_);
                    }
                }
                m3336mergeUnknownFields(deviceFeatures.getUnknownFields());
                z();
                return this;
            }

            public Builder addFeatureProperties(FeatureProperties.Builder builder) {
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                if (g2Var == null) {
                    C();
                    this.featureProperties_.add(builder.m3437build());
                    z();
                    return this;
                }
                g2Var.f(builder.m3437build());
                return this;
            }

            public Builder addFeatureProperties(int i, FeatureProperties.Builder builder) {
                g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                if (g2Var == null) {
                    C();
                    this.featureProperties_.add(i, builder.m3437build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m3437build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3333mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.features_ = kVar.M();
                                } else if (iL == 16) {
                                    this.deviceAttributes_ = kVar.M();
                                } else if (iL != 26) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    FeatureProperties featurePropertiesB = kVar.B(FeatureProperties.parser(), zVar);
                                    g2<FeatureProperties, FeatureProperties.Builder, FeaturePropertiesOrBuilder> g2Var = this.featurePropertiesBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.featureProperties_.add(featurePropertiesB);
                                    } else {
                                        g2Var.f(featurePropertiesB);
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

        private DeviceFeatures(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(DeviceFeatures deviceFeatures) {
            return DEFAULT_INSTANCE.m3306toBuilder().mergeFrom(deviceFeatures);
        }

        public static DeviceFeatures parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (DeviceFeatures) PARSER.l(byteBuffer, zVar);
        }

        public static DeviceFeatures parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static DeviceFeatures parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (DeviceFeatures) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceFeaturesOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DeviceFeatures mo3302getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3304newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3306toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private DeviceFeatures() {
            this.memoizedIsInitialized = (byte) -1;
            this.featureProperties_ = Collections.EMPTY_LIST;
        }

        public static DeviceFeatures parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (DeviceFeatures) PARSER.b(jVar, zVar);
        }

        public static DeviceFeatures parseFrom(byte[] bArr) throws n0 {
            return (DeviceFeatures) PARSER.a(bArr);
        }

        public static DeviceFeatures parseFrom(byte[] bArr, z zVar) throws n0 {
            return (DeviceFeatures) PARSER.m(bArr, zVar);
        }

        public static DeviceFeatures parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static DeviceFeatures parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static DeviceFeatures parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static DeviceFeatures parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface DeviceFeaturesOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3302getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3302getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        int getDeviceAttributes();

        FeatureProperties getFeatureProperties(int i);

        int getFeaturePropertiesCount();

        List<FeatureProperties> getFeaturePropertiesList();

        FeaturePropertiesOrBuilder getFeaturePropertiesOrBuilder(int i);

        List<? extends FeaturePropertiesOrBuilder> getFeaturePropertiesOrBuilderList();

        int getFeatures();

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

    public static final class DeviceInformation extends k0 implements DeviceInformationOrBuilder {
        public static final int ASSOCIATED_DEVICES_FIELD_NUMBER = 9;
        public static final int BATTERY_FIELD_NUMBER = 6;
        public static final int DEVICE_ID_FIELD_NUMBER = 5;
        public static final int DEVICE_TYPE_FIELD_NUMBER = 4;
        public static final int NAME_FIELD_NUMBER = 2;
        public static final int PRODUCT_COLOR_FIELD_NUMBER = 8;
        public static final int SERIAL_NUMBER_FIELD_NUMBER = 1;
        public static final int STATUS_FIELD_NUMBER = 7;
        public static final int SUPPORTED_SPEECH_INITIATIONS_FIELD_NUMBER = 10;
        public static final int SUPPORTED_TRANSPORTS_FIELD_NUMBER = 3;
        public static final int SUPPORTED_WAKEWORDS_FIELD_NUMBER = 11;
        private static final long serialVersionUID = 0;
        private int associatedDevicesMemoizedSerializedSize;
        private m0.g associatedDevices_;
        private DeviceBattery battery_;
        private int deviceId_;
        private volatile Object deviceType_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private int productColor_;
        private volatile Object serialNumber_;
        private DeviceStatus status_;
        private int supportedSpeechInitiationsMemoizedSerializedSize;
        private List<Integer> supportedSpeechInitiations_;
        private int supportedTransportsMemoizedSerializedSize;
        private List<Integer> supportedTransports_;
        private u0 supportedWakewords_;
        private static final m0.h.a<Integer, Common.Transport> supportedTransports_converter_ = new a();
        private static final m0.h.a<Integer, Common.SpeechInitiationType> supportedSpeechInitiations_converter_ = new b();
        private static final DeviceInformation DEFAULT_INSTANCE = new DeviceInformation();
        private static final y1<DeviceInformation> PARSER = new c();

        public static final class Builder extends k0.b<Builder> implements DeviceInformationOrBuilder {
            private m0.g associatedDevices_;
            private l2<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> batteryBuilder_;
            private DeviceBattery battery_;
            private int bitField0_;
            private int deviceId_;
            private Object deviceType_;
            private Object name_;
            private int productColor_;
            private Object serialNumber_;
            private l2<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> statusBuilder_;
            private DeviceStatus status_;
            private List<Integer> supportedSpeechInitiations_;
            private List<Integer> supportedTransports_;
            private u0 supportedWakewords_;

            private void C() {
                if ((this.bitField0_ & 2) == 0) {
                    this.associatedDevices_ = k0.mutableCopy(this.associatedDevices_);
                    this.bitField0_ |= 2;
                }
            }

            private void E() {
                if ((this.bitField0_ & 4) == 0) {
                    this.supportedSpeechInitiations_ = new ArrayList(this.supportedSpeechInitiations_);
                    this.bitField0_ |= 4;
                }
            }

            private void F() {
                if ((this.bitField0_ & 1) == 0) {
                    this.supportedTransports_ = new ArrayList(this.supportedTransports_);
                    this.bitField0_ |= 1;
                }
            }

            private void G() {
                if ((this.bitField0_ & 8) == 0) {
                    this.supportedWakewords_ = new t0(this.supportedWakewords_);
                    this.bitField0_ |= 8;
                }
            }

            private l2<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> I() {
                if (this.batteryBuilder_ == null) {
                    this.batteryBuilder_ = new l2<>(getBattery(), p(), w());
                    this.battery_ = null;
                }
                return this.batteryBuilder_;
            }

            private l2<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> J() {
                if (this.statusBuilder_ == null) {
                    this.statusBuilder_ = new l2<>(getStatus(), p(), w());
                    this.status_ = null;
                }
                return this.statusBuilder_;
            }

            public static final q.b getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_descriptor;
            }

            public Builder addAllAssociatedDevices(Iterable<? extends Integer> iterable) {
                C();
                com.google.protobuf.b.a.a(iterable, this.associatedDevices_);
                z();
                return this;
            }

            public Builder addAllSupportedSpeechInitiations(Iterable<? extends Common.SpeechInitiationType> iterable) {
                E();
                Iterator<? extends Common.SpeechInitiationType> it = iterable.iterator();
                while (it.hasNext()) {
                    this.supportedSpeechInitiations_.add(Integer.valueOf(it.next().getNumber()));
                }
                z();
                return this;
            }

            public Builder addAllSupportedSpeechInitiationsValue(Iterable<Integer> iterable) {
                E();
                for (Integer num : iterable) {
                    num.intValue();
                    this.supportedSpeechInitiations_.add(num);
                }
                z();
                return this;
            }

            public Builder addAllSupportedTransports(Iterable<? extends Common.Transport> iterable) {
                F();
                Iterator<? extends Common.Transport> it = iterable.iterator();
                while (it.hasNext()) {
                    this.supportedTransports_.add(Integer.valueOf(it.next().getNumber()));
                }
                z();
                return this;
            }

            public Builder addAllSupportedTransportsValue(Iterable<Integer> iterable) {
                F();
                for (Integer num : iterable) {
                    num.intValue();
                    this.supportedTransports_.add(num);
                }
                z();
                return this;
            }

            public Builder addAllSupportedWakewords(Iterable<String> iterable) {
                G();
                com.google.protobuf.b.a.a(iterable, this.supportedWakewords_);
                z();
                return this;
            }

            public Builder addAssociatedDevices(int i) {
                C();
                this.associatedDevices_.addInt(i);
                z();
                return this;
            }

            public Builder addSupportedSpeechInitiations(Common.SpeechInitiationType speechInitiationType) {
                speechInitiationType.getClass();
                E();
                this.supportedSpeechInitiations_.add(Integer.valueOf(speechInitiationType.getNumber()));
                z();
                return this;
            }

            public Builder addSupportedSpeechInitiationsValue(int i) {
                E();
                this.supportedSpeechInitiations_.add(Integer.valueOf(i));
                z();
                return this;
            }

            public Builder addSupportedTransports(Common.Transport transport) {
                transport.getClass();
                F();
                this.supportedTransports_.add(Integer.valueOf(transport.getNumber()));
                z();
                return this;
            }

            public Builder addSupportedTransportsValue(int i) {
                F();
                this.supportedTransports_.add(Integer.valueOf(i));
                z();
                return this;
            }

            public Builder addSupportedWakewords(String str) {
                str.getClass();
                G();
                this.supportedWakewords_.add(str);
                z();
                return this;
            }

            public Builder addSupportedWakewordsBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                G();
                this.supportedWakewords_.w(jVar);
                z();
                return this;
            }

            public Builder clearAssociatedDevices() {
                this.associatedDevices_ = k0.emptyIntList();
                this.bitField0_ &= -3;
                z();
                return this;
            }

            public Builder clearBattery() {
                if (this.batteryBuilder_ == null) {
                    this.battery_ = null;
                    z();
                    return this;
                }
                this.battery_ = null;
                this.batteryBuilder_ = null;
                return this;
            }

            public Builder clearDeviceId() {
                this.deviceId_ = 0;
                z();
                return this;
            }

            public Builder clearDeviceType() {
                this.deviceType_ = DeviceInformation.getDefaultInstance().getDeviceType();
                z();
                return this;
            }

            public Builder clearName() {
                this.name_ = DeviceInformation.getDefaultInstance().getName();
                z();
                return this;
            }

            public Builder clearProductColor() {
                this.productColor_ = 0;
                z();
                return this;
            }

            public Builder clearSerialNumber() {
                this.serialNumber_ = DeviceInformation.getDefaultInstance().getSerialNumber();
                z();
                return this;
            }

            public Builder clearStatus() {
                if (this.statusBuilder_ == null) {
                    this.status_ = null;
                    z();
                    return this;
                }
                this.status_ = null;
                this.statusBuilder_ = null;
                return this;
            }

            public Builder clearSupportedSpeechInitiations() {
                this.supportedSpeechInitiations_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -5;
                z();
                return this;
            }

            public Builder clearSupportedTransports() {
                this.supportedTransports_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            public Builder clearSupportedWakewords() {
                this.supportedWakewords_ = t0.d;
                this.bitField0_ &= -9;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getAssociatedDevices(int i) {
                return this.associatedDevices_.getInt(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getAssociatedDevicesCount() {
                return this.associatedDevices_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public List<Integer> getAssociatedDevicesList() {
                return (this.bitField0_ & 2) != 0 ? Collections.unmodifiableList(this.associatedDevices_) : this.associatedDevices_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public DeviceBattery getBattery() {
                l2<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> l2Var = this.batteryBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                DeviceBattery deviceBattery = this.battery_;
                return deviceBattery == null ? DeviceBattery.getDefaultInstance() : deviceBattery;
            }

            public DeviceBattery.Builder getBatteryBuilder() {
                z();
                return I().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public DeviceBatteryOrBuilder getBatteryOrBuilder() {
                l2<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> l2Var = this.batteryBuilder_;
                if (l2Var != null) {
                    return (DeviceBatteryOrBuilder) l2Var.g();
                }
                DeviceBattery deviceBattery = this.battery_;
                return deviceBattery == null ? DeviceBattery.getDefaultInstance() : deviceBattery;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public q.b getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getDeviceId() {
                return this.deviceId_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public String getDeviceType() {
                Object obj = this.deviceType_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.deviceType_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public com.google.protobuf.j getDeviceTypeBytes() {
                Object obj = this.deviceType_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.deviceType_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.name_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public com.google.protobuf.j getNameBytes() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.name_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getProductColor() {
                return this.productColor_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public String getSerialNumber() {
                Object obj = this.serialNumber_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.serialNumber_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public com.google.protobuf.j getSerialNumberBytes() {
                Object obj = this.serialNumber_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.serialNumber_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public DeviceStatus getStatus() {
                l2<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> l2Var = this.statusBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                DeviceStatus deviceStatus = this.status_;
                return deviceStatus == null ? DeviceStatus.getDefaultInstance() : deviceStatus;
            }

            public DeviceStatus.Builder getStatusBuilder() {
                z();
                return J().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public DeviceStatusOrBuilder getStatusOrBuilder() {
                l2<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> l2Var = this.statusBuilder_;
                if (l2Var != null) {
                    return (DeviceStatusOrBuilder) l2Var.g();
                }
                DeviceStatus deviceStatus = this.status_;
                return deviceStatus == null ? DeviceStatus.getDefaultInstance() : deviceStatus;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public Common.SpeechInitiationType getSupportedSpeechInitiations(int i) {
                return (Common.SpeechInitiationType) DeviceInformation.supportedSpeechInitiations_converter_.convert(this.supportedSpeechInitiations_.get(i));
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getSupportedSpeechInitiationsCount() {
                return this.supportedSpeechInitiations_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public List<Common.SpeechInitiationType> getSupportedSpeechInitiationsList() {
                return new m0.h(this.supportedSpeechInitiations_, DeviceInformation.supportedSpeechInitiations_converter_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getSupportedSpeechInitiationsValue(int i) {
                return this.supportedSpeechInitiations_.get(i).intValue();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public List<Integer> getSupportedSpeechInitiationsValueList() {
                return Collections.unmodifiableList(this.supportedSpeechInitiations_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public Common.Transport getSupportedTransports(int i) {
                return (Common.Transport) DeviceInformation.supportedTransports_converter_.convert(this.supportedTransports_.get(i));
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getSupportedTransportsCount() {
                return this.supportedTransports_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public List<Common.Transport> getSupportedTransportsList() {
                return new m0.h(this.supportedTransports_, DeviceInformation.supportedTransports_converter_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getSupportedTransportsValue(int i) {
                return this.supportedTransports_.get(i).intValue();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public List<Integer> getSupportedTransportsValueList() {
                return Collections.unmodifiableList(this.supportedTransports_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public String getSupportedWakewords(int i) {
                return (String) this.supportedWakewords_.get(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public com.google.protobuf.j getSupportedWakewordsBytes(int i) {
                return this.supportedWakewords_.getByteString(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public int getSupportedWakewordsCount() {
                return this.supportedWakewords_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public boolean hasBattery() {
                return (this.batteryBuilder_ == null && this.battery_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public boolean hasStatus() {
                return (this.statusBuilder_ == null && this.status_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeBattery(DeviceBattery deviceBattery) {
                l2<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> l2Var = this.batteryBuilder_;
                if (l2Var != null) {
                    l2Var.h(deviceBattery);
                    return this;
                }
                DeviceBattery deviceBattery2 = this.battery_;
                if (deviceBattery2 != null) {
                    this.battery_ = DeviceBattery.newBuilder(deviceBattery2).mergeFrom(deviceBattery).m3228buildPartial();
                } else {
                    this.battery_ = deviceBattery;
                }
                z();
                return this;
            }

            public Builder mergeStatus(DeviceStatus deviceStatus) {
                l2<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> l2Var = this.statusBuilder_;
                if (l2Var != null) {
                    l2Var.h(deviceStatus);
                    return this;
                }
                DeviceStatus deviceStatus2 = this.status_;
                if (deviceStatus2 != null) {
                    this.status_ = DeviceStatus.newBuilder(deviceStatus2).mergeFrom(deviceStatus).m3397buildPartial();
                } else {
                    this.status_ = deviceStatus;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_fieldAccessorTable.d(DeviceInformation.class, Builder.class);
            }

            public Builder setAssociatedDevices(int i, int i2) {
                C();
                this.associatedDevices_.setInt(i, i2);
                z();
                return this;
            }

            public Builder setBattery(DeviceBattery deviceBattery) {
                l2<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> l2Var = this.batteryBuilder_;
                if (l2Var != null) {
                    l2Var.j(deviceBattery);
                    return this;
                }
                deviceBattery.getClass();
                this.battery_ = deviceBattery;
                z();
                return this;
            }

            public Builder setDeviceId(int i) {
                this.deviceId_ = i;
                z();
                return this;
            }

            public Builder setDeviceType(String str) {
                str.getClass();
                this.deviceType_ = str;
                z();
                return this;
            }

            public Builder setDeviceTypeBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.deviceType_ = jVar;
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

            public Builder setProductColor(int i) {
                this.productColor_ = i;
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

            public Builder setStatus(DeviceStatus deviceStatus) {
                l2<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> l2Var = this.statusBuilder_;
                if (l2Var != null) {
                    l2Var.j(deviceStatus);
                    return this;
                }
                deviceStatus.getClass();
                this.status_ = deviceStatus;
                z();
                return this;
            }

            public Builder setSupportedSpeechInitiations(int i, Common.SpeechInitiationType speechInitiationType) {
                speechInitiationType.getClass();
                E();
                this.supportedSpeechInitiations_.set(i, Integer.valueOf(speechInitiationType.getNumber()));
                z();
                return this;
            }

            public Builder setSupportedSpeechInitiationsValue(int i, int i2) {
                E();
                this.supportedSpeechInitiations_.set(i, Integer.valueOf(i2));
                z();
                return this;
            }

            public Builder setSupportedTransports(int i, Common.Transport transport) {
                transport.getClass();
                F();
                this.supportedTransports_.set(i, Integer.valueOf(transport.getNumber()));
                z();
                return this;
            }

            public Builder setSupportedTransportsValue(int i, int i2) {
                F();
                this.supportedTransports_.set(i, Integer.valueOf(i2));
                z();
                return this;
            }

            public Builder setSupportedWakewords(int i, String str) {
                str.getClass();
                G();
                this.supportedWakewords_.set(i, str);
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            /* JADX INFO: renamed from: getSupportedWakewordsList, reason: merged with bridge method [inline-methods] */
            public d2 mo3345getSupportedWakewordsList() {
                return this.supportedWakewords_.getUnmodifiableView();
            }

            private Builder() {
                this.serialNumber_ = StringUtils.EMPTY;
                this.name_ = StringUtils.EMPTY;
                List<Integer> list = Collections.EMPTY_LIST;
                this.supportedTransports_ = list;
                this.deviceType_ = StringUtils.EMPTY;
                this.associatedDevices_ = k0.emptyIntList();
                this.supportedSpeechInitiations_ = list;
                this.supportedWakewords_ = t0.d;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3351addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceInformation m3353build() throws v2 {
                DeviceInformation deviceInformationM3355buildPartial = m3355buildPartial();
                if (deviceInformationM3355buildPartial.isInitialized()) {
                    return deviceInformationM3355buildPartial;
                }
                throw com.google.protobuf.a.a.k(deviceInformationM3355buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceInformation m3355buildPartial() {
                DeviceInformation deviceInformation = new DeviceInformation(this);
                deviceInformation.serialNumber_ = this.serialNumber_;
                deviceInformation.name_ = this.name_;
                if ((this.bitField0_ & 1) != 0) {
                    this.supportedTransports_ = Collections.unmodifiableList(this.supportedTransports_);
                    this.bitField0_ &= -2;
                }
                deviceInformation.supportedTransports_ = this.supportedTransports_;
                deviceInformation.deviceType_ = this.deviceType_;
                deviceInformation.deviceId_ = this.deviceId_;
                l2<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> l2Var = this.batteryBuilder_;
                if (l2Var == null) {
                    deviceInformation.battery_ = this.battery_;
                } else {
                    deviceInformation.battery_ = l2Var.b();
                }
                l2<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> l2Var2 = this.statusBuilder_;
                if (l2Var2 == null) {
                    deviceInformation.status_ = this.status_;
                } else {
                    deviceInformation.status_ = l2Var2.b();
                }
                deviceInformation.productColor_ = this.productColor_;
                if ((this.bitField0_ & 2) != 0) {
                    this.associatedDevices_.n();
                    this.bitField0_ &= -3;
                }
                deviceInformation.associatedDevices_ = this.associatedDevices_;
                if ((this.bitField0_ & 4) != 0) {
                    this.supportedSpeechInitiations_ = Collections.unmodifiableList(this.supportedSpeechInitiations_);
                    this.bitField0_ &= -5;
                }
                deviceInformation.supportedSpeechInitiations_ = this.supportedSpeechInitiations_;
                if ((this.bitField0_ & 8) != 0) {
                    this.supportedWakewords_ = this.supportedWakewords_.getUnmodifiableView();
                    this.bitField0_ &= -9;
                }
                deviceInformation.supportedWakewords_ = this.supportedWakewords_;
                y();
                return deviceInformation;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3361clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceInformation mo3344getDefaultInstanceForType() {
                return DeviceInformation.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3381setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3383setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3385setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3364clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3379mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3359clear() {
                super.clear();
                this.serialNumber_ = StringUtils.EMPTY;
                this.name_ = StringUtils.EMPTY;
                List<Integer> list = Collections.EMPTY_LIST;
                this.supportedTransports_ = list;
                this.bitField0_ &= -2;
                this.deviceType_ = StringUtils.EMPTY;
                this.deviceId_ = 0;
                if (this.batteryBuilder_ == null) {
                    this.battery_ = null;
                } else {
                    this.battery_ = null;
                    this.batteryBuilder_ = null;
                }
                if (this.statusBuilder_ == null) {
                    this.status_ = null;
                } else {
                    this.status_ = null;
                    this.statusBuilder_ = null;
                }
                this.productColor_ = 0;
                this.associatedDevices_ = k0.emptyIntList();
                int i = this.bitField0_;
                this.supportedSpeechInitiations_ = list;
                this.bitField0_ = i & (-7);
                this.supportedWakewords_ = t0.d;
                this.bitField0_ = i & (-15);
                return this;
            }

            public Builder setBattery(DeviceBattery.Builder builder) {
                l2<DeviceBattery, DeviceBattery.Builder, DeviceBatteryOrBuilder> l2Var = this.batteryBuilder_;
                if (l2Var == null) {
                    this.battery_ = builder.m3226build();
                    z();
                    return this;
                }
                l2Var.j(builder.m3226build());
                return this;
            }

            public Builder setStatus(DeviceStatus.Builder builder) {
                l2<DeviceStatus, DeviceStatus.Builder, DeviceStatusOrBuilder> l2Var = this.statusBuilder_;
                if (l2Var == null) {
                    this.status_ = builder.m3395build();
                    z();
                    return this;
                }
                l2Var.j(builder.m3395build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3370clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3374mergeFrom(h1 h1Var) {
                if (h1Var instanceof DeviceInformation) {
                    return mergeFrom((DeviceInformation) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(DeviceInformation deviceInformation) {
                if (deviceInformation == DeviceInformation.getDefaultInstance()) {
                    return this;
                }
                if (!deviceInformation.getSerialNumber().isEmpty()) {
                    this.serialNumber_ = deviceInformation.serialNumber_;
                    z();
                }
                if (!deviceInformation.getName().isEmpty()) {
                    this.name_ = deviceInformation.name_;
                    z();
                }
                if (!deviceInformation.supportedTransports_.isEmpty()) {
                    if (this.supportedTransports_.isEmpty()) {
                        this.supportedTransports_ = deviceInformation.supportedTransports_;
                        this.bitField0_ &= -2;
                    } else {
                        F();
                        this.supportedTransports_.addAll(deviceInformation.supportedTransports_);
                    }
                    z();
                }
                if (!deviceInformation.getDeviceType().isEmpty()) {
                    this.deviceType_ = deviceInformation.deviceType_;
                    z();
                }
                if (deviceInformation.getDeviceId() != 0) {
                    setDeviceId(deviceInformation.getDeviceId());
                }
                if (deviceInformation.hasBattery()) {
                    mergeBattery(deviceInformation.getBattery());
                }
                if (deviceInformation.hasStatus()) {
                    mergeStatus(deviceInformation.getStatus());
                }
                if (deviceInformation.getProductColor() != 0) {
                    setProductColor(deviceInformation.getProductColor());
                }
                if (!deviceInformation.associatedDevices_.isEmpty()) {
                    if (this.associatedDevices_.isEmpty()) {
                        this.associatedDevices_ = deviceInformation.associatedDevices_;
                        this.bitField0_ &= -3;
                    } else {
                        C();
                        this.associatedDevices_.addAll(deviceInformation.associatedDevices_);
                    }
                    z();
                }
                if (!deviceInformation.supportedSpeechInitiations_.isEmpty()) {
                    if (this.supportedSpeechInitiations_.isEmpty()) {
                        this.supportedSpeechInitiations_ = deviceInformation.supportedSpeechInitiations_;
                        this.bitField0_ &= -5;
                    } else {
                        E();
                        this.supportedSpeechInitiations_.addAll(deviceInformation.supportedSpeechInitiations_);
                    }
                    z();
                }
                if (!deviceInformation.supportedWakewords_.isEmpty()) {
                    if (this.supportedWakewords_.isEmpty()) {
                        this.supportedWakewords_ = deviceInformation.supportedWakewords_;
                        this.bitField0_ &= -9;
                    } else {
                        G();
                        this.supportedWakewords_.addAll(deviceInformation.supportedWakewords_);
                    }
                    z();
                }
                m3379mergeUnknownFields(deviceInformation.getUnknownFields());
                z();
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.serialNumber_ = StringUtils.EMPTY;
                this.name_ = StringUtils.EMPTY;
                List<Integer> list = Collections.EMPTY_LIST;
                this.supportedTransports_ = list;
                this.deviceType_ = StringUtils.EMPTY;
                this.associatedDevices_ = k0.emptyIntList();
                this.supportedSpeechInitiations_ = list;
                this.supportedWakewords_ = t0.d;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3376mergeFrom(k kVar, z zVar) throws IOException {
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
                                    this.serialNumber_ = kVar.K();
                                    continue;
                                case 18:
                                    this.name_ = kVar.K();
                                    continue;
                                case 24:
                                    int iU = kVar.u();
                                    F();
                                    this.supportedTransports_.add(Integer.valueOf(iU));
                                    continue;
                                case 26:
                                    int iQ = kVar.q(kVar.D());
                                    while (kVar.e() > 0) {
                                        int iU2 = kVar.u();
                                        F();
                                        this.supportedTransports_.add(Integer.valueOf(iU2));
                                    }
                                    kVar.p(iQ);
                                    continue;
                                case 34:
                                    this.deviceType_ = kVar.K();
                                    continue;
                                case 40:
                                    this.deviceId_ = kVar.M();
                                    continue;
                                case 50:
                                    kVar.C(I().e(), zVar);
                                    continue;
                                case 58:
                                    kVar.C(J().e(), zVar);
                                    continue;
                                case 64:
                                    this.productColor_ = kVar.M();
                                    continue;
                                case 72:
                                    int iM = kVar.M();
                                    C();
                                    this.associatedDevices_.addInt(iM);
                                    continue;
                                case 74:
                                    int iQ2 = kVar.q(kVar.D());
                                    C();
                                    while (kVar.e() > 0) {
                                        this.associatedDevices_.addInt(kVar.M());
                                    }
                                    kVar.p(iQ2);
                                    continue;
                                case 80:
                                    int iU3 = kVar.u();
                                    E();
                                    this.supportedSpeechInitiations_.add(Integer.valueOf(iU3));
                                    continue;
                                case 82:
                                    int iQ3 = kVar.q(kVar.D());
                                    while (kVar.e() > 0) {
                                        int iU4 = kVar.u();
                                        E();
                                        this.supportedSpeechInitiations_.add(Integer.valueOf(iU4));
                                    }
                                    kVar.p(iQ3);
                                    continue;
                                case 90:
                                    String strK = kVar.K();
                                    G();
                                    this.supportedWakewords_.add(strK);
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

        class a implements m0.h.a<Integer, Common.Transport> {
            a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Common.Transport convert(Integer num) {
                Common.Transport transportValueOf = Common.Transport.valueOf(num.intValue());
                return transportValueOf == null ? Common.Transport.UNRECOGNIZED : transportValueOf;
            }
        }

        class b implements m0.h.a<Integer, Common.SpeechInitiationType> {
            b() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Common.SpeechInitiationType convert(Integer num) {
                Common.SpeechInitiationType speechInitiationTypeValueOf = Common.SpeechInitiationType.valueOf(num.intValue());
                return speechInitiationTypeValueOf == null ? Common.SpeechInitiationType.UNRECOGNIZED : speechInitiationTypeValueOf;
            }
        }

        class c extends com.google.protobuf.c<DeviceInformation> {
            c() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public DeviceInformation j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = DeviceInformation.newBuilder();
                try {
                    builderNewBuilder.m3376mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3355buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3355buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3355buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3355buildPartial());
                }
            }
        }

        public static DeviceInformation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3349toBuilder();
        }

        public static DeviceInformation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static DeviceInformation parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (DeviceInformation) PARSER.i(byteBuffer);
        }

        public static y1<DeviceInformation> parser() {
            return PARSER;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof DeviceInformation)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            DeviceInformation deviceInformation = (DeviceInformation) obj;
            if (!getSerialNumber().equals(deviceInformation.getSerialNumber()) || !getName().equals(deviceInformation.getName()) || !this.supportedTransports_.equals(deviceInformation.supportedTransports_) || !getDeviceType().equals(deviceInformation.getDeviceType()) || getDeviceId() != deviceInformation.getDeviceId() || hasBattery() != deviceInformation.hasBattery()) {
                return false;
            }
            if ((!hasBattery() || getBattery().equals(deviceInformation.getBattery())) && hasStatus() == deviceInformation.hasStatus()) {
                return (!hasStatus() || getStatus().equals(deviceInformation.getStatus())) && getProductColor() == deviceInformation.getProductColor() && getAssociatedDevicesList().equals(deviceInformation.getAssociatedDevicesList()) && this.supportedSpeechInitiations_.equals(deviceInformation.supportedSpeechInitiations_) && mo3345getSupportedWakewordsList().equals(deviceInformation.mo3345getSupportedWakewordsList()) && getUnknownFields().equals(deviceInformation.getUnknownFields());
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getAssociatedDevices(int i) {
            return this.associatedDevices_.getInt(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getAssociatedDevicesCount() {
            return this.associatedDevices_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public List<Integer> getAssociatedDevicesList() {
            return this.associatedDevices_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public DeviceBattery getBattery() {
            DeviceBattery deviceBattery = this.battery_;
            return deviceBattery == null ? DeviceBattery.getDefaultInstance() : deviceBattery;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public DeviceBatteryOrBuilder getBatteryOrBuilder() {
            return getBattery();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getDeviceId() {
            return this.deviceId_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public String getDeviceType() {
            Object obj = this.deviceType_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.deviceType_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public com.google.protobuf.j getDeviceTypeBytes() {
            Object obj = this.deviceType_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.deviceType_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.name_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public com.google.protobuf.j getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.name_ = jVarQ;
            return jVarQ;
        }

        public y1<DeviceInformation> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getProductColor() {
            return this.productColor_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public String getSerialNumber() {
            Object obj = this.serialNumber_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.serialNumber_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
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
            int iL = !k0.v(this.serialNumber_) ? k0.l(1, this.serialNumber_) : 0;
            if (!k0.v(this.name_)) {
                iL += k0.l(2, this.name_);
            }
            int iM = 0;
            for (int i2 = 0; i2 < this.supportedTransports_.size(); i2++) {
                iM += m.m(this.supportedTransports_.get(i2).intValue());
            }
            int iX = iL + iM;
            if (!getSupportedTransportsList().isEmpty()) {
                iX = iX + 1 + m.Y(iM);
            }
            this.supportedTransportsMemoizedSerializedSize = iM;
            if (!k0.v(this.deviceType_)) {
                iX += k0.l(4, this.deviceType_);
            }
            int i3 = this.deviceId_;
            if (i3 != 0) {
                iX += m.X(5, i3);
            }
            if (this.battery_ != null) {
                iX += m.G(6, getBattery());
            }
            if (this.status_ != null) {
                iX += m.G(7, getStatus());
            }
            int i4 = this.productColor_;
            if (i4 != 0) {
                iX += m.X(8, i4);
            }
            int iY = 0;
            for (int i5 = 0; i5 < this.associatedDevices_.size(); i5++) {
                iY += m.Y(this.associatedDevices_.getInt(i5));
            }
            int iY2 = iX + iY;
            if (!getAssociatedDevicesList().isEmpty()) {
                iY2 = iY2 + 1 + m.y(iY);
            }
            this.associatedDevicesMemoizedSerializedSize = iY;
            int iM2 = 0;
            for (int i6 = 0; i6 < this.supportedSpeechInitiations_.size(); i6++) {
                iM2 += m.m(this.supportedSpeechInitiations_.get(i6).intValue());
            }
            int iY3 = iY2 + iM2;
            if (!getSupportedSpeechInitiationsList().isEmpty()) {
                iY3 = iY3 + 1 + m.Y(iM2);
            }
            this.supportedSpeechInitiationsMemoizedSerializedSize = iM2;
            int iM3 = 0;
            for (int i7 = 0; i7 < this.supportedWakewords_.size(); i7++) {
                iM3 += k0.m(this.supportedWakewords_.getRaw(i7));
            }
            int size = iY3 + iM3 + mo3345getSupportedWakewordsList().size() + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = size;
            return size;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public DeviceStatus getStatus() {
            DeviceStatus deviceStatus = this.status_;
            return deviceStatus == null ? DeviceStatus.getDefaultInstance() : deviceStatus;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public DeviceStatusOrBuilder getStatusOrBuilder() {
            return getStatus();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public Common.SpeechInitiationType getSupportedSpeechInitiations(int i) {
            return (Common.SpeechInitiationType) supportedSpeechInitiations_converter_.convert(this.supportedSpeechInitiations_.get(i));
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getSupportedSpeechInitiationsCount() {
            return this.supportedSpeechInitiations_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public List<Common.SpeechInitiationType> getSupportedSpeechInitiationsList() {
            return new m0.h(this.supportedSpeechInitiations_, supportedSpeechInitiations_converter_);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getSupportedSpeechInitiationsValue(int i) {
            return this.supportedSpeechInitiations_.get(i).intValue();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public List<Integer> getSupportedSpeechInitiationsValueList() {
            return this.supportedSpeechInitiations_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public Common.Transport getSupportedTransports(int i) {
            return (Common.Transport) supportedTransports_converter_.convert(this.supportedTransports_.get(i));
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getSupportedTransportsCount() {
            return this.supportedTransports_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public List<Common.Transport> getSupportedTransportsList() {
            return new m0.h(this.supportedTransports_, supportedTransports_converter_);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getSupportedTransportsValue(int i) {
            return this.supportedTransports_.get(i).intValue();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public List<Integer> getSupportedTransportsValueList() {
            return this.supportedTransports_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public String getSupportedWakewords(int i) {
            return (String) this.supportedWakewords_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public com.google.protobuf.j getSupportedWakewordsBytes(int i) {
            return this.supportedWakewords_.getByteString(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public int getSupportedWakewordsCount() {
            return this.supportedWakewords_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public boolean hasBattery() {
            return this.battery_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        public boolean hasStatus() {
            return this.status_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getSerialNumber().hashCode()) * 37) + 2) * 53) + getName().hashCode();
            if (getSupportedTransportsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + this.supportedTransports_.hashCode();
            }
            int iHashCode2 = (((((((iHashCode * 37) + 4) * 53) + getDeviceType().hashCode()) * 37) + 5) * 53) + getDeviceId();
            if (hasBattery()) {
                iHashCode2 = (((iHashCode2 * 37) + 6) * 53) + getBattery().hashCode();
            }
            if (hasStatus()) {
                iHashCode2 = (((iHashCode2 * 37) + 7) * 53) + getStatus().hashCode();
            }
            int productColor = (((iHashCode2 * 37) + 8) * 53) + getProductColor();
            if (getAssociatedDevicesCount() > 0) {
                productColor = (((productColor * 37) + 9) * 53) + getAssociatedDevicesList().hashCode();
            }
            if (getSupportedSpeechInitiationsCount() > 0) {
                productColor = (((productColor * 37) + 10) * 53) + this.supportedSpeechInitiations_.hashCode();
            }
            if (getSupportedWakewordsCount() > 0) {
                productColor = (((productColor * 37) + 11) * 53) + mo3345getSupportedWakewordsList().hashCode();
            }
            int iHashCode3 = (productColor * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode3;
            return iHashCode3;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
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
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_fieldAccessorTable.d(DeviceInformation.class, Builder.class);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public void writeTo(m mVar) throws IOException {
            getSerializedSize();
            if (!k0.v(this.serialNumber_)) {
                k0.J(mVar, 1, this.serialNumber_);
            }
            if (!k0.v(this.name_)) {
                k0.J(mVar, 2, this.name_);
            }
            if (getSupportedTransportsList().size() > 0) {
                mVar.a1(26);
                mVar.a1(this.supportedTransportsMemoizedSerializedSize);
            }
            for (int i = 0; i < this.supportedTransports_.size(); i++) {
                mVar.u0(this.supportedTransports_.get(i).intValue());
            }
            if (!k0.v(this.deviceType_)) {
                k0.J(mVar, 4, this.deviceType_);
            }
            int i2 = this.deviceId_;
            if (i2 != 0) {
                mVar.Z0(5, i2);
            }
            if (this.battery_ != null) {
                mVar.J0(6, getBattery());
            }
            if (this.status_ != null) {
                mVar.J0(7, getStatus());
            }
            int i3 = this.productColor_;
            if (i3 != 0) {
                mVar.Z0(8, i3);
            }
            if (getAssociatedDevicesList().size() > 0) {
                mVar.a1(74);
                mVar.a1(this.associatedDevicesMemoizedSerializedSize);
            }
            for (int i4 = 0; i4 < this.associatedDevices_.size(); i4++) {
                mVar.a1(this.associatedDevices_.getInt(i4));
            }
            if (getSupportedSpeechInitiationsList().size() > 0) {
                mVar.a1(82);
                mVar.a1(this.supportedSpeechInitiationsMemoizedSerializedSize);
            }
            for (int i5 = 0; i5 < this.supportedSpeechInitiations_.size(); i5++) {
                mVar.u0(this.supportedSpeechInitiations_.get(i5).intValue());
            }
            for (int i6 = 0; i6 < this.supportedWakewords_.size(); i6++) {
                k0.J(mVar, 11, this.supportedWakewords_.getRaw(i6));
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new DeviceInformation();
        }

        private DeviceInformation(k0.b<?> bVar) {
            super(bVar);
            this.associatedDevicesMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(DeviceInformation deviceInformation) {
            return DEFAULT_INSTANCE.m3349toBuilder().mergeFrom(deviceInformation);
        }

        public static DeviceInformation parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (DeviceInformation) PARSER.l(byteBuffer, zVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        /* JADX INFO: renamed from: getSupportedWakewordsList, reason: merged with bridge method [inline-methods] */
        public d2 mo3345getSupportedWakewordsList() {
            return this.supportedWakewords_;
        }

        public static DeviceInformation parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static DeviceInformation parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (DeviceInformation) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceInformationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DeviceInformation mo3344getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3347newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3349toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        public static DeviceInformation parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (DeviceInformation) PARSER.b(jVar, zVar);
        }

        private DeviceInformation() {
            this.associatedDevicesMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = (byte) -1;
            this.serialNumber_ = StringUtils.EMPTY;
            this.name_ = StringUtils.EMPTY;
            List<Integer> list = Collections.EMPTY_LIST;
            this.supportedTransports_ = list;
            this.deviceType_ = StringUtils.EMPTY;
            this.associatedDevices_ = k0.emptyIntList();
            this.supportedSpeechInitiations_ = list;
            this.supportedWakewords_ = t0.d;
        }

        public static DeviceInformation parseFrom(byte[] bArr) throws n0 {
            return (DeviceInformation) PARSER.a(bArr);
        }

        public static DeviceInformation parseFrom(byte[] bArr, z zVar) throws n0 {
            return (DeviceInformation) PARSER.m(bArr, zVar);
        }

        public static DeviceInformation parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static DeviceInformation parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static DeviceInformation parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static DeviceInformation parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface DeviceInformationOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        int getAssociatedDevices(int i);

        int getAssociatedDevicesCount();

        List<Integer> getAssociatedDevicesList();

        DeviceBattery getBattery();

        DeviceBatteryOrBuilder getBatteryOrBuilder();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3344getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3344getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        int getDeviceId();

        String getDeviceType();

        com.google.protobuf.j getDeviceTypeBytes();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        String getName();

        com.google.protobuf.j getNameBytes();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        int getProductColor();

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        String getSerialNumber();

        com.google.protobuf.j getSerialNumberBytes();

        DeviceStatus getStatus();

        DeviceStatusOrBuilder getStatusOrBuilder();

        Common.SpeechInitiationType getSupportedSpeechInitiations(int i);

        int getSupportedSpeechInitiationsCount();

        List<Common.SpeechInitiationType> getSupportedSpeechInitiationsList();

        int getSupportedSpeechInitiationsValue(int i);

        List<Integer> getSupportedSpeechInitiationsValueList();

        Common.Transport getSupportedTransports(int i);

        int getSupportedTransportsCount();

        List<Common.Transport> getSupportedTransportsList();

        int getSupportedTransportsValue(int i);

        List<Integer> getSupportedTransportsValueList();

        String getSupportedWakewords(int i);

        com.google.protobuf.j getSupportedWakewordsBytes(int i);

        int getSupportedWakewordsCount();

        /* JADX INFO: renamed from: getSupportedWakewordsList */
        List<String> mo3345getSupportedWakewordsList();

        /* synthetic */ x2 getUnknownFields();

        boolean hasBattery();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        boolean hasStatus();

        /* synthetic */ boolean isInitialized();
    }

    public enum DevicePresence implements m0.c {
        DEVICE_PRESENCE_UNKNOWN(0),
        DEVICE_PRESENCE_ACTIVE(1),
        DEVICE_PRESENCE_INACTIVE(2),
        DEVICE_PRESENCE_ACCESSIBLE(3),
        UNRECOGNIZED(-1);

        public static final int DEVICE_PRESENCE_ACCESSIBLE_VALUE = 3;
        public static final int DEVICE_PRESENCE_ACTIVE_VALUE = 1;
        public static final int DEVICE_PRESENCE_INACTIVE_VALUE = 2;
        public static final int DEVICE_PRESENCE_UNKNOWN_VALUE = 0;
        private final int value;
        private static final m0.d<DevicePresence> internalValueMap = new a();
        private static final DevicePresence[] VALUES = values();

        class a implements m0.d<DevicePresence> {
            a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public DevicePresence findValueByNumber(int i) {
                return DevicePresence.forNumber(i);
            }
        }

        DevicePresence(int i) {
            this.value = i;
        }

        public static DevicePresence forNumber(int i) {
            if (i == 0) {
                return DEVICE_PRESENCE_UNKNOWN;
            }
            if (i == 1) {
                return DEVICE_PRESENCE_ACTIVE;
            }
            if (i == 2) {
                return DEVICE_PRESENCE_INACTIVE;
            }
            if (i != 3) {
                return null;
            }
            return DEVICE_PRESENCE_ACCESSIBLE;
        }

        public static final q.e getDescriptor() {
            return (q.e) Device.getDescriptor().i().get(1);
        }

        public static m0.d<DevicePresence> internalGetValueMap() {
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
        public static DevicePresence valueOf(int i) {
            return forNumber(i);
        }

        public static DevicePresence valueOf(q.f fVar) {
            if (fVar.g() == getDescriptor()) {
                if (fVar.f() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[fVar.f()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public static final class DeviceStatus extends k0 implements DeviceStatusOrBuilder {
        public static final int LINK_FIELD_NUMBER = 1;
        public static final int NFMI_FIELD_NUMBER = 2;
        public static final int PRESENCE_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private int link_;
        private byte memoizedIsInitialized;
        private int nfmi_;
        private int presence_;
        private static final DeviceStatus DEFAULT_INSTANCE = new DeviceStatus();
        private static final y1<DeviceStatus> PARSER = new a();

        class a extends com.google.protobuf.c<DeviceStatus> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public DeviceStatus j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = DeviceStatus.newBuilder();
                try {
                    builderNewBuilder.m3418mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3397buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3397buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3397buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3397buildPartial());
                }
            }
        }

        public static DeviceStatus getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3391toBuilder();
        }

        public static DeviceStatus parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static DeviceStatus parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (DeviceStatus) PARSER.i(byteBuffer);
        }

        public static y1<DeviceStatus> parser() {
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
            if (!(obj instanceof DeviceStatus)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            DeviceStatus deviceStatus = (DeviceStatus) obj;
            return this.link_ == deviceStatus.link_ && this.nfmi_ == deviceStatus.nfmi_ && this.presence_ == deviceStatus.presence_ && getUnknownFields().equals(deviceStatus.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        public ConnectionStatus getLink() {
            ConnectionStatus connectionStatusValueOf = ConnectionStatus.valueOf(this.link_);
            return connectionStatusValueOf == null ? ConnectionStatus.UNRECOGNIZED : connectionStatusValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        public int getLinkValue() {
            return this.link_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        public ConnectionStatus getNfmi() {
            ConnectionStatus connectionStatusValueOf = ConnectionStatus.valueOf(this.nfmi_);
            return connectionStatusValueOf == null ? ConnectionStatus.UNRECOGNIZED : connectionStatusValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        public int getNfmiValue() {
            return this.nfmi_;
        }

        public y1<DeviceStatus> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        public DevicePresence getPresence() {
            DevicePresence devicePresenceValueOf = DevicePresence.valueOf(this.presence_);
            return devicePresenceValueOf == null ? DevicePresence.UNRECOGNIZED : devicePresenceValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        public int getPresenceValue() {
            return this.presence_;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.link_;
            ConnectionStatus connectionStatus = ConnectionStatus.CONNECTION_STATUS_UNKNOWN;
            int iL = i2 != connectionStatus.getNumber() ? m.l(1, this.link_) : 0;
            if (this.nfmi_ != connectionStatus.getNumber()) {
                iL += m.l(2, this.nfmi_);
            }
            if (this.presence_ != DevicePresence.DEVICE_PRESENCE_UNKNOWN.getNumber()) {
                iL += m.l(3, this.presence_);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.link_) * 37) + 2) * 53) + this.nfmi_) * 37) + 3) * 53) + this.presence_) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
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
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_fieldAccessorTable.d(DeviceStatus.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.link_;
            ConnectionStatus connectionStatus = ConnectionStatus.CONNECTION_STATUS_UNKNOWN;
            if (i != connectionStatus.getNumber()) {
                mVar.t0(1, this.link_);
            }
            if (this.nfmi_ != connectionStatus.getNumber()) {
                mVar.t0(2, this.nfmi_);
            }
            if (this.presence_ != DevicePresence.DEVICE_PRESENCE_UNKNOWN.getNumber()) {
                mVar.t0(3, this.presence_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new DeviceStatus();
        }

        public static final class Builder extends k0.b<Builder> implements DeviceStatusOrBuilder {
            private int link_;
            private int nfmi_;
            private int presence_;

            public static final q.b getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_descriptor;
            }

            public Builder clearLink() {
                this.link_ = 0;
                z();
                return this;
            }

            public Builder clearNfmi() {
                this.nfmi_ = 0;
                z();
                return this;
            }

            public Builder clearPresence() {
                this.presence_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public q.b getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public ConnectionStatus getLink() {
                ConnectionStatus connectionStatusValueOf = ConnectionStatus.valueOf(this.link_);
                return connectionStatusValueOf == null ? ConnectionStatus.UNRECOGNIZED : connectionStatusValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public int getLinkValue() {
                return this.link_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public ConnectionStatus getNfmi() {
                ConnectionStatus connectionStatusValueOf = ConnectionStatus.valueOf(this.nfmi_);
                return connectionStatusValueOf == null ? ConnectionStatus.UNRECOGNIZED : connectionStatusValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public int getNfmiValue() {
                return this.nfmi_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public DevicePresence getPresence() {
                DevicePresence devicePresenceValueOf = DevicePresence.valueOf(this.presence_);
                return devicePresenceValueOf == null ? DevicePresence.UNRECOGNIZED : devicePresenceValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public int getPresenceValue() {
                return this.presence_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_fieldAccessorTable.d(DeviceStatus.class, Builder.class);
            }

            public Builder setLink(ConnectionStatus connectionStatus) {
                connectionStatus.getClass();
                this.link_ = connectionStatus.getNumber();
                z();
                return this;
            }

            public Builder setLinkValue(int i) {
                this.link_ = i;
                z();
                return this;
            }

            public Builder setNfmi(ConnectionStatus connectionStatus) {
                connectionStatus.getClass();
                this.nfmi_ = connectionStatus.getNumber();
                z();
                return this;
            }

            public Builder setNfmiValue(int i) {
                this.nfmi_ = i;
                z();
                return this;
            }

            public Builder setPresence(DevicePresence devicePresence) {
                devicePresence.getClass();
                this.presence_ = devicePresence.getNumber();
                z();
                return this;
            }

            public Builder setPresenceValue(int i) {
                this.presence_ = i;
                z();
                return this;
            }

            private Builder() {
                this.link_ = 0;
                this.nfmi_ = 0;
                this.presence_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3393addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceStatus m3395build() throws v2 {
                DeviceStatus deviceStatusM3397buildPartial = m3397buildPartial();
                if (deviceStatusM3397buildPartial.isInitialized()) {
                    return deviceStatusM3397buildPartial;
                }
                throw com.google.protobuf.a.a.k(deviceStatusM3397buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceStatus m3397buildPartial() {
                DeviceStatus deviceStatus = new DeviceStatus(this);
                deviceStatus.link_ = this.link_;
                deviceStatus.nfmi_ = this.nfmi_;
                deviceStatus.presence_ = this.presence_;
                y();
                return deviceStatus;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3403clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeviceStatus mo3387getDefaultInstanceForType() {
                return DeviceStatus.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3423setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3425setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3427setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3406clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3421mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3401clear() {
                super.clear();
                this.link_ = 0;
                this.nfmi_ = 0;
                this.presence_ = 0;
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.link_ = 0;
                this.nfmi_ = 0;
                this.presence_ = 0;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3412clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3416mergeFrom(h1 h1Var) {
                if (h1Var instanceof DeviceStatus) {
                    return mergeFrom((DeviceStatus) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(DeviceStatus deviceStatus) {
                if (deviceStatus == DeviceStatus.getDefaultInstance()) {
                    return this;
                }
                if (deviceStatus.link_ != 0) {
                    setLinkValue(deviceStatus.getLinkValue());
                }
                if (deviceStatus.nfmi_ != 0) {
                    setNfmiValue(deviceStatus.getNfmiValue());
                }
                if (deviceStatus.presence_ != 0) {
                    setPresenceValue(deviceStatus.getPresenceValue());
                }
                m3421mergeUnknownFields(deviceStatus.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3418mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.link_ = kVar.u();
                                } else if (iL == 16) {
                                    this.nfmi_ = kVar.u();
                                } else if (iL != 24) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.presence_ = kVar.u();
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

        private DeviceStatus(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(DeviceStatus deviceStatus) {
            return DEFAULT_INSTANCE.m3391toBuilder().mergeFrom(deviceStatus);
        }

        public static DeviceStatus parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (DeviceStatus) PARSER.l(byteBuffer, zVar);
        }

        public static DeviceStatus parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static DeviceStatus parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (DeviceStatus) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.DeviceStatusOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DeviceStatus mo3387getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3389newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3391toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private DeviceStatus() {
            this.memoizedIsInitialized = (byte) -1;
            this.link_ = 0;
            this.nfmi_ = 0;
            this.presence_ = 0;
        }

        public static DeviceStatus parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (DeviceStatus) PARSER.b(jVar, zVar);
        }

        public static DeviceStatus parseFrom(byte[] bArr) throws n0 {
            return (DeviceStatus) PARSER.a(bArr);
        }

        public static DeviceStatus parseFrom(byte[] bArr, z zVar) throws n0 {
            return (DeviceStatus) PARSER.m(bArr, zVar);
        }

        public static DeviceStatus parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static DeviceStatus parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static DeviceStatus parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static DeviceStatus parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface DeviceStatusOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3387getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3387getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        ConnectionStatus getLink();

        int getLinkValue();

        ConnectionStatus getNfmi();

        int getNfmiValue();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        DevicePresence getPresence();

        int getPresenceValue();

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class FeatureProperties extends k0 implements FeaturePropertiesOrBuilder {
        public static final int ENVELOPE_VERSION_FIELD_NUMBER = 2;
        public static final int FEATURE_ID_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int envelopeVersion_;
        private int featureId_;
        private byte memoizedIsInitialized;
        private static final FeatureProperties DEFAULT_INSTANCE = new FeatureProperties();
        private static final y1<FeatureProperties> PARSER = new a();

        class a extends com.google.protobuf.c<FeatureProperties> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public FeatureProperties j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = FeatureProperties.newBuilder();
                try {
                    builderNewBuilder.m3460mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3439buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3439buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3439buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3439buildPartial());
                }
            }
        }

        public static FeatureProperties getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3433toBuilder();
        }

        public static FeatureProperties parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static FeatureProperties parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (FeatureProperties) PARSER.i(byteBuffer);
        }

        public static y1<FeatureProperties> parser() {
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
            if (!(obj instanceof FeatureProperties)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            FeatureProperties featureProperties = (FeatureProperties) obj;
            return getFeatureId() == featureProperties.getFeatureId() && getEnvelopeVersion() == featureProperties.getEnvelopeVersion() && getUnknownFields().equals(featureProperties.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
        public int getEnvelopeVersion() {
            return this.envelopeVersion_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
        public int getFeatureId() {
            return this.featureId_;
        }

        public y1<FeatureProperties> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.featureId_;
            int iX = i2 != 0 ? m.X(1, i2) : 0;
            int i3 = this.envelopeVersion_;
            if (i3 != 0) {
                iX += m.X(2, i3);
            }
            int serializedSize = iX + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getFeatureId()) * 37) + 2) * 53) + getEnvelopeVersion()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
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
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_fieldAccessorTable.d(FeatureProperties.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.featureId_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            int i2 = this.envelopeVersion_;
            if (i2 != 0) {
                mVar.Z0(2, i2);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new FeatureProperties();
        }

        public static final class Builder extends k0.b<Builder> implements FeaturePropertiesOrBuilder {
            private int envelopeVersion_;
            private int featureId_;

            public static final q.b getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_descriptor;
            }

            public Builder clearEnvelopeVersion() {
                this.envelopeVersion_ = 0;
                z();
                return this;
            }

            public Builder clearFeatureId() {
                this.featureId_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
            public q.b getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
            public int getEnvelopeVersion() {
                return this.envelopeVersion_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
            public int getFeatureId() {
                return this.featureId_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_fieldAccessorTable.d(FeatureProperties.class, Builder.class);
            }

            public Builder setEnvelopeVersion(int i) {
                this.envelopeVersion_ = i;
                z();
                return this;
            }

            public Builder setFeatureId(int i) {
                this.featureId_ = i;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3435addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FeatureProperties m3437build() throws v2 {
                FeatureProperties featurePropertiesM3439buildPartial = m3439buildPartial();
                if (featurePropertiesM3439buildPartial.isInitialized()) {
                    return featurePropertiesM3439buildPartial;
                }
                throw com.google.protobuf.a.a.k(featurePropertiesM3439buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FeatureProperties m3439buildPartial() {
                FeatureProperties featureProperties = new FeatureProperties(this);
                featureProperties.featureId_ = this.featureId_;
                featureProperties.envelopeVersion_ = this.envelopeVersion_;
                y();
                return featureProperties;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3445clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FeatureProperties mo3429getDefaultInstanceForType() {
                return FeatureProperties.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3465setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3467setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3469setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3448clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3463mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3443clear() {
                super.clear();
                this.featureId_ = 0;
                this.envelopeVersion_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3454clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3458mergeFrom(h1 h1Var) {
                if (h1Var instanceof FeatureProperties) {
                    return mergeFrom((FeatureProperties) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(FeatureProperties featureProperties) {
                if (featureProperties == FeatureProperties.getDefaultInstance()) {
                    return this;
                }
                if (featureProperties.getFeatureId() != 0) {
                    setFeatureId(featureProperties.getFeatureId());
                }
                if (featureProperties.getEnvelopeVersion() != 0) {
                    setEnvelopeVersion(featureProperties.getEnvelopeVersion());
                }
                m3463mergeUnknownFields(featureProperties.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3460mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.featureId_ = kVar.M();
                                } else if (iL != 16) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.envelopeVersion_ = kVar.M();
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

        private FeatureProperties(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(FeatureProperties featureProperties) {
            return DEFAULT_INSTANCE.m3433toBuilder().mergeFrom(featureProperties);
        }

        public static FeatureProperties parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (FeatureProperties) PARSER.l(byteBuffer, zVar);
        }

        public static FeatureProperties parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static FeatureProperties parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (FeatureProperties) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.FeaturePropertiesOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public FeatureProperties mo3429getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3431newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3433toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private FeatureProperties() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static FeatureProperties parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (FeatureProperties) PARSER.b(jVar, zVar);
        }

        public static FeatureProperties parseFrom(byte[] bArr) throws n0 {
            return (FeatureProperties) PARSER.a(bArr);
        }

        public static FeatureProperties parseFrom(byte[] bArr, z zVar) throws n0 {
            return (FeatureProperties) PARSER.m(bArr, zVar);
        }

        public static FeatureProperties parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static FeatureProperties parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static FeatureProperties parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static FeatureProperties parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface FeaturePropertiesOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3429getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3429getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        int getEnvelopeVersion();

        int getFeatureId();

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

    public static final class GetDeviceConfiguration extends k0 implements GetDeviceConfigurationOrBuilder {
        private static final GetDeviceConfiguration DEFAULT_INSTANCE = new GetDeviceConfiguration();
        private static final y1<GetDeviceConfiguration> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<GetDeviceConfiguration> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public GetDeviceConfiguration j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = GetDeviceConfiguration.newBuilder();
                try {
                    builderNewBuilder.m3502mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3481buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3481buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3481buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3481buildPartial());
                }
            }
        }

        public static GetDeviceConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3475toBuilder();
        }

        public static GetDeviceConfiguration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static GetDeviceConfiguration parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (GetDeviceConfiguration) PARSER.i(byteBuffer);
        }

        public static y1<GetDeviceConfiguration> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof GetDeviceConfiguration) {
                return getUnknownFields().equals(((GetDeviceConfiguration) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<GetDeviceConfiguration> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int serializedSize = getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceConfigurationOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((779 + getDescriptor().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceConfigurationOrBuilder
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
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_fieldAccessorTable.d(GetDeviceConfiguration.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new GetDeviceConfiguration();
        }

        public static final class Builder extends k0.b<Builder> implements GetDeviceConfigurationOrBuilder {
            public static final q.b getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceConfigurationOrBuilder
            public q.b getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceConfigurationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_fieldAccessorTable.d(GetDeviceConfiguration.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3477addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceConfiguration m3479build() throws v2 {
                GetDeviceConfiguration getDeviceConfigurationM3481buildPartial = m3481buildPartial();
                if (getDeviceConfigurationM3481buildPartial.isInitialized()) {
                    return getDeviceConfigurationM3481buildPartial;
                }
                throw com.google.protobuf.a.a.k(getDeviceConfigurationM3481buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceConfiguration m3481buildPartial() {
                GetDeviceConfiguration getDeviceConfiguration = new GetDeviceConfiguration(this);
                y();
                return getDeviceConfiguration;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3487clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceConfigurationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceConfiguration mo3471getDefaultInstanceForType() {
                return GetDeviceConfiguration.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3507setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3509setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3511setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3490clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3505mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3485clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3496clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3500mergeFrom(h1 h1Var) {
                if (h1Var instanceof GetDeviceConfiguration) {
                    return mergeFrom((GetDeviceConfiguration) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(GetDeviceConfiguration getDeviceConfiguration) {
                if (getDeviceConfiguration == GetDeviceConfiguration.getDefaultInstance()) {
                    return this;
                }
                m3505mergeUnknownFields(getDeviceConfiguration.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3502mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL == 0 || !super.A(kVar, zVar, iL)) {
                                z = true;
                            }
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

        private GetDeviceConfiguration(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(GetDeviceConfiguration getDeviceConfiguration) {
            return DEFAULT_INSTANCE.m3475toBuilder().mergeFrom(getDeviceConfiguration);
        }

        public static GetDeviceConfiguration parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (GetDeviceConfiguration) PARSER.l(byteBuffer, zVar);
        }

        public static GetDeviceConfiguration parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static GetDeviceConfiguration parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (GetDeviceConfiguration) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceConfigurationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetDeviceConfiguration mo3471getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3473newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3475toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private GetDeviceConfiguration() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GetDeviceConfiguration parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (GetDeviceConfiguration) PARSER.b(jVar, zVar);
        }

        public static GetDeviceConfiguration parseFrom(byte[] bArr) throws n0 {
            return (GetDeviceConfiguration) PARSER.a(bArr);
        }

        public static GetDeviceConfiguration parseFrom(byte[] bArr, z zVar) throws n0 {
            return (GetDeviceConfiguration) PARSER.m(bArr, zVar);
        }

        public static GetDeviceConfiguration parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static GetDeviceConfiguration parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static GetDeviceConfiguration parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static GetDeviceConfiguration parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface GetDeviceConfigurationOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3471getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3471getDefaultInstanceForType() {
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

    public static final class GetDeviceFeatures extends k0 implements GetDeviceFeaturesOrBuilder {
        private static final GetDeviceFeatures DEFAULT_INSTANCE = new GetDeviceFeatures();
        private static final y1<GetDeviceFeatures> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<GetDeviceFeatures> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public GetDeviceFeatures j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = GetDeviceFeatures.newBuilder();
                try {
                    builderNewBuilder.m3544mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3523buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3523buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3523buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3523buildPartial());
                }
            }
        }

        public static GetDeviceFeatures getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3517toBuilder();
        }

        public static GetDeviceFeatures parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static GetDeviceFeatures parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (GetDeviceFeatures) PARSER.i(byteBuffer);
        }

        public static y1<GetDeviceFeatures> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof GetDeviceFeatures) {
                return getUnknownFields().equals(((GetDeviceFeatures) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<GetDeviceFeatures> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int serializedSize = getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceFeaturesOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((779 + getDescriptor().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceFeaturesOrBuilder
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
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_fieldAccessorTable.d(GetDeviceFeatures.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new GetDeviceFeatures();
        }

        public static final class Builder extends k0.b<Builder> implements GetDeviceFeaturesOrBuilder {
            public static final q.b getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceFeaturesOrBuilder
            public q.b getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceFeaturesOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_fieldAccessorTable.d(GetDeviceFeatures.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3519addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceFeatures m3521build() throws v2 {
                GetDeviceFeatures getDeviceFeaturesM3523buildPartial = m3523buildPartial();
                if (getDeviceFeaturesM3523buildPartial.isInitialized()) {
                    return getDeviceFeaturesM3523buildPartial;
                }
                throw com.google.protobuf.a.a.k(getDeviceFeaturesM3523buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceFeatures m3523buildPartial() {
                GetDeviceFeatures getDeviceFeatures = new GetDeviceFeatures(this);
                y();
                return getDeviceFeatures;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3529clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceFeaturesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceFeatures mo3513getDefaultInstanceForType() {
                return GetDeviceFeatures.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3549setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3551setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3553setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3532clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3547mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3527clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3538clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3542mergeFrom(h1 h1Var) {
                if (h1Var instanceof GetDeviceFeatures) {
                    return mergeFrom((GetDeviceFeatures) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(GetDeviceFeatures getDeviceFeatures) {
                if (getDeviceFeatures == GetDeviceFeatures.getDefaultInstance()) {
                    return this;
                }
                m3547mergeUnknownFields(getDeviceFeatures.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3544mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL == 0 || !super.A(kVar, zVar, iL)) {
                                z = true;
                            }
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

        private GetDeviceFeatures(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(GetDeviceFeatures getDeviceFeatures) {
            return DEFAULT_INSTANCE.m3517toBuilder().mergeFrom(getDeviceFeatures);
        }

        public static GetDeviceFeatures parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (GetDeviceFeatures) PARSER.l(byteBuffer, zVar);
        }

        public static GetDeviceFeatures parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static GetDeviceFeatures parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (GetDeviceFeatures) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceFeaturesOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetDeviceFeatures mo3513getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3515newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3517toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private GetDeviceFeatures() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GetDeviceFeatures parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (GetDeviceFeatures) PARSER.b(jVar, zVar);
        }

        public static GetDeviceFeatures parseFrom(byte[] bArr) throws n0 {
            return (GetDeviceFeatures) PARSER.a(bArr);
        }

        public static GetDeviceFeatures parseFrom(byte[] bArr, z zVar) throws n0 {
            return (GetDeviceFeatures) PARSER.m(bArr, zVar);
        }

        public static GetDeviceFeatures parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static GetDeviceFeatures parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static GetDeviceFeatures parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static GetDeviceFeatures parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface GetDeviceFeaturesOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3513getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3513getDefaultInstanceForType() {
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

    public static final class GetDeviceInformation extends k0 implements GetDeviceInformationOrBuilder {
        public static final int DEVICE_ID_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int deviceId_;
        private byte memoizedIsInitialized;
        private static final GetDeviceInformation DEFAULT_INSTANCE = new GetDeviceInformation();
        private static final y1<GetDeviceInformation> PARSER = new a();

        class a extends com.google.protobuf.c<GetDeviceInformation> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public GetDeviceInformation j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = GetDeviceInformation.newBuilder();
                try {
                    builderNewBuilder.m3586mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3565buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3565buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3565buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3565buildPartial());
                }
            }
        }

        public static GetDeviceInformation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3559toBuilder();
        }

        public static GetDeviceInformation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static GetDeviceInformation parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (GetDeviceInformation) PARSER.i(byteBuffer);
        }

        public static y1<GetDeviceInformation> parser() {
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
            if (!(obj instanceof GetDeviceInformation)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            GetDeviceInformation getDeviceInformation = (GetDeviceInformation) obj;
            return getDeviceId() == getDeviceInformation.getDeviceId() && getUnknownFields().equals(getDeviceInformation.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
        public int getDeviceId() {
            return this.deviceId_;
        }

        public y1<GetDeviceInformation> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.deviceId_;
            int iX = (i2 != 0 ? m.X(1, i2) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iX;
            return iX;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getDeviceId()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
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
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_fieldAccessorTable.d(GetDeviceInformation.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.deviceId_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new GetDeviceInformation();
        }

        public static final class Builder extends k0.b<Builder> implements GetDeviceInformationOrBuilder {
            private int deviceId_;

            public static final q.b getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_descriptor;
            }

            public Builder clearDeviceId() {
                this.deviceId_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
            public q.b getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
            public int getDeviceId() {
                return this.deviceId_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_fieldAccessorTable.d(GetDeviceInformation.class, Builder.class);
            }

            public Builder setDeviceId(int i) {
                this.deviceId_ = i;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3561addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceInformation m3563build() throws v2 {
                GetDeviceInformation getDeviceInformationM3565buildPartial = m3565buildPartial();
                if (getDeviceInformationM3565buildPartial.isInitialized()) {
                    return getDeviceInformationM3565buildPartial;
                }
                throw com.google.protobuf.a.a.k(getDeviceInformationM3565buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceInformation m3565buildPartial() {
                GetDeviceInformation getDeviceInformation = new GetDeviceInformation(this);
                getDeviceInformation.deviceId_ = this.deviceId_;
                y();
                return getDeviceInformation;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3571clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetDeviceInformation mo3555getDefaultInstanceForType() {
                return GetDeviceInformation.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3591setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3593setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3595setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3574clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3589mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3569clear() {
                super.clear();
                this.deviceId_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3580clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3584mergeFrom(h1 h1Var) {
                if (h1Var instanceof GetDeviceInformation) {
                    return mergeFrom((GetDeviceInformation) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(GetDeviceInformation getDeviceInformation) {
                if (getDeviceInformation == GetDeviceInformation.getDefaultInstance()) {
                    return this;
                }
                if (getDeviceInformation.getDeviceId() != 0) {
                    setDeviceId(getDeviceInformation.getDeviceId());
                }
                m3589mergeUnknownFields(getDeviceInformation.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3586mergeFrom(k kVar, z zVar) throws IOException {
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
                                    this.deviceId_ = kVar.M();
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

        private GetDeviceInformation(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(GetDeviceInformation getDeviceInformation) {
            return DEFAULT_INSTANCE.m3559toBuilder().mergeFrom(getDeviceInformation);
        }

        public static GetDeviceInformation parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (GetDeviceInformation) PARSER.l(byteBuffer, zVar);
        }

        public static GetDeviceInformation parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static GetDeviceInformation parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (GetDeviceInformation) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.GetDeviceInformationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetDeviceInformation mo3555getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3557newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3559toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private GetDeviceInformation() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GetDeviceInformation parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (GetDeviceInformation) PARSER.b(jVar, zVar);
        }

        public static GetDeviceInformation parseFrom(byte[] bArr) throws n0 {
            return (GetDeviceInformation) PARSER.a(bArr);
        }

        public static GetDeviceInformation parseFrom(byte[] bArr, z zVar) throws n0 {
            return (GetDeviceInformation) PARSER.m(bArr, zVar);
        }

        public static GetDeviceInformation parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static GetDeviceInformation parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static GetDeviceInformation parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static GetDeviceInformation parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface GetDeviceInformationOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3555getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3555getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        int getDeviceId();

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

    public static final class NotifyDeviceConfiguration extends k0 implements NotifyDeviceConfigurationOrBuilder {
        public static final int DEVICE_CONFIGURATION_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private DeviceConfiguration deviceConfiguration_;
        private byte memoizedIsInitialized;
        private static final NotifyDeviceConfiguration DEFAULT_INSTANCE = new NotifyDeviceConfiguration();
        private static final y1<NotifyDeviceConfiguration> PARSER = new a();

        class a extends com.google.protobuf.c<NotifyDeviceConfiguration> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public NotifyDeviceConfiguration j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = NotifyDeviceConfiguration.newBuilder();
                try {
                    builderNewBuilder.m3628mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3607buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3607buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3607buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3607buildPartial());
                }
            }
        }

        public static NotifyDeviceConfiguration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3601toBuilder();
        }

        public static NotifyDeviceConfiguration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static NotifyDeviceConfiguration parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (NotifyDeviceConfiguration) PARSER.i(byteBuffer);
        }

        public static y1<NotifyDeviceConfiguration> parser() {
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
            if (!(obj instanceof NotifyDeviceConfiguration)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            NotifyDeviceConfiguration notifyDeviceConfiguration = (NotifyDeviceConfiguration) obj;
            if (hasDeviceConfiguration() != notifyDeviceConfiguration.hasDeviceConfiguration()) {
                return false;
            }
            return (!hasDeviceConfiguration() || getDeviceConfiguration().equals(notifyDeviceConfiguration.getDeviceConfiguration())) && getUnknownFields().equals(notifyDeviceConfiguration.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
        public DeviceConfiguration getDeviceConfiguration() {
            DeviceConfiguration deviceConfiguration = this.deviceConfiguration_;
            return deviceConfiguration == null ? DeviceConfiguration.getDefaultInstance() : deviceConfiguration;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
        public DeviceConfigurationOrBuilder getDeviceConfigurationOrBuilder() {
            return getDeviceConfiguration();
        }

        public y1<NotifyDeviceConfiguration> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = (this.deviceConfiguration_ != null ? m.G(1, getDeviceConfiguration()) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iG;
            return iG;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
        public boolean hasDeviceConfiguration() {
            return this.deviceConfiguration_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasDeviceConfiguration()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getDeviceConfiguration().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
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
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_fieldAccessorTable.d(NotifyDeviceConfiguration.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.deviceConfiguration_ != null) {
                mVar.J0(1, getDeviceConfiguration());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new NotifyDeviceConfiguration();
        }

        public static final class Builder extends k0.b<Builder> implements NotifyDeviceConfigurationOrBuilder {
            private l2<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> deviceConfigurationBuilder_;
            private DeviceConfiguration deviceConfiguration_;

            private l2<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> C() {
                if (this.deviceConfigurationBuilder_ == null) {
                    this.deviceConfigurationBuilder_ = new l2<>(getDeviceConfiguration(), p(), w());
                    this.deviceConfiguration_ = null;
                }
                return this.deviceConfigurationBuilder_;
            }

            public static final q.b getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_descriptor;
            }

            public Builder clearDeviceConfiguration() {
                if (this.deviceConfigurationBuilder_ == null) {
                    this.deviceConfiguration_ = null;
                    z();
                    return this;
                }
                this.deviceConfiguration_ = null;
                this.deviceConfigurationBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
            public q.b getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
            public DeviceConfiguration getDeviceConfiguration() {
                l2<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> l2Var = this.deviceConfigurationBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                DeviceConfiguration deviceConfiguration = this.deviceConfiguration_;
                return deviceConfiguration == null ? DeviceConfiguration.getDefaultInstance() : deviceConfiguration;
            }

            public DeviceConfiguration.Builder getDeviceConfigurationBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
            public DeviceConfigurationOrBuilder getDeviceConfigurationOrBuilder() {
                l2<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> l2Var = this.deviceConfigurationBuilder_;
                if (l2Var != null) {
                    return (DeviceConfigurationOrBuilder) l2Var.g();
                }
                DeviceConfiguration deviceConfiguration = this.deviceConfiguration_;
                return deviceConfiguration == null ? DeviceConfiguration.getDefaultInstance() : deviceConfiguration;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
            public boolean hasDeviceConfiguration() {
                return (this.deviceConfigurationBuilder_ == null && this.deviceConfiguration_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeDeviceConfiguration(DeviceConfiguration deviceConfiguration) {
                l2<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> l2Var = this.deviceConfigurationBuilder_;
                if (l2Var != null) {
                    l2Var.h(deviceConfiguration);
                    return this;
                }
                DeviceConfiguration deviceConfiguration2 = this.deviceConfiguration_;
                if (deviceConfiguration2 != null) {
                    this.deviceConfiguration_ = DeviceConfiguration.newBuilder(deviceConfiguration2).mergeFrom(deviceConfiguration).m3270buildPartial();
                } else {
                    this.deviceConfiguration_ = deviceConfiguration;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_fieldAccessorTable.d(NotifyDeviceConfiguration.class, Builder.class);
            }

            public Builder setDeviceConfiguration(DeviceConfiguration deviceConfiguration) {
                l2<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> l2Var = this.deviceConfigurationBuilder_;
                if (l2Var != null) {
                    l2Var.j(deviceConfiguration);
                    return this;
                }
                deviceConfiguration.getClass();
                this.deviceConfiguration_ = deviceConfiguration;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3603addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyDeviceConfiguration m3605build() throws v2 {
                NotifyDeviceConfiguration notifyDeviceConfigurationM3607buildPartial = m3607buildPartial();
                if (notifyDeviceConfigurationM3607buildPartial.isInitialized()) {
                    return notifyDeviceConfigurationM3607buildPartial;
                }
                throw com.google.protobuf.a.a.k(notifyDeviceConfigurationM3607buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyDeviceConfiguration m3607buildPartial() {
                NotifyDeviceConfiguration notifyDeviceConfiguration = new NotifyDeviceConfiguration(this);
                l2<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> l2Var = this.deviceConfigurationBuilder_;
                if (l2Var == null) {
                    notifyDeviceConfiguration.deviceConfiguration_ = this.deviceConfiguration_;
                } else {
                    notifyDeviceConfiguration.deviceConfiguration_ = l2Var.b();
                }
                y();
                return notifyDeviceConfiguration;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3613clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyDeviceConfiguration mo3597getDefaultInstanceForType() {
                return NotifyDeviceConfiguration.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3633setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3635setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3637setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3616clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3631mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3611clear() {
                super.clear();
                if (this.deviceConfigurationBuilder_ == null) {
                    this.deviceConfiguration_ = null;
                    return this;
                }
                this.deviceConfiguration_ = null;
                this.deviceConfigurationBuilder_ = null;
                return this;
            }

            public Builder setDeviceConfiguration(DeviceConfiguration.Builder builder) {
                l2<DeviceConfiguration, DeviceConfiguration.Builder, DeviceConfigurationOrBuilder> l2Var = this.deviceConfigurationBuilder_;
                if (l2Var == null) {
                    this.deviceConfiguration_ = builder.m3268build();
                    z();
                    return this;
                }
                l2Var.j(builder.m3268build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3622clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3626mergeFrom(h1 h1Var) {
                if (h1Var instanceof NotifyDeviceConfiguration) {
                    return mergeFrom((NotifyDeviceConfiguration) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(NotifyDeviceConfiguration notifyDeviceConfiguration) {
                if (notifyDeviceConfiguration == NotifyDeviceConfiguration.getDefaultInstance()) {
                    return this;
                }
                if (notifyDeviceConfiguration.hasDeviceConfiguration()) {
                    mergeDeviceConfiguration(notifyDeviceConfiguration.getDeviceConfiguration());
                }
                m3631mergeUnknownFields(notifyDeviceConfiguration.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3628mergeFrom(k kVar, z zVar) throws IOException {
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

        private NotifyDeviceConfiguration(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(NotifyDeviceConfiguration notifyDeviceConfiguration) {
            return DEFAULT_INSTANCE.m3601toBuilder().mergeFrom(notifyDeviceConfiguration);
        }

        public static NotifyDeviceConfiguration parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (NotifyDeviceConfiguration) PARSER.l(byteBuffer, zVar);
        }

        public static NotifyDeviceConfiguration parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static NotifyDeviceConfiguration parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (NotifyDeviceConfiguration) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceConfigurationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public NotifyDeviceConfiguration mo3597getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3599newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3601toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private NotifyDeviceConfiguration() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static NotifyDeviceConfiguration parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (NotifyDeviceConfiguration) PARSER.b(jVar, zVar);
        }

        public static NotifyDeviceConfiguration parseFrom(byte[] bArr) throws n0 {
            return (NotifyDeviceConfiguration) PARSER.a(bArr);
        }

        public static NotifyDeviceConfiguration parseFrom(byte[] bArr, z zVar) throws n0 {
            return (NotifyDeviceConfiguration) PARSER.m(bArr, zVar);
        }

        public static NotifyDeviceConfiguration parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static NotifyDeviceConfiguration parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static NotifyDeviceConfiguration parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static NotifyDeviceConfiguration parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface NotifyDeviceConfigurationOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3597getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3597getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        DeviceConfiguration getDeviceConfiguration();

        DeviceConfigurationOrBuilder getDeviceConfigurationOrBuilder();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        boolean hasDeviceConfiguration();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class NotifyDeviceInformation extends k0 implements NotifyDeviceInformationOrBuilder {
        public static final int DEVICE_INFORMATION_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private DeviceInformation deviceInformation_;
        private byte memoizedIsInitialized;
        private static final NotifyDeviceInformation DEFAULT_INSTANCE = new NotifyDeviceInformation();
        private static final y1<NotifyDeviceInformation> PARSER = new a();

        class a extends com.google.protobuf.c<NotifyDeviceInformation> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public NotifyDeviceInformation j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = NotifyDeviceInformation.newBuilder();
                try {
                    builderNewBuilder.m3670mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3649buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3649buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3649buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3649buildPartial());
                }
            }
        }

        public static NotifyDeviceInformation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3643toBuilder();
        }

        public static NotifyDeviceInformation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static NotifyDeviceInformation parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (NotifyDeviceInformation) PARSER.i(byteBuffer);
        }

        public static y1<NotifyDeviceInformation> parser() {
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
            if (!(obj instanceof NotifyDeviceInformation)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            NotifyDeviceInformation notifyDeviceInformation = (NotifyDeviceInformation) obj;
            if (hasDeviceInformation() != notifyDeviceInformation.hasDeviceInformation()) {
                return false;
            }
            return (!hasDeviceInformation() || getDeviceInformation().equals(notifyDeviceInformation.getDeviceInformation())) && getUnknownFields().equals(notifyDeviceInformation.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
        public DeviceInformation getDeviceInformation() {
            DeviceInformation deviceInformation = this.deviceInformation_;
            return deviceInformation == null ? DeviceInformation.getDefaultInstance() : deviceInformation;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
        public DeviceInformationOrBuilder getDeviceInformationOrBuilder() {
            return getDeviceInformation();
        }

        public y1<NotifyDeviceInformation> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = (this.deviceInformation_ != null ? m.G(1, getDeviceInformation()) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iG;
            return iG;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
        public boolean hasDeviceInformation() {
            return this.deviceInformation_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasDeviceInformation()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getDeviceInformation().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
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
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_fieldAccessorTable.d(NotifyDeviceInformation.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.deviceInformation_ != null) {
                mVar.J0(1, getDeviceInformation());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new NotifyDeviceInformation();
        }

        public static final class Builder extends k0.b<Builder> implements NotifyDeviceInformationOrBuilder {
            private l2<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> deviceInformationBuilder_;
            private DeviceInformation deviceInformation_;

            private l2<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> C() {
                if (this.deviceInformationBuilder_ == null) {
                    this.deviceInformationBuilder_ = new l2<>(getDeviceInformation(), p(), w());
                    this.deviceInformation_ = null;
                }
                return this.deviceInformationBuilder_;
            }

            public static final q.b getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_descriptor;
            }

            public Builder clearDeviceInformation() {
                if (this.deviceInformationBuilder_ == null) {
                    this.deviceInformation_ = null;
                    z();
                    return this;
                }
                this.deviceInformation_ = null;
                this.deviceInformationBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
            public q.b getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
            public DeviceInformation getDeviceInformation() {
                l2<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> l2Var = this.deviceInformationBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                DeviceInformation deviceInformation = this.deviceInformation_;
                return deviceInformation == null ? DeviceInformation.getDefaultInstance() : deviceInformation;
            }

            public DeviceInformation.Builder getDeviceInformationBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
            public DeviceInformationOrBuilder getDeviceInformationOrBuilder() {
                l2<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> l2Var = this.deviceInformationBuilder_;
                if (l2Var != null) {
                    return (DeviceInformationOrBuilder) l2Var.g();
                }
                DeviceInformation deviceInformation = this.deviceInformation_;
                return deviceInformation == null ? DeviceInformation.getDefaultInstance() : deviceInformation;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
            public boolean hasDeviceInformation() {
                return (this.deviceInformationBuilder_ == null && this.deviceInformation_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeDeviceInformation(DeviceInformation deviceInformation) {
                l2<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> l2Var = this.deviceInformationBuilder_;
                if (l2Var != null) {
                    l2Var.h(deviceInformation);
                    return this;
                }
                DeviceInformation deviceInformation2 = this.deviceInformation_;
                if (deviceInformation2 != null) {
                    this.deviceInformation_ = DeviceInformation.newBuilder(deviceInformation2).mergeFrom(deviceInformation).m3355buildPartial();
                } else {
                    this.deviceInformation_ = deviceInformation;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_fieldAccessorTable.d(NotifyDeviceInformation.class, Builder.class);
            }

            public Builder setDeviceInformation(DeviceInformation deviceInformation) {
                l2<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> l2Var = this.deviceInformationBuilder_;
                if (l2Var != null) {
                    l2Var.j(deviceInformation);
                    return this;
                }
                deviceInformation.getClass();
                this.deviceInformation_ = deviceInformation;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3645addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyDeviceInformation m3647build() throws v2 {
                NotifyDeviceInformation notifyDeviceInformationM3649buildPartial = m3649buildPartial();
                if (notifyDeviceInformationM3649buildPartial.isInitialized()) {
                    return notifyDeviceInformationM3649buildPartial;
                }
                throw com.google.protobuf.a.a.k(notifyDeviceInformationM3649buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyDeviceInformation m3649buildPartial() {
                NotifyDeviceInformation notifyDeviceInformation = new NotifyDeviceInformation(this);
                l2<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> l2Var = this.deviceInformationBuilder_;
                if (l2Var == null) {
                    notifyDeviceInformation.deviceInformation_ = this.deviceInformation_;
                } else {
                    notifyDeviceInformation.deviceInformation_ = l2Var.b();
                }
                y();
                return notifyDeviceInformation;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3655clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public NotifyDeviceInformation mo3639getDefaultInstanceForType() {
                return NotifyDeviceInformation.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3675setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3677setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3679setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3658clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3673mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3653clear() {
                super.clear();
                if (this.deviceInformationBuilder_ == null) {
                    this.deviceInformation_ = null;
                    return this;
                }
                this.deviceInformation_ = null;
                this.deviceInformationBuilder_ = null;
                return this;
            }

            public Builder setDeviceInformation(DeviceInformation.Builder builder) {
                l2<DeviceInformation, DeviceInformation.Builder, DeviceInformationOrBuilder> l2Var = this.deviceInformationBuilder_;
                if (l2Var == null) {
                    this.deviceInformation_ = builder.m3353build();
                    z();
                    return this;
                }
                l2Var.j(builder.m3353build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3664clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3668mergeFrom(h1 h1Var) {
                if (h1Var instanceof NotifyDeviceInformation) {
                    return mergeFrom((NotifyDeviceInformation) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(NotifyDeviceInformation notifyDeviceInformation) {
                if (notifyDeviceInformation == NotifyDeviceInformation.getDefaultInstance()) {
                    return this;
                }
                if (notifyDeviceInformation.hasDeviceInformation()) {
                    mergeDeviceInformation(notifyDeviceInformation.getDeviceInformation());
                }
                m3673mergeUnknownFields(notifyDeviceInformation.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3670mergeFrom(k kVar, z zVar) throws IOException {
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

        private NotifyDeviceInformation(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(NotifyDeviceInformation notifyDeviceInformation) {
            return DEFAULT_INSTANCE.m3643toBuilder().mergeFrom(notifyDeviceInformation);
        }

        public static NotifyDeviceInformation parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (NotifyDeviceInformation) PARSER.l(byteBuffer, zVar);
        }

        public static NotifyDeviceInformation parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static NotifyDeviceInformation parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (NotifyDeviceInformation) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.NotifyDeviceInformationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public NotifyDeviceInformation mo3639getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3641newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3643toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private NotifyDeviceInformation() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static NotifyDeviceInformation parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (NotifyDeviceInformation) PARSER.b(jVar, zVar);
        }

        public static NotifyDeviceInformation parseFrom(byte[] bArr) throws n0 {
            return (NotifyDeviceInformation) PARSER.a(bArr);
        }

        public static NotifyDeviceInformation parseFrom(byte[] bArr, z zVar) throws n0 {
            return (NotifyDeviceInformation) PARSER.m(bArr, zVar);
        }

        public static NotifyDeviceInformation parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static NotifyDeviceInformation parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static NotifyDeviceInformation parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static NotifyDeviceInformation parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface NotifyDeviceInformationOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3639getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3639getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        DeviceInformation getDeviceInformation();

        DeviceInformationOrBuilder getDeviceInformationOrBuilder();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        boolean hasDeviceInformation();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class OverrideAssistant extends k0 implements OverrideAssistantOrBuilder {
        public static final int ERROR_CODE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int errorCode_;
        private byte memoizedIsInitialized;
        private static final OverrideAssistant DEFAULT_INSTANCE = new OverrideAssistant();
        private static final y1<OverrideAssistant> PARSER = new a();

        class a extends com.google.protobuf.c<OverrideAssistant> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public OverrideAssistant j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = OverrideAssistant.newBuilder();
                try {
                    builderNewBuilder.m3712mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3691buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3691buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3691buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3691buildPartial());
                }
            }
        }

        public static OverrideAssistant getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3685toBuilder();
        }

        public static OverrideAssistant parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static OverrideAssistant parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (OverrideAssistant) PARSER.i(byteBuffer);
        }

        public static y1<OverrideAssistant> parser() {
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
            if (!(obj instanceof OverrideAssistant)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            OverrideAssistant overrideAssistant = (OverrideAssistant) obj;
            return this.errorCode_ == overrideAssistant.errorCode_ && getUnknownFields().equals(overrideAssistant.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
        public Common.ErrorCode getErrorCode() {
            Common.ErrorCode errorCodeValueOf = Common.ErrorCode.valueOf(this.errorCode_);
            return errorCodeValueOf == null ? Common.ErrorCode.UNRECOGNIZED : errorCodeValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
        public int getErrorCodeValue() {
            return this.errorCode_;
        }

        public y1<OverrideAssistant> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber() ? m.l(1, this.errorCode_) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iL;
            return iL;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.errorCode_) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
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
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_fieldAccessorTable.d(OverrideAssistant.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber()) {
                mVar.t0(1, this.errorCode_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new OverrideAssistant();
        }

        public static final class Builder extends k0.b<Builder> implements OverrideAssistantOrBuilder {
            private int errorCode_;

            public static final q.b getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_descriptor;
            }

            public Builder clearErrorCode() {
                this.errorCode_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
            public q.b getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
            public Common.ErrorCode getErrorCode() {
                Common.ErrorCode errorCodeValueOf = Common.ErrorCode.valueOf(this.errorCode_);
                return errorCodeValueOf == null ? Common.ErrorCode.UNRECOGNIZED : errorCodeValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
            public int getErrorCodeValue() {
                return this.errorCode_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_fieldAccessorTable.d(OverrideAssistant.class, Builder.class);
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
            public Builder m3687addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public OverrideAssistant m3689build() throws v2 {
                OverrideAssistant overrideAssistantM3691buildPartial = m3691buildPartial();
                if (overrideAssistantM3691buildPartial.isInitialized()) {
                    return overrideAssistantM3691buildPartial;
                }
                throw com.google.protobuf.a.a.k(overrideAssistantM3691buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public OverrideAssistant m3691buildPartial() {
                OverrideAssistant overrideAssistant = new OverrideAssistant(this);
                overrideAssistant.errorCode_ = this.errorCode_;
                y();
                return overrideAssistant;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3697clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public OverrideAssistant mo3681getDefaultInstanceForType() {
                return OverrideAssistant.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3717setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3719setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3721setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3700clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3715mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.errorCode_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3695clear() {
                super.clear();
                this.errorCode_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3706clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3710mergeFrom(h1 h1Var) {
                if (h1Var instanceof OverrideAssistant) {
                    return mergeFrom((OverrideAssistant) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(OverrideAssistant overrideAssistant) {
                if (overrideAssistant == OverrideAssistant.getDefaultInstance()) {
                    return this;
                }
                if (overrideAssistant.errorCode_ != 0) {
                    setErrorCodeValue(overrideAssistant.getErrorCodeValue());
                }
                m3715mergeUnknownFields(overrideAssistant.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3712mergeFrom(k kVar, z zVar) throws IOException {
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
                                    this.errorCode_ = kVar.u();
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

        private OverrideAssistant(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(OverrideAssistant overrideAssistant) {
            return DEFAULT_INSTANCE.m3685toBuilder().mergeFrom(overrideAssistant);
        }

        public static OverrideAssistant parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (OverrideAssistant) PARSER.l(byteBuffer, zVar);
        }

        public static OverrideAssistant parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static OverrideAssistant parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (OverrideAssistant) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.OverrideAssistantOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public OverrideAssistant mo3681getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3683newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3685toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private OverrideAssistant() {
            this.memoizedIsInitialized = (byte) -1;
            this.errorCode_ = 0;
        }

        public static OverrideAssistant parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (OverrideAssistant) PARSER.b(jVar, zVar);
        }

        public static OverrideAssistant parseFrom(byte[] bArr) throws n0 {
            return (OverrideAssistant) PARSER.a(bArr);
        }

        public static OverrideAssistant parseFrom(byte[] bArr, z zVar) throws n0 {
            return (OverrideAssistant) PARSER.m(bArr, zVar);
        }

        public static OverrideAssistant parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static OverrideAssistant parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static OverrideAssistant parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static OverrideAssistant parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface OverrideAssistantOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3681getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3681getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        Common.ErrorCode getErrorCode();

        int getErrorCodeValue();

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

    public static final class StartSetup extends k0 implements StartSetupOrBuilder {
        private static final StartSetup DEFAULT_INSTANCE = new StartSetup();
        private static final y1<StartSetup> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<StartSetup> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public StartSetup j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = StartSetup.newBuilder();
                try {
                    builderNewBuilder.m3754mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3733buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3733buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3733buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3733buildPartial());
                }
            }
        }

        public static StartSetup getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3727toBuilder();
        }

        public static StartSetup parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static StartSetup parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (StartSetup) PARSER.i(byteBuffer);
        }

        public static y1<StartSetup> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof StartSetup) {
                return getUnknownFields().equals(((StartSetup) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<StartSetup> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int serializedSize = getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.StartSetupOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((779 + getDescriptor().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.StartSetupOrBuilder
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
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_fieldAccessorTable.d(StartSetup.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new StartSetup();
        }

        public static final class Builder extends k0.b<Builder> implements StartSetupOrBuilder {
            public static final q.b getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.StartSetupOrBuilder
            public q.b getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.StartSetupOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_fieldAccessorTable.d(StartSetup.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3729addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StartSetup m3731build() throws v2 {
                StartSetup startSetupM3733buildPartial = m3733buildPartial();
                if (startSetupM3733buildPartial.isInitialized()) {
                    return startSetupM3733buildPartial;
                }
                throw com.google.protobuf.a.a.k(startSetupM3733buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StartSetup m3733buildPartial() {
                StartSetup startSetup = new StartSetup(this);
                y();
                return startSetup;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3739clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.StartSetupOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StartSetup mo3723getDefaultInstanceForType() {
                return StartSetup.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3759setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3761setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3763setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3742clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3757mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3737clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3748clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3752mergeFrom(h1 h1Var) {
                if (h1Var instanceof StartSetup) {
                    return mergeFrom((StartSetup) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(StartSetup startSetup) {
                if (startSetup == StartSetup.getDefaultInstance()) {
                    return this;
                }
                m3757mergeUnknownFields(startSetup.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3754mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL == 0 || !super.A(kVar, zVar, iL)) {
                                z = true;
                            }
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

        private StartSetup(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(StartSetup startSetup) {
            return DEFAULT_INSTANCE.m3727toBuilder().mergeFrom(startSetup);
        }

        public static StartSetup parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (StartSetup) PARSER.l(byteBuffer, zVar);
        }

        public static StartSetup parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static StartSetup parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (StartSetup) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.StartSetupOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public StartSetup mo3723getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3725newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3727toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private StartSetup() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static StartSetup parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (StartSetup) PARSER.b(jVar, zVar);
        }

        public static StartSetup parseFrom(byte[] bArr) throws n0 {
            return (StartSetup) PARSER.a(bArr);
        }

        public static StartSetup parseFrom(byte[] bArr, z zVar) throws n0 {
            return (StartSetup) PARSER.m(bArr, zVar);
        }

        public static StartSetup parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static StartSetup parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static StartSetup parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static StartSetup parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface StartSetupOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3723getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3723getDefaultInstanceForType() {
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

    public static final class UpdateDeviceInformation extends k0 implements UpdateDeviceInformationOrBuilder {
        public static final int DEVICE_ID_FIELD_NUMBER = 2;
        public static final int NAME_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int deviceId_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private static final UpdateDeviceInformation DEFAULT_INSTANCE = new UpdateDeviceInformation();
        private static final y1<UpdateDeviceInformation> PARSER = new a();

        class a extends com.google.protobuf.c<UpdateDeviceInformation> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public UpdateDeviceInformation j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = UpdateDeviceInformation.newBuilder();
                try {
                    builderNewBuilder.m3796mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3775buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3775buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3775buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3775buildPartial());
                }
            }
        }

        public static UpdateDeviceInformation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3769toBuilder();
        }

        public static UpdateDeviceInformation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static UpdateDeviceInformation parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (UpdateDeviceInformation) PARSER.i(byteBuffer);
        }

        public static y1<UpdateDeviceInformation> parser() {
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
            if (!(obj instanceof UpdateDeviceInformation)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            UpdateDeviceInformation updateDeviceInformation = (UpdateDeviceInformation) obj;
            return getName().equals(updateDeviceInformation.getName()) && getDeviceId() == updateDeviceInformation.getDeviceId() && getUnknownFields().equals(updateDeviceInformation.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
        public int getDeviceId() {
            return this.deviceId_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.name_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
        public com.google.protobuf.j getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.name_ = jVarQ;
            return jVarQ;
        }

        public y1<UpdateDeviceInformation> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = !k0.v(this.name_) ? k0.l(1, this.name_) : 0;
            int i2 = this.deviceId_;
            if (i2 != 0) {
                iL += m.X(2, i2);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 37) + 2) * 53) + getDeviceId()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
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
            return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_fieldAccessorTable.d(UpdateDeviceInformation.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!k0.v(this.name_)) {
                k0.J(mVar, 1, this.name_);
            }
            int i = this.deviceId_;
            if (i != 0) {
                mVar.Z0(2, i);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new UpdateDeviceInformation();
        }

        public static final class Builder extends k0.b<Builder> implements UpdateDeviceInformationOrBuilder {
            private int deviceId_;
            private Object name_;

            public static final q.b getDescriptor() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_descriptor;
            }

            public Builder clearDeviceId() {
                this.deviceId_ = 0;
                z();
                return this;
            }

            public Builder clearName() {
                this.name_ = UpdateDeviceInformation.getDefaultInstance().getName();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
            public q.b getDescriptorForType() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
            public int getDeviceId() {
                return this.deviceId_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.name_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
            public com.google.protobuf.j getNameBytes() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.name_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Device.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_fieldAccessorTable.d(UpdateDeviceInformation.class, Builder.class);
            }

            public Builder setDeviceId(int i) {
                this.deviceId_ = i;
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

            private Builder() {
                this.name_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3771addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateDeviceInformation m3773build() throws v2 {
                UpdateDeviceInformation updateDeviceInformationM3775buildPartial = m3775buildPartial();
                if (updateDeviceInformationM3775buildPartial.isInitialized()) {
                    return updateDeviceInformationM3775buildPartial;
                }
                throw com.google.protobuf.a.a.k(updateDeviceInformationM3775buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateDeviceInformation m3775buildPartial() {
                UpdateDeviceInformation updateDeviceInformation = new UpdateDeviceInformation(this);
                updateDeviceInformation.name_ = this.name_;
                updateDeviceInformation.deviceId_ = this.deviceId_;
                y();
                return updateDeviceInformation;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3781clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateDeviceInformation mo3765getDefaultInstanceForType() {
                return UpdateDeviceInformation.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3801setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3803setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3805setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3784clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3799mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.name_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3779clear() {
                super.clear();
                this.name_ = StringUtils.EMPTY;
                this.deviceId_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3790clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3794mergeFrom(h1 h1Var) {
                if (h1Var instanceof UpdateDeviceInformation) {
                    return mergeFrom((UpdateDeviceInformation) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(UpdateDeviceInformation updateDeviceInformation) {
                if (updateDeviceInformation == UpdateDeviceInformation.getDefaultInstance()) {
                    return this;
                }
                if (!updateDeviceInformation.getName().isEmpty()) {
                    this.name_ = updateDeviceInformation.name_;
                    z();
                }
                if (updateDeviceInformation.getDeviceId() != 0) {
                    setDeviceId(updateDeviceInformation.getDeviceId());
                }
                m3799mergeUnknownFields(updateDeviceInformation.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3796mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.name_ = kVar.K();
                                } else if (iL != 16) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.deviceId_ = kVar.M();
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

        private UpdateDeviceInformation(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(UpdateDeviceInformation updateDeviceInformation) {
            return DEFAULT_INSTANCE.m3769toBuilder().mergeFrom(updateDeviceInformation);
        }

        public static UpdateDeviceInformation parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (UpdateDeviceInformation) PARSER.l(byteBuffer, zVar);
        }

        public static UpdateDeviceInformation parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static UpdateDeviceInformation parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (UpdateDeviceInformation) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Device.UpdateDeviceInformationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public UpdateDeviceInformation mo3765getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3767newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3769toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private UpdateDeviceInformation() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = StringUtils.EMPTY;
        }

        public static UpdateDeviceInformation parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (UpdateDeviceInformation) PARSER.b(jVar, zVar);
        }

        public static UpdateDeviceInformation parseFrom(byte[] bArr) throws n0 {
            return (UpdateDeviceInformation) PARSER.a(bArr);
        }

        public static UpdateDeviceInformation parseFrom(byte[] bArr, z zVar) throws n0 {
            return (UpdateDeviceInformation) PARSER.m(bArr, zVar);
        }

        public static UpdateDeviceInformation parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static UpdateDeviceInformation parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static UpdateDeviceInformation parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static UpdateDeviceInformation parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface UpdateDeviceInformationOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3765getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3765getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        int getDeviceId();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        String getName();

        com.google.protobuf.j getNameBytes();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceBattery_fieldAccessorTable = new k0.g(bVar, new String[]{"Level", "Scale", "Status"});
        q.b bVar2 = (q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FeatureProperties_fieldAccessorTable = new k0.g(bVar2, new String[]{"FeatureId", "EnvelopeVersion"});
        q.b bVar3 = (q.b) getDescriptor().j().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceStatus_fieldAccessorTable = new k0.g(bVar3, new String[]{"Link", "Nfmi", "Presence"});
        q.b bVar4 = (q.b) getDescriptor().j().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_descriptor = bVar4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceInformation_fieldAccessorTable = new k0.g(bVar4, new String[]{"SerialNumber", "Name", "SupportedTransports", "DeviceType", "DeviceId", "Battery", "Status", "ProductColor", "AssociatedDevices", "SupportedSpeechInitiations", "SupportedWakewords"});
        q.b bVar5 = (q.b) getDescriptor().j().get(4);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_descriptor = bVar5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceConfiguration_fieldAccessorTable = new k0.g(bVar5, new String[]{"NeedsAssistantOverride", "NeedsSetup"});
        q.b bVar6 = (q.b) getDescriptor().j().get(5);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_descriptor = bVar6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceInformation_fieldAccessorTable = new k0.g(bVar6, new String[]{"DeviceId"});
        q.b bVar7 = (q.b) getDescriptor().j().get(6);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_descriptor = bVar7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceConfiguration_fieldAccessorTable = new k0.g(bVar7, new String[0]);
        q.b bVar8 = (q.b) getDescriptor().j().get(7);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_descriptor = bVar8;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_OverrideAssistant_fieldAccessorTable = new k0.g(bVar8, new String[]{"ErrorCode"});
        q.b bVar9 = (q.b) getDescriptor().j().get(8);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_descriptor = bVar9;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSetup_fieldAccessorTable = new k0.g(bVar9, new String[0]);
        q.b bVar10 = (q.b) getDescriptor().j().get(9);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_descriptor = bVar10;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_CompleteSetup_fieldAccessorTable = new k0.g(bVar10, new String[]{"ErrorCode"});
        q.b bVar11 = (q.b) getDescriptor().j().get(10);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_descriptor = bVar11;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceConfiguration_fieldAccessorTable = new k0.g(bVar11, new String[]{"DeviceConfiguration"});
        q.b bVar12 = (q.b) getDescriptor().j().get(11);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_descriptor = bVar12;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateDeviceInformation_fieldAccessorTable = new k0.g(bVar12, new String[]{"Name", "DeviceId"});
        q.b bVar13 = (q.b) getDescriptor().j().get(12);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_descriptor = bVar13;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifyDeviceInformation_fieldAccessorTable = new k0.g(bVar13, new String[]{"DeviceInformation"});
        q.b bVar14 = (q.b) getDescriptor().j().get(13);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_descriptor = bVar14;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_DeviceFeatures_fieldAccessorTable = new k0.g(bVar14, new String[]{"Features", "DeviceAttributes", "FeatureProperties"});
        q.b bVar15 = (q.b) getDescriptor().j().get(14);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_descriptor = bVar15;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetDeviceFeatures_fieldAccessorTable = new k0.g(bVar15, new String[0]);
        Common.getDescriptor();
    }

    private Device() {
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
