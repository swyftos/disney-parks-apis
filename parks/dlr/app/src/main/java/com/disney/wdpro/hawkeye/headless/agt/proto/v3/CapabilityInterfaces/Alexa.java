package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.NumberOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.PropertyOuterClass;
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
public final class Alexa {
    private static com.google.protobuf.q.h descriptor = com.google.protobuf.q.h.q(new String[]{"\n\u000bAlexa.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\u001a\u000eProperty.proto\u001a\u001cAlexaTemperatureSensor.proto\u001a\fNumber.proto\"\r\n\u000bReportState\"\r\n\u000bStateReport\"É\u0004\n\fChangeReport\u0012h\n\u0006change\u0018\u0001 \u0001(\u000b2X.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.ChangeReport.Change\u001aÎ\u0003\n\u0006Change\u0012m\n\u0005cause\u0018\u0001 \u0001(\u000b2^.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.ChangeReport.Change.Cause\u0012L\n\nproperties\u0018\u0002 \u0003(\u000b28.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Property\u001a\u0086\u0002\n\u0005Cause\u0012q\n\u0004type\u0018\u0001 \u0001(\u000e2c.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.ChangeReport.Change.Cause.Type\"\u0089\u0001\n\u0004Type\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\u0013\n\u000fAPP_INTERACTION\u0010\u0001\u0012\u0018\n\u0014PHYSICAL_INTERACTION\u0010\u0002\u0012\u0011\n\rPERIODIC_POLL\u0010\u0003\u0012\u0010\n\fRULE_TRIGGER\u0010\u0004\u0012\u0015\n\u0011VOICE_INTERACTION\u0010\u0005\"\n\n\bResponse\"6\n\u0010DeferredResponse\u0012\"\n\u001aestimatedDeferralInSeconds\u0018\u0001 \u0001(\r\"Î\u0005\n\rErrorResponse\u0012e\n\u0004type\u0018\u0001 \u0001(\u000e2W.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.ErrorResponse.Type\u0012\u000f\n\u0007message\u0018\u0002 \u0001(\t\u0012\u0018\n\u0010additionalFields\u0018\u0003 \u0001(\f\"ª\u0004\n\u0004Type\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\u0018\n\u0014ALREADY_IN_OPERATION\u0010\u0001\u0012\u0016\n\u0012BRIDGE_UNREACHABLE\u0010\u0002\u0012\u0011\n\rENDPOINT_BUSY\u0010\u0003\u0012\u0016\n\u0012ENDPOINT_LOW_POWER\u0010\u0004\u0012\u0018\n\u0014ENDPOINT_UNREACHABLE\u0010\u0005\u0012$\n EXPIRED_AUTHORIZATION_CREDENTIAL\u0010\u0006\u0012\u0018\n\u0014FIRMWARE_OUT_OF_DATE\u0010\u0007\u0012\u0018\n\u0014HARDWARE_MALFUNCTION\u0010\b\u0012\u0012\n\u000eINTERNAL_ERROR\u0010\t\u0012$\n INVALID_AUTHORIZATION_CREDENTIAL\u0010\n\u0012\u0015\n\u0011INVALID_DIRECTIVE\u0010\u000b\u0012\u0011\n\rINVALID_VALUE\u0010\f\u0012\u0014\n\u0010NO_SUCH_ENDPOINT\u0010\r\u0012\u0012\n\u000eNOT_CALIBRATED\u0010\u000e\u0012!\n\u001dNOT_SUPPORTED_IN_CURRENT_MODE\u0010\u000f\u0012\u0014\n\u0010NOT_IN_OPERATION\u0010\u0010\u0012\u001d\n\u0019POWER_LEVEL_NOT_SUPPORTED\u0010\u0011\u0012\u0017\n\u0013RATE_LIMIT_EXCEEDED\u0010\u0012\u0012\"\n\u001eTEMPERATURE_VALUE_OUT_OF_RANGE\u0010\u0013\u0012\u0016\n\u0012VALUE_OUT_OF_RANGE\u0010\u0014\"\u0085\u0002\n\u0011CurrentDeviceMode\u0012\u0087\u0001\n\u0011currentDeviceMode\u0018\u0001 \u0001(\u000e2l.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.CurrentDeviceMode.CurrentDeviceModeEnum\"f\n\u0015CurrentDeviceModeEnum\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\t\n\u0005COLOR\u0010\u0001\u0012\n\n\u0006ASLEEP\u0010\u0002\u0012\u0013\n\u000fNOT_PROVISIONED\u0010\u0003\u0012\t\n\u0005OTHER\u0010\u0004\"¨\u0001\n\nValidRange\u0012L\n\fminimumValue\u0018\u0001 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\u0012L\n\fmaximumValue\u0018\u0002 \u0001(\u000b26.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Number\"ç\u0001\n\u0015ValidTemperatureRange\u0012f\n\fminimumValue\u0018\u0001 \u0001(\u000b2P.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Temperature\u0012f\n\fmaximumValue\u0018\u0002 \u0001(\u000b2P.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Temperatureb\u0006proto3"}, new com.google.protobuf.q.h[]{PropertyOuterClass.getDescriptor(), AlexaTemperatureSensor.getDescriptor(), NumberOuterClass.getDescriptor()});
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_fieldAccessorTable;
    private static final com.google.protobuf.q.b internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_descriptor;
    private static final k0.g internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_fieldAccessorTable;

    public static final class ChangeReport extends k0 implements ChangeReportOrBuilder {
        public static final int CHANGE_FIELD_NUMBER = 1;
        private static final ChangeReport DEFAULT_INSTANCE = new ChangeReport();
        private static final y1<ChangeReport> PARSER = new a();
        private static final long serialVersionUID = 0;
        private Change change_;
        private byte memoizedIsInitialized;

        public static final class Change extends k0 implements ChangeOrBuilder {
            public static final int CAUSE_FIELD_NUMBER = 1;
            private static final Change DEFAULT_INSTANCE = new Change();
            private static final y1<Change> PARSER = new a();
            public static final int PROPERTIES_FIELD_NUMBER = 2;
            private static final long serialVersionUID = 0;
            private Cause cause_;
            private byte memoizedIsInitialized;
            private List<PropertyOuterClass.Property> properties_;

            public static final class Cause extends k0 implements CauseOrBuilder {
                private static final Cause DEFAULT_INSTANCE = new Cause();
                private static final y1<Cause> PARSER = new a();
                public static final int TYPE_FIELD_NUMBER = 1;
                private static final long serialVersionUID = 0;
                private byte memoizedIsInitialized;
                private int type_;

                public enum Type implements m0.c {
                    INVALID_ENUM_VALUE(0),
                    APP_INTERACTION(1),
                    PHYSICAL_INTERACTION(2),
                    PERIODIC_POLL(3),
                    RULE_TRIGGER(4),
                    VOICE_INTERACTION(5),
                    UNRECOGNIZED(-1);

                    public static final int APP_INTERACTION_VALUE = 1;
                    public static final int INVALID_ENUM_VALUE_VALUE = 0;
                    public static final int PERIODIC_POLL_VALUE = 3;
                    public static final int PHYSICAL_INTERACTION_VALUE = 2;
                    public static final int RULE_TRIGGER_VALUE = 4;
                    public static final int VOICE_INTERACTION_VALUE = 5;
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
                        if (i == 1) {
                            return APP_INTERACTION;
                        }
                        if (i == 2) {
                            return PHYSICAL_INTERACTION;
                        }
                        if (i == 3) {
                            return PERIODIC_POLL;
                        }
                        if (i == 4) {
                            return RULE_TRIGGER;
                        }
                        if (i != 5) {
                            return null;
                        }
                        return VOICE_INTERACTION;
                    }

                    public static final com.google.protobuf.q.e getDescriptor() {
                        return (com.google.protobuf.q.e) Cause.getDescriptor().j().get(0);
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

                class a extends com.google.protobuf.c<Cause> {
                    a() {
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                    public Cause j(com.google.protobuf.k kVar, z zVar) throws n0 {
                        Builder builderNewBuilder = Cause.newBuilder();
                        try {
                            builderNewBuilder.m5881mergeFrom(kVar, zVar);
                            return builderNewBuilder.m5860buildPartial();
                        } catch (IOException e) {
                            throw new n0(e).k(builderNewBuilder.m5860buildPartial());
                        } catch (n0 e2) {
                            throw e2.k(builderNewBuilder.m5860buildPartial());
                        } catch (v2 e3) {
                            throw e3.a().k(builderNewBuilder.m5860buildPartial());
                        }
                    }
                }

                public static Cause getDefaultInstance() {
                    return DEFAULT_INSTANCE;
                }

                public static final com.google.protobuf.q.b getDescriptor() {
                    return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_descriptor;
                }

                public static Builder newBuilder() {
                    return DEFAULT_INSTANCE.m5854toBuilder();
                }

                public static Cause parseDelimitedFrom(InputStream inputStream) throws IOException {
                    return k0.A(PARSER, inputStream);
                }

                public static Cause parseFrom(ByteBuffer byteBuffer) throws n0 {
                    return (Cause) PARSER.i(byteBuffer);
                }

                public static y1<Cause> parser() {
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
                    if (!(obj instanceof Cause)) {
                        return super/*com.google.protobuf.a*/.equals(obj);
                    }
                    Cause cause = (Cause) obj;
                    return this.type_ == cause.type_ && getUnknownFields().equals(cause.getUnknownFields());
                }

                public y1<Cause> getParserForType() {
                    return PARSER;
                }

                public int getSerializedSize() {
                    int i = ((com.google.protobuf.a) this).memoizedSize;
                    if (i != -1) {
                        return i;
                    }
                    int iL = (this.type_ != Type.INVALID_ENUM_VALUE.getNumber() ? com.google.protobuf.m.l(1, this.type_) : 0) + getUnknownFields().getSerializedSize();
                    ((com.google.protobuf.a) this).memoizedSize = iL;
                    return iL;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                public Type getType() {
                    Type typeValueOf = Type.valueOf(this.type_);
                    return typeValueOf == null ? Type.UNRECOGNIZED : typeValueOf;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                public int getTypeValue() {
                    return this.type_;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                public final x2 getUnknownFields() {
                    return ((k0) this).unknownFields;
                }

                public int hashCode() {
                    int i = ((com.google.protobuf.b) this).memoizedHashCode;
                    if (i != 0) {
                        return i;
                    }
                    int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.type_) * 29) + getUnknownFields().hashCode();
                    ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
                    return iHashCode;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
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
                    return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_fieldAccessorTable.d(Cause.class, Builder.class);
                }

                public void writeTo(com.google.protobuf.m mVar) throws IOException {
                    if (this.type_ != Type.INVALID_ENUM_VALUE.getNumber()) {
                        mVar.t0(1, this.type_);
                    }
                    getUnknownFields().writeTo(mVar);
                }

                protected Object z(k0.h hVar) {
                    return new Cause();
                }

                public static final class Builder extends k0.b<Builder> implements CauseOrBuilder {
                    private int type_;

                    public static final com.google.protobuf.q.b getDescriptor() {
                        return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_descriptor;
                    }

                    public Builder clearType() {
                        this.type_ = 0;
                        z();
                        return this;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                    public com.google.protobuf.q.b getDescriptorForType() {
                        return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_descriptor;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                    public Type getType() {
                        Type typeValueOf = Type.valueOf(this.type_);
                        return typeValueOf == null ? Type.UNRECOGNIZED : typeValueOf;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                    public int getTypeValue() {
                        return this.type_;
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                    public final boolean isInitialized() {
                        return true;
                    }

                    protected k0.g r() {
                        return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_fieldAccessorTable.d(Cause.class, Builder.class);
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

                    private Builder() {
                        this.type_ = 0;
                    }

                    /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m5856addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                        return (Builder) super.addRepeatedField(gVar, obj);
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                    /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Cause m5858build() throws v2 {
                        Cause causeM5860buildPartial = m5860buildPartial();
                        if (causeM5860buildPartial.isInitialized()) {
                            return causeM5860buildPartial;
                        }
                        throw com.google.protobuf.a.a.k(causeM5860buildPartial);
                    }

                    /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Cause m5860buildPartial() {
                        Cause cause = new Cause(this);
                        cause.type_ = this.type_;
                        y();
                        return cause;
                    }

                    /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m5866clearField(com.google.protobuf.q.g gVar) {
                        return (Builder) super.clearField(gVar);
                    }

                    @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                    /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Cause mo5850getDefaultInstanceForType() {
                        return Cause.getDefaultInstance();
                    }

                    /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m5886setField(com.google.protobuf.q.g gVar, Object obj) {
                        return (Builder) super.setField(gVar, obj);
                    }

                    /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m5888setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                        return (Builder) super.setRepeatedField(gVar, i, obj);
                    }

                    /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final Builder m5890setUnknownFields(x2 x2Var) {
                        return (Builder) super.setUnknownFields(x2Var);
                    }

                    /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m5869clearOneof(com.google.protobuf.q.l lVar) {
                        return (Builder) super.clearOneof(lVar);
                    }

                    /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public final Builder m5884mergeUnknownFields(x2 x2Var) {
                        return (Builder) super.mergeUnknownFields(x2Var);
                    }

                    private Builder(k0.c cVar) {
                        super(cVar);
                        this.type_ = 0;
                    }

                    /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m5864clear() {
                        super.clear();
                        this.type_ = 0;
                        return this;
                    }

                    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m5875clone() {
                        return (Builder) super.clone();
                    }

                    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m5879mergeFrom(h1 h1Var) {
                        if (h1Var instanceof Cause) {
                            return mergeFrom((Cause) h1Var);
                        }
                        super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                        return this;
                    }

                    public Builder mergeFrom(Cause cause) {
                        if (cause == Cause.getDefaultInstance()) {
                            return this;
                        }
                        if (cause.type_ != 0) {
                            setTypeValue(cause.getTypeValue());
                        }
                        m5884mergeUnknownFields(cause.getUnknownFields());
                        z();
                        return this;
                    }

                    /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                    public Builder m5881mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                            this.type_ = kVar.u();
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

                private Cause(k0.b<?> bVar) {
                    super(bVar);
                    this.memoizedIsInitialized = (byte) -1;
                }

                public static Builder newBuilder(Cause cause) {
                    return DEFAULT_INSTANCE.m5854toBuilder().mergeFrom(cause);
                }

                public static Cause parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                    return (Cause) PARSER.l(byteBuffer, zVar);
                }

                public static Cause parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                    return k0.B(PARSER, inputStream, zVar);
                }

                public static Cause parseFrom(com.google.protobuf.j jVar) throws n0 {
                    return (Cause) PARSER.c(jVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.Change.CauseOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
                public Cause mo5850getDefaultInstanceForType() {
                    return DEFAULT_INSTANCE;
                }

                /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5852newBuilderForType() {
                    return newBuilder();
                }

                /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5854toBuilder() {
                    return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
                }

                private Cause() {
                    this.memoizedIsInitialized = (byte) -1;
                    this.type_ = 0;
                }

                public static Cause parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
                    return (Cause) PARSER.b(jVar, zVar);
                }

                public static Cause parseFrom(byte[] bArr) throws n0 {
                    return (Cause) PARSER.a(bArr);
                }

                public static Cause parseFrom(byte[] bArr, z zVar) throws n0 {
                    return (Cause) PARSER.m(bArr, zVar);
                }

                public static Cause parseFrom(InputStream inputStream) throws IOException {
                    return k0.E(PARSER, inputStream);
                }

                public static Cause parseFrom(InputStream inputStream, z zVar) throws IOException {
                    return k0.F(PARSER, inputStream, zVar);
                }

                public static Cause parseFrom(com.google.protobuf.k kVar) throws IOException {
                    return k0.C(PARSER, kVar);
                }

                public static Cause parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    return k0.D(PARSER, kVar, zVar);
                }
            }

            public interface CauseOrBuilder extends n1 {
                /* synthetic */ List findInitializationErrors();

                /* synthetic */ Map getAllFields();

                /* JADX INFO: renamed from: getDefaultInstanceForType */
                /* synthetic */ h1 mo5850getDefaultInstanceForType();

                /* JADX INFO: renamed from: getDefaultInstanceForType */
                /* bridge */ /* synthetic */ default k1 mo5850getDefaultInstanceForType() {
                    return super.getDefaultInstanceForType();
                }

                /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

                /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

                /* synthetic */ String getInitializationErrorString();

                /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

                /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

                /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

                Cause.Type getType();

                int getTypeValue();

                /* synthetic */ x2 getUnknownFields();

                /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

                /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

                /* synthetic */ boolean isInitialized();
            }

            class a extends com.google.protobuf.c<Change> {
                a() {
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public Change j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    Builder builderNewBuilder = Change.newBuilder();
                    try {
                        builderNewBuilder.m5839mergeFrom(kVar, zVar);
                        return builderNewBuilder.m5818buildPartial();
                    } catch (IOException e) {
                        throw new n0(e).k(builderNewBuilder.m5818buildPartial());
                    } catch (n0 e2) {
                        throw e2.k(builderNewBuilder.m5818buildPartial());
                    } catch (v2 e3) {
                        throw e3.a().k(builderNewBuilder.m5818buildPartial());
                    }
                }
            }

            public static Change getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_descriptor;
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.m5812toBuilder();
            }

            public static Change parseDelimitedFrom(InputStream inputStream) throws IOException {
                return k0.A(PARSER, inputStream);
            }

            public static Change parseFrom(ByteBuffer byteBuffer) throws n0 {
                return (Change) PARSER.i(byteBuffer);
            }

            public static y1<Change> parser() {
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
                if (!(obj instanceof Change)) {
                    return super/*com.google.protobuf.a*/.equals(obj);
                }
                Change change = (Change) obj;
                if (hasCause() != change.hasCause()) {
                    return false;
                }
                return (!hasCause() || getCause().equals(change.getCause())) && getPropertiesList().equals(change.getPropertiesList()) && getUnknownFields().equals(change.getUnknownFields());
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public Cause getCause() {
                Cause cause = this.cause_;
                return cause == null ? Cause.getDefaultInstance() : cause;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public CauseOrBuilder getCauseOrBuilder() {
                return getCause();
            }

            public y1<Change> getParserForType() {
                return PARSER;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public PropertyOuterClass.Property getProperties(int i) {
                return this.properties_.get(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public int getPropertiesCount() {
                return this.properties_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public List<PropertyOuterClass.Property> getPropertiesList() {
                return this.properties_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public PropertyOuterClass.PropertyOrBuilder getPropertiesOrBuilder(int i) {
                return this.properties_.get(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public List<? extends PropertyOuterClass.PropertyOrBuilder> getPropertiesOrBuilderList() {
                return this.properties_;
            }

            public int getSerializedSize() {
                int i = ((com.google.protobuf.a) this).memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iG = this.cause_ != null ? com.google.protobuf.m.G(1, getCause()) : 0;
                for (int i2 = 0; i2 < this.properties_.size(); i2++) {
                    iG += com.google.protobuf.m.G(2, this.properties_.get(i2));
                }
                int serializedSize = iG + getUnknownFields().getSerializedSize();
                ((com.google.protobuf.a) this).memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public final x2 getUnknownFields() {
                return ((k0) this).unknownFields;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            public boolean hasCause() {
                return this.cause_ != null;
            }

            public int hashCode() {
                int i = ((com.google.protobuf.b) this).memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (hasCause()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + getCause().hashCode();
                }
                if (getPropertiesCount() > 0) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getPropertiesList().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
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
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_fieldAccessorTable.d(Change.class, Builder.class);
            }

            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                if (this.cause_ != null) {
                    mVar.J0(1, getCause());
                }
                for (int i = 0; i < this.properties_.size(); i++) {
                    mVar.J0(2, this.properties_.get(i));
                }
                getUnknownFields().writeTo(mVar);
            }

            protected Object z(k0.h hVar) {
                return new Change();
            }

            public static final class Builder extends k0.b<Builder> implements ChangeOrBuilder {
                private int bitField0_;
                private l2<Cause, Cause.Builder, CauseOrBuilder> causeBuilder_;
                private Cause cause_;
                private g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> propertiesBuilder_;
                private List<PropertyOuterClass.Property> properties_;

                private void C() {
                    if ((this.bitField0_ & 1) == 0) {
                        this.properties_ = new ArrayList(this.properties_);
                        this.bitField0_ |= 1;
                    }
                }

                private l2<Cause, Cause.Builder, CauseOrBuilder> E() {
                    if (this.causeBuilder_ == null) {
                        this.causeBuilder_ = new l2<>(getCause(), p(), w());
                        this.cause_ = null;
                    }
                    return this.causeBuilder_;
                }

                private g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> F() {
                    if (this.propertiesBuilder_ == null) {
                        this.propertiesBuilder_ = new g2<>(this.properties_, (this.bitField0_ & 1) != 0, p(), w());
                        this.properties_ = null;
                    }
                    return this.propertiesBuilder_;
                }

                public static final com.google.protobuf.q.b getDescriptor() {
                    return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_descriptor;
                }

                public Builder addAllProperties(Iterable<? extends PropertyOuterClass.Property> iterable) {
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    if (g2Var != null) {
                        g2Var.b(iterable);
                        return this;
                    }
                    C();
                    com.google.protobuf.b.a.a(iterable, this.properties_);
                    z();
                    return this;
                }

                public Builder addProperties(PropertyOuterClass.Property property) {
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    if (g2Var != null) {
                        g2Var.f(property);
                        return this;
                    }
                    property.getClass();
                    C();
                    this.properties_.add(property);
                    z();
                    return this;
                }

                public PropertyOuterClass.Property.Builder addPropertiesBuilder() {
                    return F().d(PropertyOuterClass.Property.getDefaultInstance());
                }

                public Builder clearCause() {
                    if (this.causeBuilder_ == null) {
                        this.cause_ = null;
                        z();
                        return this;
                    }
                    this.cause_ = null;
                    this.causeBuilder_ = null;
                    return this;
                }

                public Builder clearProperties() {
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    if (g2Var != null) {
                        g2Var.h();
                        return this;
                    }
                    this.properties_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    z();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public Cause getCause() {
                    l2<Cause, Cause.Builder, CauseOrBuilder> l2Var = this.causeBuilder_;
                    if (l2Var != null) {
                        return l2Var.f();
                    }
                    Cause cause = this.cause_;
                    return cause == null ? Cause.getDefaultInstance() : cause;
                }

                public Cause.Builder getCauseBuilder() {
                    z();
                    return E().e();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public CauseOrBuilder getCauseOrBuilder() {
                    l2<Cause, Cause.Builder, CauseOrBuilder> l2Var = this.causeBuilder_;
                    if (l2Var != null) {
                        return (CauseOrBuilder) l2Var.g();
                    }
                    Cause cause = this.cause_;
                    return cause == null ? Cause.getDefaultInstance() : cause;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public com.google.protobuf.q.b getDescriptorForType() {
                    return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_descriptor;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public PropertyOuterClass.Property getProperties(int i) {
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    return g2Var == null ? this.properties_.get(i) : g2Var.o(i);
                }

                public PropertyOuterClass.Property.Builder getPropertiesBuilder(int i) {
                    return F().l(i);
                }

                public List<PropertyOuterClass.Property.Builder> getPropertiesBuilderList() {
                    return F().m();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public int getPropertiesCount() {
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    return g2Var == null ? this.properties_.size() : g2Var.n();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public List<PropertyOuterClass.Property> getPropertiesList() {
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    return g2Var == null ? Collections.unmodifiableList(this.properties_) : g2Var.q();
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public PropertyOuterClass.PropertyOrBuilder getPropertiesOrBuilder(int i) {
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    return g2Var == null ? this.properties_.get(i) : (PropertyOuterClass.PropertyOrBuilder) g2Var.r(i);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public List<? extends PropertyOuterClass.PropertyOrBuilder> getPropertiesOrBuilderList() {
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    return g2Var != null ? g2Var.s() : Collections.unmodifiableList(this.properties_);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public boolean hasCause() {
                    return (this.causeBuilder_ == null && this.cause_ == null) ? false : true;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public Builder mergeCause(Cause cause) {
                    l2<Cause, Cause.Builder, CauseOrBuilder> l2Var = this.causeBuilder_;
                    if (l2Var != null) {
                        l2Var.h(cause);
                        return this;
                    }
                    Cause cause2 = this.cause_;
                    if (cause2 != null) {
                        this.cause_ = Cause.newBuilder(cause2).mergeFrom(cause).m5860buildPartial();
                    } else {
                        this.cause_ = cause;
                    }
                    z();
                    return this;
                }

                protected k0.g r() {
                    return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_fieldAccessorTable.d(Change.class, Builder.class);
                }

                public Builder removeProperties(int i) {
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    if (g2Var != null) {
                        g2Var.w(i);
                        return this;
                    }
                    C();
                    this.properties_.remove(i);
                    z();
                    return this;
                }

                public Builder setCause(Cause cause) {
                    l2<Cause, Cause.Builder, CauseOrBuilder> l2Var = this.causeBuilder_;
                    if (l2Var != null) {
                        l2Var.j(cause);
                        return this;
                    }
                    cause.getClass();
                    this.cause_ = cause;
                    z();
                    return this;
                }

                public Builder setProperties(int i, PropertyOuterClass.Property property) {
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    if (g2Var != null) {
                        g2Var.x(i, property);
                        return this;
                    }
                    property.getClass();
                    C();
                    this.properties_.set(i, property);
                    z();
                    return this;
                }

                private Builder() {
                    this.properties_ = Collections.EMPTY_LIST;
                }

                /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5814addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.addRepeatedField(gVar, obj);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
                /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Change m5816build() throws v2 {
                    Change changeM5818buildPartial = m5818buildPartial();
                    if (changeM5818buildPartial.isInitialized()) {
                        return changeM5818buildPartial;
                    }
                    throw com.google.protobuf.a.a.k(changeM5818buildPartial);
                }

                /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Change m5818buildPartial() {
                    Change change = new Change(this);
                    l2<Cause, Cause.Builder, CauseOrBuilder> l2Var = this.causeBuilder_;
                    if (l2Var == null) {
                        change.cause_ = this.cause_;
                    } else {
                        change.cause_ = l2Var.b();
                    }
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    if (g2Var == null) {
                        if ((this.bitField0_ & 1) != 0) {
                            this.properties_ = Collections.unmodifiableList(this.properties_);
                            this.bitField0_ &= -2;
                        }
                        change.properties_ = this.properties_;
                    } else {
                        change.properties_ = g2Var.g();
                    }
                    y();
                    return change;
                }

                /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5824clearField(com.google.protobuf.q.g gVar) {
                    return (Builder) super.clearField(gVar);
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
                /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Change mo5808getDefaultInstanceForType() {
                    return Change.getDefaultInstance();
                }

                /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5844setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (Builder) super.setField(gVar, obj);
                }

                /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5846setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (Builder) super.setRepeatedField(gVar, i, obj);
                }

                /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m5848setUnknownFields(x2 x2Var) {
                    return (Builder) super.setUnknownFields(x2Var);
                }

                public PropertyOuterClass.Property.Builder addPropertiesBuilder(int i) {
                    return F().c(i, PropertyOuterClass.Property.getDefaultInstance());
                }

                /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5827clearOneof(com.google.protobuf.q.l lVar) {
                    return (Builder) super.clearOneof(lVar);
                }

                /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public final Builder m5842mergeUnknownFields(x2 x2Var) {
                    return (Builder) super.mergeUnknownFields(x2Var);
                }

                private Builder(k0.c cVar) {
                    super(cVar);
                    this.properties_ = Collections.EMPTY_LIST;
                }

                /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5822clear() {
                    super.clear();
                    if (this.causeBuilder_ == null) {
                        this.cause_ = null;
                    } else {
                        this.cause_ = null;
                        this.causeBuilder_ = null;
                    }
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    if (g2Var == null) {
                        this.properties_ = Collections.EMPTY_LIST;
                    } else {
                        this.properties_ = null;
                        g2Var.h();
                    }
                    this.bitField0_ &= -2;
                    return this;
                }

                public Builder setCause(Cause.Builder builder) {
                    l2<Cause, Cause.Builder, CauseOrBuilder> l2Var = this.causeBuilder_;
                    if (l2Var == null) {
                        this.cause_ = builder.m5858build();
                        z();
                        return this;
                    }
                    l2Var.j(builder.m5858build());
                    return this;
                }

                public Builder addProperties(int i, PropertyOuterClass.Property property) {
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    if (g2Var == null) {
                        property.getClass();
                        C();
                        this.properties_.add(i, property);
                        z();
                        return this;
                    }
                    g2Var.e(i, property);
                    return this;
                }

                /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5833clone() {
                    return (Builder) super.clone();
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5837mergeFrom(h1 h1Var) {
                    if (h1Var instanceof Change) {
                        return mergeFrom((Change) h1Var);
                    }
                    super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                    return this;
                }

                public Builder setProperties(int i, PropertyOuterClass.Property.Builder builder) {
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    if (g2Var == null) {
                        C();
                        this.properties_.set(i, builder.m8870build());
                        z();
                        return this;
                    }
                    g2Var.x(i, builder.m8870build());
                    return this;
                }

                public Builder mergeFrom(Change change) {
                    if (change == Change.getDefaultInstance()) {
                        return this;
                    }
                    if (change.hasCause()) {
                        mergeCause(change.getCause());
                    }
                    if (this.propertiesBuilder_ == null) {
                        if (!change.properties_.isEmpty()) {
                            if (this.properties_.isEmpty()) {
                                this.properties_ = change.properties_;
                                this.bitField0_ &= -2;
                            } else {
                                C();
                                this.properties_.addAll(change.properties_);
                            }
                            z();
                        }
                    } else if (!change.properties_.isEmpty()) {
                        if (this.propertiesBuilder_.u()) {
                            this.propertiesBuilder_.i();
                            this.propertiesBuilder_ = null;
                            this.properties_ = change.properties_;
                            this.bitField0_ &= -2;
                            this.propertiesBuilder_ = k0.alwaysUseFieldBuilders ? F() : null;
                        } else {
                            this.propertiesBuilder_.b(change.properties_);
                        }
                    }
                    m5842mergeUnknownFields(change.getUnknownFields());
                    z();
                    return this;
                }

                public Builder addProperties(PropertyOuterClass.Property.Builder builder) {
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    if (g2Var == null) {
                        C();
                        this.properties_.add(builder.m8870build());
                        z();
                        return this;
                    }
                    g2Var.f(builder.m8870build());
                    return this;
                }

                public Builder addProperties(int i, PropertyOuterClass.Property.Builder builder) {
                    g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                    if (g2Var == null) {
                        C();
                        this.properties_.add(i, builder.m8870build());
                        z();
                        return this;
                    }
                    g2Var.e(i, builder.m8870build());
                    return this;
                }

                /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
                public Builder m5839mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 10) {
                                        kVar.C(E().e(), zVar);
                                    } else if (iL != 18) {
                                        if (!super.A(kVar, zVar, iL)) {
                                        }
                                    } else {
                                        PropertyOuterClass.Property propertyB = kVar.B(PropertyOuterClass.Property.parser(), zVar);
                                        g2<PropertyOuterClass.Property, PropertyOuterClass.Property.Builder, PropertyOuterClass.PropertyOrBuilder> g2Var = this.propertiesBuilder_;
                                        if (g2Var == null) {
                                            C();
                                            this.properties_.add(propertyB);
                                        } else {
                                            g2Var.f(propertyB);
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

            private Change(k0.b<?> bVar) {
                super(bVar);
                this.memoizedIsInitialized = (byte) -1;
            }

            public static Builder newBuilder(Change change) {
                return DEFAULT_INSTANCE.m5812toBuilder().mergeFrom(change);
            }

            public static Change parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
                return (Change) PARSER.l(byteBuffer, zVar);
            }

            public static Change parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.B(PARSER, inputStream, zVar);
            }

            public static Change parseFrom(com.google.protobuf.j jVar) throws n0 {
                return (Change) PARSER.c(jVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReport.ChangeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
            public Change mo5808getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5810newBuilderForType() {
                return newBuilder();
            }

            /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5812toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            private Change() {
                this.memoizedIsInitialized = (byte) -1;
                this.properties_ = Collections.EMPTY_LIST;
            }

            public static Change parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
                return (Change) PARSER.b(jVar, zVar);
            }

            public static Change parseFrom(byte[] bArr) throws n0 {
                return (Change) PARSER.a(bArr);
            }

            public static Change parseFrom(byte[] bArr, z zVar) throws n0 {
                return (Change) PARSER.m(bArr, zVar);
            }

            public static Change parseFrom(InputStream inputStream) throws IOException {
                return k0.E(PARSER, inputStream);
            }

            public static Change parseFrom(InputStream inputStream, z zVar) throws IOException {
                return k0.F(PARSER, inputStream, zVar);
            }

            public static Change parseFrom(com.google.protobuf.k kVar) throws IOException {
                return k0.C(PARSER, kVar);
            }

            public static Change parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                return k0.D(PARSER, kVar, zVar);
            }
        }

        public interface ChangeOrBuilder extends n1 {
            /* synthetic */ List findInitializationErrors();

            /* synthetic */ Map getAllFields();

            Change.Cause getCause();

            Change.CauseOrBuilder getCauseOrBuilder();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* synthetic */ h1 mo5808getDefaultInstanceForType();

            /* JADX INFO: renamed from: getDefaultInstanceForType */
            /* bridge */ /* synthetic */ default k1 mo5808getDefaultInstanceForType() {
                return super.getDefaultInstanceForType();
            }

            /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

            /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

            /* synthetic */ String getInitializationErrorString();

            /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

            PropertyOuterClass.Property getProperties(int i);

            int getPropertiesCount();

            List<PropertyOuterClass.Property> getPropertiesList();

            PropertyOuterClass.PropertyOrBuilder getPropertiesOrBuilder(int i);

            List<? extends PropertyOuterClass.PropertyOrBuilder> getPropertiesOrBuilderList();

            /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

            /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

            /* synthetic */ x2 getUnknownFields();

            boolean hasCause();

            /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

            /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

            /* synthetic */ boolean isInitialized();
        }

        class a extends com.google.protobuf.c<ChangeReport> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public ChangeReport j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = ChangeReport.newBuilder();
                try {
                    builderNewBuilder.m5797mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5776buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5776buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5776buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5776buildPartial());
                }
            }
        }

        public static ChangeReport getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5770toBuilder();
        }

        public static ChangeReport parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static ChangeReport parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ChangeReport) PARSER.i(byteBuffer);
        }

        public static y1<ChangeReport> parser() {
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
            if (!(obj instanceof ChangeReport)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            ChangeReport changeReport = (ChangeReport) obj;
            if (hasChange() != changeReport.hasChange()) {
                return false;
            }
            return (!hasChange() || getChange().equals(changeReport.getChange())) && getUnknownFields().equals(changeReport.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
        public Change getChange() {
            Change change = this.change_;
            return change == null ? Change.getDefaultInstance() : change;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
        public ChangeOrBuilder getChangeOrBuilder() {
            return getChange();
        }

        public y1<ChangeReport> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = (this.change_ != null ? com.google.protobuf.m.G(1, getChange()) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iG;
            return iG;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
        public boolean hasChange() {
            return this.change_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasChange()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getChange().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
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
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_fieldAccessorTable.d(ChangeReport.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.change_ != null) {
                mVar.J0(1, getChange());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new ChangeReport();
        }

        public static final class Builder extends k0.b<Builder> implements ChangeReportOrBuilder {
            private l2<Change, Change.Builder, ChangeOrBuilder> changeBuilder_;
            private Change change_;

            private l2<Change, Change.Builder, ChangeOrBuilder> C() {
                if (this.changeBuilder_ == null) {
                    this.changeBuilder_ = new l2<>(getChange(), p(), w());
                    this.change_ = null;
                }
                return this.changeBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_descriptor;
            }

            public Builder clearChange() {
                if (this.changeBuilder_ == null) {
                    this.change_ = null;
                    z();
                    return this;
                }
                this.change_ = null;
                this.changeBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
            public Change getChange() {
                l2<Change, Change.Builder, ChangeOrBuilder> l2Var = this.changeBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                Change change = this.change_;
                return change == null ? Change.getDefaultInstance() : change;
            }

            public Change.Builder getChangeBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
            public ChangeOrBuilder getChangeOrBuilder() {
                l2<Change, Change.Builder, ChangeOrBuilder> l2Var = this.changeBuilder_;
                if (l2Var != null) {
                    return (ChangeOrBuilder) l2Var.g();
                }
                Change change = this.change_;
                return change == null ? Change.getDefaultInstance() : change;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
            public boolean hasChange() {
                return (this.changeBuilder_ == null && this.change_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeChange(Change change) {
                l2<Change, Change.Builder, ChangeOrBuilder> l2Var = this.changeBuilder_;
                if (l2Var != null) {
                    l2Var.h(change);
                    return this;
                }
                Change change2 = this.change_;
                if (change2 != null) {
                    this.change_ = Change.newBuilder(change2).mergeFrom(change).m5818buildPartial();
                } else {
                    this.change_ = change;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_fieldAccessorTable.d(ChangeReport.class, Builder.class);
            }

            public Builder setChange(Change change) {
                l2<Change, Change.Builder, ChangeOrBuilder> l2Var = this.changeBuilder_;
                if (l2Var != null) {
                    l2Var.j(change);
                    return this;
                }
                change.getClass();
                this.change_ = change;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5772addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ChangeReport m5774build() throws v2 {
                ChangeReport changeReportM5776buildPartial = m5776buildPartial();
                if (changeReportM5776buildPartial.isInitialized()) {
                    return changeReportM5776buildPartial;
                }
                throw com.google.protobuf.a.a.k(changeReportM5776buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ChangeReport m5776buildPartial() {
                ChangeReport changeReport = new ChangeReport(this);
                l2<Change, Change.Builder, ChangeOrBuilder> l2Var = this.changeBuilder_;
                if (l2Var == null) {
                    changeReport.change_ = this.change_;
                } else {
                    changeReport.change_ = l2Var.b();
                }
                y();
                return changeReport;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5782clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ChangeReport mo5766getDefaultInstanceForType() {
                return ChangeReport.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5802setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5804setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5806setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5785clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5800mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5780clear() {
                super.clear();
                if (this.changeBuilder_ == null) {
                    this.change_ = null;
                    return this;
                }
                this.change_ = null;
                this.changeBuilder_ = null;
                return this;
            }

            public Builder setChange(Change.Builder builder) {
                l2<Change, Change.Builder, ChangeOrBuilder> l2Var = this.changeBuilder_;
                if (l2Var == null) {
                    this.change_ = builder.m5816build();
                    z();
                    return this;
                }
                l2Var.j(builder.m5816build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5791clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5795mergeFrom(h1 h1Var) {
                if (h1Var instanceof ChangeReport) {
                    return mergeFrom((ChangeReport) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(ChangeReport changeReport) {
                if (changeReport == ChangeReport.getDefaultInstance()) {
                    return this;
                }
                if (changeReport.hasChange()) {
                    mergeChange(changeReport.getChange());
                }
                m5800mergeUnknownFields(changeReport.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5797mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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

        private ChangeReport(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(ChangeReport changeReport) {
            return DEFAULT_INSTANCE.m5770toBuilder().mergeFrom(changeReport);
        }

        public static ChangeReport parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ChangeReport) PARSER.l(byteBuffer, zVar);
        }

        public static ChangeReport parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static ChangeReport parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ChangeReport) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ChangeReportOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ChangeReport mo5766getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5768newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5770toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private ChangeReport() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ChangeReport parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (ChangeReport) PARSER.b(jVar, zVar);
        }

        public static ChangeReport parseFrom(byte[] bArr) throws n0 {
            return (ChangeReport) PARSER.a(bArr);
        }

        public static ChangeReport parseFrom(byte[] bArr, z zVar) throws n0 {
            return (ChangeReport) PARSER.m(bArr, zVar);
        }

        public static ChangeReport parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static ChangeReport parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static ChangeReport parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static ChangeReport parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ChangeReportOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        ChangeReport.Change getChange();

        ChangeReport.ChangeOrBuilder getChangeOrBuilder();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5766getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5766getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        boolean hasChange();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class CurrentDeviceMode extends k0 implements CurrentDeviceModeOrBuilder {
        public static final int CURRENTDEVICEMODE_FIELD_NUMBER = 1;
        private static final CurrentDeviceMode DEFAULT_INSTANCE = new CurrentDeviceMode();
        private static final y1<CurrentDeviceMode> PARSER = new a();
        private static final long serialVersionUID = 0;
        private int currentDeviceMode_;
        private byte memoizedIsInitialized;

        public enum CurrentDeviceModeEnum implements m0.c {
            INVALID_ENUM_VALUE(0),
            COLOR(1),
            ASLEEP(2),
            NOT_PROVISIONED(3),
            OTHER(4),
            UNRECOGNIZED(-1);

            public static final int ASLEEP_VALUE = 2;
            public static final int COLOR_VALUE = 1;
            public static final int INVALID_ENUM_VALUE_VALUE = 0;
            public static final int NOT_PROVISIONED_VALUE = 3;
            public static final int OTHER_VALUE = 4;
            private final int value;
            private static final m0.d<CurrentDeviceModeEnum> internalValueMap = new a();
            private static final CurrentDeviceModeEnum[] VALUES = values();

            class a implements m0.d<CurrentDeviceModeEnum> {
                a() {
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public CurrentDeviceModeEnum findValueByNumber(int i) {
                    return CurrentDeviceModeEnum.forNumber(i);
                }
            }

            CurrentDeviceModeEnum(int i) {
                this.value = i;
            }

            public static CurrentDeviceModeEnum forNumber(int i) {
                if (i == 0) {
                    return INVALID_ENUM_VALUE;
                }
                if (i == 1) {
                    return COLOR;
                }
                if (i == 2) {
                    return ASLEEP;
                }
                if (i == 3) {
                    return NOT_PROVISIONED;
                }
                if (i != 4) {
                    return null;
                }
                return OTHER;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return (com.google.protobuf.q.e) CurrentDeviceMode.getDescriptor().j().get(0);
            }

            public static m0.d<CurrentDeviceModeEnum> internalGetValueMap() {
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
            public static CurrentDeviceModeEnum valueOf(int i) {
                return forNumber(i);
            }

            public static CurrentDeviceModeEnum valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    if (fVar.f() == -1) {
                        return UNRECOGNIZED;
                    }
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        class a extends com.google.protobuf.c<CurrentDeviceMode> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public CurrentDeviceMode j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = CurrentDeviceMode.newBuilder();
                try {
                    builderNewBuilder.m5923mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5902buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5902buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5902buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5902buildPartial());
                }
            }
        }

        public static CurrentDeviceMode getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5896toBuilder();
        }

        public static CurrentDeviceMode parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static CurrentDeviceMode parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (CurrentDeviceMode) PARSER.i(byteBuffer);
        }

        public static y1<CurrentDeviceMode> parser() {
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
            if (!(obj instanceof CurrentDeviceMode)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            CurrentDeviceMode currentDeviceMode = (CurrentDeviceMode) obj;
            return this.currentDeviceMode_ == currentDeviceMode.currentDeviceMode_ && getUnknownFields().equals(currentDeviceMode.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
        public CurrentDeviceModeEnum getCurrentDeviceMode() {
            CurrentDeviceModeEnum currentDeviceModeEnumValueOf = CurrentDeviceModeEnum.valueOf(this.currentDeviceMode_);
            return currentDeviceModeEnumValueOf == null ? CurrentDeviceModeEnum.UNRECOGNIZED : currentDeviceModeEnumValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
        public int getCurrentDeviceModeValue() {
            return this.currentDeviceMode_;
        }

        public y1<CurrentDeviceMode> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.currentDeviceMode_ != CurrentDeviceModeEnum.INVALID_ENUM_VALUE.getNumber() ? com.google.protobuf.m.l(1, this.currentDeviceMode_) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iL;
            return iL;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.currentDeviceMode_) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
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
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_fieldAccessorTable.d(CurrentDeviceMode.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.currentDeviceMode_ != CurrentDeviceModeEnum.INVALID_ENUM_VALUE.getNumber()) {
                mVar.t0(1, this.currentDeviceMode_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new CurrentDeviceMode();
        }

        public static final class Builder extends k0.b<Builder> implements CurrentDeviceModeOrBuilder {
            private int currentDeviceMode_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_descriptor;
            }

            public Builder clearCurrentDeviceMode() {
                this.currentDeviceMode_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
            public CurrentDeviceModeEnum getCurrentDeviceMode() {
                CurrentDeviceModeEnum currentDeviceModeEnumValueOf = CurrentDeviceModeEnum.valueOf(this.currentDeviceMode_);
                return currentDeviceModeEnumValueOf == null ? CurrentDeviceModeEnum.UNRECOGNIZED : currentDeviceModeEnumValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
            public int getCurrentDeviceModeValue() {
                return this.currentDeviceMode_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_fieldAccessorTable.d(CurrentDeviceMode.class, Builder.class);
            }

            public Builder setCurrentDeviceMode(CurrentDeviceModeEnum currentDeviceModeEnum) {
                currentDeviceModeEnum.getClass();
                this.currentDeviceMode_ = currentDeviceModeEnum.getNumber();
                z();
                return this;
            }

            public Builder setCurrentDeviceModeValue(int i) {
                this.currentDeviceMode_ = i;
                z();
                return this;
            }

            private Builder() {
                this.currentDeviceMode_ = 0;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5898addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CurrentDeviceMode m5900build() throws v2 {
                CurrentDeviceMode currentDeviceModeM5902buildPartial = m5902buildPartial();
                if (currentDeviceModeM5902buildPartial.isInitialized()) {
                    return currentDeviceModeM5902buildPartial;
                }
                throw com.google.protobuf.a.a.k(currentDeviceModeM5902buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CurrentDeviceMode m5902buildPartial() {
                CurrentDeviceMode currentDeviceMode = new CurrentDeviceMode(this);
                currentDeviceMode.currentDeviceMode_ = this.currentDeviceMode_;
                y();
                return currentDeviceMode;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5908clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public CurrentDeviceMode mo5892getDefaultInstanceForType() {
                return CurrentDeviceMode.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5928setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5930setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5932setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5911clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5926mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.currentDeviceMode_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5906clear() {
                super.clear();
                this.currentDeviceMode_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5917clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5921mergeFrom(h1 h1Var) {
                if (h1Var instanceof CurrentDeviceMode) {
                    return mergeFrom((CurrentDeviceMode) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(CurrentDeviceMode currentDeviceMode) {
                if (currentDeviceMode == CurrentDeviceMode.getDefaultInstance()) {
                    return this;
                }
                if (currentDeviceMode.currentDeviceMode_ != 0) {
                    setCurrentDeviceModeValue(currentDeviceMode.getCurrentDeviceModeValue());
                }
                m5926mergeUnknownFields(currentDeviceMode.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5923mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.currentDeviceMode_ = kVar.u();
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

        private CurrentDeviceMode(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(CurrentDeviceMode currentDeviceMode) {
            return DEFAULT_INSTANCE.m5896toBuilder().mergeFrom(currentDeviceMode);
        }

        public static CurrentDeviceMode parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (CurrentDeviceMode) PARSER.l(byteBuffer, zVar);
        }

        public static CurrentDeviceMode parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static CurrentDeviceMode parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (CurrentDeviceMode) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.CurrentDeviceModeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public CurrentDeviceMode mo5892getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5894newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5896toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private CurrentDeviceMode() {
            this.memoizedIsInitialized = (byte) -1;
            this.currentDeviceMode_ = 0;
        }

        public static CurrentDeviceMode parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (CurrentDeviceMode) PARSER.b(jVar, zVar);
        }

        public static CurrentDeviceMode parseFrom(byte[] bArr) throws n0 {
            return (CurrentDeviceMode) PARSER.a(bArr);
        }

        public static CurrentDeviceMode parseFrom(byte[] bArr, z zVar) throws n0 {
            return (CurrentDeviceMode) PARSER.m(bArr, zVar);
        }

        public static CurrentDeviceMode parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static CurrentDeviceMode parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static CurrentDeviceMode parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static CurrentDeviceMode parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface CurrentDeviceModeOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        CurrentDeviceMode.CurrentDeviceModeEnum getCurrentDeviceMode();

        int getCurrentDeviceModeValue();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5892getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5892getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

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

    public static final class DeferredResponse extends k0 implements DeferredResponseOrBuilder {
        public static final int ESTIMATEDDEFERRALINSECONDS_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int estimatedDeferralInSeconds_;
        private byte memoizedIsInitialized;
        private static final DeferredResponse DEFAULT_INSTANCE = new DeferredResponse();
        private static final y1<DeferredResponse> PARSER = new a();

        class a extends com.google.protobuf.c<DeferredResponse> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public DeferredResponse j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = DeferredResponse.newBuilder();
                try {
                    builderNewBuilder.m5965mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5944buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5944buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5944buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5944buildPartial());
                }
            }
        }

        public static DeferredResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5938toBuilder();
        }

        public static DeferredResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static DeferredResponse parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (DeferredResponse) PARSER.i(byteBuffer);
        }

        public static y1<DeferredResponse> parser() {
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
            if (!(obj instanceof DeferredResponse)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            DeferredResponse deferredResponse = (DeferredResponse) obj;
            return getEstimatedDeferralInSeconds() == deferredResponse.getEstimatedDeferralInSeconds() && getUnknownFields().equals(deferredResponse.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
        public int getEstimatedDeferralInSeconds() {
            return this.estimatedDeferralInSeconds_;
        }

        public y1<DeferredResponse> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.estimatedDeferralInSeconds_;
            int iX = (i2 != 0 ? com.google.protobuf.m.X(1, i2) : 0) + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = iX;
            return iX;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getEstimatedDeferralInSeconds()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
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
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_fieldAccessorTable.d(DeferredResponse.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            int i = this.estimatedDeferralInSeconds_;
            if (i != 0) {
                mVar.Z0(1, i);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new DeferredResponse();
        }

        public static final class Builder extends k0.b<Builder> implements DeferredResponseOrBuilder {
            private int estimatedDeferralInSeconds_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_descriptor;
            }

            public Builder clearEstimatedDeferralInSeconds() {
                this.estimatedDeferralInSeconds_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
            public int getEstimatedDeferralInSeconds() {
                return this.estimatedDeferralInSeconds_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_fieldAccessorTable.d(DeferredResponse.class, Builder.class);
            }

            public Builder setEstimatedDeferralInSeconds(int i) {
                this.estimatedDeferralInSeconds_ = i;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5940addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeferredResponse m5942build() throws v2 {
                DeferredResponse deferredResponseM5944buildPartial = m5944buildPartial();
                if (deferredResponseM5944buildPartial.isInitialized()) {
                    return deferredResponseM5944buildPartial;
                }
                throw com.google.protobuf.a.a.k(deferredResponseM5944buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeferredResponse m5944buildPartial() {
                DeferredResponse deferredResponse = new DeferredResponse(this);
                deferredResponse.estimatedDeferralInSeconds_ = this.estimatedDeferralInSeconds_;
                y();
                return deferredResponse;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5950clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public DeferredResponse mo5934getDefaultInstanceForType() {
                return DeferredResponse.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5970setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5972setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5974setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5953clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m5968mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5948clear() {
                super.clear();
                this.estimatedDeferralInSeconds_ = 0;
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5959clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5963mergeFrom(h1 h1Var) {
                if (h1Var instanceof DeferredResponse) {
                    return mergeFrom((DeferredResponse) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(DeferredResponse deferredResponse) {
                if (deferredResponse == DeferredResponse.getDefaultInstance()) {
                    return this;
                }
                if (deferredResponse.getEstimatedDeferralInSeconds() != 0) {
                    setEstimatedDeferralInSeconds(deferredResponse.getEstimatedDeferralInSeconds());
                }
                m5968mergeUnknownFields(deferredResponse.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5965mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.estimatedDeferralInSeconds_ = kVar.M();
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

        private DeferredResponse(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(DeferredResponse deferredResponse) {
            return DEFAULT_INSTANCE.m5938toBuilder().mergeFrom(deferredResponse);
        }

        public static DeferredResponse parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (DeferredResponse) PARSER.l(byteBuffer, zVar);
        }

        public static DeferredResponse parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static DeferredResponse parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (DeferredResponse) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.DeferredResponseOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public DeferredResponse mo5934getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5936newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5938toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private DeferredResponse() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static DeferredResponse parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (DeferredResponse) PARSER.b(jVar, zVar);
        }

        public static DeferredResponse parseFrom(byte[] bArr) throws n0 {
            return (DeferredResponse) PARSER.a(bArr);
        }

        public static DeferredResponse parseFrom(byte[] bArr, z zVar) throws n0 {
            return (DeferredResponse) PARSER.m(bArr, zVar);
        }

        public static DeferredResponse parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static DeferredResponse parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static DeferredResponse parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static DeferredResponse parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface DeferredResponseOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5934getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5934getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        int getEstimatedDeferralInSeconds();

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

    public static final class ErrorResponse extends k0 implements ErrorResponseOrBuilder {
        public static final int ADDITIONALFIELDS_FIELD_NUMBER = 3;
        public static final int MESSAGE_FIELD_NUMBER = 2;
        public static final int TYPE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private com.google.protobuf.j additionalFields_;
        private byte memoizedIsInitialized;
        private volatile Object message_;
        private int type_;
        private static final ErrorResponse DEFAULT_INSTANCE = new ErrorResponse();
        private static final y1<ErrorResponse> PARSER = new a();

        public enum Type implements m0.c {
            INVALID_ENUM_VALUE(0),
            ALREADY_IN_OPERATION(1),
            BRIDGE_UNREACHABLE(2),
            ENDPOINT_BUSY(3),
            ENDPOINT_LOW_POWER(4),
            ENDPOINT_UNREACHABLE(5),
            EXPIRED_AUTHORIZATION_CREDENTIAL(6),
            FIRMWARE_OUT_OF_DATE(7),
            HARDWARE_MALFUNCTION(8),
            INTERNAL_ERROR(9),
            INVALID_AUTHORIZATION_CREDENTIAL(10),
            INVALID_DIRECTIVE(11),
            INVALID_VALUE(12),
            NO_SUCH_ENDPOINT(13),
            NOT_CALIBRATED(14),
            NOT_SUPPORTED_IN_CURRENT_MODE(15),
            NOT_IN_OPERATION(16),
            POWER_LEVEL_NOT_SUPPORTED(17),
            RATE_LIMIT_EXCEEDED(18),
            TEMPERATURE_VALUE_OUT_OF_RANGE(19),
            VALUE_OUT_OF_RANGE(20),
            UNRECOGNIZED(-1);

            public static final int ALREADY_IN_OPERATION_VALUE = 1;
            public static final int BRIDGE_UNREACHABLE_VALUE = 2;
            public static final int ENDPOINT_BUSY_VALUE = 3;
            public static final int ENDPOINT_LOW_POWER_VALUE = 4;
            public static final int ENDPOINT_UNREACHABLE_VALUE = 5;
            public static final int EXPIRED_AUTHORIZATION_CREDENTIAL_VALUE = 6;
            public static final int FIRMWARE_OUT_OF_DATE_VALUE = 7;
            public static final int HARDWARE_MALFUNCTION_VALUE = 8;
            public static final int INTERNAL_ERROR_VALUE = 9;
            public static final int INVALID_AUTHORIZATION_CREDENTIAL_VALUE = 10;
            public static final int INVALID_DIRECTIVE_VALUE = 11;
            public static final int INVALID_ENUM_VALUE_VALUE = 0;
            public static final int INVALID_VALUE_VALUE = 12;
            public static final int NOT_CALIBRATED_VALUE = 14;
            public static final int NOT_IN_OPERATION_VALUE = 16;
            public static final int NOT_SUPPORTED_IN_CURRENT_MODE_VALUE = 15;
            public static final int NO_SUCH_ENDPOINT_VALUE = 13;
            public static final int POWER_LEVEL_NOT_SUPPORTED_VALUE = 17;
            public static final int RATE_LIMIT_EXCEEDED_VALUE = 18;
            public static final int TEMPERATURE_VALUE_OUT_OF_RANGE_VALUE = 19;
            public static final int VALUE_OUT_OF_RANGE_VALUE = 20;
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
                        return ALREADY_IN_OPERATION;
                    case 2:
                        return BRIDGE_UNREACHABLE;
                    case 3:
                        return ENDPOINT_BUSY;
                    case 4:
                        return ENDPOINT_LOW_POWER;
                    case 5:
                        return ENDPOINT_UNREACHABLE;
                    case 6:
                        return EXPIRED_AUTHORIZATION_CREDENTIAL;
                    case 7:
                        return FIRMWARE_OUT_OF_DATE;
                    case 8:
                        return HARDWARE_MALFUNCTION;
                    case 9:
                        return INTERNAL_ERROR;
                    case 10:
                        return INVALID_AUTHORIZATION_CREDENTIAL;
                    case 11:
                        return INVALID_DIRECTIVE;
                    case 12:
                        return INVALID_VALUE;
                    case 13:
                        return NO_SUCH_ENDPOINT;
                    case 14:
                        return NOT_CALIBRATED;
                    case 15:
                        return NOT_SUPPORTED_IN_CURRENT_MODE;
                    case 16:
                        return NOT_IN_OPERATION;
                    case 17:
                        return POWER_LEVEL_NOT_SUPPORTED;
                    case 18:
                        return RATE_LIMIT_EXCEEDED;
                    case TEMPERATURE_VALUE_OUT_OF_RANGE_VALUE:
                        return TEMPERATURE_VALUE_OUT_OF_RANGE;
                    case 20:
                        return VALUE_OUT_OF_RANGE;
                    default:
                        return null;
                }
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return (com.google.protobuf.q.e) ErrorResponse.getDescriptor().j().get(0);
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

        class a extends com.google.protobuf.c<ErrorResponse> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public ErrorResponse j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = ErrorResponse.newBuilder();
                try {
                    builderNewBuilder.m6007mergeFrom(kVar, zVar);
                    return builderNewBuilder.m5986buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m5986buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m5986buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m5986buildPartial());
                }
            }
        }

        public static ErrorResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m5980toBuilder();
        }

        public static ErrorResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static ErrorResponse parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ErrorResponse) PARSER.i(byteBuffer);
        }

        public static y1<ErrorResponse> parser() {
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
            if (!(obj instanceof ErrorResponse)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            ErrorResponse errorResponse = (ErrorResponse) obj;
            return this.type_ == errorResponse.type_ && getMessage().equals(errorResponse.getMessage()) && getAdditionalFields().equals(errorResponse.getAdditionalFields()) && getUnknownFields().equals(errorResponse.getUnknownFields());
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
        public com.google.protobuf.j getAdditionalFields() {
            return this.additionalFields_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
        public String getMessage() {
            Object obj = this.message_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String strM = ((com.google.protobuf.j) obj).M();
            this.message_ = strM;
            return strM;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
        public com.google.protobuf.j getMessageBytes() {
            Object obj = this.message_;
            if (!(obj instanceof String)) {
                return (com.google.protobuf.j) obj;
            }
            com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
            this.message_ = jVarQ;
            return jVarQ;
        }

        public y1<ErrorResponse> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = this.type_ != Type.INVALID_ENUM_VALUE.getNumber() ? com.google.protobuf.m.l(1, this.type_) : 0;
            if (!k0.v(this.message_)) {
                iL += k0.l(2, this.message_);
            }
            if (!this.additionalFields_.isEmpty()) {
                iL += com.google.protobuf.m.h(3, this.additionalFields_);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
        public Type getType() {
            Type typeValueOf = Type.valueOf(this.type_);
            return typeValueOf == null ? Type.UNRECOGNIZED : typeValueOf;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.type_) * 37) + 2) * 53) + getMessage().hashCode()) * 37) + 3) * 53) + getAdditionalFields().hashCode()) * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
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
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_fieldAccessorTable.d(ErrorResponse.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.type_ != Type.INVALID_ENUM_VALUE.getNumber()) {
                mVar.t0(1, this.type_);
            }
            if (!k0.v(this.message_)) {
                k0.J(mVar, 2, this.message_);
            }
            if (!this.additionalFields_.isEmpty()) {
                mVar.p0(3, this.additionalFields_);
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new ErrorResponse();
        }

        public static final class Builder extends k0.b<Builder> implements ErrorResponseOrBuilder {
            private com.google.protobuf.j additionalFields_;
            private Object message_;
            private int type_;

            public static final com.google.protobuf.q.b getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_descriptor;
            }

            public Builder clearAdditionalFields() {
                this.additionalFields_ = ErrorResponse.getDefaultInstance().getAdditionalFields();
                z();
                return this;
            }

            public Builder clearMessage() {
                this.message_ = ErrorResponse.getDefaultInstance().getMessage();
                z();
                return this;
            }

            public Builder clearType() {
                this.type_ = 0;
                z();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            public com.google.protobuf.j getAdditionalFields() {
                return this.additionalFields_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            public String getMessage() {
                Object obj = this.message_;
                if (obj instanceof String) {
                    return (String) obj;
                }
                String strM = ((com.google.protobuf.j) obj).M();
                this.message_ = strM;
                return strM;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            public com.google.protobuf.j getMessageBytes() {
                Object obj = this.message_;
                if (!(obj instanceof String)) {
                    return (com.google.protobuf.j) obj;
                }
                com.google.protobuf.j jVarQ = com.google.protobuf.j.q((String) obj);
                this.message_ = jVarQ;
                return jVarQ;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            public Type getType() {
                Type typeValueOf = Type.valueOf(this.type_);
                return typeValueOf == null ? Type.UNRECOGNIZED : typeValueOf;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            public int getTypeValue() {
                return this.type_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_fieldAccessorTable.d(ErrorResponse.class, Builder.class);
            }

            public Builder setAdditionalFields(com.google.protobuf.j jVar) {
                jVar.getClass();
                this.additionalFields_ = jVar;
                z();
                return this;
            }

            public Builder setMessage(String str) {
                str.getClass();
                this.message_ = str;
                z();
                return this;
            }

            public Builder setMessageBytes(com.google.protobuf.j jVar) {
                jVar.getClass();
                com.google.protobuf.b.checkByteStringIsUtf8(jVar);
                this.message_ = jVar;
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

            private Builder() {
                this.type_ = 0;
                this.message_ = StringUtils.EMPTY;
                this.additionalFields_ = com.google.protobuf.j.b;
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5982addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ErrorResponse m5984build() throws v2 {
                ErrorResponse errorResponseM5986buildPartial = m5986buildPartial();
                if (errorResponseM5986buildPartial.isInitialized()) {
                    return errorResponseM5986buildPartial;
                }
                throw com.google.protobuf.a.a.k(errorResponseM5986buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ErrorResponse m5986buildPartial() {
                ErrorResponse errorResponse = new ErrorResponse(this);
                errorResponse.type_ = this.type_;
                errorResponse.message_ = this.message_;
                errorResponse.additionalFields_ = this.additionalFields_;
                y();
                return errorResponse;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5992clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ErrorResponse mo5976getDefaultInstanceForType() {
                return ErrorResponse.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6012setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6014setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6016setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5995clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6010mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m5990clear() {
                super.clear();
                this.type_ = 0;
                this.message_ = StringUtils.EMPTY;
                this.additionalFields_ = com.google.protobuf.j.b;
                return this;
            }

            private Builder(k0.c cVar) {
                super(cVar);
                this.type_ = 0;
                this.message_ = StringUtils.EMPTY;
                this.additionalFields_ = com.google.protobuf.j.b;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6001clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6005mergeFrom(h1 h1Var) {
                if (h1Var instanceof ErrorResponse) {
                    return mergeFrom((ErrorResponse) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(ErrorResponse errorResponse) {
                if (errorResponse == ErrorResponse.getDefaultInstance()) {
                    return this;
                }
                if (errorResponse.type_ != 0) {
                    setTypeValue(errorResponse.getTypeValue());
                }
                if (!errorResponse.getMessage().isEmpty()) {
                    this.message_ = errorResponse.message_;
                    z();
                }
                if (errorResponse.getAdditionalFields() != com.google.protobuf.j.b) {
                    setAdditionalFields(errorResponse.getAdditionalFields());
                }
                m6010mergeUnknownFields(errorResponse.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6007mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.message_ = kVar.K();
                                } else if (iL != 26) {
                                    if (!super.A(kVar, zVar, iL)) {
                                    }
                                } else {
                                    this.additionalFields_ = kVar.s();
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

        private ErrorResponse(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(ErrorResponse errorResponse) {
            return DEFAULT_INSTANCE.m5980toBuilder().mergeFrom(errorResponse);
        }

        public static ErrorResponse parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ErrorResponse) PARSER.l(byteBuffer, zVar);
        }

        public static ErrorResponse parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static ErrorResponse parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ErrorResponse) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ErrorResponseOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ErrorResponse mo5976getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5978newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m5980toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private ErrorResponse() {
            this.memoizedIsInitialized = (byte) -1;
            this.type_ = 0;
            this.message_ = StringUtils.EMPTY;
            this.additionalFields_ = com.google.protobuf.j.b;
        }

        public static ErrorResponse parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (ErrorResponse) PARSER.b(jVar, zVar);
        }

        public static ErrorResponse parseFrom(byte[] bArr) throws n0 {
            return (ErrorResponse) PARSER.a(bArr);
        }

        public static ErrorResponse parseFrom(byte[] bArr, z zVar) throws n0 {
            return (ErrorResponse) PARSER.m(bArr, zVar);
        }

        public static ErrorResponse parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static ErrorResponse parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static ErrorResponse parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static ErrorResponse parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ErrorResponseOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        com.google.protobuf.j getAdditionalFields();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo5976getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo5976getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        String getMessage();

        com.google.protobuf.j getMessageBytes();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        ErrorResponse.Type getType();

        int getTypeValue();

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class ReportState extends k0 implements ReportStateOrBuilder {
        private static final ReportState DEFAULT_INSTANCE = new ReportState();
        private static final y1<ReportState> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<ReportState> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public ReportState j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = ReportState.newBuilder();
                try {
                    builderNewBuilder.m6049mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6028buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6028buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6028buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6028buildPartial());
                }
            }
        }

        public static ReportState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6022toBuilder();
        }

        public static ReportState parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static ReportState parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ReportState) PARSER.i(byteBuffer);
        }

        public static y1<ReportState> parser() {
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
            if (obj instanceof ReportState) {
                return getUnknownFields().equals(((ReportState) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<ReportState> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ReportStateOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ReportStateOrBuilder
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
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_fieldAccessorTable.d(ReportState.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new ReportState();
        }

        public static final class Builder extends k0.b<Builder> implements ReportStateOrBuilder {
            public static final com.google.protobuf.q.b getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ReportStateOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ReportStateOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_fieldAccessorTable.d(ReportState.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6024addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ReportState m6026build() throws v2 {
                ReportState reportStateM6028buildPartial = m6028buildPartial();
                if (reportStateM6028buildPartial.isInitialized()) {
                    return reportStateM6028buildPartial;
                }
                throw com.google.protobuf.a.a.k(reportStateM6028buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ReportState m6028buildPartial() {
                ReportState reportState = new ReportState(this);
                y();
                return reportState;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6034clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ReportStateOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ReportState mo6018getDefaultInstanceForType() {
                return ReportState.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6054setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6056setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6058setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6037clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6052mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6032clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6043clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6047mergeFrom(h1 h1Var) {
                if (h1Var instanceof ReportState) {
                    return mergeFrom((ReportState) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(ReportState reportState) {
                if (reportState == ReportState.getDefaultInstance()) {
                    return this;
                }
                m6052mergeUnknownFields(reportState.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6049mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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

        private ReportState(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(ReportState reportState) {
            return DEFAULT_INSTANCE.m6022toBuilder().mergeFrom(reportState);
        }

        public static ReportState parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ReportState) PARSER.l(byteBuffer, zVar);
        }

        public static ReportState parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static ReportState parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ReportState) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ReportStateOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ReportState mo6018getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6020newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6022toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private ReportState() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ReportState parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (ReportState) PARSER.b(jVar, zVar);
        }

        public static ReportState parseFrom(byte[] bArr) throws n0 {
            return (ReportState) PARSER.a(bArr);
        }

        public static ReportState parseFrom(byte[] bArr, z zVar) throws n0 {
            return (ReportState) PARSER.m(bArr, zVar);
        }

        public static ReportState parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static ReportState parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static ReportState parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static ReportState parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ReportStateOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6018getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6018getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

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

    public static final class Response extends k0 implements ResponseOrBuilder {
        private static final Response DEFAULT_INSTANCE = new Response();
        private static final y1<Response> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<Response> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public Response j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = Response.newBuilder();
                try {
                    builderNewBuilder.m6091mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6070buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6070buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6070buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6070buildPartial());
                }
            }
        }

        public static Response getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6064toBuilder();
        }

        public static Response parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static Response parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (Response) PARSER.i(byteBuffer);
        }

        public static y1<Response> parser() {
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
            if (obj instanceof Response) {
                return getUnknownFields().equals(((Response) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<Response> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ResponseOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ResponseOrBuilder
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
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_fieldAccessorTable.d(Response.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new Response();
        }

        public static final class Builder extends k0.b<Builder> implements ResponseOrBuilder {
            public static final com.google.protobuf.q.b getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ResponseOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ResponseOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_fieldAccessorTable.d(Response.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6066addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Response m6068build() throws v2 {
                Response responseM6070buildPartial = m6070buildPartial();
                if (responseM6070buildPartial.isInitialized()) {
                    return responseM6070buildPartial;
                }
                throw com.google.protobuf.a.a.k(responseM6070buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Response m6070buildPartial() {
                Response response = new Response(this);
                y();
                return response;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6076clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ResponseOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Response mo6060getDefaultInstanceForType() {
                return Response.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6096setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6098setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6100setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6079clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6094mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6074clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6085clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6089mergeFrom(h1 h1Var) {
                if (h1Var instanceof Response) {
                    return mergeFrom((Response) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(Response response) {
                if (response == Response.getDefaultInstance()) {
                    return this;
                }
                m6094mergeUnknownFields(response.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6091mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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

        private Response(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(Response response) {
            return DEFAULT_INSTANCE.m6064toBuilder().mergeFrom(response);
        }

        public static Response parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (Response) PARSER.l(byteBuffer, zVar);
        }

        public static Response parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static Response parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (Response) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ResponseOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public Response mo6060getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6062newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6064toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private Response() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Response parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (Response) PARSER.b(jVar, zVar);
        }

        public static Response parseFrom(byte[] bArr) throws n0 {
            return (Response) PARSER.a(bArr);
        }

        public static Response parseFrom(byte[] bArr, z zVar) throws n0 {
            return (Response) PARSER.m(bArr, zVar);
        }

        public static Response parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static Response parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static Response parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static Response parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ResponseOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6060getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6060getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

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

    public static final class StateReport extends k0 implements StateReportOrBuilder {
        private static final StateReport DEFAULT_INSTANCE = new StateReport();
        private static final y1<StateReport> PARSER = new a();
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;

        class a extends com.google.protobuf.c<StateReport> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public StateReport j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = StateReport.newBuilder();
                try {
                    builderNewBuilder.m6133mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6112buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6112buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6112buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6112buildPartial());
                }
            }
        }

        public static StateReport getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6106toBuilder();
        }

        public static StateReport parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static StateReport parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (StateReport) PARSER.i(byteBuffer);
        }

        public static y1<StateReport> parser() {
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
            if (obj instanceof StateReport) {
                return getUnknownFields().equals(((StateReport) obj).getUnknownFields());
            }
            return super/*com.google.protobuf.a*/.equals(obj);
        }

        public y1<StateReport> getParserForType() {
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.StateReportOrBuilder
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.StateReportOrBuilder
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
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_fieldAccessorTable.d(StateReport.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new StateReport();
        }

        public static final class Builder extends k0.b<Builder> implements StateReportOrBuilder {
            public static final com.google.protobuf.q.b getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.StateReportOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.StateReportOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            protected k0.g r() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_fieldAccessorTable.d(StateReport.class, Builder.class);
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6108addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StateReport m6110build() throws v2 {
                StateReport stateReportM6112buildPartial = m6112buildPartial();
                if (stateReportM6112buildPartial.isInitialized()) {
                    return stateReportM6112buildPartial;
                }
                throw com.google.protobuf.a.a.k(stateReportM6112buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StateReport m6112buildPartial() {
                StateReport stateReport = new StateReport(this);
                y();
                return stateReport;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6118clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.StateReportOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public StateReport mo6102getDefaultInstanceForType() {
                return StateReport.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6138setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6140setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6142setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6121clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6136mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6116clear() {
                super.clear();
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6127clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6131mergeFrom(h1 h1Var) {
                if (h1Var instanceof StateReport) {
                    return mergeFrom((StateReport) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(StateReport stateReport) {
                if (stateReport == StateReport.getDefaultInstance()) {
                    return this;
                }
                m6136mergeUnknownFields(stateReport.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6133mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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

        private StateReport(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(StateReport stateReport) {
            return DEFAULT_INSTANCE.m6106toBuilder().mergeFrom(stateReport);
        }

        public static StateReport parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (StateReport) PARSER.l(byteBuffer, zVar);
        }

        public static StateReport parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static StateReport parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (StateReport) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.StateReportOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public StateReport mo6102getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6104newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6106toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private StateReport() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static StateReport parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (StateReport) PARSER.b(jVar, zVar);
        }

        public static StateReport parseFrom(byte[] bArr) throws n0 {
            return (StateReport) PARSER.a(bArr);
        }

        public static StateReport parseFrom(byte[] bArr, z zVar) throws n0 {
            return (StateReport) PARSER.m(bArr, zVar);
        }

        public static StateReport parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static StateReport parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static StateReport parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static StateReport parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface StateReportOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6102getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6102getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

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

    public static final class ValidRange extends k0 implements ValidRangeOrBuilder {
        public static final int MAXIMUMVALUE_FIELD_NUMBER = 2;
        public static final int MINIMUMVALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private NumberOuterClass.Number maximumValue_;
        private byte memoizedIsInitialized;
        private NumberOuterClass.Number minimumValue_;
        private static final ValidRange DEFAULT_INSTANCE = new ValidRange();
        private static final y1<ValidRange> PARSER = new a();

        class a extends com.google.protobuf.c<ValidRange> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public ValidRange j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = ValidRange.newBuilder();
                try {
                    builderNewBuilder.m6175mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6154buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6154buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6154buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6154buildPartial());
                }
            }
        }

        public static ValidRange getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6148toBuilder();
        }

        public static ValidRange parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static ValidRange parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ValidRange) PARSER.i(byteBuffer);
        }

        public static y1<ValidRange> parser() {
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
            if (!(obj instanceof ValidRange)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            ValidRange validRange = (ValidRange) obj;
            if (hasMinimumValue() != validRange.hasMinimumValue()) {
                return false;
            }
            if ((!hasMinimumValue() || getMinimumValue().equals(validRange.getMinimumValue())) && hasMaximumValue() == validRange.hasMaximumValue()) {
                return (!hasMaximumValue() || getMaximumValue().equals(validRange.getMaximumValue())) && getUnknownFields().equals(validRange.getUnknownFields());
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        public NumberOuterClass.Number getMaximumValue() {
            NumberOuterClass.Number number = this.maximumValue_;
            return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        public NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder() {
            return getMaximumValue();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        public NumberOuterClass.Number getMinimumValue() {
            NumberOuterClass.Number number = this.minimumValue_;
            return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        public NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder() {
            return getMinimumValue();
        }

        public y1<ValidRange> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = this.minimumValue_ != null ? com.google.protobuf.m.G(1, getMinimumValue()) : 0;
            if (this.maximumValue_ != null) {
                iG += com.google.protobuf.m.G(2, getMaximumValue());
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        public boolean hasMaximumValue() {
            return this.maximumValue_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        public boolean hasMinimumValue() {
            return this.minimumValue_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasMinimumValue()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getMinimumValue().hashCode();
            }
            if (hasMaximumValue()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getMaximumValue().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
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
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_fieldAccessorTable.d(ValidRange.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.minimumValue_ != null) {
                mVar.J0(1, getMinimumValue());
            }
            if (this.maximumValue_ != null) {
                mVar.J0(2, getMaximumValue());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new ValidRange();
        }

        public static final class Builder extends k0.b<Builder> implements ValidRangeOrBuilder {
            private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> maximumValueBuilder_;
            private NumberOuterClass.Number maximumValue_;
            private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> minimumValueBuilder_;
            private NumberOuterClass.Number minimumValue_;

            private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> C() {
                if (this.maximumValueBuilder_ == null) {
                    this.maximumValueBuilder_ = new l2<>(getMaximumValue(), p(), w());
                    this.maximumValue_ = null;
                }
                return this.maximumValueBuilder_;
            }

            private l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> E() {
                if (this.minimumValueBuilder_ == null) {
                    this.minimumValueBuilder_ = new l2<>(getMinimumValue(), p(), w());
                    this.minimumValue_ = null;
                }
                return this.minimumValueBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_descriptor;
            }

            public Builder clearMaximumValue() {
                if (this.maximumValueBuilder_ == null) {
                    this.maximumValue_ = null;
                    z();
                    return this;
                }
                this.maximumValue_ = null;
                this.maximumValueBuilder_ = null;
                return this;
            }

            public Builder clearMinimumValue() {
                if (this.minimumValueBuilder_ == null) {
                    this.minimumValue_ = null;
                    z();
                    return this;
                }
                this.minimumValue_ = null;
                this.minimumValueBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public NumberOuterClass.Number getMaximumValue() {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.maximumValueBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                NumberOuterClass.Number number = this.maximumValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            public NumberOuterClass.Number.Builder getMaximumValueBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder() {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.maximumValueBuilder_;
                if (l2Var != null) {
                    return (NumberOuterClass.NumberOrBuilder) l2Var.g();
                }
                NumberOuterClass.Number number = this.maximumValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public NumberOuterClass.Number getMinimumValue() {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                NumberOuterClass.Number number = this.minimumValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            public NumberOuterClass.Number.Builder getMinimumValueBuilder() {
                z();
                return E().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder() {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                if (l2Var != null) {
                    return (NumberOuterClass.NumberOrBuilder) l2Var.g();
                }
                NumberOuterClass.Number number = this.minimumValue_;
                return number == null ? NumberOuterClass.Number.getDefaultInstance() : number;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public boolean hasMaximumValue() {
                return (this.maximumValueBuilder_ == null && this.maximumValue_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public boolean hasMinimumValue() {
                return (this.minimumValueBuilder_ == null && this.minimumValue_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeMaximumValue(NumberOuterClass.Number number) {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.maximumValueBuilder_;
                if (l2Var != null) {
                    l2Var.h(number);
                    return this;
                }
                NumberOuterClass.Number number2 = this.maximumValue_;
                if (number2 != null) {
                    this.maximumValue_ = NumberOuterClass.Number.newBuilder(number2).mergeFrom(number).m8829buildPartial();
                } else {
                    this.maximumValue_ = number;
                }
                z();
                return this;
            }

            public Builder mergeMinimumValue(NumberOuterClass.Number number) {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                if (l2Var != null) {
                    l2Var.h(number);
                    return this;
                }
                NumberOuterClass.Number number2 = this.minimumValue_;
                if (number2 != null) {
                    this.minimumValue_ = NumberOuterClass.Number.newBuilder(number2).mergeFrom(number).m8829buildPartial();
                } else {
                    this.minimumValue_ = number;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_fieldAccessorTable.d(ValidRange.class, Builder.class);
            }

            public Builder setMaximumValue(NumberOuterClass.Number number) {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.maximumValueBuilder_;
                if (l2Var != null) {
                    l2Var.j(number);
                    return this;
                }
                number.getClass();
                this.maximumValue_ = number;
                z();
                return this;
            }

            public Builder setMinimumValue(NumberOuterClass.Number number) {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                if (l2Var != null) {
                    l2Var.j(number);
                    return this;
                }
                number.getClass();
                this.minimumValue_ = number;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6150addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ValidRange m6152build() throws v2 {
                ValidRange validRangeM6154buildPartial = m6154buildPartial();
                if (validRangeM6154buildPartial.isInitialized()) {
                    return validRangeM6154buildPartial;
                }
                throw com.google.protobuf.a.a.k(validRangeM6154buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ValidRange m6154buildPartial() {
                ValidRange validRange = new ValidRange(this);
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                if (l2Var == null) {
                    validRange.minimumValue_ = this.minimumValue_;
                } else {
                    validRange.minimumValue_ = l2Var.b();
                }
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var2 = this.maximumValueBuilder_;
                if (l2Var2 == null) {
                    validRange.maximumValue_ = this.maximumValue_;
                } else {
                    validRange.maximumValue_ = l2Var2.b();
                }
                y();
                return validRange;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6160clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ValidRange mo6144getDefaultInstanceForType() {
                return ValidRange.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6180setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6182setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6184setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6163clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6178mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6158clear() {
                super.clear();
                if (this.minimumValueBuilder_ == null) {
                    this.minimumValue_ = null;
                } else {
                    this.minimumValue_ = null;
                    this.minimumValueBuilder_ = null;
                }
                if (this.maximumValueBuilder_ == null) {
                    this.maximumValue_ = null;
                    return this;
                }
                this.maximumValue_ = null;
                this.maximumValueBuilder_ = null;
                return this;
            }

            public Builder setMaximumValue(NumberOuterClass.Number.Builder builder) {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.maximumValueBuilder_;
                if (l2Var == null) {
                    this.maximumValue_ = builder.m8827build();
                    z();
                    return this;
                }
                l2Var.j(builder.m8827build());
                return this;
            }

            public Builder setMinimumValue(NumberOuterClass.Number.Builder builder) {
                l2<NumberOuterClass.Number, NumberOuterClass.Number.Builder, NumberOuterClass.NumberOrBuilder> l2Var = this.minimumValueBuilder_;
                if (l2Var == null) {
                    this.minimumValue_ = builder.m8827build();
                    z();
                    return this;
                }
                l2Var.j(builder.m8827build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6169clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6173mergeFrom(h1 h1Var) {
                if (h1Var instanceof ValidRange) {
                    return mergeFrom((ValidRange) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(ValidRange validRange) {
                if (validRange == ValidRange.getDefaultInstance()) {
                    return this;
                }
                if (validRange.hasMinimumValue()) {
                    mergeMinimumValue(validRange.getMinimumValue());
                }
                if (validRange.hasMaximumValue()) {
                    mergeMaximumValue(validRange.getMaximumValue());
                }
                m6178mergeUnknownFields(validRange.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6175mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    kVar.C(E().e(), zVar);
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

        private ValidRange(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(ValidRange validRange) {
            return DEFAULT_INSTANCE.m6148toBuilder().mergeFrom(validRange);
        }

        public static ValidRange parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ValidRange) PARSER.l(byteBuffer, zVar);
        }

        public static ValidRange parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static ValidRange parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ValidRange) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidRangeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ValidRange mo6144getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6146newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6148toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private ValidRange() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ValidRange parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (ValidRange) PARSER.b(jVar, zVar);
        }

        public static ValidRange parseFrom(byte[] bArr) throws n0 {
            return (ValidRange) PARSER.a(bArr);
        }

        public static ValidRange parseFrom(byte[] bArr, z zVar) throws n0 {
            return (ValidRange) PARSER.m(bArr, zVar);
        }

        public static ValidRange parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static ValidRange parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static ValidRange parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static ValidRange parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ValidRangeOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6144getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6144getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        NumberOuterClass.Number getMaximumValue();

        NumberOuterClass.NumberOrBuilder getMaximumValueOrBuilder();

        NumberOuterClass.Number getMinimumValue();

        NumberOuterClass.NumberOrBuilder getMinimumValueOrBuilder();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        boolean hasMaximumValue();

        boolean hasMinimumValue();

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    public static final class ValidTemperatureRange extends k0 implements ValidTemperatureRangeOrBuilder {
        public static final int MAXIMUMVALUE_FIELD_NUMBER = 2;
        public static final int MINIMUMVALUE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private AlexaTemperatureSensor.Temperature maximumValue_;
        private byte memoizedIsInitialized;
        private AlexaTemperatureSensor.Temperature minimumValue_;
        private static final ValidTemperatureRange DEFAULT_INSTANCE = new ValidTemperatureRange();
        private static final y1<ValidTemperatureRange> PARSER = new a();

        class a extends com.google.protobuf.c<ValidTemperatureRange> {
            a() {
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.n0 */
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public ValidTemperatureRange j(com.google.protobuf.k kVar, z zVar) throws n0 {
                Builder builderNewBuilder = ValidTemperatureRange.newBuilder();
                try {
                    builderNewBuilder.m6217mergeFrom(kVar, zVar);
                    return builderNewBuilder.m6196buildPartial();
                } catch (IOException e) {
                    throw new n0(e).k(builderNewBuilder.m6196buildPartial());
                } catch (n0 e2) {
                    throw e2.k(builderNewBuilder.m6196buildPartial());
                } catch (v2 e3) {
                    throw e3.a().k(builderNewBuilder.m6196buildPartial());
                }
            }
        }

        public static ValidTemperatureRange getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_descriptor;
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m6190toBuilder();
        }

        public static ValidTemperatureRange parseDelimitedFrom(InputStream inputStream) throws IOException {
            return k0.A(PARSER, inputStream);
        }

        public static ValidTemperatureRange parseFrom(ByteBuffer byteBuffer) throws n0 {
            return (ValidTemperatureRange) PARSER.i(byteBuffer);
        }

        public static y1<ValidTemperatureRange> parser() {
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
            if (!(obj instanceof ValidTemperatureRange)) {
                return super/*com.google.protobuf.a*/.equals(obj);
            }
            ValidTemperatureRange validTemperatureRange = (ValidTemperatureRange) obj;
            if (hasMinimumValue() != validTemperatureRange.hasMinimumValue()) {
                return false;
            }
            if ((!hasMinimumValue() || getMinimumValue().equals(validTemperatureRange.getMinimumValue())) && hasMaximumValue() == validTemperatureRange.hasMaximumValue()) {
                return (!hasMaximumValue() || getMaximumValue().equals(validTemperatureRange.getMaximumValue())) && getUnknownFields().equals(validTemperatureRange.getUnknownFields());
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        public AlexaTemperatureSensor.Temperature getMaximumValue() {
            AlexaTemperatureSensor.Temperature temperature = this.maximumValue_;
            return temperature == null ? AlexaTemperatureSensor.Temperature.getDefaultInstance() : temperature;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        public AlexaTemperatureSensor.TemperatureOrBuilder getMaximumValueOrBuilder() {
            return getMaximumValue();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        public AlexaTemperatureSensor.Temperature getMinimumValue() {
            AlexaTemperatureSensor.Temperature temperature = this.minimumValue_;
            return temperature == null ? AlexaTemperatureSensor.Temperature.getDefaultInstance() : temperature;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        public AlexaTemperatureSensor.TemperatureOrBuilder getMinimumValueOrBuilder() {
            return getMinimumValue();
        }

        public y1<ValidTemperatureRange> getParserForType() {
            return PARSER;
        }

        public int getSerializedSize() {
            int i = ((com.google.protobuf.a) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = this.minimumValue_ != null ? com.google.protobuf.m.G(1, getMinimumValue()) : 0;
            if (this.maximumValue_ != null) {
                iG += com.google.protobuf.m.G(2, getMaximumValue());
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            ((com.google.protobuf.a) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        public final x2 getUnknownFields() {
            return ((k0) this).unknownFields;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        public boolean hasMaximumValue() {
            return this.maximumValue_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        public boolean hasMinimumValue() {
            return this.minimumValue_ != null;
        }

        public int hashCode() {
            int i = ((com.google.protobuf.b) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasMinimumValue()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getMinimumValue().hashCode();
            }
            if (hasMaximumValue()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getMaximumValue().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((com.google.protobuf.b) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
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
            return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_fieldAccessorTable.d(ValidTemperatureRange.class, Builder.class);
        }

        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if (this.minimumValue_ != null) {
                mVar.J0(1, getMinimumValue());
            }
            if (this.maximumValue_ != null) {
                mVar.J0(2, getMaximumValue());
            }
            getUnknownFields().writeTo(mVar);
        }

        protected Object z(k0.h hVar) {
            return new ValidTemperatureRange();
        }

        public static final class Builder extends k0.b<Builder> implements ValidTemperatureRangeOrBuilder {
            private l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> maximumValueBuilder_;
            private AlexaTemperatureSensor.Temperature maximumValue_;
            private l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> minimumValueBuilder_;
            private AlexaTemperatureSensor.Temperature minimumValue_;

            private l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> C() {
                if (this.maximumValueBuilder_ == null) {
                    this.maximumValueBuilder_ = new l2<>(getMaximumValue(), p(), w());
                    this.maximumValue_ = null;
                }
                return this.maximumValueBuilder_;
            }

            private l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> E() {
                if (this.minimumValueBuilder_ == null) {
                    this.minimumValueBuilder_ = new l2<>(getMinimumValue(), p(), w());
                    this.minimumValue_ = null;
                }
                return this.minimumValueBuilder_;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_descriptor;
            }

            public Builder clearMaximumValue() {
                if (this.maximumValueBuilder_ == null) {
                    this.maximumValue_ = null;
                    z();
                    return this;
                }
                this.maximumValue_ = null;
                this.maximumValueBuilder_ = null;
                return this;
            }

            public Builder clearMinimumValue() {
                if (this.minimumValueBuilder_ == null) {
                    this.minimumValue_ = null;
                    z();
                    return this;
                }
                this.minimumValue_ = null;
                this.minimumValueBuilder_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public com.google.protobuf.q.b getDescriptorForType() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public AlexaTemperatureSensor.Temperature getMaximumValue() {
                l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> l2Var = this.maximumValueBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                AlexaTemperatureSensor.Temperature temperature = this.maximumValue_;
                return temperature == null ? AlexaTemperatureSensor.Temperature.getDefaultInstance() : temperature;
            }

            public AlexaTemperatureSensor.Temperature.Builder getMaximumValueBuilder() {
                z();
                return C().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public AlexaTemperatureSensor.TemperatureOrBuilder getMaximumValueOrBuilder() {
                l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> l2Var = this.maximumValueBuilder_;
                if (l2Var != null) {
                    return (AlexaTemperatureSensor.TemperatureOrBuilder) l2Var.g();
                }
                AlexaTemperatureSensor.Temperature temperature = this.maximumValue_;
                return temperature == null ? AlexaTemperatureSensor.Temperature.getDefaultInstance() : temperature;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public AlexaTemperatureSensor.Temperature getMinimumValue() {
                l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> l2Var = this.minimumValueBuilder_;
                if (l2Var != null) {
                    return l2Var.f();
                }
                AlexaTemperatureSensor.Temperature temperature = this.minimumValue_;
                return temperature == null ? AlexaTemperatureSensor.Temperature.getDefaultInstance() : temperature;
            }

            public AlexaTemperatureSensor.Temperature.Builder getMinimumValueBuilder() {
                z();
                return E().e();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public AlexaTemperatureSensor.TemperatureOrBuilder getMinimumValueOrBuilder() {
                l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> l2Var = this.minimumValueBuilder_;
                if (l2Var != null) {
                    return (AlexaTemperatureSensor.TemperatureOrBuilder) l2Var.g();
                }
                AlexaTemperatureSensor.Temperature temperature = this.minimumValue_;
                return temperature == null ? AlexaTemperatureSensor.Temperature.getDefaultInstance() : temperature;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public boolean hasMaximumValue() {
                return (this.maximumValueBuilder_ == null && this.maximumValue_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public boolean hasMinimumValue() {
                return (this.minimumValueBuilder_ == null && this.minimumValue_ == null) ? false : true;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public Builder mergeMaximumValue(AlexaTemperatureSensor.Temperature temperature) {
                l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> l2Var = this.maximumValueBuilder_;
                if (l2Var != null) {
                    l2Var.h(temperature);
                    return this;
                }
                AlexaTemperatureSensor.Temperature temperature2 = this.maximumValue_;
                if (temperature2 != null) {
                    this.maximumValue_ = AlexaTemperatureSensor.Temperature.newBuilder(temperature2).mergeFrom(temperature).m8423buildPartial();
                } else {
                    this.maximumValue_ = temperature;
                }
                z();
                return this;
            }

            public Builder mergeMinimumValue(AlexaTemperatureSensor.Temperature temperature) {
                l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> l2Var = this.minimumValueBuilder_;
                if (l2Var != null) {
                    l2Var.h(temperature);
                    return this;
                }
                AlexaTemperatureSensor.Temperature temperature2 = this.minimumValue_;
                if (temperature2 != null) {
                    this.minimumValue_ = AlexaTemperatureSensor.Temperature.newBuilder(temperature2).mergeFrom(temperature).m8423buildPartial();
                } else {
                    this.minimumValue_ = temperature;
                }
                z();
                return this;
            }

            protected k0.g r() {
                return Alexa.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_fieldAccessorTable.d(ValidTemperatureRange.class, Builder.class);
            }

            public Builder setMaximumValue(AlexaTemperatureSensor.Temperature temperature) {
                l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> l2Var = this.maximumValueBuilder_;
                if (l2Var != null) {
                    l2Var.j(temperature);
                    return this;
                }
                temperature.getClass();
                this.maximumValue_ = temperature;
                z();
                return this;
            }

            public Builder setMinimumValue(AlexaTemperatureSensor.Temperature temperature) {
                l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> l2Var = this.minimumValueBuilder_;
                if (l2Var != null) {
                    l2Var.j(temperature);
                    return this;
                }
                temperature.getClass();
                this.minimumValue_ = temperature;
                z();
                return this;
            }

            private Builder() {
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6192addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.addRepeatedField(gVar, obj);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.v2 */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ValidTemperatureRange m6194build() throws v2 {
                ValidTemperatureRange validTemperatureRangeM6196buildPartial = m6196buildPartial();
                if (validTemperatureRangeM6196buildPartial.isInitialized()) {
                    return validTemperatureRangeM6196buildPartial;
                }
                throw com.google.protobuf.a.a.k(validTemperatureRangeM6196buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ValidTemperatureRange m6196buildPartial() {
                ValidTemperatureRange validTemperatureRange = new ValidTemperatureRange(this);
                l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> l2Var = this.minimumValueBuilder_;
                if (l2Var == null) {
                    validTemperatureRange.minimumValue_ = this.minimumValue_;
                } else {
                    validTemperatureRange.minimumValue_ = l2Var.b();
                }
                l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> l2Var2 = this.maximumValueBuilder_;
                if (l2Var2 == null) {
                    validTemperatureRange.maximumValue_ = this.maximumValue_;
                } else {
                    validTemperatureRange.maximumValue_ = l2Var2.b();
                }
                y();
                return validTemperatureRange;
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6202clearField(com.google.protobuf.q.g gVar) {
                return (Builder) super.clearField(gVar);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public ValidTemperatureRange mo6186getDefaultInstanceForType() {
                return ValidTemperatureRange.getDefaultInstance();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6222setField(com.google.protobuf.q.g gVar, Object obj) {
                return (Builder) super.setField(gVar, obj);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6224setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (Builder) super.setRepeatedField(gVar, i, obj);
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6226setUnknownFields(x2 x2Var) {
                return (Builder) super.setUnknownFields(x2Var);
            }

            private Builder(k0.c cVar) {
                super(cVar);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6205clearOneof(com.google.protobuf.q.l lVar) {
                return (Builder) super.clearOneof(lVar);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m6220mergeUnknownFields(x2 x2Var) {
                return (Builder) super.mergeUnknownFields(x2Var);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6200clear() {
                super.clear();
                if (this.minimumValueBuilder_ == null) {
                    this.minimumValue_ = null;
                } else {
                    this.minimumValue_ = null;
                    this.minimumValueBuilder_ = null;
                }
                if (this.maximumValueBuilder_ == null) {
                    this.maximumValue_ = null;
                    return this;
                }
                this.maximumValue_ = null;
                this.maximumValueBuilder_ = null;
                return this;
            }

            public Builder setMaximumValue(AlexaTemperatureSensor.Temperature.Builder builder) {
                l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> l2Var = this.maximumValueBuilder_;
                if (l2Var == null) {
                    this.maximumValue_ = builder.m8421build();
                    z();
                    return this;
                }
                l2Var.j(builder.m8421build());
                return this;
            }

            public Builder setMinimumValue(AlexaTemperatureSensor.Temperature.Builder builder) {
                l2<AlexaTemperatureSensor.Temperature, AlexaTemperatureSensor.Temperature.Builder, AlexaTemperatureSensor.TemperatureOrBuilder> l2Var = this.minimumValueBuilder_;
                if (l2Var == null) {
                    this.minimumValue_ = builder.m8421build();
                    z();
                    return this;
                }
                l2Var.j(builder.m8421build());
                return this;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6211clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6215mergeFrom(h1 h1Var) {
                if (h1Var instanceof ValidTemperatureRange) {
                    return mergeFrom((ValidTemperatureRange) h1Var);
                }
                super/*com.google.protobuf.a.a*/.mergeFrom(h1Var);
                return this;
            }

            public Builder mergeFrom(ValidTemperatureRange validTemperatureRange) {
                if (validTemperatureRange == ValidTemperatureRange.getDefaultInstance()) {
                    return this;
                }
                if (validTemperatureRange.hasMinimumValue()) {
                    mergeMinimumValue(validTemperatureRange.getMinimumValue());
                }
                if (validTemperatureRange.hasMaximumValue()) {
                    mergeMaximumValue(validTemperatureRange.getMaximumValue());
                }
                m6220mergeUnknownFields(validTemperatureRange.getUnknownFields());
                z();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m6217mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    kVar.C(E().e(), zVar);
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

        private ValidTemperatureRange(k0.b<?> bVar) {
            super(bVar);
            this.memoizedIsInitialized = (byte) -1;
        }

        public static Builder newBuilder(ValidTemperatureRange validTemperatureRange) {
            return DEFAULT_INSTANCE.m6190toBuilder().mergeFrom(validTemperatureRange);
        }

        public static ValidTemperatureRange parseFrom(ByteBuffer byteBuffer, z zVar) throws n0 {
            return (ValidTemperatureRange) PARSER.l(byteBuffer, zVar);
        }

        public static ValidTemperatureRange parseDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.B(PARSER, inputStream, zVar);
        }

        public static ValidTemperatureRange parseFrom(com.google.protobuf.j jVar) throws n0 {
            return (ValidTemperatureRange) PARSER.c(jVar);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa.ValidTemperatureRangeOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public ValidTemperatureRange mo6186getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6188newBuilderForType() {
            return newBuilder();
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m6190toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        private ValidTemperatureRange() {
            this.memoizedIsInitialized = (byte) -1;
        }

        public static ValidTemperatureRange parseFrom(com.google.protobuf.j jVar, z zVar) throws n0 {
            return (ValidTemperatureRange) PARSER.b(jVar, zVar);
        }

        public static ValidTemperatureRange parseFrom(byte[] bArr) throws n0 {
            return (ValidTemperatureRange) PARSER.a(bArr);
        }

        public static ValidTemperatureRange parseFrom(byte[] bArr, z zVar) throws n0 {
            return (ValidTemperatureRange) PARSER.m(bArr, zVar);
        }

        public static ValidTemperatureRange parseFrom(InputStream inputStream) throws IOException {
            return k0.E(PARSER, inputStream);
        }

        public static ValidTemperatureRange parseFrom(InputStream inputStream, z zVar) throws IOException {
            return k0.F(PARSER, inputStream, zVar);
        }

        public static ValidTemperatureRange parseFrom(com.google.protobuf.k kVar) throws IOException {
            return k0.C(PARSER, kVar);
        }

        public static ValidTemperatureRange parseFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
            return k0.D(PARSER, kVar, zVar);
        }
    }

    public interface ValidTemperatureRangeOrBuilder extends n1 {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ h1 mo6186getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* bridge */ /* synthetic */ default k1 mo6186getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        /* synthetic */ com.google.protobuf.q.b getDescriptorForType();

        /* synthetic */ Object getField(com.google.protobuf.q.g gVar);

        /* synthetic */ String getInitializationErrorString();

        AlexaTemperatureSensor.Temperature getMaximumValue();

        AlexaTemperatureSensor.TemperatureOrBuilder getMaximumValueOrBuilder();

        AlexaTemperatureSensor.Temperature getMinimumValue();

        AlexaTemperatureSensor.TemperatureOrBuilder getMinimumValueOrBuilder();

        /* synthetic */ com.google.protobuf.q.g getOneofFieldDescriptor(com.google.protobuf.q.l lVar);

        /* synthetic */ Object getRepeatedField(com.google.protobuf.q.g gVar, int i);

        /* synthetic */ int getRepeatedFieldCount(com.google.protobuf.q.g gVar);

        /* synthetic */ x2 getUnknownFields();

        /* synthetic */ boolean hasField(com.google.protobuf.q.g gVar);

        boolean hasMaximumValue();

        boolean hasMinimumValue();

        /* synthetic */ boolean hasOneof(com.google.protobuf.q.l lVar);

        /* synthetic */ boolean isInitialized();
    }

    static {
        com.google.protobuf.q.b bVar = (com.google.protobuf.q.b) getDescriptor().j().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_descriptor = bVar;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ReportState_fieldAccessorTable = new k0.g(bVar, new String[0]);
        com.google.protobuf.q.b bVar2 = (com.google.protobuf.q.b) getDescriptor().j().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_descriptor = bVar2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_StateReport_fieldAccessorTable = new k0.g(bVar2, new String[0]);
        com.google.protobuf.q.b bVar3 = (com.google.protobuf.q.b) getDescriptor().j().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_descriptor = bVar3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_fieldAccessorTable = new k0.g(bVar3, new String[]{"Change"});
        com.google.protobuf.q.b bVar4 = (com.google.protobuf.q.b) bVar3.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_descriptor = bVar4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_fieldAccessorTable = new k0.g(bVar4, new String[]{"Cause", "Properties"});
        com.google.protobuf.q.b bVar5 = (com.google.protobuf.q.b) bVar4.l().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_descriptor = bVar5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ChangeReport_Change_Cause_fieldAccessorTable = new k0.g(bVar5, new String[]{"Type"});
        com.google.protobuf.q.b bVar6 = (com.google.protobuf.q.b) getDescriptor().j().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_descriptor = bVar6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Response_fieldAccessorTable = new k0.g(bVar6, new String[0]);
        com.google.protobuf.q.b bVar7 = (com.google.protobuf.q.b) getDescriptor().j().get(4);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_descriptor = bVar7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeferredResponse_fieldAccessorTable = new k0.g(bVar7, new String[]{"EstimatedDeferralInSeconds"});
        com.google.protobuf.q.b bVar8 = (com.google.protobuf.q.b) getDescriptor().j().get(5);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_descriptor = bVar8;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ErrorResponse_fieldAccessorTable = new k0.g(bVar8, new String[]{"Type", "Message", "AdditionalFields"});
        com.google.protobuf.q.b bVar9 = (com.google.protobuf.q.b) getDescriptor().j().get(6);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_descriptor = bVar9;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CurrentDeviceMode_fieldAccessorTable = new k0.g(bVar9, new String[]{"CurrentDeviceMode"});
        com.google.protobuf.q.b bVar10 = (com.google.protobuf.q.b) getDescriptor().j().get(7);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_descriptor = bVar10;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidRange_fieldAccessorTable = new k0.g(bVar10, new String[]{"MinimumValue", "MaximumValue"});
        com.google.protobuf.q.b bVar11 = (com.google.protobuf.q.b) getDescriptor().j().get(8);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_descriptor = bVar11;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_ValidTemperatureRange_fieldAccessorTable = new k0.g(bVar11, new String[]{"MinimumValue", "MaximumValue"});
        PropertyOuterClass.getDescriptor();
        AlexaTemperatureSensor.getDescriptor();
        NumberOuterClass.getDescriptor();
    }

    private Alexa() {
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
