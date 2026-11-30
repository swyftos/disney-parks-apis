package com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated;

import com.google.protobuf.AbstractMessage;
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
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class Speech {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\fspeech.proto\u0012Tcom.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated\u001a\fcommon.proto\"»\u0003\n\u000fSpeechInitiator\u0012x\n\u0004type\u0018\u0001 \u0001(\u000e2j.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SpeechInitiator.Type\u0012\u0081\u0001\n\twake_word\u0018\u0002 \u0001(\u000b2n.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SpeechInitiator.WakeWord\u001am\n\bWakeWord\u0012\u001e\n\u0016start_index_in_samples\u0018\u0001 \u0001(\r\u0012\u001c\n\u0014end_index_in_samples\u0018\u0002 \u0001(\r\u0012\u0011\n\tnear_miss\u0018\u0003 \u0001(\b\u0012\u0010\n\bmetadata\u0018\u0004 \u0001(\f\";\n\u0004Type\u0012\b\n\u0004NONE\u0010\u0000\u0012\u0012\n\u000ePRESS_AND_HOLD\u0010\u0001\u0012\u0007\n\u0003TAP\u0010\u0003\u0012\f\n\bWAKEWORD\u0010\u0004\"ý\u0002\n\u000eSpeechSettings\u0012y\n\raudio_profile\u0018\u0001 \u0001(\u000e2b.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.AudioProfile\u0012w\n\faudio_format\u0018\u0002 \u0001(\u000e2a.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.AudioFormat\u0012w\n\faudio_source\u0018\u0003 \u0001(\u000e2a.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.AudioSource\"\u0014\n\u0006Dialog\u0012\n\n\u0002id\u0018\u0001 \u0001(\r\"ý\u0001\n\u000eSpeechProvider\u0012}\n\u000fspeech_settings\u0018\u0001 \u0001(\u000b2d.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SpeechSettings\u0012l\n\u0006dialog\u0018\u0002 \u0001(\u000b2\\.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Dialog\"ª\u0003\n\u000bStartSpeech\u0012v\n\bsettings\u0018\u0001 \u0001(\u000b2d.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SpeechSettings\u0012x\n\tinitiator\u0018\u0002 \u0001(\u000b2e.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SpeechInitiator\u0012l\n\u0006dialog\u0018\u0003 \u0001(\u000b2\\.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Dialog\u0012\u001e\n\u0016suppressEndpointEarcon\u0018\u0004 \u0001(\b\u0012\u001b\n\u0013suppressStartEarcon\u0018\u0005 \u0001(\b\"}\n\rProvideSpeech\u0012l\n\u0006dialog\u0018\u0001 \u0001(\u000b2\\.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Dialog\"ï\u0001\n\nStopSpeech\u0012s\n\nerror_code\u0018\u0001 \u0001(\u000e2_.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.ErrorCode\u0012l\n\u0006dialog\u0018\u0002 \u0001(\u000b2\\.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Dialog\"~\n\u000eEndpointSpeech\u0012l\n\u0006dialog\u0018\u0001 \u0001(\u000b2\\.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Dialog\"\u0085\u0001\n\u0011NotifySpeechState\u0012p\n\u0005state\u0018\u0001 \u0001(\u000e2a.com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.SpeechState*,\n\u000bAudioSource\u0012\n\n\u0006STREAM\u0010\u0000\u0012\u0011\n\rBLUETOOTH_SCO\u0010\u0001*=\n\fAudioProfile\u0012\u000e\n\nCLOSE_TALK\u0010\u0000\u0012\u000e\n\nNEAR_FIELD\u0010\u0001\u0012\r\n\tFAR_FIELD\u0010\u0002*s\n\u000bAudioFormat\u0012\u0016\n\u0012PCM_L16_16KHZ_MONO\u0010\u0000\u0012 \n\u001cOPUS_16KHZ_32KBPS_CBR_0_20MS\u0010\u0001\u0012 \n\u001cOPUS_16KHZ_16KBPS_CBR_0_20MS\u0010\u0002\u0012\b\n\u0004MSBC\u0010\u0003*D\n\u000bSpeechState\u0012\b\n\u0004IDLE\u0010\u0000\u0012\r\n\tLISTENING\u0010\u0001\u0012\u000e\n\nPROCESSING\u0010\u0002\u0012\f\n\bSPEAKING\u0010\u0003b\u0006proto3"}, new Descriptors.FileDescriptor[]{Common.getDescriptor()});
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_fieldAccessorTable;

    public interface DialogOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        int getId();

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface EndpointSpeechOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        Dialog getDialog();

        DialogOrBuilder getDialogOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasDialog();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface NotifySpeechStateOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        SpeechState getState();

        int getStateValue();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface ProvideSpeechOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        Dialog getDialog();

        DialogOrBuilder getDialogOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasDialog();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface SpeechInitiatorOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        SpeechInitiator.Type getType();

        int getTypeValue();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        SpeechInitiator.WakeWord getWakeWord();

        SpeechInitiator.WakeWordOrBuilder getWakeWordOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasWakeWord();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface SpeechProviderOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        Dialog getDialog();

        DialogOrBuilder getDialogOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        SpeechSettings getSpeechSettings();

        SpeechSettingsOrBuilder getSpeechSettingsOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasDialog();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasSpeechSettings();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface SpeechSettingsOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        AudioFormat getAudioFormat();

        int getAudioFormatValue();

        AudioProfile getAudioProfile();

        int getAudioProfileValue();

        AudioSource getAudioSource();

        int getAudioSourceValue();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface StartSpeechOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        Dialog getDialog();

        DialogOrBuilder getDialogOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        SpeechInitiator getInitiator();

        SpeechInitiatorOrBuilder getInitiatorOrBuilder();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        SpeechSettings getSettings();

        SpeechSettingsOrBuilder getSettingsOrBuilder();

        boolean getSuppressEndpointEarcon();

        boolean getSuppressStartEarcon();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasDialog();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        boolean hasInitiator();

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasSettings();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface StopSpeechOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        Dialog getDialog();

        DialogOrBuilder getDialogOrBuilder();

        Common.ErrorCode getErrorCode();

        int getErrorCodeValue();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasDialog();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private Speech() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public enum AudioSource implements Internal.EnumLite {
        STREAM(0),
        BLUETOOTH_SCO(1),
        UNRECOGNIZED(-1);

        public static final int BLUETOOTH_SCO_VALUE = 1;
        public static final int STREAM_VALUE = 0;
        private final int value;
        private static final Internal.EnumLiteMap<AudioSource> internalValueMap = new Internal.EnumLiteMap<AudioSource>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.AudioSource.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AudioSource findValueByNumber(int i) {
                return AudioSource.forNumber(i);
            }
        };
        private static final AudioSource[] VALUES = values();

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static AudioSource valueOf(int i) {
            return forNumber(i);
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

        public static Internal.EnumLiteMap<AudioSource> internalGetValueMap() {
            return internalValueMap;
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return getDescriptor().getValues().get(ordinal());
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return Speech.getDescriptor().getEnumTypes().get(0);
        }

        public static AudioSource valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        AudioSource(int i) {
            this.value = i;
        }
    }

    public enum AudioProfile implements Internal.EnumLite {
        CLOSE_TALK(0),
        NEAR_FIELD(1),
        FAR_FIELD(2),
        UNRECOGNIZED(-1);

        public static final int CLOSE_TALK_VALUE = 0;
        public static final int FAR_FIELD_VALUE = 2;
        public static final int NEAR_FIELD_VALUE = 1;
        private final int value;
        private static final Internal.EnumLiteMap<AudioProfile> internalValueMap = new Internal.EnumLiteMap<AudioProfile>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.AudioProfile.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AudioProfile findValueByNumber(int i) {
                return AudioProfile.forNumber(i);
            }
        };
        private static final AudioProfile[] VALUES = values();

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static AudioProfile valueOf(int i) {
            return forNumber(i);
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

        public static Internal.EnumLiteMap<AudioProfile> internalGetValueMap() {
            return internalValueMap;
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return getDescriptor().getValues().get(ordinal());
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return Speech.getDescriptor().getEnumTypes().get(1);
        }

        public static AudioProfile valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        AudioProfile(int i) {
            this.value = i;
        }
    }

    public enum AudioFormat implements Internal.EnumLite {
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
        private static final Internal.EnumLiteMap<AudioFormat> internalValueMap = new Internal.EnumLiteMap<AudioFormat>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.AudioFormat.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public AudioFormat findValueByNumber(int i) {
                return AudioFormat.forNumber(i);
            }
        };
        private static final AudioFormat[] VALUES = values();

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static AudioFormat valueOf(int i) {
            return forNumber(i);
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

        public static Internal.EnumLiteMap<AudioFormat> internalGetValueMap() {
            return internalValueMap;
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return getDescriptor().getValues().get(ordinal());
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return Speech.getDescriptor().getEnumTypes().get(2);
        }

        public static AudioFormat valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        AudioFormat(int i) {
            this.value = i;
        }
    }

    public enum SpeechState implements Internal.EnumLite {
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
        private static final Internal.EnumLiteMap<SpeechState> internalValueMap = new Internal.EnumLiteMap<SpeechState>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechState.1
            @Override // com.google.protobuf.Internal.EnumLiteMap
            public SpeechState findValueByNumber(int i) {
                return SpeechState.forNumber(i);
            }
        };
        private static final SpeechState[] VALUES = values();

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            if (this == UNRECOGNIZED) {
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }
            return this.value;
        }

        @Deprecated
        public static SpeechState valueOf(int i) {
            return forNumber(i);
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

        public static Internal.EnumLiteMap<SpeechState> internalGetValueMap() {
            return internalValueMap;
        }

        public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            if (this == UNRECOGNIZED) {
                throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
            }
            return getDescriptor().getValues().get(ordinal());
        }

        public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
        }

        public static final Descriptors.EnumDescriptor getDescriptor() {
            return Speech.getDescriptor().getEnumTypes().get(3);
        }

        public static SpeechState valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
            if (enumValueDescriptor.getType() != getDescriptor()) {
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
            if (enumValueDescriptor.getIndex() == -1) {
                return UNRECOGNIZED;
            }
            return VALUES[enumValueDescriptor.getIndex()];
        }

        SpeechState(int i) {
            this.value = i;
        }
    }

    public static final class SpeechInitiator extends GeneratedMessageV3 implements SpeechInitiatorOrBuilder {
        private static final SpeechInitiator DEFAULT_INSTANCE = new SpeechInitiator();
        private static final Parser<SpeechInitiator> PARSER = new AbstractParser<SpeechInitiator>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.1
            @Override // com.google.protobuf.Parser
            public SpeechInitiator parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = SpeechInitiator.newBuilder();
                try {
                    builderNewBuilder.mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.buildPartial();
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (IOException e3) {
                    throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builderNewBuilder.buildPartial());
                }
            }
        };
        public static final int TYPE_FIELD_NUMBER = 1;
        public static final int WAKE_WORD_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int type_;
        private WakeWord wakeWord_;

        public interface WakeWordOrBuilder extends MessageOrBuilder {
            /* synthetic */ List findInitializationErrors();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Map getAllFields();

            @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ Message getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ MessageLite getDefaultInstanceForType();

            @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ Descriptors.Descriptor getDescriptorForType();

            int getEndIndexInSamples();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ String getInitializationErrorString();

            ByteString getMetadata();

            boolean getNearMiss();

            /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

            /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

            /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

            int getStartIndexInSamples();

            @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ UnknownFieldSet getUnknownFields();

            @Override // com.google.protobuf.MessageOrBuilder
            /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

            /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            /* synthetic */ boolean isInitialized();
        }

        private SpeechInitiator(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.type_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private SpeechInitiator() {
            this.memoizedIsInitialized = (byte) -1;
            this.type_ = 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SpeechInitiator();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_fieldAccessorTable.ensureFieldAccessorsInitialized(SpeechInitiator.class, Builder.class);
        }

        public enum Type implements Internal.EnumLite {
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
            private static final Internal.EnumLiteMap<Type> internalValueMap = new Internal.EnumLiteMap<Type>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.Type.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public Type findValueByNumber(int i) {
                    return Type.forNumber(i);
                }
            };
            private static final Type[] VALUES = values();

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                if (this == UNRECOGNIZED) {
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }
                return this.value;
            }

            @Deprecated
            public static Type valueOf(int i) {
                return forNumber(i);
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

            public static Internal.EnumLiteMap<Type> internalGetValueMap() {
                return internalValueMap;
            }

            public final Descriptors.EnumValueDescriptor getValueDescriptor() {
                if (this == UNRECOGNIZED) {
                    throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
                }
                return getDescriptor().getValues().get(ordinal());
            }

            public final Descriptors.EnumDescriptor getDescriptorForType() {
                return getDescriptor();
            }

            public static final Descriptors.EnumDescriptor getDescriptor() {
                return SpeechInitiator.getDescriptor().getEnumTypes().get(0);
            }

            public static Type valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
                if (enumValueDescriptor.getType() != getDescriptor()) {
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                }
                if (enumValueDescriptor.getIndex() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[enumValueDescriptor.getIndex()];
            }

            Type(int i) {
                this.value = i;
            }
        }

        public static final class WakeWord extends GeneratedMessageV3 implements WakeWordOrBuilder {
            public static final int END_INDEX_IN_SAMPLES_FIELD_NUMBER = 2;
            public static final int METADATA_FIELD_NUMBER = 4;
            public static final int NEAR_MISS_FIELD_NUMBER = 3;
            public static final int START_INDEX_IN_SAMPLES_FIELD_NUMBER = 1;
            private static final long serialVersionUID = 0;
            private int endIndexInSamples_;
            private byte memoizedIsInitialized;
            private ByteString metadata_;
            private boolean nearMiss_;
            private int startIndexInSamples_;
            private static final WakeWord DEFAULT_INSTANCE = new WakeWord();
            private static final Parser<WakeWord> PARSER = new AbstractParser<WakeWord>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWord.1
                @Override // com.google.protobuf.Parser
                public WakeWord parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                    Builder builderNewBuilder = WakeWord.newBuilder();
                    try {
                        builderNewBuilder.mergeFrom(codedInputStream, extensionRegistryLite);
                        return builderNewBuilder.buildPartial();
                    } catch (InvalidProtocolBufferException e) {
                        throw e.setUnfinishedMessage(builderNewBuilder.buildPartial());
                    } catch (UninitializedMessageException e2) {
                        throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.buildPartial());
                    } catch (IOException e3) {
                        throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builderNewBuilder.buildPartial());
                    }
                }
            };

            private WakeWord(GeneratedMessageV3.Builder<?> builder) {
                super(builder);
                this.startIndexInSamples_ = 0;
                this.endIndexInSamples_ = 0;
                this.nearMiss_ = false;
                this.metadata_ = ByteString.EMPTY;
                this.memoizedIsInitialized = (byte) -1;
            }

            private WakeWord() {
                this.startIndexInSamples_ = 0;
                this.endIndexInSamples_ = 0;
                this.nearMiss_ = false;
                ByteString byteString = ByteString.EMPTY;
                this.memoizedIsInitialized = (byte) -1;
                this.metadata_ = byteString;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
                return new WakeWord();
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final UnknownFieldSet getUnknownFields() {
                return this.unknownFields;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_fieldAccessorTable.ensureFieldAccessorsInitialized(WakeWord.class, Builder.class);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
            public int getStartIndexInSamples() {
                return this.startIndexInSamples_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
            public int getEndIndexInSamples() {
                return this.endIndexInSamples_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
            public boolean getNearMiss() {
                return this.nearMiss_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
            public ByteString getMetadata() {
                return this.metadata_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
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

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
                int i = this.startIndexInSamples_;
                if (i != 0) {
                    codedOutputStream.writeUInt32(1, i);
                }
                int i2 = this.endIndexInSamples_;
                if (i2 != 0) {
                    codedOutputStream.writeUInt32(2, i2);
                }
                boolean z = this.nearMiss_;
                if (z) {
                    codedOutputStream.writeBool(3, z);
                }
                if (!this.metadata_.isEmpty()) {
                    codedOutputStream.writeBytes(4, this.metadata_);
                }
                getUnknownFields().writeTo(codedOutputStream);
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int i2 = this.startIndexInSamples_;
                int iComputeUInt32Size = i2 != 0 ? CodedOutputStream.computeUInt32Size(1, i2) : 0;
                int i3 = this.endIndexInSamples_;
                if (i3 != 0) {
                    iComputeUInt32Size += CodedOutputStream.computeUInt32Size(2, i3);
                }
                boolean z = this.nearMiss_;
                if (z) {
                    iComputeUInt32Size += CodedOutputStream.computeBoolSize(3, z);
                }
                if (!this.metadata_.isEmpty()) {
                    iComputeUInt32Size += CodedOutputStream.computeBytesSize(4, this.metadata_);
                }
                int serializedSize = iComputeUInt32Size + getUnknownFields().getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.AbstractMessage
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof WakeWord)) {
                    return super.equals(obj);
                }
                WakeWord wakeWord = (WakeWord) obj;
                return getStartIndexInSamples() == wakeWord.getStartIndexInSamples() && getEndIndexInSamples() == wakeWord.getEndIndexInSamples() && getNearMiss() == wakeWord.getNearMiss() && getMetadata().equals(wakeWord.getMetadata()) && getUnknownFields().equals(wakeWord.getUnknownFields());
            }

            @Override // com.google.protobuf.AbstractMessage
            public int hashCode() {
                int i = this.memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = ((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getStartIndexInSamples()) * 37) + 2) * 53) + getEndIndexInSamples()) * 37) + 3) * 53) + Internal.hashBoolean(getNearMiss())) * 37) + 4) * 53) + getMetadata().hashCode()) * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode;
                return iHashCode;
            }

            public static WakeWord parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer);
            }

            public static WakeWord parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
            }

            public static WakeWord parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString);
            }

            public static WakeWord parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(byteString, extensionRegistryLite);
            }

            public static WakeWord parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr);
            }

            public static WakeWord parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                return PARSER.parseFrom(bArr, extensionRegistryLite);
            }

            public static WakeWord parseFrom(InputStream inputStream) throws IOException {
                return (WakeWord) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
            }

            public static WakeWord parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (WakeWord) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static WakeWord parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (WakeWord) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
            }

            public static WakeWord parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (WakeWord) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
            }

            public static WakeWord parseFrom(CodedInputStream codedInputStream) throws IOException {
                return (WakeWord) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
            }

            public static WakeWord parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                return (WakeWord) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder newBuilderForType() {
                return newBuilder();
            }

            public static Builder newBuilder() {
                return DEFAULT_INSTANCE.toBuilder();
            }

            public static Builder newBuilder(WakeWord wakeWord) {
                return DEFAULT_INSTANCE.toBuilder().mergeFrom(wakeWord);
            }

            @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
            public Builder toBuilder() {
                return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.GeneratedMessageV3
            public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
                return new Builder(builderParent);
            }

            public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements WakeWordOrBuilder {
                private int bitField0_;
                private int endIndexInSamples_;
                private ByteString metadata_;
                private boolean nearMiss_;
                private int startIndexInSamples_;

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public final boolean isInitialized() {
                    return true;
                }

                public static final Descriptors.Descriptor getDescriptor() {
                    return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_descriptor;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                    return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_fieldAccessorTable.ensureFieldAccessorsInitialized(WakeWord.class, Builder.class);
                }

                private Builder() {
                    this.metadata_ = ByteString.EMPTY;
                }

                private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                    super(builderParent);
                    this.metadata_ = ByteString.EMPTY;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clear */
                public Builder mo3457clear() {
                    super.mo3457clear();
                    this.bitField0_ = 0;
                    this.startIndexInSamples_ = 0;
                    this.endIndexInSamples_ = 0;
                    this.nearMiss_ = false;
                    this.metadata_ = ByteString.EMPTY;
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public Descriptors.Descriptor getDescriptorForType() {
                    return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_descriptor;
                }

                @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
                public WakeWord getDefaultInstanceForType() {
                    return WakeWord.getDefaultInstance();
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public WakeWord build() {
                    WakeWord wakeWordBuildPartial = buildPartial();
                    if (wakeWordBuildPartial.isInitialized()) {
                        return wakeWordBuildPartial;
                    }
                    throw AbstractMessage.Builder.newUninitializedMessageException((Message) wakeWordBuildPartial);
                }

                @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
                public WakeWord buildPartial() {
                    WakeWord wakeWord = new WakeWord(this);
                    if (this.bitField0_ != 0) {
                        buildPartial0(wakeWord);
                    }
                    onBuilt();
                    return wakeWord;
                }

                private void buildPartial0(WakeWord wakeWord) {
                    int i = this.bitField0_;
                    if ((i & 1) != 0) {
                        wakeWord.startIndexInSamples_ = this.startIndexInSamples_;
                    }
                    if ((i & 2) != 0) {
                        wakeWord.endIndexInSamples_ = this.endIndexInSamples_;
                    }
                    if ((i & 4) != 0) {
                        wakeWord.nearMiss_ = this.nearMiss_;
                    }
                    if ((i & 8) != 0) {
                        wakeWord.metadata_ = this.metadata_;
                    }
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
                /* JADX INFO: renamed from: clone */
                public Builder mo3459clone() {
                    return (Builder) super.mo3459clone();
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.setField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                    return (Builder) super.clearField(fieldDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: clearOneof */
                public Builder mo3458clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                    return (Builder) super.mo3458clearOneof(oneofDescriptor);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder
                /* JADX INFO: renamed from: setRepeatedField */
                public Builder mo3461setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                    return (Builder) super.mo3461setRepeatedField(fieldDescriptor, i, obj);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                    return (Builder) super.addRepeatedField(fieldDescriptor, obj);
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
                public Builder mergeFrom(Message message) {
                    if (message instanceof WakeWord) {
                        return mergeFrom((WakeWord) message);
                    }
                    super.mergeFrom(message);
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
                    if (wakeWord.getMetadata() != ByteString.EMPTY) {
                        setMetadata(wakeWord.getMetadata());
                    }
                    mo3460mergeUnknownFields(wakeWord.getUnknownFields());
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
                public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                    extensionRegistryLite.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int tag = codedInputStream.readTag();
                                if (tag != 0) {
                                    if (tag == 8) {
                                        this.startIndexInSamples_ = codedInputStream.readUInt32();
                                        this.bitField0_ |= 1;
                                    } else if (tag == 16) {
                                        this.endIndexInSamples_ = codedInputStream.readUInt32();
                                        this.bitField0_ |= 2;
                                    } else if (tag == 24) {
                                        this.nearMiss_ = codedInputStream.readBool();
                                        this.bitField0_ |= 4;
                                    } else if (tag == 34) {
                                        this.metadata_ = codedInputStream.readBytes();
                                        this.bitField0_ |= 8;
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

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
                public int getStartIndexInSamples() {
                    return this.startIndexInSamples_;
                }

                public Builder setStartIndexInSamples(int i) {
                    this.startIndexInSamples_ = i;
                    this.bitField0_ |= 1;
                    onChanged();
                    return this;
                }

                public Builder clearStartIndexInSamples() {
                    this.bitField0_ &= -2;
                    this.startIndexInSamples_ = 0;
                    onChanged();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
                public int getEndIndexInSamples() {
                    return this.endIndexInSamples_;
                }

                public Builder setEndIndexInSamples(int i) {
                    this.endIndexInSamples_ = i;
                    this.bitField0_ |= 2;
                    onChanged();
                    return this;
                }

                public Builder clearEndIndexInSamples() {
                    this.bitField0_ &= -3;
                    this.endIndexInSamples_ = 0;
                    onChanged();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
                public boolean getNearMiss() {
                    return this.nearMiss_;
                }

                public Builder setNearMiss(boolean z) {
                    this.nearMiss_ = z;
                    this.bitField0_ |= 4;
                    onChanged();
                    return this;
                }

                public Builder clearNearMiss() {
                    this.bitField0_ &= -5;
                    this.nearMiss_ = false;
                    onChanged();
                    return this;
                }

                @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiator.WakeWordOrBuilder
                public ByteString getMetadata() {
                    return this.metadata_;
                }

                public Builder setMetadata(ByteString byteString) {
                    byteString.getClass();
                    this.metadata_ = byteString;
                    this.bitField0_ |= 8;
                    onChanged();
                    return this;
                }

                public Builder clearMetadata() {
                    this.bitField0_ &= -9;
                    this.metadata_ = WakeWord.getDefaultInstance().getMetadata();
                    onChanged();
                    return this;
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
                public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.setUnknownFields(unknownFieldSet);
                }

                @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
                /* JADX INFO: renamed from: mergeUnknownFields */
                public final Builder mo3460mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                    return (Builder) super.mo3460mergeUnknownFields(unknownFieldSet);
                }
            }

            public static WakeWord getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static Parser<WakeWord> parser() {
                return PARSER;
            }

            @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
            public Parser<WakeWord> getParserForType() {
                return PARSER;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public WakeWord getDefaultInstanceForType() {
                return DEFAULT_INSTANCE;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
        public Type getType() {
            Type typeForNumber = Type.forNumber(this.type_);
            return typeForNumber == null ? Type.UNRECOGNIZED : typeForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
        public boolean hasWakeWord() {
            return this.wakeWord_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
        public WakeWord getWakeWord() {
            WakeWord wakeWord = this.wakeWord_;
            return wakeWord == null ? WakeWord.getDefaultInstance() : wakeWord;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
        public WakeWordOrBuilder getWakeWordOrBuilder() {
            WakeWord wakeWord = this.wakeWord_;
            return wakeWord == null ? WakeWord.getDefaultInstance() : wakeWord;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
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

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.type_ != Type.NONE.getNumber()) {
                codedOutputStream.writeEnum(1, this.type_);
            }
            if (this.wakeWord_ != null) {
                codedOutputStream.writeMessage(2, getWakeWord());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeEnumSize = this.type_ != Type.NONE.getNumber() ? CodedOutputStream.computeEnumSize(1, this.type_) : 0;
            if (this.wakeWord_ != null) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(2, getWakeWord());
            }
            int serializedSize = iComputeEnumSize + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SpeechInitiator)) {
                return super.equals(obj);
            }
            SpeechInitiator speechInitiator = (SpeechInitiator) obj;
            if (this.type_ == speechInitiator.type_ && hasWakeWord() == speechInitiator.hasWakeWord()) {
                return (!hasWakeWord() || getWakeWord().equals(speechInitiator.getWakeWord())) && getUnknownFields().equals(speechInitiator.getUnknownFields());
            }
            return false;
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.type_;
            if (hasWakeWord()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getWakeWord().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static SpeechInitiator parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static SpeechInitiator parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SpeechInitiator parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static SpeechInitiator parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SpeechInitiator parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static SpeechInitiator parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SpeechInitiator parseFrom(InputStream inputStream) throws IOException {
            return (SpeechInitiator) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SpeechInitiator parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SpeechInitiator) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SpeechInitiator parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SpeechInitiator) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SpeechInitiator parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SpeechInitiator) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SpeechInitiator parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SpeechInitiator) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SpeechInitiator parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SpeechInitiator) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SpeechInitiator speechInitiator) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(speechInitiator);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SpeechInitiatorOrBuilder {
            private int bitField0_;
            private int type_;
            private SingleFieldBuilderV3<WakeWord, WakeWord.Builder, WakeWordOrBuilder> wakeWordBuilder_;
            private WakeWord wakeWord_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_fieldAccessorTable.ensureFieldAccessorsInitialized(SpeechInitiator.class, Builder.class);
            }

            private Builder() {
                this.type_ = 0;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.type_ = 0;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.type_ = 0;
                this.wakeWord_ = null;
                SingleFieldBuilderV3<WakeWord, WakeWord.Builder, WakeWordOrBuilder> singleFieldBuilderV3 = this.wakeWordBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.wakeWordBuilder_ = null;
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public SpeechInitiator getDefaultInstanceForType() {
                return SpeechInitiator.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public SpeechInitiator build() {
                SpeechInitiator speechInitiatorBuildPartial = buildPartial();
                if (speechInitiatorBuildPartial.isInitialized()) {
                    return speechInitiatorBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) speechInitiatorBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public SpeechInitiator buildPartial() {
                SpeechInitiator speechInitiator = new SpeechInitiator(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(speechInitiator);
                }
                onBuilt();
                return speechInitiator;
            }

            private void buildPartial0(SpeechInitiator speechInitiator) {
                WakeWord wakeWord;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    speechInitiator.type_ = this.type_;
                }
                if ((i & 2) != 0) {
                    SingleFieldBuilderV3<WakeWord, WakeWord.Builder, WakeWordOrBuilder> singleFieldBuilderV3 = this.wakeWordBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        wakeWord = this.wakeWord_;
                    } else {
                        wakeWord = (WakeWord) singleFieldBuilderV3.build();
                    }
                    speechInitiator.wakeWord_ = wakeWord;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo3459clone() {
                return (Builder) super.mo3459clone();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo3458clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo3458clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo3461setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.mo3461setRepeatedField(fieldDescriptor, i, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof SpeechInitiator) {
                    return mergeFrom((SpeechInitiator) message);
                }
                super.mergeFrom(message);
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
                mo3460mergeUnknownFields(speechInitiator.getUnknownFields());
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.type_ = codedInputStream.readEnum();
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    codedInputStream.readMessage(getWakeWordFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 2;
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
            public int getTypeValue() {
                return this.type_;
            }

            public Builder setTypeValue(int i) {
                this.type_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
            public Type getType() {
                Type typeForNumber = Type.forNumber(this.type_);
                return typeForNumber == null ? Type.UNRECOGNIZED : typeForNumber;
            }

            public Builder setType(Type type) {
                type.getClass();
                this.bitField0_ |= 1;
                this.type_ = type.getNumber();
                onChanged();
                return this;
            }

            public Builder clearType() {
                this.bitField0_ &= -2;
                this.type_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
            public boolean hasWakeWord() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
            public WakeWord getWakeWord() {
                SingleFieldBuilderV3<WakeWord, WakeWord.Builder, WakeWordOrBuilder> singleFieldBuilderV3 = this.wakeWordBuilder_;
                if (singleFieldBuilderV3 == null) {
                    WakeWord wakeWord = this.wakeWord_;
                    return wakeWord == null ? WakeWord.getDefaultInstance() : wakeWord;
                }
                return (WakeWord) singleFieldBuilderV3.getMessage();
            }

            public Builder setWakeWord(WakeWord wakeWord) {
                SingleFieldBuilderV3<WakeWord, WakeWord.Builder, WakeWordOrBuilder> singleFieldBuilderV3 = this.wakeWordBuilder_;
                if (singleFieldBuilderV3 == null) {
                    wakeWord.getClass();
                    this.wakeWord_ = wakeWord;
                } else {
                    singleFieldBuilderV3.setMessage(wakeWord);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setWakeWord(WakeWord.Builder builder) {
                SingleFieldBuilderV3<WakeWord, WakeWord.Builder, WakeWordOrBuilder> singleFieldBuilderV3 = this.wakeWordBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.wakeWord_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder mergeWakeWord(WakeWord wakeWord) {
                WakeWord wakeWord2;
                SingleFieldBuilderV3<WakeWord, WakeWord.Builder, WakeWordOrBuilder> singleFieldBuilderV3 = this.wakeWordBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 2) != 0 && (wakeWord2 = this.wakeWord_) != null && wakeWord2 != WakeWord.getDefaultInstance()) {
                        getWakeWordBuilder().mergeFrom(wakeWord);
                    } else {
                        this.wakeWord_ = wakeWord;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(wakeWord);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearWakeWord() {
                this.bitField0_ &= -3;
                this.wakeWord_ = null;
                SingleFieldBuilderV3<WakeWord, WakeWord.Builder, WakeWordOrBuilder> singleFieldBuilderV3 = this.wakeWordBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.wakeWordBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public WakeWord.Builder getWakeWordBuilder() {
                this.bitField0_ |= 2;
                onChanged();
                return (WakeWord.Builder) getWakeWordFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechInitiatorOrBuilder
            public WakeWordOrBuilder getWakeWordOrBuilder() {
                SingleFieldBuilderV3<WakeWord, WakeWord.Builder, WakeWordOrBuilder> singleFieldBuilderV3 = this.wakeWordBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (WakeWordOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                WakeWord wakeWord = this.wakeWord_;
                return wakeWord == null ? WakeWord.getDefaultInstance() : wakeWord;
            }

            private SingleFieldBuilderV3<WakeWord, WakeWord.Builder, WakeWordOrBuilder> getWakeWordFieldBuilder() {
                if (this.wakeWordBuilder_ == null) {
                    this.wakeWordBuilder_ = new SingleFieldBuilderV3<>(getWakeWord(), getParentForChildren(), isClean());
                    this.wakeWord_ = null;
                }
                return this.wakeWordBuilder_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo3460mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo3460mergeUnknownFields(unknownFieldSet);
            }
        }

        public static SpeechInitiator getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SpeechInitiator> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<SpeechInitiator> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public SpeechInitiator getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class SpeechSettings extends GeneratedMessageV3 implements SpeechSettingsOrBuilder {
        public static final int AUDIO_FORMAT_FIELD_NUMBER = 2;
        public static final int AUDIO_PROFILE_FIELD_NUMBER = 1;
        public static final int AUDIO_SOURCE_FIELD_NUMBER = 3;
        private static final SpeechSettings DEFAULT_INSTANCE = new SpeechSettings();
        private static final Parser<SpeechSettings> PARSER = new AbstractParser<SpeechSettings>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettings.1
            @Override // com.google.protobuf.Parser
            public SpeechSettings parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = SpeechSettings.newBuilder();
                try {
                    builderNewBuilder.mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.buildPartial();
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (IOException e3) {
                    throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builderNewBuilder.buildPartial());
                }
            }
        };
        private static final long serialVersionUID = 0;
        private int audioFormat_;
        private int audioProfile_;
        private int audioSource_;
        private byte memoizedIsInitialized;

        private SpeechSettings(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.audioProfile_ = 0;
            this.audioFormat_ = 0;
            this.audioSource_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private SpeechSettings() {
            this.memoizedIsInitialized = (byte) -1;
            this.audioProfile_ = 0;
            this.audioFormat_ = 0;
            this.audioSource_ = 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SpeechSettings();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_fieldAccessorTable.ensureFieldAccessorsInitialized(SpeechSettings.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
        public int getAudioProfileValue() {
            return this.audioProfile_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
        public AudioProfile getAudioProfile() {
            AudioProfile audioProfileForNumber = AudioProfile.forNumber(this.audioProfile_);
            return audioProfileForNumber == null ? AudioProfile.UNRECOGNIZED : audioProfileForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
        public int getAudioFormatValue() {
            return this.audioFormat_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
        public AudioFormat getAudioFormat() {
            AudioFormat audioFormatForNumber = AudioFormat.forNumber(this.audioFormat_);
            return audioFormatForNumber == null ? AudioFormat.UNRECOGNIZED : audioFormatForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
        public int getAudioSourceValue() {
            return this.audioSource_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
        public AudioSource getAudioSource() {
            AudioSource audioSourceForNumber = AudioSource.forNumber(this.audioSource_);
            return audioSourceForNumber == null ? AudioSource.UNRECOGNIZED : audioSourceForNumber;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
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

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.audioProfile_ != AudioProfile.CLOSE_TALK.getNumber()) {
                codedOutputStream.writeEnum(1, this.audioProfile_);
            }
            if (this.audioFormat_ != AudioFormat.PCM_L16_16KHZ_MONO.getNumber()) {
                codedOutputStream.writeEnum(2, this.audioFormat_);
            }
            if (this.audioSource_ != AudioSource.STREAM.getNumber()) {
                codedOutputStream.writeEnum(3, this.audioSource_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeEnumSize = this.audioProfile_ != AudioProfile.CLOSE_TALK.getNumber() ? CodedOutputStream.computeEnumSize(1, this.audioProfile_) : 0;
            if (this.audioFormat_ != AudioFormat.PCM_L16_16KHZ_MONO.getNumber()) {
                iComputeEnumSize += CodedOutputStream.computeEnumSize(2, this.audioFormat_);
            }
            if (this.audioSource_ != AudioSource.STREAM.getNumber()) {
                iComputeEnumSize += CodedOutputStream.computeEnumSize(3, this.audioSource_);
            }
            int serializedSize = iComputeEnumSize + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SpeechSettings)) {
                return super.equals(obj);
            }
            SpeechSettings speechSettings = (SpeechSettings) obj;
            return this.audioProfile_ == speechSettings.audioProfile_ && this.audioFormat_ == speechSettings.audioFormat_ && this.audioSource_ == speechSettings.audioSource_ && getUnknownFields().equals(speechSettings.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.audioProfile_) * 37) + 2) * 53) + this.audioFormat_) * 37) + 3) * 53) + this.audioSource_) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static SpeechSettings parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static SpeechSettings parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SpeechSettings parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static SpeechSettings parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SpeechSettings parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static SpeechSettings parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SpeechSettings parseFrom(InputStream inputStream) throws IOException {
            return (SpeechSettings) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SpeechSettings parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SpeechSettings) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SpeechSettings parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SpeechSettings) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SpeechSettings parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SpeechSettings) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SpeechSettings parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SpeechSettings) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SpeechSettings parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SpeechSettings) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SpeechSettings speechSettings) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(speechSettings);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SpeechSettingsOrBuilder {
            private int audioFormat_;
            private int audioProfile_;
            private int audioSource_;
            private int bitField0_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_fieldAccessorTable.ensureFieldAccessorsInitialized(SpeechSettings.class, Builder.class);
            }

            private Builder() {
                this.audioProfile_ = 0;
                this.audioFormat_ = 0;
                this.audioSource_ = 0;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.audioProfile_ = 0;
                this.audioFormat_ = 0;
                this.audioSource_ = 0;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.audioProfile_ = 0;
                this.audioFormat_ = 0;
                this.audioSource_ = 0;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public SpeechSettings getDefaultInstanceForType() {
                return SpeechSettings.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public SpeechSettings build() {
                SpeechSettings speechSettingsBuildPartial = buildPartial();
                if (speechSettingsBuildPartial.isInitialized()) {
                    return speechSettingsBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) speechSettingsBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public SpeechSettings buildPartial() {
                SpeechSettings speechSettings = new SpeechSettings(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(speechSettings);
                }
                onBuilt();
                return speechSettings;
            }

            private void buildPartial0(SpeechSettings speechSettings) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    speechSettings.audioProfile_ = this.audioProfile_;
                }
                if ((i & 2) != 0) {
                    speechSettings.audioFormat_ = this.audioFormat_;
                }
                if ((i & 4) != 0) {
                    speechSettings.audioSource_ = this.audioSource_;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo3459clone() {
                return (Builder) super.mo3459clone();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo3458clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo3458clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo3461setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.mo3461setRepeatedField(fieldDescriptor, i, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof SpeechSettings) {
                    return mergeFrom((SpeechSettings) message);
                }
                super.mergeFrom(message);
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
                mo3460mergeUnknownFields(speechSettings.getUnknownFields());
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.audioProfile_ = codedInputStream.readEnum();
                                    this.bitField0_ |= 1;
                                } else if (tag == 16) {
                                    this.audioFormat_ = codedInputStream.readEnum();
                                    this.bitField0_ |= 2;
                                } else if (tag == 24) {
                                    this.audioSource_ = codedInputStream.readEnum();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
            public int getAudioProfileValue() {
                return this.audioProfile_;
            }

            public Builder setAudioProfileValue(int i) {
                this.audioProfile_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
            public AudioProfile getAudioProfile() {
                AudioProfile audioProfileForNumber = AudioProfile.forNumber(this.audioProfile_);
                return audioProfileForNumber == null ? AudioProfile.UNRECOGNIZED : audioProfileForNumber;
            }

            public Builder setAudioProfile(AudioProfile audioProfile) {
                audioProfile.getClass();
                this.bitField0_ |= 1;
                this.audioProfile_ = audioProfile.getNumber();
                onChanged();
                return this;
            }

            public Builder clearAudioProfile() {
                this.bitField0_ &= -2;
                this.audioProfile_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
            public int getAudioFormatValue() {
                return this.audioFormat_;
            }

            public Builder setAudioFormatValue(int i) {
                this.audioFormat_ = i;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
            public AudioFormat getAudioFormat() {
                AudioFormat audioFormatForNumber = AudioFormat.forNumber(this.audioFormat_);
                return audioFormatForNumber == null ? AudioFormat.UNRECOGNIZED : audioFormatForNumber;
            }

            public Builder setAudioFormat(AudioFormat audioFormat) {
                audioFormat.getClass();
                this.bitField0_ |= 2;
                this.audioFormat_ = audioFormat.getNumber();
                onChanged();
                return this;
            }

            public Builder clearAudioFormat() {
                this.bitField0_ &= -3;
                this.audioFormat_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
            public int getAudioSourceValue() {
                return this.audioSource_;
            }

            public Builder setAudioSourceValue(int i) {
                this.audioSource_ = i;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechSettingsOrBuilder
            public AudioSource getAudioSource() {
                AudioSource audioSourceForNumber = AudioSource.forNumber(this.audioSource_);
                return audioSourceForNumber == null ? AudioSource.UNRECOGNIZED : audioSourceForNumber;
            }

            public Builder setAudioSource(AudioSource audioSource) {
                audioSource.getClass();
                this.bitField0_ |= 4;
                this.audioSource_ = audioSource.getNumber();
                onChanged();
                return this;
            }

            public Builder clearAudioSource() {
                this.bitField0_ &= -5;
                this.audioSource_ = 0;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo3460mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo3460mergeUnknownFields(unknownFieldSet);
            }
        }

        public static SpeechSettings getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SpeechSettings> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<SpeechSettings> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public SpeechSettings getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class Dialog extends GeneratedMessageV3 implements DialogOrBuilder {
        public static final int ID_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private int id_;
        private byte memoizedIsInitialized;
        private static final Dialog DEFAULT_INSTANCE = new Dialog();
        private static final Parser<Dialog> PARSER = new AbstractParser<Dialog>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.Dialog.1
            @Override // com.google.protobuf.Parser
            public Dialog parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Dialog.newBuilder();
                try {
                    builderNewBuilder.mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.buildPartial();
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (IOException e3) {
                    throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builderNewBuilder.buildPartial());
                }
            }
        };

        private Dialog(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.id_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private Dialog() {
            this.id_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Dialog();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_fieldAccessorTable.ensureFieldAccessorsInitialized(Dialog.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.DialogOrBuilder
        public int getId() {
            return this.id_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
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

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            int i = this.id_;
            if (i != 0) {
                codedOutputStream.writeUInt32(1, i);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int i2 = this.id_;
            int iComputeUInt32Size = (i2 != 0 ? CodedOutputStream.computeUInt32Size(1, i2) : 0) + getUnknownFields().getSerializedSize();
            this.memoizedSize = iComputeUInt32Size;
            return iComputeUInt32Size;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Dialog)) {
                return super.equals(obj);
            }
            Dialog dialog = (Dialog) obj;
            return getId() == dialog.getId() && getUnknownFields().equals(dialog.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getId()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static Dialog parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Dialog parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Dialog parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static Dialog parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Dialog parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static Dialog parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Dialog parseFrom(InputStream inputStream) throws IOException {
            return (Dialog) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Dialog parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Dialog) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Dialog parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Dialog) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Dialog parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Dialog) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Dialog parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Dialog) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Dialog parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Dialog) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Dialog dialog) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(dialog);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DialogOrBuilder {
            private int bitField0_;
            private int id_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_fieldAccessorTable.ensureFieldAccessorsInitialized(Dialog.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.id_ = 0;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Dialog getDefaultInstanceForType() {
                return Dialog.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Dialog build() {
                Dialog dialogBuildPartial = buildPartial();
                if (dialogBuildPartial.isInitialized()) {
                    return dialogBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) dialogBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Dialog buildPartial() {
                Dialog dialog = new Dialog(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(dialog);
                }
                onBuilt();
                return dialog;
            }

            private void buildPartial0(Dialog dialog) {
                if ((this.bitField0_ & 1) != 0) {
                    dialog.id_ = this.id_;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo3459clone() {
                return (Builder) super.mo3459clone();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo3458clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo3458clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo3461setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.mo3461setRepeatedField(fieldDescriptor, i, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof Dialog) {
                    return mergeFrom((Dialog) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Dialog dialog) {
                if (dialog == Dialog.getDefaultInstance()) {
                    return this;
                }
                if (dialog.getId() != 0) {
                    setId(dialog.getId());
                }
                mo3460mergeUnknownFields(dialog.getUnknownFields());
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.id_ = codedInputStream.readUInt32();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.DialogOrBuilder
            public int getId() {
                return this.id_;
            }

            public Builder setId(int i) {
                this.id_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearId() {
                this.bitField0_ &= -2;
                this.id_ = 0;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo3460mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo3460mergeUnknownFields(unknownFieldSet);
            }
        }

        public static Dialog getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Dialog> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<Dialog> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public Dialog getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class SpeechProvider extends GeneratedMessageV3 implements SpeechProviderOrBuilder {
        public static final int DIALOG_FIELD_NUMBER = 2;
        public static final int SPEECH_SETTINGS_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private Dialog dialog_;
        private byte memoizedIsInitialized;
        private SpeechSettings speechSettings_;
        private static final SpeechProvider DEFAULT_INSTANCE = new SpeechProvider();
        private static final Parser<SpeechProvider> PARSER = new AbstractParser<SpeechProvider>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProvider.1
            @Override // com.google.protobuf.Parser
            public SpeechProvider parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = SpeechProvider.newBuilder();
                try {
                    builderNewBuilder.mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.buildPartial();
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (IOException e3) {
                    throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builderNewBuilder.buildPartial());
                }
            }
        };

        private SpeechProvider(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private SpeechProvider() {
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SpeechProvider();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_fieldAccessorTable.ensureFieldAccessorsInitialized(SpeechProvider.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
        public boolean hasSpeechSettings() {
            return this.speechSettings_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
        public SpeechSettings getSpeechSettings() {
            SpeechSettings speechSettings = this.speechSettings_;
            return speechSettings == null ? SpeechSettings.getDefaultInstance() : speechSettings;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
        public SpeechSettingsOrBuilder getSpeechSettingsOrBuilder() {
            SpeechSettings speechSettings = this.speechSettings_;
            return speechSettings == null ? SpeechSettings.getDefaultInstance() : speechSettings;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
        public boolean hasDialog() {
            return this.dialog_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
        public Dialog getDialog() {
            Dialog dialog = this.dialog_;
            return dialog == null ? Dialog.getDefaultInstance() : dialog;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
        public DialogOrBuilder getDialogOrBuilder() {
            Dialog dialog = this.dialog_;
            return dialog == null ? Dialog.getDefaultInstance() : dialog;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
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

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.speechSettings_ != null) {
                codedOutputStream.writeMessage(1, getSpeechSettings());
            }
            if (this.dialog_ != null) {
                codedOutputStream.writeMessage(2, getDialog());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = this.speechSettings_ != null ? CodedOutputStream.computeMessageSize(1, getSpeechSettings()) : 0;
            if (this.dialog_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, getDialog());
            }
            int serializedSize = iComputeMessageSize + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SpeechProvider)) {
                return super.equals(obj);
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

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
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
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static SpeechProvider parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static SpeechProvider parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SpeechProvider parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static SpeechProvider parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SpeechProvider parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static SpeechProvider parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SpeechProvider parseFrom(InputStream inputStream) throws IOException {
            return (SpeechProvider) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SpeechProvider parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SpeechProvider) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SpeechProvider parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SpeechProvider) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SpeechProvider parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SpeechProvider) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SpeechProvider parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SpeechProvider) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SpeechProvider parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SpeechProvider) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SpeechProvider speechProvider) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(speechProvider);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SpeechProviderOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> dialogBuilder_;
            private Dialog dialog_;
            private SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> speechSettingsBuilder_;
            private SpeechSettings speechSettings_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_fieldAccessorTable.ensureFieldAccessorsInitialized(SpeechProvider.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.speechSettings_ = null;
                SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.speechSettingsBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.speechSettingsBuilder_ = null;
                }
                this.dialog_ = null;
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV4 = this.dialogBuilder_;
                if (singleFieldBuilderV4 != null) {
                    singleFieldBuilderV4.dispose();
                    this.dialogBuilder_ = null;
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public SpeechProvider getDefaultInstanceForType() {
                return SpeechProvider.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public SpeechProvider build() {
                SpeechProvider speechProviderBuildPartial = buildPartial();
                if (speechProviderBuildPartial.isInitialized()) {
                    return speechProviderBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) speechProviderBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public SpeechProvider buildPartial() {
                SpeechProvider speechProvider = new SpeechProvider(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(speechProvider);
                }
                onBuilt();
                return speechProvider;
            }

            private void buildPartial0(SpeechProvider speechProvider) {
                Dialog dialog;
                SpeechSettings speechSettings;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.speechSettingsBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        speechSettings = this.speechSettings_;
                    } else {
                        speechSettings = (SpeechSettings) singleFieldBuilderV3.build();
                    }
                    speechProvider.speechSettings_ = speechSettings;
                }
                if ((i & 2) != 0) {
                    SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV4 = this.dialogBuilder_;
                    if (singleFieldBuilderV4 == null) {
                        dialog = this.dialog_;
                    } else {
                        dialog = (Dialog) singleFieldBuilderV4.build();
                    }
                    speechProvider.dialog_ = dialog;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo3459clone() {
                return (Builder) super.mo3459clone();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo3458clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo3458clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo3461setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.mo3461setRepeatedField(fieldDescriptor, i, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof SpeechProvider) {
                    return mergeFrom((SpeechProvider) message);
                }
                super.mergeFrom(message);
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
                mo3460mergeUnknownFields(speechProvider.getUnknownFields());
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    codedInputStream.readMessage(getSpeechSettingsFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    codedInputStream.readMessage(getDialogFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 2;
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
            public boolean hasSpeechSettings() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
            public SpeechSettings getSpeechSettings() {
                SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.speechSettingsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    SpeechSettings speechSettings = this.speechSettings_;
                    return speechSettings == null ? SpeechSettings.getDefaultInstance() : speechSettings;
                }
                return (SpeechSettings) singleFieldBuilderV3.getMessage();
            }

            public Builder setSpeechSettings(SpeechSettings speechSettings) {
                SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.speechSettingsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    speechSettings.getClass();
                    this.speechSettings_ = speechSettings;
                } else {
                    singleFieldBuilderV3.setMessage(speechSettings);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setSpeechSettings(SpeechSettings.Builder builder) {
                SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.speechSettingsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.speechSettings_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeSpeechSettings(SpeechSettings speechSettings) {
                SpeechSettings speechSettings2;
                SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.speechSettingsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (speechSettings2 = this.speechSettings_) != null && speechSettings2 != SpeechSettings.getDefaultInstance()) {
                        getSpeechSettingsBuilder().mergeFrom(speechSettings);
                    } else {
                        this.speechSettings_ = speechSettings;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(speechSettings);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearSpeechSettings() {
                this.bitField0_ &= -2;
                this.speechSettings_ = null;
                SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.speechSettingsBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.speechSettingsBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public SpeechSettings.Builder getSpeechSettingsBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return (SpeechSettings.Builder) getSpeechSettingsFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
            public SpeechSettingsOrBuilder getSpeechSettingsOrBuilder() {
                SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.speechSettingsBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (SpeechSettingsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                SpeechSettings speechSettings = this.speechSettings_;
                return speechSettings == null ? SpeechSettings.getDefaultInstance() : speechSettings;
            }

            private SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> getSpeechSettingsFieldBuilder() {
                if (this.speechSettingsBuilder_ == null) {
                    this.speechSettingsBuilder_ = new SingleFieldBuilderV3<>(getSpeechSettings(), getParentForChildren(), isClean());
                    this.speechSettings_ = null;
                }
                return this.speechSettingsBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
            public boolean hasDialog() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
            public Dialog getDialog() {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    Dialog dialog = this.dialog_;
                    return dialog == null ? Dialog.getDefaultInstance() : dialog;
                }
                return (Dialog) singleFieldBuilderV3.getMessage();
            }

            public Builder setDialog(Dialog dialog) {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    dialog.getClass();
                    this.dialog_ = dialog;
                } else {
                    singleFieldBuilderV3.setMessage(dialog);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setDialog(Dialog.Builder builder) {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.dialog_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder mergeDialog(Dialog dialog) {
                Dialog dialog2;
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 2) != 0 && (dialog2 = this.dialog_) != null && dialog2 != Dialog.getDefaultInstance()) {
                        getDialogBuilder().mergeFrom(dialog);
                    } else {
                        this.dialog_ = dialog;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(dialog);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearDialog() {
                this.bitField0_ &= -3;
                this.dialog_ = null;
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.dialogBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public Dialog.Builder getDialogBuilder() {
                this.bitField0_ |= 2;
                onChanged();
                return (Dialog.Builder) getDialogFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.SpeechProviderOrBuilder
            public DialogOrBuilder getDialogOrBuilder() {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (DialogOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                Dialog dialog = this.dialog_;
                return dialog == null ? Dialog.getDefaultInstance() : dialog;
            }

            private SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> getDialogFieldBuilder() {
                if (this.dialogBuilder_ == null) {
                    this.dialogBuilder_ = new SingleFieldBuilderV3<>(getDialog(), getParentForChildren(), isClean());
                    this.dialog_ = null;
                }
                return this.dialogBuilder_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo3460mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo3460mergeUnknownFields(unknownFieldSet);
            }
        }

        public static SpeechProvider getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SpeechProvider> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<SpeechProvider> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public SpeechProvider getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class StartSpeech extends GeneratedMessageV3 implements StartSpeechOrBuilder {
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
        private static final Parser<StartSpeech> PARSER = new AbstractParser<StartSpeech>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeech.1
            @Override // com.google.protobuf.Parser
            public StartSpeech parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = StartSpeech.newBuilder();
                try {
                    builderNewBuilder.mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.buildPartial();
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (IOException e3) {
                    throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builderNewBuilder.buildPartial());
                }
            }
        };

        private StartSpeech(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.suppressEndpointEarcon_ = false;
            this.suppressStartEarcon_ = false;
            this.memoizedIsInitialized = (byte) -1;
        }

        private StartSpeech() {
            this.suppressEndpointEarcon_ = false;
            this.suppressStartEarcon_ = false;
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new StartSpeech();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_fieldAccessorTable.ensureFieldAccessorsInitialized(StartSpeech.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public boolean hasSettings() {
            return this.settings_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public SpeechSettings getSettings() {
            SpeechSettings speechSettings = this.settings_;
            return speechSettings == null ? SpeechSettings.getDefaultInstance() : speechSettings;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public SpeechSettingsOrBuilder getSettingsOrBuilder() {
            SpeechSettings speechSettings = this.settings_;
            return speechSettings == null ? SpeechSettings.getDefaultInstance() : speechSettings;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public boolean hasInitiator() {
            return this.initiator_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public SpeechInitiator getInitiator() {
            SpeechInitiator speechInitiator = this.initiator_;
            return speechInitiator == null ? SpeechInitiator.getDefaultInstance() : speechInitiator;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public SpeechInitiatorOrBuilder getInitiatorOrBuilder() {
            SpeechInitiator speechInitiator = this.initiator_;
            return speechInitiator == null ? SpeechInitiator.getDefaultInstance() : speechInitiator;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public boolean hasDialog() {
            return this.dialog_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public Dialog getDialog() {
            Dialog dialog = this.dialog_;
            return dialog == null ? Dialog.getDefaultInstance() : dialog;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public DialogOrBuilder getDialogOrBuilder() {
            Dialog dialog = this.dialog_;
            return dialog == null ? Dialog.getDefaultInstance() : dialog;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public boolean getSuppressEndpointEarcon() {
            return this.suppressEndpointEarcon_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
        public boolean getSuppressStartEarcon() {
            return this.suppressStartEarcon_;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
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

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.settings_ != null) {
                codedOutputStream.writeMessage(1, getSettings());
            }
            if (this.initiator_ != null) {
                codedOutputStream.writeMessage(2, getInitiator());
            }
            if (this.dialog_ != null) {
                codedOutputStream.writeMessage(3, getDialog());
            }
            boolean z = this.suppressEndpointEarcon_;
            if (z) {
                codedOutputStream.writeBool(4, z);
            }
            boolean z2 = this.suppressStartEarcon_;
            if (z2) {
                codedOutputStream.writeBool(5, z2);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = this.settings_ != null ? CodedOutputStream.computeMessageSize(1, getSettings()) : 0;
            if (this.initiator_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, getInitiator());
            }
            if (this.dialog_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(3, getDialog());
            }
            boolean z = this.suppressEndpointEarcon_;
            if (z) {
                iComputeMessageSize += CodedOutputStream.computeBoolSize(4, z);
            }
            boolean z2 = this.suppressStartEarcon_;
            if (z2) {
                iComputeMessageSize += CodedOutputStream.computeBoolSize(5, z2);
            }
            int serializedSize = iComputeMessageSize + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StartSpeech)) {
                return super.equals(obj);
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

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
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
            int iHashBoolean = (((((((((iHashCode * 37) + 4) * 53) + Internal.hashBoolean(getSuppressEndpointEarcon())) * 37) + 5) * 53) + Internal.hashBoolean(getSuppressStartEarcon())) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashBoolean;
            return iHashBoolean;
        }

        public static StartSpeech parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static StartSpeech parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static StartSpeech parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static StartSpeech parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static StartSpeech parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static StartSpeech parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static StartSpeech parseFrom(InputStream inputStream) throws IOException {
            return (StartSpeech) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static StartSpeech parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StartSpeech) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static StartSpeech parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (StartSpeech) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static StartSpeech parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StartSpeech) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static StartSpeech parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (StartSpeech) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static StartSpeech parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StartSpeech) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(StartSpeech startSpeech) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(startSpeech);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements StartSpeechOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> dialogBuilder_;
            private Dialog dialog_;
            private SingleFieldBuilderV3<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> initiatorBuilder_;
            private SpeechInitiator initiator_;
            private SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> settingsBuilder_;
            private SpeechSettings settings_;
            private boolean suppressEndpointEarcon_;
            private boolean suppressStartEarcon_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_fieldAccessorTable.ensureFieldAccessorsInitialized(StartSpeech.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.settings_ = null;
                SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.settingsBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.settingsBuilder_ = null;
                }
                this.initiator_ = null;
                SingleFieldBuilderV3<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> singleFieldBuilderV4 = this.initiatorBuilder_;
                if (singleFieldBuilderV4 != null) {
                    singleFieldBuilderV4.dispose();
                    this.initiatorBuilder_ = null;
                }
                this.dialog_ = null;
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV5 = this.dialogBuilder_;
                if (singleFieldBuilderV5 != null) {
                    singleFieldBuilderV5.dispose();
                    this.dialogBuilder_ = null;
                }
                this.suppressEndpointEarcon_ = false;
                this.suppressStartEarcon_ = false;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public StartSpeech getDefaultInstanceForType() {
                return StartSpeech.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public StartSpeech build() {
                StartSpeech startSpeechBuildPartial = buildPartial();
                if (startSpeechBuildPartial.isInitialized()) {
                    return startSpeechBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) startSpeechBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public StartSpeech buildPartial() {
                StartSpeech startSpeech = new StartSpeech(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(startSpeech);
                }
                onBuilt();
                return startSpeech;
            }

            private void buildPartial0(StartSpeech startSpeech) {
                Dialog dialog;
                SpeechInitiator speechInitiator;
                SpeechSettings speechSettings;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.settingsBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        speechSettings = this.settings_;
                    } else {
                        speechSettings = (SpeechSettings) singleFieldBuilderV3.build();
                    }
                    startSpeech.settings_ = speechSettings;
                }
                if ((i & 2) != 0) {
                    SingleFieldBuilderV3<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> singleFieldBuilderV4 = this.initiatorBuilder_;
                    if (singleFieldBuilderV4 == null) {
                        speechInitiator = this.initiator_;
                    } else {
                        speechInitiator = (SpeechInitiator) singleFieldBuilderV4.build();
                    }
                    startSpeech.initiator_ = speechInitiator;
                }
                if ((i & 4) != 0) {
                    SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV5 = this.dialogBuilder_;
                    if (singleFieldBuilderV5 == null) {
                        dialog = this.dialog_;
                    } else {
                        dialog = (Dialog) singleFieldBuilderV5.build();
                    }
                    startSpeech.dialog_ = dialog;
                }
                if ((i & 8) != 0) {
                    startSpeech.suppressEndpointEarcon_ = this.suppressEndpointEarcon_;
                }
                if ((i & 16) != 0) {
                    startSpeech.suppressStartEarcon_ = this.suppressStartEarcon_;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo3459clone() {
                return (Builder) super.mo3459clone();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo3458clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo3458clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo3461setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.mo3461setRepeatedField(fieldDescriptor, i, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof StartSpeech) {
                    return mergeFrom((StartSpeech) message);
                }
                super.mergeFrom(message);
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
                mo3460mergeUnknownFields(startSpeech.getUnknownFields());
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    codedInputStream.readMessage(getSettingsFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    codedInputStream.readMessage(getInitiatorFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 2;
                                } else if (tag == 26) {
                                    codedInputStream.readMessage(getDialogFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 4;
                                } else if (tag == 32) {
                                    this.suppressEndpointEarcon_ = codedInputStream.readBool();
                                    this.bitField0_ |= 8;
                                } else if (tag == 40) {
                                    this.suppressStartEarcon_ = codedInputStream.readBool();
                                    this.bitField0_ |= 16;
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public boolean hasSettings() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public SpeechSettings getSettings() {
                SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.settingsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    SpeechSettings speechSettings = this.settings_;
                    return speechSettings == null ? SpeechSettings.getDefaultInstance() : speechSettings;
                }
                return (SpeechSettings) singleFieldBuilderV3.getMessage();
            }

            public Builder setSettings(SpeechSettings speechSettings) {
                SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.settingsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    speechSettings.getClass();
                    this.settings_ = speechSettings;
                } else {
                    singleFieldBuilderV3.setMessage(speechSettings);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setSettings(SpeechSettings.Builder builder) {
                SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.settingsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.settings_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeSettings(SpeechSettings speechSettings) {
                SpeechSettings speechSettings2;
                SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.settingsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (speechSettings2 = this.settings_) != null && speechSettings2 != SpeechSettings.getDefaultInstance()) {
                        getSettingsBuilder().mergeFrom(speechSettings);
                    } else {
                        this.settings_ = speechSettings;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(speechSettings);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearSettings() {
                this.bitField0_ &= -2;
                this.settings_ = null;
                SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.settingsBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.settingsBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public SpeechSettings.Builder getSettingsBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return (SpeechSettings.Builder) getSettingsFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public SpeechSettingsOrBuilder getSettingsOrBuilder() {
                SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> singleFieldBuilderV3 = this.settingsBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (SpeechSettingsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                SpeechSettings speechSettings = this.settings_;
                return speechSettings == null ? SpeechSettings.getDefaultInstance() : speechSettings;
            }

            private SingleFieldBuilderV3<SpeechSettings, SpeechSettings.Builder, SpeechSettingsOrBuilder> getSettingsFieldBuilder() {
                if (this.settingsBuilder_ == null) {
                    this.settingsBuilder_ = new SingleFieldBuilderV3<>(getSettings(), getParentForChildren(), isClean());
                    this.settings_ = null;
                }
                return this.settingsBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public boolean hasInitiator() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public SpeechInitiator getInitiator() {
                SingleFieldBuilderV3<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> singleFieldBuilderV3 = this.initiatorBuilder_;
                if (singleFieldBuilderV3 == null) {
                    SpeechInitiator speechInitiator = this.initiator_;
                    return speechInitiator == null ? SpeechInitiator.getDefaultInstance() : speechInitiator;
                }
                return (SpeechInitiator) singleFieldBuilderV3.getMessage();
            }

            public Builder setInitiator(SpeechInitiator speechInitiator) {
                SingleFieldBuilderV3<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> singleFieldBuilderV3 = this.initiatorBuilder_;
                if (singleFieldBuilderV3 == null) {
                    speechInitiator.getClass();
                    this.initiator_ = speechInitiator;
                } else {
                    singleFieldBuilderV3.setMessage(speechInitiator);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setInitiator(SpeechInitiator.Builder builder) {
                SingleFieldBuilderV3<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> singleFieldBuilderV3 = this.initiatorBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.initiator_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder mergeInitiator(SpeechInitiator speechInitiator) {
                SpeechInitiator speechInitiator2;
                SingleFieldBuilderV3<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> singleFieldBuilderV3 = this.initiatorBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 2) != 0 && (speechInitiator2 = this.initiator_) != null && speechInitiator2 != SpeechInitiator.getDefaultInstance()) {
                        getInitiatorBuilder().mergeFrom(speechInitiator);
                    } else {
                        this.initiator_ = speechInitiator;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(speechInitiator);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearInitiator() {
                this.bitField0_ &= -3;
                this.initiator_ = null;
                SingleFieldBuilderV3<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> singleFieldBuilderV3 = this.initiatorBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.initiatorBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public SpeechInitiator.Builder getInitiatorBuilder() {
                this.bitField0_ |= 2;
                onChanged();
                return (SpeechInitiator.Builder) getInitiatorFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public SpeechInitiatorOrBuilder getInitiatorOrBuilder() {
                SingleFieldBuilderV3<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> singleFieldBuilderV3 = this.initiatorBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (SpeechInitiatorOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                SpeechInitiator speechInitiator = this.initiator_;
                return speechInitiator == null ? SpeechInitiator.getDefaultInstance() : speechInitiator;
            }

            private SingleFieldBuilderV3<SpeechInitiator, SpeechInitiator.Builder, SpeechInitiatorOrBuilder> getInitiatorFieldBuilder() {
                if (this.initiatorBuilder_ == null) {
                    this.initiatorBuilder_ = new SingleFieldBuilderV3<>(getInitiator(), getParentForChildren(), isClean());
                    this.initiator_ = null;
                }
                return this.initiatorBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public boolean hasDialog() {
                return (this.bitField0_ & 4) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public Dialog getDialog() {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    Dialog dialog = this.dialog_;
                    return dialog == null ? Dialog.getDefaultInstance() : dialog;
                }
                return (Dialog) singleFieldBuilderV3.getMessage();
            }

            public Builder setDialog(Dialog dialog) {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    dialog.getClass();
                    this.dialog_ = dialog;
                } else {
                    singleFieldBuilderV3.setMessage(dialog);
                }
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder setDialog(Dialog.Builder builder) {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.dialog_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder mergeDialog(Dialog dialog) {
                Dialog dialog2;
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 4) != 0 && (dialog2 = this.dialog_) != null && dialog2 != Dialog.getDefaultInstance()) {
                        getDialogBuilder().mergeFrom(dialog);
                    } else {
                        this.dialog_ = dialog;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(dialog);
                }
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearDialog() {
                this.bitField0_ &= -5;
                this.dialog_ = null;
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.dialogBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public Dialog.Builder getDialogBuilder() {
                this.bitField0_ |= 4;
                onChanged();
                return (Dialog.Builder) getDialogFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public DialogOrBuilder getDialogOrBuilder() {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (DialogOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                Dialog dialog = this.dialog_;
                return dialog == null ? Dialog.getDefaultInstance() : dialog;
            }

            private SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> getDialogFieldBuilder() {
                if (this.dialogBuilder_ == null) {
                    this.dialogBuilder_ = new SingleFieldBuilderV3<>(getDialog(), getParentForChildren(), isClean());
                    this.dialog_ = null;
                }
                return this.dialogBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public boolean getSuppressEndpointEarcon() {
                return this.suppressEndpointEarcon_;
            }

            public Builder setSuppressEndpointEarcon(boolean z) {
                this.suppressEndpointEarcon_ = z;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder clearSuppressEndpointEarcon() {
                this.bitField0_ &= -9;
                this.suppressEndpointEarcon_ = false;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StartSpeechOrBuilder
            public boolean getSuppressStartEarcon() {
                return this.suppressStartEarcon_;
            }

            public Builder setSuppressStartEarcon(boolean z) {
                this.suppressStartEarcon_ = z;
                this.bitField0_ |= 16;
                onChanged();
                return this;
            }

            public Builder clearSuppressStartEarcon() {
                this.bitField0_ &= -17;
                this.suppressStartEarcon_ = false;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo3460mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo3460mergeUnknownFields(unknownFieldSet);
            }
        }

        public static StartSpeech getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<StartSpeech> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<StartSpeech> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public StartSpeech getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class ProvideSpeech extends GeneratedMessageV3 implements ProvideSpeechOrBuilder {
        public static final int DIALOG_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private Dialog dialog_;
        private byte memoizedIsInitialized;
        private static final ProvideSpeech DEFAULT_INSTANCE = new ProvideSpeech();
        private static final Parser<ProvideSpeech> PARSER = new AbstractParser<ProvideSpeech>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeech.1
            @Override // com.google.protobuf.Parser
            public ProvideSpeech parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = ProvideSpeech.newBuilder();
                try {
                    builderNewBuilder.mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.buildPartial();
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (IOException e3) {
                    throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builderNewBuilder.buildPartial());
                }
            }
        };

        private ProvideSpeech(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private ProvideSpeech() {
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new ProvideSpeech();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_fieldAccessorTable.ensureFieldAccessorsInitialized(ProvideSpeech.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
        public boolean hasDialog() {
            return this.dialog_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
        public Dialog getDialog() {
            Dialog dialog = this.dialog_;
            return dialog == null ? Dialog.getDefaultInstance() : dialog;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
        public DialogOrBuilder getDialogOrBuilder() {
            Dialog dialog = this.dialog_;
            return dialog == null ? Dialog.getDefaultInstance() : dialog;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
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

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.dialog_ != null) {
                codedOutputStream.writeMessage(1, getDialog());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = (this.dialog_ != null ? CodedOutputStream.computeMessageSize(1, getDialog()) : 0) + getUnknownFields().getSerializedSize();
            this.memoizedSize = iComputeMessageSize;
            return iComputeMessageSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ProvideSpeech)) {
                return super.equals(obj);
            }
            ProvideSpeech provideSpeech = (ProvideSpeech) obj;
            if (hasDialog() != provideSpeech.hasDialog()) {
                return false;
            }
            return (!hasDialog() || getDialog().equals(provideSpeech.getDialog())) && getUnknownFields().equals(provideSpeech.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasDialog()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getDialog().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static ProvideSpeech parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static ProvideSpeech parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static ProvideSpeech parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static ProvideSpeech parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static ProvideSpeech parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static ProvideSpeech parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static ProvideSpeech parseFrom(InputStream inputStream) throws IOException {
            return (ProvideSpeech) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static ProvideSpeech parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ProvideSpeech) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ProvideSpeech parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (ProvideSpeech) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static ProvideSpeech parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ProvideSpeech) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static ProvideSpeech parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (ProvideSpeech) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static ProvideSpeech parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (ProvideSpeech) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(ProvideSpeech provideSpeech) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(provideSpeech);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ProvideSpeechOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> dialogBuilder_;
            private Dialog dialog_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_fieldAccessorTable.ensureFieldAccessorsInitialized(ProvideSpeech.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.dialog_ = null;
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.dialogBuilder_ = null;
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public ProvideSpeech getDefaultInstanceForType() {
                return ProvideSpeech.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public ProvideSpeech build() {
                ProvideSpeech provideSpeechBuildPartial = buildPartial();
                if (provideSpeechBuildPartial.isInitialized()) {
                    return provideSpeechBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) provideSpeechBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public ProvideSpeech buildPartial() {
                ProvideSpeech provideSpeech = new ProvideSpeech(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(provideSpeech);
                }
                onBuilt();
                return provideSpeech;
            }

            private void buildPartial0(ProvideSpeech provideSpeech) {
                Dialog dialog;
                if ((this.bitField0_ & 1) != 0) {
                    SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        dialog = this.dialog_;
                    } else {
                        dialog = (Dialog) singleFieldBuilderV3.build();
                    }
                    provideSpeech.dialog_ = dialog;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo3459clone() {
                return (Builder) super.mo3459clone();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo3458clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo3458clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo3461setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.mo3461setRepeatedField(fieldDescriptor, i, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof ProvideSpeech) {
                    return mergeFrom((ProvideSpeech) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(ProvideSpeech provideSpeech) {
                if (provideSpeech == ProvideSpeech.getDefaultInstance()) {
                    return this;
                }
                if (provideSpeech.hasDialog()) {
                    mergeDialog(provideSpeech.getDialog());
                }
                mo3460mergeUnknownFields(provideSpeech.getUnknownFields());
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    codedInputStream.readMessage(getDialogFieldBuilder().getBuilder(), extensionRegistryLite);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
            public boolean hasDialog() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
            public Dialog getDialog() {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    Dialog dialog = this.dialog_;
                    return dialog == null ? Dialog.getDefaultInstance() : dialog;
                }
                return (Dialog) singleFieldBuilderV3.getMessage();
            }

            public Builder setDialog(Dialog dialog) {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    dialog.getClass();
                    this.dialog_ = dialog;
                } else {
                    singleFieldBuilderV3.setMessage(dialog);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setDialog(Dialog.Builder builder) {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.dialog_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeDialog(Dialog dialog) {
                Dialog dialog2;
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (dialog2 = this.dialog_) != null && dialog2 != Dialog.getDefaultInstance()) {
                        getDialogBuilder().mergeFrom(dialog);
                    } else {
                        this.dialog_ = dialog;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(dialog);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearDialog() {
                this.bitField0_ &= -2;
                this.dialog_ = null;
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.dialogBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public Dialog.Builder getDialogBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return (Dialog.Builder) getDialogFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.ProvideSpeechOrBuilder
            public DialogOrBuilder getDialogOrBuilder() {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (DialogOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                Dialog dialog = this.dialog_;
                return dialog == null ? Dialog.getDefaultInstance() : dialog;
            }

            private SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> getDialogFieldBuilder() {
                if (this.dialogBuilder_ == null) {
                    this.dialogBuilder_ = new SingleFieldBuilderV3<>(getDialog(), getParentForChildren(), isClean());
                    this.dialog_ = null;
                }
                return this.dialogBuilder_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo3460mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo3460mergeUnknownFields(unknownFieldSet);
            }
        }

        public static ProvideSpeech getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<ProvideSpeech> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<ProvideSpeech> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public ProvideSpeech getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class StopSpeech extends GeneratedMessageV3 implements StopSpeechOrBuilder {
        public static final int DIALOG_FIELD_NUMBER = 2;
        public static final int ERROR_CODE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private Dialog dialog_;
        private int errorCode_;
        private byte memoizedIsInitialized;
        private static final StopSpeech DEFAULT_INSTANCE = new StopSpeech();
        private static final Parser<StopSpeech> PARSER = new AbstractParser<StopSpeech>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeech.1
            @Override // com.google.protobuf.Parser
            public StopSpeech parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = StopSpeech.newBuilder();
                try {
                    builderNewBuilder.mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.buildPartial();
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (IOException e3) {
                    throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builderNewBuilder.buildPartial());
                }
            }
        };

        private StopSpeech(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.errorCode_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private StopSpeech() {
            this.memoizedIsInitialized = (byte) -1;
            this.errorCode_ = 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new StopSpeech();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_fieldAccessorTable.ensureFieldAccessorsInitialized(StopSpeech.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
        public int getErrorCodeValue() {
            return this.errorCode_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
        public Common.ErrorCode getErrorCode() {
            Common.ErrorCode errorCodeForNumber = Common.ErrorCode.forNumber(this.errorCode_);
            return errorCodeForNumber == null ? Common.ErrorCode.UNRECOGNIZED : errorCodeForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
        public boolean hasDialog() {
            return this.dialog_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
        public Dialog getDialog() {
            Dialog dialog = this.dialog_;
            return dialog == null ? Dialog.getDefaultInstance() : dialog;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
        public DialogOrBuilder getDialogOrBuilder() {
            Dialog dialog = this.dialog_;
            return dialog == null ? Dialog.getDefaultInstance() : dialog;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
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

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber()) {
                codedOutputStream.writeEnum(1, this.errorCode_);
            }
            if (this.dialog_ != null) {
                codedOutputStream.writeMessage(2, getDialog());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeEnumSize = this.errorCode_ != Common.ErrorCode.SUCCESS.getNumber() ? CodedOutputStream.computeEnumSize(1, this.errorCode_) : 0;
            if (this.dialog_ != null) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(2, getDialog());
            }
            int serializedSize = iComputeEnumSize + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof StopSpeech)) {
                return super.equals(obj);
            }
            StopSpeech stopSpeech = (StopSpeech) obj;
            if (this.errorCode_ == stopSpeech.errorCode_ && hasDialog() == stopSpeech.hasDialog()) {
                return (!hasDialog() || getDialog().equals(stopSpeech.getDialog())) && getUnknownFields().equals(stopSpeech.getUnknownFields());
            }
            return false;
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.errorCode_;
            if (hasDialog()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getDialog().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static StopSpeech parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static StopSpeech parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static StopSpeech parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static StopSpeech parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static StopSpeech parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static StopSpeech parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static StopSpeech parseFrom(InputStream inputStream) throws IOException {
            return (StopSpeech) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static StopSpeech parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StopSpeech) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static StopSpeech parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (StopSpeech) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static StopSpeech parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StopSpeech) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static StopSpeech parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (StopSpeech) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static StopSpeech parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (StopSpeech) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(StopSpeech stopSpeech) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(stopSpeech);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements StopSpeechOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> dialogBuilder_;
            private Dialog dialog_;
            private int errorCode_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_fieldAccessorTable.ensureFieldAccessorsInitialized(StopSpeech.class, Builder.class);
            }

            private Builder() {
                this.errorCode_ = 0;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.errorCode_ = 0;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.errorCode_ = 0;
                this.dialog_ = null;
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.dialogBuilder_ = null;
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public StopSpeech getDefaultInstanceForType() {
                return StopSpeech.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public StopSpeech build() {
                StopSpeech stopSpeechBuildPartial = buildPartial();
                if (stopSpeechBuildPartial.isInitialized()) {
                    return stopSpeechBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) stopSpeechBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public StopSpeech buildPartial() {
                StopSpeech stopSpeech = new StopSpeech(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(stopSpeech);
                }
                onBuilt();
                return stopSpeech;
            }

            private void buildPartial0(StopSpeech stopSpeech) {
                Dialog dialog;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    stopSpeech.errorCode_ = this.errorCode_;
                }
                if ((i & 2) != 0) {
                    SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        dialog = this.dialog_;
                    } else {
                        dialog = (Dialog) singleFieldBuilderV3.build();
                    }
                    stopSpeech.dialog_ = dialog;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo3459clone() {
                return (Builder) super.mo3459clone();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo3458clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo3458clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo3461setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.mo3461setRepeatedField(fieldDescriptor, i, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof StopSpeech) {
                    return mergeFrom((StopSpeech) message);
                }
                super.mergeFrom(message);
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
                mo3460mergeUnknownFields(stopSpeech.getUnknownFields());
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.errorCode_ = codedInputStream.readEnum();
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    codedInputStream.readMessage(getDialogFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 2;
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
            public int getErrorCodeValue() {
                return this.errorCode_;
            }

            public Builder setErrorCodeValue(int i) {
                this.errorCode_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
            public Common.ErrorCode getErrorCode() {
                Common.ErrorCode errorCodeForNumber = Common.ErrorCode.forNumber(this.errorCode_);
                return errorCodeForNumber == null ? Common.ErrorCode.UNRECOGNIZED : errorCodeForNumber;
            }

            public Builder setErrorCode(Common.ErrorCode errorCode) {
                errorCode.getClass();
                this.bitField0_ |= 1;
                this.errorCode_ = errorCode.getNumber();
                onChanged();
                return this;
            }

            public Builder clearErrorCode() {
                this.bitField0_ &= -2;
                this.errorCode_ = 0;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
            public boolean hasDialog() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
            public Dialog getDialog() {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    Dialog dialog = this.dialog_;
                    return dialog == null ? Dialog.getDefaultInstance() : dialog;
                }
                return (Dialog) singleFieldBuilderV3.getMessage();
            }

            public Builder setDialog(Dialog dialog) {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    dialog.getClass();
                    this.dialog_ = dialog;
                } else {
                    singleFieldBuilderV3.setMessage(dialog);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setDialog(Dialog.Builder builder) {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.dialog_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder mergeDialog(Dialog dialog) {
                Dialog dialog2;
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 2) != 0 && (dialog2 = this.dialog_) != null && dialog2 != Dialog.getDefaultInstance()) {
                        getDialogBuilder().mergeFrom(dialog);
                    } else {
                        this.dialog_ = dialog;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(dialog);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearDialog() {
                this.bitField0_ &= -3;
                this.dialog_ = null;
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.dialogBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public Dialog.Builder getDialogBuilder() {
                this.bitField0_ |= 2;
                onChanged();
                return (Dialog.Builder) getDialogFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.StopSpeechOrBuilder
            public DialogOrBuilder getDialogOrBuilder() {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (DialogOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                Dialog dialog = this.dialog_;
                return dialog == null ? Dialog.getDefaultInstance() : dialog;
            }

            private SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> getDialogFieldBuilder() {
                if (this.dialogBuilder_ == null) {
                    this.dialogBuilder_ = new SingleFieldBuilderV3<>(getDialog(), getParentForChildren(), isClean());
                    this.dialog_ = null;
                }
                return this.dialogBuilder_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo3460mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo3460mergeUnknownFields(unknownFieldSet);
            }
        }

        public static StopSpeech getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<StopSpeech> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<StopSpeech> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public StopSpeech getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class EndpointSpeech extends GeneratedMessageV3 implements EndpointSpeechOrBuilder {
        public static final int DIALOG_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private Dialog dialog_;
        private byte memoizedIsInitialized;
        private static final EndpointSpeech DEFAULT_INSTANCE = new EndpointSpeech();
        private static final Parser<EndpointSpeech> PARSER = new AbstractParser<EndpointSpeech>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeech.1
            @Override // com.google.protobuf.Parser
            public EndpointSpeech parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = EndpointSpeech.newBuilder();
                try {
                    builderNewBuilder.mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.buildPartial();
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (IOException e3) {
                    throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builderNewBuilder.buildPartial());
                }
            }
        };

        private EndpointSpeech(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private EndpointSpeech() {
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new EndpointSpeech();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_fieldAccessorTable.ensureFieldAccessorsInitialized(EndpointSpeech.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
        public boolean hasDialog() {
            return this.dialog_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
        public Dialog getDialog() {
            Dialog dialog = this.dialog_;
            return dialog == null ? Dialog.getDefaultInstance() : dialog;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
        public DialogOrBuilder getDialogOrBuilder() {
            Dialog dialog = this.dialog_;
            return dialog == null ? Dialog.getDefaultInstance() : dialog;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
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

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.dialog_ != null) {
                codedOutputStream.writeMessage(1, getDialog());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = (this.dialog_ != null ? CodedOutputStream.computeMessageSize(1, getDialog()) : 0) + getUnknownFields().getSerializedSize();
            this.memoizedSize = iComputeMessageSize;
            return iComputeMessageSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof EndpointSpeech)) {
                return super.equals(obj);
            }
            EndpointSpeech endpointSpeech = (EndpointSpeech) obj;
            if (hasDialog() != endpointSpeech.hasDialog()) {
                return false;
            }
            return (!hasDialog() || getDialog().equals(endpointSpeech.getDialog())) && getUnknownFields().equals(endpointSpeech.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasDialog()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getDialog().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static EndpointSpeech parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static EndpointSpeech parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static EndpointSpeech parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static EndpointSpeech parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static EndpointSpeech parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static EndpointSpeech parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static EndpointSpeech parseFrom(InputStream inputStream) throws IOException {
            return (EndpointSpeech) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static EndpointSpeech parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (EndpointSpeech) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static EndpointSpeech parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (EndpointSpeech) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static EndpointSpeech parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (EndpointSpeech) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static EndpointSpeech parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (EndpointSpeech) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static EndpointSpeech parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (EndpointSpeech) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(EndpointSpeech endpointSpeech) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(endpointSpeech);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements EndpointSpeechOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> dialogBuilder_;
            private Dialog dialog_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_fieldAccessorTable.ensureFieldAccessorsInitialized(EndpointSpeech.class, Builder.class);
            }

            private Builder() {
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.dialog_ = null;
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.dialogBuilder_ = null;
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public EndpointSpeech getDefaultInstanceForType() {
                return EndpointSpeech.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public EndpointSpeech build() {
                EndpointSpeech endpointSpeechBuildPartial = buildPartial();
                if (endpointSpeechBuildPartial.isInitialized()) {
                    return endpointSpeechBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) endpointSpeechBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public EndpointSpeech buildPartial() {
                EndpointSpeech endpointSpeech = new EndpointSpeech(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(endpointSpeech);
                }
                onBuilt();
                return endpointSpeech;
            }

            private void buildPartial0(EndpointSpeech endpointSpeech) {
                Dialog dialog;
                if ((this.bitField0_ & 1) != 0) {
                    SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        dialog = this.dialog_;
                    } else {
                        dialog = (Dialog) singleFieldBuilderV3.build();
                    }
                    endpointSpeech.dialog_ = dialog;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo3459clone() {
                return (Builder) super.mo3459clone();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo3458clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo3458clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo3461setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.mo3461setRepeatedField(fieldDescriptor, i, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof EndpointSpeech) {
                    return mergeFrom((EndpointSpeech) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(EndpointSpeech endpointSpeech) {
                if (endpointSpeech == EndpointSpeech.getDefaultInstance()) {
                    return this;
                }
                if (endpointSpeech.hasDialog()) {
                    mergeDialog(endpointSpeech.getDialog());
                }
                mo3460mergeUnknownFields(endpointSpeech.getUnknownFields());
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 10) {
                                    codedInputStream.readMessage(getDialogFieldBuilder().getBuilder(), extensionRegistryLite);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
            public boolean hasDialog() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
            public Dialog getDialog() {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    Dialog dialog = this.dialog_;
                    return dialog == null ? Dialog.getDefaultInstance() : dialog;
                }
                return (Dialog) singleFieldBuilderV3.getMessage();
            }

            public Builder setDialog(Dialog dialog) {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    dialog.getClass();
                    this.dialog_ = dialog;
                } else {
                    singleFieldBuilderV3.setMessage(dialog);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setDialog(Dialog.Builder builder) {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.dialog_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeDialog(Dialog dialog) {
                Dialog dialog2;
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (dialog2 = this.dialog_) != null && dialog2 != Dialog.getDefaultInstance()) {
                        getDialogBuilder().mergeFrom(dialog);
                    } else {
                        this.dialog_ = dialog;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(dialog);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearDialog() {
                this.bitField0_ &= -2;
                this.dialog_ = null;
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.dialogBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public Dialog.Builder getDialogBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return (Dialog.Builder) getDialogFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.EndpointSpeechOrBuilder
            public DialogOrBuilder getDialogOrBuilder() {
                SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> singleFieldBuilderV3 = this.dialogBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (DialogOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                Dialog dialog = this.dialog_;
                return dialog == null ? Dialog.getDefaultInstance() : dialog;
            }

            private SingleFieldBuilderV3<Dialog, Dialog.Builder, DialogOrBuilder> getDialogFieldBuilder() {
                if (this.dialogBuilder_ == null) {
                    this.dialogBuilder_ = new SingleFieldBuilderV3<>(getDialog(), getParentForChildren(), isClean());
                    this.dialog_ = null;
                }
                return this.dialogBuilder_;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo3460mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo3460mergeUnknownFields(unknownFieldSet);
            }
        }

        public static EndpointSpeech getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<EndpointSpeech> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<EndpointSpeech> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public EndpointSpeech getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class NotifySpeechState extends GeneratedMessageV3 implements NotifySpeechStateOrBuilder {
        private static final NotifySpeechState DEFAULT_INSTANCE = new NotifySpeechState();
        private static final Parser<NotifySpeechState> PARSER = new AbstractParser<NotifySpeechState>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.NotifySpeechState.1
            @Override // com.google.protobuf.Parser
            public NotifySpeechState parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = NotifySpeechState.newBuilder();
                try {
                    builderNewBuilder.mergeFrom(codedInputStream, extensionRegistryLite);
                    return builderNewBuilder.buildPartial();
                } catch (InvalidProtocolBufferException e) {
                    throw e.setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (UninitializedMessageException e2) {
                    throw e2.asInvalidProtocolBufferException().setUnfinishedMessage(builderNewBuilder.buildPartial());
                } catch (IOException e3) {
                    throw new InvalidProtocolBufferException(e3).setUnfinishedMessage(builderNewBuilder.buildPartial());
                }
            }
        };
        public static final int STATE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private int state_;

        private NotifySpeechState(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.state_ = 0;
            this.memoizedIsInitialized = (byte) -1;
        }

        private NotifySpeechState() {
            this.memoizedIsInitialized = (byte) -1;
            this.state_ = 0;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new NotifySpeechState();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_fieldAccessorTable.ensureFieldAccessorsInitialized(NotifySpeechState.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.NotifySpeechStateOrBuilder
        public int getStateValue() {
            return this.state_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.NotifySpeechStateOrBuilder
        public SpeechState getState() {
            SpeechState speechStateForNumber = SpeechState.forNumber(this.state_);
            return speechStateForNumber == null ? SpeechState.UNRECOGNIZED : speechStateForNumber;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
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

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public void writeTo(CodedOutputStream codedOutputStream) throws IOException {
            if (this.state_ != SpeechState.IDLE.getNumber()) {
                codedOutputStream.writeEnum(1, this.state_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeEnumSize = (this.state_ != SpeechState.IDLE.getNumber() ? CodedOutputStream.computeEnumSize(1, this.state_) : 0) + getUnknownFields().getSerializedSize();
            this.memoizedSize = iComputeEnumSize;
            return iComputeEnumSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof NotifySpeechState)) {
                return super.equals(obj);
            }
            NotifySpeechState notifySpeechState = (NotifySpeechState) obj;
            return this.state_ == notifySpeechState.state_ && getUnknownFields().equals(notifySpeechState.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.state_) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static NotifySpeechState parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static NotifySpeechState parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static NotifySpeechState parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static NotifySpeechState parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static NotifySpeechState parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static NotifySpeechState parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static NotifySpeechState parseFrom(InputStream inputStream) throws IOException {
            return (NotifySpeechState) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static NotifySpeechState parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NotifySpeechState) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static NotifySpeechState parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (NotifySpeechState) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static NotifySpeechState parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NotifySpeechState) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static NotifySpeechState parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (NotifySpeechState) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static NotifySpeechState parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (NotifySpeechState) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(NotifySpeechState notifySpeechState) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(notifySpeechState);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder toBuilder() {
            return this == DEFAULT_INSTANCE ? new Builder() : new Builder().mergeFrom(this);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.GeneratedMessageV3
        public Builder newBuilderForType(GeneratedMessageV3.BuilderParent builderParent) {
            return new Builder(builderParent);
        }

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements NotifySpeechStateOrBuilder {
            private int bitField0_;
            private int state_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_fieldAccessorTable.ensureFieldAccessorsInitialized(NotifySpeechState.class, Builder.class);
            }

            private Builder() {
                this.state_ = 0;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.state_ = 0;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.state_ = 0;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return Speech.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public NotifySpeechState getDefaultInstanceForType() {
                return NotifySpeechState.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public NotifySpeechState build() {
                NotifySpeechState notifySpeechStateBuildPartial = buildPartial();
                if (notifySpeechStateBuildPartial.isInitialized()) {
                    return notifySpeechStateBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) notifySpeechStateBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public NotifySpeechState buildPartial() {
                NotifySpeechState notifySpeechState = new NotifySpeechState(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(notifySpeechState);
                }
                onBuilt();
                return notifySpeechState;
            }

            private void buildPartial0(NotifySpeechState notifySpeechState) {
                if ((this.bitField0_ & 1) != 0) {
                    notifySpeechState.state_ = this.state_;
                }
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder
            /* JADX INFO: renamed from: clone */
            public Builder mo3459clone() {
                return (Builder) super.mo3459clone();
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder setField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.setField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder clearField(Descriptors.FieldDescriptor fieldDescriptor) {
                return (Builder) super.clearField(fieldDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clearOneof */
            public Builder mo3458clearOneof(Descriptors.OneofDescriptor oneofDescriptor) {
                return (Builder) super.mo3458clearOneof(oneofDescriptor);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            /* JADX INFO: renamed from: setRepeatedField */
            public Builder mo3461setRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i, Object obj) {
                return (Builder) super.mo3461setRepeatedField(fieldDescriptor, i, obj);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public Builder addRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, Object obj) {
                return (Builder) super.addRepeatedField(fieldDescriptor, obj);
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.Message.Builder
            public Builder mergeFrom(Message message) {
                if (message instanceof NotifySpeechState) {
                    return mergeFrom((NotifySpeechState) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(NotifySpeechState notifySpeechState) {
                if (notifySpeechState == NotifySpeechState.getDefaultInstance()) {
                    return this;
                }
                if (notifySpeechState.state_ != 0) {
                    setStateValue(notifySpeechState.getStateValue());
                }
                mo3460mergeUnknownFields(notifySpeechState.getUnknownFields());
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.AbstractMessage.Builder, com.google.protobuf.AbstractMessageLite.Builder, com.google.protobuf.MessageLite.Builder
            public Builder mergeFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
                extensionRegistryLite.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int tag = codedInputStream.readTag();
                            if (tag != 0) {
                                if (tag == 8) {
                                    this.state_ = codedInputStream.readEnum();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.NotifySpeechStateOrBuilder
            public int getStateValue() {
                return this.state_;
            }

            public Builder setStateValue(int i) {
                this.state_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.gateway.handshake_latest_proto_generated.Speech.NotifySpeechStateOrBuilder
            public SpeechState getState() {
                SpeechState speechStateForNumber = SpeechState.forNumber(this.state_);
                return speechStateForNumber == null ? SpeechState.UNRECOGNIZED : speechStateForNumber;
            }

            public Builder setState(SpeechState speechState) {
                speechState.getClass();
                this.bitField0_ |= 1;
                this.state_ = speechState.getNumber();
                onChanged();
                return this;
            }

            public Builder clearState() {
                this.bitField0_ &= -2;
                this.state_ = 0;
                onChanged();
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder
            public final Builder setUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.setUnknownFields(unknownFieldSet);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: mergeUnknownFields */
            public final Builder mo3460mergeUnknownFields(UnknownFieldSet unknownFieldSet) {
                return (Builder) super.mo3460mergeUnknownFields(unknownFieldSet);
            }
        }

        public static NotifySpeechState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<NotifySpeechState> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<NotifySpeechState> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public NotifySpeechState getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Type", "WakeWord"});
        Descriptors.Descriptor descriptor3 = descriptor2.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechInitiator_WakeWord_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"StartIndexInSamples", "EndIndexInSamples", "NearMiss", "Metadata"});
        Descriptors.Descriptor descriptor4 = getDescriptor().getMessageTypes().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_descriptor = descriptor4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechSettings_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"AudioProfile", "AudioFormat", "AudioSource"});
        Descriptors.Descriptor descriptor5 = getDescriptor().getMessageTypes().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_descriptor = descriptor5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_Dialog_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"Id"});
        Descriptors.Descriptor descriptor6 = getDescriptor().getMessageTypes().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_descriptor = descriptor6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_SpeechProvider_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"SpeechSettings", "Dialog"});
        Descriptors.Descriptor descriptor7 = getDescriptor().getMessageTypes().get(4);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_descriptor = descriptor7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StartSpeech_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"Settings", "Initiator", "Dialog", "SuppressEndpointEarcon", "SuppressStartEarcon"});
        Descriptors.Descriptor descriptor8 = getDescriptor().getMessageTypes().get(5);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_descriptor = descriptor8;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_ProvideSpeech_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"Dialog"});
        Descriptors.Descriptor descriptor9 = getDescriptor().getMessageTypes().get(6);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_descriptor = descriptor9;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_StopSpeech_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor9, new String[]{"ErrorCode", "Dialog"});
        Descriptors.Descriptor descriptor10 = getDescriptor().getMessageTypes().get(7);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_descriptor = descriptor10;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_EndpointSpeech_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor10, new String[]{"Dialog"});
        Descriptors.Descriptor descriptor11 = getDescriptor().getMessageTypes().get(8);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_descriptor = descriptor11;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_gateway_handshake_latest_proto_generated_NotifySpeechState_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor11, new String[]{"State"});
        Common.getDescriptor();
    }
}
