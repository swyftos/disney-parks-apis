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
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public final class Firmware {
    private static q.h descriptor = q.h.q(new String[]{"\n\u000efirmware.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\"S\n\u0011FirmwareComponent\u0012\u000f\n\u0007version\u0018\u0001 \u0001(\r\u0012\f\n\u0004name\u0018\u0002 \u0001(\t\u0012\f\n\u0004size\u0018\u0003 \u0001(\r\u0012\u0011\n\tsignature\u0018\u0004 \u0001(\t\"ê\u0001\n\u0013FirmwareInformation\u0012\u000f\n\u0007version\u0018\u0001 \u0001(\r\u0012\f\n\u0004name\u0018\u0002 \u0001(\t\u0012{\n\ncomponents\u0018\u0003 \u0003(\u000b2g.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.FirmwareComponent\u0012\u000e\n\u0006locale\u0018\u0004 \u0001(\t\u0012\u0014\n\fversion_name\u0018\u0005 \u0001(\t\u0012\u0011\n\tdevice_id\u0018\u0006 \u0001(\r\"7\n\u0019FirmwareUpdatePreferences\u0012\u001a\n\u0012desired_components\u0018\u0001 \u0003(\t\"+\n\u0016GetFirmwareInformation\u0012\u0011\n\tdevice_id\u0018\u0001 \u0001(\r\"\"\n\u0012GetCachedComponent\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\"$\n\u0014ResetCachedComponent\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\"{\n\u0016UpdateComponentSegment\u0012\u0016\n\u000ecomponent_name\u0018\u0001 \u0001(\t\u0012\u0018\n\u0010component_offset\u0018\u0002 \u0001(\r\u0012\u0014\n\fsegment_size\u0018\u0003 \u0001(\r\u0012\u0019\n\u0011segment_signature\u0018\u0004 \u0001(\t\"³\u0001\n\rApplyFirmware\u0012\u0087\u0001\n\u0014firmware_information\u0018\u0001 \u0001(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.FirmwareInformation\u0012\u0018\n\u0010restart_required\u0018\u0002 \u0001(\b\"º\u0001\n\u001cGetFirmwareUpdatePreferences\u0012\u0087\u0001\n\u0014firmware_information\u0018\u0001 \u0001(\u000b2i.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.FirmwareInformation\u0012\u0010\n\bmetadata\u0018\u0002 \u0001(\fb\u0006proto3"}, new q.h[0]);
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_fieldAccessorTable;
    private static final q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_fieldAccessorTable;

    public static final class ApplyFirmware extends k0 implements ApplyFirmwareOrBuilder {
        public static final int FIRMWARE_INFORMATION_FIELD_NUMBER = 1;
        public static final int RESTART_REQUIRED_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private FirmwareInformation firmwareInformation_;
        private byte memoizedIsInitialized;
        private boolean restartRequired_;
        private static final ApplyFirmware DEFAULT_INSTANCE = new ApplyFirmware();
        private static final y1<ApplyFirmware> PARSER = new a();

        class a extends com.google.protobuf.c<ApplyFirmware> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public ApplyFirmware j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = ApplyFirmware.newBuilder();
                try {
                    builderNewBuilder.m3846mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3825buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3825buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3825buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3825buildPartial());
                }
            }
        }

        public static ApplyFirmware getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3819toBuilder();
        }

        public static ApplyFirmware parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static ApplyFirmware parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ApplyFirmware) PARSER.i(byteBuffer);
        }

        public static y1<ApplyFirmware> parser() {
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
            if (!(obj instanceof ApplyFirmware)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            ApplyFirmware applyFirmware = (ApplyFirmware) obj;
            if (hasFirmwareInformation() != applyFirmware.hasFirmwareInformation()) {
                return false;
            }
            return (!hasFirmwareInformation() || getFirmwareInformation().equals(applyFirmware.getFirmwareInformation())) && getRestartRequired() == applyFirmware.getRestartRequired() && getUnknownFields().equals(applyFirmware.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
        public FirmwareInformation getFirmwareInformation() {
            FirmwareInformation firmwareInformation = this.firmwareInformation_;
            return firmwareInformation == null ? FirmwareInformation.getDefaultInstance() : firmwareInformation;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
        public FirmwareInformationOrBuilder getFirmwareInformationOrBuilder() {
            return getFirmwareInformation();
        }

        public y1<ApplyFirmware> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
        public boolean getRestartRequired() {
            return this.restartRequired_;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = this.firmwareInformation_ != null ? m.G(1, getFirmwareInformation()) : 0;
            boolean z = this.restartRequired_;
            if (z) {
                iG += m.e(2, z);
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
        public boolean hasFirmwareInformation() {
            return this.firmwareInformation_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasFirmwareInformation()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getFirmwareInformation().hashCode();
            }
            int iC = (((((iHashCode * 37) + 2) * 53) + m0.c(getRestartRequired())) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iC;
            return iC;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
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
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_fieldAccessorTable.d(ApplyFirmware.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.firmwareInformation_ != null) {
                mVar.J0(1, getFirmwareInformation());
            }
            boolean z = this.restartRequired_;
            if (z) {
                mVar.l0(2, z);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new ApplyFirmware();
        }

        public static final class Builder extends k0.b<Builder> implements ApplyFirmwareOrBuilder {
            private l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> firmwareInformationBuilder_;
            private FirmwareInformation firmwareInformation_;
            private boolean restartRequired_;

            private l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> C() {
                if (this.firmwareInformationBuilder_ == null) {
                    this.firmwareInformationBuilder_ = new l2<>(getFirmwareInformation(), p(), w());
                    this.firmwareInformation_ = null;
                }
                return this.firmwareInformationBuilder_;
            }

            public static final q.b getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_descriptor;
            }

            public Builder clearFirmwareInformation() {
                if (this.firmwareInformationBuilder_ == null) {
                    this.firmwareInformation_ = null;
                    z();
                    return this;
                }
                this.firmwareInformation_ = null;
                this.firmwareInformationBuilder_ = null;
                return this;
            }

            public Builder clearRestartRequired() {
                this.restartRequired_ = false;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
            public q.b getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
            public FirmwareInformation getFirmwareInformation() {
                l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                FirmwareInformation firmwareInformation = this.firmwareInformation_;
                return firmwareInformation == null ? FirmwareInformation.getDefaultInstance() : firmwareInformation;
            }

            public FirmwareInformation.Builder getFirmwareInformationBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
            public FirmwareInformationOrBuilder getFirmwareInformationOrBuilder() {
                l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var != null) {
                    return (FirmwareInformationOrBuilder) l2Var.g();
                }
                FirmwareInformation firmwareInformation = this.firmwareInformation_;
                return firmwareInformation == null ? FirmwareInformation.getDefaultInstance() : firmwareInformation;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
            public boolean getRestartRequired() {
                return this.restartRequired_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
            public boolean hasFirmwareInformation() {
                return (this.firmwareInformationBuilder_ == null && this.firmwareInformation_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeFirmwareInformation(FirmwareInformation firmwareInformation) {
                l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var != null) {
                    l2Var.h(firmwareInformation);
                    return this;
                }
                FirmwareInformation firmwareInformation2 = this.firmwareInformation_;
                if (firmwareInformation2 != null) {
                    this.firmwareInformation_ = FirmwareInformation.newBuilder(firmwareInformation2).mergeFrom(firmwareInformation).m3909buildPartial();
                } else {
                    this.firmwareInformation_ = firmwareInformation;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_fieldAccessorTable.d(ApplyFirmware.class, Builder.class);
            }

            public Builder setFirmwareInformation(FirmwareInformation firmwareInformation) {
                l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var != null) {
                    l2Var.j(firmwareInformation);
                    return this;
                }
                firmwareInformation.getClass();
                this.firmwareInformation_ = firmwareInformation;
                z();
                return this;
            }

            public Builder setRestartRequired(boolean z) {
                this.restartRequired_ = z;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3821addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ApplyFirmware m3823build() throws v2 {
                ApplyFirmware applyFirmwareM3825buildPartial = m3825buildPartial();
                if (applyFirmwareM3825buildPartial.isInitialized()) {
                    return applyFirmwareM3825buildPartial;
                }
                throw com.google.protobuf.a.a.k(applyFirmwareM3825buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ApplyFirmware m3825buildPartial() {
                ApplyFirmware applyFirmware = new ApplyFirmware(this);
                l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var == null) {
                    applyFirmware.firmwareInformation_ = this.firmwareInformation_;
                } else {
                    applyFirmware.firmwareInformation_ = l2Var.b();
                }
                applyFirmware.restartRequired_ = this.restartRequired_;
                y();
                return applyFirmware;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3831clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ApplyFirmware mo3815getDefaultInstanceForType() {
                return ApplyFirmware.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3851setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3853setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3855setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3834clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3849mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3829clear() {
                super.clear();
                if (this.firmwareInformationBuilder_ == null) {
                    this.firmwareInformation_ = null;
                } else {
                    this.firmwareInformation_ = null;
                    this.firmwareInformationBuilder_ = null;
                }
                this.restartRequired_ = false;
                return this;
            }

            public Builder setFirmwareInformation(FirmwareInformation.Builder builder) {
                l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var == null) {
                    this.firmwareInformation_ = builder.m3907build();
                    z();
                    return this;
                }
                l2Var.j(builder.m3907build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3840clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3844mergeFrom(h1 h1Var) {
                if (h1Var instanceof ApplyFirmware) {
                    return mergeFrom((ApplyFirmware) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(ApplyFirmware applyFirmware) {
                if (applyFirmware == ApplyFirmware.getDefaultInstance()) {
                    return this;
                }
                if (applyFirmware.hasFirmwareInformation()) {
                    mergeFirmwareInformation(applyFirmware.getFirmwareInformation());
                }
                if (applyFirmware.getRestartRequired()) {
                    setRestartRequired(applyFirmware.getRestartRequired());
                }
                m3849mergeUnknownFields(applyFirmware.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3846mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    kVar.C(C().e(), zVar);
                                } else if (iL != 16) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.restartRequired_ = kVar.r();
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

        private ApplyFirmware(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(ApplyFirmware applyFirmware) {
            return DEFAULT_INSTANCE.m3819toBuilder().mergeFrom(applyFirmware);
        }

        public static ApplyFirmware parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ApplyFirmware) PARSER.l(byteBuffer, zVar);
        }

        public static ApplyFirmware parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static ApplyFirmware parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ApplyFirmware) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ApplyFirmwareOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ApplyFirmware mo3815getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3817newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3819toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private ApplyFirmware() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ApplyFirmware parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (ApplyFirmware) PARSER.b(jVar, zVar);
        }

        public static ApplyFirmware parseFrom(byte[] bArr) throws n0 {
            return (ApplyFirmware) PARSER.a(bArr);
        }

        public static ApplyFirmware parseFrom(byte[] bArr, z zVar) throws n0 {
            return (ApplyFirmware) PARSER.m(bArr, zVar);
        }

        public static ApplyFirmware parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static ApplyFirmware parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static ApplyFirmware parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static ApplyFirmware parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ApplyFirmwareOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3815getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3815getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        FirmwareInformation getFirmwareInformation();

        FirmwareInformationOrBuilder getFirmwareInformationOrBuilder();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        boolean getRestartRequired();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        boolean hasFirmwareInformation();

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class FirmwareComponent extends k0 implements FirmwareComponentOrBuilder {
        public static final int NAME_FIELD_NUMBER = 2;
        public static final int SIGNATURE_FIELD_NUMBER = 4;
        public static final int SIZE_FIELD_NUMBER = 3;
        public static final int VERSION_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private volatile Object signature_;
        private int size_;
        private int version_;
        private static final FirmwareComponent DEFAULT_INSTANCE = new FirmwareComponent();
        private static final y1<FirmwareComponent> PARSER = new a();

        class a extends com.google.protobuf.c<FirmwareComponent> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public FirmwareComponent j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = FirmwareComponent.newBuilder();
                try {
                    builderNewBuilder.m3888mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3867buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3867buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3867buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3867buildPartial());
                }
            }
        }

        public static FirmwareComponent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3861toBuilder();
        }

        public static FirmwareComponent parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static FirmwareComponent parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (FirmwareComponent) PARSER.i(byteBuffer);
        }

        public static y1<FirmwareComponent> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof FirmwareComponent)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            FirmwareComponent firmwareComponent = (FirmwareComponent) obj;
            return getVersion() == firmwareComponent.getVersion() && getName().equals(firmwareComponent.getName()) && getSize() == firmwareComponent.getSize() && getSignature().equals(firmwareComponent.getSignature()) && getUnknownFields().equals(firmwareComponent.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.name_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        public com.google.protobuf.j getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.name_ = jVarQ;
            return jVarQ;
        }

        public y1<FirmwareComponent> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.version_;
            int iX = i2 != 0 ? m.X(1, i2) : 0;
            if (!k0.v(this.name_)) {
                iX += k0.l(2, this.name_);
            }
            int i3 = this.size_;
            if (i3 != 0) {
                iX += m.X(3, i3);
            }
            if (!k0.v(this.signature_)) {
                iX += k0.l(4, this.signature_);
            }
            int serializedSize = iX + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        public String getSignature() {
            Object obj = this.signature_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.signature_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        public com.google.protobuf.j getSignatureBytes() {
            Object obj = this.signature_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.signature_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        public int getSize() {
            return this.size_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        public int getVersion() {
            return this.version_;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getVersion()) * 37) + 2) * 53) + getName().hashCode()) * 37) + 3) * 53) + getSize()) * 37) + 4) * 53) + getSignature().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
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
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_fieldAccessorTable.d(FirmwareComponent.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.version_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            if (!k0.v(this.name_)) {
                k0.J(mVar, 2, this.name_);
            }
            int i2 = this.size_;
            if (i2 != 0) {
                mVar.Z0(3, i2);
            }
            if (!k0.v(this.signature_)) {
                k0.J(mVar, 4, this.signature_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new FirmwareComponent();
        }

        public static final class Builder extends k0.b<Builder> implements FirmwareComponentOrBuilder {
            private Object name_;
            private Object signature_;
            private int size_;
            private int version_;

            public static final q.b getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_descriptor;
            }

            public Builder clearName() {
                this.name_ = FirmwareComponent.getDefaultInstance().getName();
                z();
                return this;
            }

            public Builder clearSignature() {
                this.signature_ = FirmwareComponent.getDefaultInstance().getSignature();
                z();
                return this;
            }

            public Builder clearSize() {
                this.size_ = 0;
                z();
                return this;
            }

            public Builder clearVersion() {
                this.version_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            public q.b getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.name_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            public com.google.protobuf.j getNameBytes() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.name_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            public String getSignature() {
                Object obj = this.signature_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.signature_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            public com.google.protobuf.j getSignatureBytes() {
                Object obj = this.signature_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.signature_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            public int getSize() {
                return this.size_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            public int getVersion() {
                return this.version_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_fieldAccessorTable.d(FirmwareComponent.class, Builder.class);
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

            public Builder setSignature(String str) {
                str.getClass();
                this.signature_ = str;
                z();
                return this;
            }

            public Builder setSignatureBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.signature_ = jVar;
                z();
                return this;
            }

            public Builder setSize(int i) {
                this.size_ = i;
                z();
                return this;
            }

            public Builder setVersion(int i) {
                this.version_ = i;
                z();
                return this;
            }

            private Builder() {
                this.name_ = StringUtils.EMPTY;
                this.signature_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3863addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareComponent m3865build() throws v2 {
                FirmwareComponent firmwareComponentM3867buildPartial = m3867buildPartial();
                if (firmwareComponentM3867buildPartial.isInitialized()) {
                    return firmwareComponentM3867buildPartial;
                }
                throw com.google.protobuf.a.a.k(firmwareComponentM3867buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareComponent m3867buildPartial() {
                FirmwareComponent firmwareComponent = new FirmwareComponent(this);
                firmwareComponent.version_ = this.version_;
                firmwareComponent.name_ = this.name_;
                firmwareComponent.size_ = this.size_;
                firmwareComponent.signature_ = this.signature_;
                y();
                return firmwareComponent;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3873clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareComponent mo3857getDefaultInstanceForType() {
                return FirmwareComponent.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3893setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3895setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3897setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3876clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3891mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3871clear() {
                super.clear();
                this.version_ = 0;
                this.name_ = StringUtils.EMPTY;
                this.size_ = 0;
                this.signature_ = StringUtils.EMPTY;
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.name_ = StringUtils.EMPTY;
                this.signature_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3882clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3886mergeFrom(h1 h1Var) {
                if (h1Var instanceof FirmwareComponent) {
                    return mergeFrom((FirmwareComponent) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(FirmwareComponent firmwareComponent) {
                if (firmwareComponent == FirmwareComponent.getDefaultInstance()) {
                    return this;
                }
                if (firmwareComponent.getVersion() != 0) {
                    setVersion(firmwareComponent.getVersion());
                }
                if (!firmwareComponent.getName().isEmpty()) {
                    this.name_ = firmwareComponent.name_;
                    z();
                }
                if (firmwareComponent.getSize() != 0) {
                    setSize(firmwareComponent.getSize());
                }
                if (!firmwareComponent.getSignature().isEmpty()) {
                    this.signature_ = firmwareComponent.signature_;
                    z();
                }
                m3891mergeUnknownFields(firmwareComponent.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3888mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.version_ = kVar.M();
                                } else if (iL == 18) {
                                    this.name_ = kVar.K();
                                } else if (iL == 24) {
                                    this.size_ = kVar.M();
                                } else if (iL != 34) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.signature_ = kVar.K();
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

        private FirmwareComponent(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(FirmwareComponent firmwareComponent) {
            return DEFAULT_INSTANCE.m3861toBuilder().mergeFrom(firmwareComponent);
        }

        public static FirmwareComponent parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (FirmwareComponent) PARSER.l(byteBuffer, zVar);
        }

        public static FirmwareComponent parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static FirmwareComponent parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (FirmwareComponent) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareComponentOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public FirmwareComponent mo3857getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3859newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3861toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private FirmwareComponent() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = StringUtils.EMPTY;
            this.signature_ = StringUtils.EMPTY;
        }

        public static FirmwareComponent parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (FirmwareComponent) PARSER.b(jVar, zVar);
        }

        public static FirmwareComponent parseFrom(byte[] bArr) throws n0 {
            return (FirmwareComponent) PARSER.a(bArr);
        }

        public static FirmwareComponent parseFrom(byte[] bArr, z zVar) throws n0 {
            return (FirmwareComponent) PARSER.m(bArr, zVar);
        }

        public static FirmwareComponent parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static FirmwareComponent parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static FirmwareComponent parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static FirmwareComponent parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface FirmwareComponentOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3857getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3857getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        String getName();

        com.google.protobuf.j getNameBytes();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        String getSignature();

        com.google.protobuf.j getSignatureBytes();

        int getSize();

        /* synthetic */ x2 getUnknownFields();

        int getVersion();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class FirmwareInformation extends k0 implements FirmwareInformationOrBuilder {
        public static final int COMPONENTS_FIELD_NUMBER = 3;
        public static final int DEVICE_ID_FIELD_NUMBER = 6;
        public static final int LOCALE_FIELD_NUMBER = 4;
        public static final int NAME_FIELD_NUMBER = 2;
        public static final int VERSION_FIELD_NUMBER = 1;
        public static final int VERSION_NAME_FIELD_NUMBER = 5;
        private static final long serialVersionUID = 0;
        private List<FirmwareComponent> components_;
        private int deviceId_;
        private volatile Object locale_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private volatile Object versionName_;
        private int version_;
        private static final FirmwareInformation DEFAULT_INSTANCE = new FirmwareInformation();
        private static final y1<FirmwareInformation> PARSER = new a();

        class a extends com.google.protobuf.c<FirmwareInformation> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public FirmwareInformation j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = FirmwareInformation.newBuilder();
                try {
                    builderNewBuilder.m3930mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3909buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3909buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3909buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3909buildPartial());
                }
            }
        }

        public static FirmwareInformation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3903toBuilder();
        }

        public static FirmwareInformation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static FirmwareInformation parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (FirmwareInformation) PARSER.i(byteBuffer);
        }

        public static y1<FirmwareInformation> parser() {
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
            if (!(obj instanceof FirmwareInformation)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            FirmwareInformation firmwareInformation = (FirmwareInformation) obj;
            return getVersion() == firmwareInformation.getVersion() && getName().equals(firmwareInformation.getName()) && getComponentsList().equals(firmwareInformation.getComponentsList()) && getLocale().equals(firmwareInformation.getLocale()) && getVersionName().equals(firmwareInformation.getVersionName()) && getDeviceId() == firmwareInformation.getDeviceId() && getUnknownFields().equals(firmwareInformation.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public FirmwareComponent getComponents(int i) {
            return this.components_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public int getComponentsCount() {
            return this.components_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public List<FirmwareComponent> getComponentsList() {
            return this.components_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public FirmwareComponentOrBuilder getComponentsOrBuilder(int i) {
            return this.components_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public List<? extends FirmwareComponentOrBuilder> getComponentsOrBuilderList() {
            return this.components_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public int getDeviceId() {
            return this.deviceId_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public String getLocale() {
            Object obj = this.locale_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.locale_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public com.google.protobuf.j getLocaleBytes() {
            Object obj = this.locale_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.locale_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.name_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public com.google.protobuf.j getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.name_ = jVarQ;
            return jVarQ;
        }

        public y1<FirmwareInformation> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.version_;
            int iX = i2 != 0 ? m.X(1, i2) : 0;
            if (!k0.v(this.name_)) {
                iX += k0.l(2, this.name_);
            }
            for (int i3 = 0; i3 < this.components_.size(); i3++) {
                iX += m.G(3, this.components_.get(i3));
            }
            if (!k0.v(this.locale_)) {
                iX += k0.l(4, this.locale_);
            }
            if (!k0.v(this.versionName_)) {
                iX += k0.l(5, this.versionName_);
            }
            int i4 = this.deviceId_;
            if (i4 != 0) {
                iX += m.X(6, i4);
            }
            int serializedSize = iX + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public int getVersion() {
            return this.version_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public String getVersionName() {
            Object obj = this.versionName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.versionName_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        public com.google.protobuf.j getVersionNameBytes() {
            Object obj = this.versionName_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.versionName_ = jVarQ;
            return jVarQ;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getVersion()) * 37) + 2) * 53) + getName().hashCode();
            if (getComponentsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + getComponentsList().hashCode();
            }
            int iHashCode2 = (((((((((((((iHashCode * 37) + 4) * 53) + getLocale().hashCode()) * 37) + 5) * 53) + getVersionName().hashCode()) * 37) + 6) * 53) + getDeviceId()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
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
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_fieldAccessorTable.d(FirmwareInformation.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.version_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            if (!k0.v(this.name_)) {
                k0.J(mVar, 2, this.name_);
            }
            for (int i2 = 0; i2 < this.components_.size(); i2++) {
                mVar.J0(3, this.components_.get(i2));
            }
            if (!k0.v(this.locale_)) {
                k0.J(mVar, 4, this.locale_);
            }
            if (!k0.v(this.versionName_)) {
                k0.J(mVar, 5, this.versionName_);
            }
            int i3 = this.deviceId_;
            if (i3 != 0) {
                mVar.Z0(6, i3);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new FirmwareInformation();
        }

        public static final class Builder extends k0.b<Builder> implements FirmwareInformationOrBuilder {
            private int bitField0_;
            private g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> componentsBuilder_;
            private List<FirmwareComponent> components_;
            private int deviceId_;
            private Object locale_;
            private Object name_;
            private Object versionName_;
            private int version_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.components_ = new ArrayList(this.components_);
                    this.bitField0_ |= 1;
                }
            }

            private g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> E() {
                if (this.componentsBuilder_ == null) {
                    this.componentsBuilder_ = new g2<>(this.components_, (this.bitField0_ & 1) != 0, p(), w());
                    this.components_ = null;
                }
                return this.componentsBuilder_;
            }

            public static final q.b getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_descriptor;
            }

            public Builder addAllComponents(Iterable<? extends FirmwareComponent> iterable) {
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                if (g2Var != null) {
                    g2Var.b(iterable);
                    return this;
                }
                C();
                com.google.protobuf.b.a.a(iterable, this.components_);
                z();
                return this;
            }

            public Builder addComponents(FirmwareComponent firmwareComponent) {
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                if (g2Var != null) {
                    g2Var.f(firmwareComponent);
                    return this;
                }
                firmwareComponent.getClass();
                C();
                this.components_.add(firmwareComponent);
                z();
                return this;
            }

            public FirmwareComponent.Builder addComponentsBuilder() {
                return E().d(FirmwareComponent.getDefaultInstance());
            }

            public Builder clearComponents() {
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                if (g2Var != null) {
                    g2Var.h();
                    return this;
                }
                this.components_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            public Builder clearDeviceId() {
                this.deviceId_ = 0;
                z();
                return this;
            }

            public Builder clearLocale() {
                this.locale_ = FirmwareInformation.getDefaultInstance().getLocale();
                z();
                return this;
            }

            public Builder clearName() {
                this.name_ = FirmwareInformation.getDefaultInstance().getName();
                z();
                return this;
            }

            public Builder clearVersion() {
                this.version_ = 0;
                z();
                return this;
            }

            public Builder clearVersionName() {
                this.versionName_ = FirmwareInformation.getDefaultInstance().getVersionName();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public FirmwareComponent getComponents(int i) {
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                return g2Var == null ? this.components_.get(i) : g2Var.o(i);
            }

            public FirmwareComponent.Builder getComponentsBuilder(int i) {
                return E().l(i);
            }

            public List<FirmwareComponent.Builder> getComponentsBuilderList() {
                return E().m();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public int getComponentsCount() {
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                return g2Var == null ? this.components_.size() : g2Var.n();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public List<FirmwareComponent> getComponentsList() {
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                return g2Var == null ? Collections.unmodifiableList(this.components_) : g2Var.q();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public FirmwareComponentOrBuilder getComponentsOrBuilder(int i) {
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                return g2Var == null ? this.components_.get(i) : (FirmwareComponentOrBuilder) g2Var.r(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public List<? extends FirmwareComponentOrBuilder> getComponentsOrBuilderList() {
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.components_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public q.b getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public int getDeviceId() {
                return this.deviceId_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public String getLocale() {
                Object obj = this.locale_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.locale_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public com.google.protobuf.j getLocaleBytes() {
                Object obj = this.locale_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.locale_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.name_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public com.google.protobuf.j getNameBytes() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.name_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public int getVersion() {
                return this.version_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public String getVersionName() {
                Object obj = this.versionName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.versionName_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public com.google.protobuf.j getVersionNameBytes() {
                Object obj = this.versionName_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.versionName_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_fieldAccessorTable.d(FirmwareInformation.class, Builder.class);
            }

            public Builder removeComponents(int i) {
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                if (g2Var != null) {
                    g2Var.w(i);
                    return this;
                }
                C();
                this.components_.remove(i);
                z();
                return this;
            }

            public Builder setComponents(int i, FirmwareComponent firmwareComponent) {
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                if (g2Var != null) {
                    g2Var.x(i, firmwareComponent);
                    return this;
                }
                firmwareComponent.getClass();
                C();
                this.components_.set(i, firmwareComponent);
                z();
                return this;
            }

            public Builder setDeviceId(int i) {
                this.deviceId_ = i;
                z();
                return this;
            }

            public Builder setLocale(String str) {
                str.getClass();
                this.locale_ = str;
                z();
                return this;
            }

            public Builder setLocaleBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.locale_ = jVar;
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

            public Builder setVersion(int i) {
                this.version_ = i;
                z();
                return this;
            }

            public Builder setVersionName(String str) {
                str.getClass();
                this.versionName_ = str;
                z();
                return this;
            }

            public Builder setVersionNameBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.versionName_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.name_ = StringUtils.EMPTY;
                this.components_ = Collections.EMPTY_LIST;
                this.locale_ = StringUtils.EMPTY;
                this.versionName_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3905addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareInformation m3907build() throws v2 {
                FirmwareInformation firmwareInformationM3909buildPartial = m3909buildPartial();
                if (firmwareInformationM3909buildPartial.isInitialized()) {
                    return firmwareInformationM3909buildPartial;
                }
                throw com.google.protobuf.a.a.k(firmwareInformationM3909buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareInformation m3909buildPartial() {
                FirmwareInformation firmwareInformation = new FirmwareInformation(this);
                firmwareInformation.version_ = this.version_;
                firmwareInformation.name_ = this.name_;
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                if (g2Var == null) {
                    if ((this.bitField0_ & 1) != 0) {
                        this.components_ = Collections.unmodifiableList(this.components_);
                        this.bitField0_ &= -2;
                    }
                    firmwareInformation.components_ = this.components_;
                } else {
                    firmwareInformation.components_ = g2Var.g();
                }
                firmwareInformation.locale_ = this.locale_;
                firmwareInformation.versionName_ = this.versionName_;
                firmwareInformation.deviceId_ = this.deviceId_;
                y();
                return firmwareInformation;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3915clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareInformation mo3899getDefaultInstanceForType() {
                return FirmwareInformation.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3935setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3937setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3939setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            public FirmwareComponent.Builder addComponentsBuilder(int i) {
                return E().c(i, FirmwareComponent.getDefaultInstance());
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3918clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3933mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3913clear() {
                super.clear();
                this.version_ = 0;
                this.name_ = StringUtils.EMPTY;
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                if (g2Var == null) {
                    this.components_ = Collections.EMPTY_LIST;
                } else {
                    this.components_ = null;
                    g2Var.h();
                }
                this.bitField0_ &= -2;
                this.locale_ = StringUtils.EMPTY;
                this.versionName_ = StringUtils.EMPTY;
                this.deviceId_ = 0;
                return this;
            }

            public Builder addComponents(int i, FirmwareComponent firmwareComponent) {
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                if (g2Var == null) {
                    firmwareComponent.getClass();
                    C();
                    this.components_.add(i, firmwareComponent);
                    z();
                    return this;
                }
                g2Var.e(i, firmwareComponent);
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3924clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3928mergeFrom(h1 h1Var) {
                if (h1Var instanceof FirmwareInformation) {
                    return mergeFrom((FirmwareInformation) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder setComponents(int i, FirmwareComponent.Builder builder) {
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                if (g2Var == null) {
                    C();
                    this.components_.set(i, builder.m3865build());
                    z();
                    return this;
                }
                g2Var.x(i, builder.m3865build());
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.name_ = StringUtils.EMPTY;
                this.components_ = Collections.EMPTY_LIST;
                this.locale_ = StringUtils.EMPTY;
                this.versionName_ = StringUtils.EMPTY;
            }

            public Builder mergeFrom(FirmwareInformation firmwareInformation) {
                if (firmwareInformation == FirmwareInformation.getDefaultInstance()) {
                    return this;
                }
                if (firmwareInformation.getVersion() != 0) {
                    setVersion(firmwareInformation.getVersion());
                }
                if (!firmwareInformation.getName().isEmpty()) {
                    this.name_ = firmwareInformation.name_;
                    z();
                }
                if (this.componentsBuilder_ == null) {
                    if (!firmwareInformation.components_.isEmpty()) {
                        if (this.components_.isEmpty()) {
                            this.components_ = firmwareInformation.components_;
                            this.bitField0_ &= -2;
                        } else {
                            C();
                            this.components_.addAll(firmwareInformation.components_);
                        }
                        z();
                    }
                } else if (!firmwareInformation.components_.isEmpty()) {
                    if (this.componentsBuilder_.u()) {
                        this.componentsBuilder_.i();
                        this.componentsBuilder_ = null;
                        this.components_ = firmwareInformation.components_;
                        this.bitField0_ &= -2;
                        this.componentsBuilder_ = k0.alwaysUseFieldBuilders ? E() : null;
                    } else {
                        this.componentsBuilder_.b(firmwareInformation.components_);
                    }
                }
                if (!firmwareInformation.getLocale().isEmpty()) {
                    this.locale_ = firmwareInformation.locale_;
                    z();
                }
                if (!firmwareInformation.getVersionName().isEmpty()) {
                    this.versionName_ = firmwareInformation.versionName_;
                    z();
                }
                if (firmwareInformation.getDeviceId() != 0) {
                    setDeviceId(firmwareInformation.getDeviceId());
                }
                m3933mergeUnknownFields(firmwareInformation.getUnknownFields());
                z();
                return this;
            }

            public Builder addComponents(FirmwareComponent.Builder builder) {
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                if (g2Var == null) {
                    C();
                    this.components_.add(builder.m3865build());
                    z();
                    return this;
                }
                g2Var.f(builder.m3865build());
                return this;
            }

            public Builder addComponents(int i, FirmwareComponent.Builder builder) {
                g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                if (g2Var == null) {
                    C();
                    this.components_.add(i, builder.m3865build());
                    z();
                    return this;
                }
                g2Var.e(i, builder.m3865build());
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3930mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.version_ = kVar.M();
                                } else if (iL == 18) {
                                    this.name_ = kVar.K();
                                } else if (iL == 26) {
                                    FirmwareComponent firmwareComponentB = kVar.B(FirmwareComponent.parser(), zVar);
                                    g2<FirmwareComponent, FirmwareComponent.Builder, FirmwareComponentOrBuilder> g2Var = this.componentsBuilder_;
                                    if (g2Var == null) {
                                        C();
                                        this.components_.add(firmwareComponentB);
                                    } else {
                                        g2Var.f(firmwareComponentB);
                                    }
                                } else if (iL == 34) {
                                    this.locale_ = kVar.K();
                                } else if (iL == 42) {
                                    this.versionName_ = kVar.K();
                                } else if (iL != 48) {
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

        private FirmwareInformation(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(FirmwareInformation firmwareInformation) {
            return DEFAULT_INSTANCE.m3903toBuilder().mergeFrom(firmwareInformation);
        }

        public static FirmwareInformation parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (FirmwareInformation) PARSER.l(byteBuffer, zVar);
        }

        public static FirmwareInformation parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static FirmwareInformation parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (FirmwareInformation) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareInformationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public FirmwareInformation mo3899getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3901newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3903toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private FirmwareInformation() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = StringUtils.EMPTY;
            this.components_ = Collections.EMPTY_LIST;
            this.locale_ = StringUtils.EMPTY;
            this.versionName_ = StringUtils.EMPTY;
        }

        public static FirmwareInformation parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (FirmwareInformation) PARSER.b(jVar, zVar);
        }

        public static FirmwareInformation parseFrom(byte[] bArr) throws n0 {
            return (FirmwareInformation) PARSER.a(bArr);
        }

        public static FirmwareInformation parseFrom(byte[] bArr, z zVar) throws n0 {
            return (FirmwareInformation) PARSER.m(bArr, zVar);
        }

        public static FirmwareInformation parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static FirmwareInformation parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static FirmwareInformation parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static FirmwareInformation parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface FirmwareInformationOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        FirmwareComponent getComponents(int i);

        int getComponentsCount();

        List<FirmwareComponent> getComponentsList();

        FirmwareComponentOrBuilder getComponentsOrBuilder(int i);

        List<? extends FirmwareComponentOrBuilder> getComponentsOrBuilderList();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3899getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3899getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        int getDeviceId();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        String getLocale();

        com.google.protobuf.j getLocaleBytes();

        String getName();

        com.google.protobuf.j getNameBytes();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        int getVersion();

        String getVersionName();

        com.google.protobuf.j getVersionNameBytes();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class FirmwareUpdatePreferences extends k0 implements FirmwareUpdatePreferencesOrBuilder {
        public static final int DESIRED_COMPONENTS_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private u0 desiredComponents_;
        private byte memoizedIsInitialized;
        private static final FirmwareUpdatePreferences DEFAULT_INSTANCE = new FirmwareUpdatePreferences();
        private static final y1<FirmwareUpdatePreferences> PARSER = new a();

        public static final class Builder extends k0.b<Builder> implements FirmwareUpdatePreferencesOrBuilder {
            private int bitField0_;
            private u0 desiredComponents_;

            private void C() {
                if ((this.bitField0_ & 1) == 0) {
                    this.desiredComponents_ = new t0(this.desiredComponents_);
                    this.bitField0_ |= 1;
                }
            }

            public static final q.b getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_descriptor;
            }

            public Builder addAllDesiredComponents(Iterable<String> iterable) {
                C();
                com.google.protobuf.b.a.a(iterable, this.desiredComponents_);
                z();
                return this;
            }

            public Builder addDesiredComponents(String str) {
                str.getClass();
                C();
                this.desiredComponents_.add(str);
                z();
                return this;
            }

            public Builder addDesiredComponentsBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                C();
                this.desiredComponents_.w(jVar);
                z();
                return this;
            }

            public Builder clearDesiredComponents() {
                this.desiredComponents_ = t0.d;
                this.bitField0_ &= -2;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
            public q.b getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
            public String getDesiredComponents(int i) {
                return (String) this.desiredComponents_.get(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
            public com.google.protobuf.j getDesiredComponentsBytes(int i) {
                return this.desiredComponents_.getByteString(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
            public int getDesiredComponentsCount() {
                return this.desiredComponents_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_fieldAccessorTable.d(FirmwareUpdatePreferences.class, Builder.class);
            }

            public Builder setDesiredComponents(int i, String str) {
                str.getClass();
                C();
                this.desiredComponents_.set(i, str);
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
            /* JADX INFO: renamed from: getDesiredComponentsList, reason: merged with bridge method [inline-methods] */
            public d2 mo3942getDesiredComponentsList() {
                return this.desiredComponents_.getUnmodifiableView();
            }

            private Builder() {
                this.desiredComponents_ = t0.d;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3948addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareUpdatePreferences m3950build() throws v2 {
                FirmwareUpdatePreferences firmwareUpdatePreferencesM3952buildPartial = m3952buildPartial();
                if (firmwareUpdatePreferencesM3952buildPartial.isInitialized()) {
                    return firmwareUpdatePreferencesM3952buildPartial;
                }
                throw com.google.protobuf.a.a.k(firmwareUpdatePreferencesM3952buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareUpdatePreferences m3952buildPartial() {
                FirmwareUpdatePreferences firmwareUpdatePreferences = new FirmwareUpdatePreferences(this);
                if ((this.bitField0_ & 1) != 0) {
                    this.desiredComponents_ = this.desiredComponents_.getUnmodifiableView();
                    this.bitField0_ &= -2;
                }
                firmwareUpdatePreferences.desiredComponents_ = this.desiredComponents_;
                y();
                return firmwareUpdatePreferences;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3958clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public FirmwareUpdatePreferences mo3941getDefaultInstanceForType() {
                return FirmwareUpdatePreferences.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3978setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3980setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3982setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3961clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m3976mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.desiredComponents_ = t0.d;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3956clear() {
                super.clear();
                this.desiredComponents_ = t0.d;
                this.bitField0_ &= -2;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3967clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3971mergeFrom(h1 h1Var) {
                if (h1Var instanceof FirmwareUpdatePreferences) {
                    return mergeFrom((FirmwareUpdatePreferences) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(FirmwareUpdatePreferences firmwareUpdatePreferences) {
                if (firmwareUpdatePreferences == FirmwareUpdatePreferences.getDefaultInstance()) {
                    return this;
                }
                if (!firmwareUpdatePreferences.desiredComponents_.isEmpty()) {
                    if (this.desiredComponents_.isEmpty()) {
                        this.desiredComponents_ = firmwareUpdatePreferences.desiredComponents_;
                        this.bitField0_ &= -2;
                    } else {
                        C();
                        this.desiredComponents_.addAll(firmwareUpdatePreferences.desiredComponents_);
                    }
                    z();
                }
                m3976mergeUnknownFields(firmwareUpdatePreferences.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3973mergeFrom(k kVar, z zVar) throws IOException {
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
                                    String strK = kVar.K();
                                    C();
                                    this.desiredComponents_.add(strK);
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

        class a extends com.google.protobuf.c<FirmwareUpdatePreferences> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public FirmwareUpdatePreferences j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = FirmwareUpdatePreferences.newBuilder();
                try {
                    builderNewBuilder.m3973mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3952buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3952buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3952buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3952buildPartial());
                }
            }
        }

        public static FirmwareUpdatePreferences getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3946toBuilder();
        }

        public static FirmwareUpdatePreferences parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static FirmwareUpdatePreferences parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (FirmwareUpdatePreferences) PARSER.i(byteBuffer);
        }

        public static y1<FirmwareUpdatePreferences> parser() {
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
            if (!(obj instanceof FirmwareUpdatePreferences)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            FirmwareUpdatePreferences firmwareUpdatePreferences = (FirmwareUpdatePreferences) obj;
            return mo3942getDesiredComponentsList().equals(firmwareUpdatePreferences.mo3942getDesiredComponentsList()) && getUnknownFields().equals(firmwareUpdatePreferences.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
        public String getDesiredComponents(int i) {
            return (String) this.desiredComponents_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
        public com.google.protobuf.j getDesiredComponentsBytes(int i) {
            return this.desiredComponents_.getByteString(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
        public int getDesiredComponentsCount() {
            return this.desiredComponents_.size();
        }

        public y1<FirmwareUpdatePreferences> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iM = 0;
            for (int i2 = 0; i2 < this.desiredComponents_.size(); i2++) {
                iM += k0.m(this.desiredComponents_.getRaw(i2));
            }
            int size = iM + mo3942getDesiredComponentsList().size() + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = size;
            return size;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getDesiredComponentsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + mo3942getDesiredComponentsList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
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
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_fieldAccessorTable.d(FirmwareUpdatePreferences.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            for (int i = 0; i < this.desiredComponents_.size(); i++) {
                k0.J(mVar, 1, this.desiredComponents_.getRaw(i));
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new FirmwareUpdatePreferences();
        }

        private FirmwareUpdatePreferences(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(FirmwareUpdatePreferences firmwareUpdatePreferences) {
            return DEFAULT_INSTANCE.m3946toBuilder().mergeFrom(firmwareUpdatePreferences);
        }

        public static FirmwareUpdatePreferences parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (FirmwareUpdatePreferences) PARSER.l(byteBuffer, zVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
        /* JADX INFO: renamed from: getDesiredComponentsList, reason: merged with bridge method [inline-methods] */
        public d2 mo3942getDesiredComponentsList() {
            return this.desiredComponents_;
        }

        public static FirmwareUpdatePreferences parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static FirmwareUpdatePreferences parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (FirmwareUpdatePreferences) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.FirmwareUpdatePreferencesOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public FirmwareUpdatePreferences mo3941getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3944newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3946toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private FirmwareUpdatePreferences() {
            this.memoizedIsInitialized = (byte) -1;
            this.desiredComponents_ = t0.d;
        }

        public static FirmwareUpdatePreferences parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (FirmwareUpdatePreferences) PARSER.b(jVar, zVar);
        }

        public static FirmwareUpdatePreferences parseFrom(byte[] bArr) throws n0 {
            return (FirmwareUpdatePreferences) PARSER.a(bArr);
        }

        public static FirmwareUpdatePreferences parseFrom(byte[] bArr, z zVar) throws n0 {
            return (FirmwareUpdatePreferences) PARSER.m(bArr, zVar);
        }

        public static FirmwareUpdatePreferences parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static FirmwareUpdatePreferences parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static FirmwareUpdatePreferences parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static FirmwareUpdatePreferences parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface FirmwareUpdatePreferencesOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3941getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3941getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        String getDesiredComponents(int i);

        com.google.protobuf.j getDesiredComponentsBytes(int i);

        int getDesiredComponentsCount();

        /* JADX INFO: renamed from: getDesiredComponentsList */
        List<String> mo3942getDesiredComponentsList();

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

    public static final class GetCachedComponent extends k0 implements GetCachedComponentOrBuilder {
        public static final int NAME_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private static final GetCachedComponent DEFAULT_INSTANCE = new GetCachedComponent();
        private static final y1<GetCachedComponent> PARSER = new a();

        class a extends com.google.protobuf.c<GetCachedComponent> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public GetCachedComponent j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = GetCachedComponent.newBuilder();
                try {
                    builderNewBuilder.m4015mergeFrom(kVar, zVar);
                    return builderNewBuilder.m3994buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m3994buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m3994buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m3994buildPartial());
                }
            }
        }

        public static GetCachedComponent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m3988toBuilder();
        }

        public static GetCachedComponent parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static GetCachedComponent parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (GetCachedComponent) PARSER.i(byteBuffer);
        }

        public static y1<GetCachedComponent> parser() {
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
            if (!(obj instanceof GetCachedComponent)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            GetCachedComponent getCachedComponent = (GetCachedComponent) obj;
            return getName().equals(getCachedComponent.getName()) && getUnknownFields().equals(getCachedComponent.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.name_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
        public com.google.protobuf.j getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.name_ = jVarQ;
            return jVarQ;
        }

        public y1<GetCachedComponent> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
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
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_fieldAccessorTable.d(GetCachedComponent.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!k0.v(this.name_)) {
                k0.J(mVar, 1, this.name_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new GetCachedComponent();
        }

        public static final class Builder extends k0.b<Builder> implements GetCachedComponentOrBuilder {
            private Object name_;

            public static final q.b getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_descriptor;
            }

            public Builder clearName() {
                this.name_ = GetCachedComponent.getDefaultInstance().getName();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
            public q.b getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.name_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
            public com.google.protobuf.j getNameBytes() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.name_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_fieldAccessorTable.d(GetCachedComponent.class, Builder.class);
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
            public Builder m3990addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetCachedComponent m3992build() throws v2 {
                GetCachedComponent getCachedComponentM3994buildPartial = m3994buildPartial();
                if (getCachedComponentM3994buildPartial.isInitialized()) {
                    return getCachedComponentM3994buildPartial;
                }
                throw com.google.protobuf.a.a.k(getCachedComponentM3994buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetCachedComponent m3994buildPartial() {
                GetCachedComponent getCachedComponent = new GetCachedComponent(this);
                getCachedComponent.name_ = this.name_;
                y();
                return getCachedComponent;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4000clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetCachedComponent mo3984getDefaultInstanceForType() {
                return GetCachedComponent.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4020setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4022setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4024setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4003clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4018mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.name_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m3998clear() {
                super.clear();
                this.name_ = StringUtils.EMPTY;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4009clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4013mergeFrom(h1 h1Var) {
                if (h1Var instanceof GetCachedComponent) {
                    return mergeFrom((GetCachedComponent) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(GetCachedComponent getCachedComponent) {
                if (getCachedComponent == GetCachedComponent.getDefaultInstance()) {
                    return this;
                }
                if (!getCachedComponent.getName().isEmpty()) {
                    this.name_ = getCachedComponent.name_;
                    z();
                }
                m4018mergeUnknownFields(getCachedComponent.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4015mergeFrom(k kVar, z zVar) throws IOException {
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

        private GetCachedComponent(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(GetCachedComponent getCachedComponent) {
            return DEFAULT_INSTANCE.m3988toBuilder().mergeFrom(getCachedComponent);
        }

        public static GetCachedComponent parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (GetCachedComponent) PARSER.l(byteBuffer, zVar);
        }

        public static GetCachedComponent parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static GetCachedComponent parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (GetCachedComponent) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetCachedComponentOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetCachedComponent mo3984getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3986newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m3988toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private GetCachedComponent() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = StringUtils.EMPTY;
        }

        public static GetCachedComponent parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (GetCachedComponent) PARSER.b(jVar, zVar);
        }

        public static GetCachedComponent parseFrom(byte[] bArr) throws n0 {
            return (GetCachedComponent) PARSER.a(bArr);
        }

        public static GetCachedComponent parseFrom(byte[] bArr, z zVar) throws n0 {
            return (GetCachedComponent) PARSER.m(bArr, zVar);
        }

        public static GetCachedComponent parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static GetCachedComponent parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static GetCachedComponent parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static GetCachedComponent parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface GetCachedComponentOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo3984getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo3984getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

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

    public static final class GetFirmwareInformation extends k0 implements GetFirmwareInformationOrBuilder {
        public static final int DEVICE_ID_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int deviceId_;
        private byte memoizedIsInitialized;
        private static final GetFirmwareInformation DEFAULT_INSTANCE = new GetFirmwareInformation();
        private static final y1<GetFirmwareInformation> PARSER = new a();

        class a extends com.google.protobuf.c<GetFirmwareInformation> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public GetFirmwareInformation j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = GetFirmwareInformation.newBuilder();
                try {
                    builderNewBuilder.m4057mergeFrom(kVar, zVar);
                    return builderNewBuilder.m4036buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m4036buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m4036buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m4036buildPartial());
                }
            }
        }

        public static GetFirmwareInformation getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4030toBuilder();
        }

        public static GetFirmwareInformation parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static GetFirmwareInformation parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (GetFirmwareInformation) PARSER.i(byteBuffer);
        }

        public static y1<GetFirmwareInformation> parser() {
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
            if (!(obj instanceof GetFirmwareInformation)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            GetFirmwareInformation getFirmwareInformation = (GetFirmwareInformation) obj;
            return getDeviceId() == getFirmwareInformation.getDeviceId() && getUnknownFields().equals(getFirmwareInformation.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
        public int getDeviceId() {
            return this.deviceId_;
        }

        public y1<GetFirmwareInformation> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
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
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_fieldAccessorTable.d(GetFirmwareInformation.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            int i = this.deviceId_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new GetFirmwareInformation();
        }

        public static final class Builder extends k0.b<Builder> implements GetFirmwareInformationOrBuilder {
            private int deviceId_;

            public static final q.b getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_descriptor;
            }

            public Builder clearDeviceId() {
                this.deviceId_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
            public q.b getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
            public int getDeviceId() {
                return this.deviceId_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_fieldAccessorTable.d(GetFirmwareInformation.class, Builder.class);
            }

            public Builder setDeviceId(int i) {
                this.deviceId_ = i;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4032addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetFirmwareInformation m4034build() throws v2 {
                GetFirmwareInformation getFirmwareInformationM4036buildPartial = m4036buildPartial();
                if (getFirmwareInformationM4036buildPartial.isInitialized()) {
                    return getFirmwareInformationM4036buildPartial;
                }
                throw com.google.protobuf.a.a.k(getFirmwareInformationM4036buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetFirmwareInformation m4036buildPartial() {
                GetFirmwareInformation getFirmwareInformation = new GetFirmwareInformation(this);
                getFirmwareInformation.deviceId_ = this.deviceId_;
                y();
                return getFirmwareInformation;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4042clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetFirmwareInformation mo4026getDefaultInstanceForType() {
                return GetFirmwareInformation.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4062setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4064setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4066setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4045clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4060mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4040clear() {
                super.clear();
                this.deviceId_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4051clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4055mergeFrom(h1 h1Var) {
                if (h1Var instanceof GetFirmwareInformation) {
                    return mergeFrom((GetFirmwareInformation) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(GetFirmwareInformation getFirmwareInformation) {
                if (getFirmwareInformation == GetFirmwareInformation.getDefaultInstance()) {
                    return this;
                }
                if (getFirmwareInformation.getDeviceId() != 0) {
                    setDeviceId(getFirmwareInformation.getDeviceId());
                }
                m4060mergeUnknownFields(getFirmwareInformation.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4057mergeFrom(k kVar, z zVar) throws IOException {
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

        private GetFirmwareInformation(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(GetFirmwareInformation getFirmwareInformation) {
            return DEFAULT_INSTANCE.m4030toBuilder().mergeFrom(getFirmwareInformation);
        }

        public static GetFirmwareInformation parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (GetFirmwareInformation) PARSER.l(byteBuffer, zVar);
        }

        public static GetFirmwareInformation parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static GetFirmwareInformation parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (GetFirmwareInformation) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareInformationOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetFirmwareInformation mo4026getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4028newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4030toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private GetFirmwareInformation() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static GetFirmwareInformation parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (GetFirmwareInformation) PARSER.b(jVar, zVar);
        }

        public static GetFirmwareInformation parseFrom(byte[] bArr) throws n0 {
            return (GetFirmwareInformation) PARSER.a(bArr);
        }

        public static GetFirmwareInformation parseFrom(byte[] bArr, z zVar) throws n0 {
            return (GetFirmwareInformation) PARSER.m(bArr, zVar);
        }

        public static GetFirmwareInformation parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static GetFirmwareInformation parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static GetFirmwareInformation parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static GetFirmwareInformation parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface GetFirmwareInformationOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo4026getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo4026getDefaultInstanceForType() {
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

    public static final class GetFirmwareUpdatePreferences extends k0 implements GetFirmwareUpdatePreferencesOrBuilder {
        public static final int FIRMWARE_INFORMATION_FIELD_NUMBER = 1;
        public static final int METADATA_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private FirmwareInformation firmwareInformation_;
        private byte memoizedIsInitialized;
        private com.google.protobuf.j metadata_;
        private static final GetFirmwareUpdatePreferences DEFAULT_INSTANCE = new GetFirmwareUpdatePreferences();
        private static final y1<GetFirmwareUpdatePreferences> PARSER = new a();

        class a extends com.google.protobuf.c<GetFirmwareUpdatePreferences> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public GetFirmwareUpdatePreferences j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = GetFirmwareUpdatePreferences.newBuilder();
                try {
                    builderNewBuilder.m4099mergeFrom(kVar, zVar);
                    return builderNewBuilder.m4078buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m4078buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m4078buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m4078buildPartial());
                }
            }
        }

        public static GetFirmwareUpdatePreferences getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4072toBuilder();
        }

        public static GetFirmwareUpdatePreferences parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static GetFirmwareUpdatePreferences parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (GetFirmwareUpdatePreferences) PARSER.i(byteBuffer);
        }

        public static y1<GetFirmwareUpdatePreferences> parser() {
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
            if (!(obj instanceof GetFirmwareUpdatePreferences)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            GetFirmwareUpdatePreferences getFirmwareUpdatePreferences = (GetFirmwareUpdatePreferences) obj;
            if (hasFirmwareInformation() != getFirmwareUpdatePreferences.hasFirmwareInformation()) {
                return false;
            }
            return (!hasFirmwareInformation() || getFirmwareInformation().equals(getFirmwareUpdatePreferences.getFirmwareInformation())) && getMetadata().equals(getFirmwareUpdatePreferences.getMetadata()) && getUnknownFields().equals(getFirmwareUpdatePreferences.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
        public FirmwareInformation getFirmwareInformation() {
            FirmwareInformation firmwareInformation = this.firmwareInformation_;
            return firmwareInformation == null ? FirmwareInformation.getDefaultInstance() : firmwareInformation;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
        public FirmwareInformationOrBuilder getFirmwareInformationOrBuilder() {
            return getFirmwareInformation();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
        public com.google.protobuf.j getMetadata() {
            return this.metadata_;
        }

        public y1<GetFirmwareUpdatePreferences> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = this.firmwareInformation_ != null ? m.G(1, getFirmwareInformation()) : 0;
            if (!this.metadata_.isEmpty()) {
                iG += m.h(2, this.metadata_);
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
        public boolean hasFirmwareInformation() {
            return this.firmwareInformation_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasFirmwareInformation()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getFirmwareInformation().hashCode();
            }
            int iHashCode2 = (((((iHashCode * 37) + 2) * 53) + getMetadata().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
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
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_fieldAccessorTable.d(GetFirmwareUpdatePreferences.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (this.firmwareInformation_ != null) {
                mVar.J0(1, getFirmwareInformation());
            }
            if (!this.metadata_.isEmpty()) {
                mVar.p0(2, this.metadata_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new GetFirmwareUpdatePreferences();
        }

        public static final class Builder extends k0.b<Builder> implements GetFirmwareUpdatePreferencesOrBuilder {
            private l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> firmwareInformationBuilder_;
            private FirmwareInformation firmwareInformation_;
            private com.google.protobuf.j metadata_;

            private l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> C() {
                if (this.firmwareInformationBuilder_ == null) {
                    this.firmwareInformationBuilder_ = new l2<>(getFirmwareInformation(), p(), w());
                    this.firmwareInformation_ = null;
                }
                return this.firmwareInformationBuilder_;
            }

            public static final q.b getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_descriptor;
            }

            public Builder clearFirmwareInformation() {
                if (this.firmwareInformationBuilder_ == null) {
                    this.firmwareInformation_ = null;
                    z();
                    return this;
                }
                this.firmwareInformation_ = null;
                this.firmwareInformationBuilder_ = null;
                return this;
            }

            public Builder clearMetadata() {
                this.metadata_ = GetFirmwareUpdatePreferences.getDefaultInstance().getMetadata();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
            public q.b getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
            public FirmwareInformation getFirmwareInformation() {
                l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                FirmwareInformation firmwareInformation = this.firmwareInformation_;
                return firmwareInformation == null ? FirmwareInformation.getDefaultInstance() : firmwareInformation;
            }

            public FirmwareInformation.Builder getFirmwareInformationBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
            public FirmwareInformationOrBuilder getFirmwareInformationOrBuilder() {
                l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var != null) {
                    return (FirmwareInformationOrBuilder) l2Var.g();
                }
                FirmwareInformation firmwareInformation = this.firmwareInformation_;
                return firmwareInformation == null ? FirmwareInformation.getDefaultInstance() : firmwareInformation;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
            public com.google.protobuf.j getMetadata() {
                return this.metadata_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
            public boolean hasFirmwareInformation() {
                return (this.firmwareInformationBuilder_ == null && this.firmwareInformation_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeFirmwareInformation(FirmwareInformation firmwareInformation) {
                l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var != null) {
                    l2Var.h(firmwareInformation);
                    return this;
                }
                FirmwareInformation firmwareInformation2 = this.firmwareInformation_;
                if (firmwareInformation2 != null) {
                    this.firmwareInformation_ = FirmwareInformation.newBuilder(firmwareInformation2).mergeFrom(firmwareInformation).m3909buildPartial();
                } else {
                    this.firmwareInformation_ = firmwareInformation;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_fieldAccessorTable.d(GetFirmwareUpdatePreferences.class, Builder.class);
            }

            public Builder setFirmwareInformation(FirmwareInformation firmwareInformation) {
                l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var != null) {
                    l2Var.j(firmwareInformation);
                    return this;
                }
                firmwareInformation.getClass();
                this.firmwareInformation_ = firmwareInformation;
                z();
                return this;
            }

            public Builder setMetadata(com.google.protobuf.j jVar) {
                jVar.getClass();
                this.metadata_ = jVar;
                z();
                return this;
            }

            private Builder() {
                this.metadata_ = com.google.protobuf.j.b;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4074addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetFirmwareUpdatePreferences m4076build() throws v2 {
                GetFirmwareUpdatePreferences getFirmwareUpdatePreferencesM4078buildPartial = m4078buildPartial();
                if (getFirmwareUpdatePreferencesM4078buildPartial.isInitialized()) {
                    return getFirmwareUpdatePreferencesM4078buildPartial;
                }
                throw com.google.protobuf.a.a.k(getFirmwareUpdatePreferencesM4078buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetFirmwareUpdatePreferences m4078buildPartial() {
                GetFirmwareUpdatePreferences getFirmwareUpdatePreferences = new GetFirmwareUpdatePreferences(this);
                l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var == null) {
                    getFirmwareUpdatePreferences.firmwareInformation_ = this.firmwareInformation_;
                } else {
                    getFirmwareUpdatePreferences.firmwareInformation_ = l2Var.b();
                }
                getFirmwareUpdatePreferences.metadata_ = this.metadata_;
                y();
                return getFirmwareUpdatePreferences;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4084clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public GetFirmwareUpdatePreferences mo4068getDefaultInstanceForType() {
                return GetFirmwareUpdatePreferences.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4104setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4106setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4108setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4087clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4102mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.metadata_ = com.google.protobuf.j.b;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4082clear() {
                super.clear();
                if (this.firmwareInformationBuilder_ == null) {
                    this.firmwareInformation_ = null;
                } else {
                    this.firmwareInformation_ = null;
                    this.firmwareInformationBuilder_ = null;
                }
                this.metadata_ = com.google.protobuf.j.b;
                return this;
            }

            public Builder setFirmwareInformation(FirmwareInformation.Builder builder) {
                l2<FirmwareInformation, FirmwareInformation.Builder, FirmwareInformationOrBuilder> l2Var = this.firmwareInformationBuilder_;
                if (l2Var == null) {
                    this.firmwareInformation_ = builder.m3907build();
                    z();
                    return this;
                }
                l2Var.j(builder.m3907build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4093clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4097mergeFrom(h1 h1Var) {
                if (h1Var instanceof GetFirmwareUpdatePreferences) {
                    return mergeFrom((GetFirmwareUpdatePreferences) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(GetFirmwareUpdatePreferences getFirmwareUpdatePreferences) {
                if (getFirmwareUpdatePreferences == GetFirmwareUpdatePreferences.getDefaultInstance()) {
                    return this;
                }
                if (getFirmwareUpdatePreferences.hasFirmwareInformation()) {
                    mergeFirmwareInformation(getFirmwareUpdatePreferences.getFirmwareInformation());
                }
                if (getFirmwareUpdatePreferences.getMetadata() != com.google.protobuf.j.b) {
                    setMetadata(getFirmwareUpdatePreferences.getMetadata());
                }
                m4102mergeUnknownFields(getFirmwareUpdatePreferences.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4099mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    kVar.C(C().e(), zVar);
                                } else if (iL != 18) {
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

        private GetFirmwareUpdatePreferences(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(GetFirmwareUpdatePreferences getFirmwareUpdatePreferences) {
            return DEFAULT_INSTANCE.m4072toBuilder().mergeFrom(getFirmwareUpdatePreferences);
        }

        public static GetFirmwareUpdatePreferences parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (GetFirmwareUpdatePreferences) PARSER.l(byteBuffer, zVar);
        }

        public static GetFirmwareUpdatePreferences parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static GetFirmwareUpdatePreferences parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (GetFirmwareUpdatePreferences) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.GetFirmwareUpdatePreferencesOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public GetFirmwareUpdatePreferences mo4068getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4070newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4072toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private GetFirmwareUpdatePreferences() {
            this.memoizedIsInitialized = (byte) -1;
            this.metadata_ = com.google.protobuf.j.b;
        }

        public static GetFirmwareUpdatePreferences parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (GetFirmwareUpdatePreferences) PARSER.b(jVar, zVar);
        }

        public static GetFirmwareUpdatePreferences parseFrom(byte[] bArr) throws n0 {
            return (GetFirmwareUpdatePreferences) PARSER.a(bArr);
        }

        public static GetFirmwareUpdatePreferences parseFrom(byte[] bArr, z zVar) throws n0 {
            return (GetFirmwareUpdatePreferences) PARSER.m(bArr, zVar);
        }

        public static GetFirmwareUpdatePreferences parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static GetFirmwareUpdatePreferences parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static GetFirmwareUpdatePreferences parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static GetFirmwareUpdatePreferences parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface GetFirmwareUpdatePreferencesOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo4068getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo4068getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        FirmwareInformation getFirmwareInformation();

        FirmwareInformationOrBuilder getFirmwareInformationOrBuilder();

        /* synthetic */ String getInitializationErrorString();

        com.google.protobuf.j getMetadata();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        boolean hasFirmwareInformation();

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class ResetCachedComponent extends k0 implements ResetCachedComponentOrBuilder {
        public static final int NAME_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private static final ResetCachedComponent DEFAULT_INSTANCE = new ResetCachedComponent();
        private static final y1<ResetCachedComponent> PARSER = new a();

        class a extends com.google.protobuf.c<ResetCachedComponent> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public ResetCachedComponent j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = ResetCachedComponent.newBuilder();
                try {
                    builderNewBuilder.m4141mergeFrom(kVar, zVar);
                    return builderNewBuilder.m4120buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m4120buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m4120buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m4120buildPartial());
                }
            }
        }

        public static ResetCachedComponent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4114toBuilder();
        }

        public static ResetCachedComponent parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static ResetCachedComponent parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ResetCachedComponent) PARSER.i(byteBuffer);
        }

        public static y1<ResetCachedComponent> parser() {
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
            if (!(obj instanceof ResetCachedComponent)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            ResetCachedComponent resetCachedComponent = (ResetCachedComponent) obj;
            return getName().equals(resetCachedComponent.getName()) && getUnknownFields().equals(resetCachedComponent.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.name_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
        public com.google.protobuf.j getNameBytes() {
            Object obj = this.name_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.name_ = jVarQ;
            return jVarQ;
        }

        public y1<ResetCachedComponent> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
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
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_fieldAccessorTable.d(ResetCachedComponent.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!k0.v(this.name_)) {
                k0.J(mVar, 1, this.name_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new ResetCachedComponent();
        }

        public static final class Builder extends k0.b<Builder> implements ResetCachedComponentOrBuilder {
            private Object name_;

            public static final q.b getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_descriptor;
            }

            public Builder clearName() {
                this.name_ = ResetCachedComponent.getDefaultInstance().getName();
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
            public q.b getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.name_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
            public com.google.protobuf.j getNameBytes() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.name_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_fieldAccessorTable.d(ResetCachedComponent.class, Builder.class);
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
            public Builder m4116addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ResetCachedComponent m4118build() throws v2 {
                ResetCachedComponent resetCachedComponentM4120buildPartial = m4120buildPartial();
                if (resetCachedComponentM4120buildPartial.isInitialized()) {
                    return resetCachedComponentM4120buildPartial;
                }
                throw com.google.protobuf.a.a.k(resetCachedComponentM4120buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ResetCachedComponent m4120buildPartial() {
                ResetCachedComponent resetCachedComponent = new ResetCachedComponent(this);
                resetCachedComponent.name_ = this.name_;
                y();
                return resetCachedComponent;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4126clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ResetCachedComponent mo4110getDefaultInstanceForType() {
                return ResetCachedComponent.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4146setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4148setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4150setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4129clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4144mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.name_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4124clear() {
                super.clear();
                this.name_ = StringUtils.EMPTY;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4135clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4139mergeFrom(h1 h1Var) {
                if (h1Var instanceof ResetCachedComponent) {
                    return mergeFrom((ResetCachedComponent) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(ResetCachedComponent resetCachedComponent) {
                if (resetCachedComponent == ResetCachedComponent.getDefaultInstance()) {
                    return this;
                }
                if (!resetCachedComponent.getName().isEmpty()) {
                    this.name_ = resetCachedComponent.name_;
                    z();
                }
                m4144mergeUnknownFields(resetCachedComponent.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4141mergeFrom(k kVar, z zVar) throws IOException {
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

        private ResetCachedComponent(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(ResetCachedComponent resetCachedComponent) {
            return DEFAULT_INSTANCE.m4114toBuilder().mergeFrom(resetCachedComponent);
        }

        public static ResetCachedComponent parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ResetCachedComponent) PARSER.l(byteBuffer, zVar);
        }

        public static ResetCachedComponent parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static ResetCachedComponent parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ResetCachedComponent) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.ResetCachedComponentOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ResetCachedComponent mo4110getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4112newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4114toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private ResetCachedComponent() {
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = StringUtils.EMPTY;
        }

        public static ResetCachedComponent parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (ResetCachedComponent) PARSER.b(jVar, zVar);
        }

        public static ResetCachedComponent parseFrom(byte[] bArr) throws n0 {
            return (ResetCachedComponent) PARSER.a(bArr);
        }

        public static ResetCachedComponent parseFrom(byte[] bArr, z zVar) throws n0 {
            return (ResetCachedComponent) PARSER.m(bArr, zVar);
        }

        public static ResetCachedComponent parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static ResetCachedComponent parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static ResetCachedComponent parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static ResetCachedComponent parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ResetCachedComponentOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo4110getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo4110getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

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

    public static final class UpdateComponentSegment extends k0 implements UpdateComponentSegmentOrBuilder {
        public static final int COMPONENT_NAME_FIELD_NUMBER = 1;
        public static final int COMPONENT_OFFSET_FIELD_NUMBER = 2;
        private static final UpdateComponentSegment DEFAULT_INSTANCE = new UpdateComponentSegment();
        private static final y1<UpdateComponentSegment> PARSER = new a();
        public static final int SEGMENT_SIGNATURE_FIELD_NUMBER = 4;
        public static final int SEGMENT_SIZE_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private volatile Object componentName_;
        private int componentOffset_;
        private byte memoizedIsInitialized;
        private volatile Object segmentSignature_;
        private int segmentSize_;

        class a extends com.google.protobuf.c<UpdateComponentSegment> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public UpdateComponentSegment j(k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = UpdateComponentSegment.newBuilder();
                try {
                    builderNewBuilder.m4183mergeFrom(kVar, zVar);
                    return builderNewBuilder.m4162buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m4162buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m4162buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m4162buildPartial());
                }
            }
        }

        public static UpdateComponentSegment getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final q.b getDescriptor() {
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4156toBuilder();
        }

        public static UpdateComponentSegment parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static UpdateComponentSegment parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (UpdateComponentSegment) PARSER.i(byteBuffer);
        }

        public static y1<UpdateComponentSegment> parser() {
            return PARSER;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public Builder y(k0.c cVar) {
            return new Builder(cVar);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpdateComponentSegment)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            UpdateComponentSegment updateComponentSegment = (UpdateComponentSegment) obj;
            return getComponentName().equals(updateComponentSegment.getComponentName()) && getComponentOffset() == updateComponentSegment.getComponentOffset() && getSegmentSize() == updateComponentSegment.getSegmentSize() && getSegmentSignature().equals(updateComponentSegment.getSegmentSignature()) && getUnknownFields().equals(updateComponentSegment.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        public String getComponentName() {
            Object obj = this.componentName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.componentName_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        public com.google.protobuf.j getComponentNameBytes() {
            Object obj = this.componentName_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.componentName_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        public int getComponentOffset() {
            return this.componentOffset_;
        }

        public y1<UpdateComponentSegment> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        public String getSegmentSignature() {
            Object obj = this.segmentSignature_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.segmentSignature_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        public com.google.protobuf.j getSegmentSignatureBytes() {
            Object obj = this.segmentSignature_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.segmentSignature_ = jVarQ;
            return jVarQ;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        public int getSegmentSize() {
            return this.segmentSize_;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = !k0.v(this.componentName_) ? k0.l(1, this.componentName_) : 0;
            int i2 = this.componentOffset_;
            if (i2 != 0) {
                iL += m.X(2, i2);
            }
            int i3 = this.segmentSize_;
            if (i3 != 0) {
                iL += m.X(3, i3);
            }
            if (!k0.v(this.segmentSignature_)) {
                iL += k0.l(4, this.segmentSignature_);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getComponentName().hashCode()) * 37) + 2) * 53) + getComponentOffset()) * 37) + 3) * 53) + getSegmentSize()) * 37) + 4) * 53) + getSegmentSignature().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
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
            return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_fieldAccessorTable.d(UpdateComponentSegment.class, Builder.class);
        }

        public void writeTo(m mVar) throws IOException {
            if (!k0.v(this.componentName_)) {
                k0.J(mVar, 1, this.componentName_);
            }
            int i = this.componentOffset_;
            if (i != 0) {
                mVar.Z0(2, i);
            }
            int i2 = this.segmentSize_;
            if (i2 != 0) {
                mVar.Z0(3, i2);
            }
            if (!k0.v(this.segmentSignature_)) {
                k0.J(mVar, 4, this.segmentSignature_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new UpdateComponentSegment();
        }

        public static final class Builder extends k0.b<Builder> implements UpdateComponentSegmentOrBuilder {
            private Object componentName_;
            private int componentOffset_;
            private Object segmentSignature_;
            private int segmentSize_;

            public static final q.b getDescriptor() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_descriptor;
            }

            public Builder clearComponentName() {
                this.componentName_ = UpdateComponentSegment.getDefaultInstance().getComponentName();
                z();
                return this;
            }

            public Builder clearComponentOffset() {
                this.componentOffset_ = 0;
                z();
                return this;
            }

            public Builder clearSegmentSignature() {
                this.segmentSignature_ = UpdateComponentSegment.getDefaultInstance().getSegmentSignature();
                z();
                return this;
            }

            public Builder clearSegmentSize() {
                this.segmentSize_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public String getComponentName() {
                Object obj = this.componentName_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.componentName_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public com.google.protobuf.j getComponentNameBytes() {
                Object obj = this.componentName_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.componentName_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public int getComponentOffset() {
                return this.componentOffset_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public q.b getDescriptorForType() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public String getSegmentSignature() {
                Object obj = this.segmentSignature_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.segmentSignature_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public com.google.protobuf.j getSegmentSignatureBytes() {
                Object obj = this.segmentSignature_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.segmentSignature_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public int getSegmentSize() {
                return this.segmentSize_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Firmware.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_fieldAccessorTable.d(UpdateComponentSegment.class, Builder.class);
            }

            public Builder setComponentName(String str) {
                str.getClass();
                this.componentName_ = str;
                z();
                return this;
            }

            public Builder setComponentNameBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.componentName_ = jVar;
                z();
                return this;
            }

            public Builder setComponentOffset(int i) {
                this.componentOffset_ = i;
                z();
                return this;
            }

            public Builder setSegmentSignature(String str) {
                str.getClass();
                this.segmentSignature_ = str;
                z();
                return this;
            }

            public Builder setSegmentSignatureBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.segmentSignature_ = jVar;
                z();
                return this;
            }

            public Builder setSegmentSize(int i) {
                this.segmentSize_ = i;
                z();
                return this;
            }

            private Builder() {
                this.componentName_ = StringUtils.EMPTY;
                this.segmentSignature_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4158addRepeatedField(q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateComponentSegment m4160build() throws v2 {
                UpdateComponentSegment updateComponentSegmentM4162buildPartial = m4162buildPartial();
                if (updateComponentSegmentM4162buildPartial.isInitialized()) {
                    return updateComponentSegmentM4162buildPartial;
                }
                throw com.google.protobuf.a.a.k(updateComponentSegmentM4162buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateComponentSegment m4162buildPartial() {
                UpdateComponentSegment updateComponentSegment = new UpdateComponentSegment(this);
                updateComponentSegment.componentName_ = this.componentName_;
                updateComponentSegment.componentOffset_ = this.componentOffset_;
                updateComponentSegment.segmentSize_ = this.segmentSize_;
                updateComponentSegment.segmentSignature_ = this.segmentSignature_;
                y();
                return updateComponentSegment;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4168clearField(q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateComponentSegment mo4152getDefaultInstanceForType() {
                return UpdateComponentSegment.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4188setField(q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4190setRepeatedField(q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4192setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4171clearOneof(q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4186mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4166clear() {
                super.clear();
                this.componentName_ = StringUtils.EMPTY;
                this.componentOffset_ = 0;
                this.segmentSize_ = 0;
                this.segmentSignature_ = StringUtils.EMPTY;
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.componentName_ = StringUtils.EMPTY;
                this.segmentSignature_ = StringUtils.EMPTY;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4177clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4181mergeFrom(h1 h1Var) {
                if (h1Var instanceof UpdateComponentSegment) {
                    return mergeFrom((UpdateComponentSegment) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(UpdateComponentSegment updateComponentSegment) {
                if (updateComponentSegment == UpdateComponentSegment.getDefaultInstance()) {
                    return this;
                }
                if (!updateComponentSegment.getComponentName().isEmpty()) {
                    this.componentName_ = updateComponentSegment.componentName_;
                    z();
                }
                if (updateComponentSegment.getComponentOffset() != 0) {
                    setComponentOffset(updateComponentSegment.getComponentOffset());
                }
                if (updateComponentSegment.getSegmentSize() != 0) {
                    setSegmentSize(updateComponentSegment.getSegmentSize());
                }
                if (!updateComponentSegment.getSegmentSignature().isEmpty()) {
                    this.segmentSignature_ = updateComponentSegment.segmentSignature_;
                    z();
                }
                m4186mergeUnknownFields(updateComponentSegment.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4183mergeFrom(k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.componentName_ = kVar.K();
                                } else if (iL == 16) {
                                    this.componentOffset_ = kVar.M();
                                } else if (iL == 24) {
                                    this.segmentSize_ = kVar.M();
                                } else if (iL != 34) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.segmentSignature_ = kVar.K();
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

        private UpdateComponentSegment(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(UpdateComponentSegment updateComponentSegment) {
            return DEFAULT_INSTANCE.m4156toBuilder().mergeFrom(updateComponentSegment);
        }

        public static UpdateComponentSegment parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (UpdateComponentSegment) PARSER.l(byteBuffer, zVar);
        }

        public static UpdateComponentSegment parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static UpdateComponentSegment parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (UpdateComponentSegment) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Firmware.UpdateComponentSegmentOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public UpdateComponentSegment mo4152getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4154newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4156toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private UpdateComponentSegment() {
            this.memoizedIsInitialized = (byte) -1;
            this.componentName_ = StringUtils.EMPTY;
            this.segmentSignature_ = StringUtils.EMPTY;
        }

        public static UpdateComponentSegment parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (UpdateComponentSegment) PARSER.b(jVar, zVar);
        }

        public static UpdateComponentSegment parseFrom(byte[] bArr) throws n0 {
            return (UpdateComponentSegment) PARSER.a(bArr);
        }

        public static UpdateComponentSegment parseFrom(byte[] bArr, z zVar) throws n0 {
            return (UpdateComponentSegment) PARSER.m(bArr, zVar);
        }

        public static UpdateComponentSegment parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static UpdateComponentSegment parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static UpdateComponentSegment parseFrom(k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static UpdateComponentSegment parseFrom(k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface UpdateComponentSegmentOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        String getComponentName();

        com.google.protobuf.j getComponentNameBytes();

        int getComponentOffset();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo4152getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo4152getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ q.b getDescriptorForType();

        /* synthetic */ Object getField(q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ q.g getOneofFieldDescriptor(q.l lVar);

        /* synthetic */ Object getRepeatedField(q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(q.g gVar);

        String getSegmentSignature();

        com.google.protobuf.j getSegmentSignatureBytes();

        int getSegmentSize();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(q.g gVar);

        /* synthetic */ boolean hasOneof(q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        q.b bVar = (q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareComponent_fieldAccessorTable = new k0.g(bVar, new String[]{"Version", "Name", "Size", "Signature"});
        q.b bVar2 = (q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareInformation_fieldAccessorTable = new k0.g(bVar2, new String[]{"Version", "Name", "Components", "Locale", "VersionName", "DeviceId"});
        q.b bVar3 = (q.b) getDescriptor().j().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_FirmwareUpdatePreferences_fieldAccessorTable = new k0.g(bVar3, new String[]{"DesiredComponents"});
        q.b bVar4 = (q.b) getDescriptor().j().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_descriptor = bVar4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareInformation_fieldAccessorTable = new k0.g(bVar4, new String[]{"DeviceId"});
        q.b bVar5 = (q.b) getDescriptor().j().get(4);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_descriptor = bVar5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetCachedComponent_fieldAccessorTable = new k0.g(bVar5, new String[]{"Name"});
        q.b bVar6 = (q.b) getDescriptor().j().get(5);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_descriptor = bVar6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ResetCachedComponent_fieldAccessorTable = new k0.g(bVar6, new String[]{"Name"});
        q.b bVar7 = (q.b) getDescriptor().j().get(6);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_descriptor = bVar7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateComponentSegment_fieldAccessorTable = new k0.g(bVar7, new String[]{"ComponentName", "ComponentOffset", "SegmentSize", "SegmentSignature"});
        q.b bVar8 = (q.b) getDescriptor().j().get(7);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_descriptor = bVar8;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ApplyFirmware_fieldAccessorTable = new k0.g(bVar8, new String[]{"FirmwareInformation", "RestartRequired"});
        q.b bVar9 = (q.b) getDescriptor().j().get(8);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_descriptor = bVar9;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_GetFirmwareUpdatePreferences_fieldAccessorTable = new k0.g(bVar9, new String[]{"FirmwareInformation", "Metadata"});
    }

    private Firmware() {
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
