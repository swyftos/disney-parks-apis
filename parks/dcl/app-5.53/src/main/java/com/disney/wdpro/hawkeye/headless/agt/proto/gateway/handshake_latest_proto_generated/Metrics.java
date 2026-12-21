package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.AbstractMessage;
import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntry;
import com.google.protobuf.MapField;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
public final class Metrics {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\rmetrics.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\"w\n\u000bMetricValue\u0012\u0012\n\baBoolean\u0018\u0001 \u0001(\bH\u0000\u0012\u0011\n\u0007aString\u0018\u0002 \u0001(\tH\u0000\u0012\u0013\n\tanInteger\u0018\u0003 \u0001(\rH\u0000\u0012\u0010\n\u0006aFloat\u0018\u0004 \u0001(\u0002H\u0000\u0012\u0011\n\u0007aDouble\u0018\u0005 \u0001(\u0001H\u0000B\u0007\n\u0005value\"º\u0001\n\fMetricsEvent\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\r\u0012\u0014\n\ftimestamp_hi\u0018\u0002 \u0001(\r\u0012\u0014\n\ftimestamp_lo\u0018\u0003 \u0001(\r\u0012q\n\u0006values\u0018\u0004 \u0003(\u000b2a.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.MetricValue\"\u0081\u0001\n\u000bPushMetrics\u0012r\n\u0006events\u0018\u0001 \u0003(\u000b2b.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.MetricsEvent\"¥\u0001\n\u0010MetricDescriptor\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012n\n\u0004type\u0018\u0002 \u0001(\u000e2`.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.MetricType\u0012\u0013\n\u000bdestination\u0018\u0003 \u0001(\r\"¥\u0002\n\u0010UpdateMetricsMap\u0012|\n\u0003map\u0018\u0001 \u0003(\u000b2o.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.UpdateMetricsMap.MapEntry\u001a\u0092\u0001\n\bMapEntry\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\r\u0012u\n\u0005value\u0018\u0002 \u0001(\u000b2f.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.MetricDescriptor:\u00028\u0001*$\n\nMetricType\u0012\u000b\n\u0007COUNTER\u0010\u0000\u0012\t\n\u0005TIMER\u0010\u0001b\u0006proto3"}, new Descriptors.FileDescriptor[0]);
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_MapEntry_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_MapEntry_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_fieldAccessorTable;

    public interface MetricDescriptorOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo4301getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo4301getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        int getDestination();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        String getName();

        ByteString getNameBytes();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        MetricType getType();

        int getTypeValue();

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface MetricValueOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        boolean getABoolean();

        double getADouble();

        float getAFloat();

        String getAString();

        ByteString getAStringBytes();

        /* synthetic */ Map getAllFields();

        int getAnInteger();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo4346getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo4346getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        MetricValue.ValueCase getValueCase();

        boolean hasABoolean();

        boolean hasADouble();

        boolean hasAFloat();

        boolean hasAString();

        boolean hasAnInteger();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface MetricsEventOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo4390getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo4390getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        int getKey();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        int getTimestampHi();

        int getTimestampLo();

        /* synthetic */ UnknownFieldSet getUnknownFields();

        MetricValue getValues(int i);

        int getValuesCount();

        List<MetricValue> getValuesList();

        MetricValueOrBuilder getValuesOrBuilder(int i);

        List<? extends MetricValueOrBuilder> getValuesOrBuilderList();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface PushMetricsOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo4434getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo4434getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        MetricsEvent getEvents(int i);

        int getEventsCount();

        List<MetricsEvent> getEventsList();

        MetricsEventOrBuilder getEventsOrBuilder(int i);

        List<? extends MetricsEventOrBuilder> getEventsOrBuilderList();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public interface UpdateMetricsMapOrBuilder extends MessageOrBuilder {
        boolean containsMap(int i);

        /* synthetic */ List findInitializationErrors();

        /* synthetic */ Map getAllFields();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ Message mo4478getDefaultInstanceForType();

        /* JADX INFO: renamed from: getDefaultInstanceForType */
        /* synthetic */ MessageLite mo4478getDefaultInstanceForType();

        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        @Deprecated
        Map<Integer, MetricDescriptor> getMap();

        int getMapCount();

        Map<Integer, MetricDescriptor> getMapMap();

        MetricDescriptor getMapOrDefault(int i, MetricDescriptor metricDescriptor);

        MetricDescriptor getMapOrThrow(int i);

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ UnknownFieldSet getUnknownFields();

        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private Metrics() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public enum MetricType implements Internal.EnumLite {
        COUNTER(0),
        TIMER(1),
        UNRECOGNIZED(-1);

        public static final int COUNTER_VALUE = 0;
        public static final int TIMER_VALUE = 1;
        private final int value;
        private static final Internal.EnumLiteMap<MetricType> internalValueMap = new Internal.EnumLiteMap<MetricType>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricType.1
            /* JADX INFO: renamed from: findValueByNumber, reason: merged with bridge method [inline-methods] */
            public MetricType m4344findValueByNumber(int i) {
                return MetricType.forNumber(i);
            }
        };
        private static final MetricType[] VALUES = values();

        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static MetricType valueOf(int i) {
            return forNumber(i);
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

        public static Internal.EnumLiteMap<MetricType> internalGetValueMap() {
            return internalValueMap;
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return (Descriptors.EnumValueDescriptor) getDescriptor().getValues().get(ordinal());
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor) Metrics.getDescriptor().getEnumTypes().get(0);
        }

        public static MetricType valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        MetricType(int i) {
            this.value = i;
        }
    }

    public static final class MetricValue extends GeneratedMessageV3 implements MetricValueOrBuilder {
        public static final int ABOOLEAN_FIELD_NUMBER = 1;
        public static final int ADOUBLE_FIELD_NUMBER = 5;
        public static final int AFLOAT_FIELD_NUMBER = 4;
        public static final int ANINTEGER_FIELD_NUMBER = 3;
        public static final int ASTRING_FIELD_NUMBER = 2;
        private static final MetricValue DEFAULT_INSTANCE = new MetricValue();
        private static final Parser<MetricValue> PARSER = new AbstractParser<MetricValue>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValue.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public MetricValue m4352parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = MetricValue.newBuilder();
                try {
                    builderNewBuilder.m4379mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m4358buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m4358buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m4358buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m4358buildPartial());
                }
            }
        };
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int valueCase_;
        private Object value_;

        /* synthetic */ MetricValue(GeneratedMessageV3.Builder builder, AnonymousClass1 anonymousClass1) {
            this(builder);
        }

        private MetricValue(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.valueCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private MetricValue() {
            this.valueCase_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new MetricValue();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_fieldAccessorTable.ensureFieldAccessorsInitialized(MetricValue.class, Builder.class);
        }

        public enum ValueCase implements Internal.EnumLite {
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

            @Deprecated
            public static ValueCase valueOf(int i) {
                return forNumber(i);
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
        public boolean getABoolean() {
            if (this.valueCase_ == 1) {
                return ((Boolean) this.value_).booleanValue();
            }
            return false;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public boolean hasAString() {
            return this.valueCase_ == 2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public String getAString() {
            Object obj;
            if (this.valueCase_ != 2) {
                obj = "";
            } else {
                obj = this.value_;
            }
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            if (this.valueCase_ == 2) {
                this.value_ = stringUtf8;
            }
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public ByteString getAStringBytes() {
            Object obj;
            if (this.valueCase_ != 2) {
                obj = "";
            } else {
                obj = this.value_;
            }
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                if (this.valueCase_ == 2) {
                    this.value_ = byteStringCopyFromUtf8;
                }
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public boolean hasAnInteger() {
            return this.valueCase_ == 3;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public int getAnInteger() {
            if (this.valueCase_ == 3) {
                return ((Integer) this.value_).intValue();
            }
            return 0;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public boolean hasAFloat() {
            return this.valueCase_ == 4;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public float getAFloat() {
            if (this.valueCase_ == 4) {
                return ((Float) this.value_).floatValue();
            }
            return 0.0f;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public boolean hasADouble() {
            return this.valueCase_ == 5;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        public double getADouble() {
            if (this.valueCase_ == 5) {
                return ((Double) this.value_).doubleValue();
            }
            return 0.0d;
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.valueCase_ == 1) {
                codedOutputStream.writeBool(1, ((Boolean) this.value_).booleanValue());
            }
            if (this.valueCase_ == 2) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.value_);
            }
            if (this.valueCase_ == 3) {
                codedOutputStream.writeUInt32(3, ((Integer) this.value_).intValue());
            }
            if (this.valueCase_ == 4) {
                codedOutputStream.writeFloat(4, ((Float) this.value_).floatValue());
            }
            if (this.valueCase_ == 5) {
                codedOutputStream.writeDouble(5, ((Double) this.value_).doubleValue());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBoolSize = this.valueCase_ == 1 ? CodedOutputStream.computeBoolSize(1, ((Boolean) this.value_).booleanValue()) : 0;
            if (this.valueCase_ == 2) {
                iComputeBoolSize += GeneratedMessageV3.computeStringSize(2, this.value_);
            }
            if (this.valueCase_ == 3) {
                iComputeBoolSize += CodedOutputStream.computeUInt32Size(3, ((Integer) this.value_).intValue());
            }
            if (this.valueCase_ == 4) {
                iComputeBoolSize += CodedOutputStream.computeFloatSize(4, ((Float) this.value_).floatValue());
            }
            if (this.valueCase_ == 5) {
                iComputeBoolSize += CodedOutputStream.computeDoubleSize(5, ((Double) this.value_).doubleValue());
            }
            int serializedSize = iComputeBoolSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MetricValue)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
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

        public int hashCode() {
            int i;
            int iHashBoolean;
            int i2 = ((AbstractMessageLite) this).memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            int i3 = this.valueCase_;
            if (i3 == 1) {
                i = ((iHashCode * 37) + 1) * 53;
                iHashBoolean = Internal.hashBoolean(getABoolean());
            } else if (i3 == 2) {
                i = ((iHashCode * 37) + 2) * 53;
                iHashBoolean = getAString().hashCode();
            } else if (i3 == 3) {
                i = ((iHashCode * 37) + 3) * 53;
                iHashBoolean = getAnInteger();
            } else if (i3 == 4) {
                i = ((iHashCode * 37) + 4) * 53;
                iHashBoolean = Float.floatToIntBits(getAFloat());
            } else {
                if (i3 == 5) {
                    i = ((iHashCode * 37) + 5) * 53;
                    iHashBoolean = Internal.hashLong(Double.doubleToLongBits(getADouble()));
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
                return iHashCode2;
            }
            iHashCode = i + iHashBoolean;
            int iHashCode3 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode3;
            return iHashCode3;
        }

        public static MetricValue parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MetricValue) PARSER.parseFrom(byteBuffer);
        }

        public static MetricValue parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MetricValue) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MetricValue parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MetricValue) PARSER.parseFrom(byteString);
        }

        public static MetricValue parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MetricValue) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static MetricValue parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MetricValue) PARSER.parseFrom(bArr);
        }

        public static MetricValue parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MetricValue) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static MetricValue parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MetricValue parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MetricValue parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MetricValue parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MetricValue parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MetricValue parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4349newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4351toBuilder();
        }

        public static Builder newBuilder(MetricValue metricValue) {
            return DEFAULT_INSTANCE.m4351toBuilder().mergeFrom(metricValue);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4351toBuilder() {
            AnonymousClass1 anonymousClass1 = null;
            return this == DEFAULT_INSTANCE ? new Builder(anonymousClass1) : new Builder(anonymousClass1).mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m4348newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent, null);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MetricValueOrBuilder {
            private int bitField0_;
            private int valueCase_;
            private Object value_;

            private void buildPartial0(MetricValue metricValue) {
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, AnonymousClass1 anonymousClass1) {
                this(builderParent);
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_fieldAccessorTable.ensureFieldAccessorsInitialized(MetricValue.class, Builder.class);
            }

            private Builder() {
                this.valueCase_ = 0;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.valueCase_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4362clear() {
                super.clear();
                this.bitField0_ = 0;
                this.valueCase_ = 0;
                this.value_ = null;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricValue mo4346getDefaultInstanceForType() {
                return MetricValue.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricValue m4356build() throws UninitializedMessageException {
                MetricValue metricValueM4358buildPartial = m4358buildPartial();
                if (metricValueM4358buildPartial.isInitialized()) {
                    return metricValueM4358buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(metricValueM4358buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricValue m4358buildPartial() {
                MetricValue metricValue = new MetricValue(this, null);
                if (this.bitField0_ != 0) {
                    buildPartial0(metricValue);
                }
                buildPartialOneofs(metricValue);
                onBuilt();
                return metricValue;
            }

            private void buildPartialOneofs(MetricValue metricValue) {
                metricValue.valueCase_ = this.valueCase_;
                metricValue.value_ = this.value_;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4373clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4384setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4364clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4367clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4386setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4354addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4378mergeFrom(Message message) {
                if (message instanceof MetricValue) {
                    return mergeFrom((MetricValue) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(MetricValue metricValue) {
                if (metricValue == MetricValue.getDefaultInstance()) {
                    return this;
                }
                int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$hawkeye$headless$agt$proto$gateway$handshake_latest_proto_generated$Metrics$MetricValue$ValueCase[metricValue.getValueCase().ordinal()];
                if (i == 1) {
                    setABoolean(metricValue.getABoolean());
                } else if (i == 2) {
                    this.valueCase_ = 2;
                    this.value_ = metricValue.value_;
                    onChanged();
                } else if (i == 3) {
                    setAnInteger(metricValue.getAnInteger());
                } else if (i == 4) {
                    setAFloat(metricValue.getAFloat());
                } else if (i == 5) {
                    setADouble(metricValue.getADouble());
                }
                m4382mergeUnknownFields(metricValue.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4379mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.value_ = Boolean.valueOf(codedInputStream.readBool());
                                    this.valueCase_ = 1;
                                } else if (tag == 18) {
                                    String stringRequireUtf8 = codedInputStream.readStringRequireUtf8();
                                    this.valueCase_ = 2;
                                    this.value_ = stringRequireUtf8;
                                } else if (tag == 24) {
                                    this.value_ = Integer.valueOf(codedInputStream.readUInt32());
                                    this.valueCase_ = 3;
                                } else if (tag == 37) {
                                    this.value_ = Float.valueOf(codedInputStream.readFloat());
                                    this.valueCase_ = 4;
                                } else if (tag == 41) {
                                    this.value_ = Double.valueOf(codedInputStream.readDouble());
                                    this.valueCase_ = 5;
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw e.unwrapIOException();
                        }
                    } catch (Throwable th) {
                        onChanged();
                        throw th;
                    }
                }
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public ValueCase getValueCase() {
                return ValueCase.forNumber(this.valueCase_);
            }

            public Builder clearValue() {
                this.valueCase_ = 0;
                this.value_ = null;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public boolean hasABoolean() {
                return this.valueCase_ == 1;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public boolean getABoolean() {
                if (this.valueCase_ == 1) {
                    return ((Boolean) this.value_).booleanValue();
                }
                return false;
            }

            public Builder setABoolean(boolean z) {
                this.valueCase_ = 1;
                this.value_ = Boolean.valueOf(z);
                onChanged();
                return this;
            }

            public Builder clearABoolean() {
                if (this.valueCase_ == 1) {
                    this.valueCase_ = 0;
                    this.value_ = null;
                    onChanged();
                }
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public boolean hasAString() {
                return this.valueCase_ == 2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public String getAString() {
                Object obj;
                if (this.valueCase_ != 2) {
                    obj = "";
                } else {
                    obj = this.value_;
                }
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    if (this.valueCase_ == 2) {
                        this.value_ = stringUtf8;
                    }
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public ByteString getAStringBytes() {
                Object obj;
                if (this.valueCase_ != 2) {
                    obj = "";
                } else {
                    obj = this.value_;
                }
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    if (this.valueCase_ == 2) {
                        this.value_ = byteStringCopyFromUtf8;
                    }
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setAString(String str) {
                str.getClass();
                this.valueCase_ = 2;
                this.value_ = str;
                onChanged();
                return this;
            }

            public Builder clearAString() {
                if (this.valueCase_ == 2) {
                    this.valueCase_ = 0;
                    this.value_ = null;
                    onChanged();
                }
                return this;
            }

            public Builder setAStringBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.valueCase_ = 2;
                this.value_ = byteString;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public boolean hasAnInteger() {
                return this.valueCase_ == 3;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public int getAnInteger() {
                if (this.valueCase_ == 3) {
                    return ((Integer) this.value_).intValue();
                }
                return 0;
            }

            public Builder setAnInteger(int i) {
                this.valueCase_ = 3;
                this.value_ = Integer.valueOf(i);
                onChanged();
                return this;
            }

            public Builder clearAnInteger() {
                if (this.valueCase_ == 3) {
                    this.valueCase_ = 0;
                    this.value_ = null;
                    onChanged();
                }
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public boolean hasAFloat() {
                return this.valueCase_ == 4;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public float getAFloat() {
                if (this.valueCase_ == 4) {
                    return ((Float) this.value_).floatValue();
                }
                return 0.0f;
            }

            public Builder setAFloat(float f) {
                this.valueCase_ = 4;
                this.value_ = Float.valueOf(f);
                onChanged();
                return this;
            }

            public Builder clearAFloat() {
                if (this.valueCase_ == 4) {
                    this.valueCase_ = 0;
                    this.value_ = null;
                    onChanged();
                }
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public boolean hasADouble() {
                return this.valueCase_ == 5;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
            public double getADouble() {
                if (this.valueCase_ == 5) {
                    return ((Double) this.value_).doubleValue();
                }
                return 0.0d;
            }

            public Builder setADouble(double d) {
                this.valueCase_ = 5;
                this.value_ = Double.valueOf(d);
                onChanged();
                return this;
            }

            public Builder clearADouble() {
                if (this.valueCase_ == 5) {
                    this.valueCase_ = 0;
                    this.value_ = null;
                    onChanged();
                }
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4388setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4382mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static MetricValue getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<MetricValue> parser() {
            return PARSER;
        }

        public Parser<MetricValue> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricValueOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public MetricValue mo4346getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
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

    public static final class MetricsEvent extends GeneratedMessageV3 implements MetricsEventOrBuilder {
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
        private static final Parser<MetricsEvent> PARSER = new AbstractParser<MetricsEvent>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEvent.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public MetricsEvent m4396parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = MetricsEvent.newBuilder();
                try {
                    builderNewBuilder.m4423mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m4402buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m4402buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m4402buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m4402buildPartial());
                }
            }
        };

        /* synthetic */ MetricsEvent(GeneratedMessageV3.Builder builder, AnonymousClass1 anonymousClass1) {
            this(builder);
        }

        private MetricsEvent(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.key_ = 0;
            this.timestampHi_ = 0;
            this.timestampLo_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private MetricsEvent() {
            this.key_ = 0;
            this.timestampHi_ = 0;
            this.timestampLo_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.values_ = Collections.EMPTY_LIST;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new MetricsEvent();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_fieldAccessorTable.ensureFieldAccessorsInitialized(MetricsEvent.class, Builder.class);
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
        public List<MetricValue> getValuesList() {
            return this.values_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        public List<? extends MetricValueOrBuilder> getValuesOrBuilderList() {
            return this.values_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        public int getValuesCount() {
            return this.values_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        public MetricValue getValues(int i) {
            return this.values_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        public MetricValueOrBuilder getValuesOrBuilder(int i) {
            return this.values_.get(i);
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            int i = this.key_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            int i2 = this.timestampHi_;
            if (i2 != 0) {
                codedOutputStream.writeUInt32(2, i2);
            }
            int i3 = this.timestampLo_;
            if (i3 != 0) {
                codedOutputStream.writeUInt32(3, i3);
            }
            for (int i4 = 0; i4 < this.values_.size(); i4++) {
                codedOutputStream.writeMessage(4, this.values_.get(i4));
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.key_;
            int iComputeUInt32Size = i2 != 0 ? CodedOutputStream.computeUInt32Size(1, i2) : 0;
            int i3 = this.timestampHi_;
            if (i3 != 0) {
                iComputeUInt32Size += CodedOutputStream.computeUInt32Size(2, i3);
            }
            int i4 = this.timestampLo_;
            if (i4 != 0) {
                iComputeUInt32Size += CodedOutputStream.computeUInt32Size(3, i4);
            }
            for (int i5 = 0; i5 < this.values_.size(); i5++) {
                iComputeUInt32Size += CodedOutputStream.computeMessageSize(4, this.values_.get(i5));
            }
            int serializedSize = iComputeUInt32Size + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MetricsEvent)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            MetricsEvent metricsEvent = (MetricsEvent) obj;
            return getKey() == metricsEvent.getKey() && getTimestampHi() == metricsEvent.getTimestampHi() && getTimestampLo() == metricsEvent.getTimestampLo() && getValuesList().equals(metricsEvent.getValuesList()) && getUnknownFields().equals(metricsEvent.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getKey()) * 37) + 2) * 53) + getTimestampHi()) * 37) + 3) * 53) + getTimestampLo();
            if (getValuesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + getValuesList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static MetricsEvent parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MetricsEvent) PARSER.parseFrom(byteBuffer);
        }

        public static MetricsEvent parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MetricsEvent) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MetricsEvent parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MetricsEvent) PARSER.parseFrom(byteString);
        }

        public static MetricsEvent parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MetricsEvent) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static MetricsEvent parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MetricsEvent) PARSER.parseFrom(bArr);
        }

        public static MetricsEvent parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MetricsEvent) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static MetricsEvent parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MetricsEvent parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MetricsEvent parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MetricsEvent parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MetricsEvent parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MetricsEvent parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4393newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4395toBuilder();
        }

        public static Builder newBuilder(MetricsEvent metricsEvent) {
            return DEFAULT_INSTANCE.m4395toBuilder().mergeFrom(metricsEvent);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4395toBuilder() {
            AnonymousClass1 anonymousClass1 = null;
            return this == DEFAULT_INSTANCE ? new Builder(anonymousClass1) : new Builder(anonymousClass1).mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m4392newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent, null);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MetricsEventOrBuilder {
            private int bitField0_;
            private int key_;
            private int timestampHi_;
            private int timestampLo_;
            private RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> valuesBuilder_;
            private List<MetricValue> values_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, AnonymousClass1 anonymousClass1) {
                this(builderParent);
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_fieldAccessorTable.ensureFieldAccessorsInitialized(MetricsEvent.class, Builder.class);
            }

            private Builder() {
                this.values_ = Collections.EMPTY_LIST;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.values_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4406clear() {
                super.clear();
                this.bitField0_ = 0;
                this.key_ = 0;
                this.timestampHi_ = 0;
                this.timestampLo_ = 0;
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.values_ = Collections.EMPTY_LIST;
                } else {
                    this.values_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -9;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricsEvent mo4390getDefaultInstanceForType() {
                return MetricsEvent.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricsEvent m4400build() throws UninitializedMessageException {
                MetricsEvent metricsEventM4402buildPartial = m4402buildPartial();
                if (metricsEventM4402buildPartial.isInitialized()) {
                    return metricsEventM4402buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(metricsEventM4402buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricsEvent m4402buildPartial() {
                MetricsEvent metricsEvent = new MetricsEvent(this, null);
                buildPartialRepeatedFields(metricsEvent);
                if (this.bitField0_ != 0) {
                    buildPartial0(metricsEvent);
                }
                onBuilt();
                return metricsEvent;
            }

            private void buildPartialRepeatedFields(MetricsEvent metricsEvent) {
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    metricsEvent.values_ = repeatedFieldBuilderV3.build();
                    return;
                }
                if ((this.bitField0_ & 8) != 0) {
                    this.values_ = Collections.unmodifiableList(this.values_);
                    this.bitField0_ &= -9;
                }
                metricsEvent.values_ = this.values_;
            }

            private void buildPartial0(MetricsEvent metricsEvent) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    metricsEvent.key_ = this.key_;
                }
                if ((i & 2) != 0) {
                    metricsEvent.timestampHi_ = this.timestampHi_;
                }
                if ((i & 4) != 0) {
                    metricsEvent.timestampLo_ = this.timestampLo_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4417clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4428setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4408clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4411clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4430setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4398addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4422mergeFrom(Message message) {
                if (message instanceof MetricsEvent) {
                    return mergeFrom((MetricsEvent) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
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
                            this.bitField0_ &= -9;
                        } else {
                            ensureValuesIsMutable();
                            this.values_.addAll(metricsEvent.values_);
                        }
                        onChanged();
                    }
                } else if (!metricsEvent.values_.isEmpty()) {
                    if (!this.valuesBuilder_.isEmpty()) {
                        this.valuesBuilder_.addAllMessages(metricsEvent.values_);
                    } else {
                        this.valuesBuilder_.dispose();
                        this.valuesBuilder_ = null;
                        this.values_ = metricsEvent.values_;
                        this.bitField0_ &= -9;
                        this.valuesBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getValuesFieldBuilder() : null;
                    }
                }
                m4426mergeUnknownFields(metricsEvent.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4423mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.key_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.timestampHi_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 2;
                                } else if (tag == 24) {
                                    this.timestampLo_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 4;
                                } else if (tag == 34) {
                                    MetricValue message = codedInputStream.readMessage(MetricValue.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureValuesIsMutable();
                                        this.values_.add(message);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(message);
                                    }
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw e.unwrapIOException();
                        }
                    } catch (Throwable th) {
                        onChanged();
                        throw th;
                    }
                }
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public int getKey() {
                return this.key_;
            }

            public Builder setKey(int i) {
                this.key_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearKey() {
                this.bitField0_ &= -2;
                this.key_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public int getTimestampHi() {
                return this.timestampHi_;
            }

            public Builder setTimestampHi(int i) {
                this.timestampHi_ = i;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearTimestampHi() {
                this.bitField0_ &= -3;
                this.timestampHi_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public int getTimestampLo() {
                return this.timestampLo_;
            }

            public Builder setTimestampLo(int i) {
                this.timestampLo_ = i;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearTimestampLo() {
                this.bitField0_ &= -5;
                this.timestampLo_ = 0;
                onChanged();
                return this;
            }

            private void ensureValuesIsMutable() {
                if ((this.bitField0_ & 8) == 0) {
                    this.values_ = new ArrayList(this.values_);
                    this.bitField0_ |= 8;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public List<MetricValue> getValuesList() {
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.values_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public int getValuesCount() {
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.values_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public MetricValue getValues(int i) {
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.values_.get(i);
                }
                return repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setValues(int i, MetricValue metricValue) {
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    metricValue.getClass();
                    ensureValuesIsMutable();
                    this.values_.set(i, metricValue);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, metricValue);
                return this;
            }

            public Builder setValues(int i, MetricValue.Builder builder) {
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureValuesIsMutable();
                    this.values_.set(i, builder.m4356build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.m4356build());
                return this;
            }

            public Builder addValues(MetricValue metricValue) {
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    metricValue.getClass();
                    ensureValuesIsMutable();
                    this.values_.add(metricValue);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(metricValue);
                return this;
            }

            public Builder addValues(int i, MetricValue metricValue) {
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    metricValue.getClass();
                    ensureValuesIsMutable();
                    this.values_.add(i, metricValue);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, metricValue);
                return this;
            }

            public Builder addValues(MetricValue.Builder builder) {
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureValuesIsMutable();
                    this.values_.add(builder.m4356build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.m4356build());
                return this;
            }

            public Builder addValues(int i, MetricValue.Builder builder) {
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureValuesIsMutable();
                    this.values_.add(i, builder.m4356build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.m4356build());
                return this;
            }

            public Builder addAllValues(Iterable<? extends MetricValue> iterable) {
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureValuesIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.values_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearValues() {
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.values_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -9;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeValues(int i) {
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureValuesIsMutable();
                    this.values_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public MetricValue.Builder getValuesBuilder(int i) {
                return getValuesFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public MetricValueOrBuilder getValuesOrBuilder(int i) {
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.values_.get(i);
                }
                return (MetricValueOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
            public List<? extends MetricValueOrBuilder> getValuesOrBuilderList() {
                RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> repeatedFieldBuilderV3 = this.valuesBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.values_);
            }

            public MetricValue.Builder addValuesBuilder() {
                return getValuesFieldBuilder().addBuilder(MetricValue.getDefaultInstance());
            }

            public MetricValue.Builder addValuesBuilder(int i) {
                return getValuesFieldBuilder().addBuilder(i, MetricValue.getDefaultInstance());
            }

            public List<MetricValue.Builder> getValuesBuilderList() {
                return getValuesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<MetricValue, MetricValue.Builder, MetricValueOrBuilder> getValuesFieldBuilder() {
                if (this.valuesBuilder_ == null) {
                    this.valuesBuilder_ = new RepeatedFieldBuilderV3<>(this.values_, (this.bitField0_ & 8) != 0, getParentForChildren(), isClean());
                    this.values_ = null;
                }
                return this.valuesBuilder_;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4432setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4426mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static MetricsEvent getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<MetricsEvent> parser() {
            return PARSER;
        }

        public Parser<MetricsEvent> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricsEventOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public MetricsEvent mo4390getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class PushMetrics extends GeneratedMessageV3 implements PushMetricsOrBuilder {
        public static final int EVENTS_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private List<MetricsEvent> events_;
        private byte memoizedIsInitialized;
        private static final PushMetrics DEFAULT_INSTANCE = new PushMetrics();
        private static final Parser<PushMetrics> PARSER = new AbstractParser<PushMetrics>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetrics.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public PushMetrics m4440parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = PushMetrics.newBuilder();
                try {
                    builderNewBuilder.m4467mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m4446buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m4446buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m4446buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m4446buildPartial());
                }
            }
        };

        /* synthetic */ PushMetrics(GeneratedMessageV3.Builder builder, AnonymousClass1 anonymousClass1) {
            this(builder);
        }

        private PushMetrics(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private PushMetrics() {
            this.memoizedIsInitialized = (byte) -1;
            this.events_ = Collections.EMPTY_LIST;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new PushMetrics();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_fieldAccessorTable.ensureFieldAccessorsInitialized(PushMetrics.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
        public List<MetricsEvent> getEventsList() {
            return this.events_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
        public List<? extends MetricsEventOrBuilder> getEventsOrBuilderList() {
            return this.events_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
        public int getEventsCount() {
            return this.events_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
        public MetricsEvent getEvents(int i) {
            return this.events_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
        public MetricsEventOrBuilder getEventsOrBuilder(int i) {
            return this.events_.get(i);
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            for (int i = 0; i < this.events_.size(); i++) {
                codedOutputStream.writeMessage(1, this.events_.get(i));
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (int i2 = 0; i2 < this.events_.size(); i2++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.events_.get(i2));
            }
            int serializedSize = iComputeMessageSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof PushMetrics)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            PushMetrics pushMetrics = (PushMetrics) obj;
            return getEventsList().equals(pushMetrics.getEventsList()) && getUnknownFields().equals(pushMetrics.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getEventsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getEventsList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static PushMetrics parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (PushMetrics) PARSER.parseFrom(byteBuffer);
        }

        public static PushMetrics parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PushMetrics) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static PushMetrics parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (PushMetrics) PARSER.parseFrom(byteString);
        }

        public static PushMetrics parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PushMetrics) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static PushMetrics parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (PushMetrics) PARSER.parseFrom(bArr);
        }

        public static PushMetrics parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (PushMetrics) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static PushMetrics parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static PushMetrics parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static PushMetrics parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static PushMetrics parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static PushMetrics parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static PushMetrics parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4437newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4439toBuilder();
        }

        public static Builder newBuilder(PushMetrics pushMetrics) {
            return DEFAULT_INSTANCE.m4439toBuilder().mergeFrom(pushMetrics);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4439toBuilder() {
            AnonymousClass1 anonymousClass1 = null;
            return this == DEFAULT_INSTANCE ? new Builder(anonymousClass1) : new Builder(anonymousClass1).mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m4436newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent, null);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements PushMetricsOrBuilder {
            private int bitField0_;
            private RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> eventsBuilder_;
            private List<MetricsEvent> events_;

            private void buildPartial0(PushMetrics pushMetrics) {
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, AnonymousClass1 anonymousClass1) {
                this(builderParent);
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_fieldAccessorTable.ensureFieldAccessorsInitialized(PushMetrics.class, Builder.class);
            }

            private Builder() {
                this.events_ = Collections.EMPTY_LIST;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.events_ = Collections.EMPTY_LIST;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4450clear() {
                super.clear();
                this.bitField0_ = 0;
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.events_ = Collections.EMPTY_LIST;
                } else {
                    this.events_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -2;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public PushMetrics mo4434getDefaultInstanceForType() {
                return PushMetrics.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public PushMetrics m4444build() throws UninitializedMessageException {
                PushMetrics pushMetricsM4446buildPartial = m4446buildPartial();
                if (pushMetricsM4446buildPartial.isInitialized()) {
                    return pushMetricsM4446buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(pushMetricsM4446buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public PushMetrics m4446buildPartial() {
                PushMetrics pushMetrics = new PushMetrics(this, null);
                buildPartialRepeatedFields(pushMetrics);
                if (this.bitField0_ != 0) {
                    buildPartial0(pushMetrics);
                }
                onBuilt();
                return pushMetrics;
            }

            private void buildPartialRepeatedFields(PushMetrics pushMetrics) {
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    pushMetrics.events_ = repeatedFieldBuilderV3.build();
                    return;
                }
                if ((this.bitField0_ & 1) != 0) {
                    this.events_ = Collections.unmodifiableList(this.events_);
                    this.bitField0_ &= -2;
                }
                pushMetrics.events_ = this.events_;
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4461clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4472setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4452clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4455clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4474setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4442addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4466mergeFrom(Message message) {
                if (message instanceof PushMetrics) {
                    return mergeFrom((PushMetrics) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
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
                            ensureEventsIsMutable();
                            this.events_.addAll(pushMetrics.events_);
                        }
                        onChanged();
                    }
                } else if (!pushMetrics.events_.isEmpty()) {
                    if (!this.eventsBuilder_.isEmpty()) {
                        this.eventsBuilder_.addAllMessages(pushMetrics.events_);
                    } else {
                        this.eventsBuilder_.dispose();
                        this.eventsBuilder_ = null;
                        this.events_ = pushMetrics.events_;
                        this.bitField0_ &= -2;
                        this.eventsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getEventsFieldBuilder() : null;
                    }
                }
                m4470mergeUnknownFields(pushMetrics.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4467mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    MetricsEvent message = codedInputStream.readMessage(MetricsEvent.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureEventsIsMutable();
                                        this.events_.add(message);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(message);
                                    }
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw e.unwrapIOException();
                        }
                    } catch (Throwable th) {
                        onChanged();
                        throw th;
                    }
                }
                onChanged();
                return this;
            }

            private void ensureEventsIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.events_ = new ArrayList(this.events_);
                    this.bitField0_ |= 1;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            public List<MetricsEvent> getEventsList() {
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.events_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            public int getEventsCount() {
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.events_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            public MetricsEvent getEvents(int i) {
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.events_.get(i);
                }
                return repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setEvents(int i, MetricsEvent metricsEvent) {
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    metricsEvent.getClass();
                    ensureEventsIsMutable();
                    this.events_.set(i, metricsEvent);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, metricsEvent);
                return this;
            }

            public Builder setEvents(int i, MetricsEvent.Builder builder) {
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEventsIsMutable();
                    this.events_.set(i, builder.m4400build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.m4400build());
                return this;
            }

            public Builder addEvents(MetricsEvent metricsEvent) {
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    metricsEvent.getClass();
                    ensureEventsIsMutable();
                    this.events_.add(metricsEvent);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(metricsEvent);
                return this;
            }

            public Builder addEvents(int i, MetricsEvent metricsEvent) {
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    metricsEvent.getClass();
                    ensureEventsIsMutable();
                    this.events_.add(i, metricsEvent);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, metricsEvent);
                return this;
            }

            public Builder addEvents(MetricsEvent.Builder builder) {
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEventsIsMutable();
                    this.events_.add(builder.m4400build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.m4400build());
                return this;
            }

            public Builder addEvents(int i, MetricsEvent.Builder builder) {
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEventsIsMutable();
                    this.events_.add(i, builder.m4400build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.m4400build());
                return this;
            }

            public Builder addAllEvents(Iterable<? extends MetricsEvent> iterable) {
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEventsIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.events_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearEvents() {
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.events_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeEvents(int i) {
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEventsIsMutable();
                    this.events_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public MetricsEvent.Builder getEventsBuilder(int i) {
                return getEventsFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            public MetricsEventOrBuilder getEventsOrBuilder(int i) {
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.events_.get(i);
                }
                return (MetricsEventOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
            public List<? extends MetricsEventOrBuilder> getEventsOrBuilderList() {
                RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> repeatedFieldBuilderV3 = this.eventsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.events_);
            }

            public MetricsEvent.Builder addEventsBuilder() {
                return getEventsFieldBuilder().addBuilder(MetricsEvent.getDefaultInstance());
            }

            public MetricsEvent.Builder addEventsBuilder(int i) {
                return getEventsFieldBuilder().addBuilder(i, MetricsEvent.getDefaultInstance());
            }

            public List<MetricsEvent.Builder> getEventsBuilderList() {
                return getEventsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<MetricsEvent, MetricsEvent.Builder, MetricsEventOrBuilder> getEventsFieldBuilder() {
                if (this.eventsBuilder_ == null) {
                    this.eventsBuilder_ = new RepeatedFieldBuilderV3<>(this.events_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.events_ = null;
                }
                return this.eventsBuilder_;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4476setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4470mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static PushMetrics getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<PushMetrics> parser() {
            return PARSER;
        }

        public Parser<PushMetrics> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.PushMetricsOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public PushMetrics mo4434getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class MetricDescriptor extends GeneratedMessageV3 implements MetricDescriptorOrBuilder {
        public static final int DESTINATION_FIELD_NUMBER = 3;
        public static final int NAME_FIELD_NUMBER = 1;
        public static final int TYPE_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private int destination_;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private int type_;
        private static final MetricDescriptor DEFAULT_INSTANCE = new MetricDescriptor();
        private static final Parser<MetricDescriptor> PARSER = new AbstractParser<MetricDescriptor>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptor.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public MetricDescriptor m4307parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = MetricDescriptor.newBuilder();
                try {
                    builderNewBuilder.m4334mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m4313buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m4313buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m4313buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m4313buildPartial());
                }
            }
        };

        /* synthetic */ MetricDescriptor(GeneratedMessageV3.Builder builder, AnonymousClass1 anonymousClass1) {
            this(builder);
        }

        private MetricDescriptor(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.name_ = "";
            this.type_ = 0;
            this.destination_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private MetricDescriptor() {
            this.name_ = "";
            this.type_ = 0;
            this.destination_ = 0;
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
            this.type_ = 0;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new MetricDescriptor();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_descriptor;
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_fieldAccessorTable.ensureFieldAccessorsInitialized(MetricDescriptor.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
        public ByteString getNameBytes() {
            Object obj = this.name_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.name_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
        public MetricType getType() {
            MetricType metricTypeForNumber = MetricType.forNumber(this.type_);
            return metricTypeForNumber == null ? MetricType.UNRECOGNIZED : metricTypeForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
        public int getDestination() {
            return this.destination_;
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
            }
            if (this.type_ != MetricType.COUNTER.getNumber()) {
                codedOutputStream.writeEnum(2, this.type_);
            }
            int i = this.destination_;
            if (i != 0) {
                codedOutputStream.writeUInt32(3, i);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.name_) ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0;
            if (this.type_ != MetricType.COUNTER.getNumber()) {
                iComputeStringSize += CodedOutputStream.computeEnumSize(2, this.type_);
            }
            int i2 = this.destination_;
            if (i2 != 0) {
                iComputeStringSize += CodedOutputStream.computeUInt32Size(3, i2);
            }
            int serializedSize = iComputeStringSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof MetricDescriptor)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            MetricDescriptor metricDescriptor = (MetricDescriptor) obj;
            return getName().equals(metricDescriptor.getName()) && this.type_ == metricDescriptor.type_ && getDestination() == metricDescriptor.getDestination() && getUnknownFields().equals(metricDescriptor.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 37) + 2) * 53) + this.type_) * 37) + 3) * 53) + getDestination()) * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static MetricDescriptor parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MetricDescriptor) PARSER.parseFrom(byteBuffer);
        }

        public static MetricDescriptor parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MetricDescriptor) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static MetricDescriptor parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MetricDescriptor) PARSER.parseFrom(byteString);
        }

        public static MetricDescriptor parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MetricDescriptor) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static MetricDescriptor parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (MetricDescriptor) PARSER.parseFrom(bArr);
        }

        public static MetricDescriptor parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MetricDescriptor) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static MetricDescriptor parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static MetricDescriptor parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MetricDescriptor parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static MetricDescriptor parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static MetricDescriptor parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static MetricDescriptor parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4304newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4306toBuilder();
        }

        public static Builder newBuilder(MetricDescriptor metricDescriptor) {
            return DEFAULT_INSTANCE.m4306toBuilder().mergeFrom(metricDescriptor);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4306toBuilder() {
            AnonymousClass1 anonymousClass1 = null;
            return this == DEFAULT_INSTANCE ? new Builder(anonymousClass1) : new Builder(anonymousClass1).mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m4303newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent, null);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MetricDescriptorOrBuilder {
            private int bitField0_;
            private int destination_;
            private Object name_;
            private int type_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, AnonymousClass1 anonymousClass1) {
                this(builderParent);
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_descriptor;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_fieldAccessorTable.ensureFieldAccessorsInitialized(MetricDescriptor.class, Builder.class);
            }

            private Builder() {
                this.name_ = "";
                this.type_ = 0;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.name_ = "";
                this.type_ = 0;
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4317clear() {
                super.clear();
                this.bitField0_ = 0;
                this.name_ = "";
                this.type_ = 0;
                this.destination_ = 0;
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricDescriptor mo4301getDefaultInstanceForType() {
                return MetricDescriptor.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricDescriptor m4311build() throws UninitializedMessageException {
                MetricDescriptor metricDescriptorM4313buildPartial = m4313buildPartial();
                if (metricDescriptorM4313buildPartial.isInitialized()) {
                    return metricDescriptorM4313buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(metricDescriptorM4313buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public MetricDescriptor m4313buildPartial() {
                MetricDescriptor metricDescriptor = new MetricDescriptor(this, null);
                if (this.bitField0_ != 0) {
                    buildPartial0(metricDescriptor);
                }
                onBuilt();
                return metricDescriptor;
            }

            private void buildPartial0(MetricDescriptor metricDescriptor) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    metricDescriptor.name_ = this.name_;
                }
                if ((i & 2) != 0) {
                    metricDescriptor.type_ = this.type_;
                }
                if ((i & 4) != 0) {
                    metricDescriptor.destination_ = this.destination_;
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4328clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4339setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4319clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4322clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4341setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4309addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4333mergeFrom(Message message) {
                if (message instanceof MetricDescriptor) {
                    return mergeFrom((MetricDescriptor) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(MetricDescriptor metricDescriptor) {
                if (metricDescriptor == MetricDescriptor.getDefaultInstance()) {
                    return this;
                }
                if (!metricDescriptor.getName().isEmpty()) {
                    this.name_ = metricDescriptor.name_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                if (metricDescriptor.type_ != 0) {
                    setTypeValue(metricDescriptor.getTypeValue());
                }
                if (metricDescriptor.getDestination() != 0) {
                    setDestination(metricDescriptor.getDestination());
                }
                m4337mergeUnknownFields(metricDescriptor.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4334mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    this.name_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.type_ = codedInputStream.readEnum();
                                    this.bitField0_ |= 2;
                                } else if (tag == 24) {
                                    this.destination_ = codedInputStream.readUInt32();
                                    this.bitField0_ |= 4;
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw e.unwrapIOException();
                        }
                    } catch (Throwable th) {
                        onChanged();
                        throw th;
                    }
                }
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.name_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            public ByteString getNameBytes() {
                Object obj = this.name_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.name_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setName(String str) {
                str.getClass();
                this.name_ = str;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearName() {
                this.name_ = MetricDescriptor.getDefaultInstance().getName();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder setNameBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.name_ = byteString;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            public int getTypeValue() {
                return this.type_;
            }

            public Builder setTypeValue(int i) {
                this.type_ = i;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            public MetricType getType() {
                MetricType metricTypeForNumber = MetricType.forNumber(this.type_);
                return metricTypeForNumber == null ? MetricType.UNRECOGNIZED : metricTypeForNumber;
            }

            public Builder setType(MetricType metricType) {
                metricType.getClass();
                this.bitField0_ |= 2;
                this.type_ = metricType.getNumber();
                onChanged();
                return this;
            }

            public Builder clearType() {
                this.bitField0_ &= -3;
                this.type_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
            public int getDestination() {
                return this.destination_;
            }

            public Builder setDestination(int i) {
                this.destination_ = i;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearDestination() {
                this.bitField0_ &= -5;
                this.destination_ = 0;
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4343setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4337mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static MetricDescriptor getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<MetricDescriptor> parser() {
            return PARSER;
        }

        public Parser<MetricDescriptor> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.MetricDescriptorOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public MetricDescriptor mo4301getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class UpdateMetricsMap extends GeneratedMessageV3 implements UpdateMetricsMapOrBuilder {
        public static final int MAP_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private MapField<Integer, MetricDescriptor> map_;
        private byte memoizedIsInitialized;
        private static final UpdateMetricsMap DEFAULT_INSTANCE = new UpdateMetricsMap();
        private static final Parser<UpdateMetricsMap> PARSER = new AbstractParser<UpdateMetricsMap>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMap.1
            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.InvalidProtocolBufferException */
            /* JADX INFO: renamed from: parsePartialFrom, reason: merged with bridge method [inline-methods] */
            public UpdateMetricsMap m4484parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = UpdateMetricsMap.newBuilder();
                try {
                    builderNewBuilder.m4511mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.m4490buildPartial();
                } catch (IOException e) {
                    throw new InvalidProtocolBufferException(e).setUnfinishedMessage(builderNewBuilder.m4490buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.m4490buildPartial());
                } catch (InvalidProtocolBufferException e3) {
                    throw e3.setUnfinishedMessage(builderNewBuilder.m4490buildPartial());
                }
            }
        };

        /* synthetic */ UpdateMetricsMap(GeneratedMessageV3.Builder builder, AnonymousClass1 anonymousClass1) {
            this(builder);
        }

        private UpdateMetricsMap(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private UpdateMetricsMap() {
            this.memoizedIsInitialized = (byte) -1;
        }

        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new UpdateMetricsMap();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return ((GeneratedMessageV3) this).unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_descriptor;
        }

        protected MapField internalGetMapField(int i) {
            if (i == 1) {
                return internalGetMap();
            }
            throw new RuntimeException("Invalid map field number: " + i);
        }

        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateMetricsMap.class, Builder.class);
        }

        private static final class MapDefaultEntryHolder {
            static final MapEntry<Integer, MetricDescriptor> defaultEntry = MapEntry.newDefaultInstance(Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_MapEntry_descriptor, WireFormat.FieldType.UINT32, 0, WireFormat.FieldType.MESSAGE, MetricDescriptor.getDefaultInstance());

            private MapDefaultEntryHolder() {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public MapField<Integer, MetricDescriptor> internalGetMap() {
            MapField<Integer, MetricDescriptor> mapField = this.map_;
            return mapField == null ? MapField.emptyMapField(MapDefaultEntryHolder.defaultEntry) : mapField;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        public int getMapCount() {
            return internalGetMap().getMap().size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        public boolean containsMap(int i) {
            return internalGetMap().getMap().containsKey(Integer.valueOf(i));
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        @Deprecated
        public Map<Integer, MetricDescriptor> getMap() {
            return getMapMap();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        public Map<Integer, MetricDescriptor> getMapMap() {
            return internalGetMap().getMap();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        public MetricDescriptor getMapOrDefault(int i, MetricDescriptor metricDescriptor) {
            Map map = internalGetMap().getMap();
            return map.containsKey(Integer.valueOf(i)) ? (MetricDescriptor) map.get(Integer.valueOf(i)) : metricDescriptor;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        public MetricDescriptor getMapOrThrow(int i) {
            Map map = internalGetMap().getMap();
            if (!map.containsKey(Integer.valueOf(i))) {
                throw new IllegalArgumentException();
            }
            return (MetricDescriptor) map.get(Integer.valueOf(i));
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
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

        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            GeneratedMessageV3.serializeIntegerMapTo(codedOutputStream, internalGetMap(), MapDefaultEntryHolder.defaultEntry, 1);
            getUnknownFields().writeTo(codedOutputStream);
        }

        public int getSerializedSize() {
            int i = ((AbstractMessage) this).memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (Map.Entry entry : internalGetMap().getMap().entrySet()) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1, MapDefaultEntryHolder.defaultEntry.newBuilderForType().setKey((Integer) entry.getKey()).setValue((MetricDescriptor) entry.getValue()).build());
            }
            int serializedSize = iComputeMessageSize + getUnknownFields().getSerializedSize();
            ((AbstractMessage) this).memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof UpdateMetricsMap)) {
                return super/*com.google.protobuf.AbstractMessage*/.equals(obj);
            }
            UpdateMetricsMap updateMetricsMap = (UpdateMetricsMap) obj;
            return internalGetMap().equals(updateMetricsMap.internalGetMap()) && getUnknownFields().equals(updateMetricsMap.getUnknownFields());
        }

        public int hashCode() {
            int i = ((AbstractMessageLite) this).memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (!internalGetMap().getMap().isEmpty()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + internalGetMap().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            ((AbstractMessageLite) this).memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static UpdateMetricsMap parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (UpdateMetricsMap) PARSER.parseFrom(byteBuffer);
        }

        public static UpdateMetricsMap parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UpdateMetricsMap) PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static UpdateMetricsMap parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (UpdateMetricsMap) PARSER.parseFrom(byteString);
        }

        public static UpdateMetricsMap parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UpdateMetricsMap) PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static UpdateMetricsMap parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return (UpdateMetricsMap) PARSER.parseFrom(bArr);
        }

        public static UpdateMetricsMap parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (UpdateMetricsMap) PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static UpdateMetricsMap parseFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static UpdateMetricsMap parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpdateMetricsMap parseDelimitedFrom(InputStream inputStream) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static UpdateMetricsMap parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static UpdateMetricsMap parseFrom(CodedInputStream codedInputStream) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static UpdateMetricsMap parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4481newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.m4483toBuilder();
        }

        public static Builder newBuilder(UpdateMetricsMap updateMetricsMap) {
            return DEFAULT_INSTANCE.m4483toBuilder().mergeFrom(updateMetricsMap);
        }

        /* JADX INFO: renamed from: toBuilder, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public Builder m4483toBuilder() {
            AnonymousClass1 anonymousClass1 = null;
            return this == DEFAULT_INSTANCE ? new Builder(anonymousClass1) : new Builder(anonymousClass1).mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX INFO: renamed from: newBuilderForType, reason: merged with bridge method [inline-methods] */
        public Builder m4480newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent, null);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UpdateMetricsMapOrBuilder {
            private int bitField0_;
            private MapField<Integer, MetricDescriptor> map_;

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            /* synthetic */ Builder(AnonymousClass1 anonymousClass1) {
                this();
            }

            /* synthetic */ Builder(GeneratedMessageV3.BuilderParent builderParent, AnonymousClass1 anonymousClass1) {
                this(builderParent);
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_descriptor;
            }

            protected MapField internalGetMapField(int i) {
                if (i == 1) {
                    return internalGetMap();
                }
                throw new RuntimeException("Invalid map field number: " + i);
            }

            protected MapField internalGetMutableMapField(int i) {
                if (i == 1) {
                    return internalGetMutableMap();
                }
                throw new RuntimeException("Invalid map field number: " + i);
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_fieldAccessorTable.ensureFieldAccessorsInitialized(UpdateMetricsMap.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            /* JADX INFO: renamed from: clear, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4494clear() {
                super.clear();
                this.bitField0_ = 0;
                internalGetMutableMap().clear();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Metrics.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_descriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateMetricsMap mo4478getDefaultInstanceForType() {
                return UpdateMetricsMap.getDefaultInstance();
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.protobuf.UninitializedMessageException */
            /* JADX INFO: renamed from: build, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateMetricsMap m4488build() throws UninitializedMessageException {
                UpdateMetricsMap updateMetricsMapM4490buildPartial = m4490buildPartial();
                if (updateMetricsMapM4490buildPartial.isInitialized()) {
                    return updateMetricsMapM4490buildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException(updateMetricsMapM4490buildPartial);
            }

            /* JADX INFO: renamed from: buildPartial, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public UpdateMetricsMap m4490buildPartial() {
                UpdateMetricsMap updateMetricsMap = new UpdateMetricsMap(this, null);
                if (this.bitField0_ != 0) {
                    buildPartial0(updateMetricsMap);
                }
                onBuilt();
                return updateMetricsMap;
            }

            private void buildPartial0(UpdateMetricsMap updateMetricsMap) {
                if ((this.bitField0_ & 1) != 0) {
                    updateMetricsMap.map_ = internalGetMap();
                    updateMetricsMap.map_.makeImmutable();
                }
            }

            /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4505clone() {
                return (Builder) super.clone();
            }

            /* JADX INFO: renamed from: setField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4516setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: clearField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4496clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            /* JADX INFO: renamed from: clearOneof, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4499clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.clearOneof(oneofDescriptor);
            }

            /* JADX INFO: renamed from: setRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4518setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.setRepeatedField(fieldDescriptor, i, obj);
            }

            /* JADX INFO: renamed from: addRepeatedField, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4486addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4510mergeFrom(Message message) {
                if (message instanceof UpdateMetricsMap) {
                    return mergeFrom((UpdateMetricsMap) message);
                }
                super/*com.google.protobuf.AbstractMessage.Builder*/.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(UpdateMetricsMap updateMetricsMap) {
                if (updateMetricsMap == UpdateMetricsMap.getDefaultInstance()) {
                    return this;
                }
                internalGetMutableMap().mergeFrom(updateMetricsMap.internalGetMap());
                this.bitField0_ |= 1;
                m4514mergeUnknownFields(updateMetricsMap.getUnknownFields());
                onChanged();
                return this;
            }

            /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public Builder m4511mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    MapEntry message = codedInputStream.readMessage(MapDefaultEntryHolder.defaultEntry.getParserForType(), extensionRegistryLite);
                                    internalGetMutableMap().getMutableMap().put((Integer) message.getKey(), (MetricDescriptor) message.getValue());
                                    this.bitField0_ |= 1;
                                } else if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw e.unwrapIOException();
                        }
                    } catch (Throwable th) {
                        onChanged();
                        throw th;
                    }
                }
                onChanged();
                return this;
            }

            private MapField<Integer, MetricDescriptor> internalGetMap() {
                MapField<Integer, MetricDescriptor> mapField = this.map_;
                return mapField == null ? MapField.emptyMapField(MapDefaultEntryHolder.defaultEntry) : mapField;
            }

            private MapField<Integer, MetricDescriptor> internalGetMutableMap() {
                if (this.map_ == null) {
                    this.map_ = MapField.newMapField(MapDefaultEntryHolder.defaultEntry);
                }
                if (!this.map_.isMutable()) {
                    this.map_ = this.map_.copy();
                }
                this.bitField0_ |= 1;
                onChanged();
                return this.map_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            public int getMapCount() {
                return internalGetMap().getMap().size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            public boolean containsMap(int i) {
                return internalGetMap().getMap().containsKey(Integer.valueOf(i));
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            @Deprecated
            public Map<Integer, MetricDescriptor> getMap() {
                return getMapMap();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            public Map<Integer, MetricDescriptor> getMapMap() {
                return internalGetMap().getMap();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            public MetricDescriptor getMapOrDefault(int i, MetricDescriptor metricDescriptor) {
                Map map = internalGetMap().getMap();
                return map.containsKey(Integer.valueOf(i)) ? (MetricDescriptor) map.get(Integer.valueOf(i)) : metricDescriptor;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
            public MetricDescriptor getMapOrThrow(int i) {
                Map map = internalGetMap().getMap();
                if (!map.containsKey(Integer.valueOf(i))) {
                    throw new IllegalArgumentException();
                }
                return (MetricDescriptor) map.get(Integer.valueOf(i));
            }

            public Builder clearMap() {
                this.bitField0_ &= -2;
                internalGetMutableMap().getMutableMap().clear();
                return this;
            }

            public Builder removeMap(int i) {
                internalGetMutableMap().getMutableMap().remove(Integer.valueOf(i));
                return this;
            }

            @Deprecated
            public Map<Integer, MetricDescriptor> getMutableMap() {
                this.bitField0_ |= 1;
                return internalGetMutableMap().getMutableMap();
            }

            public Builder putMap(int i, MetricDescriptor metricDescriptor) {
                if (metricDescriptor == null) {
                    throw new NullPointerException("map value");
                }
                internalGetMutableMap().getMutableMap().put(Integer.valueOf(i), metricDescriptor);
                this.bitField0_ |= 1;
                return this;
            }

            public Builder putAllMap(Map<Integer, MetricDescriptor> map) {
                internalGetMutableMap().getMutableMap().putAll(map);
                this.bitField0_ |= 1;
                return this;
            }

            /* JADX INFO: renamed from: setUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4520setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            /* JADX INFO: renamed from: mergeUnknownFields, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public final Builder m4514mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mergeUnknownFields(unknownFieldSet);
            }
        }

        public static UpdateMetricsMap getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<UpdateMetricsMap> parser() {
            return PARSER;
        }

        public Parser<UpdateMetricsMap> getParserForType() {
            return PARSER;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Metrics.UpdateMetricsMapOrBuilder
        /* JADX INFO: renamed from: getDefaultInstanceForType, reason: merged with bridge method [inline-methods] */
        public UpdateMetricsMap mo4478getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricValue_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"ABoolean", "AString", "AnInteger", "AFloat", "ADouble", "Value"});
        Descriptors.Descriptor descriptor3 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricsEvent_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Key", "TimestampHi", "TimestampLo", "Values"});
        Descriptors.Descriptor descriptor4 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_descriptor = descriptor4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_PushMetrics_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"Events"});
        Descriptors.Descriptor descriptor5 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_descriptor = descriptor5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_MetricDescriptor_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"Name", "Type", "Destination"});
        Descriptors.Descriptor descriptor6 = (Descriptors.Descriptor) getDescriptor().getMessageTypes().get(4);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_descriptor = descriptor6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Map"});
        Descriptors.Descriptor descriptor7 = (Descriptors.Descriptor) descriptor6.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_MapEntry_descriptor = descriptor7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_UpdateMetricsMap_MapEntry_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"Key", "Value"});
    }
}
