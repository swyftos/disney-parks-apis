package com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.Resources;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.ScopeOuterClass;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.SemanticsOuterClass;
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
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UninitializedMessageException;
import com.google.protobuf.UnknownFieldSet;
import com.google.protobuf.WireFormat;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.bouncycastle.asn1.eac.EACTags;
import org.bouncycastle.bcpg.ArmoredOutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class AlexaDiscovery {
    private static Descriptors.FileDescriptor descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u0014AlexaDiscovery.proto\u0012Ccom.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces\u001a\u000bScope.proto\u001a\u000fResources.proto\u001a\u000fSemantics.proto\"Þ\b\n\bEndpoint\u0012\n\n\u0002id\u0018\u0001 \u0001(\t\u0012\u0018\n\u0010manufacturerName\u0018\u0002 \u0001(\t\u0012\u0013\n\u000bdescription\u0018\u0003 \u0001(\t\u0012\u0014\n\ffriendlyName\u0018\u0004 \u0001(\t\u0012w\n\u0014additionalAttributes\u0018\u0005 \u0001(\u000b2Y.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AdditionalAttributes\u0012x\n\u0011displayCategories\u0018\u0006 \u0003(\u000e2].com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Endpoint.DisplayCategory\u0012e\n\fcapabilities\u0018\u0007 \u0003(\u000b2O.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Capability\u0012i\n\u0006cookie\u0018\b \u0003(\u000b2Y.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Endpoint.CookieEntry\u0012d\n\u000bconnections\u0018\t \u0003(\u000b2O.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Connection\u0012g\n\fregistration\u0018\n \u0001(\u000b2Q.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Registration\u001a-\n\u000bCookieEntry\u0012\u000b\n\u0003key\u0018\u0001 \u0001(\t\u0012\r\n\u0005value\u0018\u0002 \u0001(\t:\u00028\u0001\"½\u0002\n\u000fDisplayCategory\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\u0014\n\u0010ACTIVITY_TRIGGER\u0010\u0001\u0012\n\n\u0006CAMERA\u0010\u0002\u0012\u0012\n\u000eCONTACT_SENSOR\u0010\u0003\u0012\b\n\u0004DOOR\u0010\u0004\u0012\f\n\bDOORBELL\u0010\u0005\u0012\t\n\u0005LIGHT\u0010\u0006\u0012\r\n\tMICROWAVE\u0010\u0007\u0012\u0011\n\rMOTION_SENSOR\u0010\b\u0012\t\n\u0005OTHER\u0010\t\u0012\u0011\n\rSCENE_TRIGGER\u0010\n\u0012\u0012\n\u000eSECURITY_PANEL\u0010\u000b\u0012\r\n\tSMARTLOCK\u0010\f\u0012\r\n\tSMARTPLUG\u0010\r\u0012\u000b\n\u0007SPEAKER\u0010\u000e\u0012\n\n\u0006SWITCH\u0010\u000f\u0012\u0016\n\u0012TEMPERATURE_SENSOR\u0010\u0010\u0012\u000e\n\nTHERMOSTAT\u0010\u0011\u0012\u0006\n\u0002TV\u0010\u0012\"R\n\fRegistration\u0012\u001a\n\u0012deviceSerialNumber\u0018\u0001 \u0001(\t\u0012\u0011\n\tproductId\u0018\u0002 \u0001(\t\u0012\u0013\n\u000bdeviceToken\u0018\u0003 \u0001(\t\"\u009d\u0001\n\u0014AdditionalAttributes\u0012\u0014\n\fmanufacturer\u0018\u0001 \u0001(\t\u0012\r\n\u0005model\u0018\u0002 \u0001(\t\u0012\u0014\n\fserialNumber\u0018\u0003 \u0001(\t\u0012\u0017\n\u000ffirmwareVersion\u0018\u0004 \u0001(\t\u0012\u0017\n\u000fsoftwareVersion\u0018\u0005 \u0001(\t\u0012\u0018\n\u0010customIdentifier\u0018\u0006 \u0001(\t\"\u009f\u0004\n\nCapability\u0012b\n\u0004type\u0018\u0001 \u0001(\u000e2T.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Capability.Type\u0012\u0011\n\tinterface\u0018\u0002 \u0001(\t\u0012\u000f\n\u0007version\u0018\u0003 \u0001(\t\u0012c\n\nproperties\u0018\u0004 \u0001(\u000b2O.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Properties\u0012\u0010\n\binstance\u0018\u0005 \u0001(\t\u0012u\n\u0013capabilityResources\u0018\u0006 \u0001(\u000b2X.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.CapabilityResources\u0012\u0018\n\u0010additionalFields\u0018\u0007 \u0001(\f\u0012L\n\tsemantics\u0018\b \u0001(\u000b29.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Semantics\"3\n\u0004Type\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\u0013\n\u000fALEXA_INTERFACE\u0010\u0001\"Â\u0001\n\nProperties\u0012i\n\tsupported\u0018\u0001 \u0003(\u000b2V.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.SupportedProperty\u0012\u001b\n\u0013proactivelyReported\u0018\u0002 \u0001(\b\u0012\u0013\n\u000bretrievable\u0018\u0003 \u0001(\b\u0012\u0017\n\u000fnonControllable\u0018\u0004 \u0001(\b\"!\n\u0011SupportedProperty\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\"c\n\u0013CapabilityResources\u0012L\n\rfriendlyNames\u0018\u0001 \u0003(\u000b25.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Label\"\u009b\u0002\n\nConnection\u0012b\n\u0004type\u0018\u0001 \u0001(\u000e2T.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Connection.Type\u0012\u0012\n\nmacAddress\u0018\u0002 \u0001(\t\u0012\u000e\n\u0006homeId\u0018\u0003 \u0001(\t\u0012\u000e\n\u0006nodeId\u0018\u0004 \u0001(\t\u0012\r\n\u0005value\u0018\u0005 \u0001(\t\"f\n\u0004Type\u0012\u0016\n\u0012INVALID_ENUM_VALUE\u0010\u0000\u0012\n\n\u0006TCP_IP\u0010\u0001\u0012\n\n\u0006ZIGBEE\u0010\u0002\u0012\t\n\u0005ZWAVE\u0010\u0003\u0012\u000b\n\u0007UNKNOWN\u0010\u0004\u0012\r\n\tBLUETOOTH\u0010\u0005\u0012\u0007\n\u0003USB\u0010\u0006\"P\n\bDiscover\u0012D\n\u0005scope\u0018\u0001 \u0001(\u000b25.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Scope\"t\n\u0010DiscoverResponse\u0012`\n\tendpoints\u0018\u0001 \u0003(\u000b2M.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Endpoint\"»\u0001\n\u0011AddOrUpdateReport\u0012`\n\tendpoints\u0018\u0001 \u0003(\u000b2M.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Endpoint\u0012D\n\u0005scope\u0018\u0002 \u0001(\u000b25.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Scope\"¶\u0001\n\fDeleteReport\u0012`\n\tendpoints\u0018\u0001 \u0003(\u000b2M.com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Endpoint\u0012D\n\u0005scope\u0018\u0002 \u0001(\u000b25.com.disney.wdpro.hawkeye.headless.agt.proto.v3.Scopeb\u0006proto3"}, new Descriptors.FileDescriptor[]{ScopeOuterClass.getDescriptor(), Resources.getDescriptor(), SemanticsOuterClass.getDescriptor()});
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_CookieEntry_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_CookieEntry_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_fieldAccessorTable;
    private static final Descriptors.Descriptor internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_descriptor;
    private static final GeneratedMessageV3.FieldAccessorTable internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_fieldAccessorTable;

    public interface AddOrUpdateReportOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        Endpoint getEndpoints(int i);

        int getEndpointsCount();

        List<Endpoint> getEndpointsList();

        EndpointOrBuilder getEndpointsOrBuilder(int i);

        List<? extends EndpointOrBuilder> getEndpointsOrBuilderList();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        ScopeOuterClass.Scope getScope();

        ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasScope();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface AdditionalAttributesOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        String getCustomIdentifier();

        ByteString getCustomIdentifierBytes();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        String getFirmwareVersion();

        ByteString getFirmwareVersionBytes();

        /* synthetic */ String getInitializationErrorString();

        String getManufacturer();

        ByteString getManufacturerBytes();

        String getModel();

        ByteString getModelBytes();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        String getSerialNumber();

        ByteString getSerialNumberBytes();

        String getSoftwareVersion();

        ByteString getSoftwareVersionBytes();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface CapabilityOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        ByteString getAdditionalFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        CapabilityResources getCapabilityResources();

        CapabilityResourcesOrBuilder getCapabilityResourcesOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        String getInstance();

        ByteString getInstanceBytes();

        String getInterface();

        ByteString getInterfaceBytes();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        Properties getProperties();

        PropertiesOrBuilder getPropertiesOrBuilder();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        SemanticsOuterClass.Semantics getSemantics();

        SemanticsOuterClass.SemanticsOrBuilder getSemanticsOrBuilder();

        Capability.Type getType();

        int getTypeValue();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        String getVersion();

        ByteString getVersionBytes();

        boolean hasCapabilityResources();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasProperties();

        boolean hasSemantics();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface CapabilityResourcesOrBuilder extends MessageOrBuilder {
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

        Resources.Label getFriendlyNames(int i);

        int getFriendlyNamesCount();

        List<Resources.Label> getFriendlyNamesList();

        Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i);

        List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList();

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

    public interface ConnectionOrBuilder extends MessageOrBuilder {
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

        String getHomeId();

        ByteString getHomeIdBytes();

        /* synthetic */ String getInitializationErrorString();

        String getMacAddress();

        ByteString getMacAddressBytes();

        String getNodeId();

        ByteString getNodeIdBytes();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        Connection.Type getType();

        int getTypeValue();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        String getValue();

        ByteString getValueBytes();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface DeleteReportOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        Endpoint getEndpoints(int i);

        int getEndpointsCount();

        List<Endpoint> getEndpointsList();

        EndpointOrBuilder getEndpointsOrBuilder(int i);

        List<? extends EndpointOrBuilder> getEndpointsOrBuilderList();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        ScopeOuterClass.Scope getScope();

        ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasScope();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface DiscoverOrBuilder extends MessageOrBuilder {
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

        ScopeOuterClass.Scope getScope();

        ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasScope();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface DiscoverResponseOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        Endpoint getEndpoints(int i);

        int getEndpointsCount();

        List<Endpoint> getEndpointsList();

        EndpointOrBuilder getEndpointsOrBuilder(int i);

        List<? extends EndpointOrBuilder> getEndpointsOrBuilderList();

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

    public interface EndpointOrBuilder extends MessageOrBuilder {
        boolean containsCookie(String str);

        /* synthetic */ List findInitializationErrors();

        AdditionalAttributes getAdditionalAttributes();

        AdditionalAttributesOrBuilder getAdditionalAttributesOrBuilder();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        Capability getCapabilities(int i);

        int getCapabilitiesCount();

        List<Capability> getCapabilitiesList();

        CapabilityOrBuilder getCapabilitiesOrBuilder(int i);

        List<? extends CapabilityOrBuilder> getCapabilitiesOrBuilderList();

        Connection getConnections(int i);

        int getConnectionsCount();

        List<Connection> getConnectionsList();

        ConnectionOrBuilder getConnectionsOrBuilder(int i);

        List<? extends ConnectionOrBuilder> getConnectionsOrBuilderList();

        @Deprecated
        Map<String, String> getCookie();

        int getCookieCount();

        Map<String, String> getCookieMap();

        String getCookieOrDefault(String str, String str2);

        String getCookieOrThrow(String str);

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        String getDescription();

        ByteString getDescriptionBytes();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        Endpoint.DisplayCategory getDisplayCategories(int i);

        int getDisplayCategoriesCount();

        List<Endpoint.DisplayCategory> getDisplayCategoriesList();

        int getDisplayCategoriesValue(int i);

        List<Integer> getDisplayCategoriesValueList();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        String getFriendlyName();

        ByteString getFriendlyNameBytes();

        String getId();

        ByteString getIdBytes();

        /* synthetic */ String getInitializationErrorString();

        String getManufacturerName();

        ByteString getManufacturerNameBytes();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        Registration getRegistration();

        RegistrationOrBuilder getRegistrationOrBuilder();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        boolean hasAdditionalAttributes();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        boolean hasRegistration();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface PropertiesOrBuilder extends MessageOrBuilder {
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

        boolean getNonControllable();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        boolean getProactivelyReported();

        /* synthetic */ Object getRepeatedField(Descriptors.FieldDescriptor fieldDescriptor, int i);

        /* synthetic */ int getRepeatedFieldCount(Descriptors.FieldDescriptor fieldDescriptor);

        boolean getRetrievable();

        SupportedProperty getSupported(int i);

        int getSupportedCount();

        List<SupportedProperty> getSupportedList();

        SupportedPropertyOrBuilder getSupportedOrBuilder(int i);

        List<? extends SupportedPropertyOrBuilder> getSupportedOrBuilderList();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ UnknownFieldSet getUnknownFields();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ boolean hasField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ boolean hasOneof(Descriptors.OneofDescriptor oneofDescriptor);

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ boolean isInitialized();
    }

    public interface RegistrationOrBuilder extends MessageOrBuilder {
        /* synthetic */ List findInitializationErrors();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Map getAllFields();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Message getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ MessageLite getDefaultInstanceForType();

        @Override // com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        /* synthetic */ Descriptors.Descriptor getDescriptorForType();

        String getDeviceSerialNumber();

        ByteString getDeviceSerialNumberBytes();

        String getDeviceToken();

        ByteString getDeviceTokenBytes();

        @Override // com.google.protobuf.MessageOrBuilder
        /* synthetic */ Object getField(Descriptors.FieldDescriptor fieldDescriptor);

        /* synthetic */ String getInitializationErrorString();

        /* synthetic */ Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor oneofDescriptor);

        String getProductId();

        ByteString getProductIdBytes();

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

    public interface SupportedPropertyOrBuilder extends MessageOrBuilder {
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

        String getName();

        ByteString getNameBytes();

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

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    private AlexaDiscovery() {
    }

    public static void registerAllExtensions(ExtensionRegistry extensionRegistry) {
        registerAllExtensions((ExtensionRegistryLite) extensionRegistry);
    }

    public static final class Endpoint extends GeneratedMessageV3 implements EndpointOrBuilder {
        public static final int ADDITIONALATTRIBUTES_FIELD_NUMBER = 5;
        public static final int CAPABILITIES_FIELD_NUMBER = 7;
        public static final int CONNECTIONS_FIELD_NUMBER = 9;
        public static final int COOKIE_FIELD_NUMBER = 8;
        public static final int DESCRIPTION_FIELD_NUMBER = 3;
        public static final int DISPLAYCATEGORIES_FIELD_NUMBER = 6;
        public static final int FRIENDLYNAME_FIELD_NUMBER = 4;
        public static final int ID_FIELD_NUMBER = 1;
        public static final int MANUFACTURERNAME_FIELD_NUMBER = 2;
        public static final int REGISTRATION_FIELD_NUMBER = 10;
        private static final long serialVersionUID = 0;
        private AdditionalAttributes additionalAttributes_;
        private List<Capability> capabilities_;
        private List<Connection> connections_;
        private MapField<String, String> cookie_;
        private volatile Object description_;
        private int displayCategoriesMemoizedSerializedSize;
        private List<Integer> displayCategories_;
        private volatile Object friendlyName_;
        private volatile Object id_;
        private volatile Object manufacturerName_;
        private byte memoizedIsInitialized;
        private Registration registration_;
        private static final Internal.ListAdapter.Converter<Integer, DisplayCategory> displayCategories_converter_ = new Internal.ListAdapter.Converter<Integer, DisplayCategory>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.Endpoint.1
            @Override // com.google.protobuf.Internal.ListAdapter.Converter
            public DisplayCategory convert(Integer num) {
                DisplayCategory displayCategoryForNumber = DisplayCategory.forNumber(num.intValue());
                return displayCategoryForNumber == null ? DisplayCategory.UNRECOGNIZED : displayCategoryForNumber;
            }
        };
        private static final Endpoint DEFAULT_INSTANCE = new Endpoint();
        private static final Parser<Endpoint> PARSER = new AbstractParser<Endpoint>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.Endpoint.2
            @Override // com.google.protobuf.Parser
            public Endpoint parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Endpoint.newBuilder();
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

        private Endpoint(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.id_ = "";
            this.manufacturerName_ = "";
            this.description_ = "";
            this.friendlyName_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        private Endpoint() {
            this.id_ = "";
            this.manufacturerName_ = "";
            this.description_ = "";
            this.friendlyName_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.id_ = "";
            this.manufacturerName_ = "";
            this.description_ = "";
            this.friendlyName_ = "";
            List list = Collections.EMPTY_LIST;
            this.displayCategories_ = list;
            this.capabilities_ = list;
            this.connections_ = list;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Endpoint();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected MapField internalGetMapField(int i) {
            if (i == 8) {
                return internalGetCookie();
            }
            throw new RuntimeException("Invalid map field number: " + i);
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_fieldAccessorTable.ensureFieldAccessorsInitialized(Endpoint.class, Builder.class);
        }

        public enum DisplayCategory implements Internal.EnumLite {
            INVALID_ENUM_VALUE(0),
            ACTIVITY_TRIGGER(1),
            CAMERA(2),
            CONTACT_SENSOR(3),
            DOOR(4),
            DOORBELL(5),
            LIGHT(6),
            MICROWAVE(7),
            MOTION_SENSOR(8),
            OTHER(9),
            SCENE_TRIGGER(10),
            SECURITY_PANEL(11),
            SMARTLOCK(12),
            SMARTPLUG(13),
            SPEAKER(14),
            SWITCH(15),
            TEMPERATURE_SENSOR(16),
            THERMOSTAT(17),
            TV(18),
            UNRECOGNIZED(-1);

            public static final int ACTIVITY_TRIGGER_VALUE = 1;
            public static final int CAMERA_VALUE = 2;
            public static final int CONTACT_SENSOR_VALUE = 3;
            public static final int DOORBELL_VALUE = 5;
            public static final int DOOR_VALUE = 4;
            public static final int INVALID_ENUM_VALUE_VALUE = 0;
            public static final int LIGHT_VALUE = 6;
            public static final int MICROWAVE_VALUE = 7;
            public static final int MOTION_SENSOR_VALUE = 8;
            public static final int OTHER_VALUE = 9;
            public static final int SCENE_TRIGGER_VALUE = 10;
            public static final int SECURITY_PANEL_VALUE = 11;
            public static final int SMARTLOCK_VALUE = 12;
            public static final int SMARTPLUG_VALUE = 13;
            public static final int SPEAKER_VALUE = 14;
            public static final int SWITCH_VALUE = 15;
            public static final int TEMPERATURE_SENSOR_VALUE = 16;
            public static final int THERMOSTAT_VALUE = 17;
            public static final int TV_VALUE = 18;
            private final int value;
            private static final Internal.EnumLiteMap<DisplayCategory> internalValueMap = new Internal.EnumLiteMap<DisplayCategory>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.Endpoint.DisplayCategory.1
                @Override // com.google.protobuf.Internal.EnumLiteMap
                public DisplayCategory findValueByNumber(int i) {
                    return DisplayCategory.forNumber(i);
                }
            };
            private static final DisplayCategory[] VALUES = values();

            @Override // com.google.protobuf.Internal.EnumLite
            public final int getNumber() {
                if (this == UNRECOGNIZED) {
                    throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
                }
                return this.value;
            }

            @Deprecated
            public static DisplayCategory valueOf(int i) {
                return forNumber(i);
            }

            public static DisplayCategory forNumber(int i) {
                switch (i) {
                    case 0:
                        return INVALID_ENUM_VALUE;
                    case 1:
                        return ACTIVITY_TRIGGER;
                    case 2:
                        return CAMERA;
                    case 3:
                        return CONTACT_SENSOR;
                    case 4:
                        return DOOR;
                    case 5:
                        return DOORBELL;
                    case 6:
                        return LIGHT;
                    case 7:
                        return MICROWAVE;
                    case 8:
                        return MOTION_SENSOR;
                    case 9:
                        return OTHER;
                    case 10:
                        return SCENE_TRIGGER;
                    case 11:
                        return SECURITY_PANEL;
                    case 12:
                        return SMARTLOCK;
                    case 13:
                        return SMARTPLUG;
                    case 14:
                        return SPEAKER;
                    case 15:
                        return SWITCH;
                    case 16:
                        return TEMPERATURE_SENSOR;
                    case 17:
                        return THERMOSTAT;
                    case 18:
                        return TV;
                    default:
                        return null;
                }
            }

            public static Internal.EnumLiteMap<DisplayCategory> internalGetValueMap() {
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
                return Endpoint.getDescriptor().getEnumTypes().get(0);
            }

            public static DisplayCategory valueOf(Descriptors.EnumValueDescriptor enumValueDescriptor) {
                if (enumValueDescriptor.getType() != getDescriptor()) {
                    throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
                }
                if (enumValueDescriptor.getIndex() == -1) {
                    return UNRECOGNIZED;
                }
                return VALUES[enumValueDescriptor.getIndex()];
            }

            DisplayCategory(int i) {
                this.value = i;
            }
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public String getId() {
            Object obj = this.id_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.id_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public ByteString getIdBytes() {
            Object obj = this.id_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.id_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public String getManufacturerName() {
            Object obj = this.manufacturerName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.manufacturerName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public ByteString getManufacturerNameBytes() {
            Object obj = this.manufacturerName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.manufacturerName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public String getDescription() {
            Object obj = this.description_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.description_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public ByteString getDescriptionBytes() {
            Object obj = this.description_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.description_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public String getFriendlyName() {
            Object obj = this.friendlyName_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.friendlyName_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public ByteString getFriendlyNameBytes() {
            Object obj = this.friendlyName_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.friendlyName_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public boolean hasAdditionalAttributes() {
            return this.additionalAttributes_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public AdditionalAttributes getAdditionalAttributes() {
            AdditionalAttributes additionalAttributes = this.additionalAttributes_;
            return additionalAttributes == null ? AdditionalAttributes.getDefaultInstance() : additionalAttributes;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public AdditionalAttributesOrBuilder getAdditionalAttributesOrBuilder() {
            AdditionalAttributes additionalAttributes = this.additionalAttributes_;
            return additionalAttributes == null ? AdditionalAttributes.getDefaultInstance() : additionalAttributes;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public List<DisplayCategory> getDisplayCategoriesList() {
            return new Internal.ListAdapter(this.displayCategories_, displayCategories_converter_);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public int getDisplayCategoriesCount() {
            return this.displayCategories_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public DisplayCategory getDisplayCategories(int i) {
            return displayCategories_converter_.convert(this.displayCategories_.get(i));
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public List<Integer> getDisplayCategoriesValueList() {
            return this.displayCategories_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public int getDisplayCategoriesValue(int i) {
            return this.displayCategories_.get(i).intValue();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public List<Capability> getCapabilitiesList() {
            return this.capabilities_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public List<? extends CapabilityOrBuilder> getCapabilitiesOrBuilderList() {
            return this.capabilities_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public int getCapabilitiesCount() {
            return this.capabilities_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public Capability getCapabilities(int i) {
            return this.capabilities_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public CapabilityOrBuilder getCapabilitiesOrBuilder(int i) {
            return this.capabilities_.get(i);
        }

        private static final class CookieDefaultEntryHolder {
            static final MapEntry<String, String> defaultEntry;

            private CookieDefaultEntryHolder() {
            }

            static {
                Descriptors.Descriptor descriptor = AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_CookieEntry_descriptor;
                WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
                defaultEntry = MapEntry.newDefaultInstance(descriptor, fieldType, "", fieldType, "");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public MapField<String, String> internalGetCookie() {
            MapField<String, String> mapField = this.cookie_;
            return mapField == null ? MapField.emptyMapField(CookieDefaultEntryHolder.defaultEntry) : mapField;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public int getCookieCount() {
            return internalGetCookie().getMap().size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public boolean containsCookie(String str) {
            if (str == null) {
                throw new NullPointerException("map key");
            }
            return internalGetCookie().getMap().containsKey(str);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        @Deprecated
        public Map<String, String> getCookie() {
            return getCookieMap();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public Map<String, String> getCookieMap() {
            return internalGetCookie().getMap();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public String getCookieOrDefault(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("map key");
            }
            Map<String, String> map = internalGetCookie().getMap();
            return map.containsKey(str) ? map.get(str) : str2;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public String getCookieOrThrow(String str) {
            if (str == null) {
                throw new NullPointerException("map key");
            }
            Map<String, String> map = internalGetCookie().getMap();
            if (!map.containsKey(str)) {
                throw new IllegalArgumentException();
            }
            return map.get(str);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public List<Connection> getConnectionsList() {
            return this.connections_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public List<? extends ConnectionOrBuilder> getConnectionsOrBuilderList() {
            return this.connections_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public int getConnectionsCount() {
            return this.connections_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public Connection getConnections(int i) {
            return this.connections_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public ConnectionOrBuilder getConnectionsOrBuilder(int i) {
            return this.connections_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public boolean hasRegistration() {
            return this.registration_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public Registration getRegistration() {
            Registration registration = this.registration_;
            return registration == null ? Registration.getDefaultInstance() : registration;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
        public RegistrationOrBuilder getRegistrationOrBuilder() {
            Registration registration = this.registration_;
            return registration == null ? Registration.getDefaultInstance() : registration;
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
            getSerializedSize();
            if (!GeneratedMessageV3.isStringEmpty(this.id_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.id_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.manufacturerName_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.manufacturerName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.description_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.description_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.friendlyName_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.friendlyName_);
            }
            if (this.additionalAttributes_ != null) {
                codedOutputStream.writeMessage(5, getAdditionalAttributes());
            }
            if (getDisplayCategoriesList().size() > 0) {
                codedOutputStream.writeUInt32NoTag(50);
                codedOutputStream.writeUInt32NoTag(this.displayCategoriesMemoizedSerializedSize);
            }
            for (int i = 0; i < this.displayCategories_.size(); i++) {
                codedOutputStream.writeEnumNoTag(this.displayCategories_.get(i).intValue());
            }
            for (int i2 = 0; i2 < this.capabilities_.size(); i2++) {
                codedOutputStream.writeMessage(7, this.capabilities_.get(i2));
            }
            GeneratedMessageV3.serializeStringMapTo(codedOutputStream, internalGetCookie(), CookieDefaultEntryHolder.defaultEntry, 8);
            for (int i3 = 0; i3 < this.connections_.size(); i3++) {
                codedOutputStream.writeMessage(9, this.connections_.get(i3));
            }
            if (this.registration_ != null) {
                codedOutputStream.writeMessage(10, getRegistration());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.id_) ? GeneratedMessageV3.computeStringSize(1, this.id_) : 0;
            if (!GeneratedMessageV3.isStringEmpty(this.manufacturerName_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.manufacturerName_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.description_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.description_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.friendlyName_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.friendlyName_);
            }
            if (this.additionalAttributes_ != null) {
                iComputeStringSize += CodedOutputStream.computeMessageSize(5, getAdditionalAttributes());
            }
            int iComputeEnumSizeNoTag = 0;
            for (int i2 = 0; i2 < this.displayCategories_.size(); i2++) {
                iComputeEnumSizeNoTag += CodedOutputStream.computeEnumSizeNoTag(this.displayCategories_.get(i2).intValue());
            }
            int iComputeMessageSize = iComputeStringSize + iComputeEnumSizeNoTag;
            if (!getDisplayCategoriesList().isEmpty()) {
                iComputeMessageSize = iComputeMessageSize + 1 + CodedOutputStream.computeUInt32SizeNoTag(iComputeEnumSizeNoTag);
            }
            this.displayCategoriesMemoizedSerializedSize = iComputeEnumSizeNoTag;
            for (int i3 = 0; i3 < this.capabilities_.size(); i3++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(7, this.capabilities_.get(i3));
            }
            for (Map.Entry<String, String> entry : internalGetCookie().getMap().entrySet()) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(8, CookieDefaultEntryHolder.defaultEntry.newBuilderForType().setKey(entry.getKey()).setValue(entry.getValue()).build());
            }
            for (int i4 = 0; i4 < this.connections_.size(); i4++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(9, this.connections_.get(i4));
            }
            if (this.registration_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(10, getRegistration());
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
            if (!(obj instanceof Endpoint)) {
                return super.equals(obj);
            }
            Endpoint endpoint = (Endpoint) obj;
            if (!getId().equals(endpoint.getId()) || !getManufacturerName().equals(endpoint.getManufacturerName()) || !getDescription().equals(endpoint.getDescription()) || !getFriendlyName().equals(endpoint.getFriendlyName()) || hasAdditionalAttributes() != endpoint.hasAdditionalAttributes()) {
                return false;
            }
            if ((!hasAdditionalAttributes() || getAdditionalAttributes().equals(endpoint.getAdditionalAttributes())) && this.displayCategories_.equals(endpoint.displayCategories_) && getCapabilitiesList().equals(endpoint.getCapabilitiesList()) && internalGetCookie().equals(endpoint.internalGetCookie()) && getConnectionsList().equals(endpoint.getConnectionsList()) && hasRegistration() == endpoint.hasRegistration()) {
                return (!hasRegistration() || getRegistration().equals(endpoint.getRegistration())) && getUnknownFields().equals(endpoint.getUnknownFields());
            }
            return false;
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getId().hashCode()) * 37) + 2) * 53) + getManufacturerName().hashCode()) * 37) + 3) * 53) + getDescription().hashCode()) * 37) + 4) * 53) + getFriendlyName().hashCode();
            if (hasAdditionalAttributes()) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + getAdditionalAttributes().hashCode();
            }
            if (getDisplayCategoriesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + this.displayCategories_.hashCode();
            }
            if (getCapabilitiesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + getCapabilitiesList().hashCode();
            }
            if (!internalGetCookie().getMap().isEmpty()) {
                iHashCode = (((iHashCode * 37) + 8) * 53) + internalGetCookie().hashCode();
            }
            if (getConnectionsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 9) * 53) + getConnectionsList().hashCode();
            }
            if (hasRegistration()) {
                iHashCode = (((iHashCode * 37) + 10) * 53) + getRegistration().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static Endpoint parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Endpoint parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Endpoint parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static Endpoint parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Endpoint parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static Endpoint parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Endpoint parseFrom(InputStream inputStream) throws IOException {
            return (Endpoint) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Endpoint parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Endpoint) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Endpoint parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Endpoint) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Endpoint parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Endpoint) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Endpoint parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Endpoint) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Endpoint parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Endpoint) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Endpoint endpoint) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(endpoint);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements EndpointOrBuilder {
            private SingleFieldBuilderV3<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> additionalAttributesBuilder_;
            private AdditionalAttributes additionalAttributes_;
            private int bitField0_;
            private RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> capabilitiesBuilder_;
            private List<Capability> capabilities_;
            private RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> connectionsBuilder_;
            private List<Connection> connections_;
            private MapField<String, String> cookie_;
            private Object description_;
            private List<Integer> displayCategories_;
            private Object friendlyName_;
            private Object id_;
            private Object manufacturerName_;
            private SingleFieldBuilderV3<Registration, Registration.Builder, RegistrationOrBuilder> registrationBuilder_;
            private Registration registration_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected MapField internalGetMapField(int i) {
                if (i == 8) {
                    return internalGetCookie();
                }
                throw new RuntimeException("Invalid map field number: " + i);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected MapField internalGetMutableMapField(int i) {
                if (i == 8) {
                    return internalGetMutableCookie();
                }
                throw new RuntimeException("Invalid map field number: " + i);
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_fieldAccessorTable.ensureFieldAccessorsInitialized(Endpoint.class, Builder.class);
            }

            private Builder() {
                this.id_ = "";
                this.manufacturerName_ = "";
                this.description_ = "";
                this.friendlyName_ = "";
                List list = Collections.EMPTY_LIST;
                this.displayCategories_ = list;
                this.capabilities_ = list;
                this.connections_ = list;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.id_ = "";
                this.manufacturerName_ = "";
                this.description_ = "";
                this.friendlyName_ = "";
                List list = Collections.EMPTY_LIST;
                this.displayCategories_ = list;
                this.capabilities_ = list;
                this.connections_ = list;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.id_ = "";
                this.manufacturerName_ = "";
                this.description_ = "";
                this.friendlyName_ = "";
                this.additionalAttributes_ = null;
                SingleFieldBuilderV3<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> singleFieldBuilderV3 = this.additionalAttributesBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.additionalAttributesBuilder_ = null;
                }
                List list = Collections.EMPTY_LIST;
                this.displayCategories_ = list;
                this.bitField0_ &= -33;
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.capabilities_ = list;
                } else {
                    this.capabilities_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -65;
                internalGetMutableCookie().clear();
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV4 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV4 == null) {
                    this.connections_ = list;
                } else {
                    this.connections_ = null;
                    repeatedFieldBuilderV4.clear();
                }
                this.bitField0_ &= -257;
                this.registration_ = null;
                SingleFieldBuilderV3<Registration, Registration.Builder, RegistrationOrBuilder> singleFieldBuilderV4 = this.registrationBuilder_;
                if (singleFieldBuilderV4 != null) {
                    singleFieldBuilderV4.dispose();
                    this.registrationBuilder_ = null;
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Endpoint getDefaultInstanceForType() {
                return Endpoint.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Endpoint build() {
                Endpoint endpointBuildPartial = buildPartial();
                if (endpointBuildPartial.isInitialized()) {
                    return endpointBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) endpointBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Endpoint buildPartial() {
                Endpoint endpoint = new Endpoint(this);
                buildPartialRepeatedFields(endpoint);
                if (this.bitField0_ != 0) {
                    buildPartial0(endpoint);
                }
                onBuilt();
                return endpoint;
            }

            private void buildPartialRepeatedFields(Endpoint endpoint) {
                if ((this.bitField0_ & 32) != 0) {
                    this.displayCategories_ = Collections.unmodifiableList(this.displayCategories_);
                    this.bitField0_ &= -33;
                }
                endpoint.displayCategories_ = this.displayCategories_;
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    endpoint.capabilities_ = repeatedFieldBuilderV3.build();
                } else {
                    if ((this.bitField0_ & 64) != 0) {
                        this.capabilities_ = Collections.unmodifiableList(this.capabilities_);
                        this.bitField0_ &= -65;
                    }
                    endpoint.capabilities_ = this.capabilities_;
                }
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV4 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV4 != null) {
                    endpoint.connections_ = repeatedFieldBuilderV4.build();
                    return;
                }
                if ((this.bitField0_ & 256) != 0) {
                    this.connections_ = Collections.unmodifiableList(this.connections_);
                    this.bitField0_ &= -257;
                }
                endpoint.connections_ = this.connections_;
            }

            private void buildPartial0(Endpoint endpoint) {
                Registration registration;
                AdditionalAttributes additionalAttributes;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    endpoint.id_ = this.id_;
                }
                if ((i & 2) != 0) {
                    endpoint.manufacturerName_ = this.manufacturerName_;
                }
                if ((i & 4) != 0) {
                    endpoint.description_ = this.description_;
                }
                if ((i & 8) != 0) {
                    endpoint.friendlyName_ = this.friendlyName_;
                }
                if ((i & 16) != 0) {
                    SingleFieldBuilderV3<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> singleFieldBuilderV3 = this.additionalAttributesBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        additionalAttributes = this.additionalAttributes_;
                    } else {
                        additionalAttributes = (AdditionalAttributes) singleFieldBuilderV3.build();
                    }
                    endpoint.additionalAttributes_ = additionalAttributes;
                }
                if ((i & 128) != 0) {
                    endpoint.cookie_ = internalGetCookie();
                    endpoint.cookie_.makeImmutable();
                }
                if ((i & 512) != 0) {
                    SingleFieldBuilderV3<Registration, Registration.Builder, RegistrationOrBuilder> singleFieldBuilderV4 = this.registrationBuilder_;
                    if (singleFieldBuilderV4 == null) {
                        registration = this.registration_;
                    } else {
                        registration = (Registration) singleFieldBuilderV4.build();
                    }
                    endpoint.registration_ = registration;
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
                if (message instanceof Endpoint) {
                    return mergeFrom((Endpoint) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Endpoint endpoint) {
                if (endpoint == Endpoint.getDefaultInstance()) {
                    return this;
                }
                if (!endpoint.getId().isEmpty()) {
                    this.id_ = endpoint.id_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                if (!endpoint.getManufacturerName().isEmpty()) {
                    this.manufacturerName_ = endpoint.manufacturerName_;
                    this.bitField0_ |= 2;
                    onChanged();
                }
                if (!endpoint.getDescription().isEmpty()) {
                    this.description_ = endpoint.description_;
                    this.bitField0_ |= 4;
                    onChanged();
                }
                if (!endpoint.getFriendlyName().isEmpty()) {
                    this.friendlyName_ = endpoint.friendlyName_;
                    this.bitField0_ |= 8;
                    onChanged();
                }
                if (endpoint.hasAdditionalAttributes()) {
                    mergeAdditionalAttributes(endpoint.getAdditionalAttributes());
                }
                if (!endpoint.displayCategories_.isEmpty()) {
                    if (this.displayCategories_.isEmpty()) {
                        this.displayCategories_ = endpoint.displayCategories_;
                        this.bitField0_ &= -33;
                    } else {
                        ensureDisplayCategoriesIsMutable();
                        this.displayCategories_.addAll(endpoint.displayCategories_);
                    }
                    onChanged();
                }
                if (this.capabilitiesBuilder_ == null) {
                    if (!endpoint.capabilities_.isEmpty()) {
                        if (this.capabilities_.isEmpty()) {
                            this.capabilities_ = endpoint.capabilities_;
                            this.bitField0_ &= -65;
                        } else {
                            ensureCapabilitiesIsMutable();
                            this.capabilities_.addAll(endpoint.capabilities_);
                        }
                        onChanged();
                    }
                } else if (!endpoint.capabilities_.isEmpty()) {
                    if (!this.capabilitiesBuilder_.isEmpty()) {
                        this.capabilitiesBuilder_.addAllMessages(endpoint.capabilities_);
                    } else {
                        this.capabilitiesBuilder_.dispose();
                        this.capabilitiesBuilder_ = null;
                        this.capabilities_ = endpoint.capabilities_;
                        this.bitField0_ &= -65;
                        this.capabilitiesBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getCapabilitiesFieldBuilder() : null;
                    }
                }
                internalGetMutableCookie().mergeFrom(endpoint.internalGetCookie());
                this.bitField0_ |= 128;
                if (this.connectionsBuilder_ == null) {
                    if (!endpoint.connections_.isEmpty()) {
                        if (this.connections_.isEmpty()) {
                            this.connections_ = endpoint.connections_;
                            this.bitField0_ &= -257;
                        } else {
                            ensureConnectionsIsMutable();
                            this.connections_.addAll(endpoint.connections_);
                        }
                        onChanged();
                    }
                } else if (!endpoint.connections_.isEmpty()) {
                    if (!this.connectionsBuilder_.isEmpty()) {
                        this.connectionsBuilder_.addAllMessages(endpoint.connections_);
                    } else {
                        this.connectionsBuilder_.dispose();
                        this.connectionsBuilder_ = null;
                        this.connections_ = endpoint.connections_;
                        this.bitField0_ &= -257;
                        this.connectionsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getConnectionsFieldBuilder() : null;
                    }
                }
                if (endpoint.hasRegistration()) {
                    mergeRegistration(endpoint.getRegistration());
                }
                mo3460mergeUnknownFields(endpoint.getUnknownFields());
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
                            switch (tag) {
                                case 0:
                                    break;
                                case 10:
                                    this.id_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 1;
                                    continue;
                                case 18:
                                    this.manufacturerName_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 2;
                                    continue;
                                case 26:
                                    this.description_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 4;
                                    continue;
                                case 34:
                                    this.friendlyName_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 8;
                                    continue;
                                case 42:
                                    codedInputStream.readMessage(getAdditionalAttributesFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 16;
                                    continue;
                                case 48:
                                    int i = codedInputStream.readEnum();
                                    ensureDisplayCategoriesIsMutable();
                                    this.displayCategories_.add(Integer.valueOf(i));
                                    continue;
                                case 50:
                                    int iPushLimit = codedInputStream.pushLimit(codedInputStream.readRawVarint32());
                                    while (codedInputStream.getBytesUntilLimit() > 0) {
                                        int i2 = codedInputStream.readEnum();
                                        ensureDisplayCategoriesIsMutable();
                                        this.displayCategories_.add(Integer.valueOf(i2));
                                    }
                                    codedInputStream.popLimit(iPushLimit);
                                    continue;
                                case 58:
                                    Capability capability = (Capability) codedInputStream.readMessage(Capability.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureCapabilitiesIsMutable();
                                        this.capabilities_.add(capability);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(capability);
                                        continue;
                                    }
                                    break;
                                case EACTags.ADDRESS /* 66 */:
                                    MapEntry mapEntry = (MapEntry) codedInputStream.readMessage(CookieDefaultEntryHolder.defaultEntry.getParserForType(), extensionRegistryLite);
                                    internalGetMutableCookie().getMutableMap().put((String) mapEntry.getKey(), (String) mapEntry.getValue());
                                    this.bitField0_ |= 128;
                                    continue;
                                case EACTags.CERTIFICATION_AUTHORITY_PUBLIC_KEY /* 74 */:
                                    Connection connection = (Connection) codedInputStream.readMessage(Connection.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV4 = this.connectionsBuilder_;
                                    if (repeatedFieldBuilderV4 == null) {
                                        ensureConnectionsIsMutable();
                                        this.connections_.add(connection);
                                    } else {
                                        repeatedFieldBuilderV4.addMessage(connection);
                                        continue;
                                    }
                                    break;
                                case 82:
                                    codedInputStream.readMessage(getRegistrationFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 512;
                                    continue;
                                default:
                                    if (!super.parseUnknownField(codedInputStream, extensionRegistryLite, tag)) {
                                        break;
                                    }
                                    break;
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public String getId() {
                Object obj = this.id_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.id_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public ByteString getIdBytes() {
                Object obj = this.id_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.id_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setId(String str) {
                str.getClass();
                this.id_ = str;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearId() {
                this.id_ = Endpoint.getDefaultInstance().getId();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder setIdBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.id_ = byteString;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public String getManufacturerName() {
                Object obj = this.manufacturerName_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.manufacturerName_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public ByteString getManufacturerNameBytes() {
                Object obj = this.manufacturerName_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.manufacturerName_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setManufacturerName(String str) {
                str.getClass();
                this.manufacturerName_ = str;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearManufacturerName() {
                this.manufacturerName_ = Endpoint.getDefaultInstance().getManufacturerName();
                this.bitField0_ &= -3;
                onChanged();
                return this;
            }

            public Builder setManufacturerNameBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.manufacturerName_ = byteString;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public String getDescription() {
                Object obj = this.description_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.description_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public ByteString getDescriptionBytes() {
                Object obj = this.description_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.description_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setDescription(String str) {
                str.getClass();
                this.description_ = str;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearDescription() {
                this.description_ = Endpoint.getDefaultInstance().getDescription();
                this.bitField0_ &= -5;
                onChanged();
                return this;
            }

            public Builder setDescriptionBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.description_ = byteString;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public String getFriendlyName() {
                Object obj = this.friendlyName_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.friendlyName_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public ByteString getFriendlyNameBytes() {
                Object obj = this.friendlyName_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.friendlyName_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setFriendlyName(String str) {
                str.getClass();
                this.friendlyName_ = str;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder clearFriendlyName() {
                this.friendlyName_ = Endpoint.getDefaultInstance().getFriendlyName();
                this.bitField0_ &= -9;
                onChanged();
                return this;
            }

            public Builder setFriendlyNameBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.friendlyName_ = byteString;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public boolean hasAdditionalAttributes() {
                return (this.bitField0_ & 16) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public AdditionalAttributes getAdditionalAttributes() {
                SingleFieldBuilderV3<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> singleFieldBuilderV3 = this.additionalAttributesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    AdditionalAttributes additionalAttributes = this.additionalAttributes_;
                    return additionalAttributes == null ? AdditionalAttributes.getDefaultInstance() : additionalAttributes;
                }
                return (AdditionalAttributes) singleFieldBuilderV3.getMessage();
            }

            public Builder setAdditionalAttributes(AdditionalAttributes additionalAttributes) {
                SingleFieldBuilderV3<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> singleFieldBuilderV3 = this.additionalAttributesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    additionalAttributes.getClass();
                    this.additionalAttributes_ = additionalAttributes;
                } else {
                    singleFieldBuilderV3.setMessage(additionalAttributes);
                }
                this.bitField0_ |= 16;
                onChanged();
                return this;
            }

            public Builder setAdditionalAttributes(AdditionalAttributes.Builder builder) {
                SingleFieldBuilderV3<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> singleFieldBuilderV3 = this.additionalAttributesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.additionalAttributes_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 16;
                onChanged();
                return this;
            }

            public Builder mergeAdditionalAttributes(AdditionalAttributes additionalAttributes) {
                AdditionalAttributes additionalAttributes2;
                SingleFieldBuilderV3<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> singleFieldBuilderV3 = this.additionalAttributesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 16) != 0 && (additionalAttributes2 = this.additionalAttributes_) != null && additionalAttributes2 != AdditionalAttributes.getDefaultInstance()) {
                        getAdditionalAttributesBuilder().mergeFrom(additionalAttributes);
                    } else {
                        this.additionalAttributes_ = additionalAttributes;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(additionalAttributes);
                }
                this.bitField0_ |= 16;
                onChanged();
                return this;
            }

            public Builder clearAdditionalAttributes() {
                this.bitField0_ &= -17;
                this.additionalAttributes_ = null;
                SingleFieldBuilderV3<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> singleFieldBuilderV3 = this.additionalAttributesBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.additionalAttributesBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public AdditionalAttributes.Builder getAdditionalAttributesBuilder() {
                this.bitField0_ |= 16;
                onChanged();
                return (AdditionalAttributes.Builder) getAdditionalAttributesFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public AdditionalAttributesOrBuilder getAdditionalAttributesOrBuilder() {
                SingleFieldBuilderV3<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> singleFieldBuilderV3 = this.additionalAttributesBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (AdditionalAttributesOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                AdditionalAttributes additionalAttributes = this.additionalAttributes_;
                return additionalAttributes == null ? AdditionalAttributes.getDefaultInstance() : additionalAttributes;
            }

            private SingleFieldBuilderV3<AdditionalAttributes, AdditionalAttributes.Builder, AdditionalAttributesOrBuilder> getAdditionalAttributesFieldBuilder() {
                if (this.additionalAttributesBuilder_ == null) {
                    this.additionalAttributesBuilder_ = new SingleFieldBuilderV3<>(getAdditionalAttributes(), getParentForChildren(), isClean());
                    this.additionalAttributes_ = null;
                }
                return this.additionalAttributesBuilder_;
            }

            private void ensureDisplayCategoriesIsMutable() {
                if ((this.bitField0_ & 32) == 0) {
                    this.displayCategories_ = new ArrayList(this.displayCategories_);
                    this.bitField0_ |= 32;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public List<DisplayCategory> getDisplayCategoriesList() {
                return new Internal.ListAdapter(this.displayCategories_, Endpoint.displayCategories_converter_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public int getDisplayCategoriesCount() {
                return this.displayCategories_.size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public DisplayCategory getDisplayCategories(int i) {
                return (DisplayCategory) Endpoint.displayCategories_converter_.convert(this.displayCategories_.get(i));
            }

            public Builder setDisplayCategories(int i, DisplayCategory displayCategory) {
                displayCategory.getClass();
                ensureDisplayCategoriesIsMutable();
                this.displayCategories_.set(i, Integer.valueOf(displayCategory.getNumber()));
                onChanged();
                return this;
            }

            public Builder addDisplayCategories(DisplayCategory displayCategory) {
                displayCategory.getClass();
                ensureDisplayCategoriesIsMutable();
                this.displayCategories_.add(Integer.valueOf(displayCategory.getNumber()));
                onChanged();
                return this;
            }

            public Builder addAllDisplayCategories(Iterable<? extends DisplayCategory> iterable) {
                ensureDisplayCategoriesIsMutable();
                Iterator<? extends DisplayCategory> it = iterable.iterator();
                while (it.hasNext()) {
                    this.displayCategories_.add(Integer.valueOf(it.next().getNumber()));
                }
                onChanged();
                return this;
            }

            public Builder clearDisplayCategories() {
                this.displayCategories_ = Collections.EMPTY_LIST;
                this.bitField0_ &= -33;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public List<Integer> getDisplayCategoriesValueList() {
                return Collections.unmodifiableList(this.displayCategories_);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public int getDisplayCategoriesValue(int i) {
                return this.displayCategories_.get(i).intValue();
            }

            public Builder setDisplayCategoriesValue(int i, int i2) {
                ensureDisplayCategoriesIsMutable();
                this.displayCategories_.set(i, Integer.valueOf(i2));
                onChanged();
                return this;
            }

            public Builder addDisplayCategoriesValue(int i) {
                ensureDisplayCategoriesIsMutable();
                this.displayCategories_.add(Integer.valueOf(i));
                onChanged();
                return this;
            }

            public Builder addAllDisplayCategoriesValue(Iterable<Integer> iterable) {
                ensureDisplayCategoriesIsMutable();
                for (Integer num : iterable) {
                    num.intValue();
                    this.displayCategories_.add(num);
                }
                onChanged();
                return this;
            }

            private void ensureCapabilitiesIsMutable() {
                if ((this.bitField0_ & 64) == 0) {
                    this.capabilities_ = new ArrayList(this.capabilities_);
                    this.bitField0_ |= 64;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public List<Capability> getCapabilitiesList() {
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.capabilities_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public int getCapabilitiesCount() {
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.capabilities_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public Capability getCapabilities(int i) {
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.capabilities_.get(i);
                }
                return (Capability) repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setCapabilities(int i, Capability capability) {
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    capability.getClass();
                    ensureCapabilitiesIsMutable();
                    this.capabilities_.set(i, capability);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, capability);
                return this;
            }

            public Builder setCapabilities(int i, Capability.Builder builder) {
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureCapabilitiesIsMutable();
                    this.capabilities_.set(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.build());
                return this;
            }

            public Builder addCapabilities(Capability capability) {
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    capability.getClass();
                    ensureCapabilitiesIsMutable();
                    this.capabilities_.add(capability);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(capability);
                return this;
            }

            public Builder addCapabilities(int i, Capability capability) {
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    capability.getClass();
                    ensureCapabilitiesIsMutable();
                    this.capabilities_.add(i, capability);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, capability);
                return this;
            }

            public Builder addCapabilities(Capability.Builder builder) {
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureCapabilitiesIsMutable();
                    this.capabilities_.add(builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.build());
                return this;
            }

            public Builder addCapabilities(int i, Capability.Builder builder) {
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureCapabilitiesIsMutable();
                    this.capabilities_.add(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.build());
                return this;
            }

            public Builder addAllCapabilities(Iterable<? extends Capability> iterable) {
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureCapabilitiesIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.capabilities_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearCapabilities() {
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.capabilities_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -65;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeCapabilities(int i) {
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureCapabilitiesIsMutable();
                    this.capabilities_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public Capability.Builder getCapabilitiesBuilder(int i) {
                return (Capability.Builder) getCapabilitiesFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public CapabilityOrBuilder getCapabilitiesOrBuilder(int i) {
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.capabilities_.get(i);
                }
                return (CapabilityOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public List<? extends CapabilityOrBuilder> getCapabilitiesOrBuilderList() {
                RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> repeatedFieldBuilderV3 = this.capabilitiesBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.capabilities_);
            }

            public Capability.Builder addCapabilitiesBuilder() {
                return (Capability.Builder) getCapabilitiesFieldBuilder().addBuilder(Capability.getDefaultInstance());
            }

            public Capability.Builder addCapabilitiesBuilder(int i) {
                return (Capability.Builder) getCapabilitiesFieldBuilder().addBuilder(i, Capability.getDefaultInstance());
            }

            public List<Capability.Builder> getCapabilitiesBuilderList() {
                return getCapabilitiesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<Capability, Capability.Builder, CapabilityOrBuilder> getCapabilitiesFieldBuilder() {
                if (this.capabilitiesBuilder_ == null) {
                    this.capabilitiesBuilder_ = new RepeatedFieldBuilderV3<>(this.capabilities_, (this.bitField0_ & 64) != 0, getParentForChildren(), isClean());
                    this.capabilities_ = null;
                }
                return this.capabilitiesBuilder_;
            }

            private MapField<String, String> internalGetCookie() {
                MapField<String, String> mapField = this.cookie_;
                return mapField == null ? MapField.emptyMapField(CookieDefaultEntryHolder.defaultEntry) : mapField;
            }

            private MapField<String, String> internalGetMutableCookie() {
                if (this.cookie_ == null) {
                    this.cookie_ = MapField.newMapField(CookieDefaultEntryHolder.defaultEntry);
                }
                if (!this.cookie_.isMutable()) {
                    this.cookie_ = this.cookie_.copy();
                }
                this.bitField0_ |= 128;
                onChanged();
                return this.cookie_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public int getCookieCount() {
                return internalGetCookie().getMap().size();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public boolean containsCookie(String str) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                return internalGetCookie().getMap().containsKey(str);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            @Deprecated
            public Map<String, String> getCookie() {
                return getCookieMap();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public Map<String, String> getCookieMap() {
                return internalGetCookie().getMap();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public String getCookieOrDefault(String str, String str2) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                Map<String, String> map = internalGetCookie().getMap();
                return map.containsKey(str) ? map.get(str) : str2;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public String getCookieOrThrow(String str) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                Map<String, String> map = internalGetCookie().getMap();
                if (!map.containsKey(str)) {
                    throw new IllegalArgumentException();
                }
                return map.get(str);
            }

            public Builder clearCookie() {
                this.bitField0_ &= -129;
                internalGetMutableCookie().getMutableMap().clear();
                return this;
            }

            public Builder removeCookie(String str) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                internalGetMutableCookie().getMutableMap().remove(str);
                return this;
            }

            @Deprecated
            public Map<String, String> getMutableCookie() {
                this.bitField0_ |= 128;
                return internalGetMutableCookie().getMutableMap();
            }

            public Builder putCookie(String str, String str2) {
                if (str == null) {
                    throw new NullPointerException("map key");
                }
                if (str2 == null) {
                    throw new NullPointerException("map value");
                }
                internalGetMutableCookie().getMutableMap().put(str, str2);
                this.bitField0_ |= 128;
                return this;
            }

            public Builder putAllCookie(Map<String, String> map) {
                internalGetMutableCookie().getMutableMap().putAll(map);
                this.bitField0_ |= 128;
                return this;
            }

            private void ensureConnectionsIsMutable() {
                if ((this.bitField0_ & 256) == 0) {
                    this.connections_ = new ArrayList(this.connections_);
                    this.bitField0_ |= 256;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public List<Connection> getConnectionsList() {
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV3 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.connections_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public int getConnectionsCount() {
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV3 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.connections_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public Connection getConnections(int i) {
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV3 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.connections_.get(i);
                }
                return (Connection) repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setConnections(int i, Connection connection) {
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV3 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    connection.getClass();
                    ensureConnectionsIsMutable();
                    this.connections_.set(i, connection);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, connection);
                return this;
            }

            public Builder setConnections(int i, Connection.Builder builder) {
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV3 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureConnectionsIsMutable();
                    this.connections_.set(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.build());
                return this;
            }

            public Builder addConnections(Connection connection) {
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV3 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    connection.getClass();
                    ensureConnectionsIsMutable();
                    this.connections_.add(connection);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(connection);
                return this;
            }

            public Builder addConnections(int i, Connection connection) {
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV3 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    connection.getClass();
                    ensureConnectionsIsMutable();
                    this.connections_.add(i, connection);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, connection);
                return this;
            }

            public Builder addConnections(Connection.Builder builder) {
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV3 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureConnectionsIsMutable();
                    this.connections_.add(builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.build());
                return this;
            }

            public Builder addConnections(int i, Connection.Builder builder) {
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV3 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureConnectionsIsMutable();
                    this.connections_.add(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.build());
                return this;
            }

            public Builder addAllConnections(Iterable<? extends Connection> iterable) {
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV3 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureConnectionsIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.connections_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearConnections() {
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV3 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.connections_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -257;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeConnections(int i) {
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV3 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureConnectionsIsMutable();
                    this.connections_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public Connection.Builder getConnectionsBuilder(int i) {
                return (Connection.Builder) getConnectionsFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public ConnectionOrBuilder getConnectionsOrBuilder(int i) {
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV3 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.connections_.get(i);
                }
                return (ConnectionOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public List<? extends ConnectionOrBuilder> getConnectionsOrBuilderList() {
                RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> repeatedFieldBuilderV3 = this.connectionsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.connections_);
            }

            public Connection.Builder addConnectionsBuilder() {
                return (Connection.Builder) getConnectionsFieldBuilder().addBuilder(Connection.getDefaultInstance());
            }

            public Connection.Builder addConnectionsBuilder(int i) {
                return (Connection.Builder) getConnectionsFieldBuilder().addBuilder(i, Connection.getDefaultInstance());
            }

            public List<Connection.Builder> getConnectionsBuilderList() {
                return getConnectionsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<Connection, Connection.Builder, ConnectionOrBuilder> getConnectionsFieldBuilder() {
                if (this.connectionsBuilder_ == null) {
                    this.connectionsBuilder_ = new RepeatedFieldBuilderV3<>(this.connections_, (this.bitField0_ & 256) != 0, getParentForChildren(), isClean());
                    this.connections_ = null;
                }
                return this.connectionsBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public boolean hasRegistration() {
                return (this.bitField0_ & 512) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public Registration getRegistration() {
                SingleFieldBuilderV3<Registration, Registration.Builder, RegistrationOrBuilder> singleFieldBuilderV3 = this.registrationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    Registration registration = this.registration_;
                    return registration == null ? Registration.getDefaultInstance() : registration;
                }
                return (Registration) singleFieldBuilderV3.getMessage();
            }

            public Builder setRegistration(Registration registration) {
                SingleFieldBuilderV3<Registration, Registration.Builder, RegistrationOrBuilder> singleFieldBuilderV3 = this.registrationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    registration.getClass();
                    this.registration_ = registration;
                } else {
                    singleFieldBuilderV3.setMessage(registration);
                }
                this.bitField0_ |= 512;
                onChanged();
                return this;
            }

            public Builder setRegistration(Registration.Builder builder) {
                SingleFieldBuilderV3<Registration, Registration.Builder, RegistrationOrBuilder> singleFieldBuilderV3 = this.registrationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.registration_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 512;
                onChanged();
                return this;
            }

            public Builder mergeRegistration(Registration registration) {
                Registration registration2;
                SingleFieldBuilderV3<Registration, Registration.Builder, RegistrationOrBuilder> singleFieldBuilderV3 = this.registrationBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 512) != 0 && (registration2 = this.registration_) != null && registration2 != Registration.getDefaultInstance()) {
                        getRegistrationBuilder().mergeFrom(registration);
                    } else {
                        this.registration_ = registration;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(registration);
                }
                this.bitField0_ |= 512;
                onChanged();
                return this;
            }

            public Builder clearRegistration() {
                this.bitField0_ &= -513;
                this.registration_ = null;
                SingleFieldBuilderV3<Registration, Registration.Builder, RegistrationOrBuilder> singleFieldBuilderV3 = this.registrationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.registrationBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public Registration.Builder getRegistrationBuilder() {
                this.bitField0_ |= 512;
                onChanged();
                return (Registration.Builder) getRegistrationFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.EndpointOrBuilder
            public RegistrationOrBuilder getRegistrationOrBuilder() {
                SingleFieldBuilderV3<Registration, Registration.Builder, RegistrationOrBuilder> singleFieldBuilderV3 = this.registrationBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (RegistrationOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                Registration registration = this.registration_;
                return registration == null ? Registration.getDefaultInstance() : registration;
            }

            private SingleFieldBuilderV3<Registration, Registration.Builder, RegistrationOrBuilder> getRegistrationFieldBuilder() {
                if (this.registrationBuilder_ == null) {
                    this.registrationBuilder_ = new SingleFieldBuilderV3<>(getRegistration(), getParentForChildren(), isClean());
                    this.registration_ = null;
                }
                return this.registrationBuilder_;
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

        public static Endpoint getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Endpoint> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<Endpoint> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public Endpoint getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class Registration extends GeneratedMessageV3 implements RegistrationOrBuilder {
        public static final int DEVICESERIALNUMBER_FIELD_NUMBER = 1;
        public static final int DEVICETOKEN_FIELD_NUMBER = 3;
        public static final int PRODUCTID_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private volatile Object deviceSerialNumber_;
        private volatile Object deviceToken_;
        private byte memoizedIsInitialized;
        private volatile Object productId_;
        private static final Registration DEFAULT_INSTANCE = new Registration();
        private static final Parser<Registration> PARSER = new AbstractParser<Registration>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.Registration.1
            @Override // com.google.protobuf.Parser
            public Registration parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Registration.newBuilder();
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

        private Registration(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.deviceSerialNumber_ = "";
            this.productId_ = "";
            this.deviceToken_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        private Registration() {
            this.deviceSerialNumber_ = "";
            this.productId_ = "";
            this.deviceToken_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.deviceSerialNumber_ = "";
            this.productId_ = "";
            this.deviceToken_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Registration();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_fieldAccessorTable.ensureFieldAccessorsInitialized(Registration.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
        public String getDeviceSerialNumber() {
            Object obj = this.deviceSerialNumber_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceSerialNumber_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
        public ByteString getDeviceSerialNumberBytes() {
            Object obj = this.deviceSerialNumber_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.deviceSerialNumber_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
        public String getProductId() {
            Object obj = this.productId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.productId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
        public ByteString getProductIdBytes() {
            Object obj = this.productId_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.productId_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
        public String getDeviceToken() {
            Object obj = this.deviceToken_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.deviceToken_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
        public ByteString getDeviceTokenBytes() {
            Object obj = this.deviceToken_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.deviceToken_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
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
            if (!GeneratedMessageV3.isStringEmpty(this.deviceSerialNumber_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.deviceSerialNumber_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.productId_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.productId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.deviceToken_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.deviceToken_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.deviceSerialNumber_) ? GeneratedMessageV3.computeStringSize(1, this.deviceSerialNumber_) : 0;
            if (!GeneratedMessageV3.isStringEmpty(this.productId_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.productId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.deviceToken_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.deviceToken_);
            }
            int serializedSize = iComputeStringSize + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Registration)) {
                return super.equals(obj);
            }
            Registration registration = (Registration) obj;
            return getDeviceSerialNumber().equals(registration.getDeviceSerialNumber()) && getProductId().equals(registration.getProductId()) && getDeviceToken().equals(registration.getDeviceToken()) && getUnknownFields().equals(registration.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getDeviceSerialNumber().hashCode()) * 37) + 2) * 53) + getProductId().hashCode()) * 37) + 3) * 53) + getDeviceToken().hashCode()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static Registration parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Registration parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Registration parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static Registration parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Registration parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static Registration parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Registration parseFrom(InputStream inputStream) throws IOException {
            return (Registration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Registration parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Registration) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Registration parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Registration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Registration parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Registration) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Registration parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Registration) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Registration parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Registration) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Registration registration) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(registration);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements RegistrationOrBuilder {
            private int bitField0_;
            private Object deviceSerialNumber_;
            private Object deviceToken_;
            private Object productId_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_fieldAccessorTable.ensureFieldAccessorsInitialized(Registration.class, Builder.class);
            }

            private Builder() {
                this.deviceSerialNumber_ = "";
                this.productId_ = "";
                this.deviceToken_ = "";
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.deviceSerialNumber_ = "";
                this.productId_ = "";
                this.deviceToken_ = "";
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.deviceSerialNumber_ = "";
                this.productId_ = "";
                this.deviceToken_ = "";
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Registration getDefaultInstanceForType() {
                return Registration.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Registration build() {
                Registration registrationBuildPartial = buildPartial();
                if (registrationBuildPartial.isInitialized()) {
                    return registrationBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) registrationBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Registration buildPartial() {
                Registration registration = new Registration(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(registration);
                }
                onBuilt();
                return registration;
            }

            private void buildPartial0(Registration registration) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    registration.deviceSerialNumber_ = this.deviceSerialNumber_;
                }
                if ((i & 2) != 0) {
                    registration.productId_ = this.productId_;
                }
                if ((i & 4) != 0) {
                    registration.deviceToken_ = this.deviceToken_;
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
                if (message instanceof Registration) {
                    return mergeFrom((Registration) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Registration registration) {
                if (registration == Registration.getDefaultInstance()) {
                    return this;
                }
                if (!registration.getDeviceSerialNumber().isEmpty()) {
                    this.deviceSerialNumber_ = registration.deviceSerialNumber_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                if (!registration.getProductId().isEmpty()) {
                    this.productId_ = registration.productId_;
                    this.bitField0_ |= 2;
                    onChanged();
                }
                if (!registration.getDeviceToken().isEmpty()) {
                    this.deviceToken_ = registration.deviceToken_;
                    this.bitField0_ |= 4;
                    onChanged();
                }
                mo3460mergeUnknownFields(registration.getUnknownFields());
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
                                    this.deviceSerialNumber_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    this.productId_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 2;
                                } else if (tag == 26) {
                                    this.deviceToken_ = codedInputStream.readStringRequireUtf8();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
            public String getDeviceSerialNumber() {
                Object obj = this.deviceSerialNumber_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.deviceSerialNumber_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
            public ByteString getDeviceSerialNumberBytes() {
                Object obj = this.deviceSerialNumber_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.deviceSerialNumber_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setDeviceSerialNumber(String str) {
                str.getClass();
                this.deviceSerialNumber_ = str;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearDeviceSerialNumber() {
                this.deviceSerialNumber_ = Registration.getDefaultInstance().getDeviceSerialNumber();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder setDeviceSerialNumberBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.deviceSerialNumber_ = byteString;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
            public String getProductId() {
                Object obj = this.productId_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.productId_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
            public ByteString getProductIdBytes() {
                Object obj = this.productId_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.productId_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setProductId(String str) {
                str.getClass();
                this.productId_ = str;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearProductId() {
                this.productId_ = Registration.getDefaultInstance().getProductId();
                this.bitField0_ &= -3;
                onChanged();
                return this;
            }

            public Builder setProductIdBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.productId_ = byteString;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
            public String getDeviceToken() {
                Object obj = this.deviceToken_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.deviceToken_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.RegistrationOrBuilder
            public ByteString getDeviceTokenBytes() {
                Object obj = this.deviceToken_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.deviceToken_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setDeviceToken(String str) {
                str.getClass();
                this.deviceToken_ = str;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearDeviceToken() {
                this.deviceToken_ = Registration.getDefaultInstance().getDeviceToken();
                this.bitField0_ &= -5;
                onChanged();
                return this;
            }

            public Builder setDeviceTokenBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.deviceToken_ = byteString;
                this.bitField0_ |= 4;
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

        public static Registration getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Registration> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<Registration> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public Registration getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class AdditionalAttributes extends GeneratedMessageV3 implements AdditionalAttributesOrBuilder {
        public static final int CUSTOMIDENTIFIER_FIELD_NUMBER = 6;
        public static final int FIRMWAREVERSION_FIELD_NUMBER = 4;
        public static final int MANUFACTURER_FIELD_NUMBER = 1;
        public static final int MODEL_FIELD_NUMBER = 2;
        public static final int SERIALNUMBER_FIELD_NUMBER = 3;
        public static final int SOFTWAREVERSION_FIELD_NUMBER = 5;
        private static final long serialVersionUID = 0;
        private volatile Object customIdentifier_;
        private volatile Object firmwareVersion_;
        private volatile Object manufacturer_;
        private byte memoizedIsInitialized;
        private volatile Object model_;
        private volatile Object serialNumber_;
        private volatile Object softwareVersion_;
        private static final AdditionalAttributes DEFAULT_INSTANCE = new AdditionalAttributes();
        private static final Parser<AdditionalAttributes> PARSER = new AbstractParser<AdditionalAttributes>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributes.1
            @Override // com.google.protobuf.Parser
            public AdditionalAttributes parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = AdditionalAttributes.newBuilder();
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

        private AdditionalAttributes(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.manufacturer_ = "";
            this.model_ = "";
            this.serialNumber_ = "";
            this.firmwareVersion_ = "";
            this.softwareVersion_ = "";
            this.customIdentifier_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        private AdditionalAttributes() {
            this.manufacturer_ = "";
            this.model_ = "";
            this.serialNumber_ = "";
            this.firmwareVersion_ = "";
            this.softwareVersion_ = "";
            this.customIdentifier_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.manufacturer_ = "";
            this.model_ = "";
            this.serialNumber_ = "";
            this.firmwareVersion_ = "";
            this.softwareVersion_ = "";
            this.customIdentifier_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new AdditionalAttributes();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_fieldAccessorTable.ensureFieldAccessorsInitialized(AdditionalAttributes.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public String getManufacturer() {
            Object obj = this.manufacturer_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.manufacturer_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public ByteString getManufacturerBytes() {
            Object obj = this.manufacturer_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.manufacturer_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public String getModel() {
            Object obj = this.model_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.model_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public ByteString getModelBytes() {
            Object obj = this.model_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.model_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public String getSerialNumber() {
            Object obj = this.serialNumber_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.serialNumber_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public ByteString getSerialNumberBytes() {
            Object obj = this.serialNumber_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.serialNumber_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public String getFirmwareVersion() {
            Object obj = this.firmwareVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.firmwareVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public ByteString getFirmwareVersionBytes() {
            Object obj = this.firmwareVersion_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.firmwareVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public String getSoftwareVersion() {
            Object obj = this.softwareVersion_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.softwareVersion_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public ByteString getSoftwareVersionBytes() {
            Object obj = this.softwareVersion_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.softwareVersion_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public String getCustomIdentifier() {
            Object obj = this.customIdentifier_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.customIdentifier_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
        public ByteString getCustomIdentifierBytes() {
            Object obj = this.customIdentifier_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.customIdentifier_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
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
            if (!GeneratedMessageV3.isStringEmpty(this.manufacturer_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.manufacturer_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.model_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.model_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.serialNumber_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.serialNumber_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.firmwareVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.firmwareVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.softwareVersion_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 5, this.softwareVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.customIdentifier_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 6, this.customIdentifier_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = !GeneratedMessageV3.isStringEmpty(this.manufacturer_) ? GeneratedMessageV3.computeStringSize(1, this.manufacturer_) : 0;
            if (!GeneratedMessageV3.isStringEmpty(this.model_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(2, this.model_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.serialNumber_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(3, this.serialNumber_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.firmwareVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(4, this.firmwareVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.softwareVersion_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(5, this.softwareVersion_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.customIdentifier_)) {
                iComputeStringSize += GeneratedMessageV3.computeStringSize(6, this.customIdentifier_);
            }
            int serializedSize = iComputeStringSize + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AdditionalAttributes)) {
                return super.equals(obj);
            }
            AdditionalAttributes additionalAttributes = (AdditionalAttributes) obj;
            return getManufacturer().equals(additionalAttributes.getManufacturer()) && getModel().equals(additionalAttributes.getModel()) && getSerialNumber().equals(additionalAttributes.getSerialNumber()) && getFirmwareVersion().equals(additionalAttributes.getFirmwareVersion()) && getSoftwareVersion().equals(additionalAttributes.getSoftwareVersion()) && getCustomIdentifier().equals(additionalAttributes.getCustomIdentifier()) && getUnknownFields().equals(additionalAttributes.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getManufacturer().hashCode()) * 37) + 2) * 53) + getModel().hashCode()) * 37) + 3) * 53) + getSerialNumber().hashCode()) * 37) + 4) * 53) + getFirmwareVersion().hashCode()) * 37) + 5) * 53) + getSoftwareVersion().hashCode()) * 37) + 6) * 53) + getCustomIdentifier().hashCode()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static AdditionalAttributes parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static AdditionalAttributes parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static AdditionalAttributes parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static AdditionalAttributes parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static AdditionalAttributes parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static AdditionalAttributes parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static AdditionalAttributes parseFrom(InputStream inputStream) throws IOException {
            return (AdditionalAttributes) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AdditionalAttributes parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdditionalAttributes) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AdditionalAttributes parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AdditionalAttributes) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static AdditionalAttributes parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdditionalAttributes) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AdditionalAttributes parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AdditionalAttributes) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static AdditionalAttributes parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdditionalAttributes) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(AdditionalAttributes additionalAttributes) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(additionalAttributes);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements AdditionalAttributesOrBuilder {
            private int bitField0_;
            private Object customIdentifier_;
            private Object firmwareVersion_;
            private Object manufacturer_;
            private Object model_;
            private Object serialNumber_;
            private Object softwareVersion_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_fieldAccessorTable.ensureFieldAccessorsInitialized(AdditionalAttributes.class, Builder.class);
            }

            private Builder() {
                this.manufacturer_ = "";
                this.model_ = "";
                this.serialNumber_ = "";
                this.firmwareVersion_ = "";
                this.softwareVersion_ = "";
                this.customIdentifier_ = "";
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.manufacturer_ = "";
                this.model_ = "";
                this.serialNumber_ = "";
                this.firmwareVersion_ = "";
                this.softwareVersion_ = "";
                this.customIdentifier_ = "";
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.manufacturer_ = "";
                this.model_ = "";
                this.serialNumber_ = "";
                this.firmwareVersion_ = "";
                this.softwareVersion_ = "";
                this.customIdentifier_ = "";
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public AdditionalAttributes getDefaultInstanceForType() {
                return AdditionalAttributes.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public AdditionalAttributes build() {
                AdditionalAttributes additionalAttributesBuildPartial = buildPartial();
                if (additionalAttributesBuildPartial.isInitialized()) {
                    return additionalAttributesBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) additionalAttributesBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public AdditionalAttributes buildPartial() {
                AdditionalAttributes additionalAttributes = new AdditionalAttributes(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(additionalAttributes);
                }
                onBuilt();
                return additionalAttributes;
            }

            private void buildPartial0(AdditionalAttributes additionalAttributes) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    additionalAttributes.manufacturer_ = this.manufacturer_;
                }
                if ((i & 2) != 0) {
                    additionalAttributes.model_ = this.model_;
                }
                if ((i & 4) != 0) {
                    additionalAttributes.serialNumber_ = this.serialNumber_;
                }
                if ((i & 8) != 0) {
                    additionalAttributes.firmwareVersion_ = this.firmwareVersion_;
                }
                if ((i & 16) != 0) {
                    additionalAttributes.softwareVersion_ = this.softwareVersion_;
                }
                if ((i & 32) != 0) {
                    additionalAttributes.customIdentifier_ = this.customIdentifier_;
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
                if (message instanceof AdditionalAttributes) {
                    return mergeFrom((AdditionalAttributes) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(AdditionalAttributes additionalAttributes) {
                if (additionalAttributes == AdditionalAttributes.getDefaultInstance()) {
                    return this;
                }
                if (!additionalAttributes.getManufacturer().isEmpty()) {
                    this.manufacturer_ = additionalAttributes.manufacturer_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                if (!additionalAttributes.getModel().isEmpty()) {
                    this.model_ = additionalAttributes.model_;
                    this.bitField0_ |= 2;
                    onChanged();
                }
                if (!additionalAttributes.getSerialNumber().isEmpty()) {
                    this.serialNumber_ = additionalAttributes.serialNumber_;
                    this.bitField0_ |= 4;
                    onChanged();
                }
                if (!additionalAttributes.getFirmwareVersion().isEmpty()) {
                    this.firmwareVersion_ = additionalAttributes.firmwareVersion_;
                    this.bitField0_ |= 8;
                    onChanged();
                }
                if (!additionalAttributes.getSoftwareVersion().isEmpty()) {
                    this.softwareVersion_ = additionalAttributes.softwareVersion_;
                    this.bitField0_ |= 16;
                    onChanged();
                }
                if (!additionalAttributes.getCustomIdentifier().isEmpty()) {
                    this.customIdentifier_ = additionalAttributes.customIdentifier_;
                    this.bitField0_ |= 32;
                    onChanged();
                }
                mo3460mergeUnknownFields(additionalAttributes.getUnknownFields());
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
                                    this.manufacturer_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 1;
                                } else if (tag == 18) {
                                    this.model_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 2;
                                } else if (tag == 26) {
                                    this.serialNumber_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 4;
                                } else if (tag == 34) {
                                    this.firmwareVersion_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 8;
                                } else if (tag == 42) {
                                    this.softwareVersion_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 16;
                                } else if (tag == 50) {
                                    this.customIdentifier_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 32;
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public String getManufacturer() {
                Object obj = this.manufacturer_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.manufacturer_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public ByteString getManufacturerBytes() {
                Object obj = this.manufacturer_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.manufacturer_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setManufacturer(String str) {
                str.getClass();
                this.manufacturer_ = str;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearManufacturer() {
                this.manufacturer_ = AdditionalAttributes.getDefaultInstance().getManufacturer();
                this.bitField0_ &= -2;
                onChanged();
                return this;
            }

            public Builder setManufacturerBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.manufacturer_ = byteString;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public String getModel() {
                Object obj = this.model_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.model_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public ByteString getModelBytes() {
                Object obj = this.model_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.model_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setModel(String str) {
                str.getClass();
                this.model_ = str;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearModel() {
                this.model_ = AdditionalAttributes.getDefaultInstance().getModel();
                this.bitField0_ &= -3;
                onChanged();
                return this;
            }

            public Builder setModelBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.model_ = byteString;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public String getSerialNumber() {
                Object obj = this.serialNumber_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.serialNumber_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public ByteString getSerialNumberBytes() {
                Object obj = this.serialNumber_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.serialNumber_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setSerialNumber(String str) {
                str.getClass();
                this.serialNumber_ = str;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearSerialNumber() {
                this.serialNumber_ = AdditionalAttributes.getDefaultInstance().getSerialNumber();
                this.bitField0_ &= -5;
                onChanged();
                return this;
            }

            public Builder setSerialNumberBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.serialNumber_ = byteString;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public String getFirmwareVersion() {
                Object obj = this.firmwareVersion_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.firmwareVersion_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public ByteString getFirmwareVersionBytes() {
                Object obj = this.firmwareVersion_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.firmwareVersion_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setFirmwareVersion(String str) {
                str.getClass();
                this.firmwareVersion_ = str;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder clearFirmwareVersion() {
                this.firmwareVersion_ = AdditionalAttributes.getDefaultInstance().getFirmwareVersion();
                this.bitField0_ &= -9;
                onChanged();
                return this;
            }

            public Builder setFirmwareVersionBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.firmwareVersion_ = byteString;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public String getSoftwareVersion() {
                Object obj = this.softwareVersion_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.softwareVersion_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public ByteString getSoftwareVersionBytes() {
                Object obj = this.softwareVersion_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.softwareVersion_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setSoftwareVersion(String str) {
                str.getClass();
                this.softwareVersion_ = str;
                this.bitField0_ |= 16;
                onChanged();
                return this;
            }

            public Builder clearSoftwareVersion() {
                this.softwareVersion_ = AdditionalAttributes.getDefaultInstance().getSoftwareVersion();
                this.bitField0_ &= -17;
                onChanged();
                return this;
            }

            public Builder setSoftwareVersionBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.softwareVersion_ = byteString;
                this.bitField0_ |= 16;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public String getCustomIdentifier() {
                Object obj = this.customIdentifier_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.customIdentifier_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AdditionalAttributesOrBuilder
            public ByteString getCustomIdentifierBytes() {
                Object obj = this.customIdentifier_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.customIdentifier_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setCustomIdentifier(String str) {
                str.getClass();
                this.customIdentifier_ = str;
                this.bitField0_ |= 32;
                onChanged();
                return this;
            }

            public Builder clearCustomIdentifier() {
                this.customIdentifier_ = AdditionalAttributes.getDefaultInstance().getCustomIdentifier();
                this.bitField0_ &= -33;
                onChanged();
                return this;
            }

            public Builder setCustomIdentifierBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.customIdentifier_ = byteString;
                this.bitField0_ |= 32;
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

        public static AdditionalAttributes getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<AdditionalAttributes> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<AdditionalAttributes> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public AdditionalAttributes getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class Capability extends GeneratedMessageV3 implements CapabilityOrBuilder {
        public static final int ADDITIONALFIELDS_FIELD_NUMBER = 7;
        public static final int CAPABILITYRESOURCES_FIELD_NUMBER = 6;
        public static final int INSTANCE_FIELD_NUMBER = 5;
        public static final int INTERFACE_FIELD_NUMBER = 2;
        public static final int PROPERTIES_FIELD_NUMBER = 4;
        public static final int SEMANTICS_FIELD_NUMBER = 8;
        public static final int TYPE_FIELD_NUMBER = 1;
        public static final int VERSION_FIELD_NUMBER = 3;
        private static final long serialVersionUID = 0;
        private ByteString additionalFields_;
        private CapabilityResources capabilityResources_;
        private volatile Object instance_;
        private volatile Object interface_;
        private byte memoizedIsInitialized;
        private Properties properties_;
        private SemanticsOuterClass.Semantics semantics_;
        private int type_;
        private volatile Object version_;
        private static final Capability DEFAULT_INSTANCE = new Capability();
        private static final Parser<Capability> PARSER = new AbstractParser<Capability>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.Capability.1
            @Override // com.google.protobuf.Parser
            public Capability parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Capability.newBuilder();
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

        private Capability(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.type_ = 0;
            this.interface_ = "";
            this.version_ = "";
            this.instance_ = "";
            this.additionalFields_ = ByteString.EMPTY;
            this.memoizedIsInitialized = (byte) -1;
        }

        private Capability() {
            this.type_ = 0;
            this.interface_ = "";
            this.version_ = "";
            this.instance_ = "";
            ByteString byteString = ByteString.EMPTY;
            this.additionalFields_ = byteString;
            this.memoizedIsInitialized = (byte) -1;
            this.type_ = 0;
            this.interface_ = "";
            this.version_ = "";
            this.instance_ = "";
            this.additionalFields_ = byteString;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Capability();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_fieldAccessorTable.ensureFieldAccessorsInitialized(Capability.class, Builder.class);
        }

        public enum Type implements Internal.EnumLite {
            INVALID_ENUM_VALUE(0),
            ALEXA_INTERFACE(1),
            UNRECOGNIZED(-1);

            public static final int ALEXA_INTERFACE_VALUE = 1;
            public static final int INVALID_ENUM_VALUE_VALUE = 0;
            private final int value;
            private static final Internal.EnumLiteMap<Type> internalValueMap = new Internal.EnumLiteMap<Type>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.Capability.Type.1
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
                    return INVALID_ENUM_VALUE;
                }
                if (i != 1) {
                    return null;
                }
                return ALEXA_INTERFACE;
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
                return Capability.getDescriptor().getEnumTypes().get(0);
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public Type getType() {
            Type typeForNumber = Type.forNumber(this.type_);
            return typeForNumber == null ? Type.UNRECOGNIZED : typeForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public String getInterface() {
            Object obj = this.interface_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.interface_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public ByteString getInterfaceBytes() {
            Object obj = this.interface_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.interface_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public String getVersion() {
            Object obj = this.version_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.version_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public ByteString getVersionBytes() {
            Object obj = this.version_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.version_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public boolean hasProperties() {
            return this.properties_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public Properties getProperties() {
            Properties properties = this.properties_;
            return properties == null ? Properties.getDefaultInstance() : properties;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public PropertiesOrBuilder getPropertiesOrBuilder() {
            Properties properties = this.properties_;
            return properties == null ? Properties.getDefaultInstance() : properties;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public String getInstance() {
            Object obj = this.instance_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.instance_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public ByteString getInstanceBytes() {
            Object obj = this.instance_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.instance_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public boolean hasCapabilityResources() {
            return this.capabilityResources_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public CapabilityResources getCapabilityResources() {
            CapabilityResources capabilityResources = this.capabilityResources_;
            return capabilityResources == null ? CapabilityResources.getDefaultInstance() : capabilityResources;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public CapabilityResourcesOrBuilder getCapabilityResourcesOrBuilder() {
            CapabilityResources capabilityResources = this.capabilityResources_;
            return capabilityResources == null ? CapabilityResources.getDefaultInstance() : capabilityResources;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public ByteString getAdditionalFields() {
            return this.additionalFields_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public boolean hasSemantics() {
            return this.semantics_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public SemanticsOuterClass.Semantics getSemantics() {
            SemanticsOuterClass.Semantics semantics = this.semantics_;
            return semantics == null ? SemanticsOuterClass.Semantics.getDefaultInstance() : semantics;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
        public SemanticsOuterClass.SemanticsOrBuilder getSemanticsOrBuilder() {
            SemanticsOuterClass.Semantics semantics = this.semantics_;
            return semantics == null ? SemanticsOuterClass.Semantics.getDefaultInstance() : semantics;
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
            if (this.type_ != Type.INVALID_ENUM_VALUE.getNumber()) {
                codedOutputStream.writeEnum(1, this.type_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.interface_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.interface_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.version_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.version_);
            }
            if (this.properties_ != null) {
                codedOutputStream.writeMessage(4, getProperties());
            }
            if (!GeneratedMessageV3.isStringEmpty(this.instance_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 5, this.instance_);
            }
            if (this.capabilityResources_ != null) {
                codedOutputStream.writeMessage(6, getCapabilityResources());
            }
            if (!this.additionalFields_.isEmpty()) {
                codedOutputStream.writeBytes(7, this.additionalFields_);
            }
            if (this.semantics_ != null) {
                codedOutputStream.writeMessage(8, getSemantics());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeEnumSize = this.type_ != Type.INVALID_ENUM_VALUE.getNumber() ? CodedOutputStream.computeEnumSize(1, this.type_) : 0;
            if (!GeneratedMessageV3.isStringEmpty(this.interface_)) {
                iComputeEnumSize += GeneratedMessageV3.computeStringSize(2, this.interface_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.version_)) {
                iComputeEnumSize += GeneratedMessageV3.computeStringSize(3, this.version_);
            }
            if (this.properties_ != null) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(4, getProperties());
            }
            if (!GeneratedMessageV3.isStringEmpty(this.instance_)) {
                iComputeEnumSize += GeneratedMessageV3.computeStringSize(5, this.instance_);
            }
            if (this.capabilityResources_ != null) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(6, getCapabilityResources());
            }
            if (!this.additionalFields_.isEmpty()) {
                iComputeEnumSize += CodedOutputStream.computeBytesSize(7, this.additionalFields_);
            }
            if (this.semantics_ != null) {
                iComputeEnumSize += CodedOutputStream.computeMessageSize(8, getSemantics());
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
            if (!(obj instanceof Capability)) {
                return super.equals(obj);
            }
            Capability capability = (Capability) obj;
            if (this.type_ != capability.type_ || !getInterface().equals(capability.getInterface()) || !getVersion().equals(capability.getVersion()) || hasProperties() != capability.hasProperties()) {
                return false;
            }
            if ((hasProperties() && !getProperties().equals(capability.getProperties())) || !getInstance().equals(capability.getInstance()) || hasCapabilityResources() != capability.hasCapabilityResources()) {
                return false;
            }
            if ((!hasCapabilityResources() || getCapabilityResources().equals(capability.getCapabilityResources())) && getAdditionalFields().equals(capability.getAdditionalFields()) && hasSemantics() == capability.hasSemantics()) {
                return (!hasSemantics() || getSemantics().equals(capability.getSemantics())) && getUnknownFields().equals(capability.getUnknownFields());
            }
            return false;
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.type_) * 37) + 2) * 53) + getInterface().hashCode()) * 37) + 3) * 53) + getVersion().hashCode();
            if (hasProperties()) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + getProperties().hashCode();
            }
            int iHashCode2 = (((iHashCode * 37) + 5) * 53) + getInstance().hashCode();
            if (hasCapabilityResources()) {
                iHashCode2 = (((iHashCode2 * 37) + 6) * 53) + getCapabilityResources().hashCode();
            }
            int iHashCode3 = (((iHashCode2 * 37) + 7) * 53) + getAdditionalFields().hashCode();
            if (hasSemantics()) {
                iHashCode3 = (((iHashCode3 * 37) + 8) * 53) + getSemantics().hashCode();
            }
            int iHashCode4 = (iHashCode3 * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode4;
            return iHashCode4;
        }

        public static Capability parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Capability parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Capability parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static Capability parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Capability parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static Capability parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Capability parseFrom(InputStream inputStream) throws IOException {
            return (Capability) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Capability parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Capability) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Capability parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Capability) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Capability parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Capability) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Capability parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Capability) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Capability parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Capability) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Capability capability) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(capability);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CapabilityOrBuilder {
            private ByteString additionalFields_;
            private int bitField0_;
            private SingleFieldBuilderV3<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> capabilityResourcesBuilder_;
            private CapabilityResources capabilityResources_;
            private Object instance_;
            private Object interface_;
            private SingleFieldBuilderV3<Properties, Properties.Builder, PropertiesOrBuilder> propertiesBuilder_;
            private Properties properties_;
            private SingleFieldBuilderV3<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> semanticsBuilder_;
            private SemanticsOuterClass.Semantics semantics_;
            private int type_;
            private Object version_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_fieldAccessorTable.ensureFieldAccessorsInitialized(Capability.class, Builder.class);
            }

            private Builder() {
                this.type_ = 0;
                this.interface_ = "";
                this.version_ = "";
                this.instance_ = "";
                this.additionalFields_ = ByteString.EMPTY;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.type_ = 0;
                this.interface_ = "";
                this.version_ = "";
                this.instance_ = "";
                this.additionalFields_ = ByteString.EMPTY;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.type_ = 0;
                this.interface_ = "";
                this.version_ = "";
                this.properties_ = null;
                SingleFieldBuilderV3<Properties, Properties.Builder, PropertiesOrBuilder> singleFieldBuilderV3 = this.propertiesBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.propertiesBuilder_ = null;
                }
                this.instance_ = "";
                this.capabilityResources_ = null;
                SingleFieldBuilderV3<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> singleFieldBuilderV4 = this.capabilityResourcesBuilder_;
                if (singleFieldBuilderV4 != null) {
                    singleFieldBuilderV4.dispose();
                    this.capabilityResourcesBuilder_ = null;
                }
                this.additionalFields_ = ByteString.EMPTY;
                this.semantics_ = null;
                SingleFieldBuilderV3<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> singleFieldBuilderV5 = this.semanticsBuilder_;
                if (singleFieldBuilderV5 != null) {
                    singleFieldBuilderV5.dispose();
                    this.semanticsBuilder_ = null;
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Capability getDefaultInstanceForType() {
                return Capability.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Capability build() {
                Capability capabilityBuildPartial = buildPartial();
                if (capabilityBuildPartial.isInitialized()) {
                    return capabilityBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) capabilityBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Capability buildPartial() {
                Capability capability = new Capability(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(capability);
                }
                onBuilt();
                return capability;
            }

            private void buildPartial0(Capability capability) {
                SemanticsOuterClass.Semantics semantics;
                CapabilityResources capabilityResources;
                Properties properties;
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    capability.type_ = this.type_;
                }
                if ((i & 2) != 0) {
                    capability.interface_ = this.interface_;
                }
                if ((i & 4) != 0) {
                    capability.version_ = this.version_;
                }
                if ((i & 8) != 0) {
                    SingleFieldBuilderV3<Properties, Properties.Builder, PropertiesOrBuilder> singleFieldBuilderV3 = this.propertiesBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        properties = this.properties_;
                    } else {
                        properties = (Properties) singleFieldBuilderV3.build();
                    }
                    capability.properties_ = properties;
                }
                if ((i & 16) != 0) {
                    capability.instance_ = this.instance_;
                }
                if ((i & 32) != 0) {
                    SingleFieldBuilderV3<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> singleFieldBuilderV4 = this.capabilityResourcesBuilder_;
                    if (singleFieldBuilderV4 == null) {
                        capabilityResources = this.capabilityResources_;
                    } else {
                        capabilityResources = (CapabilityResources) singleFieldBuilderV4.build();
                    }
                    capability.capabilityResources_ = capabilityResources;
                }
                if ((i & 64) != 0) {
                    capability.additionalFields_ = this.additionalFields_;
                }
                if ((i & 128) != 0) {
                    SingleFieldBuilderV3<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> singleFieldBuilderV5 = this.semanticsBuilder_;
                    if (singleFieldBuilderV5 == null) {
                        semantics = this.semantics_;
                    } else {
                        semantics = (SemanticsOuterClass.Semantics) singleFieldBuilderV5.build();
                    }
                    capability.semantics_ = semantics;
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
                if (message instanceof Capability) {
                    return mergeFrom((Capability) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Capability capability) {
                if (capability == Capability.getDefaultInstance()) {
                    return this;
                }
                if (capability.type_ != 0) {
                    setTypeValue(capability.getTypeValue());
                }
                if (!capability.getInterface().isEmpty()) {
                    this.interface_ = capability.interface_;
                    this.bitField0_ |= 2;
                    onChanged();
                }
                if (!capability.getVersion().isEmpty()) {
                    this.version_ = capability.version_;
                    this.bitField0_ |= 4;
                    onChanged();
                }
                if (capability.hasProperties()) {
                    mergeProperties(capability.getProperties());
                }
                if (!capability.getInstance().isEmpty()) {
                    this.instance_ = capability.instance_;
                    this.bitField0_ |= 16;
                    onChanged();
                }
                if (capability.hasCapabilityResources()) {
                    mergeCapabilityResources(capability.getCapabilityResources());
                }
                if (capability.getAdditionalFields() != ByteString.EMPTY) {
                    setAdditionalFields(capability.getAdditionalFields());
                }
                if (capability.hasSemantics()) {
                    mergeSemantics(capability.getSemantics());
                }
                mo3460mergeUnknownFields(capability.getUnknownFields());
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
                                    this.interface_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 2;
                                } else if (tag == 26) {
                                    this.version_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 4;
                                } else if (tag == 34) {
                                    codedInputStream.readMessage(getPropertiesFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 8;
                                } else if (tag == 42) {
                                    this.instance_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 16;
                                } else if (tag == 50) {
                                    codedInputStream.readMessage(getCapabilityResourcesFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 32;
                                } else if (tag == 58) {
                                    this.additionalFields_ = codedInputStream.readBytes();
                                    this.bitField0_ |= 64;
                                } else if (tag == 66) {
                                    codedInputStream.readMessage(getSemanticsFieldBuilder().getBuilder(), extensionRegistryLite);
                                    this.bitField0_ |= 128;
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public int getTypeValue() {
                return this.type_;
            }

            public Builder setTypeValue(int i) {
                this.type_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public String getInterface() {
                Object obj = this.interface_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.interface_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public ByteString getInterfaceBytes() {
                Object obj = this.interface_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.interface_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setInterface(String str) {
                str.getClass();
                this.interface_ = str;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearInterface() {
                this.interface_ = Capability.getDefaultInstance().getInterface();
                this.bitField0_ &= -3;
                onChanged();
                return this;
            }

            public Builder setInterfaceBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.interface_ = byteString;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public String getVersion() {
                Object obj = this.version_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.version_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public ByteString getVersionBytes() {
                Object obj = this.version_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.version_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setVersion(String str) {
                str.getClass();
                this.version_ = str;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearVersion() {
                this.version_ = Capability.getDefaultInstance().getVersion();
                this.bitField0_ &= -5;
                onChanged();
                return this;
            }

            public Builder setVersionBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.version_ = byteString;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public boolean hasProperties() {
                return (this.bitField0_ & 8) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public Properties getProperties() {
                SingleFieldBuilderV3<Properties, Properties.Builder, PropertiesOrBuilder> singleFieldBuilderV3 = this.propertiesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    Properties properties = this.properties_;
                    return properties == null ? Properties.getDefaultInstance() : properties;
                }
                return (Properties) singleFieldBuilderV3.getMessage();
            }

            public Builder setProperties(Properties properties) {
                SingleFieldBuilderV3<Properties, Properties.Builder, PropertiesOrBuilder> singleFieldBuilderV3 = this.propertiesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    properties.getClass();
                    this.properties_ = properties;
                } else {
                    singleFieldBuilderV3.setMessage(properties);
                }
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder setProperties(Properties.Builder builder) {
                SingleFieldBuilderV3<Properties, Properties.Builder, PropertiesOrBuilder> singleFieldBuilderV3 = this.propertiesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.properties_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder mergeProperties(Properties properties) {
                Properties properties2;
                SingleFieldBuilderV3<Properties, Properties.Builder, PropertiesOrBuilder> singleFieldBuilderV3 = this.propertiesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 8) != 0 && (properties2 = this.properties_) != null && properties2 != Properties.getDefaultInstance()) {
                        getPropertiesBuilder().mergeFrom(properties);
                    } else {
                        this.properties_ = properties;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(properties);
                }
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder clearProperties() {
                this.bitField0_ &= -9;
                this.properties_ = null;
                SingleFieldBuilderV3<Properties, Properties.Builder, PropertiesOrBuilder> singleFieldBuilderV3 = this.propertiesBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.propertiesBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public Properties.Builder getPropertiesBuilder() {
                this.bitField0_ |= 8;
                onChanged();
                return (Properties.Builder) getPropertiesFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public PropertiesOrBuilder getPropertiesOrBuilder() {
                SingleFieldBuilderV3<Properties, Properties.Builder, PropertiesOrBuilder> singleFieldBuilderV3 = this.propertiesBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (PropertiesOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                Properties properties = this.properties_;
                return properties == null ? Properties.getDefaultInstance() : properties;
            }

            private SingleFieldBuilderV3<Properties, Properties.Builder, PropertiesOrBuilder> getPropertiesFieldBuilder() {
                if (this.propertiesBuilder_ == null) {
                    this.propertiesBuilder_ = new SingleFieldBuilderV3<>(getProperties(), getParentForChildren(), isClean());
                    this.properties_ = null;
                }
                return this.propertiesBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public String getInstance() {
                Object obj = this.instance_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.instance_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public ByteString getInstanceBytes() {
                Object obj = this.instance_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.instance_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setInstance(String str) {
                str.getClass();
                this.instance_ = str;
                this.bitField0_ |= 16;
                onChanged();
                return this;
            }

            public Builder clearInstance() {
                this.instance_ = Capability.getDefaultInstance().getInstance();
                this.bitField0_ &= -17;
                onChanged();
                return this;
            }

            public Builder setInstanceBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.instance_ = byteString;
                this.bitField0_ |= 16;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public boolean hasCapabilityResources() {
                return (this.bitField0_ & 32) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public CapabilityResources getCapabilityResources() {
                SingleFieldBuilderV3<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> singleFieldBuilderV3 = this.capabilityResourcesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    CapabilityResources capabilityResources = this.capabilityResources_;
                    return capabilityResources == null ? CapabilityResources.getDefaultInstance() : capabilityResources;
                }
                return (CapabilityResources) singleFieldBuilderV3.getMessage();
            }

            public Builder setCapabilityResources(CapabilityResources capabilityResources) {
                SingleFieldBuilderV3<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> singleFieldBuilderV3 = this.capabilityResourcesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    capabilityResources.getClass();
                    this.capabilityResources_ = capabilityResources;
                } else {
                    singleFieldBuilderV3.setMessage(capabilityResources);
                }
                this.bitField0_ |= 32;
                onChanged();
                return this;
            }

            public Builder setCapabilityResources(CapabilityResources.Builder builder) {
                SingleFieldBuilderV3<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> singleFieldBuilderV3 = this.capabilityResourcesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.capabilityResources_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 32;
                onChanged();
                return this;
            }

            public Builder mergeCapabilityResources(CapabilityResources capabilityResources) {
                CapabilityResources capabilityResources2;
                SingleFieldBuilderV3<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> singleFieldBuilderV3 = this.capabilityResourcesBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 32) != 0 && (capabilityResources2 = this.capabilityResources_) != null && capabilityResources2 != CapabilityResources.getDefaultInstance()) {
                        getCapabilityResourcesBuilder().mergeFrom(capabilityResources);
                    } else {
                        this.capabilityResources_ = capabilityResources;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(capabilityResources);
                }
                this.bitField0_ |= 32;
                onChanged();
                return this;
            }

            public Builder clearCapabilityResources() {
                this.bitField0_ &= -33;
                this.capabilityResources_ = null;
                SingleFieldBuilderV3<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> singleFieldBuilderV3 = this.capabilityResourcesBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.capabilityResourcesBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public CapabilityResources.Builder getCapabilityResourcesBuilder() {
                this.bitField0_ |= 32;
                onChanged();
                return (CapabilityResources.Builder) getCapabilityResourcesFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public CapabilityResourcesOrBuilder getCapabilityResourcesOrBuilder() {
                SingleFieldBuilderV3<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> singleFieldBuilderV3 = this.capabilityResourcesBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (CapabilityResourcesOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                CapabilityResources capabilityResources = this.capabilityResources_;
                return capabilityResources == null ? CapabilityResources.getDefaultInstance() : capabilityResources;
            }

            private SingleFieldBuilderV3<CapabilityResources, CapabilityResources.Builder, CapabilityResourcesOrBuilder> getCapabilityResourcesFieldBuilder() {
                if (this.capabilityResourcesBuilder_ == null) {
                    this.capabilityResourcesBuilder_ = new SingleFieldBuilderV3<>(getCapabilityResources(), getParentForChildren(), isClean());
                    this.capabilityResources_ = null;
                }
                return this.capabilityResourcesBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public ByteString getAdditionalFields() {
                return this.additionalFields_;
            }

            public Builder setAdditionalFields(ByteString byteString) {
                byteString.getClass();
                this.additionalFields_ = byteString;
                this.bitField0_ |= 64;
                onChanged();
                return this;
            }

            public Builder clearAdditionalFields() {
                this.bitField0_ &= -65;
                this.additionalFields_ = Capability.getDefaultInstance().getAdditionalFields();
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public boolean hasSemantics() {
                return (this.bitField0_ & 128) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public SemanticsOuterClass.Semantics getSemantics() {
                SingleFieldBuilderV3<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> singleFieldBuilderV3 = this.semanticsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    SemanticsOuterClass.Semantics semantics = this.semantics_;
                    return semantics == null ? SemanticsOuterClass.Semantics.getDefaultInstance() : semantics;
                }
                return (SemanticsOuterClass.Semantics) singleFieldBuilderV3.getMessage();
            }

            public Builder setSemantics(SemanticsOuterClass.Semantics semantics) {
                SingleFieldBuilderV3<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> singleFieldBuilderV3 = this.semanticsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    semantics.getClass();
                    this.semantics_ = semantics;
                } else {
                    singleFieldBuilderV3.setMessage(semantics);
                }
                this.bitField0_ |= 128;
                onChanged();
                return this;
            }

            public Builder setSemantics(SemanticsOuterClass.Semantics.Builder builder) {
                SingleFieldBuilderV3<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> singleFieldBuilderV3 = this.semanticsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.semantics_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 128;
                onChanged();
                return this;
            }

            public Builder mergeSemantics(SemanticsOuterClass.Semantics semantics) {
                SemanticsOuterClass.Semantics semantics2;
                SingleFieldBuilderV3<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> singleFieldBuilderV3 = this.semanticsBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 128) != 0 && (semantics2 = this.semantics_) != null && semantics2 != SemanticsOuterClass.Semantics.getDefaultInstance()) {
                        getSemanticsBuilder().mergeFrom(semantics);
                    } else {
                        this.semantics_ = semantics;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(semantics);
                }
                this.bitField0_ |= 128;
                onChanged();
                return this;
            }

            public Builder clearSemantics() {
                this.bitField0_ &= -129;
                this.semantics_ = null;
                SingleFieldBuilderV3<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> singleFieldBuilderV3 = this.semanticsBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.semanticsBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public SemanticsOuterClass.Semantics.Builder getSemanticsBuilder() {
                this.bitField0_ |= 128;
                onChanged();
                return (SemanticsOuterClass.Semantics.Builder) getSemanticsFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityOrBuilder
            public SemanticsOuterClass.SemanticsOrBuilder getSemanticsOrBuilder() {
                SingleFieldBuilderV3<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> singleFieldBuilderV3 = this.semanticsBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (SemanticsOuterClass.SemanticsOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                SemanticsOuterClass.Semantics semantics = this.semantics_;
                return semantics == null ? SemanticsOuterClass.Semantics.getDefaultInstance() : semantics;
            }

            private SingleFieldBuilderV3<SemanticsOuterClass.Semantics, SemanticsOuterClass.Semantics.Builder, SemanticsOuterClass.SemanticsOrBuilder> getSemanticsFieldBuilder() {
                if (this.semanticsBuilder_ == null) {
                    this.semanticsBuilder_ = new SingleFieldBuilderV3<>(getSemantics(), getParentForChildren(), isClean());
                    this.semantics_ = null;
                }
                return this.semanticsBuilder_;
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

        public static Capability getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Capability> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<Capability> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public Capability getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class Properties extends GeneratedMessageV3 implements PropertiesOrBuilder {
        public static final int NONCONTROLLABLE_FIELD_NUMBER = 4;
        public static final int PROACTIVELYREPORTED_FIELD_NUMBER = 2;
        public static final int RETRIEVABLE_FIELD_NUMBER = 3;
        public static final int SUPPORTED_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private boolean nonControllable_;
        private boolean proactivelyReported_;
        private boolean retrievable_;
        private List<SupportedProperty> supported_;
        private static final Properties DEFAULT_INSTANCE = new Properties();
        private static final Parser<Properties> PARSER = new AbstractParser<Properties>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.Properties.1
            @Override // com.google.protobuf.Parser
            public Properties parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Properties.newBuilder();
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

        private Properties(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.proactivelyReported_ = false;
            this.retrievable_ = false;
            this.nonControllable_ = false;
            this.memoizedIsInitialized = (byte) -1;
        }

        private Properties() {
            this.proactivelyReported_ = false;
            this.retrievable_ = false;
            this.nonControllable_ = false;
            this.memoizedIsInitialized = (byte) -1;
            this.supported_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Properties();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_fieldAccessorTable.ensureFieldAccessorsInitialized(Properties.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public List<SupportedProperty> getSupportedList() {
            return this.supported_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public List<? extends SupportedPropertyOrBuilder> getSupportedOrBuilderList() {
            return this.supported_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public int getSupportedCount() {
            return this.supported_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public SupportedProperty getSupported(int i) {
            return this.supported_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public SupportedPropertyOrBuilder getSupportedOrBuilder(int i) {
            return this.supported_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public boolean getProactivelyReported() {
            return this.proactivelyReported_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public boolean getRetrievable() {
            return this.retrievable_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
        public boolean getNonControllable() {
            return this.nonControllable_;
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
            for (int i = 0; i < this.supported_.size(); i++) {
                codedOutputStream.writeMessage(1, this.supported_.get(i));
            }
            boolean z = this.proactivelyReported_;
            if (z) {
                codedOutputStream.writeBool(2, z);
            }
            boolean z2 = this.retrievable_;
            if (z2) {
                codedOutputStream.writeBool(3, z2);
            }
            boolean z3 = this.nonControllable_;
            if (z3) {
                codedOutputStream.writeBool(4, z3);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeBoolSize = 0;
            for (int i2 = 0; i2 < this.supported_.size(); i2++) {
                iComputeBoolSize += CodedOutputStream.computeMessageSize(1, this.supported_.get(i2));
            }
            boolean z = this.proactivelyReported_;
            if (z) {
                iComputeBoolSize += CodedOutputStream.computeBoolSize(2, z);
            }
            boolean z2 = this.retrievable_;
            if (z2) {
                iComputeBoolSize += CodedOutputStream.computeBoolSize(3, z2);
            }
            boolean z3 = this.nonControllable_;
            if (z3) {
                iComputeBoolSize += CodedOutputStream.computeBoolSize(4, z3);
            }
            int serializedSize = iComputeBoolSize + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Properties)) {
                return super.equals(obj);
            }
            Properties properties = (Properties) obj;
            return getSupportedList().equals(properties.getSupportedList()) && getProactivelyReported() == properties.getProactivelyReported() && getRetrievable() == properties.getRetrievable() && getNonControllable() == properties.getNonControllable() && getUnknownFields().equals(properties.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getSupportedCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getSupportedList().hashCode();
            }
            int iHashBoolean = (((((((((((((iHashCode * 37) + 2) * 53) + Internal.hashBoolean(getProactivelyReported())) * 37) + 3) * 53) + Internal.hashBoolean(getRetrievable())) * 37) + 4) * 53) + Internal.hashBoolean(getNonControllable())) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashBoolean;
            return iHashBoolean;
        }

        public static Properties parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Properties parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Properties parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static Properties parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Properties parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static Properties parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Properties parseFrom(InputStream inputStream) throws IOException {
            return (Properties) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Properties parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Properties) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Properties parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Properties) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Properties parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Properties) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Properties parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Properties) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Properties parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Properties) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Properties properties) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(properties);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements PropertiesOrBuilder {
            private int bitField0_;
            private boolean nonControllable_;
            private boolean proactivelyReported_;
            private boolean retrievable_;
            private RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> supportedBuilder_;
            private List<SupportedProperty> supported_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_fieldAccessorTable.ensureFieldAccessorsInitialized(Properties.class, Builder.class);
            }

            private Builder() {
                this.supported_ = Collections.EMPTY_LIST;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.supported_ = Collections.EMPTY_LIST;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.supported_ = Collections.EMPTY_LIST;
                } else {
                    this.supported_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -2;
                this.proactivelyReported_ = false;
                this.retrievable_ = false;
                this.nonControllable_ = false;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Properties getDefaultInstanceForType() {
                return Properties.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Properties build() {
                Properties propertiesBuildPartial = buildPartial();
                if (propertiesBuildPartial.isInitialized()) {
                    return propertiesBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) propertiesBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Properties buildPartial() {
                Properties properties = new Properties(this);
                buildPartialRepeatedFields(properties);
                if (this.bitField0_ != 0) {
                    buildPartial0(properties);
                }
                onBuilt();
                return properties;
            }

            private void buildPartialRepeatedFields(Properties properties) {
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    properties.supported_ = repeatedFieldBuilderV3.build();
                    return;
                }
                if ((this.bitField0_ & 1) != 0) {
                    this.supported_ = Collections.unmodifiableList(this.supported_);
                    this.bitField0_ &= -2;
                }
                properties.supported_ = this.supported_;
            }

            private void buildPartial0(Properties properties) {
                int i = this.bitField0_;
                if ((i & 2) != 0) {
                    properties.proactivelyReported_ = this.proactivelyReported_;
                }
                if ((i & 4) != 0) {
                    properties.retrievable_ = this.retrievable_;
                }
                if ((i & 8) != 0) {
                    properties.nonControllable_ = this.nonControllable_;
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
                if (message instanceof Properties) {
                    return mergeFrom((Properties) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Properties properties) {
                if (properties == Properties.getDefaultInstance()) {
                    return this;
                }
                if (this.supportedBuilder_ == null) {
                    if (!properties.supported_.isEmpty()) {
                        if (this.supported_.isEmpty()) {
                            this.supported_ = properties.supported_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureSupportedIsMutable();
                            this.supported_.addAll(properties.supported_);
                        }
                        onChanged();
                    }
                } else if (!properties.supported_.isEmpty()) {
                    if (!this.supportedBuilder_.isEmpty()) {
                        this.supportedBuilder_.addAllMessages(properties.supported_);
                    } else {
                        this.supportedBuilder_.dispose();
                        this.supportedBuilder_ = null;
                        this.supported_ = properties.supported_;
                        this.bitField0_ &= -2;
                        this.supportedBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getSupportedFieldBuilder() : null;
                    }
                }
                if (properties.getProactivelyReported()) {
                    setProactivelyReported(properties.getProactivelyReported());
                }
                if (properties.getRetrievable()) {
                    setRetrievable(properties.getRetrievable());
                }
                if (properties.getNonControllable()) {
                    setNonControllable(properties.getNonControllable());
                }
                mo3460mergeUnknownFields(properties.getUnknownFields());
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
                                    SupportedProperty supportedProperty = (SupportedProperty) codedInputStream.readMessage(SupportedProperty.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureSupportedIsMutable();
                                        this.supported_.add(supportedProperty);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(supportedProperty);
                                    }
                                } else if (tag == 16) {
                                    this.proactivelyReported_ = codedInputStream.readBool();
                                    this.bitField0_ |= 2;
                                } else if (tag == 24) {
                                    this.retrievable_ = codedInputStream.readBool();
                                    this.bitField0_ |= 4;
                                } else if (tag == 32) {
                                    this.nonControllable_ = codedInputStream.readBool();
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

            private void ensureSupportedIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.supported_ = new ArrayList(this.supported_);
                    this.bitField0_ |= 1;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public List<SupportedProperty> getSupportedList() {
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.supported_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public int getSupportedCount() {
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.supported_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public SupportedProperty getSupported(int i) {
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.supported_.get(i);
                }
                return (SupportedProperty) repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setSupported(int i, SupportedProperty supportedProperty) {
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    supportedProperty.getClass();
                    ensureSupportedIsMutable();
                    this.supported_.set(i, supportedProperty);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, supportedProperty);
                return this;
            }

            public Builder setSupported(int i, SupportedProperty.Builder builder) {
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSupportedIsMutable();
                    this.supported_.set(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.build());
                return this;
            }

            public Builder addSupported(SupportedProperty supportedProperty) {
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    supportedProperty.getClass();
                    ensureSupportedIsMutable();
                    this.supported_.add(supportedProperty);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(supportedProperty);
                return this;
            }

            public Builder addSupported(int i, SupportedProperty supportedProperty) {
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    supportedProperty.getClass();
                    ensureSupportedIsMutable();
                    this.supported_.add(i, supportedProperty);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, supportedProperty);
                return this;
            }

            public Builder addSupported(SupportedProperty.Builder builder) {
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSupportedIsMutable();
                    this.supported_.add(builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.build());
                return this;
            }

            public Builder addSupported(int i, SupportedProperty.Builder builder) {
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSupportedIsMutable();
                    this.supported_.add(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.build());
                return this;
            }

            public Builder addAllSupported(Iterable<? extends SupportedProperty> iterable) {
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSupportedIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.supported_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearSupported() {
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.supported_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeSupported(int i) {
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureSupportedIsMutable();
                    this.supported_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public SupportedProperty.Builder getSupportedBuilder(int i) {
                return (SupportedProperty.Builder) getSupportedFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public SupportedPropertyOrBuilder getSupportedOrBuilder(int i) {
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.supported_.get(i);
                }
                return (SupportedPropertyOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public List<? extends SupportedPropertyOrBuilder> getSupportedOrBuilderList() {
                RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> repeatedFieldBuilderV3 = this.supportedBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.supported_);
            }

            public SupportedProperty.Builder addSupportedBuilder() {
                return (SupportedProperty.Builder) getSupportedFieldBuilder().addBuilder(SupportedProperty.getDefaultInstance());
            }

            public SupportedProperty.Builder addSupportedBuilder(int i) {
                return (SupportedProperty.Builder) getSupportedFieldBuilder().addBuilder(i, SupportedProperty.getDefaultInstance());
            }

            public List<SupportedProperty.Builder> getSupportedBuilderList() {
                return getSupportedFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<SupportedProperty, SupportedProperty.Builder, SupportedPropertyOrBuilder> getSupportedFieldBuilder() {
                if (this.supportedBuilder_ == null) {
                    this.supportedBuilder_ = new RepeatedFieldBuilderV3<>(this.supported_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.supported_ = null;
                }
                return this.supportedBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public boolean getProactivelyReported() {
                return this.proactivelyReported_;
            }

            public Builder setProactivelyReported(boolean z) {
                this.proactivelyReported_ = z;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearProactivelyReported() {
                this.bitField0_ &= -3;
                this.proactivelyReported_ = false;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public boolean getRetrievable() {
                return this.retrievable_;
            }

            public Builder setRetrievable(boolean z) {
                this.retrievable_ = z;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearRetrievable() {
                this.bitField0_ &= -5;
                this.retrievable_ = false;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.PropertiesOrBuilder
            public boolean getNonControllable() {
                return this.nonControllable_;
            }

            public Builder setNonControllable(boolean z) {
                this.nonControllable_ = z;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder clearNonControllable() {
                this.bitField0_ &= -9;
                this.nonControllable_ = false;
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

        public static Properties getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Properties> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<Properties> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public Properties getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class SupportedProperty extends GeneratedMessageV3 implements SupportedPropertyOrBuilder {
        public static final int NAME_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private volatile Object name_;
        private static final SupportedProperty DEFAULT_INSTANCE = new SupportedProperty();
        private static final Parser<SupportedProperty> PARSER = new AbstractParser<SupportedProperty>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.SupportedProperty.1
            @Override // com.google.protobuf.Parser
            public SupportedProperty parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = SupportedProperty.newBuilder();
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

        private SupportedProperty(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.name_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        private SupportedProperty() {
            this.name_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.name_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new SupportedProperty();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_fieldAccessorTable.ensureFieldAccessorsInitialized(SupportedProperty.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.SupportedPropertyOrBuilder
        public String getName() {
            Object obj = this.name_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.name_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.SupportedPropertyOrBuilder
        public ByteString getNameBytes() {
            Object obj = this.name_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.name_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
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
            if (!GeneratedMessageV3.isStringEmpty(this.name_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 1, this.name_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeStringSize = (!GeneratedMessageV3.isStringEmpty(this.name_) ? GeneratedMessageV3.computeStringSize(1, this.name_) : 0) + getUnknownFields().getSerializedSize();
            this.memoizedSize = iComputeStringSize;
            return iComputeStringSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SupportedProperty)) {
                return super.equals(obj);
            }
            SupportedProperty supportedProperty = (SupportedProperty) obj;
            return getName().equals(supportedProperty.getName()) && getUnknownFields().equals(supportedProperty.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + getName().hashCode()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static SupportedProperty parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static SupportedProperty parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static SupportedProperty parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static SupportedProperty parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static SupportedProperty parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static SupportedProperty parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static SupportedProperty parseFrom(InputStream inputStream) throws IOException {
            return (SupportedProperty) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static SupportedProperty parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SupportedProperty) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SupportedProperty parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SupportedProperty) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static SupportedProperty parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SupportedProperty) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static SupportedProperty parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SupportedProperty) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static SupportedProperty parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SupportedProperty) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(SupportedProperty supportedProperty) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(supportedProperty);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SupportedPropertyOrBuilder {
            private int bitField0_;
            private Object name_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_fieldAccessorTable.ensureFieldAccessorsInitialized(SupportedProperty.class, Builder.class);
            }

            private Builder() {
                this.name_ = "";
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.name_ = "";
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.name_ = "";
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public SupportedProperty getDefaultInstanceForType() {
                return SupportedProperty.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public SupportedProperty build() {
                SupportedProperty supportedPropertyBuildPartial = buildPartial();
                if (supportedPropertyBuildPartial.isInitialized()) {
                    return supportedPropertyBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) supportedPropertyBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public SupportedProperty buildPartial() {
                SupportedProperty supportedProperty = new SupportedProperty(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(supportedProperty);
                }
                onBuilt();
                return supportedProperty;
            }

            private void buildPartial0(SupportedProperty supportedProperty) {
                if ((this.bitField0_ & 1) != 0) {
                    supportedProperty.name_ = this.name_;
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
                if (message instanceof SupportedProperty) {
                    return mergeFrom((SupportedProperty) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(SupportedProperty supportedProperty) {
                if (supportedProperty == SupportedProperty.getDefaultInstance()) {
                    return this;
                }
                if (!supportedProperty.getName().isEmpty()) {
                    this.name_ = supportedProperty.name_;
                    this.bitField0_ |= 1;
                    onChanged();
                }
                mo3460mergeUnknownFields(supportedProperty.getUnknownFields());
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
                                    this.name_ = codedInputStream.readStringRequireUtf8();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.SupportedPropertyOrBuilder
            public String getName() {
                Object obj = this.name_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.name_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.SupportedPropertyOrBuilder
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
                this.name_ = SupportedProperty.getDefaultInstance().getName();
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

        public static SupportedProperty getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<SupportedProperty> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<SupportedProperty> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public SupportedProperty getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class CapabilityResources extends GeneratedMessageV3 implements CapabilityResourcesOrBuilder {
        public static final int FRIENDLYNAMES_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private List<Resources.Label> friendlyNames_;
        private byte memoizedIsInitialized;
        private static final CapabilityResources DEFAULT_INSTANCE = new CapabilityResources();
        private static final Parser<CapabilityResources> PARSER = new AbstractParser<CapabilityResources>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResources.1
            @Override // com.google.protobuf.Parser
            public CapabilityResources parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = CapabilityResources.newBuilder();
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

        private CapabilityResources(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private CapabilityResources() {
            this.memoizedIsInitialized = (byte) -1;
            this.friendlyNames_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new CapabilityResources();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_fieldAccessorTable.ensureFieldAccessorsInitialized(CapabilityResources.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
        public List<Resources.Label> getFriendlyNamesList() {
            return this.friendlyNames_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
        public List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList() {
            return this.friendlyNames_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
        public int getFriendlyNamesCount() {
            return this.friendlyNames_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
        public Resources.Label getFriendlyNames(int i) {
            return this.friendlyNames_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
        public Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i) {
            return this.friendlyNames_.get(i);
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
            for (int i = 0; i < this.friendlyNames_.size(); i++) {
                codedOutputStream.writeMessage(1, this.friendlyNames_.get(i));
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (int i2 = 0; i2 < this.friendlyNames_.size(); i2++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.friendlyNames_.get(i2));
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
            if (!(obj instanceof CapabilityResources)) {
                return super.equals(obj);
            }
            CapabilityResources capabilityResources = (CapabilityResources) obj;
            return getFriendlyNamesList().equals(capabilityResources.getFriendlyNamesList()) && getUnknownFields().equals(capabilityResources.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getFriendlyNamesCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getFriendlyNamesList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static CapabilityResources parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static CapabilityResources parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static CapabilityResources parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static CapabilityResources parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static CapabilityResources parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static CapabilityResources parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static CapabilityResources parseFrom(InputStream inputStream) throws IOException {
            return (CapabilityResources) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static CapabilityResources parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CapabilityResources) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CapabilityResources parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CapabilityResources) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static CapabilityResources parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CapabilityResources) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static CapabilityResources parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CapabilityResources) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static CapabilityResources parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CapabilityResources) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(CapabilityResources capabilityResources) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(capabilityResources);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CapabilityResourcesOrBuilder {
            private int bitField0_;
            private RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> friendlyNamesBuilder_;
            private List<Resources.Label> friendlyNames_;

            private void buildPartial0(CapabilityResources capabilityResources) {
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_fieldAccessorTable.ensureFieldAccessorsInitialized(CapabilityResources.class, Builder.class);
            }

            private Builder() {
                this.friendlyNames_ = Collections.EMPTY_LIST;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.friendlyNames_ = Collections.EMPTY_LIST;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.friendlyNames_ = Collections.EMPTY_LIST;
                } else {
                    this.friendlyNames_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -2;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public CapabilityResources getDefaultInstanceForType() {
                return CapabilityResources.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public CapabilityResources build() {
                CapabilityResources capabilityResourcesBuildPartial = buildPartial();
                if (capabilityResourcesBuildPartial.isInitialized()) {
                    return capabilityResourcesBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) capabilityResourcesBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public CapabilityResources buildPartial() {
                CapabilityResources capabilityResources = new CapabilityResources(this);
                buildPartialRepeatedFields(capabilityResources);
                if (this.bitField0_ != 0) {
                    buildPartial0(capabilityResources);
                }
                onBuilt();
                return capabilityResources;
            }

            private void buildPartialRepeatedFields(CapabilityResources capabilityResources) {
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    capabilityResources.friendlyNames_ = repeatedFieldBuilderV3.build();
                    return;
                }
                if ((this.bitField0_ & 1) != 0) {
                    this.friendlyNames_ = Collections.unmodifiableList(this.friendlyNames_);
                    this.bitField0_ &= -2;
                }
                capabilityResources.friendlyNames_ = this.friendlyNames_;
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
                if (message instanceof CapabilityResources) {
                    return mergeFrom((CapabilityResources) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(CapabilityResources capabilityResources) {
                if (capabilityResources == CapabilityResources.getDefaultInstance()) {
                    return this;
                }
                if (this.friendlyNamesBuilder_ == null) {
                    if (!capabilityResources.friendlyNames_.isEmpty()) {
                        if (this.friendlyNames_.isEmpty()) {
                            this.friendlyNames_ = capabilityResources.friendlyNames_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureFriendlyNamesIsMutable();
                            this.friendlyNames_.addAll(capabilityResources.friendlyNames_);
                        }
                        onChanged();
                    }
                } else if (!capabilityResources.friendlyNames_.isEmpty()) {
                    if (!this.friendlyNamesBuilder_.isEmpty()) {
                        this.friendlyNamesBuilder_.addAllMessages(capabilityResources.friendlyNames_);
                    } else {
                        this.friendlyNamesBuilder_.dispose();
                        this.friendlyNamesBuilder_ = null;
                        this.friendlyNames_ = capabilityResources.friendlyNames_;
                        this.bitField0_ &= -2;
                        this.friendlyNamesBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getFriendlyNamesFieldBuilder() : null;
                    }
                }
                mo3460mergeUnknownFields(capabilityResources.getUnknownFields());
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
                                    Resources.Label label = (Resources.Label) codedInputStream.readMessage(Resources.Label.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureFriendlyNamesIsMutable();
                                        this.friendlyNames_.add(label);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(label);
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

            private void ensureFriendlyNamesIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.friendlyNames_ = new ArrayList(this.friendlyNames_);
                    this.bitField0_ |= 1;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
            public List<Resources.Label> getFriendlyNamesList() {
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.friendlyNames_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
            public int getFriendlyNamesCount() {
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.friendlyNames_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
            public Resources.Label getFriendlyNames(int i) {
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.friendlyNames_.get(i);
                }
                return (Resources.Label) repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setFriendlyNames(int i, Resources.Label label) {
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    label.getClass();
                    ensureFriendlyNamesIsMutable();
                    this.friendlyNames_.set(i, label);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, label);
                return this;
            }

            public Builder setFriendlyNames(int i, Resources.Label.Builder builder) {
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureFriendlyNamesIsMutable();
                    this.friendlyNames_.set(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.build());
                return this;
            }

            public Builder addFriendlyNames(Resources.Label label) {
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    label.getClass();
                    ensureFriendlyNamesIsMutable();
                    this.friendlyNames_.add(label);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(label);
                return this;
            }

            public Builder addFriendlyNames(int i, Resources.Label label) {
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    label.getClass();
                    ensureFriendlyNamesIsMutable();
                    this.friendlyNames_.add(i, label);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, label);
                return this;
            }

            public Builder addFriendlyNames(Resources.Label.Builder builder) {
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureFriendlyNamesIsMutable();
                    this.friendlyNames_.add(builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.build());
                return this;
            }

            public Builder addFriendlyNames(int i, Resources.Label.Builder builder) {
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureFriendlyNamesIsMutable();
                    this.friendlyNames_.add(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.build());
                return this;
            }

            public Builder addAllFriendlyNames(Iterable<? extends Resources.Label> iterable) {
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureFriendlyNamesIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.friendlyNames_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearFriendlyNames() {
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.friendlyNames_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeFriendlyNames(int i) {
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureFriendlyNamesIsMutable();
                    this.friendlyNames_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public Resources.Label.Builder getFriendlyNamesBuilder(int i) {
                return (Resources.Label.Builder) getFriendlyNamesFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
            public Resources.LabelOrBuilder getFriendlyNamesOrBuilder(int i) {
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.friendlyNames_.get(i);
                }
                return (Resources.LabelOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.CapabilityResourcesOrBuilder
            public List<? extends Resources.LabelOrBuilder> getFriendlyNamesOrBuilderList() {
                RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> repeatedFieldBuilderV3 = this.friendlyNamesBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.friendlyNames_);
            }

            public Resources.Label.Builder addFriendlyNamesBuilder() {
                return (Resources.Label.Builder) getFriendlyNamesFieldBuilder().addBuilder(Resources.Label.getDefaultInstance());
            }

            public Resources.Label.Builder addFriendlyNamesBuilder(int i) {
                return (Resources.Label.Builder) getFriendlyNamesFieldBuilder().addBuilder(i, Resources.Label.getDefaultInstance());
            }

            public List<Resources.Label.Builder> getFriendlyNamesBuilderList() {
                return getFriendlyNamesFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<Resources.Label, Resources.Label.Builder, Resources.LabelOrBuilder> getFriendlyNamesFieldBuilder() {
                if (this.friendlyNamesBuilder_ == null) {
                    this.friendlyNamesBuilder_ = new RepeatedFieldBuilderV3<>(this.friendlyNames_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.friendlyNames_ = null;
                }
                return this.friendlyNamesBuilder_;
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

        public static CapabilityResources getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<CapabilityResources> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<CapabilityResources> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public CapabilityResources getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class Connection extends GeneratedMessageV3 implements ConnectionOrBuilder {
        public static final int HOMEID_FIELD_NUMBER = 3;
        public static final int MACADDRESS_FIELD_NUMBER = 2;
        public static final int NODEID_FIELD_NUMBER = 4;
        public static final int TYPE_FIELD_NUMBER = 1;
        public static final int VALUE_FIELD_NUMBER = 5;
        private static final long serialVersionUID = 0;
        private volatile Object homeId_;
        private volatile Object macAddress_;
        private byte memoizedIsInitialized;
        private volatile Object nodeId_;
        private int type_;
        private volatile Object value_;
        private static final Connection DEFAULT_INSTANCE = new Connection();
        private static final Parser<Connection> PARSER = new AbstractParser<Connection>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.Connection.1
            @Override // com.google.protobuf.Parser
            public Connection parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Connection.newBuilder();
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

        private Connection(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.type_ = 0;
            this.macAddress_ = "";
            this.homeId_ = "";
            this.nodeId_ = "";
            this.value_ = "";
            this.memoizedIsInitialized = (byte) -1;
        }

        private Connection() {
            this.type_ = 0;
            this.macAddress_ = "";
            this.homeId_ = "";
            this.nodeId_ = "";
            this.value_ = "";
            this.memoizedIsInitialized = (byte) -1;
            this.type_ = 0;
            this.macAddress_ = "";
            this.homeId_ = "";
            this.nodeId_ = "";
            this.value_ = "";
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Connection();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_fieldAccessorTable.ensureFieldAccessorsInitialized(Connection.class, Builder.class);
        }

        public enum Type implements Internal.EnumLite {
            INVALID_ENUM_VALUE(0),
            TCP_IP(1),
            ZIGBEE(2),
            ZWAVE(3),
            UNKNOWN(4),
            BLUETOOTH(5),
            USB(6),
            UNRECOGNIZED(-1);

            public static final int BLUETOOTH_VALUE = 5;
            public static final int INVALID_ENUM_VALUE_VALUE = 0;
            public static final int TCP_IP_VALUE = 1;
            public static final int UNKNOWN_VALUE = 4;
            public static final int USB_VALUE = 6;
            public static final int ZIGBEE_VALUE = 2;
            public static final int ZWAVE_VALUE = 3;
            private final int value;
            private static final Internal.EnumLiteMap<Type> internalValueMap = new Internal.EnumLiteMap<Type>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.Connection.Type.1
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
                switch (i) {
                    case 0:
                        return INVALID_ENUM_VALUE;
                    case 1:
                        return TCP_IP;
                    case 2:
                        return ZIGBEE;
                    case 3:
                        return ZWAVE;
                    case 4:
                        return UNKNOWN;
                    case 5:
                        return BLUETOOTH;
                    case 6:
                        return USB;
                    default:
                        return null;
                }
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
                return Connection.getDescriptor().getEnumTypes().get(0);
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

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public int getTypeValue() {
            return this.type_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public Type getType() {
            Type typeForNumber = Type.forNumber(this.type_);
            return typeForNumber == null ? Type.UNRECOGNIZED : typeForNumber;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public String getMacAddress() {
            Object obj = this.macAddress_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.macAddress_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public ByteString getMacAddressBytes() {
            Object obj = this.macAddress_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.macAddress_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public String getHomeId() {
            Object obj = this.homeId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.homeId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public ByteString getHomeIdBytes() {
            Object obj = this.homeId_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.homeId_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public String getNodeId() {
            Object obj = this.nodeId_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.nodeId_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public ByteString getNodeIdBytes() {
            Object obj = this.nodeId_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.nodeId_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public String getValue() {
            Object obj = this.value_;
            if (obj instanceof String) {
                return (String) obj;
            }
            String stringUtf8 = ((ByteString) obj).toStringUtf8();
            this.value_ = stringUtf8;
            return stringUtf8;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
        public ByteString getValueBytes() {
            Object obj = this.value_;
            if (obj instanceof String) {
                ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                this.value_ = byteStringCopyFromUtf8;
                return byteStringCopyFromUtf8;
            }
            return (ByteString) obj;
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
            if (this.type_ != Type.INVALID_ENUM_VALUE.getNumber()) {
                codedOutputStream.writeEnum(1, this.type_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.macAddress_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 2, this.macAddress_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.homeId_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 3, this.homeId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.nodeId_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 4, this.nodeId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.value_)) {
                GeneratedMessageV3.writeString(codedOutputStream, 5, this.value_);
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeEnumSize = this.type_ != Type.INVALID_ENUM_VALUE.getNumber() ? CodedOutputStream.computeEnumSize(1, this.type_) : 0;
            if (!GeneratedMessageV3.isStringEmpty(this.macAddress_)) {
                iComputeEnumSize += GeneratedMessageV3.computeStringSize(2, this.macAddress_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.homeId_)) {
                iComputeEnumSize += GeneratedMessageV3.computeStringSize(3, this.homeId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.nodeId_)) {
                iComputeEnumSize += GeneratedMessageV3.computeStringSize(4, this.nodeId_);
            }
            if (!GeneratedMessageV3.isStringEmpty(this.value_)) {
                iComputeEnumSize += GeneratedMessageV3.computeStringSize(5, this.value_);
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
            if (!(obj instanceof Connection)) {
                return super.equals(obj);
            }
            Connection connection = (Connection) obj;
            return this.type_ == connection.type_ && getMacAddress().equals(connection.getMacAddress()) && getHomeId().equals(connection.getHomeId()) && getNodeId().equals(connection.getNodeId()) && getValue().equals(connection.getValue()) && getUnknownFields().equals(connection.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = ((((((((((((((((((((((779 + getDescriptor().hashCode()) * 37) + 1) * 53) + this.type_) * 37) + 2) * 53) + getMacAddress().hashCode()) * 37) + 3) * 53) + getHomeId().hashCode()) * 37) + 4) * 53) + getNodeId().hashCode()) * 37) + 5) * 53) + getValue().hashCode()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode;
            return iHashCode;
        }

        public static Connection parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Connection parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Connection parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static Connection parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Connection parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static Connection parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Connection parseFrom(InputStream inputStream) throws IOException {
            return (Connection) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Connection parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Connection) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Connection parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Connection) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Connection parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Connection) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Connection parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Connection) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Connection parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Connection) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Connection connection) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(connection);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ConnectionOrBuilder {
            private int bitField0_;
            private Object homeId_;
            private Object macAddress_;
            private Object nodeId_;
            private int type_;
            private Object value_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_fieldAccessorTable.ensureFieldAccessorsInitialized(Connection.class, Builder.class);
            }

            private Builder() {
                this.type_ = 0;
                this.macAddress_ = "";
                this.homeId_ = "";
                this.nodeId_ = "";
                this.value_ = "";
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.type_ = 0;
                this.macAddress_ = "";
                this.homeId_ = "";
                this.nodeId_ = "";
                this.value_ = "";
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                this.type_ = 0;
                this.macAddress_ = "";
                this.homeId_ = "";
                this.nodeId_ = "";
                this.value_ = "";
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Connection getDefaultInstanceForType() {
                return Connection.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Connection build() {
                Connection connectionBuildPartial = buildPartial();
                if (connectionBuildPartial.isInitialized()) {
                    return connectionBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) connectionBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Connection buildPartial() {
                Connection connection = new Connection(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(connection);
                }
                onBuilt();
                return connection;
            }

            private void buildPartial0(Connection connection) {
                int i = this.bitField0_;
                if ((i & 1) != 0) {
                    connection.type_ = this.type_;
                }
                if ((i & 2) != 0) {
                    connection.macAddress_ = this.macAddress_;
                }
                if ((i & 4) != 0) {
                    connection.homeId_ = this.homeId_;
                }
                if ((i & 8) != 0) {
                    connection.nodeId_ = this.nodeId_;
                }
                if ((i & 16) != 0) {
                    connection.value_ = this.value_;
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
                if (message instanceof Connection) {
                    return mergeFrom((Connection) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Connection connection) {
                if (connection == Connection.getDefaultInstance()) {
                    return this;
                }
                if (connection.type_ != 0) {
                    setTypeValue(connection.getTypeValue());
                }
                if (!connection.getMacAddress().isEmpty()) {
                    this.macAddress_ = connection.macAddress_;
                    this.bitField0_ |= 2;
                    onChanged();
                }
                if (!connection.getHomeId().isEmpty()) {
                    this.homeId_ = connection.homeId_;
                    this.bitField0_ |= 4;
                    onChanged();
                }
                if (!connection.getNodeId().isEmpty()) {
                    this.nodeId_ = connection.nodeId_;
                    this.bitField0_ |= 8;
                    onChanged();
                }
                if (!connection.getValue().isEmpty()) {
                    this.value_ = connection.value_;
                    this.bitField0_ |= 16;
                    onChanged();
                }
                mo3460mergeUnknownFields(connection.getUnknownFields());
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
                                    this.macAddress_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 2;
                                } else if (tag == 26) {
                                    this.homeId_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 4;
                                } else if (tag == 34) {
                                    this.nodeId_ = codedInputStream.readStringRequireUtf8();
                                    this.bitField0_ |= 8;
                                } else if (tag == 42) {
                                    this.value_ = codedInputStream.readStringRequireUtf8();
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public int getTypeValue() {
                return this.type_;
            }

            public Builder setTypeValue(int i) {
                this.type_ = i;
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public String getMacAddress() {
                Object obj = this.macAddress_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.macAddress_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public ByteString getMacAddressBytes() {
                Object obj = this.macAddress_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.macAddress_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setMacAddress(String str) {
                str.getClass();
                this.macAddress_ = str;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearMacAddress() {
                this.macAddress_ = Connection.getDefaultInstance().getMacAddress();
                this.bitField0_ &= -3;
                onChanged();
                return this;
            }

            public Builder setMacAddressBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.macAddress_ = byteString;
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public String getHomeId() {
                Object obj = this.homeId_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.homeId_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public ByteString getHomeIdBytes() {
                Object obj = this.homeId_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.homeId_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setHomeId(String str) {
                str.getClass();
                this.homeId_ = str;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            public Builder clearHomeId() {
                this.homeId_ = Connection.getDefaultInstance().getHomeId();
                this.bitField0_ &= -5;
                onChanged();
                return this;
            }

            public Builder setHomeIdBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.homeId_ = byteString;
                this.bitField0_ |= 4;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public String getNodeId() {
                Object obj = this.nodeId_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.nodeId_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public ByteString getNodeIdBytes() {
                Object obj = this.nodeId_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.nodeId_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setNodeId(String str) {
                str.getClass();
                this.nodeId_ = str;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            public Builder clearNodeId() {
                this.nodeId_ = Connection.getDefaultInstance().getNodeId();
                this.bitField0_ &= -9;
                onChanged();
                return this;
            }

            public Builder setNodeIdBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.nodeId_ = byteString;
                this.bitField0_ |= 8;
                onChanged();
                return this;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public String getValue() {
                Object obj = this.value_;
                if (!(obj instanceof String)) {
                    String stringUtf8 = ((ByteString) obj).toStringUtf8();
                    this.value_ = stringUtf8;
                    return stringUtf8;
                }
                return (String) obj;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.ConnectionOrBuilder
            public ByteString getValueBytes() {
                Object obj = this.value_;
                if (obj instanceof String) {
                    ByteString byteStringCopyFromUtf8 = ByteString.copyFromUtf8((String) obj);
                    this.value_ = byteStringCopyFromUtf8;
                    return byteStringCopyFromUtf8;
                }
                return (ByteString) obj;
            }

            public Builder setValue(String str) {
                str.getClass();
                this.value_ = str;
                this.bitField0_ |= 16;
                onChanged();
                return this;
            }

            public Builder clearValue() {
                this.value_ = Connection.getDefaultInstance().getValue();
                this.bitField0_ &= -17;
                onChanged();
                return this;
            }

            public Builder setValueBytes(ByteString byteString) {
                byteString.getClass();
                AbstractMessageLite.checkByteStringIsUtf8(byteString);
                this.value_ = byteString;
                this.bitField0_ |= 16;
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

        public static Connection getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Connection> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<Connection> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public Connection getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class Discover extends GeneratedMessageV3 implements DiscoverOrBuilder {
        private static final Discover DEFAULT_INSTANCE = new Discover();
        private static final Parser<Discover> PARSER = new AbstractParser<Discover>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.Discover.1
            @Override // com.google.protobuf.Parser
            public Discover parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = Discover.newBuilder();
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
        public static final int SCOPE_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private byte memoizedIsInitialized;
        private ScopeOuterClass.Scope scope_;

        private Discover(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private Discover() {
            this.memoizedIsInitialized = (byte) -1;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new Discover();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_fieldAccessorTable.ensureFieldAccessorsInitialized(Discover.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
        public boolean hasScope() {
            return this.scope_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
        public ScopeOuterClass.Scope getScope() {
            ScopeOuterClass.Scope scope = this.scope_;
            return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
        public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
            ScopeOuterClass.Scope scope = this.scope_;
            return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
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
            if (this.scope_ != null) {
                codedOutputStream.writeMessage(1, getScope());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = (this.scope_ != null ? CodedOutputStream.computeMessageSize(1, getScope()) : 0) + getUnknownFields().getSerializedSize();
            this.memoizedSize = iComputeMessageSize;
            return iComputeMessageSize;
        }

        @Override // com.google.protobuf.AbstractMessage
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Discover)) {
                return super.equals(obj);
            }
            Discover discover = (Discover) obj;
            if (hasScope() != discover.hasScope()) {
                return false;
            }
            return (!hasScope() || getScope().equals(discover.getScope())) && getUnknownFields().equals(discover.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (hasScope()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getScope().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static Discover parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static Discover parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static Discover parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static Discover parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static Discover parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static Discover parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static Discover parseFrom(InputStream inputStream) throws IOException {
            return (Discover) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static Discover parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Discover) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Discover parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Discover) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static Discover parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Discover) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static Discover parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Discover) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static Discover parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Discover) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(Discover discover) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(discover);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DiscoverOrBuilder {
            private int bitField0_;
            private SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> scopeBuilder_;
            private ScopeOuterClass.Scope scope_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_fieldAccessorTable.ensureFieldAccessorsInitialized(Discover.class, Builder.class);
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
                this.scope_ = null;
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.scopeBuilder_ = null;
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Discover getDefaultInstanceForType() {
                return Discover.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Discover build() {
                Discover discoverBuildPartial = buildPartial();
                if (discoverBuildPartial.isInitialized()) {
                    return discoverBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) discoverBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public Discover buildPartial() {
                Discover discover = new Discover(this);
                if (this.bitField0_ != 0) {
                    buildPartial0(discover);
                }
                onBuilt();
                return discover;
            }

            private void buildPartial0(Discover discover) {
                ScopeOuterClass.Scope scope;
                if ((this.bitField0_ & 1) != 0) {
                    SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        scope = this.scope_;
                    } else {
                        scope = (ScopeOuterClass.Scope) singleFieldBuilderV3.build();
                    }
                    discover.scope_ = scope;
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
                if (message instanceof Discover) {
                    return mergeFrom((Discover) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(Discover discover) {
                if (discover == Discover.getDefaultInstance()) {
                    return this;
                }
                if (discover.hasScope()) {
                    mergeScope(discover.getScope());
                }
                mo3460mergeUnknownFields(discover.getUnknownFields());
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
                                    codedInputStream.readMessage(getScopeFieldBuilder().getBuilder(), extensionRegistryLite);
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

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
            public boolean hasScope() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
            public ScopeOuterClass.Scope getScope() {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    ScopeOuterClass.Scope scope = this.scope_;
                    return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
                }
                return (ScopeOuterClass.Scope) singleFieldBuilderV3.getMessage();
            }

            public Builder setScope(ScopeOuterClass.Scope scope) {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    scope.getClass();
                    this.scope_ = scope;
                } else {
                    singleFieldBuilderV3.setMessage(scope);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder setScope(ScopeOuterClass.Scope.Builder builder) {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.scope_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder mergeScope(ScopeOuterClass.Scope scope) {
                ScopeOuterClass.Scope scope2;
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 1) != 0 && (scope2 = this.scope_) != null && scope2 != ScopeOuterClass.Scope.getDefaultInstance()) {
                        getScopeBuilder().mergeFrom(scope);
                    } else {
                        this.scope_ = scope;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(scope);
                }
                this.bitField0_ |= 1;
                onChanged();
                return this;
            }

            public Builder clearScope() {
                this.bitField0_ &= -2;
                this.scope_ = null;
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.scopeBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public ScopeOuterClass.Scope.Builder getScopeBuilder() {
                this.bitField0_ |= 1;
                onChanged();
                return (ScopeOuterClass.Scope.Builder) getScopeFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverOrBuilder
            public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (ScopeOuterClass.ScopeOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                ScopeOuterClass.Scope scope = this.scope_;
                return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
            }

            private SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> getScopeFieldBuilder() {
                if (this.scopeBuilder_ == null) {
                    this.scopeBuilder_ = new SingleFieldBuilderV3<>(getScope(), getParentForChildren(), isClean());
                    this.scope_ = null;
                }
                return this.scopeBuilder_;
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

        public static Discover getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<Discover> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<Discover> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public Discover getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class DiscoverResponse extends GeneratedMessageV3 implements DiscoverResponseOrBuilder {
        public static final int ENDPOINTS_FIELD_NUMBER = 1;
        private static final long serialVersionUID = 0;
        private List<Endpoint> endpoints_;
        private byte memoizedIsInitialized;
        private static final DiscoverResponse DEFAULT_INSTANCE = new DiscoverResponse();
        private static final Parser<DiscoverResponse> PARSER = new AbstractParser<DiscoverResponse>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponse.1
            @Override // com.google.protobuf.Parser
            public DiscoverResponse parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = DiscoverResponse.newBuilder();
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

        private DiscoverResponse(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DiscoverResponse() {
            this.memoizedIsInitialized = (byte) -1;
            this.endpoints_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DiscoverResponse();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(DiscoverResponse.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
        public List<Endpoint> getEndpointsList() {
            return this.endpoints_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
        public List<? extends EndpointOrBuilder> getEndpointsOrBuilderList() {
            return this.endpoints_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
        public int getEndpointsCount() {
            return this.endpoints_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
        public Endpoint getEndpoints(int i) {
            return this.endpoints_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
        public EndpointOrBuilder getEndpointsOrBuilder(int i) {
            return this.endpoints_.get(i);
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
            for (int i = 0; i < this.endpoints_.size(); i++) {
                codedOutputStream.writeMessage(1, this.endpoints_.get(i));
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (int i2 = 0; i2 < this.endpoints_.size(); i2++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.endpoints_.get(i2));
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
            if (!(obj instanceof DiscoverResponse)) {
                return super.equals(obj);
            }
            DiscoverResponse discoverResponse = (DiscoverResponse) obj;
            return getEndpointsList().equals(discoverResponse.getEndpointsList()) && getUnknownFields().equals(discoverResponse.getUnknownFields());
        }

        @Override // com.google.protobuf.AbstractMessage
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (getEndpointsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getEndpointsList().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static DiscoverResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static DiscoverResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DiscoverResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static DiscoverResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DiscoverResponse parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static DiscoverResponse parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DiscoverResponse parseFrom(InputStream inputStream) throws IOException {
            return (DiscoverResponse) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DiscoverResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DiscoverResponse) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DiscoverResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DiscoverResponse) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DiscoverResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DiscoverResponse) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DiscoverResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DiscoverResponse) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DiscoverResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DiscoverResponse) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(DiscoverResponse discoverResponse) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(discoverResponse);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DiscoverResponseOrBuilder {
            private int bitField0_;
            private RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> endpointsBuilder_;
            private List<Endpoint> endpoints_;

            private void buildPartial0(DiscoverResponse discoverResponse) {
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(DiscoverResponse.class, Builder.class);
            }

            private Builder() {
                this.endpoints_ = Collections.EMPTY_LIST;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.endpoints_ = Collections.EMPTY_LIST;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.endpoints_ = Collections.EMPTY_LIST;
                } else {
                    this.endpoints_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -2;
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public DiscoverResponse getDefaultInstanceForType() {
                return DiscoverResponse.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public DiscoverResponse build() {
                DiscoverResponse discoverResponseBuildPartial = buildPartial();
                if (discoverResponseBuildPartial.isInitialized()) {
                    return discoverResponseBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) discoverResponseBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public DiscoverResponse buildPartial() {
                DiscoverResponse discoverResponse = new DiscoverResponse(this);
                buildPartialRepeatedFields(discoverResponse);
                if (this.bitField0_ != 0) {
                    buildPartial0(discoverResponse);
                }
                onBuilt();
                return discoverResponse;
            }

            private void buildPartialRepeatedFields(DiscoverResponse discoverResponse) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    discoverResponse.endpoints_ = repeatedFieldBuilderV3.build();
                    return;
                }
                if ((this.bitField0_ & 1) != 0) {
                    this.endpoints_ = Collections.unmodifiableList(this.endpoints_);
                    this.bitField0_ &= -2;
                }
                discoverResponse.endpoints_ = this.endpoints_;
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
                if (message instanceof DiscoverResponse) {
                    return mergeFrom((DiscoverResponse) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DiscoverResponse discoverResponse) {
                if (discoverResponse == DiscoverResponse.getDefaultInstance()) {
                    return this;
                }
                if (this.endpointsBuilder_ == null) {
                    if (!discoverResponse.endpoints_.isEmpty()) {
                        if (this.endpoints_.isEmpty()) {
                            this.endpoints_ = discoverResponse.endpoints_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureEndpointsIsMutable();
                            this.endpoints_.addAll(discoverResponse.endpoints_);
                        }
                        onChanged();
                    }
                } else if (!discoverResponse.endpoints_.isEmpty()) {
                    if (!this.endpointsBuilder_.isEmpty()) {
                        this.endpointsBuilder_.addAllMessages(discoverResponse.endpoints_);
                    } else {
                        this.endpointsBuilder_.dispose();
                        this.endpointsBuilder_ = null;
                        this.endpoints_ = discoverResponse.endpoints_;
                        this.bitField0_ &= -2;
                        this.endpointsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getEndpointsFieldBuilder() : null;
                    }
                }
                mo3460mergeUnknownFields(discoverResponse.getUnknownFields());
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
                                    Endpoint endpoint = (Endpoint) codedInputStream.readMessage(Endpoint.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureEndpointsIsMutable();
                                        this.endpoints_.add(endpoint);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(endpoint);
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

            private void ensureEndpointsIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.endpoints_ = new ArrayList(this.endpoints_);
                    this.bitField0_ |= 1;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
            public List<Endpoint> getEndpointsList() {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.endpoints_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
            public int getEndpointsCount() {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.endpoints_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
            public Endpoint getEndpoints(int i) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.endpoints_.get(i);
                }
                return (Endpoint) repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setEndpoints(int i, Endpoint endpoint) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    endpoint.getClass();
                    ensureEndpointsIsMutable();
                    this.endpoints_.set(i, endpoint);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, endpoint);
                return this;
            }

            public Builder setEndpoints(int i, Endpoint.Builder builder) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEndpointsIsMutable();
                    this.endpoints_.set(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.build());
                return this;
            }

            public Builder addEndpoints(Endpoint endpoint) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    endpoint.getClass();
                    ensureEndpointsIsMutable();
                    this.endpoints_.add(endpoint);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(endpoint);
                return this;
            }

            public Builder addEndpoints(int i, Endpoint endpoint) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    endpoint.getClass();
                    ensureEndpointsIsMutable();
                    this.endpoints_.add(i, endpoint);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, endpoint);
                return this;
            }

            public Builder addEndpoints(Endpoint.Builder builder) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEndpointsIsMutable();
                    this.endpoints_.add(builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.build());
                return this;
            }

            public Builder addEndpoints(int i, Endpoint.Builder builder) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEndpointsIsMutable();
                    this.endpoints_.add(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.build());
                return this;
            }

            public Builder addAllEndpoints(Iterable<? extends Endpoint> iterable) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEndpointsIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.endpoints_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearEndpoints() {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.endpoints_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeEndpoints(int i) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEndpointsIsMutable();
                    this.endpoints_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public Endpoint.Builder getEndpointsBuilder(int i) {
                return (Endpoint.Builder) getEndpointsFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
            public EndpointOrBuilder getEndpointsOrBuilder(int i) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.endpoints_.get(i);
                }
                return (EndpointOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DiscoverResponseOrBuilder
            public List<? extends EndpointOrBuilder> getEndpointsOrBuilderList() {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.endpoints_);
            }

            public Endpoint.Builder addEndpointsBuilder() {
                return (Endpoint.Builder) getEndpointsFieldBuilder().addBuilder(Endpoint.getDefaultInstance());
            }

            public Endpoint.Builder addEndpointsBuilder(int i) {
                return (Endpoint.Builder) getEndpointsFieldBuilder().addBuilder(i, Endpoint.getDefaultInstance());
            }

            public List<Endpoint.Builder> getEndpointsBuilderList() {
                return getEndpointsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> getEndpointsFieldBuilder() {
                if (this.endpointsBuilder_ == null) {
                    this.endpointsBuilder_ = new RepeatedFieldBuilderV3<>(this.endpoints_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.endpoints_ = null;
                }
                return this.endpointsBuilder_;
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

        public static DiscoverResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DiscoverResponse> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<DiscoverResponse> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public DiscoverResponse getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class AddOrUpdateReport extends GeneratedMessageV3 implements AddOrUpdateReportOrBuilder {
        public static final int ENDPOINTS_FIELD_NUMBER = 1;
        public static final int SCOPE_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private List<Endpoint> endpoints_;
        private byte memoizedIsInitialized;
        private ScopeOuterClass.Scope scope_;
        private static final AddOrUpdateReport DEFAULT_INSTANCE = new AddOrUpdateReport();
        private static final Parser<AddOrUpdateReport> PARSER = new AbstractParser<AddOrUpdateReport>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReport.1
            @Override // com.google.protobuf.Parser
            public AddOrUpdateReport parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = AddOrUpdateReport.newBuilder();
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

        private AddOrUpdateReport(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private AddOrUpdateReport() {
            this.memoizedIsInitialized = (byte) -1;
            this.endpoints_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new AddOrUpdateReport();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_fieldAccessorTable.ensureFieldAccessorsInitialized(AddOrUpdateReport.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public List<Endpoint> getEndpointsList() {
            return this.endpoints_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public List<? extends EndpointOrBuilder> getEndpointsOrBuilderList() {
            return this.endpoints_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public int getEndpointsCount() {
            return this.endpoints_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public Endpoint getEndpoints(int i) {
            return this.endpoints_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public EndpointOrBuilder getEndpointsOrBuilder(int i) {
            return this.endpoints_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public boolean hasScope() {
            return this.scope_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public ScopeOuterClass.Scope getScope() {
            ScopeOuterClass.Scope scope = this.scope_;
            return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
        public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
            ScopeOuterClass.Scope scope = this.scope_;
            return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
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
            for (int i = 0; i < this.endpoints_.size(); i++) {
                codedOutputStream.writeMessage(1, this.endpoints_.get(i));
            }
            if (this.scope_ != null) {
                codedOutputStream.writeMessage(2, getScope());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (int i2 = 0; i2 < this.endpoints_.size(); i2++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.endpoints_.get(i2));
            }
            if (this.scope_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, getScope());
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
            if (!(obj instanceof AddOrUpdateReport)) {
                return super.equals(obj);
            }
            AddOrUpdateReport addOrUpdateReport = (AddOrUpdateReport) obj;
            if (getEndpointsList().equals(addOrUpdateReport.getEndpointsList()) && hasScope() == addOrUpdateReport.hasScope()) {
                return (!hasScope() || getScope().equals(addOrUpdateReport.getScope())) && getUnknownFields().equals(addOrUpdateReport.getUnknownFields());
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
            if (getEndpointsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getEndpointsList().hashCode();
            }
            if (hasScope()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getScope().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static AddOrUpdateReport parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static AddOrUpdateReport parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static AddOrUpdateReport parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static AddOrUpdateReport parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static AddOrUpdateReport parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static AddOrUpdateReport parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static AddOrUpdateReport parseFrom(InputStream inputStream) throws IOException {
            return (AddOrUpdateReport) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static AddOrUpdateReport parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AddOrUpdateReport) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AddOrUpdateReport parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AddOrUpdateReport) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static AddOrUpdateReport parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AddOrUpdateReport) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static AddOrUpdateReport parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AddOrUpdateReport) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static AddOrUpdateReport parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AddOrUpdateReport) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(AddOrUpdateReport addOrUpdateReport) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(addOrUpdateReport);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements AddOrUpdateReportOrBuilder {
            private int bitField0_;
            private RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> endpointsBuilder_;
            private List<Endpoint> endpoints_;
            private SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> scopeBuilder_;
            private ScopeOuterClass.Scope scope_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_fieldAccessorTable.ensureFieldAccessorsInitialized(AddOrUpdateReport.class, Builder.class);
            }

            private Builder() {
                this.endpoints_ = Collections.EMPTY_LIST;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.endpoints_ = Collections.EMPTY_LIST;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.endpoints_ = Collections.EMPTY_LIST;
                } else {
                    this.endpoints_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -2;
                this.scope_ = null;
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.scopeBuilder_ = null;
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public AddOrUpdateReport getDefaultInstanceForType() {
                return AddOrUpdateReport.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public AddOrUpdateReport build() {
                AddOrUpdateReport addOrUpdateReportBuildPartial = buildPartial();
                if (addOrUpdateReportBuildPartial.isInitialized()) {
                    return addOrUpdateReportBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) addOrUpdateReportBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public AddOrUpdateReport buildPartial() {
                AddOrUpdateReport addOrUpdateReport = new AddOrUpdateReport(this);
                buildPartialRepeatedFields(addOrUpdateReport);
                if (this.bitField0_ != 0) {
                    buildPartial0(addOrUpdateReport);
                }
                onBuilt();
                return addOrUpdateReport;
            }

            private void buildPartialRepeatedFields(AddOrUpdateReport addOrUpdateReport) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    addOrUpdateReport.endpoints_ = repeatedFieldBuilderV3.build();
                    return;
                }
                if ((this.bitField0_ & 1) != 0) {
                    this.endpoints_ = Collections.unmodifiableList(this.endpoints_);
                    this.bitField0_ &= -2;
                }
                addOrUpdateReport.endpoints_ = this.endpoints_;
            }

            private void buildPartial0(AddOrUpdateReport addOrUpdateReport) {
                ScopeOuterClass.Scope scope;
                if ((this.bitField0_ & 2) != 0) {
                    SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        scope = this.scope_;
                    } else {
                        scope = (ScopeOuterClass.Scope) singleFieldBuilderV3.build();
                    }
                    addOrUpdateReport.scope_ = scope;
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
                if (message instanceof AddOrUpdateReport) {
                    return mergeFrom((AddOrUpdateReport) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(AddOrUpdateReport addOrUpdateReport) {
                if (addOrUpdateReport == AddOrUpdateReport.getDefaultInstance()) {
                    return this;
                }
                if (this.endpointsBuilder_ == null) {
                    if (!addOrUpdateReport.endpoints_.isEmpty()) {
                        if (this.endpoints_.isEmpty()) {
                            this.endpoints_ = addOrUpdateReport.endpoints_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureEndpointsIsMutable();
                            this.endpoints_.addAll(addOrUpdateReport.endpoints_);
                        }
                        onChanged();
                    }
                } else if (!addOrUpdateReport.endpoints_.isEmpty()) {
                    if (!this.endpointsBuilder_.isEmpty()) {
                        this.endpointsBuilder_.addAllMessages(addOrUpdateReport.endpoints_);
                    } else {
                        this.endpointsBuilder_.dispose();
                        this.endpointsBuilder_ = null;
                        this.endpoints_ = addOrUpdateReport.endpoints_;
                        this.bitField0_ &= -2;
                        this.endpointsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getEndpointsFieldBuilder() : null;
                    }
                }
                if (addOrUpdateReport.hasScope()) {
                    mergeScope(addOrUpdateReport.getScope());
                }
                mo3460mergeUnknownFields(addOrUpdateReport.getUnknownFields());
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
                                    Endpoint endpoint = (Endpoint) codedInputStream.readMessage(Endpoint.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureEndpointsIsMutable();
                                        this.endpoints_.add(endpoint);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(endpoint);
                                    }
                                } else if (tag == 18) {
                                    codedInputStream.readMessage(getScopeFieldBuilder().getBuilder(), extensionRegistryLite);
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

            private void ensureEndpointsIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.endpoints_ = new ArrayList(this.endpoints_);
                    this.bitField0_ |= 1;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public List<Endpoint> getEndpointsList() {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.endpoints_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public int getEndpointsCount() {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.endpoints_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public Endpoint getEndpoints(int i) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.endpoints_.get(i);
                }
                return (Endpoint) repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setEndpoints(int i, Endpoint endpoint) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    endpoint.getClass();
                    ensureEndpointsIsMutable();
                    this.endpoints_.set(i, endpoint);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, endpoint);
                return this;
            }

            public Builder setEndpoints(int i, Endpoint.Builder builder) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEndpointsIsMutable();
                    this.endpoints_.set(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.build());
                return this;
            }

            public Builder addEndpoints(Endpoint endpoint) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    endpoint.getClass();
                    ensureEndpointsIsMutable();
                    this.endpoints_.add(endpoint);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(endpoint);
                return this;
            }

            public Builder addEndpoints(int i, Endpoint endpoint) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    endpoint.getClass();
                    ensureEndpointsIsMutable();
                    this.endpoints_.add(i, endpoint);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, endpoint);
                return this;
            }

            public Builder addEndpoints(Endpoint.Builder builder) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEndpointsIsMutable();
                    this.endpoints_.add(builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.build());
                return this;
            }

            public Builder addEndpoints(int i, Endpoint.Builder builder) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEndpointsIsMutable();
                    this.endpoints_.add(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.build());
                return this;
            }

            public Builder addAllEndpoints(Iterable<? extends Endpoint> iterable) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEndpointsIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.endpoints_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearEndpoints() {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.endpoints_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeEndpoints(int i) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEndpointsIsMutable();
                    this.endpoints_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public Endpoint.Builder getEndpointsBuilder(int i) {
                return (Endpoint.Builder) getEndpointsFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public EndpointOrBuilder getEndpointsOrBuilder(int i) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.endpoints_.get(i);
                }
                return (EndpointOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public List<? extends EndpointOrBuilder> getEndpointsOrBuilderList() {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.endpoints_);
            }

            public Endpoint.Builder addEndpointsBuilder() {
                return (Endpoint.Builder) getEndpointsFieldBuilder().addBuilder(Endpoint.getDefaultInstance());
            }

            public Endpoint.Builder addEndpointsBuilder(int i) {
                return (Endpoint.Builder) getEndpointsFieldBuilder().addBuilder(i, Endpoint.getDefaultInstance());
            }

            public List<Endpoint.Builder> getEndpointsBuilderList() {
                return getEndpointsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> getEndpointsFieldBuilder() {
                if (this.endpointsBuilder_ == null) {
                    this.endpointsBuilder_ = new RepeatedFieldBuilderV3<>(this.endpoints_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.endpoints_ = null;
                }
                return this.endpointsBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public boolean hasScope() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public ScopeOuterClass.Scope getScope() {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    ScopeOuterClass.Scope scope = this.scope_;
                    return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
                }
                return (ScopeOuterClass.Scope) singleFieldBuilderV3.getMessage();
            }

            public Builder setScope(ScopeOuterClass.Scope scope) {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    scope.getClass();
                    this.scope_ = scope;
                } else {
                    singleFieldBuilderV3.setMessage(scope);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setScope(ScopeOuterClass.Scope.Builder builder) {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.scope_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder mergeScope(ScopeOuterClass.Scope scope) {
                ScopeOuterClass.Scope scope2;
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 2) != 0 && (scope2 = this.scope_) != null && scope2 != ScopeOuterClass.Scope.getDefaultInstance()) {
                        getScopeBuilder().mergeFrom(scope);
                    } else {
                        this.scope_ = scope;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(scope);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearScope() {
                this.bitField0_ &= -3;
                this.scope_ = null;
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.scopeBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public ScopeOuterClass.Scope.Builder getScopeBuilder() {
                this.bitField0_ |= 2;
                onChanged();
                return (ScopeOuterClass.Scope.Builder) getScopeFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.AddOrUpdateReportOrBuilder
            public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (ScopeOuterClass.ScopeOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                ScopeOuterClass.Scope scope = this.scope_;
                return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
            }

            private SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> getScopeFieldBuilder() {
                if (this.scopeBuilder_ == null) {
                    this.scopeBuilder_ = new SingleFieldBuilderV3<>(getScope(), getParentForChildren(), isClean());
                    this.scope_ = null;
                }
                return this.scopeBuilder_;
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

        public static AddOrUpdateReport getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<AddOrUpdateReport> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<AddOrUpdateReport> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public AddOrUpdateReport getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static final class DeleteReport extends GeneratedMessageV3 implements DeleteReportOrBuilder {
        public static final int ENDPOINTS_FIELD_NUMBER = 1;
        public static final int SCOPE_FIELD_NUMBER = 2;
        private static final long serialVersionUID = 0;
        private List<Endpoint> endpoints_;
        private byte memoizedIsInitialized;
        private ScopeOuterClass.Scope scope_;
        private static final DeleteReport DEFAULT_INSTANCE = new DeleteReport();
        private static final Parser<DeleteReport> PARSER = new AbstractParser<DeleteReport>() { // from class: com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReport.1
            @Override // com.google.protobuf.Parser
            public DeleteReport parsePartialFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
                Builder builderNewBuilder = DeleteReport.newBuilder();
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

        private DeleteReport(GeneratedMessageV3.Builder<?> builder) {
            super(builder);
            this.memoizedIsInitialized = (byte) -1;
        }

        private DeleteReport() {
            this.memoizedIsInitialized = (byte) -1;
            this.endpoints_ = Collections.EMPTY_LIST;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter unusedPrivateParameter) {
            return new DeleteReport();
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
        }

        public static final Descriptors.Descriptor getDescriptor() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_descriptor;
        }

        @Override // com.google.protobuf.GeneratedMessageV3
        protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_fieldAccessorTable.ensureFieldAccessorsInitialized(DeleteReport.class, Builder.class);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public List<Endpoint> getEndpointsList() {
            return this.endpoints_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public List<? extends EndpointOrBuilder> getEndpointsOrBuilderList() {
            return this.endpoints_;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public int getEndpointsCount() {
            return this.endpoints_.size();
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public Endpoint getEndpoints(int i) {
            return this.endpoints_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public EndpointOrBuilder getEndpointsOrBuilder(int i) {
            return this.endpoints_.get(i);
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public boolean hasScope() {
            return this.scope_ != null;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public ScopeOuterClass.Scope getScope() {
            ScopeOuterClass.Scope scope = this.scope_;
            return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
        }

        @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
        public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
            ScopeOuterClass.Scope scope = this.scope_;
            return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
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
            for (int i = 0; i < this.endpoints_.size(); i++) {
                codedOutputStream.writeMessage(1, this.endpoints_.get(i));
            }
            if (this.scope_ != null) {
                codedOutputStream.writeMessage(2, getScope());
            }
            getUnknownFields().writeTo(codedOutputStream);
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.AbstractMessage, com.google.protobuf.MessageLite
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iComputeMessageSize = 0;
            for (int i2 = 0; i2 < this.endpoints_.size(); i2++) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(1, this.endpoints_.get(i2));
            }
            if (this.scope_ != null) {
                iComputeMessageSize += CodedOutputStream.computeMessageSize(2, getScope());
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
            if (!(obj instanceof DeleteReport)) {
                return super.equals(obj);
            }
            DeleteReport deleteReport = (DeleteReport) obj;
            if (getEndpointsList().equals(deleteReport.getEndpointsList()) && hasScope() == deleteReport.hasScope()) {
                return (!hasScope() || getScope().equals(deleteReport.getScope())) && getUnknownFields().equals(deleteReport.getUnknownFields());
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
            if (getEndpointsCount() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getEndpointsList().hashCode();
            }
            if (hasScope()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + getScope().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public static DeleteReport parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer);
        }

        public static DeleteReport parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteBuffer, extensionRegistryLite);
        }

        public static DeleteReport parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString);
        }

        public static DeleteReport parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(byteString, extensionRegistryLite);
        }

        public static DeleteReport parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr);
        }

        public static DeleteReport parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return PARSER.parseFrom(bArr, extensionRegistryLite);
        }

        public static DeleteReport parseFrom(InputStream inputStream) throws IOException {
            return (DeleteReport) GeneratedMessageV3.parseWithIOException(PARSER, inputStream);
        }

        public static DeleteReport parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeleteReport) GeneratedMessageV3.parseWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeleteReport parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (DeleteReport) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream);
        }

        public static DeleteReport parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeleteReport) GeneratedMessageV3.parseDelimitedWithIOException(PARSER, inputStream, extensionRegistryLite);
        }

        public static DeleteReport parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (DeleteReport) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream);
        }

        public static DeleteReport parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (DeleteReport) GeneratedMessageV3.parseWithIOException(PARSER, codedInputStream, extensionRegistryLite);
        }

        @Override // com.google.protobuf.MessageLite, com.google.protobuf.Message
        public Builder newBuilderForType() {
            return newBuilder();
        }

        public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
        }

        public static Builder newBuilder(DeleteReport deleteReport) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(deleteReport);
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

        public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DeleteReportOrBuilder {
            private int bitField0_;
            private RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> endpointsBuilder_;
            private List<Endpoint> endpoints_;
            private SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> scopeBuilder_;
            private ScopeOuterClass.Scope scope_;

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.MessageLiteOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public final boolean isInitialized() {
                return true;
            }

            public static final Descriptors.Descriptor getDescriptor() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_descriptor;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder
            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_fieldAccessorTable.ensureFieldAccessorsInitialized(DeleteReport.class, Builder.class);
            }

            private Builder() {
                this.endpoints_ = Collections.EMPTY_LIST;
            }

            private Builder(GeneratedMessageV3.BuilderParent builderParent) {
                super(builderParent);
                this.endpoints_ = Collections.EMPTY_LIST;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.AbstractMessage.Builder
            /* JADX INFO: renamed from: clear */
            public Builder mo3457clear() {
                super.mo3457clear();
                this.bitField0_ = 0;
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.endpoints_ = Collections.EMPTY_LIST;
                } else {
                    this.endpoints_ = null;
                    repeatedFieldBuilderV3.clear();
                }
                this.bitField0_ &= -2;
                this.scope_ = null;
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.scopeBuilder_ = null;
                }
                return this;
            }

            @Override // com.google.protobuf.GeneratedMessageV3.Builder, com.google.protobuf.Message.Builder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public Descriptors.Descriptor getDescriptorForType() {
                return AlexaDiscovery.internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_descriptor;
            }

            @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
            public DeleteReport getDefaultInstanceForType() {
                return DeleteReport.getDefaultInstance();
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public DeleteReport build() {
                DeleteReport deleteReportBuildPartial = buildPartial();
                if (deleteReportBuildPartial.isInitialized()) {
                    return deleteReportBuildPartial;
                }
                throw AbstractMessage.Builder.newUninitializedMessageException((Message) deleteReportBuildPartial);
            }

            @Override // com.google.protobuf.MessageLite.Builder, com.google.protobuf.Message.Builder
            public DeleteReport buildPartial() {
                DeleteReport deleteReport = new DeleteReport(this);
                buildPartialRepeatedFields(deleteReport);
                if (this.bitField0_ != 0) {
                    buildPartial0(deleteReport);
                }
                onBuilt();
                return deleteReport;
            }

            private void buildPartialRepeatedFields(DeleteReport deleteReport) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    deleteReport.endpoints_ = repeatedFieldBuilderV3.build();
                    return;
                }
                if ((this.bitField0_ & 1) != 0) {
                    this.endpoints_ = Collections.unmodifiableList(this.endpoints_);
                    this.bitField0_ &= -2;
                }
                deleteReport.endpoints_ = this.endpoints_;
            }

            private void buildPartial0(DeleteReport deleteReport) {
                ScopeOuterClass.Scope scope;
                if ((this.bitField0_ & 2) != 0) {
                    SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                    if (singleFieldBuilderV3 == null) {
                        scope = this.scope_;
                    } else {
                        scope = (ScopeOuterClass.Scope) singleFieldBuilderV3.build();
                    }
                    deleteReport.scope_ = scope;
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
                if (message instanceof DeleteReport) {
                    return mergeFrom((DeleteReport) message);
                }
                super.mergeFrom(message);
                return this;
            }

            public Builder mergeFrom(DeleteReport deleteReport) {
                if (deleteReport == DeleteReport.getDefaultInstance()) {
                    return this;
                }
                if (this.endpointsBuilder_ == null) {
                    if (!deleteReport.endpoints_.isEmpty()) {
                        if (this.endpoints_.isEmpty()) {
                            this.endpoints_ = deleteReport.endpoints_;
                            this.bitField0_ &= -2;
                        } else {
                            ensureEndpointsIsMutable();
                            this.endpoints_.addAll(deleteReport.endpoints_);
                        }
                        onChanged();
                    }
                } else if (!deleteReport.endpoints_.isEmpty()) {
                    if (!this.endpointsBuilder_.isEmpty()) {
                        this.endpointsBuilder_.addAllMessages(deleteReport.endpoints_);
                    } else {
                        this.endpointsBuilder_.dispose();
                        this.endpointsBuilder_ = null;
                        this.endpoints_ = deleteReport.endpoints_;
                        this.bitField0_ &= -2;
                        this.endpointsBuilder_ = GeneratedMessageV3.alwaysUseFieldBuilders ? getEndpointsFieldBuilder() : null;
                    }
                }
                if (deleteReport.hasScope()) {
                    mergeScope(deleteReport.getScope());
                }
                mo3460mergeUnknownFields(deleteReport.getUnknownFields());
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
                                    Endpoint endpoint = (Endpoint) codedInputStream.readMessage(Endpoint.parser(), extensionRegistryLite);
                                    RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                                    if (repeatedFieldBuilderV3 == null) {
                                        ensureEndpointsIsMutable();
                                        this.endpoints_.add(endpoint);
                                    } else {
                                        repeatedFieldBuilderV3.addMessage(endpoint);
                                    }
                                } else if (tag == 18) {
                                    codedInputStream.readMessage(getScopeFieldBuilder().getBuilder(), extensionRegistryLite);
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

            private void ensureEndpointsIsMutable() {
                if ((this.bitField0_ & 1) == 0) {
                    this.endpoints_ = new ArrayList(this.endpoints_);
                    this.bitField0_ |= 1;
                }
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public List<Endpoint> getEndpointsList() {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return Collections.unmodifiableList(this.endpoints_);
                }
                return repeatedFieldBuilderV3.getMessageList();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public int getEndpointsCount() {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.endpoints_.size();
                }
                return repeatedFieldBuilderV3.getCount();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public Endpoint getEndpoints(int i) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.endpoints_.get(i);
                }
                return (Endpoint) repeatedFieldBuilderV3.getMessage(i);
            }

            public Builder setEndpoints(int i, Endpoint endpoint) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    endpoint.getClass();
                    ensureEndpointsIsMutable();
                    this.endpoints_.set(i, endpoint);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, endpoint);
                return this;
            }

            public Builder setEndpoints(int i, Endpoint.Builder builder) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEndpointsIsMutable();
                    this.endpoints_.set(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.setMessage(i, builder.build());
                return this;
            }

            public Builder addEndpoints(Endpoint endpoint) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    endpoint.getClass();
                    ensureEndpointsIsMutable();
                    this.endpoints_.add(endpoint);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(endpoint);
                return this;
            }

            public Builder addEndpoints(int i, Endpoint endpoint) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    endpoint.getClass();
                    ensureEndpointsIsMutable();
                    this.endpoints_.add(i, endpoint);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, endpoint);
                return this;
            }

            public Builder addEndpoints(Endpoint.Builder builder) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEndpointsIsMutable();
                    this.endpoints_.add(builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(builder.build());
                return this;
            }

            public Builder addEndpoints(int i, Endpoint.Builder builder) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEndpointsIsMutable();
                    this.endpoints_.add(i, builder.build());
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addMessage(i, builder.build());
                return this;
            }

            public Builder addAllEndpoints(Iterable<? extends Endpoint> iterable) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEndpointsIsMutable();
                    AbstractMessageLite.Builder.addAll(iterable, this.endpoints_);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.addAllMessages(iterable);
                return this;
            }

            public Builder clearEndpoints() {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    this.endpoints_ = Collections.EMPTY_LIST;
                    this.bitField0_ &= -2;
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.clear();
                return this;
            }

            public Builder removeEndpoints(int i) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    ensureEndpointsIsMutable();
                    this.endpoints_.remove(i);
                    onChanged();
                    return this;
                }
                repeatedFieldBuilderV3.remove(i);
                return this;
            }

            public Endpoint.Builder getEndpointsBuilder(int i) {
                return (Endpoint.Builder) getEndpointsFieldBuilder().getBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public EndpointOrBuilder getEndpointsOrBuilder(int i) {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 == null) {
                    return this.endpoints_.get(i);
                }
                return (EndpointOrBuilder) repeatedFieldBuilderV3.getMessageOrBuilder(i);
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public List<? extends EndpointOrBuilder> getEndpointsOrBuilderList() {
                RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> repeatedFieldBuilderV3 = this.endpointsBuilder_;
                if (repeatedFieldBuilderV3 != null) {
                    return repeatedFieldBuilderV3.getMessageOrBuilderList();
                }
                return Collections.unmodifiableList(this.endpoints_);
            }

            public Endpoint.Builder addEndpointsBuilder() {
                return (Endpoint.Builder) getEndpointsFieldBuilder().addBuilder(Endpoint.getDefaultInstance());
            }

            public Endpoint.Builder addEndpointsBuilder(int i) {
                return (Endpoint.Builder) getEndpointsFieldBuilder().addBuilder(i, Endpoint.getDefaultInstance());
            }

            public List<Endpoint.Builder> getEndpointsBuilderList() {
                return getEndpointsFieldBuilder().getBuilderList();
            }

            private RepeatedFieldBuilderV3<Endpoint, Endpoint.Builder, EndpointOrBuilder> getEndpointsFieldBuilder() {
                if (this.endpointsBuilder_ == null) {
                    this.endpointsBuilder_ = new RepeatedFieldBuilderV3<>(this.endpoints_, (this.bitField0_ & 1) != 0, getParentForChildren(), isClean());
                    this.endpoints_ = null;
                }
                return this.endpointsBuilder_;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public boolean hasScope() {
                return (this.bitField0_ & 2) != 0;
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public ScopeOuterClass.Scope getScope() {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    ScopeOuterClass.Scope scope = this.scope_;
                    return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
                }
                return (ScopeOuterClass.Scope) singleFieldBuilderV3.getMessage();
            }

            public Builder setScope(ScopeOuterClass.Scope scope) {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    scope.getClass();
                    this.scope_ = scope;
                } else {
                    singleFieldBuilderV3.setMessage(scope);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder setScope(ScopeOuterClass.Scope.Builder builder) {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    this.scope_ = builder.build();
                } else {
                    singleFieldBuilderV3.setMessage(builder.build());
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder mergeScope(ScopeOuterClass.Scope scope) {
                ScopeOuterClass.Scope scope2;
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 == null) {
                    if ((this.bitField0_ & 2) != 0 && (scope2 = this.scope_) != null && scope2 != ScopeOuterClass.Scope.getDefaultInstance()) {
                        getScopeBuilder().mergeFrom(scope);
                    } else {
                        this.scope_ = scope;
                    }
                } else {
                    singleFieldBuilderV3.mergeFrom(scope);
                }
                this.bitField0_ |= 2;
                onChanged();
                return this;
            }

            public Builder clearScope() {
                this.bitField0_ &= -3;
                this.scope_ = null;
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    singleFieldBuilderV3.dispose();
                    this.scopeBuilder_ = null;
                }
                onChanged();
                return this;
            }

            public ScopeOuterClass.Scope.Builder getScopeBuilder() {
                this.bitField0_ |= 2;
                onChanged();
                return (ScopeOuterClass.Scope.Builder) getScopeFieldBuilder().getBuilder();
            }

            @Override // com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.AlexaDiscovery.DeleteReportOrBuilder
            public ScopeOuterClass.ScopeOrBuilder getScopeOrBuilder() {
                SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> singleFieldBuilderV3 = this.scopeBuilder_;
                if (singleFieldBuilderV3 != null) {
                    return (ScopeOuterClass.ScopeOrBuilder) singleFieldBuilderV3.getMessageOrBuilder();
                }
                ScopeOuterClass.Scope scope = this.scope_;
                return scope == null ? ScopeOuterClass.Scope.getDefaultInstance() : scope;
            }

            private SingleFieldBuilderV3<ScopeOuterClass.Scope, ScopeOuterClass.Scope.Builder, ScopeOuterClass.ScopeOrBuilder> getScopeFieldBuilder() {
                if (this.scopeBuilder_ == null) {
                    this.scopeBuilder_ = new SingleFieldBuilderV3<>(getScope(), getParentForChildren(), isClean());
                    this.scope_ = null;
                }
                return this.scopeBuilder_;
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

        public static DeleteReport getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Parser<DeleteReport> parser() {
            return PARSER;
        }

        @Override // com.google.protobuf.GeneratedMessageV3, com.google.protobuf.MessageLite
        public Parser<DeleteReport> getParserForType() {
            return PARSER;
        }

        @Override // com.google.protobuf.MessageLiteOrBuilder, com.google.protobuf.MessageOrBuilder, com.disney.wdpro.hawkeye.headless.agt.proto.disney.Messages.AbortUpdateDirectivePayloadOrBuilder
        public DeleteReport getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
        }
    }

    public static Descriptors.FileDescriptor getDescriptor() {
        return descriptor;
    }

    static {
        Descriptors.Descriptor descriptor2 = getDescriptor().getMessageTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_descriptor = descriptor2;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor2, new String[]{"Id", "ManufacturerName", "Description", "FriendlyName", "AdditionalAttributes", "DisplayCategories", "Capabilities", "Cookie", "Connections", "Registration"});
        Descriptors.Descriptor descriptor3 = descriptor2.getNestedTypes().get(0);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_CookieEntry_descriptor = descriptor3;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Endpoint_CookieEntry_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor3, new String[]{"Key", "Value"});
        Descriptors.Descriptor descriptor4 = getDescriptor().getMessageTypes().get(1);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_descriptor = descriptor4;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Registration_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor4, new String[]{"DeviceSerialNumber", "ProductId", "DeviceToken"});
        Descriptors.Descriptor descriptor5 = getDescriptor().getMessageTypes().get(2);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_descriptor = descriptor5;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AdditionalAttributes_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor5, new String[]{"Manufacturer", AssuranceConstants.DeviceInfoKeys.MODEL, "SerialNumber", "FirmwareVersion", "SoftwareVersion", "CustomIdentifier"});
        Descriptors.Descriptor descriptor6 = getDescriptor().getMessageTypes().get(3);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_descriptor = descriptor6;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Capability_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor6, new String[]{"Type", "Interface", ArmoredOutputStream.VERSION_HDR, "Properties", "Instance", "CapabilityResources", "AdditionalFields", "Semantics"});
        Descriptors.Descriptor descriptor7 = getDescriptor().getMessageTypes().get(4);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_descriptor = descriptor7;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Properties_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor7, new String[]{"Supported", "ProactivelyReported", "Retrievable", "NonControllable"});
        Descriptors.Descriptor descriptor8 = getDescriptor().getMessageTypes().get(5);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_descriptor = descriptor8;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_SupportedProperty_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor8, new String[]{"Name"});
        Descriptors.Descriptor descriptor9 = getDescriptor().getMessageTypes().get(6);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_descriptor = descriptor9;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_CapabilityResources_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor9, new String[]{"FriendlyNames"});
        Descriptors.Descriptor descriptor10 = getDescriptor().getMessageTypes().get(7);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_descriptor = descriptor10;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Connection_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor10, new String[]{"Type", "MacAddress", "HomeId", "NodeId", "Value"});
        Descriptors.Descriptor descriptor11 = getDescriptor().getMessageTypes().get(8);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_descriptor = descriptor11;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_Discover_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor11, new String[]{"Scope"});
        Descriptors.Descriptor descriptor12 = getDescriptor().getMessageTypes().get(9);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_descriptor = descriptor12;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DiscoverResponse_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor12, new String[]{"Endpoints"});
        Descriptors.Descriptor descriptor13 = getDescriptor().getMessageTypes().get(10);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_descriptor = descriptor13;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_AddOrUpdateReport_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor13, new String[]{"Endpoints", "Scope"});
        Descriptors.Descriptor descriptor14 = getDescriptor().getMessageTypes().get(11);
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_descriptor = descriptor14;
        internal_static_com_disney_wdpro_hawkeye_headless_agt_proto_v3_CapabilityInterfaces_DeleteReport_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(descriptor14, new String[]{"Endpoints", "Scope"});
        ScopeOuterClass.getDescriptor();
        Resources.getDescriptor();
        SemanticsOuterClass.getDescriptor();
    }
}
