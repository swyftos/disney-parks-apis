package com.google.protobuf;

import com.coroutines.InMobileRootLogCallback;
import com.looksery.sdk.domain.uriservice.LensTextInputConstants;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class p {
    private static final com.google.protobuf.q.b A;
    private static final k0.g B;
    private static final com.google.protobuf.q.b C;
    private static final k0.g D;
    private static final com.google.protobuf.q.b E;
    private static final k0.g F;
    private static final com.google.protobuf.q.b G;
    private static final k0.g H;
    private static final com.google.protobuf.q.b I;
    private static final k0.g J;
    private static final com.google.protobuf.q.b K;
    private static final k0.g L;
    private static final com.google.protobuf.q.b M;
    private static final k0.g N;
    private static final com.google.protobuf.q.b O;
    private static final k0.g P;
    private static final com.google.protobuf.q.b Q;
    private static final k0.g R;
    private static final com.google.protobuf.q.b S;
    private static final k0.g T;
    private static final com.google.protobuf.q.b U;
    private static final k0.g V;
    private static final com.google.protobuf.q.b W;
    private static final k0.g X;
    private static final com.google.protobuf.q.b Y;
    private static final k0.g Z;
    private static final com.google.protobuf.q.b a;
    private static final com.google.protobuf.q.b a0;
    private static final k0.g b;
    private static final k0.g b0;
    private static final com.google.protobuf.q.b c;
    private static final com.google.protobuf.q.b c0;
    private static final k0.g d;
    private static final k0.g d0;
    private static final com.google.protobuf.q.b e;
    private static final com.google.protobuf.q.b e0;
    private static final k0.g f;
    private static final k0.g f0;
    private static final com.google.protobuf.q.b g;
    private static final com.google.protobuf.q.b g0;
    private static final k0.g h;
    private static final k0.g h0;
    private static final com.google.protobuf.q.b i;
    private static final com.google.protobuf.q.b i0;
    private static final k0.g j;
    private static final k0.g j0;
    private static final com.google.protobuf.q.b k;
    private static final com.google.protobuf.q.b k0;
    private static final k0.g l;
    private static final k0.g l0;
    private static final com.google.protobuf.q.b m;
    private static com.google.protobuf.q.h m0 = com.google.protobuf.q.h.q(new String[]{"\n google/protobuf/descriptor.proto\u0012\u000fgoogle.protobuf\"M\n\u0011FileDescriptorSet\u00128\n\u0004file\u0018\u0001 \u0003(\u000b2$.google.protobuf.FileDescriptorProtoR\u0004file\"\u0098\u0005\n\u0013FileDescriptorProto\u0012\u0012\n\u0004name\u0018\u0001 \u0001(\tR\u0004name\u0012\u0018\n\u0007package\u0018\u0002 \u0001(\tR\u0007package\u0012\u001e\n\ndependency\u0018\u0003 \u0003(\tR\ndependency\u0012+\n\u0011public_dependency\u0018\n \u0003(\u0005R\u0010publicDependency\u0012'\n\u000fweak_dependency\u0018\u000b \u0003(\u0005R\u000eweakDependency\u0012C\n\fmessage_type\u0018\u0004 \u0003(\u000b2 .google.protobuf.DescriptorProtoR\u000bmessageType\u0012A\n\tenum_type\u0018\u0005 \u0003(\u000b2$.google.protobuf.EnumDescriptorProtoR\benumType\u0012A\n\u0007service\u0018\u0006 \u0003(\u000b2'.google.protobuf.ServiceDescriptorProtoR\u0007service\u0012C\n\textension\u0018\u0007 \u0003(\u000b2%.google.protobuf.FieldDescriptorProtoR\textension\u00126\n\u0007options\u0018\b \u0001(\u000b2\u001c.google.protobuf.FileOptionsR\u0007options\u0012I\n\u0010source_code_info\u0018\t \u0001(\u000b2\u001f.google.protobuf.SourceCodeInfoR\u000esourceCodeInfo\u0012\u0016\n\u0006syntax\u0018\f \u0001(\tR\u0006syntax\u00122\n\u0007edition\u0018\u000e \u0001(\u000e2\u0018.google.protobuf.EditionR\u0007edition\"¹\u0006\n\u000fDescriptorProto\u0012\u0012\n\u0004name\u0018\u0001 \u0001(\tR\u0004name\u0012;\n\u0005field\u0018\u0002 \u0003(\u000b2%.google.protobuf.FieldDescriptorProtoR\u0005field\u0012C\n\textension\u0018\u0006 \u0003(\u000b2%.google.protobuf.FieldDescriptorProtoR\textension\u0012A\n\u000bnested_type\u0018\u0003 \u0003(\u000b2 .google.protobuf.DescriptorProtoR\nnestedType\u0012A\n\tenum_type\u0018\u0004 \u0003(\u000b2$.google.protobuf.EnumDescriptorProtoR\benumType\u0012X\n\u000fextension_range\u0018\u0005 \u0003(\u000b2/.google.protobuf.DescriptorProto.ExtensionRangeR\u000eextensionRange\u0012D\n\noneof_decl\u0018\b \u0003(\u000b2%.google.protobuf.OneofDescriptorProtoR\toneofDecl\u00129\n\u0007options\u0018\u0007 \u0001(\u000b2\u001f.google.protobuf.MessageOptionsR\u0007options\u0012U\n\u000ereserved_range\u0018\t \u0003(\u000b2..google.protobuf.DescriptorProto.ReservedRangeR\rreservedRange\u0012#\n\rreserved_name\u0018\n \u0003(\tR\freservedName\u001az\n\u000eExtensionRange\u0012\u0014\n\u0005start\u0018\u0001 \u0001(\u0005R\u0005start\u0012\u0010\n\u0003end\u0018\u0002 \u0001(\u0005R\u0003end\u0012@\n\u0007options\u0018\u0003 \u0001(\u000b2&.google.protobuf.ExtensionRangeOptionsR\u0007options\u001a7\n\rReservedRange\u0012\u0014\n\u0005start\u0018\u0001 \u0001(\u0005R\u0005start\u0012\u0010\n\u0003end\u0018\u0002 \u0001(\u0005R\u0003end\"Ç\u0004\n\u0015ExtensionRangeOptions\u0012X\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOptionR\u0013uninterpretedOption\u0012Y\n\u000bdeclaration\u0018\u0002 \u0003(\u000b22.google.protobuf.ExtensionRangeOptions.DeclarationB\u0003\u0088\u0001\u0002R\u000bdeclaration\u00127\n\bfeatures\u00182 \u0001(\u000b2\u001b.google.protobuf.FeatureSetR\bfeatures\u0012h\n\fverification\u0018\u0003 \u0001(\u000e28.google.protobuf.ExtensionRangeOptions.VerificationState:\nUNVERIFIEDR\fverification\u001a\u0094\u0001\n\u000bDeclaration\u0012\u0016\n\u0006number\u0018\u0001 \u0001(\u0005R\u0006number\u0012\u001b\n\tfull_name\u0018\u0002 \u0001(\tR\bfullName\u0012\u0012\n\u0004type\u0018\u0003 \u0001(\tR\u0004type\u0012\u001a\n\breserved\u0018\u0005 \u0001(\bR\breserved\u0012\u001a\n\brepeated\u0018\u0006 \u0001(\bR\brepeatedJ\u0004\b\u0004\u0010\u0005\"4\n\u0011VerificationState\u0012\u000f\n\u000bDECLARATION\u0010\u0000\u0012\u000e\n\nUNVERIFIED\u0010\u0001*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002\"Á\u0006\n\u0014FieldDescriptorProto\u0012\u0012\n\u0004name\u0018\u0001 \u0001(\tR\u0004name\u0012\u0016\n\u0006number\u0018\u0003 \u0001(\u0005R\u0006number\u0012A\n\u0005label\u0018\u0004 \u0001(\u000e2+.google.protobuf.FieldDescriptorProto.LabelR\u0005label\u0012>\n\u0004type\u0018\u0005 \u0001(\u000e2*.google.protobuf.FieldDescriptorProto.TypeR\u0004type\u0012\u001b\n\ttype_name\u0018\u0006 \u0001(\tR\btypeName\u0012\u001a\n\bextendee\u0018\u0002 \u0001(\tR\bextendee\u0012#\n\rdefault_value\u0018\u0007 \u0001(\tR\fdefaultValue\u0012\u001f\n\u000boneof_index\u0018\t \u0001(\u0005R\noneofIndex\u0012\u001b\n\tjson_name\u0018\n \u0001(\tR\bjsonName\u00127\n\u0007options\u0018\b \u0001(\u000b2\u001d.google.protobuf.FieldOptionsR\u0007options\u0012'\n\u000fproto3_optional\u0018\u0011 \u0001(\bR\u000eproto3Optional\"¶\u0002\n\u0004Type\u0012\u000f\n\u000bTYPE_DOUBLE\u0010\u0001\u0012\u000e\n\nTYPE_FLOAT\u0010\u0002\u0012\u000e\n\nTYPE_INT64\u0010\u0003\u0012\u000f\n\u000bTYPE_UINT64\u0010\u0004\u0012\u000e\n\nTYPE_INT32\u0010\u0005\u0012\u0010\n\fTYPE_FIXED64\u0010\u0006\u0012\u0010\n\fTYPE_FIXED32\u0010\u0007\u0012\r\n\tTYPE_BOOL\u0010\b\u0012\u000f\n\u000bTYPE_STRING\u0010\t\u0012\u000e\n\nTYPE_GROUP\u0010\n\u0012\u0010\n\fTYPE_MESSAGE\u0010\u000b\u0012\u000e\n\nTYPE_BYTES\u0010\f\u0012\u000f\n\u000bTYPE_UINT32\u0010\r\u0012\r\n\tTYPE_ENUM\u0010\u000e\u0012\u0011\n\rTYPE_SFIXED32\u0010\u000f\u0012\u0011\n\rTYPE_SFIXED64\u0010\u0010\u0012\u000f\n\u000bTYPE_SINT32\u0010\u0011\u0012\u000f\n\u000bTYPE_SINT64\u0010\u0012\"C\n\u0005Label\u0012\u0012\n\u000eLABEL_OPTIONAL\u0010\u0001\u0012\u0012\n\u000eLABEL_REPEATED\u0010\u0003\u0012\u0012\n\u000eLABEL_REQUIRED\u0010\u0002\"c\n\u0014OneofDescriptorProto\u0012\u0012\n\u0004name\u0018\u0001 \u0001(\tR\u0004name\u00127\n\u0007options\u0018\u0002 \u0001(\u000b2\u001d.google.protobuf.OneofOptionsR\u0007options\"ã\u0002\n\u0013EnumDescriptorProto\u0012\u0012\n\u0004name\u0018\u0001 \u0001(\tR\u0004name\u0012?\n\u0005value\u0018\u0002 \u0003(\u000b2).google.protobuf.EnumValueDescriptorProtoR\u0005value\u00126\n\u0007options\u0018\u0003 \u0001(\u000b2\u001c.google.protobuf.EnumOptionsR\u0007options\u0012]\n\u000ereserved_range\u0018\u0004 \u0003(\u000b26.google.protobuf.EnumDescriptorProto.EnumReservedRangeR\rreservedRange\u0012#\n\rreserved_name\u0018\u0005 \u0003(\tR\freservedName\u001a;\n\u0011EnumReservedRange\u0012\u0014\n\u0005start\u0018\u0001 \u0001(\u0005R\u0005start\u0012\u0010\n\u0003end\u0018\u0002 \u0001(\u0005R\u0003end\"\u0083\u0001\n\u0018EnumValueDescriptorProto\u0012\u0012\n\u0004name\u0018\u0001 \u0001(\tR\u0004name\u0012\u0016\n\u0006number\u0018\u0002 \u0001(\u0005R\u0006number\u0012;\n\u0007options\u0018\u0003 \u0001(\u000b2!.google.protobuf.EnumValueOptionsR\u0007options\"§\u0001\n\u0016ServiceDescriptorProto\u0012\u0012\n\u0004name\u0018\u0001 \u0001(\tR\u0004name\u0012>\n\u0006method\u0018\u0002 \u0003(\u000b2&.google.protobuf.MethodDescriptorProtoR\u0006method\u00129\n\u0007options\u0018\u0003 \u0001(\u000b2\u001f.google.protobuf.ServiceOptionsR\u0007options\"\u0089\u0002\n\u0015MethodDescriptorProto\u0012\u0012\n\u0004name\u0018\u0001 \u0001(\tR\u0004name\u0012\u001d\n\ninput_type\u0018\u0002 \u0001(\tR\tinputType\u0012\u001f\n\u000boutput_type\u0018\u0003 \u0001(\tR\noutputType\u00128\n\u0007options\u0018\u0004 \u0001(\u000b2\u001e.google.protobuf.MethodOptionsR\u0007options\u00120\n\u0010client_streaming\u0018\u0005 \u0001(\b:\u0005falseR\u000fclientStreaming\u00120\n\u0010server_streaming\u0018\u0006 \u0001(\b:\u0005falseR\u000fserverStreaming\"Ê\t\n\u000bFileOptions\u0012!\n\fjava_package\u0018\u0001 \u0001(\tR\u000bjavaPackage\u00120\n\u0014java_outer_classname\u0018\b \u0001(\tR\u0012javaOuterClassname\u00125\n\u0013java_multiple_files\u0018\n \u0001(\b:\u0005falseR\u0011javaMultipleFiles\u0012D\n\u001djava_generate_equals_and_hash\u0018\u0014 \u0001(\bB\u0002\u0018\u0001R\u0019javaGenerateEqualsAndHash\u0012:\n\u0016java_string_check_utf8\u0018\u001b \u0001(\b:\u0005falseR\u0013javaStringCheckUtf8\u0012S\n\foptimize_for\u0018\t \u0001(\u000e2).google.protobuf.FileOptions.OptimizeMode:\u0005SPEEDR\u000boptimizeFor\u0012\u001d\n\ngo_package\u0018\u000b \u0001(\tR\tgoPackage\u00125\n\u0013cc_generic_services\u0018\u0010 \u0001(\b:\u0005falseR\u0011ccGenericServices\u00129\n\u0015java_generic_services\u0018\u0011 \u0001(\b:\u0005falseR\u0013javaGenericServices\u00125\n\u0013py_generic_services\u0018\u0012 \u0001(\b:\u0005falseR\u0011pyGenericServices\u00127\n\u0014php_generic_services\u0018* \u0001(\b:\u0005falseR\u0012phpGenericServices\u0012%\n\ndeprecated\u0018\u0017 \u0001(\b:\u0005falseR\ndeprecated\u0012.\n\u0010cc_enable_arenas\u0018\u001f \u0001(\b:\u0004trueR\u000eccEnableArenas\u0012*\n\u0011objc_class_prefix\u0018$ \u0001(\tR\u000fobjcClassPrefix\u0012)\n\u0010csharp_namespace\u0018% \u0001(\tR\u000fcsharpNamespace\u0012!\n\fswift_prefix\u0018' \u0001(\tR\u000bswiftPrefix\u0012(\n\u0010php_class_prefix\u0018( \u0001(\tR\u000ephpClassPrefix\u0012#\n\rphp_namespace\u0018) \u0001(\tR\fphpNamespace\u00124\n\u0016php_metadata_namespace\u0018, \u0001(\tR\u0014phpMetadataNamespace\u0012!\n\fruby_package\u0018- \u0001(\tR\u000brubyPackage\u00127\n\bfeatures\u00182 \u0001(\u000b2\u001b.google.protobuf.FeatureSetR\bfeatures\u0012X\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOptionR\u0013uninterpretedOption\":\n\fOptimizeMode\u0012\t\n\u0005SPEED\u0010\u0001\u0012\r\n\tCODE_SIZE\u0010\u0002\u0012\u0010\n\fLITE_RUNTIME\u0010\u0003*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002J\u0004\b&\u0010'\"ô\u0003\n\u000eMessageOptions\u0012<\n\u0017message_set_wire_format\u0018\u0001 \u0001(\b:\u0005falseR\u0014messageSetWireFormat\u0012L\n\u001fno_standard_descriptor_accessor\u0018\u0002 \u0001(\b:\u0005falseR\u001cnoStandardDescriptorAccessor\u0012%\n\ndeprecated\u0018\u0003 \u0001(\b:\u0005falseR\ndeprecated\u0012\u001b\n\tmap_entry\u0018\u0007 \u0001(\bR\bmapEntry\u0012V\n&deprecated_legacy_json_field_conflicts\u0018\u000b \u0001(\bB\u0002\u0018\u0001R\"deprecatedLegacyJsonFieldConflicts\u00127\n\bfeatures\u0018\f \u0001(\u000b2\u001b.google.protobuf.FeatureSetR\bfeatures\u0012X\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOptionR\u0013uninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002J\u0004\b\u0004\u0010\u0005J\u0004\b\u0005\u0010\u0006J\u0004\b\u0006\u0010\u0007J\u0004\b\b\u0010\tJ\u0004\b\t\u0010\n\"\u00ad\n\n\fFieldOptions\u0012A\n\u0005ctype\u0018\u0001 \u0001(\u000e2#.google.protobuf.FieldOptions.CType:\u0006STRINGR\u0005ctype\u0012\u0016\n\u0006packed\u0018\u0002 \u0001(\bR\u0006packed\u0012G\n\u0006jstype\u0018\u0006 \u0001(\u000e2$.google.protobuf.FieldOptions.JSType:\tJS_NORMALR\u0006jstype\u0012\u0019\n\u0004lazy\u0018\u0005 \u0001(\b:\u0005falseR\u0004lazy\u0012.\n\u000funverified_lazy\u0018\u000f \u0001(\b:\u0005falseR\u000eunverifiedLazy\u0012%\n\ndeprecated\u0018\u0003 \u0001(\b:\u0005falseR\ndeprecated\u0012\u0019\n\u0004weak\u0018\n \u0001(\b:\u0005falseR\u0004weak\u0012(\n\fdebug_redact\u0018\u0010 \u0001(\b:\u0005falseR\u000bdebugRedact\u0012K\n\tretention\u0018\u0011 \u0001(\u000e2-.google.protobuf.FieldOptions.OptionRetentionR\tretention\u0012H\n\u0007targets\u0018\u0013 \u0003(\u000e2..google.protobuf.FieldOptions.OptionTargetTypeR\u0007targets\u0012W\n\u0010edition_defaults\u0018\u0014 \u0003(\u000b2,.google.protobuf.FieldOptions.EditionDefaultR\u000feditionDefaults\u00127\n\bfeatures\u0018\u0015 \u0001(\u000b2\u001b.google.protobuf.FeatureSetR\bfeatures\u0012X\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOptionR\u0013uninterpretedOption\u001aZ\n\u000eEditionDefault\u00122\n\u0007edition\u0018\u0003 \u0001(\u000e2\u0018.google.protobuf.EditionR\u0007edition\u0012\u0014\n\u0005value\u0018\u0002 \u0001(\tR\u0005value\"/\n\u0005CType\u0012\n\n\u0006STRING\u0010\u0000\u0012\b\n\u0004CORD\u0010\u0001\u0012\u0010\n\fSTRING_PIECE\u0010\u0002\"5\n\u0006JSType\u0012\r\n\tJS_NORMAL\u0010\u0000\u0012\r\n\tJS_STRING\u0010\u0001\u0012\r\n\tJS_NUMBER\u0010\u0002\"U\n\u000fOptionRetention\u0012\u0015\n\u0011RETENTION_UNKNOWN\u0010\u0000\u0012\u0015\n\u0011RETENTION_RUNTIME\u0010\u0001\u0012\u0014\n\u0010RETENTION_SOURCE\u0010\u0002\"\u008c\u0002\n\u0010OptionTargetType\u0012\u0017\n\u0013TARGET_TYPE_UNKNOWN\u0010\u0000\u0012\u0014\n\u0010TARGET_TYPE_FILE\u0010\u0001\u0012\u001f\n\u001bTARGET_TYPE_EXTENSION_RANGE\u0010\u0002\u0012\u0017\n\u0013TARGET_TYPE_MESSAGE\u0010\u0003\u0012\u0015\n\u0011TARGET_TYPE_FIELD\u0010\u0004\u0012\u0015\n\u0011TARGET_TYPE_ONEOF\u0010\u0005\u0012\u0014\n\u0010TARGET_TYPE_ENUM\u0010\u0006\u0012\u001a\n\u0016TARGET_TYPE_ENUM_ENTRY\u0010\u0007\u0012\u0017\n\u0013TARGET_TYPE_SERVICE\u0010\b\u0012\u0016\n\u0012TARGET_TYPE_METHOD\u0010\t*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002J\u0004\b\u0004\u0010\u0005J\u0004\b\u0012\u0010\u0013\"¬\u0001\n\fOneofOptions\u00127\n\bfeatures\u0018\u0001 \u0001(\u000b2\u001b.google.protobuf.FeatureSetR\bfeatures\u0012X\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOptionR\u0013uninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002\"Ñ\u0002\n\u000bEnumOptions\u0012\u001f\n\u000ballow_alias\u0018\u0002 \u0001(\bR\nallowAlias\u0012%\n\ndeprecated\u0018\u0003 \u0001(\b:\u0005falseR\ndeprecated\u0012V\n&deprecated_legacy_json_field_conflicts\u0018\u0006 \u0001(\bB\u0002\u0018\u0001R\"deprecatedLegacyJsonFieldConflicts\u00127\n\bfeatures\u0018\u0007 \u0001(\u000b2\u001b.google.protobuf.FeatureSetR\bfeatures\u0012X\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOptionR\u0013uninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002J\u0004\b\u0005\u0010\u0006\"\u0081\u0002\n\u0010EnumValueOptions\u0012%\n\ndeprecated\u0018\u0001 \u0001(\b:\u0005falseR\ndeprecated\u00127\n\bfeatures\u0018\u0002 \u0001(\u000b2\u001b.google.protobuf.FeatureSetR\bfeatures\u0012(\n\fdebug_redact\u0018\u0003 \u0001(\b:\u0005falseR\u000bdebugRedact\u0012X\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOptionR\u0013uninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002\"Õ\u0001\n\u000eServiceOptions\u00127\n\bfeatures\u0018\" \u0001(\u000b2\u001b.google.protobuf.FeatureSetR\bfeatures\u0012%\n\ndeprecated\u0018! \u0001(\b:\u0005falseR\ndeprecated\u0012X\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOptionR\u0013uninterpretedOption*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002\"\u0099\u0003\n\rMethodOptions\u0012%\n\ndeprecated\u0018! \u0001(\b:\u0005falseR\ndeprecated\u0012q\n\u0011idempotency_level\u0018\" \u0001(\u000e2/.google.protobuf.MethodOptions.IdempotencyLevel:\u0013IDEMPOTENCY_UNKNOWNR\u0010idempotencyLevel\u00127\n\bfeatures\u0018# \u0001(\u000b2\u001b.google.protobuf.FeatureSetR\bfeatures\u0012X\n\u0014uninterpreted_option\u0018ç\u0007 \u0003(\u000b2$.google.protobuf.UninterpretedOptionR\u0013uninterpretedOption\"P\n\u0010IdempotencyLevel\u0012\u0017\n\u0013IDEMPOTENCY_UNKNOWN\u0010\u0000\u0012\u0013\n\u000fNO_SIDE_EFFECTS\u0010\u0001\u0012\u000e\n\nIDEMPOTENT\u0010\u0002*\t\bè\u0007\u0010\u0080\u0080\u0080\u0080\u0002\"\u009a\u0003\n\u0013UninterpretedOption\u0012A\n\u0004name\u0018\u0002 \u0003(\u000b2-.google.protobuf.UninterpretedOption.NamePartR\u0004name\u0012)\n\u0010identifier_value\u0018\u0003 \u0001(\tR\u000fidentifierValue\u0012,\n\u0012positive_int_value\u0018\u0004 \u0001(\u0004R\u0010positiveIntValue\u0012,\n\u0012negative_int_value\u0018\u0005 \u0001(\u0003R\u0010negativeIntValue\u0012!\n\fdouble_value\u0018\u0006 \u0001(\u0001R\u000bdoubleValue\u0012!\n\fstring_value\u0018\u0007 \u0001(\fR\u000bstringValue\u0012'\n\u000faggregate_value\u0018\b \u0001(\tR\u000eaggregateValue\u001aJ\n\bNamePart\u0012\u001b\n\tname_part\u0018\u0001 \u0002(\tR\bnamePart\u0012!\n\fis_extension\u0018\u0002 \u0002(\bR\u000bisExtension\"ü\t\n\nFeatureSet\u0012\u008b\u0001\n\u000efield_presence\u0018\u0001 \u0001(\u000e2).google.protobuf.FeatureSet.FieldPresenceB9\u0088\u0001\u0001\u0098\u0001\u0004\u0098\u0001\u0001¢\u0001\r\u0012\bEXPLICIT\u0018æ\u0007¢\u0001\r\u0012\bIMPLICIT\u0018ç\u0007¢\u0001\r\u0012\bEXPLICIT\u0018è\u0007R\rfieldPresence\u0012f\n\tenum_type\u0018\u0002 \u0001(\u000e2$.google.protobuf.FeatureSet.EnumTypeB#\u0088\u0001\u0001\u0098\u0001\u0006\u0098\u0001\u0001¢\u0001\u000b\u0012\u0006CLOSED\u0018æ\u0007¢\u0001\t\u0012\u0004OPEN\u0018ç\u0007R\benumType\u0012\u0092\u0001\n\u0017repeated_field_encoding\u0018\u0003 \u0001(\u000e21.google.protobuf.FeatureSet.RepeatedFieldEncodingB'\u0088\u0001\u0001\u0098\u0001\u0004\u0098\u0001\u0001¢\u0001\r\u0012\bEXPANDED\u0018æ\u0007¢\u0001\u000b\u0012\u0006PACKED\u0018ç\u0007R\u0015repeatedFieldEncoding\u0012x\n\u000futf8_validation\u0018\u0004 \u0001(\u000e2*.google.protobuf.FeatureSet.Utf8ValidationB#\u0088\u0001\u0001\u0098\u0001\u0004\u0098\u0001\u0001¢\u0001\t\u0012\u0004NONE\u0018æ\u0007¢\u0001\u000b\u0012\u0006VERIFY\u0018ç\u0007R\u000eutf8Validation\u0012x\n\u0010message_encoding\u0018\u0005 \u0001(\u000e2+.google.protobuf.FeatureSet.MessageEncodingB \u0088\u0001\u0001\u0098\u0001\u0004\u0098\u0001\u0001¢\u0001\u0014\u0012\u000fLENGTH_PREFIXED\u0018æ\u0007R\u000fmessageEncoding\u0012|\n\u000bjson_format\u0018\u0006 \u0001(\u000e2&.google.protobuf.FeatureSet.JsonFormatB3\u0088\u0001\u0001\u0098\u0001\u0003\u0098\u0001\u0006\u0098\u0001\u0001¢\u0001\u0017\u0012\u0012LEGACY_BEST_EFFORT\u0018æ\u0007¢\u0001\n\u0012\u0005ALLOW\u0018ç\u0007R\njsonFormat\"\\\n\rFieldPresence\u0012\u001a\n\u0016FIELD_PRESENCE_UNKNOWN\u0010\u0000\u0012\f\n\bEXPLICIT\u0010\u0001\u0012\f\n\bIMPLICIT\u0010\u0002\u0012\u0013\n\u000fLEGACY_REQUIRED\u0010\u0003\"7\n\bEnumType\u0012\u0015\n\u0011ENUM_TYPE_UNKNOWN\u0010\u0000\u0012\b\n\u0004OPEN\u0010\u0001\u0012\n\n\u0006CLOSED\u0010\u0002\"V\n\u0015RepeatedFieldEncoding\u0012#\n\u001fREPEATED_FIELD_ENCODING_UNKNOWN\u0010\u0000\u0012\n\n\u0006PACKED\u0010\u0001\u0012\f\n\bEXPANDED\u0010\u0002\"C\n\u000eUtf8Validation\u0012\u001b\n\u0017UTF8_VALIDATION_UNKNOWN\u0010\u0000\u0012\b\n\u0004NONE\u0010\u0001\u0012\n\n\u0006VERIFY\u0010\u0002\"S\n\u000fMessageEncoding\u0012\u001c\n\u0018MESSAGE_ENCODING_UNKNOWN\u0010\u0000\u0012\u0013\n\u000fLENGTH_PREFIXED\u0010\u0001\u0012\r\n\tDELIMITED\u0010\u0002\"H\n\nJsonFormat\u0012\u0017\n\u0013JSON_FORMAT_UNKNOWN\u0010\u0000\u0012\t\n\u0005ALLOW\u0010\u0001\u0012\u0016\n\u0012LEGACY_BEST_EFFORT\u0010\u0002*\u0006\bè\u0007\u0010é\u0007*\u0006\bé\u0007\u0010ê\u0007*\u0006\b\u008bN\u0010\u0090NJ\u0006\bç\u0007\u0010è\u0007\"þ\u0002\n\u0012FeatureSetDefaults\u0012X\n\bdefaults\u0018\u0001 \u0003(\u000b2<.google.protobuf.FeatureSetDefaults.FeatureSetEditionDefaultR\bdefaults\u0012A\n\u000fminimum_edition\u0018\u0004 \u0001(\u000e2\u0018.google.protobuf.EditionR\u000eminimumEdition\u0012A\n\u000fmaximum_edition\u0018\u0005 \u0001(\u000e2\u0018.google.protobuf.EditionR\u000emaximumEdition\u001a\u0087\u0001\n\u0018FeatureSetEditionDefault\u00122\n\u0007edition\u0018\u0003 \u0001(\u000e2\u0018.google.protobuf.EditionR\u0007edition\u00127\n\bfeatures\u0018\u0002 \u0001(\u000b2\u001b.google.protobuf.FeatureSetR\bfeatures\"§\u0002\n\u000eSourceCodeInfo\u0012D\n\blocation\u0018\u0001 \u0003(\u000b2(.google.protobuf.SourceCodeInfo.LocationR\blocation\u001aÎ\u0001\n\bLocation\u0012\u0016\n\u0004path\u0018\u0001 \u0003(\u0005B\u0002\u0010\u0001R\u0004path\u0012\u0016\n\u0004span\u0018\u0002 \u0003(\u0005B\u0002\u0010\u0001R\u0004span\u0012)\n\u0010leading_comments\u0018\u0003 \u0001(\tR\u000fleadingComments\u0012+\n\u0011trailing_comments\u0018\u0004 \u0001(\tR\u0010trailingComments\u0012:\n\u0019leading_detached_comments\u0018\u0006 \u0003(\tR\u0017leadingDetachedComments\"Ð\u0002\n\u0011GeneratedCodeInfo\u0012M\n\nannotation\u0018\u0001 \u0003(\u000b2-.google.protobuf.GeneratedCodeInfo.AnnotationR\nannotation\u001aë\u0001\n\nAnnotation\u0012\u0016\n\u0004path\u0018\u0001 \u0003(\u0005B\u0002\u0010\u0001R\u0004path\u0012\u001f\n\u000bsource_file\u0018\u0002 \u0001(\tR\nsourceFile\u0012\u0014\n\u0005begin\u0018\u0003 \u0001(\u0005R\u0005begin\u0012\u0010\n\u0003end\u0018\u0004 \u0001(\u0005R\u0003end\u0012R\n\bsemantic\u0018\u0005 \u0001(\u000e26.google.protobuf.GeneratedCodeInfo.Annotation.SemanticR\bsemantic\"(\n\bSemantic\u0012\b\n\u0004NONE\u0010\u0000\u0012\u0007\n\u0003SET\u0010\u0001\u0012\t\n\u0005ALIAS\u0010\u0002*ê\u0001\n\u0007Edition\u0012\u0013\n\u000fEDITION_UNKNOWN\u0010\u0000\u0012\u0013\n\u000eEDITION_PROTO2\u0010æ\u0007\u0012\u0013\n\u000eEDITION_PROTO3\u0010ç\u0007\u0012\u0011\n\fEDITION_2023\u0010è\u0007\u0012\u0017\n\u0013EDITION_1_TEST_ONLY\u0010\u0001\u0012\u0017\n\u0013EDITION_2_TEST_ONLY\u0010\u0002\u0012\u001d\n\u0017EDITION_99997_TEST_ONLY\u0010\u009d\u008d\u0006\u0012\u001d\n\u0017EDITION_99998_TEST_ONLY\u0010\u009e\u008d\u0006\u0012\u001d\n\u0017EDITION_99999_TEST_ONLY\u0010\u009f\u008d\u0006B~\n\u0013com.google.protobufB\u0010DescriptorProtosH\u0001Z-google.golang.org/protobuf/types/descriptorpbø\u0001\u0001¢\u0002\u0003GPBª\u0002\u001aGoogle.Protobuf.Reflection"}, new com.google.protobuf.q.h[0]);
    private static final k0.g n;
    private static final com.google.protobuf.q.b o;
    private static final k0.g p;
    private static final com.google.protobuf.q.b q;
    private static final k0.g r;
    private static final com.google.protobuf.q.b s;
    private static final k0.g t;
    private static final com.google.protobuf.q.b u;
    private static final k0.g v;
    private static final com.google.protobuf.q.b w;
    private static final k0.g x;
    private static final com.google.protobuf.q.b y;
    private static final k0.g z;

    public static final class b extends k0 implements n1 {
        private static final b n = new b();

        @Deprecated
        public static final y1<b> o = new a();
        private static final long serialVersionUID = 0;
        private int b;
        private volatile Object c;
        private List<j> d;
        private List<j> e;
        private List<b> f;
        private List<d> g;
        private List<c> h;
        private List<q> i;
        private n j;
        private List<d> k;
        private t0 l;
        private byte m;

        class a extends com.google.protobuf.c<b> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public b j(com.google.protobuf.k kVar, z zVar) throws n0 {
                C0012b c0012bL0 = b.L0();
                try {
                    c0012bL0.mergeFrom(kVar, zVar);
                    return c0012bL0.buildPartial();
                } catch (n0 e) {
                    throw e.k(c0012bL0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(c0012bL0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(c0012bL0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        public static final class c extends k0 implements n1 {
            private static final c g = new c();

            @Deprecated
            public static final y1<c> h = new a();
            private static final long serialVersionUID = 0;
            private int b;
            private int c;
            private int d;
            private h e;
            private byte f;

            class a extends com.google.protobuf.c<c> {
                a() {
                }

                @Override // com.google.protobuf.y1
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public c j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    C0013b c0013bA0 = c.a0();
                    try {
                        c0013bA0.mergeFrom(kVar, zVar);
                        return c0013bA0.buildPartial();
                    } catch (n0 e) {
                        throw e.k(c0013bA0.buildPartial());
                    } catch (v2 e2) {
                        throw e2.a().k(c0013bA0.buildPartial());
                    } catch (IOException e3) {
                        throw new n0(e3).k(c0013bA0.buildPartial());
                    }
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                    return super.a(bArr);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                    return super.b(jVar, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                    return super.c(jVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                    return super.d(kVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                    return super.e(inputStream, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                    return super.f(kVar, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                    return super.g(inputStream);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                    return super.h(inputStream, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                    return super.i(byteBuffer);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                    return super.k(inputStream);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                    return super.l(byteBuffer, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                    return super.m(bArr, zVar);
                }
            }

            static /* synthetic */ int O(c cVar, int i) {
                int i2 = i | cVar.b;
                cVar.b = i2;
                return i2;
            }

            public static c R() {
                return g;
            }

            public static C0013b a0() {
                return g.toBuilder();
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return p.g;
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
            public c getDefaultInstanceForType() {
                return g;
            }

            public int T() {
                return this.d;
            }

            public h U() {
                h hVar = this.e;
                return hVar == null ? h.e0() : hVar;
            }

            public int V() {
                return this.c;
            }

            public boolean W() {
                return (this.b & 2) != 0;
            }

            public boolean X() {
                return (this.b & 4) != 0;
            }

            public boolean Z() {
                return (this.b & 1) != 0;
            }

            @Override // com.google.protobuf.k1
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public C0013b newBuilderForType() {
                return a0();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.k0
            /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
            public C0013b y(k0.c cVar) {
                return new C0013b(cVar);
            }

            @Override // com.google.protobuf.k1
            /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
            public C0013b toBuilder() {
                return this == g ? new C0013b() : new C0013b().T(this);
            }

            @Override // com.google.protobuf.a
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return super.equals(obj);
                }
                c cVar = (c) obj;
                if (Z() != cVar.Z()) {
                    return false;
                }
                if ((Z() && V() != cVar.V()) || W() != cVar.W()) {
                    return false;
                }
                if ((!W() || T() == cVar.T()) && X() == cVar.X()) {
                    return (!X() || U().equals(cVar.U())) && getUnknownFields().equals(cVar.getUnknownFields());
                }
                return false;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.k1
            public y1<c> getParserForType() {
                return h;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iX = (this.b & 1) != 0 ? com.google.protobuf.m.x(1, this.c) : 0;
                if ((this.b & 2) != 0) {
                    iX += com.google.protobuf.m.x(2, this.d);
                }
                if ((this.b & 4) != 0) {
                    iX += com.google.protobuf.m.G(3, U());
                }
                int serializedSize = iX + getUnknownFields().getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.a
            public int hashCode() {
                int i = this.memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (Z()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + V();
                }
                if (W()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + T();
                }
                if (X()) {
                    iHashCode = (((iHashCode * 37) + 3) * 53) + U().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
            public final boolean isInitialized() {
                byte b = this.f;
                if (b == 1) {
                    return true;
                }
                if (b == 0) {
                    return false;
                }
                if (!X() || U().isInitialized()) {
                    this.f = (byte) 1;
                    return true;
                }
                this.f = (byte) 0;
                return false;
            }

            @Override // com.google.protobuf.k0
            protected k0.g r() {
                return p.h.d(c.class, C0013b.class);
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                if ((this.b & 1) != 0) {
                    mVar.F0(1, this.c);
                }
                if ((this.b & 2) != 0) {
                    mVar.F0(2, this.d);
                }
                if ((this.b & 4) != 0) {
                    mVar.J0(3, U());
                }
                getUnknownFields().writeTo(mVar);
            }

            @Override // com.google.protobuf.k0
            protected Object z(k0.h hVar) {
                return new c();
            }

            /* JADX INFO: renamed from: com.google.protobuf.p$b$c$b, reason: collision with other inner class name */
            public static final class C0013b extends k0.b<C0013b> implements n1 {
                private int a;
                private int b;
                private int c;
                private h d;
                private l2<h, h.b, Object> e;

                private void G(c cVar) {
                    int i;
                    int i2 = this.a;
                    if ((i2 & 1) != 0) {
                        cVar.c = this.b;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if ((i2 & 2) != 0) {
                        cVar.d = this.c;
                        i |= 2;
                    }
                    if ((i2 & 4) != 0) {
                        l2<h, h.b, Object> l2Var = this.e;
                        cVar.e = l2Var == null ? this.d : (h) l2Var.b();
                        i |= 4;
                    }
                    c.O(cVar, i);
                }

                private l2<h, h.b, Object> P() {
                    if (this.e == null) {
                        this.e = new l2<>(N(), p(), w());
                        this.d = null;
                    }
                    return this.e;
                }

                private void R() {
                    if (k0.alwaysUseFieldBuilders) {
                        P();
                    }
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
                public C0013b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (C0013b) super.addRepeatedField(gVar, obj);
                }

                @Override // com.google.protobuf.k1.a
                /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
                public c build() {
                    c cVarBuildPartial = buildPartial();
                    if (cVarBuildPartial.isInitialized()) {
                        return cVarBuildPartial;
                    }
                    throw com.google.protobuf.a.AbstractC0006a.k(cVarBuildPartial);
                }

                @Override // com.google.protobuf.k1.a
                /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
                public c buildPartial() {
                    c cVar = new c(this);
                    if (this.a != 0) {
                        G(cVar);
                    }
                    y();
                    return cVar;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
                public C0013b mo352clear() {
                    super.mo352clear();
                    this.a = 0;
                    this.b = 0;
                    this.c = 0;
                    this.d = null;
                    l2<h, h.b, Object> l2Var = this.e;
                    if (l2Var != null) {
                        l2Var.d();
                        this.e = null;
                    }
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
                public C0013b clearField(com.google.protobuf.q.g gVar) {
                    return (C0013b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
                public C0013b mo353clearOneof(com.google.protobuf.q.l lVar) {
                    return (C0013b) super.mo353clearOneof(lVar);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
                /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
                public C0013b mo348clone() {
                    return (C0013b) super.mo348clone();
                }

                @Override // com.google.protobuf.l1
                /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
                public c getDefaultInstanceForType() {
                    return c.R();
                }

                public h N() {
                    l2<h, h.b, Object> l2Var = this.e;
                    if (l2Var != null) {
                        return (h) l2Var.f();
                    }
                    h hVar = this.d;
                    return hVar == null ? h.e0() : hVar;
                }

                public h.b O() {
                    this.a |= 4;
                    z();
                    return (h.b) P().e();
                }

                public boolean Q() {
                    return (this.a & 4) != 0;
                }

                @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
                /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
                public C0013b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 8) {
                                        this.b = kVar.z();
                                        this.a |= 1;
                                    } else if (iL == 16) {
                                        this.c = kVar.z();
                                        this.a |= 2;
                                    } else if (iL == 26) {
                                        kVar.C(P().e(), zVar);
                                        this.a |= 4;
                                    } else if (!super.A(kVar, zVar, iL)) {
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

                public C0013b T(c cVar) {
                    if (cVar == c.R()) {
                        return this;
                    }
                    if (cVar.Z()) {
                        a0(cVar.V());
                    }
                    if (cVar.W()) {
                        X(cVar.T());
                    }
                    if (cVar.X()) {
                        V(cVar.U());
                    }
                    mo354mergeUnknownFields(cVar.getUnknownFields());
                    z();
                    return this;
                }

                @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
                public C0013b mergeFrom(h1 h1Var) {
                    if (h1Var instanceof c) {
                        return T((c) h1Var);
                    }
                    super.mergeFrom(h1Var);
                    return this;
                }

                public C0013b V(h hVar) {
                    h hVar2;
                    l2<h, h.b, Object> l2Var = this.e;
                    if (l2Var != null) {
                        l2Var.h(hVar);
                    } else if ((this.a & 4) == 0 || (hVar2 = this.d) == null || hVar2 == h.e0()) {
                        this.d = hVar;
                    } else {
                        O().q0(hVar);
                    }
                    if (this.d != null) {
                        this.a |= 4;
                        z();
                    }
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
                public final C0013b mo354mergeUnknownFields(x2 x2Var) {
                    return (C0013b) super.mo354mergeUnknownFields(x2Var);
                }

                public C0013b X(int i) {
                    this.c = i;
                    this.a |= 2;
                    z();
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
                public C0013b setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (C0013b) super.setField(gVar, obj);
                }

                @Override // com.google.protobuf.k0.b
                /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
                public C0013b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (C0013b) super.setRepeatedField(gVar, i, obj);
                }

                public C0013b a0(int i) {
                    this.b = i;
                    this.a |= 1;
                    z();
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
                public final C0013b setUnknownFields(x2 x2Var) {
                    return (C0013b) super.setUnknownFields(x2Var);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
                public com.google.protobuf.q.b getDescriptorForType() {
                    return p.g;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
                public final boolean isInitialized() {
                    return !Q() || N().isInitialized();
                }

                @Override // com.google.protobuf.k0.b
                protected k0.g r() {
                    return p.h.d(c.class, C0013b.class);
                }

                private C0013b() {
                    R();
                }

                private C0013b(k0.c cVar) {
                    super(cVar);
                    R();
                }
            }

            private c(k0.b<?> bVar) {
                super(bVar);
                this.c = 0;
                this.d = 0;
                this.f = (byte) -1;
            }

            private c() {
                this.c = 0;
                this.d = 0;
                this.f = (byte) -1;
            }
        }

        public static final class d extends k0 implements n1 {
            private static final d f = new d();

            @Deprecated
            public static final y1<d> g = new a();
            private static final long serialVersionUID = 0;
            private int b;
            private int c;
            private int d;
            private byte e;

            class a extends com.google.protobuf.c<d> {
                a() {
                }

                @Override // com.google.protobuf.y1
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public d j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    C0014b c0014bW = d.W();
                    try {
                        c0014bW.mergeFrom(kVar, zVar);
                        return c0014bW.buildPartial();
                    } catch (n0 e) {
                        throw e.k(c0014bW.buildPartial());
                    } catch (v2 e2) {
                        throw e2.a().k(c0014bW.buildPartial());
                    } catch (IOException e3) {
                        throw new n0(e3).k(c0014bW.buildPartial());
                    }
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                    return super.a(bArr);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                    return super.b(jVar, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                    return super.c(jVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                    return super.d(kVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                    return super.e(inputStream, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                    return super.f(kVar, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                    return super.g(inputStream);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                    return super.h(inputStream, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                    return super.i(byteBuffer);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                    return super.k(inputStream);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                    return super.l(byteBuffer, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                    return super.m(bArr, zVar);
                }
            }

            static /* synthetic */ int N(d dVar, int i) {
                int i2 = i | dVar.b;
                dVar.b = i2;
                return i2;
            }

            public static d O() {
                return f;
            }

            public static C0014b W() {
                return f.toBuilder();
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return p.i;
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public d getDefaultInstanceForType() {
                return f;
            }

            public int S() {
                return this.d;
            }

            public int T() {
                return this.c;
            }

            public boolean U() {
                return (this.b & 2) != 0;
            }

            public boolean V() {
                return (this.b & 1) != 0;
            }

            @Override // com.google.protobuf.k1
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public C0014b newBuilderForType() {
                return W();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.k0
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public C0014b y(k0.c cVar) {
                return new C0014b(cVar);
            }

            @Override // com.google.protobuf.k1
            /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
            public C0014b toBuilder() {
                return this == f ? new C0014b() : new C0014b().O(this);
            }

            @Override // com.google.protobuf.a
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return super.equals(obj);
                }
                d dVar = (d) obj;
                if (V() != dVar.V()) {
                    return false;
                }
                if ((!V() || T() == dVar.T()) && U() == dVar.U()) {
                    return (!U() || S() == dVar.S()) && getUnknownFields().equals(dVar.getUnknownFields());
                }
                return false;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.k1
            public y1<d> getParserForType() {
                return g;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iX = (this.b & 1) != 0 ? com.google.protobuf.m.x(1, this.c) : 0;
                if ((this.b & 2) != 0) {
                    iX += com.google.protobuf.m.x(2, this.d);
                }
                int serializedSize = iX + getUnknownFields().getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.a
            public int hashCode() {
                int i = this.memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (V()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + T();
                }
                if (U()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + S();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
            public final boolean isInitialized() {
                byte b = this.e;
                if (b == 1) {
                    return true;
                }
                if (b == 0) {
                    return false;
                }
                this.e = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.k0
            protected k0.g r() {
                return p.j.d(d.class, C0014b.class);
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                if ((this.b & 1) != 0) {
                    mVar.F0(1, this.c);
                }
                if ((this.b & 2) != 0) {
                    mVar.F0(2, this.d);
                }
                getUnknownFields().writeTo(mVar);
            }

            @Override // com.google.protobuf.k0
            protected Object z(k0.h hVar) {
                return new d();
            }

            /* JADX INFO: renamed from: com.google.protobuf.p$b$d$b, reason: collision with other inner class name */
            public static final class C0014b extends k0.b<C0014b> implements n1 {
                private int a;
                private int b;
                private int c;

                private void G(d dVar) {
                    int i;
                    int i2 = this.a;
                    if ((i2 & 1) != 0) {
                        dVar.c = this.b;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if ((i2 & 2) != 0) {
                        dVar.d = this.c;
                        i |= 2;
                    }
                    d.N(dVar, i);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
                public C0014b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (C0014b) super.addRepeatedField(gVar, obj);
                }

                @Override // com.google.protobuf.k1.a
                /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
                public d build() {
                    d dVarBuildPartial = buildPartial();
                    if (dVarBuildPartial.isInitialized()) {
                        return dVarBuildPartial;
                    }
                    throw com.google.protobuf.a.AbstractC0006a.k(dVarBuildPartial);
                }

                @Override // com.google.protobuf.k1.a
                /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
                public d buildPartial() {
                    d dVar = new d(this);
                    if (this.a != 0) {
                        G(dVar);
                    }
                    y();
                    return dVar;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
                public C0014b mo352clear() {
                    super.mo352clear();
                    this.a = 0;
                    this.b = 0;
                    this.c = 0;
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
                public C0014b clearField(com.google.protobuf.q.g gVar) {
                    return (C0014b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
                public C0014b mo353clearOneof(com.google.protobuf.q.l lVar) {
                    return (C0014b) super.mo353clearOneof(lVar);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
                /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
                public C0014b mo348clone() {
                    return (C0014b) super.mo348clone();
                }

                @Override // com.google.protobuf.l1
                /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
                public d getDefaultInstanceForType() {
                    return d.O();
                }

                @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
                /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
                public C0014b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 8) {
                                        this.b = kVar.z();
                                        this.a |= 1;
                                    } else if (iL == 16) {
                                        this.c = kVar.z();
                                        this.a |= 2;
                                    } else if (!super.A(kVar, zVar, iL)) {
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

                public C0014b O(d dVar) {
                    if (dVar == d.O()) {
                        return this;
                    }
                    if (dVar.V()) {
                        U(dVar.T());
                    }
                    if (dVar.U()) {
                        R(dVar.S());
                    }
                    mo354mergeUnknownFields(dVar.getUnknownFields());
                    z();
                    return this;
                }

                @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
                public C0014b mergeFrom(h1 h1Var) {
                    if (h1Var instanceof d) {
                        return O((d) h1Var);
                    }
                    super.mergeFrom(h1Var);
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
                public final C0014b mo354mergeUnknownFields(x2 x2Var) {
                    return (C0014b) super.mo354mergeUnknownFields(x2Var);
                }

                public C0014b R(int i) {
                    this.c = i;
                    this.a |= 2;
                    z();
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
                public C0014b setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (C0014b) super.setField(gVar, obj);
                }

                @Override // com.google.protobuf.k0.b
                /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
                public C0014b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (C0014b) super.setRepeatedField(gVar, i, obj);
                }

                public C0014b U(int i) {
                    this.b = i;
                    this.a |= 1;
                    z();
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
                public final C0014b setUnknownFields(x2 x2Var) {
                    return (C0014b) super.setUnknownFields(x2Var);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
                public com.google.protobuf.q.b getDescriptorForType() {
                    return p.i;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
                public final boolean isInitialized() {
                    return true;
                }

                @Override // com.google.protobuf.k0.b
                protected k0.g r() {
                    return p.j.d(d.class, C0014b.class);
                }

                private C0014b() {
                }

                private C0014b(k0.c cVar) {
                    super(cVar);
                }
            }

            private d(k0.b<?> bVar) {
                super(bVar);
                this.c = 0;
                this.d = 0;
                this.e = (byte) -1;
            }

            private d() {
                this.c = 0;
                this.d = 0;
                this.e = (byte) -1;
            }
        }

        public static C0012b L0() {
            return n.toBuilder();
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.e;
        }

        static /* synthetic */ int i0(b bVar, int i) {
            int i2 = i | bVar.b;
            bVar.b = i2;
            return i2;
        }

        public static b j0() {
            return n;
        }

        public q A0(int i) {
            return this.i.get(i);
        }

        public int B0() {
            return this.i.size();
        }

        public List<q> C0() {
            return this.i;
        }

        public n D0() {
            n nVar = this.j;
            return nVar == null ? n.e0() : nVar;
        }

        public int E0() {
            return this.l.size();
        }

        public d2 F0() {
            return this.l;
        }

        public int G0() {
            return this.k.size();
        }

        public List<d> H0() {
            return this.k;
        }

        public boolean I0() {
            return (this.b & 1) != 0;
        }

        public boolean J0() {
            return (this.b & 2) != 0;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
        public C0012b newBuilderForType() {
            return L0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] */
        public C0012b y(k0.c cVar) {
            return new C0012b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: O0, reason: merged with bridge method [inline-methods] */
        public C0012b toBuilder() {
            return this == n ? new C0012b() : new C0012b().A0(this);
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return super.equals(obj);
            }
            b bVar = (b) obj;
            if (I0() != bVar.I0()) {
                return false;
            }
            if ((!I0() || getName().equals(bVar.getName())) && w0().equals(bVar.w0()) && q0().equals(bVar.q0()) && z0().equals(bVar.z0()) && n0().equals(bVar.n0()) && t0().equals(bVar.t0()) && C0().equals(bVar.C0()) && J0() == bVar.J0()) {
                return (!J0() || D0().equals(bVar.D0())) && H0().equals(bVar.H0()) && F0().equals(bVar.F0()) && getUnknownFields().equals(bVar.getUnknownFields());
            }
            return false;
        }

        public String getName() {
            Object obj = this.c;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.c = strM;
            }
            return strM;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<b> getParserForType() {
            return o;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.b & 1) != 0 ? k0.l(1, this.c) : 0;
            for (int i2 = 0; i2 < this.d.size(); i2++) {
                iL += com.google.protobuf.m.G(2, this.d.get(i2));
            }
            for (int i3 = 0; i3 < this.f.size(); i3++) {
                iL += com.google.protobuf.m.G(3, this.f.get(i3));
            }
            for (int i4 = 0; i4 < this.g.size(); i4++) {
                iL += com.google.protobuf.m.G(4, this.g.get(i4));
            }
            for (int i5 = 0; i5 < this.h.size(); i5++) {
                iL += com.google.protobuf.m.G(5, this.h.get(i5));
            }
            for (int i6 = 0; i6 < this.e.size(); i6++) {
                iL += com.google.protobuf.m.G(6, this.e.get(i6));
            }
            if ((this.b & 2) != 0) {
                iL += com.google.protobuf.m.G(7, D0());
            }
            for (int i7 = 0; i7 < this.i.size(); i7++) {
                iL += com.google.protobuf.m.G(8, this.i.get(i7));
            }
            for (int i8 = 0; i8 < this.k.size(); i8++) {
                iL += com.google.protobuf.m.G(9, this.k.get(i8));
            }
            int iM = 0;
            for (int i9 = 0; i9 < this.l.size(); i9++) {
                iM += k0.m(this.l.getRaw(i9));
            }
            int size = iL + iM + F0().size() + getUnknownFields().getSerializedSize();
            this.memoizedSize = size;
            return size;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (I0()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (v0() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + w0().hashCode();
            }
            if (p0() > 0) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + q0().hashCode();
            }
            if (y0() > 0) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + z0().hashCode();
            }
            if (m0() > 0) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + n0().hashCode();
            }
            if (s0() > 0) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + t0().hashCode();
            }
            if (B0() > 0) {
                iHashCode = (((iHashCode * 37) + 8) * 53) + C0().hashCode();
            }
            if (J0()) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + D0().hashCode();
            }
            if (G0() > 0) {
                iHashCode = (((iHashCode * 37) + 9) * 53) + H0().hashCode();
            }
            if (E0() > 0) {
                iHashCode = (((iHashCode * 37) + 10) * 53) + F0().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b = this.m;
            if (b == 1) {
                return true;
            }
            if (b == 0) {
                return false;
            }
            for (int i = 0; i < v0(); i++) {
                if (!u0(i).isInitialized()) {
                    this.m = (byte) 0;
                    return false;
                }
            }
            for (int i2 = 0; i2 < p0(); i2++) {
                if (!o0(i2).isInitialized()) {
                    this.m = (byte) 0;
                    return false;
                }
            }
            for (int i3 = 0; i3 < y0(); i3++) {
                if (!x0(i3).isInitialized()) {
                    this.m = (byte) 0;
                    return false;
                }
            }
            for (int i4 = 0; i4 < m0(); i4++) {
                if (!l0(i4).isInitialized()) {
                    this.m = (byte) 0;
                    return false;
                }
            }
            for (int i5 = 0; i5 < s0(); i5++) {
                if (!r0(i5).isInitialized()) {
                    this.m = (byte) 0;
                    return false;
                }
            }
            for (int i6 = 0; i6 < B0(); i6++) {
                if (!A0(i6).isInitialized()) {
                    this.m = (byte) 0;
                    return false;
                }
            }
            if (!J0() || D0().isInitialized()) {
                this.m = (byte) 1;
                return true;
            }
            this.m = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        public b getDefaultInstanceForType() {
            return n;
        }

        public d l0(int i) {
            return this.g.get(i);
        }

        public int m0() {
            return this.g.size();
        }

        public List<d> n0() {
            return this.g;
        }

        public j o0(int i) {
            return this.e.get(i);
        }

        public int p0() {
            return this.e.size();
        }

        public List<j> q0() {
            return this.e;
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.f.d(b.class, C0012b.class);
        }

        public c r0(int i) {
            return this.h.get(i);
        }

        public int s0() {
            return this.h.size();
        }

        public List<c> t0() {
            return this.h;
        }

        public j u0(int i) {
            return this.d.get(i);
        }

        public int v0() {
            return this.d.size();
        }

        public List<j> w0() {
            return this.d;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if ((this.b & 1) != 0) {
                k0.J(mVar, 1, this.c);
            }
            for (int i = 0; i < this.d.size(); i++) {
                mVar.J0(2, this.d.get(i));
            }
            for (int i2 = 0; i2 < this.f.size(); i2++) {
                mVar.J0(3, this.f.get(i2));
            }
            for (int i3 = 0; i3 < this.g.size(); i3++) {
                mVar.J0(4, this.g.get(i3));
            }
            for (int i4 = 0; i4 < this.h.size(); i4++) {
                mVar.J0(5, this.h.get(i4));
            }
            for (int i5 = 0; i5 < this.e.size(); i5++) {
                mVar.J0(6, this.e.get(i5));
            }
            if ((this.b & 2) != 0) {
                mVar.J0(7, D0());
            }
            for (int i6 = 0; i6 < this.i.size(); i6++) {
                mVar.J0(8, this.i.get(i6));
            }
            for (int i7 = 0; i7 < this.k.size(); i7++) {
                mVar.J0(9, this.k.get(i7));
            }
            for (int i8 = 0; i8 < this.l.size(); i8++) {
                k0.J(mVar, 10, this.l.getRaw(i8));
            }
            getUnknownFields().writeTo(mVar);
        }

        public b x0(int i) {
            return this.f.get(i);
        }

        public int y0() {
            return this.f.size();
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new b();
        }

        public List<b> z0() {
            return this.f;
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$b$b, reason: collision with other inner class name */
        public static final class C0012b extends k0.b<C0012b> implements n1 {
            private int a;
            private Object b;
            private List<j> c;
            private g2<j, j.b, Object> d;
            private List<j> e;
            private g2<j, j.b, Object> f;
            private List<b> g;
            private g2<b, C0012b, Object> h;
            private List<d> i;
            private g2<d, d.b, Object> j;
            private List<c> k;
            private g2<c, c.C0013b, Object> l;
            private List<q> m;
            private g2<q, q.b, Object> n;
            private n o;
            private l2<n, n.b, Object> p;
            private List<d> q;
            private g2<d, d.C0014b, Object> r;
            private t0 s;

            private void I(b bVar) {
                int i;
                int i2 = this.a;
                if ((i2 & 1) != 0) {
                    bVar.c = this.b;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & Gestures.TYPE_LONG_PRESS) != 0) {
                    l2<n, n.b, Object> l2Var = this.p;
                    bVar.j = l2Var == null ? this.o : (n) l2Var.b();
                    i |= 2;
                }
                if ((i2 & 512) != 0) {
                    this.s.n();
                    bVar.l = this.s;
                }
                b.i0(bVar, i);
            }

            private void J(b bVar) {
                g2<j, j.b, Object> g2Var = this.d;
                if (g2Var == null) {
                    if ((this.a & 2) != 0) {
                        this.c = Collections.unmodifiableList(this.c);
                        this.a &= -3;
                    }
                    bVar.d = this.c;
                } else {
                    bVar.d = g2Var.g();
                }
                g2<j, j.b, Object> g2Var2 = this.f;
                if (g2Var2 == null) {
                    if ((this.a & 4) != 0) {
                        this.e = Collections.unmodifiableList(this.e);
                        this.a &= -5;
                    }
                    bVar.e = this.e;
                } else {
                    bVar.e = g2Var2.g();
                }
                g2<b, C0012b, Object> g2Var3 = this.h;
                if (g2Var3 == null) {
                    if ((this.a & 8) != 0) {
                        this.g = Collections.unmodifiableList(this.g);
                        this.a &= -9;
                    }
                    bVar.f = this.g;
                } else {
                    bVar.f = g2Var3.g();
                }
                g2<d, d.b, Object> g2Var4 = this.j;
                if (g2Var4 == null) {
                    if ((this.a & 16) != 0) {
                        this.i = Collections.unmodifiableList(this.i);
                        this.a &= -17;
                    }
                    bVar.g = this.i;
                } else {
                    bVar.g = g2Var4.g();
                }
                g2<c, c.C0013b, Object> g2Var5 = this.l;
                if (g2Var5 == null) {
                    if ((this.a & 32) != 0) {
                        this.k = Collections.unmodifiableList(this.k);
                        this.a &= -33;
                    }
                    bVar.h = this.k;
                } else {
                    bVar.h = g2Var5.g();
                }
                g2<q, q.b, Object> g2Var6 = this.n;
                if (g2Var6 == null) {
                    if ((this.a & 64) != 0) {
                        this.m = Collections.unmodifiableList(this.m);
                        this.a &= -65;
                    }
                    bVar.i = this.m;
                } else {
                    bVar.i = g2Var6.g();
                }
                g2<d, d.C0014b, Object> g2Var7 = this.r;
                if (g2Var7 != null) {
                    bVar.k = g2Var7.g();
                    return;
                }
                if ((this.a & 256) != 0) {
                    this.q = Collections.unmodifiableList(this.q);
                    this.a &= -257;
                }
                bVar.k = this.q;
            }

            private void O() {
                if ((this.a & 16) == 0) {
                    this.i = new ArrayList(this.i);
                    this.a |= 16;
                }
            }

            private void P() {
                if ((this.a & 4) == 0) {
                    this.e = new ArrayList(this.e);
                    this.a |= 4;
                }
            }

            private void Q() {
                if ((this.a & 32) == 0) {
                    this.k = new ArrayList(this.k);
                    this.a |= 32;
                }
            }

            private void R() {
                if ((this.a & 2) == 0) {
                    this.c = new ArrayList(this.c);
                    this.a |= 2;
                }
            }

            private void S() {
                if ((this.a & 8) == 0) {
                    this.g = new ArrayList(this.g);
                    this.a |= 8;
                }
            }

            private void T() {
                if ((this.a & 64) == 0) {
                    this.m = new ArrayList(this.m);
                    this.a |= 64;
                }
            }

            private void U() {
                if (!this.s.isModifiable()) {
                    this.s = new t0(this.s);
                }
                this.a |= 512;
            }

            private void V() {
                if ((this.a & 256) == 0) {
                    this.q = new ArrayList(this.q);
                    this.a |= 256;
                }
            }

            private g2<d, d.b, Object> Z() {
                if (this.j == null) {
                    this.j = new g2<>(this.i, (this.a & 16) != 0, p(), w());
                    this.i = null;
                }
                return this.j;
            }

            private g2<j, j.b, Object> d0() {
                if (this.f == null) {
                    this.f = new g2<>(this.e, (this.a & 4) != 0, p(), w());
                    this.e = null;
                }
                return this.f;
            }

            private g2<c, c.C0013b, Object> g0() {
                if (this.l == null) {
                    this.l = new g2<>(this.k, (this.a & 32) != 0, p(), w());
                    this.k = null;
                }
                return this.l;
            }

            private g2<j, j.b, Object> j0() {
                if (this.d == null) {
                    this.d = new g2<>(this.c, (this.a & 2) != 0, p(), w());
                    this.c = null;
                }
                return this.d;
            }

            private g2<b, C0012b, Object> p0() {
                if (this.h == null) {
                    this.h = new g2<>(this.g, (this.a & 8) != 0, p(), w());
                    this.g = null;
                }
                return this.h;
            }

            private g2<q, q.b, Object> s0() {
                if (this.n == null) {
                    this.n = new g2<>(this.m, (this.a & 64) != 0, p(), w());
                    this.m = null;
                }
                return this.n;
            }

            private l2<n, n.b, Object> v0() {
                if (this.p == null) {
                    this.p = new l2<>(t0(), p(), w());
                    this.o = null;
                }
                return this.p;
            }

            private g2<d, d.C0014b, Object> w0() {
                if (this.r == null) {
                    this.r = new g2<>(this.q, (this.a & 256) != 0, p(), w());
                    this.q = null;
                }
                return this.r;
            }

            private void y0() {
                if (k0.alwaysUseFieldBuilders) {
                    j0();
                    d0();
                    p0();
                    Z();
                    g0();
                    s0();
                    v0();
                    w0();
                }
            }

            public C0012b A0(b bVar) {
                if (bVar == b.j0()) {
                    return this;
                }
                if (bVar.I0()) {
                    this.b = bVar.c;
                    this.a |= 1;
                    z();
                }
                if (this.d == null) {
                    if (!bVar.d.isEmpty()) {
                        if (this.c.isEmpty()) {
                            this.c = bVar.d;
                            this.a &= -3;
                        } else {
                            R();
                            this.c.addAll(bVar.d);
                        }
                        z();
                    }
                } else if (!bVar.d.isEmpty()) {
                    if (this.d.u()) {
                        this.d.i();
                        this.d = null;
                        this.c = bVar.d;
                        this.a &= -3;
                        this.d = k0.alwaysUseFieldBuilders ? j0() : null;
                    } else {
                        this.d.b(bVar.d);
                    }
                }
                if (this.f == null) {
                    if (!bVar.e.isEmpty()) {
                        if (this.e.isEmpty()) {
                            this.e = bVar.e;
                            this.a &= -5;
                        } else {
                            P();
                            this.e.addAll(bVar.e);
                        }
                        z();
                    }
                } else if (!bVar.e.isEmpty()) {
                    if (this.f.u()) {
                        this.f.i();
                        this.f = null;
                        this.e = bVar.e;
                        this.a &= -5;
                        this.f = k0.alwaysUseFieldBuilders ? d0() : null;
                    } else {
                        this.f.b(bVar.e);
                    }
                }
                if (this.h == null) {
                    if (!bVar.f.isEmpty()) {
                        if (this.g.isEmpty()) {
                            this.g = bVar.f;
                            this.a &= -9;
                        } else {
                            S();
                            this.g.addAll(bVar.f);
                        }
                        z();
                    }
                } else if (!bVar.f.isEmpty()) {
                    if (this.h.u()) {
                        this.h.i();
                        this.h = null;
                        this.g = bVar.f;
                        this.a &= -9;
                        this.h = k0.alwaysUseFieldBuilders ? p0() : null;
                    } else {
                        this.h.b(bVar.f);
                    }
                }
                if (this.j == null) {
                    if (!bVar.g.isEmpty()) {
                        if (this.i.isEmpty()) {
                            this.i = bVar.g;
                            this.a &= -17;
                        } else {
                            O();
                            this.i.addAll(bVar.g);
                        }
                        z();
                    }
                } else if (!bVar.g.isEmpty()) {
                    if (this.j.u()) {
                        this.j.i();
                        this.j = null;
                        this.i = bVar.g;
                        this.a &= -17;
                        this.j = k0.alwaysUseFieldBuilders ? Z() : null;
                    } else {
                        this.j.b(bVar.g);
                    }
                }
                if (this.l == null) {
                    if (!bVar.h.isEmpty()) {
                        if (this.k.isEmpty()) {
                            this.k = bVar.h;
                            this.a &= -33;
                        } else {
                            Q();
                            this.k.addAll(bVar.h);
                        }
                        z();
                    }
                } else if (!bVar.h.isEmpty()) {
                    if (this.l.u()) {
                        this.l.i();
                        this.l = null;
                        this.k = bVar.h;
                        this.a &= -33;
                        this.l = k0.alwaysUseFieldBuilders ? g0() : null;
                    } else {
                        this.l.b(bVar.h);
                    }
                }
                if (this.n == null) {
                    if (!bVar.i.isEmpty()) {
                        if (this.m.isEmpty()) {
                            this.m = bVar.i;
                            this.a &= -65;
                        } else {
                            T();
                            this.m.addAll(bVar.i);
                        }
                        z();
                    }
                } else if (!bVar.i.isEmpty()) {
                    if (this.n.u()) {
                        this.n.i();
                        this.n = null;
                        this.m = bVar.i;
                        this.a &= -65;
                        this.n = k0.alwaysUseFieldBuilders ? s0() : null;
                    } else {
                        this.n.b(bVar.i);
                    }
                }
                if (bVar.J0()) {
                    C0(bVar.D0());
                }
                if (this.r == null) {
                    if (!bVar.k.isEmpty()) {
                        if (this.q.isEmpty()) {
                            this.q = bVar.k;
                            this.a &= -257;
                        } else {
                            V();
                            this.q.addAll(bVar.k);
                        }
                        z();
                    }
                } else if (!bVar.k.isEmpty()) {
                    if (this.r.u()) {
                        this.r.i();
                        this.r = null;
                        this.q = bVar.k;
                        this.a &= -257;
                        this.r = k0.alwaysUseFieldBuilders ? w0() : null;
                    } else {
                        this.r.b(bVar.k);
                    }
                }
                if (!bVar.l.isEmpty()) {
                    if (this.s.isEmpty()) {
                        this.s = bVar.l;
                        this.a |= 512;
                    } else {
                        U();
                        this.s.addAll(bVar.l);
                    }
                    z();
                }
                mo354mergeUnknownFields(bVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
            public C0012b mergeFrom(h1 h1Var) {
                if (h1Var instanceof b) {
                    return A0((b) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            public C0012b C(c cVar) {
                g2<c, c.C0013b, Object> g2Var = this.l;
                if (g2Var != null) {
                    g2Var.f(cVar);
                    return this;
                }
                cVar.getClass();
                Q();
                this.k.add(cVar);
                z();
                return this;
            }

            public C0012b C0(n nVar) {
                n nVar2;
                l2<n, n.b, Object> l2Var = this.p;
                if (l2Var != null) {
                    l2Var.h(nVar);
                } else if ((this.a & Gestures.TYPE_LONG_PRESS) == 0 || (nVar2 = this.o) == null || nVar2 == n.e0()) {
                    this.o = nVar;
                } else {
                    u0().m0(nVar);
                }
                if (this.o != null) {
                    this.a |= Gestures.TYPE_LONG_PRESS;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
            public final C0012b mo354mergeUnknownFields(x2 x2Var) {
                return (C0012b) super.mo354mergeUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public C0012b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (C0012b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
            public C0012b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (C0012b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
            public b build() {
                b bVarBuildPartial = buildPartial();
                if (bVarBuildPartial.isInitialized()) {
                    return bVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(bVarBuildPartial);
            }

            public C0012b F0(String str) {
                str.getClass();
                this.b = str;
                this.a |= 1;
                z();
                return this;
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public b buildPartial() {
                b bVar = new b(this);
                J(bVar);
                if (this.a != 0) {
                    I(bVar);
                }
                y();
                return bVar;
            }

            @Override // com.google.protobuf.k0.b
            /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
            public C0012b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (C0012b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
            public final C0012b setUnknownFields(x2 x2Var) {
                return (C0012b) super.setUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
            public C0012b mo352clear() {
                super.mo352clear();
                this.a = 0;
                this.b = "";
                g2<j, j.b, Object> g2Var = this.d;
                if (g2Var == null) {
                    this.c = Collections.EMPTY_LIST;
                } else {
                    this.c = null;
                    g2Var.h();
                }
                this.a &= -3;
                g2<j, j.b, Object> g2Var2 = this.f;
                if (g2Var2 == null) {
                    this.e = Collections.EMPTY_LIST;
                } else {
                    this.e = null;
                    g2Var2.h();
                }
                this.a &= -5;
                g2<b, C0012b, Object> g2Var3 = this.h;
                if (g2Var3 == null) {
                    this.g = Collections.EMPTY_LIST;
                } else {
                    this.g = null;
                    g2Var3.h();
                }
                this.a &= -9;
                g2<d, d.b, Object> g2Var4 = this.j;
                if (g2Var4 == null) {
                    this.i = Collections.EMPTY_LIST;
                } else {
                    this.i = null;
                    g2Var4.h();
                }
                this.a &= -17;
                g2<c, c.C0013b, Object> g2Var5 = this.l;
                if (g2Var5 == null) {
                    this.k = Collections.EMPTY_LIST;
                } else {
                    this.k = null;
                    g2Var5.h();
                }
                this.a &= -33;
                g2<q, q.b, Object> g2Var6 = this.n;
                if (g2Var6 == null) {
                    this.m = Collections.EMPTY_LIST;
                } else {
                    this.m = null;
                    g2Var6.h();
                }
                this.a &= -65;
                this.o = null;
                l2<n, n.b, Object> l2Var = this.p;
                if (l2Var != null) {
                    l2Var.d();
                    this.p = null;
                }
                g2<d, d.C0014b, Object> g2Var7 = this.r;
                if (g2Var7 == null) {
                    this.q = Collections.EMPTY_LIST;
                } else {
                    this.q = null;
                    g2Var7.h();
                }
                this.a &= -257;
                this.s = t0.g();
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
            public C0012b clearField(com.google.protobuf.q.g gVar) {
                return (C0012b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public C0012b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (C0012b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
            public C0012b mo348clone() {
                return (C0012b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public b getDefaultInstanceForType() {
                return b.j0();
            }

            public d X(int i) {
                g2<d, d.b, Object> g2Var = this.j;
                return g2Var == null ? this.i.get(i) : (d) g2Var.o(i);
            }

            public int Y() {
                g2<d, d.b, Object> g2Var = this.j;
                return g2Var == null ? this.i.size() : g2Var.n();
            }

            public j a0(int i) {
                g2<j, j.b, Object> g2Var = this.f;
                return g2Var == null ? this.e.get(i) : (j) g2Var.o(i);
            }

            public int b0() {
                g2<j, j.b, Object> g2Var = this.f;
                return g2Var == null ? this.e.size() : g2Var.n();
            }

            public c e0(int i) {
                g2<c, c.C0013b, Object> g2Var = this.l;
                return g2Var == null ? this.k.get(i) : (c) g2Var.o(i);
            }

            public int f0() {
                g2<c, c.C0013b, Object> g2Var = this.l;
                return g2Var == null ? this.k.size() : g2Var.n();
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.e;
            }

            public j h0(int i) {
                g2<j, j.b, Object> g2Var = this.d;
                return g2Var == null ? this.c.get(i) : (j) g2Var.o(i);
            }

            public int i0() {
                g2<j, j.b, Object> g2Var = this.d;
                return g2Var == null ? this.c.size() : g2Var.n();
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                for (int i = 0; i < i0(); i++) {
                    if (!h0(i).isInitialized()) {
                        return false;
                    }
                }
                for (int i2 = 0; i2 < b0(); i2++) {
                    if (!a0(i2).isInitialized()) {
                        return false;
                    }
                }
                for (int i3 = 0; i3 < m0(); i3++) {
                    if (!l0(i3).isInitialized()) {
                        return false;
                    }
                }
                for (int i4 = 0; i4 < Y(); i4++) {
                    if (!X(i4).isInitialized()) {
                        return false;
                    }
                }
                for (int i5 = 0; i5 < f0(); i5++) {
                    if (!e0(i5).isInitialized()) {
                        return false;
                    }
                }
                for (int i6 = 0; i6 < r0(); i6++) {
                    if (!q0(i6).isInitialized()) {
                        return false;
                    }
                }
                return !x0() || t0().isInitialized();
            }

            public b l0(int i) {
                g2<b, C0012b, Object> g2Var = this.h;
                return g2Var == null ? this.g.get(i) : (b) g2Var.o(i);
            }

            public int m0() {
                g2<b, C0012b, Object> g2Var = this.h;
                return g2Var == null ? this.g.size() : g2Var.n();
            }

            public q q0(int i) {
                g2<q, q.b, Object> g2Var = this.n;
                return g2Var == null ? this.m.get(i) : (q) g2Var.o(i);
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.f.d(b.class, C0012b.class);
            }

            public int r0() {
                g2<q, q.b, Object> g2Var = this.n;
                return g2Var == null ? this.m.size() : g2Var.n();
            }

            public n t0() {
                l2<n, n.b, Object> l2Var = this.p;
                if (l2Var != null) {
                    return (n) l2Var.f();
                }
                n nVar = this.o;
                return nVar == null ? n.e0() : nVar;
            }

            public n.b u0() {
                this.a |= Gestures.TYPE_LONG_PRESS;
                z();
                return (n.b) v0().e();
            }

            public boolean x0() {
                return (this.a & Gestures.TYPE_LONG_PRESS) != 0;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
            public C0012b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.b = kVar.s();
                                    this.a |= 1;
                                    continue;
                                case TYPE_SINT64_VALUE:
                                    j jVar = (j) kVar.B(j.p, zVar);
                                    g2<j, j.b, Object> g2Var = this.d;
                                    if (g2Var == null) {
                                        R();
                                        this.c.add(jVar);
                                    } else {
                                        g2Var.f(jVar);
                                        continue;
                                    }
                                    break;
                                case 26:
                                    b bVar = (b) kVar.B(b.o, zVar);
                                    g2<b, C0012b, Object> g2Var2 = this.h;
                                    if (g2Var2 == null) {
                                        S();
                                        this.g.add(bVar);
                                    } else {
                                        g2Var2.f(bVar);
                                        continue;
                                    }
                                    break;
                                case 34:
                                    d dVar = (d) kVar.B(d.j, zVar);
                                    g2<d, d.b, Object> g2Var3 = this.j;
                                    if (g2Var3 == null) {
                                        O();
                                        this.i.add(dVar);
                                    } else {
                                        g2Var3.f(dVar);
                                        continue;
                                    }
                                    break;
                                case 42:
                                    c cVar = (c) kVar.B(c.h, zVar);
                                    g2<c, c.C0013b, Object> g2Var4 = this.l;
                                    if (g2Var4 == null) {
                                        Q();
                                        this.k.add(cVar);
                                    } else {
                                        g2Var4.f(cVar);
                                        continue;
                                    }
                                    break;
                                case Defaults.STACK_TRACE_LIMIT /* 50 */:
                                    j jVar2 = (j) kVar.B(j.p, zVar);
                                    g2<j, j.b, Object> g2Var5 = this.f;
                                    if (g2Var5 == null) {
                                        P();
                                        this.e.add(jVar2);
                                    } else {
                                        g2Var5.f(jVar2);
                                        continue;
                                    }
                                    break;
                                case 58:
                                    kVar.C(v0().e(), zVar);
                                    this.a |= Gestures.TYPE_LONG_PRESS;
                                    continue;
                                case 66:
                                    q qVar = (q) kVar.B(q.g, zVar);
                                    g2<q, q.b, Object> g2Var6 = this.n;
                                    if (g2Var6 == null) {
                                        T();
                                        this.m.add(qVar);
                                    } else {
                                        g2Var6.f(qVar);
                                        continue;
                                    }
                                    break;
                                case 74:
                                    d dVar2 = (d) kVar.B(d.g, zVar);
                                    g2<d, d.C0014b, Object> g2Var7 = this.r;
                                    if (g2Var7 == null) {
                                        V();
                                        this.q.add(dVar2);
                                    } else {
                                        g2Var7.f(dVar2);
                                        continue;
                                    }
                                    break;
                                case InMobileRootLogCallback.f2904420442 /* 82 */:
                                    com.google.protobuf.j jVarS = kVar.s();
                                    U();
                                    this.s.w(jVarS);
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

            private C0012b() {
                this.b = "";
                List list = Collections.EMPTY_LIST;
                this.c = list;
                this.e = list;
                this.g = list;
                this.i = list;
                this.k = list;
                this.m = list;
                this.q = list;
                this.s = t0.g();
                y0();
            }

            private C0012b(k0.c cVar) {
                super(cVar);
                this.b = "";
                List list = Collections.EMPTY_LIST;
                this.c = list;
                this.e = list;
                this.g = list;
                this.i = list;
                this.k = list;
                this.m = list;
                this.q = list;
                this.s = t0.g();
                y0();
            }
        }

        private b(k0.b<?> bVar) {
            super(bVar);
            this.c = "";
            this.l = t0.g();
            this.m = (byte) -1;
        }

        private b() {
            this.c = "";
            this.l = t0.g();
            this.m = (byte) -1;
            this.c = "";
            List list = Collections.EMPTY_LIST;
            this.d = list;
            this.e = list;
            this.f = list;
            this.g = list;
            this.h = list;
            this.i = list;
            this.k = list;
            this.l = t0.g();
        }
    }

    public enum c implements m0.c {
        EDITION_UNKNOWN(0),
        EDITION_PROTO2(EDITION_PROTO2_VALUE),
        EDITION_PROTO3(EDITION_PROTO3_VALUE),
        EDITION_2023(EDITION_2023_VALUE),
        EDITION_1_TEST_ONLY(1),
        EDITION_2_TEST_ONLY(2),
        EDITION_99997_TEST_ONLY(EDITION_99997_TEST_ONLY_VALUE),
        EDITION_99998_TEST_ONLY(EDITION_99998_TEST_ONLY_VALUE),
        EDITION_99999_TEST_ONLY(EDITION_99999_TEST_ONLY_VALUE);

        public static final int EDITION_1_TEST_ONLY_VALUE = 1;
        public static final int EDITION_2023_VALUE = 1000;
        public static final int EDITION_2_TEST_ONLY_VALUE = 2;
        public static final int EDITION_99997_TEST_ONLY_VALUE = 99997;
        public static final int EDITION_99998_TEST_ONLY_VALUE = 99998;
        public static final int EDITION_99999_TEST_ONLY_VALUE = 99999;
        public static final int EDITION_PROTO2_VALUE = 998;
        public static final int EDITION_PROTO3_VALUE = 999;
        public static final int EDITION_UNKNOWN_VALUE = 0;
        private final int value;
        private static final m0.d<c> internalValueMap = new a();
        private static final c[] VALUES = values();

        class a implements m0.d<c> {
            a() {
            }

            @Override // com.google.protobuf.m0.d
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c findValueByNumber(int i) {
                return c.forNumber(i);
            }
        }

        c(int i) {
            this.value = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return EDITION_UNKNOWN;
            }
            if (i == 1) {
                return EDITION_1_TEST_ONLY;
            }
            if (i == 2) {
                return EDITION_2_TEST_ONLY;
            }
            switch (i) {
                case EDITION_PROTO2_VALUE:
                    return EDITION_PROTO2;
                case EDITION_PROTO3_VALUE:
                    return EDITION_PROTO3;
                case EDITION_2023_VALUE:
                    return EDITION_2023;
                default:
                    switch (i) {
                        case EDITION_99997_TEST_ONLY_VALUE:
                            return EDITION_99997_TEST_ONLY;
                        case EDITION_99998_TEST_ONLY_VALUE:
                            return EDITION_99998_TEST_ONLY;
                        case EDITION_99999_TEST_ONLY_VALUE:
                            return EDITION_99999_TEST_ONLY;
                        default:
                            return null;
                    }
            }
        }

        public static final com.google.protobuf.q.e getDescriptor() {
            return p.c0().i().get(0);
        }

        public static m0.d<c> internalGetValueMap() {
            return internalValueMap;
        }

        public final com.google.protobuf.q.e getDescriptorForType() {
            return getDescriptor();
        }

        @Override // com.google.protobuf.m0.c
        public final int getNumber() {
            return this.value;
        }

        public final com.google.protobuf.q.f getValueDescriptor() {
            return getDescriptor().j().get(ordinal());
        }

        @Deprecated
        public static c valueOf(int i) {
            return forNumber(i);
        }

        public static c valueOf(com.google.protobuf.q.f fVar) {
            if (fVar.g() == getDescriptor()) {
                return VALUES[fVar.f()];
            }
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
        }
    }

    public static final class d extends k0 implements n1 {
        private static final d i = new d();

        @Deprecated
        public static final y1<d> j = new a();
        private static final long serialVersionUID = 0;
        private int b;
        private volatile Object c;
        private List<f> d;
        private e e;
        private List<c> f;
        private t0 g;
        private byte h;

        class a extends com.google.protobuf.c<d> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public d j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarL0 = d.l0();
                try {
                    bVarL0.mergeFrom(kVar, zVar);
                    return bVarL0.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarL0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarL0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarL0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        public static final class c extends k0 implements n1 {
            private static final c f = new c();

            @Deprecated
            public static final y1<c> g = new a();
            private static final long serialVersionUID = 0;
            private int b;
            private int c;
            private int d;
            private byte e;

            class a extends com.google.protobuf.c<c> {
                a() {
                }

                @Override // com.google.protobuf.y1
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public c j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    b bVarW = c.W();
                    try {
                        bVarW.mergeFrom(kVar, zVar);
                        return bVarW.buildPartial();
                    } catch (n0 e) {
                        throw e.k(bVarW.buildPartial());
                    } catch (v2 e2) {
                        throw e2.a().k(bVarW.buildPartial());
                    } catch (IOException e3) {
                        throw new n0(e3).k(bVarW.buildPartial());
                    }
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                    return super.a(bArr);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                    return super.b(jVar, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                    return super.c(jVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                    return super.d(kVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                    return super.e(inputStream, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                    return super.f(kVar, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                    return super.g(inputStream);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                    return super.h(inputStream, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                    return super.i(byteBuffer);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                    return super.k(inputStream);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                    return super.l(byteBuffer, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                    return super.m(bArr, zVar);
                }
            }

            static /* synthetic */ int N(c cVar, int i) {
                int i2 = i | cVar.b;
                cVar.b = i2;
                return i2;
            }

            public static c O() {
                return f;
            }

            public static b W() {
                return f.toBuilder();
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return p.u;
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public c getDefaultInstanceForType() {
                return f;
            }

            public int S() {
                return this.d;
            }

            public int T() {
                return this.c;
            }

            public boolean U() {
                return (this.b & 2) != 0;
            }

            public boolean V() {
                return (this.b & 1) != 0;
            }

            @Override // com.google.protobuf.k1
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public b newBuilderForType() {
                return W();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.k0
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public b y(k0.c cVar) {
                return new b(cVar);
            }

            @Override // com.google.protobuf.k1
            /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
            public b toBuilder() {
                return this == f ? new b() : new b().O(this);
            }

            @Override // com.google.protobuf.a
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return super.equals(obj);
                }
                c cVar = (c) obj;
                if (V() != cVar.V()) {
                    return false;
                }
                if ((!V() || T() == cVar.T()) && U() == cVar.U()) {
                    return (!U() || S() == cVar.S()) && getUnknownFields().equals(cVar.getUnknownFields());
                }
                return false;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.k1
            public y1<c> getParserForType() {
                return g;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iX = (this.b & 1) != 0 ? com.google.protobuf.m.x(1, this.c) : 0;
                if ((this.b & 2) != 0) {
                    iX += com.google.protobuf.m.x(2, this.d);
                }
                int serializedSize = iX + getUnknownFields().getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.a
            public int hashCode() {
                int i = this.memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (V()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + T();
                }
                if (U()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + S();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
            public final boolean isInitialized() {
                byte b2 = this.e;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.e = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.k0
            protected k0.g r() {
                return p.v.d(c.class, b.class);
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                if ((this.b & 1) != 0) {
                    mVar.F0(1, this.c);
                }
                if ((this.b & 2) != 0) {
                    mVar.F0(2, this.d);
                }
                getUnknownFields().writeTo(mVar);
            }

            @Override // com.google.protobuf.k0
            protected Object z(k0.h hVar) {
                return new c();
            }

            public static final class b extends k0.b<b> implements n1 {
                private int a;
                private int b;
                private int c;

                private void G(c cVar) {
                    int i;
                    int i2 = this.a;
                    if ((i2 & 1) != 0) {
                        cVar.c = this.b;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if ((i2 & 2) != 0) {
                        cVar.d = this.c;
                        i |= 2;
                    }
                    c.N(cVar, i);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
                public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (b) super.addRepeatedField(gVar, obj);
                }

                @Override // com.google.protobuf.k1.a
                /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
                public c build() {
                    c cVarBuildPartial = buildPartial();
                    if (cVarBuildPartial.isInitialized()) {
                        return cVarBuildPartial;
                    }
                    throw com.google.protobuf.a.AbstractC0006a.k(cVarBuildPartial);
                }

                @Override // com.google.protobuf.k1.a
                /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
                public c buildPartial() {
                    c cVar = new c(this);
                    if (this.a != 0) {
                        G(cVar);
                    }
                    y();
                    return cVar;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
                public b mo352clear() {
                    super.mo352clear();
                    this.a = 0;
                    this.b = 0;
                    this.c = 0;
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
                public b clearField(com.google.protobuf.q.g gVar) {
                    return (b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
                public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                    return (b) super.mo353clearOneof(lVar);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
                /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
                public b mo348clone() {
                    return (b) super.mo348clone();
                }

                @Override // com.google.protobuf.l1
                /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
                public c getDefaultInstanceForType() {
                    return c.O();
                }

                @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
                /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
                public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 8) {
                                        this.b = kVar.z();
                                        this.a |= 1;
                                    } else if (iL == 16) {
                                        this.c = kVar.z();
                                        this.a |= 2;
                                    } else if (!super.A(kVar, zVar, iL)) {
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

                public b O(c cVar) {
                    if (cVar == c.O()) {
                        return this;
                    }
                    if (cVar.V()) {
                        U(cVar.T());
                    }
                    if (cVar.U()) {
                        R(cVar.S());
                    }
                    mo354mergeUnknownFields(cVar.getUnknownFields());
                    z();
                    return this;
                }

                @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
                public b mergeFrom(h1 h1Var) {
                    if (h1Var instanceof c) {
                        return O((c) h1Var);
                    }
                    super.mergeFrom(h1Var);
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
                public final b mo354mergeUnknownFields(x2 x2Var) {
                    return (b) super.mo354mergeUnknownFields(x2Var);
                }

                public b R(int i) {
                    this.c = i;
                    this.a |= 2;
                    z();
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
                public b setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (b) super.setField(gVar, obj);
                }

                @Override // com.google.protobuf.k0.b
                /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
                public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (b) super.setRepeatedField(gVar, i, obj);
                }

                public b U(int i) {
                    this.b = i;
                    this.a |= 1;
                    z();
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
                public final b setUnknownFields(x2 x2Var) {
                    return (b) super.setUnknownFields(x2Var);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
                public com.google.protobuf.q.b getDescriptorForType() {
                    return p.u;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
                public final boolean isInitialized() {
                    return true;
                }

                @Override // com.google.protobuf.k0.b
                protected k0.g r() {
                    return p.v.d(c.class, b.class);
                }

                private b() {
                }

                private b(k0.c cVar) {
                    super(cVar);
                }
            }

            private c(k0.b<?> bVar) {
                super(bVar);
                this.c = 0;
                this.d = 0;
                this.e = (byte) -1;
            }

            private c() {
                this.c = 0;
                this.d = 0;
                this.e = (byte) -1;
            }
        }

        static /* synthetic */ int W(d dVar, int i2) {
            int i3 = i2 | dVar.b;
            dVar.b = i3;
            return i3;
        }

        public static d X() {
            return i;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.s;
        }

        public static b l0() {
            return i.toBuilder();
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public d getDefaultInstanceForType() {
            return i;
        }

        public e a0() {
            e eVar = this.e;
            return eVar == null ? e.c0() : eVar;
        }

        public int b0() {
            return this.g.size();
        }

        public d2 c0() {
            return this.g;
        }

        public int e0() {
            return this.f.size();
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof d)) {
                return super.equals(obj);
            }
            d dVar = (d) obj;
            if (j0() != dVar.j0()) {
                return false;
            }
            if ((!j0() || getName().equals(dVar.getName())) && i0().equals(dVar.i0()) && k0() == dVar.k0()) {
                return (!k0() || a0().equals(dVar.a0())) && f0().equals(dVar.f0()) && c0().equals(dVar.c0()) && getUnknownFields().equals(dVar.getUnknownFields());
            }
            return false;
        }

        public List<c> f0() {
            return this.f;
        }

        public f g0(int i2) {
            return this.d.get(i2);
        }

        public String getName() {
            Object obj = this.c;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.c = strM;
            }
            return strM;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<d> getParserForType() {
            return j;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iL = (this.b & 1) != 0 ? k0.l(1, this.c) : 0;
            for (int i3 = 0; i3 < this.d.size(); i3++) {
                iL += com.google.protobuf.m.G(2, this.d.get(i3));
            }
            if ((this.b & 2) != 0) {
                iL += com.google.protobuf.m.G(3, a0());
            }
            for (int i4 = 0; i4 < this.f.size(); i4++) {
                iL += com.google.protobuf.m.G(4, this.f.get(i4));
            }
            int iM = 0;
            for (int i5 = 0; i5 < this.g.size(); i5++) {
                iM += k0.m(this.g.getRaw(i5));
            }
            int size = iL + iM + c0().size() + getUnknownFields().getSerializedSize();
            this.memoizedSize = size;
            return size;
        }

        public int h0() {
            return this.d.size();
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (j0()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (h0() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + i0().hashCode();
            }
            if (k0()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + a0().hashCode();
            }
            if (e0() > 0) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + f0().hashCode();
            }
            if (b0() > 0) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + c0().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public List<f> i0() {
            return this.d;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.h;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            for (int i2 = 0; i2 < h0(); i2++) {
                if (!g0(i2).isInitialized()) {
                    this.h = (byte) 0;
                    return false;
                }
            }
            if (!k0() || a0().isInitialized()) {
                this.h = (byte) 1;
                return true;
            }
            this.h = (byte) 0;
            return false;
        }

        public boolean j0() {
            return (this.b & 1) != 0;
        }

        public boolean k0() {
            return (this.b & 2) != 0;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return l0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == i ? new b() : new b().b0(this);
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.t.d(d.class, b.class);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if ((this.b & 1) != 0) {
                k0.J(mVar, 1, this.c);
            }
            for (int i2 = 0; i2 < this.d.size(); i2++) {
                mVar.J0(2, this.d.get(i2));
            }
            if ((this.b & 2) != 0) {
                mVar.J0(3, a0());
            }
            for (int i3 = 0; i3 < this.f.size(); i3++) {
                mVar.J0(4, this.f.get(i3));
            }
            for (int i4 = 0; i4 < this.g.size(); i4++) {
                k0.J(mVar, 5, this.g.getRaw(i4));
            }
            getUnknownFields().writeTo(mVar);
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new d();
        }

        public static final class b extends k0.b<b> implements n1 {
            private int a;
            private Object b;
            private List<f> c;
            private g2<f, f.b, Object> d;
            private e e;
            private l2<e, e.b, Object> f;
            private List<c> g;
            private g2<c, c.b, Object> h;
            private t0 i;

            private void G(d dVar) {
                int i;
                int i2 = this.a;
                if ((i2 & 1) != 0) {
                    dVar.c = this.b;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 4) != 0) {
                    l2<e, e.b, Object> l2Var = this.f;
                    dVar.e = l2Var == null ? this.e : (e) l2Var.b();
                    i |= 2;
                }
                if ((i2 & 16) != 0) {
                    this.i.n();
                    dVar.g = this.i;
                }
                d.W(dVar, i);
            }

            private void I(d dVar) {
                g2<f, f.b, Object> g2Var = this.d;
                if (g2Var == null) {
                    if ((this.a & 2) != 0) {
                        this.c = Collections.unmodifiableList(this.c);
                        this.a &= -3;
                    }
                    dVar.d = this.c;
                } else {
                    dVar.d = g2Var.g();
                }
                g2<c, c.b, Object> g2Var2 = this.h;
                if (g2Var2 != null) {
                    dVar.f = g2Var2.g();
                    return;
                }
                if ((this.a & 8) != 0) {
                    this.g = Collections.unmodifiableList(this.g);
                    this.a &= -9;
                }
                dVar.f = this.g;
            }

            private void N() {
                if (!this.i.isModifiable()) {
                    this.i = new t0(this.i);
                }
                this.a |= 16;
            }

            private void O() {
                if ((this.a & 8) == 0) {
                    this.g = new ArrayList(this.g);
                    this.a |= 8;
                }
            }

            private void P() {
                if ((this.a & 2) == 0) {
                    this.c = new ArrayList(this.c);
                    this.a |= 2;
                }
            }

            private l2<e, e.b, Object> T() {
                if (this.f == null) {
                    this.f = new l2<>(R(), p(), w());
                    this.e = null;
                }
                return this.f;
            }

            private g2<c, c.b, Object> U() {
                if (this.h == null) {
                    this.h = new g2<>(this.g, (this.a & 8) != 0, p(), w());
                    this.g = null;
                }
                return this.h;
            }

            private g2<f, f.b, Object> X() {
                if (this.d == null) {
                    this.d = new g2<>(this.c, (this.a & 2) != 0, p(), w());
                    this.c = null;
                }
                return this.d;
            }

            private void Z() {
                if (k0.alwaysUseFieldBuilders) {
                    X();
                    T();
                    U();
                }
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public d build() {
                d dVarBuildPartial = buildPartial();
                if (dVarBuildPartial.isInitialized()) {
                    return dVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(dVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
            public d buildPartial() {
                d dVar = new d(this);
                I(dVar);
                if (this.a != 0) {
                    G(dVar);
                }
                y();
                return dVar;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.a = 0;
                this.b = "";
                g2<f, f.b, Object> g2Var = this.d;
                if (g2Var == null) {
                    this.c = Collections.EMPTY_LIST;
                } else {
                    this.c = null;
                    g2Var.h();
                }
                this.a &= -3;
                this.e = null;
                l2<e, e.b, Object> l2Var = this.f;
                if (l2Var != null) {
                    l2Var.d();
                    this.f = null;
                }
                g2<c, c.b, Object> g2Var2 = this.h;
                if (g2Var2 == null) {
                    this.g = Collections.EMPTY_LIST;
                } else {
                    this.g = null;
                    g2Var2.h();
                }
                this.a &= -9;
                this.i = t0.g();
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
            public d getDefaultInstanceForType() {
                return d.X();
            }

            public e R() {
                l2<e, e.b, Object> l2Var = this.f;
                if (l2Var != null) {
                    return (e) l2Var.f();
                }
                e eVar = this.e;
                return eVar == null ? e.c0() : eVar;
            }

            public e.b S() {
                this.a |= 4;
                z();
                return (e.b) T().e();
            }

            public f V(int i) {
                g2<f, f.b, Object> g2Var = this.d;
                return g2Var == null ? this.c.get(i) : (f) g2Var.o(i);
            }

            public int W() {
                g2<f, f.b, Object> g2Var = this.d;
                return g2Var == null ? this.c.size() : g2Var.n();
            }

            public boolean Y() {
                return (this.a & 4) != 0;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.b = kVar.s();
                                    this.a |= 1;
                                } else if (iL == 18) {
                                    f fVar = (f) kVar.B(f.h, zVar);
                                    g2<f, f.b, Object> g2Var = this.d;
                                    if (g2Var == null) {
                                        P();
                                        this.c.add(fVar);
                                    } else {
                                        g2Var.f(fVar);
                                    }
                                } else if (iL == 26) {
                                    kVar.C(T().e(), zVar);
                                    this.a |= 4;
                                } else if (iL == 34) {
                                    c cVar = (c) kVar.B(c.g, zVar);
                                    g2<c, c.b, Object> g2Var2 = this.h;
                                    if (g2Var2 == null) {
                                        O();
                                        this.g.add(cVar);
                                    } else {
                                        g2Var2.f(cVar);
                                    }
                                } else if (iL == 42) {
                                    com.google.protobuf.j jVarS = kVar.s();
                                    N();
                                    this.i.w(jVarS);
                                } else if (!super.A(kVar, zVar, iL)) {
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

            public b b0(d dVar) {
                if (dVar == d.X()) {
                    return this;
                }
                if (dVar.j0()) {
                    this.b = dVar.c;
                    this.a |= 1;
                    z();
                }
                if (this.d == null) {
                    if (!dVar.d.isEmpty()) {
                        if (this.c.isEmpty()) {
                            this.c = dVar.d;
                            this.a &= -3;
                        } else {
                            P();
                            this.c.addAll(dVar.d);
                        }
                        z();
                    }
                } else if (!dVar.d.isEmpty()) {
                    if (this.d.u()) {
                        this.d.i();
                        this.d = null;
                        this.c = dVar.d;
                        this.a &= -3;
                        this.d = k0.alwaysUseFieldBuilders ? X() : null;
                    } else {
                        this.d.b(dVar.d);
                    }
                }
                if (dVar.k0()) {
                    e0(dVar.a0());
                }
                if (this.h == null) {
                    if (!dVar.f.isEmpty()) {
                        if (this.g.isEmpty()) {
                            this.g = dVar.f;
                            this.a &= -9;
                        } else {
                            O();
                            this.g.addAll(dVar.f);
                        }
                        z();
                    }
                } else if (!dVar.f.isEmpty()) {
                    if (this.h.u()) {
                        this.h.i();
                        this.h = null;
                        this.g = dVar.f;
                        this.a &= -9;
                        this.h = k0.alwaysUseFieldBuilders ? U() : null;
                    } else {
                        this.h.b(dVar.f);
                    }
                }
                if (!dVar.g.isEmpty()) {
                    if (this.i.isEmpty()) {
                        this.i = dVar.g;
                        this.a |= 16;
                    } else {
                        N();
                        this.i.addAll(dVar.g);
                    }
                    z();
                }
                mo354mergeUnknownFields(dVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof d) {
                    return b0((d) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            public b e0(e eVar) {
                e eVar2;
                l2<e, e.b, Object> l2Var = this.f;
                if (l2Var != null) {
                    l2Var.h(eVar);
                } else if ((this.a & 4) == 0 || (eVar2 = this.e) == null || eVar2 == e.c0()) {
                    this.e = eVar;
                } else {
                    S().m0(eVar);
                }
                if (this.e != null) {
                    this.a |= 4;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.s;
            }

            @Override // com.google.protobuf.k0.b
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                for (int i = 0; i < W(); i++) {
                    if (!V(i).isInitialized()) {
                        return false;
                    }
                }
                return !Y() || R().isInitialized();
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.t.d(d.class, b.class);
            }

            private b() {
                this.b = "";
                List list = Collections.EMPTY_LIST;
                this.c = list;
                this.g = list;
                this.i = t0.g();
                Z();
            }

            private b(k0.c cVar) {
                super(cVar);
                this.b = "";
                List list = Collections.EMPTY_LIST;
                this.c = list;
                this.g = list;
                this.i = t0.g();
                Z();
            }
        }

        private d(k0.b<?> bVar) {
            super(bVar);
            this.c = "";
            this.g = t0.g();
            this.h = (byte) -1;
        }

        private d() {
            this.c = "";
            this.g = t0.g();
            this.h = (byte) -1;
            this.c = "";
            List list = Collections.EMPTY_LIST;
            this.d = list;
            this.f = list;
            this.g = t0.g();
        }
    }

    public static final class e extends k0.e<e> implements k0.f {
        private static final e j = new e();

        @Deprecated
        public static final y1<e> k = new a();
        private static final long serialVersionUID = 0;
        private int c;
        private boolean d;
        private boolean e;
        private boolean f;
        private i g;
        private List<v> h;
        private byte i;

        class a extends com.google.protobuf.c<e> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public e j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarP0 = e.p0();
                try {
                    bVarP0.mergeFrom(kVar, zVar);
                    return bVarP0.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarP0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarP0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarP0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        static /* synthetic */ int a0(e eVar, int i) {
            int i2 = i | eVar.c;
            eVar.c = i2;
            return i2;
        }

        public static e c0() {
            return j;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.M;
        }

        public static b p0() {
            return j.toBuilder();
        }

        public boolean b0() {
            return this.d;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
        public e getDefaultInstanceForType() {
            return j;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof e)) {
                return super.equals(obj);
            }
            e eVar = (e) obj;
            if (l0() != eVar.l0()) {
                return false;
            }
            if ((l0() && b0() != eVar.b0()) || m0() != eVar.m0()) {
                return false;
            }
            if ((m0() && f0() != eVar.f0()) || n0() != eVar.n0()) {
                return false;
            }
            if ((!n0() || g0() == eVar.g0()) && o0() == eVar.o0()) {
                return (!o0() || h0().equals(eVar.h0())) && k0().equals(eVar.k0()) && getUnknownFields().equals(eVar.getUnknownFields()) && O().equals(eVar.O());
            }
            return false;
        }

        public boolean f0() {
            return this.e;
        }

        @Deprecated
        public boolean g0() {
            return this.f;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<e> getParserForType() {
            return k;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iE = (this.c & 1) != 0 ? com.google.protobuf.m.e(2, this.d) : 0;
            if ((2 & this.c) != 0) {
                iE += com.google.protobuf.m.e(3, this.e);
            }
            if ((this.c & 4) != 0) {
                iE += com.google.protobuf.m.e(6, this.f);
            }
            if ((this.c & 8) != 0) {
                iE += com.google.protobuf.m.G(7, h0());
            }
            for (int i2 = 0; i2 < this.h.size(); i2++) {
                iE += com.google.protobuf.m.G(c.EDITION_PROTO3_VALUE, this.h.get(i2));
            }
            int iN = iE + N() + getUnknownFields().getSerializedSize();
            this.memoizedSize = iN;
            return iN;
        }

        public i h0() {
            i iVar = this.g;
            return iVar == null ? i.b0() : iVar;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (l0()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + m0.c(b0());
            }
            if (m0()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + m0.c(f0());
            }
            if (n0()) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + m0.c(g0());
            }
            if (o0()) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + h0().hashCode();
            }
            if (j0() > 0) {
                iHashCode = (((iHashCode * 37) + c.EDITION_PROTO3_VALUE) * 53) + k0().hashCode();
            }
            int iE = (com.google.protobuf.a.e(iHashCode, O()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iE;
            return iE;
        }

        public v i0(int i) {
            return this.h.get(i);
        }

        @Override // com.google.protobuf.k0.e, com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.i;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            if (o0() && !h0().isInitialized()) {
                this.i = (byte) 0;
                return false;
            }
            for (int i = 0; i < j0(); i++) {
                if (!i0(i).isInitialized()) {
                    this.i = (byte) 0;
                    return false;
                }
            }
            if (M()) {
                this.i = (byte) 1;
                return true;
            }
            this.i = (byte) 0;
            return false;
        }

        public int j0() {
            return this.h.size();
        }

        public List<v> k0() {
            return this.h;
        }

        public boolean l0() {
            return (this.c & 1) != 0;
        }

        public boolean m0() {
            return (this.c & 2) != 0;
        }

        @Deprecated
        public boolean n0() {
            return (this.c & 4) != 0;
        }

        public boolean o0() {
            return (this.c & 8) != 0;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return p0();
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.N.d(e.class, b.class);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == j ? new b() : new b().m0(this);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            k0.e<MessageT>.a aVarR = R();
            if ((this.c & 1) != 0) {
                mVar.l0(2, this.d);
            }
            if ((this.c & 2) != 0) {
                mVar.l0(3, this.e);
            }
            if ((this.c & 4) != 0) {
                mVar.l0(6, this.f);
            }
            if ((this.c & 8) != 0) {
                mVar.J0(7, h0());
            }
            for (int i = 0; i < this.h.size(); i++) {
                mVar.J0(c.EDITION_PROTO3_VALUE, this.h.get(i));
            }
            aVarR.a(536870912, mVar);
            getUnknownFields().writeTo(mVar);
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new e();
        }

        public static final class b extends k0.d<e, b> implements k0.f {
            private int b;
            private boolean c;
            private boolean d;
            private boolean e;
            private i f;
            private l2<i, i.b, Object> g;
            private List<v> h;
            private g2<v, v.b, Object> i;

            private void S(e eVar) {
                int i;
                int i2 = this.b;
                if ((i2 & 1) != 0) {
                    eVar.d = this.c;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 2) != 0) {
                    eVar.e = this.d;
                    i |= 2;
                }
                if ((i2 & 4) != 0) {
                    eVar.f = this.e;
                    i |= 4;
                }
                if ((i2 & 8) != 0) {
                    l2<i, i.b, Object> l2Var = this.g;
                    eVar.g = l2Var == null ? this.f : (i) l2Var.b();
                    i |= 8;
                }
                e.a0(eVar, i);
            }

            private void T(e eVar) {
                g2<v, v.b, Object> g2Var = this.i;
                if (g2Var != null) {
                    eVar.h = g2Var.g();
                    return;
                }
                if ((this.b & 16) != 0) {
                    this.h = Collections.unmodifiableList(this.h);
                    this.b &= -17;
                }
                eVar.h = this.h;
            }

            private void Y() {
                if ((this.b & 16) == 0) {
                    this.h = new ArrayList(this.h);
                    this.b |= 16;
                }
            }

            private l2<i, i.b, Object> d0() {
                if (this.g == null) {
                    this.g = new l2<>(a0(), p(), w());
                    this.f = null;
                }
                return this.g;
            }

            private g2<v, v.b, Object> g0() {
                if (this.i == null) {
                    this.i = new g2<>(this.h, (this.b & 16) != 0, p(), w());
                    this.h = null;
                }
                return this.i;
            }

            private void i0() {
                if (k0.alwaysUseFieldBuilders) {
                    d0();
                    g0();
                }
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
            public e build() {
                e eVarBuildPartial = buildPartial();
                if (eVarBuildPartial.isInitialized()) {
                    return eVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(eVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public e buildPartial() {
                e eVar = new e(this);
                T(eVar);
                if (this.b != 0) {
                    S(eVar);
                }
                y();
                return eVar;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.b = 0;
                this.c = false;
                this.d = false;
                this.e = false;
                this.f = null;
                l2<i, i.b, Object> l2Var = this.g;
                if (l2Var != null) {
                    l2Var.d();
                    this.g = null;
                }
                g2<v, v.b, Object> g2Var = this.i;
                if (g2Var == null) {
                    this.h = Collections.EMPTY_LIST;
                } else {
                    this.h = null;
                    g2Var.h();
                }
                this.b &= -17;
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public e getDefaultInstanceForType() {
                return e.c0();
            }

            public i a0() {
                l2<i, i.b, Object> l2Var = this.g;
                if (l2Var != null) {
                    return (i) l2Var.f();
                }
                i iVar = this.f;
                return iVar == null ? i.b0() : iVar;
            }

            public i.b b0() {
                this.b |= 8;
                z();
                return (i.b) d0().e();
            }

            public v e0(int i) {
                g2<v, v.b, Object> g2Var = this.i;
                return g2Var == null ? this.h.get(i) : (v) g2Var.o(i);
            }

            public int f0() {
                g2<v, v.b, Object> g2Var = this.i;
                return g2Var == null ? this.h.size() : g2Var.n();
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.M;
            }

            public boolean h0() {
                return (this.b & 8) != 0;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                if (h0() && !a0().isInitialized()) {
                    return false;
                }
                for (int i = 0; i < f0(); i++) {
                    if (!e0(i).isInitialized()) {
                        return false;
                    }
                }
                return K();
            }

            public b j0(i iVar) {
                i iVar2;
                l2<i, i.b, Object> l2Var = this.g;
                if (l2Var != null) {
                    l2Var.h(iVar);
                } else if ((this.b & 8) == 0 || (iVar2 = this.f) == null || iVar2 == i.b0()) {
                    this.f = iVar;
                } else {
                    b0().Z(iVar);
                }
                if (this.f != null) {
                    this.b |= 8;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 16) {
                                    this.c = kVar.r();
                                    this.b |= 1;
                                } else if (iL == 24) {
                                    this.d = kVar.r();
                                    this.b |= 2;
                                } else if (iL == 48) {
                                    this.e = kVar.r();
                                    this.b |= 4;
                                } else if (iL == 58) {
                                    kVar.C(d0().e(), zVar);
                                    this.b |= 8;
                                } else if (iL == 7994) {
                                    v vVar = (v) kVar.B(v.l, zVar);
                                    g2<v, v.b, Object> g2Var = this.i;
                                    if (g2Var == null) {
                                        Y();
                                        this.h.add(vVar);
                                    } else {
                                        g2Var.f(vVar);
                                    }
                                } else if (!super.A(kVar, zVar, iL)) {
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

            public b m0(e eVar) {
                if (eVar == e.c0()) {
                    return this;
                }
                if (eVar.l0()) {
                    r0(eVar.b0());
                }
                if (eVar.m0()) {
                    s0(eVar.f0());
                }
                if (eVar.n0()) {
                    t0(eVar.g0());
                }
                if (eVar.o0()) {
                    j0(eVar.h0());
                }
                if (this.i == null) {
                    if (!eVar.h.isEmpty()) {
                        if (this.h.isEmpty()) {
                            this.h = eVar.h;
                            this.b &= -17;
                        } else {
                            Y();
                            this.h.addAll(eVar.h);
                        }
                        z();
                    }
                } else if (!eVar.h.isEmpty()) {
                    if (this.i.u()) {
                        this.i.i();
                        this.i = null;
                        this.h = eVar.h;
                        this.b &= -17;
                        this.i = k0.alwaysUseFieldBuilders ? g0() : null;
                    } else {
                        this.i.b(eVar.h);
                    }
                }
                L(eVar);
                mo354mergeUnknownFields(eVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof e) {
                    return m0((e) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.N.d(e.class, b.class);
            }

            public b r0(boolean z) {
                this.c = z;
                this.b |= 1;
                z();
                return this;
            }

            public b s0(boolean z) {
                this.d = z;
                this.b |= 2;
                z();
                return this;
            }

            @Deprecated
            public b t0(boolean z) {
                this.e = z;
                this.b |= 4;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b
            /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            private b() {
                this.h = Collections.EMPTY_LIST;
                i0();
            }

            private b(k0.c cVar) {
                super(cVar);
                this.h = Collections.EMPTY_LIST;
                i0();
            }
        }

        private e(k0.d<e, ?> dVar) {
            super(dVar);
            this.d = false;
            this.e = false;
            this.f = false;
            this.i = (byte) -1;
        }

        private e() {
            this.d = false;
            this.e = false;
            this.f = false;
            this.i = (byte) -1;
            this.h = Collections.EMPTY_LIST;
        }
    }

    public static final class f extends k0 implements n1 {
        private static final f g = new f();

        @Deprecated
        public static final y1<f> h = new a();
        private static final long serialVersionUID = 0;
        private int b;
        private volatile Object c;
        private int d;
        private g e;
        private byte f;

        class a extends com.google.protobuf.c<f> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public f j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarA0 = f.a0();
                try {
                    bVarA0.mergeFrom(kVar, zVar);
                    return bVarA0.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarA0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarA0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarA0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        static /* synthetic */ int R(f fVar, int i) {
            int i2 = i | fVar.b;
            fVar.b = i2;
            return i2;
        }

        public static f S() {
            return g;
        }

        public static b a0() {
            return g.toBuilder();
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.w;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
        public f getDefaultInstanceForType() {
            return g;
        }

        public int U() {
            return this.d;
        }

        public g V() {
            g gVar = this.e;
            return gVar == null ? g.b0() : gVar;
        }

        public boolean W() {
            return (this.b & 1) != 0;
        }

        public boolean X() {
            return (this.b & 2) != 0;
        }

        public boolean Z() {
            return (this.b & 4) != 0;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return a0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == g ? new b() : new b().T(this);
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof f)) {
                return super.equals(obj);
            }
            f fVar = (f) obj;
            if (W() != fVar.W()) {
                return false;
            }
            if ((W() && !getName().equals(fVar.getName())) || X() != fVar.X()) {
                return false;
            }
            if ((!X() || U() == fVar.U()) && Z() == fVar.Z()) {
                return (!Z() || V().equals(fVar.V())) && getUnknownFields().equals(fVar.getUnknownFields());
            }
            return false;
        }

        public String getName() {
            Object obj = this.c;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.c = strM;
            }
            return strM;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<f> getParserForType() {
            return h;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.b & 1) != 0 ? k0.l(1, this.c) : 0;
            if ((this.b & 2) != 0) {
                iL += com.google.protobuf.m.x(2, this.d);
            }
            if ((this.b & 4) != 0) {
                iL += com.google.protobuf.m.G(3, V());
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (W()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (X()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + U();
            }
            if (Z()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + V().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.f;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            if (!Z() || V().isInitialized()) {
                this.f = (byte) 1;
                return true;
            }
            this.f = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.x.d(f.class, b.class);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if ((this.b & 1) != 0) {
                k0.J(mVar, 1, this.c);
            }
            if ((this.b & 2) != 0) {
                mVar.F0(2, this.d);
            }
            if ((this.b & 4) != 0) {
                mVar.J0(3, V());
            }
            getUnknownFields().writeTo(mVar);
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new f();
        }

        public static final class b extends k0.b<b> implements n1 {
            private int a;
            private Object b;
            private int c;
            private g d;
            private l2<g, g.b, Object> e;

            private void G(f fVar) {
                int i;
                int i2 = this.a;
                if ((i2 & 1) != 0) {
                    fVar.c = this.b;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 2) != 0) {
                    fVar.d = this.c;
                    i |= 2;
                }
                if ((i2 & 4) != 0) {
                    l2<g, g.b, Object> l2Var = this.e;
                    fVar.e = l2Var == null ? this.d : (g) l2Var.b();
                    i |= 4;
                }
                f.R(fVar, i);
            }

            private l2<g, g.b, Object> P() {
                if (this.e == null) {
                    this.e = new l2<>(N(), p(), w());
                    this.d = null;
                }
                return this.e;
            }

            private void R() {
                if (k0.alwaysUseFieldBuilders) {
                    P();
                }
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public f build() {
                f fVarBuildPartial = buildPartial();
                if (fVarBuildPartial.isInitialized()) {
                    return fVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(fVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
            public f buildPartial() {
                f fVar = new f(this);
                if (this.a != 0) {
                    G(fVar);
                }
                y();
                return fVar;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.a = 0;
                this.b = "";
                this.c = 0;
                this.d = null;
                l2<g, g.b, Object> l2Var = this.e;
                if (l2Var != null) {
                    l2Var.d();
                    this.e = null;
                }
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public f getDefaultInstanceForType() {
                return f.S();
            }

            public g N() {
                l2<g, g.b, Object> l2Var = this.e;
                if (l2Var != null) {
                    return (g) l2Var.f();
                }
                g gVar = this.d;
                return gVar == null ? g.b0() : gVar;
            }

            public g.b O() {
                this.a |= 4;
                z();
                return (g.b) P().e();
            }

            public boolean Q() {
                return (this.a & 4) != 0;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.b = kVar.s();
                                    this.a |= 1;
                                } else if (iL == 16) {
                                    this.c = kVar.z();
                                    this.a |= 2;
                                } else if (iL == 26) {
                                    kVar.C(P().e(), zVar);
                                    this.a |= 4;
                                } else if (!super.A(kVar, zVar, iL)) {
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

            public b T(f fVar) {
                if (fVar == f.S()) {
                    return this;
                }
                if (fVar.W()) {
                    this.b = fVar.c;
                    this.a |= 1;
                    z();
                }
                if (fVar.X()) {
                    Z(fVar.U());
                }
                if (fVar.Z()) {
                    V(fVar.V());
                }
                mo354mergeUnknownFields(fVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof f) {
                    return T((f) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            public b V(g gVar) {
                g gVar2;
                l2<g, g.b, Object> l2Var = this.e;
                if (l2Var != null) {
                    l2Var.h(gVar);
                } else if ((this.a & 4) == 0 || (gVar2 = this.d) == null || gVar2 == g.b0()) {
                    this.d = gVar;
                } else {
                    O().m0(gVar);
                }
                if (this.d != null) {
                    this.a |= 4;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            public b Y(String str) {
                str.getClass();
                this.b = str;
                this.a |= 1;
                z();
                return this;
            }

            public b Z(int i) {
                this.c = i;
                this.a |= 2;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.b
            /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.w;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                return !Q() || N().isInitialized();
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.x.d(f.class, b.class);
            }

            private b() {
                this.b = "";
                R();
            }

            private b(k0.c cVar) {
                super(cVar);
                this.b = "";
                R();
            }
        }

        private f(k0.b<?> bVar) {
            super(bVar);
            this.c = "";
            this.d = 0;
            this.f = (byte) -1;
        }

        private f() {
            this.c = "";
            this.d = 0;
            this.f = (byte) -1;
            this.c = "";
        }
    }

    public static final class g extends k0.e<g> implements k0.f {
        private static final g i = new g();

        @Deprecated
        public static final y1<g> j = new a();
        private static final long serialVersionUID = 0;
        private int c;
        private boolean d;
        private i e;
        private boolean f;
        private List<v> g;
        private byte h;

        class a extends com.google.protobuf.c<g> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public g j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarM0 = g.m0();
                try {
                    bVarM0.mergeFrom(kVar, zVar);
                    return bVarM0.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarM0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarM0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarM0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        static /* synthetic */ int Z(g gVar, int i2) {
            int i3 = i2 | gVar.c;
            gVar.c = i3;
            return i3;
        }

        public static g b0() {
            return i;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.O;
        }

        public static b m0() {
            return i.toBuilder();
        }

        public boolean a0() {
            return this.f;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public g getDefaultInstanceForType() {
            return i;
        }

        public boolean e0() {
            return this.d;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof g)) {
                return super.equals(obj);
            }
            g gVar = (g) obj;
            if (k0() != gVar.k0()) {
                return false;
            }
            if ((k0() && e0() != gVar.e0()) || l0() != gVar.l0()) {
                return false;
            }
            if ((!l0() || f0().equals(gVar.f0())) && j0() == gVar.j0()) {
                return (!j0() || a0() == gVar.a0()) && i0().equals(gVar.i0()) && getUnknownFields().equals(gVar.getUnknownFields()) && O().equals(gVar.O());
            }
            return false;
        }

        public i f0() {
            i iVar = this.e;
            return iVar == null ? i.b0() : iVar;
        }

        public v g0(int i2) {
            return this.g.get(i2);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<g> getParserForType() {
            return j;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iE = (this.c & 1) != 0 ? com.google.protobuf.m.e(1, this.d) : 0;
            if ((this.c & 2) != 0) {
                iE += com.google.protobuf.m.G(2, f0());
            }
            if ((this.c & 4) != 0) {
                iE += com.google.protobuf.m.e(3, this.f);
            }
            for (int i3 = 0; i3 < this.g.size(); i3++) {
                iE += com.google.protobuf.m.G(c.EDITION_PROTO3_VALUE, this.g.get(i3));
            }
            int iN = iE + N() + getUnknownFields().getSerializedSize();
            this.memoizedSize = iN;
            return iN;
        }

        public int h0() {
            return this.g.size();
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (k0()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + m0.c(e0());
            }
            if (l0()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + f0().hashCode();
            }
            if (j0()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + m0.c(a0());
            }
            if (h0() > 0) {
                iHashCode = (((iHashCode * 37) + c.EDITION_PROTO3_VALUE) * 53) + i0().hashCode();
            }
            int iE = (com.google.protobuf.a.e(iHashCode, O()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iE;
            return iE;
        }

        public List<v> i0() {
            return this.g;
        }

        @Override // com.google.protobuf.k0.e, com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.h;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            if (l0() && !f0().isInitialized()) {
                this.h = (byte) 0;
                return false;
            }
            for (int i2 = 0; i2 < h0(); i2++) {
                if (!g0(i2).isInitialized()) {
                    this.h = (byte) 0;
                    return false;
                }
            }
            if (M()) {
                this.h = (byte) 1;
                return true;
            }
            this.h = (byte) 0;
            return false;
        }

        public boolean j0() {
            return (this.c & 4) != 0;
        }

        public boolean k0() {
            return (this.c & 1) != 0;
        }

        public boolean l0() {
            return (this.c & 2) != 0;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return m0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == i ? new b() : new b().m0(this);
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.P.d(g.class, b.class);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            k0.e<MessageT>.a aVarR = R();
            if ((this.c & 1) != 0) {
                mVar.l0(1, this.d);
            }
            if ((this.c & 2) != 0) {
                mVar.J0(2, f0());
            }
            if ((this.c & 4) != 0) {
                mVar.l0(3, this.f);
            }
            for (int i2 = 0; i2 < this.g.size(); i2++) {
                mVar.J0(c.EDITION_PROTO3_VALUE, this.g.get(i2));
            }
            aVarR.a(536870912, mVar);
            getUnknownFields().writeTo(mVar);
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new g();
        }

        public static final class b extends k0.d<g, b> implements k0.f {
            private int b;
            private boolean c;
            private i d;
            private l2<i, i.b, Object> e;
            private boolean f;
            private List<v> g;
            private g2<v, v.b, Object> h;

            private void S(g gVar) {
                int i;
                int i2 = this.b;
                if ((i2 & 1) != 0) {
                    gVar.d = this.c;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 2) != 0) {
                    l2<i, i.b, Object> l2Var = this.e;
                    gVar.e = l2Var == null ? this.d : (i) l2Var.b();
                    i |= 2;
                }
                if ((i2 & 4) != 0) {
                    gVar.f = this.f;
                    i |= 4;
                }
                g.Z(gVar, i);
            }

            private void T(g gVar) {
                g2<v, v.b, Object> g2Var = this.h;
                if (g2Var != null) {
                    gVar.g = g2Var.g();
                    return;
                }
                if ((this.b & 8) != 0) {
                    this.g = Collections.unmodifiableList(this.g);
                    this.b &= -9;
                }
                gVar.g = this.g;
            }

            private void Y() {
                if ((this.b & 8) == 0) {
                    this.g = new ArrayList(this.g);
                    this.b |= 8;
                }
            }

            private l2<i, i.b, Object> d0() {
                if (this.e == null) {
                    this.e = new l2<>(a0(), p(), w());
                    this.d = null;
                }
                return this.e;
            }

            private g2<v, v.b, Object> g0() {
                if (this.h == null) {
                    this.h = new g2<>(this.g, (this.b & 8) != 0, p(), w());
                    this.g = null;
                }
                return this.h;
            }

            private void i0() {
                if (k0.alwaysUseFieldBuilders) {
                    d0();
                    g0();
                }
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
            public g build() {
                g gVarBuildPartial = buildPartial();
                if (gVarBuildPartial.isInitialized()) {
                    return gVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(gVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public g buildPartial() {
                g gVar = new g(this);
                T(gVar);
                if (this.b != 0) {
                    S(gVar);
                }
                y();
                return gVar;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.b = 0;
                this.c = false;
                this.d = null;
                l2<i, i.b, Object> l2Var = this.e;
                if (l2Var != null) {
                    l2Var.d();
                    this.e = null;
                }
                this.f = false;
                g2<v, v.b, Object> g2Var = this.h;
                if (g2Var == null) {
                    this.g = Collections.EMPTY_LIST;
                } else {
                    this.g = null;
                    g2Var.h();
                }
                this.b &= -9;
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public g getDefaultInstanceForType() {
                return g.b0();
            }

            public i a0() {
                l2<i, i.b, Object> l2Var = this.e;
                if (l2Var != null) {
                    return (i) l2Var.f();
                }
                i iVar = this.d;
                return iVar == null ? i.b0() : iVar;
            }

            public i.b b0() {
                this.b |= 2;
                z();
                return (i.b) d0().e();
            }

            public v e0(int i) {
                g2<v, v.b, Object> g2Var = this.h;
                return g2Var == null ? this.g.get(i) : (v) g2Var.o(i);
            }

            public int f0() {
                g2<v, v.b, Object> g2Var = this.h;
                return g2Var == null ? this.g.size() : g2Var.n();
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.O;
            }

            public boolean h0() {
                return (this.b & 2) != 0;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                if (h0() && !a0().isInitialized()) {
                    return false;
                }
                for (int i = 0; i < f0(); i++) {
                    if (!e0(i).isInitialized()) {
                        return false;
                    }
                }
                return K();
            }

            public b j0(i iVar) {
                i iVar2;
                l2<i, i.b, Object> l2Var = this.e;
                if (l2Var != null) {
                    l2Var.h(iVar);
                } else if ((this.b & 2) == 0 || (iVar2 = this.d) == null || iVar2 == i.b0()) {
                    this.d = iVar;
                } else {
                    b0().Z(iVar);
                }
                if (this.d != null) {
                    this.b |= 2;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.c = kVar.r();
                                    this.b |= 1;
                                } else if (iL == 18) {
                                    kVar.C(d0().e(), zVar);
                                    this.b |= 2;
                                } else if (iL == 24) {
                                    this.f = kVar.r();
                                    this.b |= 4;
                                } else if (iL == 7994) {
                                    v vVar = (v) kVar.B(v.l, zVar);
                                    g2<v, v.b, Object> g2Var = this.h;
                                    if (g2Var == null) {
                                        Y();
                                        this.g.add(vVar);
                                    } else {
                                        g2Var.f(vVar);
                                    }
                                } else if (!super.A(kVar, zVar, iL)) {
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

            public b m0(g gVar) {
                if (gVar == g.b0()) {
                    return this;
                }
                if (gVar.k0()) {
                    s0(gVar.e0());
                }
                if (gVar.l0()) {
                    j0(gVar.f0());
                }
                if (gVar.j0()) {
                    r0(gVar.a0());
                }
                if (this.h == null) {
                    if (!gVar.g.isEmpty()) {
                        if (this.g.isEmpty()) {
                            this.g = gVar.g;
                            this.b &= -9;
                        } else {
                            Y();
                            this.g.addAll(gVar.g);
                        }
                        z();
                    }
                } else if (!gVar.g.isEmpty()) {
                    if (this.h.u()) {
                        this.h.i();
                        this.h = null;
                        this.g = gVar.g;
                        this.b &= -9;
                        this.h = k0.alwaysUseFieldBuilders ? g0() : null;
                    } else {
                        this.h.b(gVar.g);
                    }
                }
                L(gVar);
                mo354mergeUnknownFields(gVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof g) {
                    return m0((g) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.P.d(g.class, b.class);
            }

            public b r0(boolean z) {
                this.f = z;
                this.b |= 4;
                z();
                return this;
            }

            public b s0(boolean z) {
                this.c = z;
                this.b |= 1;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b
            /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            private b() {
                this.g = Collections.EMPTY_LIST;
                i0();
            }

            private b(k0.c cVar) {
                super(cVar);
                this.g = Collections.EMPTY_LIST;
                i0();
            }
        }

        private g(k0.d<g, ?> dVar) {
            super(dVar);
            this.d = false;
            this.f = false;
            this.h = (byte) -1;
        }

        private g() {
            this.d = false;
            this.f = false;
            this.h = (byte) -1;
            this.g = Collections.EMPTY_LIST;
        }
    }

    public static final class h extends k0.e<h> implements k0.f {
        private static final h i = new h();

        @Deprecated
        public static final y1<h> j = new a();
        private static final long serialVersionUID = 0;
        private int c;
        private List<v> d;
        private List<c> e;
        private i f;
        private int g;
        private byte h;

        class a extends com.google.protobuf.c<h> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public h j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarN0 = h.n0();
                try {
                    bVarN0.mergeFrom(kVar, zVar);
                    return bVarN0.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarN0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarN0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarN0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        public static final class c extends k0 implements n1 {
            private static final c i = new c();

            @Deprecated
            public static final y1<c> j = new a();
            private static final long serialVersionUID = 0;
            private int b;
            private int c;
            private volatile Object d;
            private volatile Object e;
            private boolean f;
            private boolean g;
            private byte h;

            class a extends com.google.protobuf.c<c> {
                a() {
                }

                @Override // com.google.protobuf.y1
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public c j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    b bVarI0 = c.i0();
                    try {
                        bVarI0.mergeFrom(kVar, zVar);
                        return bVarI0.buildPartial();
                    } catch (n0 e) {
                        throw e.k(bVarI0.buildPartial());
                    } catch (v2 e2) {
                        throw e2.a().k(bVarI0.buildPartial());
                    } catch (IOException e3) {
                        throw new n0(e3).k(bVarI0.buildPartial());
                    }
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                    return super.a(bArr);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                    return super.b(jVar, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                    return super.c(jVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                    return super.d(kVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                    return super.e(inputStream, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                    return super.f(kVar, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                    return super.g(inputStream);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                    return super.h(inputStream, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                    return super.i(byteBuffer);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                    return super.k(inputStream);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                    return super.l(byteBuffer, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                    return super.m(bArr, zVar);
                }
            }

            static /* synthetic */ int U(c cVar, int i2) {
                int i3 = i2 | cVar.b;
                cVar.b = i3;
                return i3;
            }

            public static c V() {
                return i;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return p.m;
            }

            public static b i0() {
                return i.toBuilder();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public c getDefaultInstanceForType() {
                return i;
            }

            public String X() {
                Object obj = this.d;
                if (obj instanceof String) {
                    return (String) obj;
                }
                com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
                String strM = jVar.M();
                if (jVar.y()) {
                    this.d = strM;
                }
                return strM;
            }

            public int Z() {
                return this.c;
            }

            public boolean a0() {
                return this.g;
            }

            public boolean b0() {
                return this.f;
            }

            public boolean c0() {
                return (this.b & 2) != 0;
            }

            public boolean e0() {
                return (this.b & 1) != 0;
            }

            @Override // com.google.protobuf.a
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return super.equals(obj);
                }
                c cVar = (c) obj;
                if (e0() != cVar.e0()) {
                    return false;
                }
                if ((e0() && Z() != cVar.Z()) || c0() != cVar.c0()) {
                    return false;
                }
                if ((c0() && !X().equals(cVar.X())) || h0() != cVar.h0()) {
                    return false;
                }
                if ((h0() && !getType().equals(cVar.getType())) || g0() != cVar.g0()) {
                    return false;
                }
                if ((!g0() || b0() == cVar.b0()) && f0() == cVar.f0()) {
                    return (!f0() || a0() == cVar.a0()) && getUnknownFields().equals(cVar.getUnknownFields());
                }
                return false;
            }

            public boolean f0() {
                return (this.b & 16) != 0;
            }

            public boolean g0() {
                return (this.b & 8) != 0;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.k1
            public y1<c> getParserForType() {
                return j;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
            public int getSerializedSize() {
                int i2 = this.memoizedSize;
                if (i2 != -1) {
                    return i2;
                }
                int iX = (this.b & 1) != 0 ? com.google.protobuf.m.x(1, this.c) : 0;
                if ((this.b & 2) != 0) {
                    iX += k0.l(2, this.d);
                }
                if ((this.b & 4) != 0) {
                    iX += k0.l(3, this.e);
                }
                if ((this.b & 8) != 0) {
                    iX += com.google.protobuf.m.e(5, this.f);
                }
                if ((this.b & 16) != 0) {
                    iX += com.google.protobuf.m.e(6, this.g);
                }
                int serializedSize = iX + getUnknownFields().getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            public String getType() {
                Object obj = this.e;
                if (obj instanceof String) {
                    return (String) obj;
                }
                com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
                String strM = jVar.M();
                if (jVar.y()) {
                    this.e = strM;
                }
                return strM;
            }

            public boolean h0() {
                return (this.b & 4) != 0;
            }

            @Override // com.google.protobuf.a
            public int hashCode() {
                int i2 = this.memoizedHashCode;
                if (i2 != 0) {
                    return i2;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (e0()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + Z();
                }
                if (c0()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + X().hashCode();
                }
                if (h0()) {
                    iHashCode = (((iHashCode * 37) + 3) * 53) + getType().hashCode();
                }
                if (g0()) {
                    iHashCode = (((iHashCode * 37) + 5) * 53) + m0.c(b0());
                }
                if (f0()) {
                    iHashCode = (((iHashCode * 37) + 6) * 53) + m0.c(a0());
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
            public final boolean isInitialized() {
                byte b2 = this.h;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.h = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.k1
            /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
            public b newBuilderForType() {
                return i0();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.k0
            /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
            public b y(k0.c cVar) {
                return new b(cVar);
            }

            @Override // com.google.protobuf.k1
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public b toBuilder() {
                return this == i ? new b() : new b().O(this);
            }

            @Override // com.google.protobuf.k0
            protected k0.g r() {
                return p.n.d(c.class, b.class);
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                if ((this.b & 1) != 0) {
                    mVar.F0(1, this.c);
                }
                if ((this.b & 2) != 0) {
                    k0.J(mVar, 2, this.d);
                }
                if ((this.b & 4) != 0) {
                    k0.J(mVar, 3, this.e);
                }
                if ((this.b & 8) != 0) {
                    mVar.l0(5, this.f);
                }
                if ((this.b & 16) != 0) {
                    mVar.l0(6, this.g);
                }
                getUnknownFields().writeTo(mVar);
            }

            @Override // com.google.protobuf.k0
            protected Object z(k0.h hVar) {
                return new c();
            }

            public static final class b extends k0.b<b> implements n1 {
                private int a;
                private int b;
                private Object c;
                private Object d;
                private boolean e;
                private boolean f;

                private void G(c cVar) {
                    int i;
                    int i2 = this.a;
                    if ((i2 & 1) != 0) {
                        cVar.c = this.b;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if ((i2 & 2) != 0) {
                        cVar.d = this.c;
                        i |= 2;
                    }
                    if ((i2 & 4) != 0) {
                        cVar.e = this.d;
                        i |= 4;
                    }
                    if ((i2 & 8) != 0) {
                        cVar.f = this.e;
                        i |= 8;
                    }
                    if ((i2 & 16) != 0) {
                        cVar.g = this.f;
                        i |= 16;
                    }
                    c.U(cVar, i);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
                public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (b) super.addRepeatedField(gVar, obj);
                }

                @Override // com.google.protobuf.k1.a
                /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
                public c build() {
                    c cVarBuildPartial = buildPartial();
                    if (cVarBuildPartial.isInitialized()) {
                        return cVarBuildPartial;
                    }
                    throw com.google.protobuf.a.AbstractC0006a.k(cVarBuildPartial);
                }

                @Override // com.google.protobuf.k1.a
                /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
                public c buildPartial() {
                    c cVar = new c(this);
                    if (this.a != 0) {
                        G(cVar);
                    }
                    y();
                    return cVar;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
                public b mo352clear() {
                    super.mo352clear();
                    this.a = 0;
                    this.b = 0;
                    this.c = "";
                    this.d = "";
                    this.e = false;
                    this.f = false;
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
                public b clearField(com.google.protobuf.q.g gVar) {
                    return (b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
                public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                    return (b) super.mo353clearOneof(lVar);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
                /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
                public b mo348clone() {
                    return (b) super.mo348clone();
                }

                @Override // com.google.protobuf.l1
                /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
                public c getDefaultInstanceForType() {
                    return c.V();
                }

                @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
                /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
                public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 8) {
                                        this.b = kVar.z();
                                        this.a |= 1;
                                    } else if (iL == 18) {
                                        this.c = kVar.s();
                                        this.a |= 2;
                                    } else if (iL == 26) {
                                        this.d = kVar.s();
                                        this.a |= 4;
                                    } else if (iL == 40) {
                                        this.e = kVar.r();
                                        this.a |= 8;
                                    } else if (iL == 48) {
                                        this.f = kVar.r();
                                        this.a |= 16;
                                    } else if (!super.A(kVar, zVar, iL)) {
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

                public b O(c cVar) {
                    if (cVar == c.V()) {
                        return this;
                    }
                    if (cVar.e0()) {
                        S(cVar.Z());
                    }
                    if (cVar.c0()) {
                        this.c = cVar.d;
                        this.a |= 2;
                        z();
                    }
                    if (cVar.h0()) {
                        this.d = cVar.e;
                        this.a |= 4;
                        z();
                    }
                    if (cVar.g0()) {
                        V(cVar.b0());
                    }
                    if (cVar.f0()) {
                        T(cVar.a0());
                    }
                    mo354mergeUnknownFields(cVar.getUnknownFields());
                    z();
                    return this;
                }

                @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
                public b mergeFrom(h1 h1Var) {
                    if (h1Var instanceof c) {
                        return O((c) h1Var);
                    }
                    super.mergeFrom(h1Var);
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
                public final b mo354mergeUnknownFields(x2 x2Var) {
                    return (b) super.mo354mergeUnknownFields(x2Var);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
                public b setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (b) super.setField(gVar, obj);
                }

                public b S(int i) {
                    this.b = i;
                    this.a |= 1;
                    z();
                    return this;
                }

                public b T(boolean z) {
                    this.f = z;
                    this.a |= 16;
                    z();
                    return this;
                }

                @Override // com.google.protobuf.k0.b
                /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
                public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (b) super.setRepeatedField(gVar, i, obj);
                }

                public b V(boolean z) {
                    this.e = z;
                    this.a |= 8;
                    z();
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
                public final b setUnknownFields(x2 x2Var) {
                    return (b) super.setUnknownFields(x2Var);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
                public com.google.protobuf.q.b getDescriptorForType() {
                    return p.m;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
                public final boolean isInitialized() {
                    return true;
                }

                @Override // com.google.protobuf.k0.b
                protected k0.g r() {
                    return p.n.d(c.class, b.class);
                }

                private b() {
                    this.c = "";
                    this.d = "";
                }

                private b(k0.c cVar) {
                    super(cVar);
                    this.c = "";
                    this.d = "";
                }
            }

            private c(k0.b<?> bVar) {
                super(bVar);
                this.c = 0;
                this.d = "";
                this.e = "";
                this.f = false;
                this.g = false;
                this.h = (byte) -1;
            }

            private c() {
                this.c = 0;
                this.d = "";
                this.e = "";
                this.f = false;
                this.g = false;
                this.h = (byte) -1;
                this.d = "";
                this.e = "";
            }
        }

        public enum d implements m0.c {
            DECLARATION(0),
            UNVERIFIED(1);

            public static final int DECLARATION_VALUE = 0;
            public static final int UNVERIFIED_VALUE = 1;
            private final int value;
            private static final m0.d<d> internalValueMap = new a();
            private static final d[] VALUES = values();

            class a implements m0.d<d> {
                a() {
                }

                @Override // com.google.protobuf.m0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public d findValueByNumber(int i) {
                    return d.forNumber(i);
                }
            }

            d(int i) {
                this.value = i;
            }

            public static d forNumber(int i) {
                if (i == 0) {
                    return DECLARATION;
                }
                if (i != 1) {
                    return null;
                }
                return UNVERIFIED;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return h.getDescriptor().j().get(0);
            }

            public static m0.d<d> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.m0.c
            public final int getNumber() {
                return this.value;
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                return getDescriptor().j().get(ordinal());
            }

            @Deprecated
            public static d valueOf(int i) {
                return forNumber(i);
            }

            public static d valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        static /* synthetic */ int a0(h hVar, int i2) {
            int i3 = i2 | hVar.c;
            hVar.c = i3;
            return i3;
        }

        public static h e0() {
            return i;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.k;
        }

        public static b n0() {
            return i.toBuilder();
        }

        public int b0() {
            return this.e.size();
        }

        public List<c> c0() {
            return this.e;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof h)) {
                return super.equals(obj);
            }
            h hVar = (h) obj;
            if (!j0().equals(hVar.j0()) || !c0().equals(hVar.c0()) || l0() != hVar.l0()) {
                return false;
            }
            if ((!l0() || g0().equals(hVar.g0())) && m0() == hVar.m0()) {
                return (!m0() || this.g == hVar.g) && getUnknownFields().equals(hVar.getUnknownFields()) && O().equals(hVar.O());
            }
            return false;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
        public h getDefaultInstanceForType() {
            return i;
        }

        public i g0() {
            i iVar = this.f;
            return iVar == null ? i.b0() : iVar;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<h> getParserForType() {
            return j;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iG = 0;
            for (int i3 = 0; i3 < this.e.size(); i3++) {
                iG += com.google.protobuf.m.G(2, this.e.get(i3));
            }
            if ((this.c & 2) != 0) {
                iG += com.google.protobuf.m.l(3, this.g);
            }
            if ((this.c & 1) != 0) {
                iG += com.google.protobuf.m.G(50, g0());
            }
            for (int i4 = 0; i4 < this.d.size(); i4++) {
                iG += com.google.protobuf.m.G(c.EDITION_PROTO3_VALUE, this.d.get(i4));
            }
            int iN = iG + N() + getUnknownFields().getSerializedSize();
            this.memoizedSize = iN;
            return iN;
        }

        public v h0(int i2) {
            return this.d.get(i2);
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (i0() > 0) {
                iHashCode = (((iHashCode * 37) + c.EDITION_PROTO3_VALUE) * 53) + j0().hashCode();
            }
            if (b0() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + c0().hashCode();
            }
            if (l0()) {
                iHashCode = (((iHashCode * 37) + 50) * 53) + g0().hashCode();
            }
            if (m0()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + this.g;
            }
            int iE = (com.google.protobuf.a.e(iHashCode, O()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iE;
            return iE;
        }

        public int i0() {
            return this.d.size();
        }

        @Override // com.google.protobuf.k0.e, com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.h;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            for (int i2 = 0; i2 < i0(); i2++) {
                if (!h0(i2).isInitialized()) {
                    this.h = (byte) 0;
                    return false;
                }
            }
            if (l0() && !g0().isInitialized()) {
                this.h = (byte) 0;
                return false;
            }
            if (M()) {
                this.h = (byte) 1;
                return true;
            }
            this.h = (byte) 0;
            return false;
        }

        public List<v> j0() {
            return this.d;
        }

        public d k0() {
            d dVarForNumber = d.forNumber(this.g);
            return dVarForNumber == null ? d.UNVERIFIED : dVarForNumber;
        }

        public boolean l0() {
            return (this.c & 1) != 0;
        }

        public boolean m0() {
            return (this.c & 2) != 0;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return n0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == i ? new b() : new b().q0(this);
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.l.d(h.class, b.class);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            k0.e<MessageT>.a aVarR = R();
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                mVar.J0(2, this.e.get(i2));
            }
            if ((this.c & 2) != 0) {
                mVar.t0(3, this.g);
            }
            if ((this.c & 1) != 0) {
                mVar.J0(50, g0());
            }
            for (int i3 = 0; i3 < this.d.size(); i3++) {
                mVar.J0(c.EDITION_PROTO3_VALUE, this.d.get(i3));
            }
            aVarR.a(536870912, mVar);
            getUnknownFields().writeTo(mVar);
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new h();
        }

        public static final class b extends k0.d<h, b> implements k0.f {
            private int b;
            private List<v> c;
            private g2<v, v.b, Object> d;
            private List<c> e;
            private g2<c, c.b, Object> f;
            private i g;
            private l2<i, i.b, Object> h;
            private int i;

            private void S(h hVar) {
                int i;
                int i2 = this.b;
                if ((i2 & 4) != 0) {
                    l2<i, i.b, Object> l2Var = this.h;
                    hVar.f = l2Var == null ? this.g : (i) l2Var.b();
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 8) != 0) {
                    hVar.g = this.i;
                    i |= 2;
                }
                h.a0(hVar, i);
            }

            private void T(h hVar) {
                g2<v, v.b, Object> g2Var = this.d;
                if (g2Var == null) {
                    if ((this.b & 1) != 0) {
                        this.c = Collections.unmodifiableList(this.c);
                        this.b &= -2;
                    }
                    hVar.d = this.c;
                } else {
                    hVar.d = g2Var.g();
                }
                g2<c, c.b, Object> g2Var2 = this.f;
                if (g2Var2 != null) {
                    hVar.e = g2Var2.g();
                    return;
                }
                if ((this.b & 2) != 0) {
                    this.e = Collections.unmodifiableList(this.e);
                    this.b &= -3;
                }
                hVar.e = this.e;
            }

            private void Y() {
                if ((this.b & 2) == 0) {
                    this.e = new ArrayList(this.e);
                    this.b |= 2;
                }
            }

            private void Z() {
                if ((this.b & 1) == 0) {
                    this.c = new ArrayList(this.c);
                    this.b |= 1;
                }
            }

            private g2<c, c.b, Object> a0() {
                if (this.f == null) {
                    this.f = new g2<>(this.e, (this.b & 2) != 0, p(), w());
                    this.e = null;
                }
                return this.f;
            }

            private l2<i, i.b, Object> f0() {
                if (this.h == null) {
                    this.h = new l2<>(d0(), p(), w());
                    this.g = null;
                }
                return this.h;
            }

            private g2<v, v.b, Object> i0() {
                if (this.d == null) {
                    this.d = new g2<>(this.c, (this.b & 1) != 0, p(), w());
                    this.c = null;
                }
                return this.d;
            }

            private void l0() {
                if (k0.alwaysUseFieldBuilders) {
                    i0();
                    a0();
                    f0();
                }
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
            public h build() {
                h hVarBuildPartial = buildPartial();
                if (hVarBuildPartial.isInitialized()) {
                    return hVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(hVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public h buildPartial() {
                h hVar = new h(this);
                T(hVar);
                if (this.b != 0) {
                    S(hVar);
                }
                y();
                return hVar;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.b = 0;
                g2<v, v.b, Object> g2Var = this.d;
                if (g2Var == null) {
                    this.c = Collections.EMPTY_LIST;
                } else {
                    this.c = null;
                    g2Var.h();
                }
                this.b &= -2;
                g2<c, c.b, Object> g2Var2 = this.f;
                if (g2Var2 == null) {
                    this.e = Collections.EMPTY_LIST;
                } else {
                    this.e = null;
                    g2Var2.h();
                }
                this.b &= -3;
                this.g = null;
                l2<i, i.b, Object> l2Var = this.h;
                if (l2Var != null) {
                    l2Var.d();
                    this.h = null;
                }
                this.i = 1;
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public h getDefaultInstanceForType() {
                return h.e0();
            }

            public i d0() {
                l2<i, i.b, Object> l2Var = this.h;
                if (l2Var != null) {
                    return (i) l2Var.f();
                }
                i iVar = this.g;
                return iVar == null ? i.b0() : iVar;
            }

            public i.b e0() {
                this.b |= 4;
                z();
                return (i.b) f0().e();
            }

            public v g0(int i) {
                g2<v, v.b, Object> g2Var = this.d;
                return g2Var == null ? this.c.get(i) : (v) g2Var.o(i);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.k;
            }

            public int h0() {
                g2<v, v.b, Object> g2Var = this.d;
                return g2Var == null ? this.c.size() : g2Var.n();
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                for (int i = 0; i < h0(); i++) {
                    if (!g0(i).isInitialized()) {
                        return false;
                    }
                }
                return (!j0() || d0().isInitialized()) && K();
            }

            public boolean j0() {
                return (this.b & 4) != 0;
            }

            public b m0(i iVar) {
                i iVar2;
                l2<i, i.b, Object> l2Var = this.h;
                if (l2Var != null) {
                    l2Var.h(iVar);
                } else if ((this.b & 4) == 0 || (iVar2 = this.g) == null || iVar2 == i.b0()) {
                    this.g = iVar;
                } else {
                    e0().Z(iVar);
                }
                if (this.g != null) {
                    this.b |= 4;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 18) {
                                    c cVar = (c) kVar.B(c.j, zVar);
                                    g2<c, c.b, Object> g2Var = this.f;
                                    if (g2Var == null) {
                                        Y();
                                        this.e.add(cVar);
                                    } else {
                                        g2Var.f(cVar);
                                    }
                                } else if (iL == 24) {
                                    int iU = kVar.u();
                                    if (d.forNumber(iU) == null) {
                                        x(3, iU);
                                    } else {
                                        this.i = iU;
                                        this.b |= 8;
                                    }
                                } else if (iL == 402) {
                                    kVar.C(f0().e(), zVar);
                                    this.b |= 4;
                                } else if (iL == 7994) {
                                    v vVar = (v) kVar.B(v.l, zVar);
                                    g2<v, v.b, Object> g2Var2 = this.d;
                                    if (g2Var2 == null) {
                                        Z();
                                        this.c.add(vVar);
                                    } else {
                                        g2Var2.f(vVar);
                                    }
                                } else if (!super.A(kVar, zVar, iL)) {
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

            public b q0(h hVar) {
                if (hVar == h.e0()) {
                    return this;
                }
                if (this.d == null) {
                    if (!hVar.d.isEmpty()) {
                        if (this.c.isEmpty()) {
                            this.c = hVar.d;
                            this.b &= -2;
                        } else {
                            Z();
                            this.c.addAll(hVar.d);
                        }
                        z();
                    }
                } else if (!hVar.d.isEmpty()) {
                    if (this.d.u()) {
                        this.d.i();
                        this.d = null;
                        this.c = hVar.d;
                        this.b &= -2;
                        this.d = k0.alwaysUseFieldBuilders ? i0() : null;
                    } else {
                        this.d.b(hVar.d);
                    }
                }
                if (this.f == null) {
                    if (!hVar.e.isEmpty()) {
                        if (this.e.isEmpty()) {
                            this.e = hVar.e;
                            this.b &= -3;
                        } else {
                            Y();
                            this.e.addAll(hVar.e);
                        }
                        z();
                    }
                } else if (!hVar.e.isEmpty()) {
                    if (this.f.u()) {
                        this.f.i();
                        this.f = null;
                        this.e = hVar.e;
                        this.b &= -3;
                        this.f = k0.alwaysUseFieldBuilders ? a0() : null;
                    } else {
                        this.f.b(hVar.e);
                    }
                }
                if (hVar.l0()) {
                    m0(hVar.g0());
                }
                if (hVar.m0()) {
                    w0(hVar.k0());
                }
                L(hVar);
                mo354mergeUnknownFields(hVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.l.d(h.class, b.class);
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof h) {
                    return q0((h) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b
            /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            public b w0(d dVar) {
                dVar.getClass();
                this.b |= 8;
                this.i = dVar.getNumber();
                z();
                return this;
            }

            private b() {
                List list = Collections.EMPTY_LIST;
                this.c = list;
                this.e = list;
                this.i = 1;
                l0();
            }

            private b(k0.c cVar) {
                super(cVar);
                List list = Collections.EMPTY_LIST;
                this.c = list;
                this.e = list;
                this.i = 1;
                l0();
            }
        }

        private h(k0.d<h, ?> dVar) {
            super(dVar);
            this.g = 1;
            this.h = (byte) -1;
        }

        private h() {
            this.g = 1;
            this.h = (byte) -1;
            List list = Collections.EMPTY_LIST;
            this.d = list;
            this.e = list;
            this.g = 1;
        }
    }

    public static final class i extends k0.e<i> implements k0.f {
        private static final i k = new i();

        @Deprecated
        public static final y1<i> l = new a();
        private static final long serialVersionUID = 0;
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;
        private int i;
        private byte j;

        class a extends com.google.protobuf.c<i> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public i j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarQ0 = i.q0();
                try {
                    bVarQ0.mergeFrom(kVar, zVar);
                    return bVarQ0.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarQ0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarQ0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarQ0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        public enum c implements m0.c {
            ENUM_TYPE_UNKNOWN(0),
            OPEN(1),
            CLOSED(2);

            public static final int CLOSED_VALUE = 2;
            public static final int ENUM_TYPE_UNKNOWN_VALUE = 0;
            public static final int OPEN_VALUE = 1;
            private final int value;
            private static final m0.d<c> internalValueMap = new a();
            private static final c[] VALUES = values();

            class a implements m0.d<c> {
                a() {
                }

                @Override // com.google.protobuf.m0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public c findValueByNumber(int i) {
                    return c.forNumber(i);
                }
            }

            c(int i) {
                this.value = i;
            }

            public static c forNumber(int i) {
                if (i == 0) {
                    return ENUM_TYPE_UNKNOWN;
                }
                if (i == 1) {
                    return OPEN;
                }
                if (i != 2) {
                    return null;
                }
                return CLOSED;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return i.getDescriptor().j().get(1);
            }

            public static m0.d<c> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.m0.c
            public final int getNumber() {
                return this.value;
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                return getDescriptor().j().get(ordinal());
            }

            @Deprecated
            public static c valueOf(int i) {
                return forNumber(i);
            }

            public static c valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public enum d implements m0.c {
            FIELD_PRESENCE_UNKNOWN(0),
            EXPLICIT(1),
            IMPLICIT(2),
            LEGACY_REQUIRED(3);

            public static final int EXPLICIT_VALUE = 1;
            public static final int FIELD_PRESENCE_UNKNOWN_VALUE = 0;
            public static final int IMPLICIT_VALUE = 2;
            public static final int LEGACY_REQUIRED_VALUE = 3;
            private final int value;
            private static final m0.d<d> internalValueMap = new a();
            private static final d[] VALUES = values();

            class a implements m0.d<d> {
                a() {
                }

                @Override // com.google.protobuf.m0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public d findValueByNumber(int i) {
                    return d.forNumber(i);
                }
            }

            d(int i) {
                this.value = i;
            }

            public static d forNumber(int i) {
                if (i == 0) {
                    return FIELD_PRESENCE_UNKNOWN;
                }
                if (i == 1) {
                    return EXPLICIT;
                }
                if (i == 2) {
                    return IMPLICIT;
                }
                if (i != 3) {
                    return null;
                }
                return LEGACY_REQUIRED;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return i.getDescriptor().j().get(0);
            }

            public static m0.d<d> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.m0.c
            public final int getNumber() {
                return this.value;
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                return getDescriptor().j().get(ordinal());
            }

            @Deprecated
            public static d valueOf(int i) {
                return forNumber(i);
            }

            public static d valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public enum e implements m0.c {
            JSON_FORMAT_UNKNOWN(0),
            ALLOW(1),
            LEGACY_BEST_EFFORT(2);

            public static final int ALLOW_VALUE = 1;
            public static final int JSON_FORMAT_UNKNOWN_VALUE = 0;
            public static final int LEGACY_BEST_EFFORT_VALUE = 2;
            private final int value;
            private static final m0.d<e> internalValueMap = new a();
            private static final e[] VALUES = values();

            class a implements m0.d<e> {
                a() {
                }

                @Override // com.google.protobuf.m0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public e findValueByNumber(int i) {
                    return e.forNumber(i);
                }
            }

            e(int i) {
                this.value = i;
            }

            public static e forNumber(int i) {
                if (i == 0) {
                    return JSON_FORMAT_UNKNOWN;
                }
                if (i == 1) {
                    return ALLOW;
                }
                if (i != 2) {
                    return null;
                }
                return LEGACY_BEST_EFFORT;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return i.getDescriptor().j().get(5);
            }

            public static m0.d<e> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.m0.c
            public final int getNumber() {
                return this.value;
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                return getDescriptor().j().get(ordinal());
            }

            @Deprecated
            public static e valueOf(int i) {
                return forNumber(i);
            }

            public static e valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public enum f implements m0.c {
            MESSAGE_ENCODING_UNKNOWN(0),
            LENGTH_PREFIXED(1),
            DELIMITED(2);

            public static final int DELIMITED_VALUE = 2;
            public static final int LENGTH_PREFIXED_VALUE = 1;
            public static final int MESSAGE_ENCODING_UNKNOWN_VALUE = 0;
            private final int value;
            private static final m0.d<f> internalValueMap = new a();
            private static final f[] VALUES = values();

            class a implements m0.d<f> {
                a() {
                }

                @Override // com.google.protobuf.m0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public f findValueByNumber(int i) {
                    return f.forNumber(i);
                }
            }

            f(int i) {
                this.value = i;
            }

            public static f forNumber(int i) {
                if (i == 0) {
                    return MESSAGE_ENCODING_UNKNOWN;
                }
                if (i == 1) {
                    return LENGTH_PREFIXED;
                }
                if (i != 2) {
                    return null;
                }
                return DELIMITED;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return i.getDescriptor().j().get(4);
            }

            public static m0.d<f> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.m0.c
            public final int getNumber() {
                return this.value;
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                return getDescriptor().j().get(ordinal());
            }

            @Deprecated
            public static f valueOf(int i) {
                return forNumber(i);
            }

            public static f valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public enum g implements m0.c {
            REPEATED_FIELD_ENCODING_UNKNOWN(0),
            PACKED(1),
            EXPANDED(2);

            public static final int EXPANDED_VALUE = 2;
            public static final int PACKED_VALUE = 1;
            public static final int REPEATED_FIELD_ENCODING_UNKNOWN_VALUE = 0;
            private final int value;
            private static final m0.d<g> internalValueMap = new a();
            private static final g[] VALUES = values();

            class a implements m0.d<g> {
                a() {
                }

                @Override // com.google.protobuf.m0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public g findValueByNumber(int i) {
                    return g.forNumber(i);
                }
            }

            g(int i) {
                this.value = i;
            }

            public static g forNumber(int i) {
                if (i == 0) {
                    return REPEATED_FIELD_ENCODING_UNKNOWN;
                }
                if (i == 1) {
                    return PACKED;
                }
                if (i != 2) {
                    return null;
                }
                return EXPANDED;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return i.getDescriptor().j().get(2);
            }

            public static m0.d<g> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.m0.c
            public final int getNumber() {
                return this.value;
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                return getDescriptor().j().get(ordinal());
            }

            @Deprecated
            public static g valueOf(int i) {
                return forNumber(i);
            }

            public static g valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public enum h implements m0.c {
            UTF8_VALIDATION_UNKNOWN(0),
            NONE(1),
            VERIFY(2);

            public static final int NONE_VALUE = 1;
            public static final int UTF8_VALIDATION_UNKNOWN_VALUE = 0;
            public static final int VERIFY_VALUE = 2;
            private final int value;
            private static final m0.d<h> internalValueMap = new a();
            private static final h[] VALUES = values();

            class a implements m0.d<h> {
                a() {
                }

                @Override // com.google.protobuf.m0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public h findValueByNumber(int i) {
                    return h.forNumber(i);
                }
            }

            h(int i) {
                this.value = i;
            }

            public static h forNumber(int i) {
                if (i == 0) {
                    return UTF8_VALIDATION_UNKNOWN;
                }
                if (i == 1) {
                    return NONE;
                }
                if (i != 2) {
                    return null;
                }
                return VERIFY;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return i.getDescriptor().j().get(3);
            }

            public static m0.d<h> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.m0.c
            public final int getNumber() {
                return this.value;
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                return getDescriptor().j().get(ordinal());
            }

            @Deprecated
            public static h valueOf(int i) {
                return forNumber(i);
            }

            public static h valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        static /* synthetic */ int a0(i iVar, int i) {
            int i2 = i | iVar.c;
            iVar.c = i2;
            return i2;
        }

        public static i b0() {
            return k;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.Y;
        }

        public static b q0() {
            return k.toBuilder();
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public i getDefaultInstanceForType() {
            return k;
        }

        public c e0() {
            c cVarForNumber = c.forNumber(this.e);
            return cVarForNumber == null ? c.ENUM_TYPE_UNKNOWN : cVarForNumber;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof i)) {
                return super.equals(obj);
            }
            i iVar = (i) obj;
            if (l0() != iVar.l0()) {
                return false;
            }
            if ((l0() && this.d != iVar.d) || k0() != iVar.k0()) {
                return false;
            }
            if ((k0() && this.e != iVar.e) || o0() != iVar.o0()) {
                return false;
            }
            if ((o0() && this.f != iVar.f) || p0() != iVar.p0()) {
                return false;
            }
            if ((p0() && this.g != iVar.g) || n0() != iVar.n0()) {
                return false;
            }
            if ((!n0() || this.h == iVar.h) && m0() == iVar.m0()) {
                return (!m0() || this.i == iVar.i) && getUnknownFields().equals(iVar.getUnknownFields()) && O().equals(iVar.O());
            }
            return false;
        }

        public d f0() {
            d dVarForNumber = d.forNumber(this.d);
            return dVarForNumber == null ? d.FIELD_PRESENCE_UNKNOWN : dVarForNumber;
        }

        public e g0() {
            e eVarForNumber = e.forNumber(this.i);
            return eVarForNumber == null ? e.JSON_FORMAT_UNKNOWN : eVarForNumber;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<i> getParserForType() {
            return l;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.c & 1) != 0 ? com.google.protobuf.m.l(1, this.d) : 0;
            if ((this.c & 2) != 0) {
                iL += com.google.protobuf.m.l(2, this.e);
            }
            if ((this.c & 4) != 0) {
                iL += com.google.protobuf.m.l(3, this.f);
            }
            if ((this.c & 8) != 0) {
                iL += com.google.protobuf.m.l(4, this.g);
            }
            if ((this.c & 16) != 0) {
                iL += com.google.protobuf.m.l(5, this.h);
            }
            if ((this.c & 32) != 0) {
                iL += com.google.protobuf.m.l(6, this.i);
            }
            int iN = iL + N() + getUnknownFields().getSerializedSize();
            this.memoizedSize = iN;
            return iN;
        }

        public f h0() {
            f fVarForNumber = f.forNumber(this.h);
            return fVarForNumber == null ? f.MESSAGE_ENCODING_UNKNOWN : fVarForNumber;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (l0()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + this.d;
            }
            if (k0()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + this.e;
            }
            if (o0()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + this.f;
            }
            if (p0()) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + this.g;
            }
            if (n0()) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + this.h;
            }
            if (m0()) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + this.i;
            }
            int iE = (com.google.protobuf.a.e(iHashCode, O()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iE;
            return iE;
        }

        public g i0() {
            g gVarForNumber = g.forNumber(this.f);
            return gVarForNumber == null ? g.REPEATED_FIELD_ENCODING_UNKNOWN : gVarForNumber;
        }

        @Override // com.google.protobuf.k0.e, com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.j;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            if (M()) {
                this.j = (byte) 1;
                return true;
            }
            this.j = (byte) 0;
            return false;
        }

        public h j0() {
            h hVarForNumber = h.forNumber(this.g);
            return hVarForNumber == null ? h.UTF8_VALIDATION_UNKNOWN : hVarForNumber;
        }

        public boolean k0() {
            return (this.c & 2) != 0;
        }

        public boolean l0() {
            return (this.c & 1) != 0;
        }

        public boolean m0() {
            return (this.c & 32) != 0;
        }

        public boolean n0() {
            return (this.c & 16) != 0;
        }

        public boolean o0() {
            return (this.c & 4) != 0;
        }

        public boolean p0() {
            return (this.c & 8) != 0;
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.Z.d(i.class, b.class);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return q0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == k ? new b() : new b().Z(this);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            k0.e<MessageT>.a aVarR = R();
            if ((this.c & 1) != 0) {
                mVar.t0(1, this.d);
            }
            if ((this.c & 2) != 0) {
                mVar.t0(2, this.e);
            }
            if ((this.c & 4) != 0) {
                mVar.t0(3, this.f);
            }
            if ((this.c & 8) != 0) {
                mVar.t0(4, this.g);
            }
            if ((this.c & 16) != 0) {
                mVar.t0(5, this.h);
            }
            if ((this.c & 32) != 0) {
                mVar.t0(6, this.i);
            }
            aVarR.a(10000, mVar);
            getUnknownFields().writeTo(mVar);
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new i();
        }

        public static final class b extends k0.d<i, b> implements k0.f {
            private int b;
            private int c;
            private int d;
            private int e;
            private int f;
            private int g;
            private int h;

            private void S(i iVar) {
                int i;
                int i2 = this.b;
                if ((i2 & 1) != 0) {
                    iVar.d = this.c;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 2) != 0) {
                    iVar.e = this.d;
                    i |= 2;
                }
                if ((i2 & 4) != 0) {
                    iVar.f = this.e;
                    i |= 4;
                }
                if ((i2 & 8) != 0) {
                    iVar.g = this.f;
                    i |= 8;
                }
                if ((i2 & 16) != 0) {
                    iVar.h = this.g;
                    i |= 16;
                }
                if ((i2 & 32) != 0) {
                    iVar.i = this.h;
                    i |= 32;
                }
                i.a0(iVar, i);
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
            public i build() {
                i iVarBuildPartial = buildPartial();
                if (iVarBuildPartial.isInitialized()) {
                    return iVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(iVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public i buildPartial() {
                i iVar = new i(this);
                if (this.b != 0) {
                    S(iVar);
                }
                y();
                return iVar;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.b = 0;
                this.c = 0;
                this.d = 0;
                this.e = 0;
                this.f = 0;
                this.g = 0;
                this.h = 0;
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public i getDefaultInstanceForType() {
                return i.b0();
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    int iU = kVar.u();
                                    if (d.forNumber(iU) == null) {
                                        x(1, iU);
                                    } else {
                                        this.c = iU;
                                        this.b |= 1;
                                    }
                                } else if (iL == 16) {
                                    int iU2 = kVar.u();
                                    if (c.forNumber(iU2) == null) {
                                        x(2, iU2);
                                    } else {
                                        this.d = iU2;
                                        this.b |= 2;
                                    }
                                } else if (iL == 24) {
                                    int iU3 = kVar.u();
                                    if (g.forNumber(iU3) == null) {
                                        x(3, iU3);
                                    } else {
                                        this.e = iU3;
                                        this.b |= 4;
                                    }
                                } else if (iL == 32) {
                                    int iU4 = kVar.u();
                                    if (h.forNumber(iU4) == null) {
                                        x(4, iU4);
                                    } else {
                                        this.f = iU4;
                                        this.b |= 8;
                                    }
                                } else if (iL == 40) {
                                    int iU5 = kVar.u();
                                    if (f.forNumber(iU5) == null) {
                                        x(5, iU5);
                                    } else {
                                        this.g = iU5;
                                        this.b |= 16;
                                    }
                                } else if (iL == 48) {
                                    int iU6 = kVar.u();
                                    if (e.forNumber(iU6) == null) {
                                        x(6, iU6);
                                    } else {
                                        this.h = iU6;
                                        this.b |= 32;
                                    }
                                } else if (!super.A(kVar, zVar, iL)) {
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

            public b Z(i iVar) {
                if (iVar == i.b0()) {
                    return this;
                }
                if (iVar.l0()) {
                    f0(iVar.f0());
                }
                if (iVar.k0()) {
                    d0(iVar.e0());
                }
                if (iVar.o0()) {
                    j0(iVar.i0());
                }
                if (iVar.p0()) {
                    m0(iVar.j0());
                }
                if (iVar.n0()) {
                    h0(iVar.h0());
                }
                if (iVar.m0()) {
                    g0(iVar.g0());
                }
                L(iVar);
                mo354mergeUnknownFields(iVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof i) {
                    return Z((i) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            public b d0(c cVar) {
                cVar.getClass();
                this.b |= 2;
                this.d = cVar.getNumber();
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            public b f0(d dVar) {
                dVar.getClass();
                this.b |= 1;
                this.c = dVar.getNumber();
                z();
                return this;
            }

            public b g0(e eVar) {
                eVar.getClass();
                this.b |= 32;
                this.h = eVar.getNumber();
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.Y;
            }

            public b h0(f fVar) {
                fVar.getClass();
                this.b |= 16;
                this.g = fVar.getNumber();
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                return K();
            }

            public b j0(g gVar) {
                gVar.getClass();
                this.b |= 4;
                this.e = gVar.getNumber();
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            public b m0(h hVar) {
                hVar.getClass();
                this.b |= 8;
                this.f = hVar.getNumber();
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.Z.d(i.class, b.class);
            }

            private b() {
                this.c = 0;
                this.d = 0;
                this.e = 0;
                this.f = 0;
                this.g = 0;
                this.h = 0;
            }

            private b(k0.c cVar) {
                super(cVar);
                this.c = 0;
                this.d = 0;
                this.e = 0;
                this.f = 0;
                this.g = 0;
                this.h = 0;
            }
        }

        private i(k0.d<i, ?> dVar) {
            super(dVar);
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.j = (byte) -1;
        }

        private i() {
            this.j = (byte) -1;
            this.d = 0;
            this.e = 0;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            this.i = 0;
        }
    }

    public static final class j extends k0 implements n1 {
        private static final j o = new j();

        @Deprecated
        public static final y1<j> p = new a();
        private static final long serialVersionUID = 0;
        private int b;
        private volatile Object c;
        private int d;
        private int e;
        private int f;
        private volatile Object g;
        private volatile Object h;
        private volatile Object i;
        private int j;
        private volatile Object k;
        private k l;
        private boolean m;
        private byte n;

        class a extends com.google.protobuf.c<j> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public j j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarD0 = j.D0();
                try {
                    bVarD0.mergeFrom(kVar, zVar);
                    return bVarD0.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarD0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarD0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarD0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        public enum c implements m0.c {
            LABEL_OPTIONAL(1),
            LABEL_REPEATED(3),
            LABEL_REQUIRED(2);

            public static final int LABEL_OPTIONAL_VALUE = 1;
            public static final int LABEL_REPEATED_VALUE = 3;
            public static final int LABEL_REQUIRED_VALUE = 2;
            private final int value;
            private static final m0.d<c> internalValueMap = new a();
            private static final c[] VALUES = values();

            class a implements m0.d<c> {
                a() {
                }

                @Override // com.google.protobuf.m0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public c findValueByNumber(int i) {
                    return c.forNumber(i);
                }
            }

            c(int i) {
                this.value = i;
            }

            public static c forNumber(int i) {
                if (i == 1) {
                    return LABEL_OPTIONAL;
                }
                if (i == 2) {
                    return LABEL_REQUIRED;
                }
                if (i != 3) {
                    return null;
                }
                return LABEL_REPEATED;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return j.getDescriptor().j().get(1);
            }

            public static m0.d<c> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.m0.c
            public final int getNumber() {
                return this.value;
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                return getDescriptor().j().get(ordinal());
            }

            @Deprecated
            public static c valueOf(int i) {
                return forNumber(i);
            }

            public static c valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public enum d implements m0.c {
            TYPE_DOUBLE(1),
            TYPE_FLOAT(2),
            TYPE_INT64(3),
            TYPE_UINT64(4),
            TYPE_INT32(5),
            TYPE_FIXED64(6),
            TYPE_FIXED32(7),
            TYPE_BOOL(8),
            TYPE_STRING(9),
            TYPE_GROUP(10),
            TYPE_MESSAGE(11),
            TYPE_BYTES(12),
            TYPE_UINT32(13),
            TYPE_ENUM(14),
            TYPE_SFIXED32(15),
            TYPE_SFIXED64(16),
            TYPE_SINT32(17),
            TYPE_SINT64(18);

            public static final int TYPE_BOOL_VALUE = 8;
            public static final int TYPE_BYTES_VALUE = 12;
            public static final int TYPE_DOUBLE_VALUE = 1;
            public static final int TYPE_ENUM_VALUE = 14;
            public static final int TYPE_FIXED32_VALUE = 7;
            public static final int TYPE_FIXED64_VALUE = 6;
            public static final int TYPE_FLOAT_VALUE = 2;
            public static final int TYPE_GROUP_VALUE = 10;
            public static final int TYPE_INT32_VALUE = 5;
            public static final int TYPE_INT64_VALUE = 3;
            public static final int TYPE_MESSAGE_VALUE = 11;
            public static final int TYPE_SFIXED32_VALUE = 15;
            public static final int TYPE_SFIXED64_VALUE = 16;
            public static final int TYPE_SINT32_VALUE = 17;
            public static final int TYPE_SINT64_VALUE = 18;
            public static final int TYPE_STRING_VALUE = 9;
            public static final int TYPE_UINT32_VALUE = 13;
            public static final int TYPE_UINT64_VALUE = 4;
            private final int value;
            private static final m0.d<d> internalValueMap = new a();
            private static final d[] VALUES = values();

            class a implements m0.d<d> {
                a() {
                }

                @Override // com.google.protobuf.m0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public d findValueByNumber(int i) {
                    return d.forNumber(i);
                }
            }

            d(int i) {
                this.value = i;
            }

            public static d forNumber(int i) {
                switch (i) {
                    case 1:
                        return TYPE_DOUBLE;
                    case 2:
                        return TYPE_FLOAT;
                    case 3:
                        return TYPE_INT64;
                    case 4:
                        return TYPE_UINT64;
                    case 5:
                        return TYPE_INT32;
                    case 6:
                        return TYPE_FIXED64;
                    case 7:
                        return TYPE_FIXED32;
                    case 8:
                        return TYPE_BOOL;
                    case 9:
                        return TYPE_STRING;
                    case 10:
                        return TYPE_GROUP;
                    case TYPE_MESSAGE_VALUE:
                        return TYPE_MESSAGE;
                    case TYPE_BYTES_VALUE:
                        return TYPE_BYTES;
                    case TYPE_UINT32_VALUE:
                        return TYPE_UINT32;
                    case 14:
                        return TYPE_ENUM;
                    case TYPE_SFIXED32_VALUE:
                        return TYPE_SFIXED32;
                    case 16:
                        return TYPE_SFIXED64;
                    case TYPE_SINT32_VALUE:
                        return TYPE_SINT32;
                    case TYPE_SINT64_VALUE:
                        return TYPE_SINT64;
                    default:
                        return null;
                }
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return j.getDescriptor().j().get(0);
            }

            public static m0.d<d> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.m0.c
            public final int getNumber() {
                return this.value;
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                return getDescriptor().j().get(ordinal());
            }

            @Deprecated
            public static d valueOf(int i) {
                return forNumber(i);
            }

            public static d valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public static b D0() {
            return o.toBuilder();
        }

        static /* synthetic */ int f0(j jVar, int i) {
            int i2 = i | jVar.b;
            jVar.b = i2;
            return i2;
        }

        public static j g0() {
            return o;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.o;
        }

        public boolean A0() {
            return (this.b & Defaults.RESPONSE_BODY_LIMIT) != 0;
        }

        public boolean B0() {
            return (this.b & 8) != 0;
        }

        public boolean C0() {
            return (this.b & 16) != 0;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return D0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == o ? new b() : new b().T(this);
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof j)) {
                return super.equals(obj);
            }
            j jVar = (j) obj;
            if (w0() != jVar.w0()) {
                return false;
            }
            if ((w0() && !getName().equals(jVar.getName())) || x0() != jVar.x0()) {
                return false;
            }
            if ((x0() && m0() != jVar.m0()) || v0() != jVar.v0()) {
                return false;
            }
            if ((v0() && this.e != jVar.e) || B0() != jVar.B0()) {
                return false;
            }
            if ((B0() && this.f != jVar.f) || C0() != jVar.C0()) {
                return false;
            }
            if ((C0() && !r0().equals(jVar.r0())) || t0() != jVar.t0()) {
                return false;
            }
            if ((t0() && !j0().equals(jVar.j0())) || s0() != jVar.s0()) {
                return false;
            }
            if ((s0() && !i0().equals(jVar.i0())) || y0() != jVar.y0()) {
                return false;
            }
            if ((y0() && n0() != jVar.n0()) || u0() != jVar.u0()) {
                return false;
            }
            if ((u0() && !k0().equals(jVar.k0())) || z0() != jVar.z0()) {
                return false;
            }
            if ((!z0() || o0().equals(jVar.o0())) && A0() == jVar.A0()) {
                return (!A0() || p0() == jVar.p0()) && getUnknownFields().equals(jVar.getUnknownFields());
            }
            return false;
        }

        public String getName() {
            Object obj = this.c;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.c = strM;
            }
            return strM;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<j> getParserForType() {
            return p;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.b & 1) != 0 ? k0.l(1, this.c) : 0;
            if ((this.b & 32) != 0) {
                iL += k0.l(2, this.h);
            }
            if ((this.b & 2) != 0) {
                iL += com.google.protobuf.m.x(3, this.d);
            }
            if ((this.b & 4) != 0) {
                iL += com.google.protobuf.m.l(4, this.e);
            }
            if ((this.b & 8) != 0) {
                iL += com.google.protobuf.m.l(5, this.f);
            }
            if ((this.b & 16) != 0) {
                iL += k0.l(6, this.g);
            }
            if ((this.b & 64) != 0) {
                iL += k0.l(7, this.i);
            }
            if ((this.b & 512) != 0) {
                iL += com.google.protobuf.m.G(8, o0());
            }
            if ((this.b & Gestures.TYPE_LONG_PRESS) != 0) {
                iL += com.google.protobuf.m.x(9, this.j);
            }
            if ((this.b & 256) != 0) {
                iL += k0.l(10, this.k);
            }
            if ((this.b & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                iL += com.google.protobuf.m.e(17, this.m);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
        public j getDefaultInstanceForType() {
            return o;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (w0()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (x0()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + m0();
            }
            if (v0()) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + this.e;
            }
            if (B0()) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + this.f;
            }
            if (C0()) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + r0().hashCode();
            }
            if (t0()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + j0().hashCode();
            }
            if (s0()) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + i0().hashCode();
            }
            if (y0()) {
                iHashCode = (((iHashCode * 37) + 9) * 53) + n0();
            }
            if (u0()) {
                iHashCode = (((iHashCode * 37) + 10) * 53) + k0().hashCode();
            }
            if (z0()) {
                iHashCode = (((iHashCode * 37) + 8) * 53) + o0().hashCode();
            }
            if (A0()) {
                iHashCode = (((iHashCode * 37) + 17) * 53) + m0.c(p0());
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public String i0() {
            Object obj = this.i;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.i = strM;
            }
            return strM;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.n;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            if (!z0() || o0().isInitialized()) {
                this.n = (byte) 1;
                return true;
            }
            this.n = (byte) 0;
            return false;
        }

        public String j0() {
            Object obj = this.h;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.h = strM;
            }
            return strM;
        }

        public String k0() {
            Object obj = this.k;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.k = strM;
            }
            return strM;
        }

        public c l0() {
            c cVarForNumber = c.forNumber(this.e);
            return cVarForNumber == null ? c.LABEL_OPTIONAL : cVarForNumber;
        }

        public int m0() {
            return this.d;
        }

        public int n0() {
            return this.j;
        }

        public k o0() {
            k kVar = this.l;
            return kVar == null ? k.o0() : kVar;
        }

        public boolean p0() {
            return this.m;
        }

        public d q0() {
            d dVarForNumber = d.forNumber(this.f);
            return dVarForNumber == null ? d.TYPE_DOUBLE : dVarForNumber;
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.p.d(j.class, b.class);
        }

        public String r0() {
            Object obj = this.g;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.g = strM;
            }
            return strM;
        }

        public boolean s0() {
            return (this.b & 64) != 0;
        }

        public boolean t0() {
            return (this.b & 32) != 0;
        }

        public boolean u0() {
            return (this.b & 256) != 0;
        }

        public boolean v0() {
            return (this.b & 4) != 0;
        }

        public boolean w0() {
            return (this.b & 1) != 0;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if ((this.b & 1) != 0) {
                k0.J(mVar, 1, this.c);
            }
            if ((this.b & 32) != 0) {
                k0.J(mVar, 2, this.h);
            }
            if ((this.b & 2) != 0) {
                mVar.F0(3, this.d);
            }
            if ((this.b & 4) != 0) {
                mVar.t0(4, this.e);
            }
            if ((this.b & 8) != 0) {
                mVar.t0(5, this.f);
            }
            if ((this.b & 16) != 0) {
                k0.J(mVar, 6, this.g);
            }
            if ((this.b & 64) != 0) {
                k0.J(mVar, 7, this.i);
            }
            if ((this.b & 512) != 0) {
                mVar.J0(8, o0());
            }
            if ((this.b & Gestures.TYPE_LONG_PRESS) != 0) {
                mVar.F0(9, this.j);
            }
            if ((this.b & 256) != 0) {
                k0.J(mVar, 10, this.k);
            }
            if ((this.b & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                mVar.l0(17, this.m);
            }
            getUnknownFields().writeTo(mVar);
        }

        public boolean x0() {
            return (this.b & 2) != 0;
        }

        public boolean y0() {
            return (this.b & Gestures.TYPE_LONG_PRESS) != 0;
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new j();
        }

        public boolean z0() {
            return (this.b & 512) != 0;
        }

        public static final class b extends k0.b<b> implements n1 {
            private int a;
            private Object b;
            private int c;
            private int d;
            private int e;
            private Object f;
            private Object g;
            private Object h;
            private int i;
            private Object j;
            private k k;
            private l2<k, k.c, Object> l;
            private boolean m;

            private void G(j jVar) {
                int i;
                int i2 = this.a;
                if ((i2 & 1) != 0) {
                    jVar.c = this.b;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 2) != 0) {
                    jVar.d = this.c;
                    i |= 2;
                }
                if ((i2 & 4) != 0) {
                    jVar.e = this.d;
                    i |= 4;
                }
                if ((i2 & 8) != 0) {
                    jVar.f = this.e;
                    i |= 8;
                }
                if ((i2 & 16) != 0) {
                    jVar.g = this.f;
                    i |= 16;
                }
                if ((i2 & 32) != 0) {
                    jVar.h = this.g;
                    i |= 32;
                }
                if ((i2 & 64) != 0) {
                    jVar.i = this.h;
                    i |= 64;
                }
                if ((i2 & Gestures.TYPE_LONG_PRESS) != 0) {
                    jVar.j = this.i;
                    i |= Gestures.TYPE_LONG_PRESS;
                }
                if ((i2 & 256) != 0) {
                    jVar.k = this.j;
                    i |= 256;
                }
                if ((i2 & 512) != 0) {
                    l2<k, k.c, Object> l2Var = this.l;
                    jVar.l = l2Var == null ? this.k : (k) l2Var.b();
                    i |= 512;
                }
                if ((i2 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                    jVar.m = this.m;
                    i |= Defaults.RESPONSE_BODY_LIMIT;
                }
                j.f0(jVar, i);
            }

            private l2<k, k.c, Object> P() {
                if (this.l == null) {
                    this.l = new l2<>(N(), p(), w());
                    this.k = null;
                }
                return this.l;
            }

            private void R() {
                if (k0.alwaysUseFieldBuilders) {
                    P();
                }
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public j build() {
                j jVarBuildPartial = buildPartial();
                if (jVarBuildPartial.isInitialized()) {
                    return jVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(jVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
            public j buildPartial() {
                j jVar = new j(this);
                if (this.a != 0) {
                    G(jVar);
                }
                y();
                return jVar;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.a = 0;
                this.b = "";
                this.c = 0;
                this.d = 1;
                this.e = 1;
                this.f = "";
                this.g = "";
                this.h = "";
                this.i = 0;
                this.j = "";
                this.k = null;
                l2<k, k.c, Object> l2Var = this.l;
                if (l2Var != null) {
                    l2Var.d();
                    this.l = null;
                }
                this.m = false;
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public j getDefaultInstanceForType() {
                return j.g0();
            }

            public k N() {
                l2<k, k.c, Object> l2Var = this.l;
                if (l2Var != null) {
                    return (k) l2Var.f();
                }
                k kVar = this.k;
                return kVar == null ? k.o0() : kVar;
            }

            public k.c O() {
                this.a |= 512;
                z();
                return (k.c) P().e();
            }

            public boolean Q() {
                return (this.a & 512) != 0;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.b = kVar.s();
                                    this.a |= 1;
                                    continue;
                                case TYPE_SINT64_VALUE:
                                    this.g = kVar.s();
                                    this.a |= 32;
                                    continue;
                                case ComposeSessionReplayConstants.Defaults.DEFAULT_ICON_SIZE /* 24 */:
                                    this.c = kVar.z();
                                    this.a |= 2;
                                    continue;
                                case Gestures.TYPE_SWIPE /* 32 */:
                                    int iU = kVar.u();
                                    if (c.forNumber(iU) == null) {
                                        x(4, iU);
                                    } else {
                                        this.d = iU;
                                        this.a |= 4;
                                        continue;
                                    }
                                    break;
                                case 40:
                                    int iU2 = kVar.u();
                                    if (d.forNumber(iU2) == null) {
                                        x(5, iU2);
                                    } else {
                                        this.e = iU2;
                                        this.a |= 8;
                                        continue;
                                    }
                                    break;
                                case Defaults.STACK_TRACE_LIMIT /* 50 */:
                                    this.f = kVar.s();
                                    this.a |= 16;
                                    continue;
                                case 58:
                                    this.h = kVar.s();
                                    this.a |= 64;
                                    continue;
                                case 66:
                                    kVar.C(P().e(), zVar);
                                    this.a |= 512;
                                    continue;
                                case 72:
                                    this.i = kVar.z();
                                    this.a |= Gestures.TYPE_LONG_PRESS;
                                    continue;
                                case InMobileRootLogCallback.f2904420442 /* 82 */:
                                    this.j = kVar.s();
                                    this.a |= 256;
                                    continue;
                                case 136:
                                    this.m = kVar.r();
                                    this.a |= Defaults.RESPONSE_BODY_LIMIT;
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

            public b T(j jVar) {
                if (jVar == j.g0()) {
                    return this;
                }
                if (jVar.w0()) {
                    this.b = jVar.c;
                    this.a |= 1;
                    z();
                }
                if (jVar.x0()) {
                    Z(jVar.m0());
                }
                if (jVar.v0()) {
                    Y(jVar.l0());
                }
                if (jVar.B0()) {
                    e0(jVar.q0());
                }
                if (jVar.C0()) {
                    this.f = jVar.g;
                    this.a |= 16;
                    z();
                }
                if (jVar.t0()) {
                    this.g = jVar.h;
                    this.a |= 32;
                    z();
                }
                if (jVar.s0()) {
                    this.h = jVar.i;
                    this.a |= 64;
                    z();
                }
                if (jVar.y0()) {
                    a0(jVar.n0());
                }
                if (jVar.u0()) {
                    this.j = jVar.k;
                    this.a |= 256;
                    z();
                }
                if (jVar.z0()) {
                    V(jVar.o0());
                }
                if (jVar.A0()) {
                    b0(jVar.p0());
                }
                mo354mergeUnknownFields(jVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof j) {
                    return T((j) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            public b V(k kVar) {
                k kVar2;
                l2<k, k.c, Object> l2Var = this.l;
                if (l2Var != null) {
                    l2Var.h(kVar);
                } else if ((this.a & 512) == 0 || (kVar2 = this.k) == null || kVar2 == k.o0()) {
                    this.k = kVar;
                } else {
                    O().r0(kVar);
                }
                if (this.k != null) {
                    this.a |= 512;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            public b Y(c cVar) {
                cVar.getClass();
                this.a |= 4;
                this.d = cVar.getNumber();
                z();
                return this;
            }

            public b Z(int i) {
                this.c = i;
                this.a |= 2;
                z();
                return this;
            }

            public b a0(int i) {
                this.i = i;
                this.a |= Gestures.TYPE_LONG_PRESS;
                z();
                return this;
            }

            public b b0(boolean z) {
                this.m = z;
                this.a |= Defaults.RESPONSE_BODY_LIMIT;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.b
            /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            public b e0(d dVar) {
                dVar.getClass();
                this.a |= 8;
                this.e = dVar.getNumber();
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.o;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                return !Q() || N().isInitialized();
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.p.d(j.class, b.class);
            }

            private b() {
                this.b = "";
                this.d = 1;
                this.e = 1;
                this.f = "";
                this.g = "";
                this.h = "";
                this.j = "";
                R();
            }

            private b(k0.c cVar) {
                super(cVar);
                this.b = "";
                this.d = 1;
                this.e = 1;
                this.f = "";
                this.g = "";
                this.h = "";
                this.j = "";
                R();
            }
        }

        private j(k0.b<?> bVar) {
            super(bVar);
            this.c = "";
            this.d = 0;
            this.e = 1;
            this.f = 1;
            this.g = "";
            this.h = "";
            this.i = "";
            this.j = 0;
            this.k = "";
            this.m = false;
            this.n = (byte) -1;
        }

        private j() {
            this.c = "";
            this.d = 0;
            this.e = 1;
            this.f = 1;
            this.g = "";
            this.h = "";
            this.i = "";
            this.j = 0;
            this.k = "";
            this.m = false;
            this.n = (byte) -1;
            this.c = "";
            this.e = 1;
            this.f = 1;
            this.g = "";
            this.h = "";
            this.i = "";
            this.k = "";
        }
    }

    public static final class k extends k0.e<k> implements k0.f {
        private static final long serialVersionUID = 0;
        private int c;
        private int d;
        private boolean e;
        private int f;
        private boolean g;
        private boolean h;
        private boolean i;
        private boolean j;
        private boolean k;
        private int l;
        private List<Integer> m;
        private List<e> n;
        private i o;
        private List<v> p;
        private byte q;
        private static final m0.h.a<Integer, h> r = new a();
        private static final k s = new k();

        @Deprecated
        public static final y1<k> t = new b();

        class a implements m0.h.a<Integer, h> {
            a() {
            }

            @Override // com.google.protobuf.m0.h.a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h convert(Integer num) {
                h hVarForNumber = h.forNumber(num.intValue());
                return hVarForNumber == null ? h.TARGET_TYPE_UNKNOWN : hVarForNumber;
            }
        }

        class b extends com.google.protobuf.c<k> {
            b() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public k j(com.google.protobuf.k kVar, z zVar) throws n0 {
                c cVarQ0 = k.Q0();
                try {
                    cVarQ0.mergeFrom(kVar, zVar);
                    return cVarQ0.buildPartial();
                } catch (n0 e) {
                    throw e.k(cVarQ0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(cVarQ0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(cVarQ0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        public enum d implements m0.c {
            STRING(0),
            CORD(1),
            STRING_PIECE(2);

            public static final int CORD_VALUE = 1;
            public static final int STRING_PIECE_VALUE = 2;
            public static final int STRING_VALUE = 0;
            private final int value;
            private static final m0.d<d> internalValueMap = new a();
            private static final d[] VALUES = values();

            class a implements m0.d<d> {
                a() {
                }

                @Override // com.google.protobuf.m0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public d findValueByNumber(int i) {
                    return d.forNumber(i);
                }
            }

            d(int i) {
                this.value = i;
            }

            public static d forNumber(int i) {
                if (i == 0) {
                    return STRING;
                }
                if (i == 1) {
                    return CORD;
                }
                if (i != 2) {
                    return null;
                }
                return STRING_PIECE;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return k.getDescriptor().j().get(0);
            }

            public static m0.d<d> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.m0.c
            public final int getNumber() {
                return this.value;
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                return getDescriptor().j().get(ordinal());
            }

            @Deprecated
            public static d valueOf(int i) {
                return forNumber(i);
            }

            public static d valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public static final class e extends k0 implements n1 {
            private static final e f = new e();

            @Deprecated
            public static final y1<e> g = new a();
            private static final long serialVersionUID = 0;
            private int b;
            private int c;
            private volatile Object d;
            private byte e;

            class a extends com.google.protobuf.c<e> {
                a() {
                }

                @Override // com.google.protobuf.y1
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public e j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    b bVarV = e.V();
                    try {
                        bVarV.mergeFrom(kVar, zVar);
                        return bVarV.buildPartial();
                    } catch (n0 e) {
                        throw e.k(bVarV.buildPartial());
                    } catch (v2 e2) {
                        throw e2.a().k(bVarV.buildPartial());
                    } catch (IOException e3) {
                        throw new n0(e3).k(bVarV.buildPartial());
                    }
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                    return super.a(bArr);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                    return super.b(jVar, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                    return super.c(jVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                    return super.d(kVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                    return super.e(inputStream, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                    return super.f(kVar, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                    return super.g(inputStream);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                    return super.h(inputStream, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                    return super.i(byteBuffer);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                    return super.k(inputStream);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                    return super.l(byteBuffer, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                    return super.m(bArr, zVar);
                }
            }

            static /* synthetic */ int O(e eVar, int i) {
                int i2 = i | eVar.b;
                eVar.b = i2;
                return i2;
            }

            public static e R() {
                return f;
            }

            public static b V() {
                return f.toBuilder();
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return p.I;
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
            public e getDefaultInstanceForType() {
                return f;
            }

            public c T() {
                c cVarForNumber = c.forNumber(this.c);
                return cVarForNumber == null ? c.EDITION_UNKNOWN : cVarForNumber;
            }

            public boolean U() {
                return (this.b & 1) != 0;
            }

            @Override // com.google.protobuf.k1
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public b newBuilderForType() {
                return V();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.k0
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public b y(k0.c cVar) {
                return new b(cVar);
            }

            @Override // com.google.protobuf.k1
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public b toBuilder() {
                return this == f ? new b() : new b().O(this);
            }

            @Override // com.google.protobuf.a
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof e)) {
                    return super.equals(obj);
                }
                e eVar = (e) obj;
                if (U() != eVar.U()) {
                    return false;
                }
                if ((!U() || this.c == eVar.c) && hasValue() == eVar.hasValue()) {
                    return (!hasValue() || getValue().equals(eVar.getValue())) && getUnknownFields().equals(eVar.getUnknownFields());
                }
                return false;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.k1
            public y1<e> getParserForType() {
                return g;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iL = (this.b & 2) != 0 ? k0.l(2, this.d) : 0;
                if ((this.b & 1) != 0) {
                    iL += com.google.protobuf.m.l(3, this.c);
                }
                int serializedSize = iL + getUnknownFields().getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            public String getValue() {
                Object obj = this.d;
                if (obj instanceof String) {
                    return (String) obj;
                }
                com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
                String strM = jVar.M();
                if (jVar.y()) {
                    this.d = strM;
                }
                return strM;
            }

            public boolean hasValue() {
                return (this.b & 2) != 0;
            }

            @Override // com.google.protobuf.a
            public int hashCode() {
                int i = this.memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (U()) {
                    iHashCode = (((iHashCode * 37) + 3) * 53) + this.c;
                }
                if (hasValue()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + getValue().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
            public final boolean isInitialized() {
                byte b2 = this.e;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.e = (byte) 1;
                return true;
            }

            @Override // com.google.protobuf.k0
            protected k0.g r() {
                return p.J.d(e.class, b.class);
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                if ((this.b & 2) != 0) {
                    k0.J(mVar, 2, this.d);
                }
                if ((this.b & 1) != 0) {
                    mVar.t0(3, this.c);
                }
                getUnknownFields().writeTo(mVar);
            }

            @Override // com.google.protobuf.k0
            protected Object z(k0.h hVar) {
                return new e();
            }

            public static final class b extends k0.b<b> implements n1 {
                private int a;
                private int b;
                private Object c;

                private void G(e eVar) {
                    int i;
                    int i2 = this.a;
                    if ((i2 & 1) != 0) {
                        eVar.c = this.b;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if ((i2 & 2) != 0) {
                        eVar.d = this.c;
                        i |= 2;
                    }
                    e.O(eVar, i);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
                public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (b) super.addRepeatedField(gVar, obj);
                }

                @Override // com.google.protobuf.k1.a
                /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
                public e build() {
                    e eVarBuildPartial = buildPartial();
                    if (eVarBuildPartial.isInitialized()) {
                        return eVarBuildPartial;
                    }
                    throw com.google.protobuf.a.AbstractC0006a.k(eVarBuildPartial);
                }

                @Override // com.google.protobuf.k1.a
                /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
                public e buildPartial() {
                    e eVar = new e(this);
                    if (this.a != 0) {
                        G(eVar);
                    }
                    y();
                    return eVar;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
                public b mo352clear() {
                    super.mo352clear();
                    this.a = 0;
                    this.b = 0;
                    this.c = "";
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
                public b clearField(com.google.protobuf.q.g gVar) {
                    return (b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
                public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                    return (b) super.mo353clearOneof(lVar);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
                /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
                public b mo348clone() {
                    return (b) super.mo348clone();
                }

                @Override // com.google.protobuf.l1
                /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
                public e getDefaultInstanceForType() {
                    return e.R();
                }

                @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
                /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
                public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 18) {
                                        this.c = kVar.s();
                                        this.a |= 2;
                                    } else if (iL == 24) {
                                        int iU = kVar.u();
                                        if (c.forNumber(iU) == null) {
                                            x(3, iU);
                                        } else {
                                            this.b = iU;
                                            this.a |= 1;
                                        }
                                    } else if (!super.A(kVar, zVar, iL)) {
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

                public b O(e eVar) {
                    if (eVar == e.R()) {
                        return this;
                    }
                    if (eVar.U()) {
                        R(eVar.T());
                    }
                    if (eVar.hasValue()) {
                        this.c = eVar.d;
                        this.a |= 2;
                        z();
                    }
                    mo354mergeUnknownFields(eVar.getUnknownFields());
                    z();
                    return this;
                }

                @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
                public b mergeFrom(h1 h1Var) {
                    if (h1Var instanceof e) {
                        return O((e) h1Var);
                    }
                    super.mergeFrom(h1Var);
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
                public final b mo354mergeUnknownFields(x2 x2Var) {
                    return (b) super.mo354mergeUnknownFields(x2Var);
                }

                public b R(c cVar) {
                    cVar.getClass();
                    this.a |= 1;
                    this.b = cVar.getNumber();
                    z();
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
                public b setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (b) super.setField(gVar, obj);
                }

                @Override // com.google.protobuf.k0.b
                /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
                public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (b) super.setRepeatedField(gVar, i, obj);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
                public final b setUnknownFields(x2 x2Var) {
                    return (b) super.setUnknownFields(x2Var);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
                public com.google.protobuf.q.b getDescriptorForType() {
                    return p.I;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
                public final boolean isInitialized() {
                    return true;
                }

                @Override // com.google.protobuf.k0.b
                protected k0.g r() {
                    return p.J.d(e.class, b.class);
                }

                private b() {
                    this.b = 0;
                    this.c = "";
                }

                private b(k0.c cVar) {
                    super(cVar);
                    this.b = 0;
                    this.c = "";
                }
            }

            private e(k0.b<?> bVar) {
                super(bVar);
                this.c = 0;
                this.d = "";
                this.e = (byte) -1;
            }

            private e() {
                this.c = 0;
                this.d = "";
                this.e = (byte) -1;
                this.c = 0;
                this.d = "";
            }
        }

        public enum f implements m0.c {
            JS_NORMAL(0),
            JS_STRING(1),
            JS_NUMBER(2);

            public static final int JS_NORMAL_VALUE = 0;
            public static final int JS_NUMBER_VALUE = 2;
            public static final int JS_STRING_VALUE = 1;
            private final int value;
            private static final m0.d<f> internalValueMap = new a();
            private static final f[] VALUES = values();

            class a implements m0.d<f> {
                a() {
                }

                @Override // com.google.protobuf.m0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public f findValueByNumber(int i) {
                    return f.forNumber(i);
                }
            }

            f(int i) {
                this.value = i;
            }

            public static f forNumber(int i) {
                if (i == 0) {
                    return JS_NORMAL;
                }
                if (i == 1) {
                    return JS_STRING;
                }
                if (i != 2) {
                    return null;
                }
                return JS_NUMBER;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return k.getDescriptor().j().get(1);
            }

            public static m0.d<f> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.m0.c
            public final int getNumber() {
                return this.value;
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                return getDescriptor().j().get(ordinal());
            }

            @Deprecated
            public static f valueOf(int i) {
                return forNumber(i);
            }

            public static f valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public enum g implements m0.c {
            RETENTION_UNKNOWN(0),
            RETENTION_RUNTIME(1),
            RETENTION_SOURCE(2);

            public static final int RETENTION_RUNTIME_VALUE = 1;
            public static final int RETENTION_SOURCE_VALUE = 2;
            public static final int RETENTION_UNKNOWN_VALUE = 0;
            private final int value;
            private static final m0.d<g> internalValueMap = new a();
            private static final g[] VALUES = values();

            class a implements m0.d<g> {
                a() {
                }

                @Override // com.google.protobuf.m0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public g findValueByNumber(int i) {
                    return g.forNumber(i);
                }
            }

            g(int i) {
                this.value = i;
            }

            public static g forNumber(int i) {
                if (i == 0) {
                    return RETENTION_UNKNOWN;
                }
                if (i == 1) {
                    return RETENTION_RUNTIME;
                }
                if (i != 2) {
                    return null;
                }
                return RETENTION_SOURCE;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return k.getDescriptor().j().get(2);
            }

            public static m0.d<g> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.m0.c
            public final int getNumber() {
                return this.value;
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                return getDescriptor().j().get(ordinal());
            }

            @Deprecated
            public static g valueOf(int i) {
                return forNumber(i);
            }

            public static g valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public enum h implements m0.c {
            TARGET_TYPE_UNKNOWN(0),
            TARGET_TYPE_FILE(1),
            TARGET_TYPE_EXTENSION_RANGE(2),
            TARGET_TYPE_MESSAGE(3),
            TARGET_TYPE_FIELD(4),
            TARGET_TYPE_ONEOF(5),
            TARGET_TYPE_ENUM(6),
            TARGET_TYPE_ENUM_ENTRY(7),
            TARGET_TYPE_SERVICE(8),
            TARGET_TYPE_METHOD(9);

            public static final int TARGET_TYPE_ENUM_ENTRY_VALUE = 7;
            public static final int TARGET_TYPE_ENUM_VALUE = 6;
            public static final int TARGET_TYPE_EXTENSION_RANGE_VALUE = 2;
            public static final int TARGET_TYPE_FIELD_VALUE = 4;
            public static final int TARGET_TYPE_FILE_VALUE = 1;
            public static final int TARGET_TYPE_MESSAGE_VALUE = 3;
            public static final int TARGET_TYPE_METHOD_VALUE = 9;
            public static final int TARGET_TYPE_ONEOF_VALUE = 5;
            public static final int TARGET_TYPE_SERVICE_VALUE = 8;
            public static final int TARGET_TYPE_UNKNOWN_VALUE = 0;
            private final int value;
            private static final m0.d<h> internalValueMap = new a();
            private static final h[] VALUES = values();

            class a implements m0.d<h> {
                a() {
                }

                @Override // com.google.protobuf.m0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public h findValueByNumber(int i) {
                    return h.forNumber(i);
                }
            }

            h(int i) {
                this.value = i;
            }

            public static h forNumber(int i) {
                switch (i) {
                    case 0:
                        return TARGET_TYPE_UNKNOWN;
                    case 1:
                        return TARGET_TYPE_FILE;
                    case 2:
                        return TARGET_TYPE_EXTENSION_RANGE;
                    case 3:
                        return TARGET_TYPE_MESSAGE;
                    case 4:
                        return TARGET_TYPE_FIELD;
                    case 5:
                        return TARGET_TYPE_ONEOF;
                    case 6:
                        return TARGET_TYPE_ENUM;
                    case 7:
                        return TARGET_TYPE_ENUM_ENTRY;
                    case 8:
                        return TARGET_TYPE_SERVICE;
                    case 9:
                        return TARGET_TYPE_METHOD;
                    default:
                        return null;
                }
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return k.getDescriptor().j().get(3);
            }

            public static m0.d<h> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.m0.c
            public final int getNumber() {
                return this.value;
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                return getDescriptor().j().get(ordinal());
            }

            @Deprecated
            public static h valueOf(int i) {
                return forNumber(i);
            }

            public static h valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        public static c Q0() {
            return s.toBuilder();
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.G;
        }

        static /* synthetic */ int l0(k kVar, int i) {
            int i2 = i | kVar.c;
            kVar.c = i2;
            return i2;
        }

        public static k o0() {
            return s;
        }

        public int A0() {
            return this.p.size();
        }

        public List<v> B0() {
            return this.p;
        }

        public boolean C0() {
            return this.h;
        }

        public boolean D0() {
            return this.j;
        }

        public boolean E0() {
            return (this.c & 1) != 0;
        }

        public boolean F0() {
            return (this.c & Gestures.TYPE_LONG_PRESS) != 0;
        }

        public boolean G0() {
            return (this.c & 32) != 0;
        }

        public boolean H0() {
            return (this.c & 512) != 0;
        }

        public boolean I0() {
            return (this.c & 4) != 0;
        }

        public boolean J0() {
            return (this.c & 8) != 0;
        }

        public boolean L0() {
            return (this.c & 2) != 0;
        }

        public boolean M0() {
            return (this.c & 256) != 0;
        }

        public boolean N0() {
            return (this.c & 16) != 0;
        }

        public boolean O0() {
            return (this.c & 64) != 0;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
        public c newBuilderForType() {
            return Q0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: T0, reason: merged with bridge method [inline-methods] */
        public c y(k0.c cVar) {
            return new c(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: U0, reason: merged with bridge method [inline-methods] */
        public c toBuilder() {
            return this == s ? new c() : new c().r0(this);
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof k)) {
                return super.equals(obj);
            }
            k kVar = (k) obj;
            if (E0() != kVar.E0()) {
                return false;
            }
            if ((E0() && this.d != kVar.d) || L0() != kVar.L0()) {
                return false;
            }
            if ((L0() && w0() != kVar.w0()) || I0() != kVar.I0()) {
                return false;
            }
            if ((I0() && this.f != kVar.f) || J0() != kVar.J0()) {
                return false;
            }
            if ((J0() && v0() != kVar.v0()) || N0() != kVar.N0()) {
                return false;
            }
            if ((N0() && C0() != kVar.C0()) || G0() != kVar.G0()) {
                return false;
            }
            if ((G0() && q0() != kVar.q0()) || O0() != kVar.O0()) {
                return false;
            }
            if ((O0() && D0() != kVar.D0()) || F0() != kVar.F0()) {
                return false;
            }
            if ((F0() && n0() != kVar.n0()) || M0() != kVar.M0()) {
                return false;
            }
            if ((!M0() || this.l == kVar.l) && this.m.equals(kVar.m) && s0().equals(kVar.s0()) && H0() == kVar.H0()) {
                return (!H0() || t0().equals(kVar.t0())) && B0().equals(kVar.B0()) && getUnknownFields().equals(kVar.getUnknownFields()) && O().equals(kVar.O());
            }
            return false;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<k> getParserForType() {
            return t;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.c & 1) != 0 ? com.google.protobuf.m.l(1, this.d) : 0;
            if ((this.c & 2) != 0) {
                iL += com.google.protobuf.m.e(2, this.e);
            }
            if ((this.c & 32) != 0) {
                iL += com.google.protobuf.m.e(3, this.i);
            }
            if ((this.c & 8) != 0) {
                iL += com.google.protobuf.m.e(5, this.g);
            }
            if ((this.c & 4) != 0) {
                iL += com.google.protobuf.m.l(6, this.f);
            }
            if ((this.c & 64) != 0) {
                iL += com.google.protobuf.m.e(10, this.j);
            }
            if ((this.c & 16) != 0) {
                iL += com.google.protobuf.m.e(15, this.h);
            }
            if ((this.c & Gestures.TYPE_LONG_PRESS) != 0) {
                iL += com.google.protobuf.m.e(16, this.k);
            }
            if ((this.c & 256) != 0) {
                iL += com.google.protobuf.m.l(17, this.l);
            }
            int iM = 0;
            for (int i2 = 0; i2 < this.m.size(); i2++) {
                iM += com.google.protobuf.m.m(this.m.get(i2).intValue());
            }
            int size = iL + iM + (this.m.size() * 2);
            for (int i3 = 0; i3 < this.n.size(); i3++) {
                size += com.google.protobuf.m.G(20, this.n.get(i3));
            }
            if ((this.c & 512) != 0) {
                size += com.google.protobuf.m.G(21, t0());
            }
            for (int i4 = 0; i4 < this.p.size(); i4++) {
                size += com.google.protobuf.m.G(c.EDITION_PROTO3_VALUE, this.p.get(i4));
            }
            int iN = size + N() + getUnknownFields().getSerializedSize();
            this.memoizedSize = iN;
            return iN;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (E0()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + this.d;
            }
            if (L0()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + m0.c(w0());
            }
            if (I0()) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + this.f;
            }
            if (J0()) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + m0.c(v0());
            }
            if (N0()) {
                iHashCode = (((iHashCode * 37) + 15) * 53) + m0.c(C0());
            }
            if (G0()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + m0.c(q0());
            }
            if (O0()) {
                iHashCode = (((iHashCode * 37) + 10) * 53) + m0.c(D0());
            }
            if (F0()) {
                iHashCode = (((iHashCode * 37) + 16) * 53) + m0.c(n0());
            }
            if (M0()) {
                iHashCode = (((iHashCode * 37) + 17) * 53) + this.l;
            }
            if (y0() > 0) {
                iHashCode = (((iHashCode * 37) + 19) * 53) + this.m.hashCode();
            }
            if (r0() > 0) {
                iHashCode = (((iHashCode * 37) + 20) * 53) + s0().hashCode();
            }
            if (H0()) {
                iHashCode = (((iHashCode * 37) + 21) * 53) + t0().hashCode();
            }
            if (A0() > 0) {
                iHashCode = (((iHashCode * 37) + c.EDITION_PROTO3_VALUE) * 53) + B0().hashCode();
            }
            int iE = (com.google.protobuf.a.e(iHashCode, O()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iE;
            return iE;
        }

        @Override // com.google.protobuf.k0.e, com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.q;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            if (H0() && !t0().isInitialized()) {
                this.q = (byte) 0;
                return false;
            }
            for (int i = 0; i < A0(); i++) {
                if (!z0(i).isInitialized()) {
                    this.q = (byte) 0;
                    return false;
                }
            }
            if (M()) {
                this.q = (byte) 1;
                return true;
            }
            this.q = (byte) 0;
            return false;
        }

        public d m0() {
            d dVarForNumber = d.forNumber(this.d);
            return dVarForNumber == null ? d.STRING : dVarForNumber;
        }

        public boolean n0() {
            return this.k;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public k getDefaultInstanceForType() {
            return s;
        }

        public boolean q0() {
            return this.i;
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.H.d(k.class, c.class);
        }

        public int r0() {
            return this.n.size();
        }

        public List<e> s0() {
            return this.n;
        }

        public i t0() {
            i iVar = this.o;
            return iVar == null ? i.b0() : iVar;
        }

        public f u0() {
            f fVarForNumber = f.forNumber(this.f);
            return fVarForNumber == null ? f.JS_NORMAL : fVarForNumber;
        }

        public boolean v0() {
            return this.g;
        }

        public boolean w0() {
            return this.e;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            k0.e<MessageT>.a aVarR = R();
            if ((this.c & 1) != 0) {
                mVar.t0(1, this.d);
            }
            if ((this.c & 2) != 0) {
                mVar.l0(2, this.e);
            }
            if ((this.c & 32) != 0) {
                mVar.l0(3, this.i);
            }
            if ((this.c & 8) != 0) {
                mVar.l0(5, this.g);
            }
            if ((this.c & 4) != 0) {
                mVar.t0(6, this.f);
            }
            if ((this.c & 64) != 0) {
                mVar.l0(10, this.j);
            }
            if ((this.c & 16) != 0) {
                mVar.l0(15, this.h);
            }
            if ((this.c & Gestures.TYPE_LONG_PRESS) != 0) {
                mVar.l0(16, this.k);
            }
            if ((this.c & 256) != 0) {
                mVar.t0(17, this.l);
            }
            for (int i = 0; i < this.m.size(); i++) {
                mVar.t0(19, this.m.get(i).intValue());
            }
            for (int i2 = 0; i2 < this.n.size(); i2++) {
                mVar.J0(20, this.n.get(i2));
            }
            if ((this.c & 512) != 0) {
                mVar.J0(21, t0());
            }
            for (int i3 = 0; i3 < this.p.size(); i3++) {
                mVar.J0(c.EDITION_PROTO3_VALUE, this.p.get(i3));
            }
            aVarR.a(536870912, mVar);
            getUnknownFields().writeTo(mVar);
        }

        public g x0() {
            g gVarForNumber = g.forNumber(this.l);
            return gVarForNumber == null ? g.RETENTION_UNKNOWN : gVarForNumber;
        }

        public int y0() {
            return this.m.size();
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new k();
        }

        public v z0(int i) {
            return this.p.get(i);
        }

        public static final class c extends k0.d<k, c> implements k0.f {
            private int b;
            private int c;
            private boolean d;
            private int e;
            private boolean f;
            private boolean g;
            private boolean h;
            private boolean i;
            private boolean j;
            private int k;
            private List<Integer> l;
            private List<e> m;
            private g2<e, e.b, Object> n;
            private i o;
            private l2<i, i.b, Object> p;
            private List<v> q;
            private g2<v, v.b, Object> r;

            private void S(k kVar) {
                int i;
                int i2 = this.b;
                if ((i2 & 1) != 0) {
                    kVar.d = this.c;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 2) != 0) {
                    kVar.e = this.d;
                    i |= 2;
                }
                if ((i2 & 4) != 0) {
                    kVar.f = this.e;
                    i |= 4;
                }
                if ((i2 & 8) != 0) {
                    kVar.g = this.f;
                    i |= 8;
                }
                if ((i2 & 16) != 0) {
                    kVar.h = this.g;
                    i |= 16;
                }
                if ((i2 & 32) != 0) {
                    kVar.i = this.h;
                    i |= 32;
                }
                if ((i2 & 64) != 0) {
                    kVar.j = this.i;
                    i |= 64;
                }
                if ((i2 & Gestures.TYPE_LONG_PRESS) != 0) {
                    kVar.k = this.j;
                    i |= Gestures.TYPE_LONG_PRESS;
                }
                if ((i2 & 256) != 0) {
                    kVar.l = this.k;
                    i |= 256;
                }
                if ((i2 & 2048) != 0) {
                    l2<i, i.b, Object> l2Var = this.p;
                    kVar.o = l2Var == null ? this.o : (i) l2Var.b();
                    i |= 512;
                }
                k.l0(kVar, i);
            }

            private void T(k kVar) {
                if ((this.b & 512) != 0) {
                    this.l = Collections.unmodifiableList(this.l);
                    this.b &= -513;
                }
                kVar.m = this.l;
                g2<e, e.b, Object> g2Var = this.n;
                if (g2Var == null) {
                    if ((this.b & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                        this.m = Collections.unmodifiableList(this.m);
                        this.b &= -1025;
                    }
                    kVar.n = this.m;
                } else {
                    kVar.n = g2Var.g();
                }
                g2<v, v.b, Object> g2Var2 = this.r;
                if (g2Var2 != null) {
                    kVar.p = g2Var2.g();
                    return;
                }
                if ((this.b & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
                    this.q = Collections.unmodifiableList(this.q);
                    this.b &= -4097;
                }
                kVar.p = this.q;
            }

            private void Y() {
                if ((this.b & Defaults.RESPONSE_BODY_LIMIT) == 0) {
                    this.m = new ArrayList(this.m);
                    this.b |= Defaults.RESPONSE_BODY_LIMIT;
                }
            }

            private void Z() {
                if ((this.b & 512) == 0) {
                    this.l = new ArrayList(this.l);
                    this.b |= 512;
                }
            }

            private void a0() {
                if ((this.b & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) == 0) {
                    this.q = new ArrayList(this.q);
                    this.b |= AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
                }
            }

            private g2<e, e.b, Object> d0() {
                if (this.n == null) {
                    this.n = new g2<>(this.m, (this.b & Defaults.RESPONSE_BODY_LIMIT) != 0, p(), w());
                    this.m = null;
                }
                return this.n;
            }

            private l2<i, i.b, Object> g0() {
                if (this.p == null) {
                    this.p = new l2<>(e0(), p(), w());
                    this.o = null;
                }
                return this.p;
            }

            private g2<v, v.b, Object> j0() {
                if (this.r == null) {
                    this.r = new g2<>(this.q, (this.b & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0, p(), w());
                    this.q = null;
                }
                return this.r;
            }

            private void m0() {
                if (k0.alwaysUseFieldBuilders) {
                    d0();
                    g0();
                    j0();
                }
            }

            public c A0(boolean z) {
                this.d = z;
                this.b |= 2;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b
            /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
            public c setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (c) super.setRepeatedField(gVar, i, obj);
            }

            public c C0(g gVar) {
                gVar.getClass();
                this.b |= 256;
                this.k = gVar.getNumber();
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
            public final c setUnknownFields(x2 x2Var) {
                return (c) super.setUnknownFields(x2Var);
            }

            public c E0(boolean z) {
                this.g = z;
                this.b |= 16;
                z();
                return this;
            }

            public c F0(boolean z) {
                this.i = z;
                this.b |= 64;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
            public c addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (c) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
            public k build() {
                k kVarBuildPartial = buildPartial();
                if (kVarBuildPartial.isInitialized()) {
                    return kVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(kVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public k buildPartial() {
                k kVar = new k(this);
                T(kVar);
                if (this.b != 0) {
                    S(kVar);
                }
                y();
                return kVar;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public c mo352clear() {
                super.mo352clear();
                this.b = 0;
                this.c = 0;
                this.d = false;
                this.e = 0;
                this.f = false;
                this.g = false;
                this.h = false;
                this.i = false;
                this.j = false;
                this.k = 0;
                List list = Collections.EMPTY_LIST;
                this.l = list;
                this.b = 0;
                g2<e, e.b, Object> g2Var = this.n;
                if (g2Var == null) {
                    this.m = list;
                } else {
                    this.m = null;
                    g2Var.h();
                }
                this.b &= -1025;
                this.o = null;
                l2<i, i.b, Object> l2Var = this.p;
                if (l2Var != null) {
                    l2Var.d();
                    this.p = null;
                }
                g2<v, v.b, Object> g2Var2 = this.r;
                if (g2Var2 == null) {
                    this.q = list;
                } else {
                    this.q = null;
                    g2Var2.h();
                }
                this.b &= -4097;
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public c clearField(com.google.protobuf.q.g gVar) {
                return (c) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public c mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (c) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public c mo348clone() {
                return (c) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public k getDefaultInstanceForType() {
                return k.o0();
            }

            public i e0() {
                l2<i, i.b, Object> l2Var = this.p;
                if (l2Var != null) {
                    return (i) l2Var.f();
                }
                i iVar = this.o;
                return iVar == null ? i.b0() : iVar;
            }

            public i.b f0() {
                this.b |= 2048;
                z();
                return (i.b) g0().e();
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.G;
            }

            public v h0(int i) {
                g2<v, v.b, Object> g2Var = this.r;
                return g2Var == null ? this.q.get(i) : (v) g2Var.o(i);
            }

            public int i0() {
                g2<v, v.b, Object> g2Var = this.r;
                return g2Var == null ? this.q.size() : g2Var.n();
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                if (l0() && !e0().isInitialized()) {
                    return false;
                }
                for (int i = 0; i < i0(); i++) {
                    if (!h0(i).isInitialized()) {
                        return false;
                    }
                }
                return K();
            }

            public boolean l0() {
                return (this.b & 2048) != 0;
            }

            public c p0(i iVar) {
                i iVar2;
                l2<i, i.b, Object> l2Var = this.p;
                if (l2Var != null) {
                    l2Var.h(iVar);
                } else if ((this.b & 2048) == 0 || (iVar2 = this.o) == null || iVar2 == i.b0()) {
                    this.o = iVar;
                } else {
                    f0().Z(iVar);
                }
                if (this.o != null) {
                    this.b |= 2048;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public c mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            switch (iL) {
                                case 0:
                                    break;
                                case 8:
                                    int iU = kVar.u();
                                    if (d.forNumber(iU) == null) {
                                        x(1, iU);
                                    } else {
                                        this.c = iU;
                                        this.b |= 1;
                                        continue;
                                    }
                                    break;
                                case 16:
                                    this.d = kVar.r();
                                    this.b |= 2;
                                    continue;
                                case ComposeSessionReplayConstants.Defaults.DEFAULT_ICON_SIZE /* 24 */:
                                    this.h = kVar.r();
                                    this.b |= 32;
                                    continue;
                                case 40:
                                    this.f = kVar.r();
                                    this.b |= 8;
                                    continue;
                                case 48:
                                    int iU2 = kVar.u();
                                    if (f.forNumber(iU2) == null) {
                                        x(6, iU2);
                                    } else {
                                        this.e = iU2;
                                        this.b |= 4;
                                        continue;
                                    }
                                    break;
                                case 80:
                                    this.i = kVar.r();
                                    this.b |= 64;
                                    continue;
                                case 120:
                                    this.g = kVar.r();
                                    this.b |= 16;
                                    continue;
                                case Gestures.TYPE_LONG_PRESS /* 128 */:
                                    this.j = kVar.r();
                                    this.b |= Gestures.TYPE_LONG_PRESS;
                                    continue;
                                case 136:
                                    int iU3 = kVar.u();
                                    if (g.forNumber(iU3) == null) {
                                        x(17, iU3);
                                    } else {
                                        this.k = iU3;
                                        this.b |= 256;
                                        continue;
                                    }
                                    break;
                                case 152:
                                    int iU4 = kVar.u();
                                    if (h.forNumber(iU4) == null) {
                                        x(19, iU4);
                                    } else {
                                        Z();
                                        this.l.add(Integer.valueOf(iU4));
                                        continue;
                                    }
                                    break;
                                case 154:
                                    int iQ = kVar.q(kVar.D());
                                    while (kVar.e() > 0) {
                                        int iU5 = kVar.u();
                                        if (h.forNumber(iU5) == null) {
                                            x(19, iU5);
                                        } else {
                                            Z();
                                            this.l.add(Integer.valueOf(iU5));
                                        }
                                    }
                                    kVar.p(iQ);
                                    continue;
                                case 162:
                                    e eVar = (e) kVar.B(e.g, zVar);
                                    g2<e, e.b, Object> g2Var = this.n;
                                    if (g2Var == null) {
                                        Y();
                                        this.m.add(eVar);
                                    } else {
                                        g2Var.f(eVar);
                                        continue;
                                    }
                                    break;
                                case 170:
                                    kVar.C(g0().e(), zVar);
                                    this.b |= 2048;
                                    continue;
                                case 7994:
                                    v vVar = (v) kVar.B(v.l, zVar);
                                    g2<v, v.b, Object> g2Var2 = this.r;
                                    if (g2Var2 == null) {
                                        a0();
                                        this.q.add(vVar);
                                    } else {
                                        g2Var2.f(vVar);
                                        continue;
                                    }
                                    break;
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

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.H.d(k.class, c.class);
            }

            public c r0(k kVar) {
                if (kVar == k.o0()) {
                    return this;
                }
                if (kVar.E0()) {
                    u0(kVar.m0());
                }
                if (kVar.L0()) {
                    A0(kVar.w0());
                }
                if (kVar.I0()) {
                    y0(kVar.u0());
                }
                if (kVar.J0()) {
                    z0(kVar.v0());
                }
                if (kVar.N0()) {
                    E0(kVar.C0());
                }
                if (kVar.G0()) {
                    w0(kVar.q0());
                }
                if (kVar.O0()) {
                    F0(kVar.D0());
                }
                if (kVar.F0()) {
                    v0(kVar.n0());
                }
                if (kVar.M0()) {
                    C0(kVar.x0());
                }
                if (!kVar.m.isEmpty()) {
                    if (this.l.isEmpty()) {
                        this.l = kVar.m;
                        this.b &= -513;
                    } else {
                        Z();
                        this.l.addAll(kVar.m);
                    }
                    z();
                }
                if (this.n == null) {
                    if (!kVar.n.isEmpty()) {
                        if (this.m.isEmpty()) {
                            this.m = kVar.n;
                            this.b &= -1025;
                        } else {
                            Y();
                            this.m.addAll(kVar.n);
                        }
                        z();
                    }
                } else if (!kVar.n.isEmpty()) {
                    if (this.n.u()) {
                        this.n.i();
                        this.n = null;
                        this.m = kVar.n;
                        this.b &= -1025;
                        this.n = k0.alwaysUseFieldBuilders ? d0() : null;
                    } else {
                        this.n.b(kVar.n);
                    }
                }
                if (kVar.H0()) {
                    p0(kVar.t0());
                }
                if (this.r == null) {
                    if (!kVar.p.isEmpty()) {
                        if (this.q.isEmpty()) {
                            this.q = kVar.p;
                            this.b &= -4097;
                        } else {
                            a0();
                            this.q.addAll(kVar.p);
                        }
                        z();
                    }
                } else if (!kVar.p.isEmpty()) {
                    if (this.r.u()) {
                        this.r.i();
                        this.r = null;
                        this.q = kVar.p;
                        this.b &= -4097;
                        this.r = k0.alwaysUseFieldBuilders ? j0() : null;
                    } else {
                        this.r.b(kVar.p);
                    }
                }
                L(kVar);
                mo354mergeUnknownFields(kVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
            public c mergeFrom(h1 h1Var) {
                if (h1Var instanceof k) {
                    return r0((k) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
            public final c mo354mergeUnknownFields(x2 x2Var) {
                return (c) super.mo354mergeUnknownFields(x2Var);
            }

            public c u0(d dVar) {
                dVar.getClass();
                this.b |= 1;
                this.c = dVar.getNumber();
                z();
                return this;
            }

            public c v0(boolean z) {
                this.j = z;
                this.b |= Gestures.TYPE_LONG_PRESS;
                z();
                return this;
            }

            public c w0(boolean z) {
                this.h = z;
                this.b |= 32;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
            public c setField(com.google.protobuf.q.g gVar, Object obj) {
                return (c) super.setField(gVar, obj);
            }

            public c y0(f fVar) {
                fVar.getClass();
                this.b |= 4;
                this.e = fVar.getNumber();
                z();
                return this;
            }

            public c z0(boolean z) {
                this.f = z;
                this.b |= 8;
                z();
                return this;
            }

            private c() {
                this.c = 0;
                this.e = 0;
                this.k = 0;
                List list = Collections.EMPTY_LIST;
                this.l = list;
                this.m = list;
                this.q = list;
                m0();
            }

            private c(k0.c cVar) {
                super(cVar);
                this.c = 0;
                this.e = 0;
                this.k = 0;
                List list = Collections.EMPTY_LIST;
                this.l = list;
                this.m = list;
                this.q = list;
                m0();
            }
        }

        private k(k0.d<k, ?> dVar) {
            super(dVar);
            this.d = 0;
            this.e = false;
            this.f = 0;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
            this.k = false;
            this.l = 0;
            this.q = (byte) -1;
        }

        private k() {
            this.e = false;
            this.g = false;
            this.h = false;
            this.i = false;
            this.j = false;
            this.k = false;
            this.q = (byte) -1;
            this.d = 0;
            this.f = 0;
            this.l = 0;
            List list = Collections.EMPTY_LIST;
            this.m = list;
            this.n = list;
            this.p = list;
        }
    }

    public static final class l extends k0 implements n1 {
        private static final l q = new l();

        @Deprecated
        public static final y1<l> r = new a();
        private static final long serialVersionUID = 0;
        private int b;
        private volatile Object c;
        private volatile Object d;
        private t0 e;
        private m0.g f;
        private m0.g g;
        private List<b> h;
        private List<d> i;
        private List<s> j;
        private List<j> k;
        private m l;
        private u m;
        private volatile Object n;
        private int o;
        private byte p;

        class a extends com.google.protobuf.c<l> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public l j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarX0 = l.X0();
                try {
                    bVarX0.mergeFrom(kVar, zVar);
                    return bVarX0.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarX0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarX0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarX0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        public static b X0() {
            return q.toBuilder();
        }

        public static l a1(byte[] bArr) throws n0 {
            return r.a(bArr);
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.c;
        }

        static /* synthetic */ int m0(l lVar, int i) {
            int i2 = i | lVar.b;
            lVar.b = i2;
            return i2;
        }

        public static l n0() {
            return q;
        }

        public int A0() {
            return this.h.size();
        }

        public List<b> B0() {
            return this.h;
        }

        public m C0() {
            m mVar = this.l;
            return mVar == null ? m.G0() : mVar;
        }

        public String D0() {
            Object obj = this.d;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.d = strM;
            }
            return strM;
        }

        public int E0(int i) {
            return this.f.getInt(i);
        }

        public int F0() {
            return this.f.size();
        }

        public List<Integer> G0() {
            return this.f;
        }

        public s H0(int i) {
            return this.j.get(i);
        }

        public int I0() {
            return this.j.size();
        }

        public List<s> J0() {
            return this.j;
        }

        public u L0() {
            u uVar = this.m;
            return uVar == null ? u.N() : uVar;
        }

        public String M0() {
            Object obj = this.n;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.n = strM;
            }
            return strM;
        }

        public int N0() {
            return this.g.size();
        }

        public List<Integer> O0() {
            return this.g;
        }

        public boolean Q0() {
            return (this.b & 32) != 0;
        }

        public boolean R0() {
            return (this.b & 1) != 0;
        }

        public boolean T0() {
            return (this.b & 4) != 0;
        }

        public boolean U0() {
            return (this.b & 2) != 0;
        }

        public boolean V0() {
            return (this.b & 8) != 0;
        }

        public boolean W0() {
            return (this.b & 16) != 0;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: Y0, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return X0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: Z0, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == q ? new b() : new b().v0(this);
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof l)) {
                return super.equals(obj);
            }
            l lVar = (l) obj;
            if (R0() != lVar.R0()) {
                return false;
            }
            if ((R0() && !getName().equals(lVar.getName())) || U0() != lVar.U0()) {
                return false;
            }
            if ((U0() && !D0().equals(lVar.D0())) || !r0().equals(lVar.r0()) || !G0().equals(lVar.G0()) || !O0().equals(lVar.O0()) || !B0().equals(lVar.B0()) || !v0().equals(lVar.v0()) || !J0().equals(lVar.J0()) || !y0().equals(lVar.y0()) || T0() != lVar.T0()) {
                return false;
            }
            if ((T0() && !C0().equals(lVar.C0())) || V0() != lVar.V0()) {
                return false;
            }
            if ((V0() && !L0().equals(lVar.L0())) || W0() != lVar.W0()) {
                return false;
            }
            if ((!W0() || M0().equals(lVar.M0())) && Q0() == lVar.Q0()) {
                return (!Q0() || this.o == lVar.o) && getUnknownFields().equals(lVar.getUnknownFields());
            }
            return false;
        }

        public String getName() {
            Object obj = this.c;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.c = strM;
            }
            return strM;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<l> getParserForType() {
            return r;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.b & 1) != 0 ? k0.l(1, this.c) : 0;
            if ((this.b & 2) != 0) {
                iL += k0.l(2, this.d);
            }
            int iM = 0;
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                iM += k0.m(this.e.getRaw(i2));
            }
            int size = iL + iM + r0().size();
            for (int i3 = 0; i3 < this.h.size(); i3++) {
                size += com.google.protobuf.m.G(4, this.h.get(i3));
            }
            for (int i4 = 0; i4 < this.i.size(); i4++) {
                size += com.google.protobuf.m.G(5, this.i.get(i4));
            }
            for (int i5 = 0; i5 < this.j.size(); i5++) {
                size += com.google.protobuf.m.G(6, this.j.get(i5));
            }
            for (int i6 = 0; i6 < this.k.size(); i6++) {
                size += com.google.protobuf.m.G(7, this.k.get(i6));
            }
            if ((this.b & 4) != 0) {
                size += com.google.protobuf.m.G(8, C0());
            }
            if ((this.b & 8) != 0) {
                size += com.google.protobuf.m.G(9, L0());
            }
            int iY = 0;
            for (int i7 = 0; i7 < this.f.size(); i7++) {
                iY += com.google.protobuf.m.y(this.f.getInt(i7));
            }
            int size2 = size + iY + G0().size();
            int iY2 = 0;
            for (int i8 = 0; i8 < this.g.size(); i8++) {
                iY2 += com.google.protobuf.m.y(this.g.getInt(i8));
            }
            int size3 = size2 + iY2 + O0().size();
            if ((this.b & 16) != 0) {
                size3 += k0.l(12, this.n);
            }
            if ((this.b & 32) != 0) {
                size3 += com.google.protobuf.m.l(14, this.o);
            }
            int serializedSize = size3 + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (R0()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (U0()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + D0().hashCode();
            }
            if (q0() > 0) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + r0().hashCode();
            }
            if (F0() > 0) {
                iHashCode = (((iHashCode * 37) + 10) * 53) + G0().hashCode();
            }
            if (N0() > 0) {
                iHashCode = (((iHashCode * 37) + 11) * 53) + O0().hashCode();
            }
            if (A0() > 0) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + B0().hashCode();
            }
            if (u0() > 0) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + v0().hashCode();
            }
            if (I0() > 0) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + J0().hashCode();
            }
            if (x0() > 0) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + y0().hashCode();
            }
            if (T0()) {
                iHashCode = (((iHashCode * 37) + 8) * 53) + C0().hashCode();
            }
            if (V0()) {
                iHashCode = (((iHashCode * 37) + 9) * 53) + L0().hashCode();
            }
            if (W0()) {
                iHashCode = (((iHashCode * 37) + 12) * 53) + M0().hashCode();
            }
            if (Q0()) {
                iHashCode = (((iHashCode * 37) + 14) * 53) + this.o;
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.p;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            for (int i = 0; i < A0(); i++) {
                if (!z0(i).isInitialized()) {
                    this.p = (byte) 0;
                    return false;
                }
            }
            for (int i2 = 0; i2 < u0(); i2++) {
                if (!t0(i2).isInitialized()) {
                    this.p = (byte) 0;
                    return false;
                }
            }
            for (int i3 = 0; i3 < I0(); i3++) {
                if (!H0(i3).isInitialized()) {
                    this.p = (byte) 0;
                    return false;
                }
            }
            for (int i4 = 0; i4 < x0(); i4++) {
                if (!w0(i4).isInitialized()) {
                    this.p = (byte) 0;
                    return false;
                }
            }
            if (!T0() || C0().isInitialized()) {
                this.p = (byte) 1;
                return true;
            }
            this.p = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public l getDefaultInstanceForType() {
            return q;
        }

        public String p0(int i) {
            return this.e.get(i);
        }

        public int q0() {
            return this.e.size();
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.d.d(l.class, b.class);
        }

        public d2 r0() {
            return this.e;
        }

        public c s0() {
            c cVarForNumber = c.forNumber(this.o);
            return cVarForNumber == null ? c.EDITION_UNKNOWN : cVarForNumber;
        }

        public d t0(int i) {
            return this.i.get(i);
        }

        public int u0() {
            return this.i.size();
        }

        public List<d> v0() {
            return this.i;
        }

        public j w0(int i) {
            return this.k.get(i);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if ((this.b & 1) != 0) {
                k0.J(mVar, 1, this.c);
            }
            if ((this.b & 2) != 0) {
                k0.J(mVar, 2, this.d);
            }
            for (int i = 0; i < this.e.size(); i++) {
                k0.J(mVar, 3, this.e.getRaw(i));
            }
            for (int i2 = 0; i2 < this.h.size(); i2++) {
                mVar.J0(4, this.h.get(i2));
            }
            for (int i3 = 0; i3 < this.i.size(); i3++) {
                mVar.J0(5, this.i.get(i3));
            }
            for (int i4 = 0; i4 < this.j.size(); i4++) {
                mVar.J0(6, this.j.get(i4));
            }
            for (int i5 = 0; i5 < this.k.size(); i5++) {
                mVar.J0(7, this.k.get(i5));
            }
            if ((this.b & 4) != 0) {
                mVar.J0(8, C0());
            }
            if ((this.b & 8) != 0) {
                mVar.J0(9, L0());
            }
            for (int i6 = 0; i6 < this.f.size(); i6++) {
                mVar.F0(10, this.f.getInt(i6));
            }
            for (int i7 = 0; i7 < this.g.size(); i7++) {
                mVar.F0(11, this.g.getInt(i7));
            }
            if ((this.b & 16) != 0) {
                k0.J(mVar, 12, this.n);
            }
            if ((this.b & 32) != 0) {
                mVar.t0(14, this.o);
            }
            getUnknownFields().writeTo(mVar);
        }

        public int x0() {
            return this.k.size();
        }

        public List<j> y0() {
            return this.k;
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new l();
        }

        public b z0(int i) {
            return this.h.get(i);
        }

        public static final class b extends k0.b<b> implements n1 {
            private int a;
            private Object b;
            private Object c;
            private t0 d;
            private m0.g e;
            private m0.g f;
            private List<b> g;
            private g2<b, b.C0012b, Object> h;
            private List<d> i;
            private g2<d, d.b, Object> j;
            private List<s> k;
            private g2<s, s.b, Object> l;
            private List<j> m;
            private g2<j, j.b, Object> n;
            private m o;
            private l2<m, m.b, Object> p;
            private u q;
            private l2<u, u.b, Object> r;
            private Object s;
            private int t;

            private void I(l lVar) {
                int i;
                int i2 = this.a;
                if ((i2 & 1) != 0) {
                    lVar.c = this.b;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 2) != 0) {
                    lVar.d = this.c;
                    i |= 2;
                }
                if ((i2 & 4) != 0) {
                    this.d.n();
                    lVar.e = this.d;
                }
                if ((i2 & 8) != 0) {
                    this.e.n();
                    lVar.f = this.e;
                }
                if ((i2 & 16) != 0) {
                    this.f.n();
                    lVar.g = this.f;
                }
                if ((i2 & 512) != 0) {
                    l2<m, m.b, Object> l2Var = this.p;
                    lVar.l = l2Var == null ? this.o : (m) l2Var.b();
                    i |= 4;
                }
                if ((i2 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                    l2<u, u.b, Object> l2Var2 = this.r;
                    lVar.m = l2Var2 == null ? this.q : (u) l2Var2.b();
                    i |= 8;
                }
                if ((i2 & 2048) != 0) {
                    lVar.n = this.s;
                    i |= 16;
                }
                if ((i2 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
                    lVar.o = this.t;
                    i |= 32;
                }
                l.m0(lVar, i);
            }

            private void J(l lVar) {
                g2<b, b.C0012b, Object> g2Var = this.h;
                if (g2Var == null) {
                    if ((this.a & 32) != 0) {
                        this.g = Collections.unmodifiableList(this.g);
                        this.a &= -33;
                    }
                    lVar.h = this.g;
                } else {
                    lVar.h = g2Var.g();
                }
                g2<d, d.b, Object> g2Var2 = this.j;
                if (g2Var2 == null) {
                    if ((this.a & 64) != 0) {
                        this.i = Collections.unmodifiableList(this.i);
                        this.a &= -65;
                    }
                    lVar.i = this.i;
                } else {
                    lVar.i = g2Var2.g();
                }
                g2<s, s.b, Object> g2Var3 = this.l;
                if (g2Var3 == null) {
                    if ((this.a & Gestures.TYPE_LONG_PRESS) != 0) {
                        this.k = Collections.unmodifiableList(this.k);
                        this.a &= -129;
                    }
                    lVar.j = this.k;
                } else {
                    lVar.j = g2Var3.g();
                }
                g2<j, j.b, Object> g2Var4 = this.n;
                if (g2Var4 != null) {
                    lVar.k = g2Var4.g();
                    return;
                }
                if ((this.a & 256) != 0) {
                    this.m = Collections.unmodifiableList(this.m);
                    this.a &= -257;
                }
                lVar.k = this.m;
            }

            private void O() {
                if (!this.d.isModifiable()) {
                    this.d = new t0(this.d);
                }
                this.a |= 4;
            }

            private void P() {
                if ((this.a & 64) == 0) {
                    this.i = new ArrayList(this.i);
                    this.a |= 64;
                }
            }

            private void Q() {
                if ((this.a & 256) == 0) {
                    this.m = new ArrayList(this.m);
                    this.a |= 256;
                }
            }

            private void R() {
                if ((this.a & 32) == 0) {
                    this.g = new ArrayList(this.g);
                    this.a |= 32;
                }
            }

            private void S() {
                if (!this.e.isModifiable()) {
                    this.e = (m0.g) k0.w(this.e);
                }
                this.a |= 8;
            }

            private void T() {
                if ((this.a & Gestures.TYPE_LONG_PRESS) == 0) {
                    this.k = new ArrayList(this.k);
                    this.a |= Gestures.TYPE_LONG_PRESS;
                }
            }

            private void U() {
                if (!this.f.isModifiable()) {
                    this.f = (m0.g) k0.w(this.f);
                }
                this.a |= 16;
            }

            private g2<d, d.b, Object> Y() {
                if (this.j == null) {
                    this.j = new g2<>(this.i, (this.a & 64) != 0, p(), w());
                    this.i = null;
                }
                return this.j;
            }

            private g2<j, j.b, Object> b0() {
                if (this.n == null) {
                    this.n = new g2<>(this.m, (this.a & 256) != 0, p(), w());
                    this.m = null;
                }
                return this.n;
            }

            private g2<b, b.C0012b, Object> f0() {
                if (this.h == null) {
                    this.h = new g2<>(this.g, (this.a & 32) != 0, p(), w());
                    this.g = null;
                }
                return this.h;
            }

            private l2<m, m.b, Object> i0() {
                if (this.p == null) {
                    this.p = new l2<>(g0(), p(), w());
                    this.o = null;
                }
                return this.p;
            }

            private g2<s, s.b, Object> m0() {
                if (this.l == null) {
                    this.l = new g2<>(this.k, (this.a & Gestures.TYPE_LONG_PRESS) != 0, p(), w());
                    this.k = null;
                }
                return this.l;
            }

            private l2<u, u.b, Object> r0() {
                if (this.r == null) {
                    this.r = new l2<>(p0(), p(), w());
                    this.q = null;
                }
                return this.r;
            }

            private void t0() {
                if (k0.alwaysUseFieldBuilders) {
                    f0();
                    Y();
                    m0();
                    b0();
                    i0();
                    r0();
                }
            }

            public b A0(c cVar) {
                cVar.getClass();
                this.a |= AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
                this.t = cVar.getNumber();
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            public b C(b bVar) {
                g2<b, b.C0012b, Object> g2Var = this.h;
                if (g2Var != null) {
                    g2Var.f(bVar);
                    return this;
                }
                bVar.getClass();
                R();
                this.g.add(bVar);
                z();
                return this;
            }

            public b C0(String str) {
                str.getClass();
                this.b = str;
                this.a |= 1;
                z();
                return this;
            }

            public b D0(String str) {
                str.getClass();
                this.c = str;
                this.a |= 2;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k0.b
            /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
            public l build() {
                l lVarBuildPartial = buildPartial();
                if (lVarBuildPartial.isInitialized()) {
                    return lVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(lVarBuildPartial);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: F0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public l buildPartial() {
                l lVar = new l(this);
                J(lVar);
                if (this.a != 0) {
                    I(lVar);
                }
                y();
                return lVar;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.a = 0;
                this.b = "";
                this.c = "";
                this.d = t0.g();
                this.e = k0.emptyIntList();
                this.f = k0.emptyIntList();
                g2<b, b.C0012b, Object> g2Var = this.h;
                if (g2Var == null) {
                    this.g = Collections.EMPTY_LIST;
                } else {
                    this.g = null;
                    g2Var.h();
                }
                this.a &= -33;
                g2<d, d.b, Object> g2Var2 = this.j;
                if (g2Var2 == null) {
                    this.i = Collections.EMPTY_LIST;
                } else {
                    this.i = null;
                    g2Var2.h();
                }
                this.a &= -65;
                g2<s, s.b, Object> g2Var3 = this.l;
                if (g2Var3 == null) {
                    this.k = Collections.EMPTY_LIST;
                } else {
                    this.k = null;
                    g2Var3.h();
                }
                this.a &= -129;
                g2<j, j.b, Object> g2Var4 = this.n;
                if (g2Var4 == null) {
                    this.m = Collections.EMPTY_LIST;
                } else {
                    this.m = null;
                    g2Var4.h();
                }
                this.a &= -257;
                this.o = null;
                l2<m, m.b, Object> l2Var = this.p;
                if (l2Var != null) {
                    l2Var.d();
                    this.p = null;
                }
                this.q = null;
                l2<u, u.b, Object> l2Var2 = this.r;
                if (l2Var2 != null) {
                    l2Var2.d();
                    this.r = null;
                }
                this.s = "";
                this.t = 0;
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public l getDefaultInstanceForType() {
                return l.n0();
            }

            public d W(int i) {
                g2<d, d.b, Object> g2Var = this.j;
                return g2Var == null ? this.i.get(i) : (d) g2Var.o(i);
            }

            public int X() {
                g2<d, d.b, Object> g2Var = this.j;
                return g2Var == null ? this.i.size() : g2Var.n();
            }

            public j Z(int i) {
                g2<j, j.b, Object> g2Var = this.n;
                return g2Var == null ? this.m.get(i) : (j) g2Var.o(i);
            }

            public int a0() {
                g2<j, j.b, Object> g2Var = this.n;
                return g2Var == null ? this.m.size() : g2Var.n();
            }

            public b d0(int i) {
                g2<b, b.C0012b, Object> g2Var = this.h;
                return g2Var == null ? this.g.get(i) : (b) g2Var.o(i);
            }

            public int e0() {
                g2<b, b.C0012b, Object> g2Var = this.h;
                return g2Var == null ? this.g.size() : g2Var.n();
            }

            public m g0() {
                l2<m, m.b, Object> l2Var = this.p;
                if (l2Var != null) {
                    return (m) l2Var.f();
                }
                m mVar = this.o;
                return mVar == null ? m.G0() : mVar;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.c;
            }

            public m.b h0() {
                this.a |= 512;
                z();
                return (m.b) i0().e();
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                for (int i = 0; i < e0(); i++) {
                    if (!d0(i).isInitialized()) {
                        return false;
                    }
                }
                for (int i2 = 0; i2 < X(); i2++) {
                    if (!W(i2).isInitialized()) {
                        return false;
                    }
                }
                for (int i3 = 0; i3 < l0(); i3++) {
                    if (!j0(i3).isInitialized()) {
                        return false;
                    }
                }
                for (int i4 = 0; i4 < a0(); i4++) {
                    if (!Z(i4).isInitialized()) {
                        return false;
                    }
                }
                return !s0() || g0().isInitialized();
            }

            public s j0(int i) {
                g2<s, s.b, Object> g2Var = this.l;
                return g2Var == null ? this.k.get(i) : (s) g2Var.o(i);
            }

            public int l0() {
                g2<s, s.b, Object> g2Var = this.l;
                return g2Var == null ? this.k.size() : g2Var.n();
            }

            public u p0() {
                l2<u, u.b, Object> l2Var = this.r;
                if (l2Var != null) {
                    return (u) l2Var.f();
                }
                u uVar = this.q;
                return uVar == null ? u.N() : uVar;
            }

            public u.b q0() {
                this.a |= Defaults.RESPONSE_BODY_LIMIT;
                z();
                return (u.b) r0().e();
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.d.d(l.class, b.class);
            }

            public boolean s0() {
                return (this.a & 512) != 0;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.b = kVar.s();
                                    this.a |= 1;
                                    continue;
                                case TYPE_SINT64_VALUE:
                                    this.c = kVar.s();
                                    this.a |= 2;
                                    continue;
                                case 26:
                                    com.google.protobuf.j jVarS = kVar.s();
                                    O();
                                    this.d.w(jVarS);
                                    continue;
                                case 34:
                                    b bVar = (b) kVar.B(b.o, zVar);
                                    g2<b, b.C0012b, Object> g2Var = this.h;
                                    if (g2Var == null) {
                                        R();
                                        this.g.add(bVar);
                                    } else {
                                        g2Var.f(bVar);
                                        continue;
                                    }
                                    break;
                                case 42:
                                    d dVar = (d) kVar.B(d.j, zVar);
                                    g2<d, d.b, Object> g2Var2 = this.j;
                                    if (g2Var2 == null) {
                                        P();
                                        this.i.add(dVar);
                                    } else {
                                        g2Var2.f(dVar);
                                        continue;
                                    }
                                    break;
                                case Defaults.STACK_TRACE_LIMIT /* 50 */:
                                    s sVar = (s) kVar.B(s.h, zVar);
                                    g2<s, s.b, Object> g2Var3 = this.l;
                                    if (g2Var3 == null) {
                                        T();
                                        this.k.add(sVar);
                                    } else {
                                        g2Var3.f(sVar);
                                        continue;
                                    }
                                    break;
                                case 58:
                                    j jVar = (j) kVar.B(j.p, zVar);
                                    g2<j, j.b, Object> g2Var4 = this.n;
                                    if (g2Var4 == null) {
                                        Q();
                                        this.m.add(jVar);
                                    } else {
                                        g2Var4.f(jVar);
                                        continue;
                                    }
                                    break;
                                case 66:
                                    kVar.C(i0().e(), zVar);
                                    this.a |= 512;
                                    continue;
                                case 74:
                                    kVar.C(r0().e(), zVar);
                                    this.a |= Defaults.RESPONSE_BODY_LIMIT;
                                    continue;
                                case 80:
                                    int iZ = kVar.z();
                                    S();
                                    this.e.addInt(iZ);
                                    continue;
                                case InMobileRootLogCallback.f2904420442 /* 82 */:
                                    int iQ = kVar.q(kVar.D());
                                    S();
                                    while (kVar.e() > 0) {
                                        this.e.addInt(kVar.z());
                                    }
                                    kVar.p(iQ);
                                    continue;
                                case 88:
                                    int iZ2 = kVar.z();
                                    U();
                                    this.f.addInt(iZ2);
                                    continue;
                                case 90:
                                    int iQ2 = kVar.q(kVar.D());
                                    U();
                                    while (kVar.e() > 0) {
                                        this.f.addInt(kVar.z());
                                    }
                                    kVar.p(iQ2);
                                    continue;
                                case 98:
                                    this.s = kVar.s();
                                    this.a |= 2048;
                                    continue;
                                case 112:
                                    int iU = kVar.u();
                                    if (c.forNumber(iU) == null) {
                                        x(14, iU);
                                    } else {
                                        this.t = iU;
                                        this.a |= AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
                                        continue;
                                    }
                                    break;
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

            public b v0(l lVar) {
                if (lVar == l.n0()) {
                    return this;
                }
                if (lVar.R0()) {
                    this.b = lVar.c;
                    this.a |= 1;
                    z();
                }
                if (lVar.U0()) {
                    this.c = lVar.d;
                    this.a |= 2;
                    z();
                }
                if (!lVar.e.isEmpty()) {
                    if (this.d.isEmpty()) {
                        this.d = lVar.e;
                        this.a |= 4;
                    } else {
                        O();
                        this.d.addAll(lVar.e);
                    }
                    z();
                }
                if (!lVar.f.isEmpty()) {
                    if (this.e.isEmpty()) {
                        m0.g gVar = lVar.f;
                        this.e = gVar;
                        gVar.n();
                        this.a |= 8;
                    } else {
                        S();
                        this.e.addAll(lVar.f);
                    }
                    z();
                }
                if (!lVar.g.isEmpty()) {
                    if (this.f.isEmpty()) {
                        m0.g gVar2 = lVar.g;
                        this.f = gVar2;
                        gVar2.n();
                        this.a |= 16;
                    } else {
                        U();
                        this.f.addAll(lVar.g);
                    }
                    z();
                }
                if (this.h == null) {
                    if (!lVar.h.isEmpty()) {
                        if (this.g.isEmpty()) {
                            this.g = lVar.h;
                            this.a &= -33;
                        } else {
                            R();
                            this.g.addAll(lVar.h);
                        }
                        z();
                    }
                } else if (!lVar.h.isEmpty()) {
                    if (this.h.u()) {
                        this.h.i();
                        this.h = null;
                        this.g = lVar.h;
                        this.a &= -33;
                        this.h = k0.alwaysUseFieldBuilders ? f0() : null;
                    } else {
                        this.h.b(lVar.h);
                    }
                }
                if (this.j == null) {
                    if (!lVar.i.isEmpty()) {
                        if (this.i.isEmpty()) {
                            this.i = lVar.i;
                            this.a &= -65;
                        } else {
                            P();
                            this.i.addAll(lVar.i);
                        }
                        z();
                    }
                } else if (!lVar.i.isEmpty()) {
                    if (this.j.u()) {
                        this.j.i();
                        this.j = null;
                        this.i = lVar.i;
                        this.a &= -65;
                        this.j = k0.alwaysUseFieldBuilders ? Y() : null;
                    } else {
                        this.j.b(lVar.i);
                    }
                }
                if (this.l == null) {
                    if (!lVar.j.isEmpty()) {
                        if (this.k.isEmpty()) {
                            this.k = lVar.j;
                            this.a &= -129;
                        } else {
                            T();
                            this.k.addAll(lVar.j);
                        }
                        z();
                    }
                } else if (!lVar.j.isEmpty()) {
                    if (this.l.u()) {
                        this.l.i();
                        this.l = null;
                        this.k = lVar.j;
                        this.a &= -129;
                        this.l = k0.alwaysUseFieldBuilders ? m0() : null;
                    } else {
                        this.l.b(lVar.j);
                    }
                }
                if (this.n == null) {
                    if (!lVar.k.isEmpty()) {
                        if (this.m.isEmpty()) {
                            this.m = lVar.k;
                            this.a &= -257;
                        } else {
                            Q();
                            this.m.addAll(lVar.k);
                        }
                        z();
                    }
                } else if (!lVar.k.isEmpty()) {
                    if (this.n.u()) {
                        this.n.i();
                        this.n = null;
                        this.m = lVar.k;
                        this.a &= -257;
                        this.n = k0.alwaysUseFieldBuilders ? b0() : null;
                    } else {
                        this.n.b(lVar.k);
                    }
                }
                if (lVar.T0()) {
                    x0(lVar.C0());
                }
                if (lVar.V0()) {
                    y0(lVar.L0());
                }
                if (lVar.W0()) {
                    this.s = lVar.n;
                    this.a |= 2048;
                    z();
                }
                if (lVar.Q0()) {
                    A0(lVar.s0());
                }
                mo354mergeUnknownFields(lVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof l) {
                    return v0((l) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            public b x0(m mVar) {
                m mVar2;
                l2<m, m.b, Object> l2Var = this.p;
                if (l2Var != null) {
                    l2Var.h(mVar);
                } else if ((this.a & 512) == 0 || (mVar2 = this.o) == null || mVar2 == m.G0()) {
                    this.o = mVar;
                } else {
                    h0().m0(mVar);
                }
                if (this.o != null) {
                    this.a |= 512;
                    z();
                }
                return this;
            }

            public b y0(u uVar) {
                u uVar2;
                l2<u, u.b, Object> l2Var = this.r;
                if (l2Var != null) {
                    l2Var.h(uVar);
                } else if ((this.a & Defaults.RESPONSE_BODY_LIMIT) == 0 || (uVar2 = this.q) == null || uVar2 == u.N()) {
                    this.q = uVar;
                } else {
                    q0().R(uVar);
                }
                if (this.q != null) {
                    this.a |= Defaults.RESPONSE_BODY_LIMIT;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            private b() {
                this.b = "";
                this.c = "";
                this.d = t0.g();
                this.e = k0.emptyIntList();
                this.f = k0.emptyIntList();
                List list = Collections.EMPTY_LIST;
                this.g = list;
                this.i = list;
                this.k = list;
                this.m = list;
                this.s = "";
                this.t = 0;
                t0();
            }

            private b(k0.c cVar) {
                super(cVar);
                this.b = "";
                this.c = "";
                this.d = t0.g();
                this.e = k0.emptyIntList();
                this.f = k0.emptyIntList();
                List list = Collections.EMPTY_LIST;
                this.g = list;
                this.i = list;
                this.k = list;
                this.m = list;
                this.s = "";
                this.t = 0;
                t0();
            }
        }

        private l(k0.b<?> bVar) {
            super(bVar);
            this.c = "";
            this.d = "";
            this.e = t0.g();
            this.f = k0.emptyIntList();
            this.g = k0.emptyIntList();
            this.n = "";
            this.o = 0;
            this.p = (byte) -1;
        }

        private l() {
            this.c = "";
            this.d = "";
            this.e = t0.g();
            this.f = k0.emptyIntList();
            this.g = k0.emptyIntList();
            this.n = "";
            this.o = 0;
            this.p = (byte) -1;
            this.c = "";
            this.d = "";
            this.e = t0.g();
            this.f = k0.emptyIntList();
            this.g = k0.emptyIntList();
            List list = Collections.EMPTY_LIST;
            this.h = list;
            this.i = list;
            this.j = list;
            this.k = list;
            this.n = "";
            this.o = 0;
        }
    }

    public static final class m extends k0.e<m> implements k0.f {
        private static final m A = new m();

        @Deprecated
        public static final y1<m> B = new a();
        private static final long serialVersionUID = 0;
        private int c;
        private volatile Object d;
        private volatile Object e;
        private boolean f;
        private boolean g;
        private boolean h;
        private int i;
        private volatile Object j;
        private boolean k;
        private boolean l;
        private boolean m;
        private boolean n;
        private boolean o;
        private boolean p;
        private volatile Object q;
        private volatile Object r;
        private volatile Object s;
        private volatile Object t;
        private volatile Object u;
        private volatile Object v;
        private volatile Object w;
        private i x;
        private List<v> y;
        private byte z;

        class a extends com.google.protobuf.c<m> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public m j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarJ1 = m.J1();
                try {
                    bVarJ1.mergeFrom(kVar, zVar);
                    return bVarJ1.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarJ1.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarJ1.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarJ1.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        public enum c implements m0.c {
            SPEED(1),
            CODE_SIZE(2),
            LITE_RUNTIME(3);

            public static final int CODE_SIZE_VALUE = 2;
            public static final int LITE_RUNTIME_VALUE = 3;
            public static final int SPEED_VALUE = 1;
            private final int value;
            private static final m0.d<c> internalValueMap = new a();
            private static final c[] VALUES = values();

            class a implements m0.d<c> {
                a() {
                }

                @Override // com.google.protobuf.m0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public c findValueByNumber(int i) {
                    return c.forNumber(i);
                }
            }

            c(int i) {
                this.value = i;
            }

            public static c forNumber(int i) {
                if (i == 1) {
                    return SPEED;
                }
                if (i == 2) {
                    return CODE_SIZE;
                }
                if (i != 3) {
                    return null;
                }
                return LITE_RUNTIME;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return m.getDescriptor().j().get(0);
            }

            public static m0.d<c> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.m0.c
            public final int getNumber() {
                return this.value;
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                return getDescriptor().j().get(ordinal());
            }

            @Deprecated
            public static c valueOf(int i) {
                return forNumber(i);
            }

            public static c valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        static /* synthetic */ int C0(m mVar, int i) {
            int i2 = i | mVar.c;
            mVar.c = i2;
            return i2;
        }

        public static m G0() {
            return A;
        }

        public static b J1() {
            return A.toBuilder();
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.C;
        }

        public boolean A1() {
            return (this.c & Streams.DEFAULT_BUFFER_SIZE) != 0;
        }

        public boolean B1() {
            return (this.c & Defaults.RESPONSE_BODY_LIMIT) != 0;
        }

        public boolean C1() {
            return (this.c & 262144) != 0;
        }

        public boolean D0() {
            return this.p;
        }

        public boolean D1() {
            return (this.c & 131072) != 0;
        }

        public boolean E0() {
            return this.k;
        }

        public String F0() {
            Object obj = this.r;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.r = strM;
            }
            return strM;
        }

        public boolean F1() {
            return (this.c & 512) != 0;
        }

        public boolean G1() {
            return (this.c & 524288) != 0;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
        public m getDefaultInstanceForType() {
            return A;
        }

        public boolean I0() {
            return this.o;
        }

        public boolean I1() {
            return (this.c & MessageValidator.MAX_MESSAGE_LEN) != 0;
        }

        public i J0() {
            i iVar = this.x;
            return iVar == null ? i.b0() : iVar;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: K1, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return J1();
        }

        public String L0() {
            Object obj = this.j;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.j = strM;
            }
            return strM;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: L1, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Deprecated
        public boolean M0() {
            return this.g;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: M1, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == A ? new b() : new b().m0(this);
        }

        public boolean N0() {
            return this.l;
        }

        public boolean O0() {
            return this.f;
        }

        public String Q0() {
            Object obj = this.e;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.e = strM;
            }
            return strM;
        }

        public String R0() {
            Object obj = this.d;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.d = strM;
            }
            return strM;
        }

        public boolean T0() {
            return this.h;
        }

        public String U0() {
            Object obj = this.q;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.q = strM;
            }
            return strM;
        }

        public c V0() {
            c cVarForNumber = c.forNumber(this.i);
            return cVarForNumber == null ? c.SPEED : cVarForNumber;
        }

        public String W0() {
            Object obj = this.t;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.t = strM;
            }
            return strM;
        }

        public boolean X0() {
            return this.n;
        }

        public String Y0() {
            Object obj = this.v;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.v = strM;
            }
            return strM;
        }

        public String Z0() {
            Object obj = this.u;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.u = strM;
            }
            return strM;
        }

        public boolean a1() {
            return this.m;
        }

        public String b1() {
            Object obj = this.w;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.w = strM;
            }
            return strM;
        }

        public String d1() {
            Object obj = this.s;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.s = strM;
            }
            return strM;
        }

        public v e1(int i) {
            return this.y.get(i);
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof m)) {
                return super.equals(obj);
            }
            m mVar = (m) obj;
            if (w1() != mVar.w1()) {
                return false;
            }
            if ((w1() && !R0().equals(mVar.R0())) || u1() != mVar.u1()) {
                return false;
            }
            if ((u1() && !Q0().equals(mVar.Q0())) || s1() != mVar.s1()) {
                return false;
            }
            if ((s1() && O0() != mVar.O0()) || q1() != mVar.q1()) {
                return false;
            }
            if ((q1() && M0() != mVar.M0()) || x1() != mVar.x1()) {
                return false;
            }
            if ((x1() && T0() != mVar.T0()) || z1() != mVar.z1()) {
                return false;
            }
            if ((z1() && this.i != mVar.i) || o1() != mVar.o1()) {
                return false;
            }
            if ((o1() && !L0().equals(mVar.L0())) || i1() != mVar.i1()) {
                return false;
            }
            if ((i1() && E0() != mVar.E0()) || r1() != mVar.r1()) {
                return false;
            }
            if ((r1() && N0() != mVar.N0()) || F1() != mVar.F1()) {
                return false;
            }
            if ((F1() && a1() != mVar.a1()) || B1() != mVar.B1()) {
                return false;
            }
            if ((B1() && X0() != mVar.X0()) || k1() != mVar.k1()) {
                return false;
            }
            if ((k1() && I0() != mVar.I0()) || h1() != mVar.h1()) {
                return false;
            }
            if ((h1() && D0() != mVar.D0()) || y1() != mVar.y1()) {
                return false;
            }
            if ((y1() && !U0().equals(mVar.U0())) || j1() != mVar.j1()) {
                return false;
            }
            if ((j1() && !F0().equals(mVar.F0())) || I1() != mVar.I1()) {
                return false;
            }
            if ((I1() && !d1().equals(mVar.d1())) || A1() != mVar.A1()) {
                return false;
            }
            if ((A1() && !W0().equals(mVar.W0())) || D1() != mVar.D1()) {
                return false;
            }
            if ((D1() && !Z0().equals(mVar.Z0())) || C1() != mVar.C1()) {
                return false;
            }
            if ((C1() && !Y0().equals(mVar.Y0())) || G1() != mVar.G1()) {
                return false;
            }
            if ((!G1() || b1().equals(mVar.b1())) && l1() == mVar.l1()) {
                return (!l1() || J0().equals(mVar.J0())) && g1().equals(mVar.g1()) && getUnknownFields().equals(mVar.getUnknownFields()) && O().equals(mVar.O());
            }
            return false;
        }

        public int f1() {
            return this.y.size();
        }

        public List<v> g1() {
            return this.y;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<m> getParserForType() {
            return B;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.c & 1) != 0 ? k0.l(1, this.d) : 0;
            if ((this.c & 2) != 0) {
                iL += k0.l(8, this.e);
            }
            if ((this.c & 32) != 0) {
                iL += com.google.protobuf.m.l(9, this.i);
            }
            if ((this.c & 4) != 0) {
                iL += com.google.protobuf.m.e(10, this.f);
            }
            if ((this.c & 64) != 0) {
                iL += k0.l(11, this.j);
            }
            if ((this.c & Gestures.TYPE_LONG_PRESS) != 0) {
                iL += com.google.protobuf.m.e(16, this.k);
            }
            if ((this.c & 256) != 0) {
                iL += com.google.protobuf.m.e(17, this.l);
            }
            if ((this.c & 512) != 0) {
                iL += com.google.protobuf.m.e(18, this.m);
            }
            if ((this.c & 8) != 0) {
                iL += com.google.protobuf.m.e(20, this.g);
            }
            if ((this.c & 2048) != 0) {
                iL += com.google.protobuf.m.e(23, this.o);
            }
            if ((this.c & 16) != 0) {
                iL += com.google.protobuf.m.e(27, this.h);
            }
            if ((this.c & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
                iL += com.google.protobuf.m.e(31, this.p);
            }
            if ((this.c & 8192) != 0) {
                iL += k0.l(36, this.q);
            }
            if ((this.c & 16384) != 0) {
                iL += k0.l(37, this.r);
            }
            if ((this.c & MessageValidator.MAX_MESSAGE_LEN) != 0) {
                iL += k0.l(39, this.s);
            }
            if ((this.c & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                iL += k0.l(40, this.t);
            }
            if ((this.c & 131072) != 0) {
                iL += k0.l(41, this.u);
            }
            if ((this.c & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                iL += com.google.protobuf.m.e(42, this.n);
            }
            if ((this.c & 262144) != 0) {
                iL += k0.l(44, this.v);
            }
            if ((this.c & 524288) != 0) {
                iL += k0.l(45, this.w);
            }
            if ((this.c & 1048576) != 0) {
                iL += com.google.protobuf.m.G(50, J0());
            }
            for (int i2 = 0; i2 < this.y.size(); i2++) {
                iL += com.google.protobuf.m.G(c.EDITION_PROTO3_VALUE, this.y.get(i2));
            }
            int iN = iL + N() + getUnknownFields().getSerializedSize();
            this.memoizedSize = iN;
            return iN;
        }

        public boolean h1() {
            return (this.c & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (w1()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + R0().hashCode();
            }
            if (u1()) {
                iHashCode = (((iHashCode * 37) + 8) * 53) + Q0().hashCode();
            }
            if (s1()) {
                iHashCode = (((iHashCode * 37) + 10) * 53) + m0.c(O0());
            }
            if (q1()) {
                iHashCode = (((iHashCode * 37) + 20) * 53) + m0.c(M0());
            }
            if (x1()) {
                iHashCode = (((iHashCode * 37) + 27) * 53) + m0.c(T0());
            }
            if (z1()) {
                iHashCode = (((iHashCode * 37) + 9) * 53) + this.i;
            }
            if (o1()) {
                iHashCode = (((iHashCode * 37) + 11) * 53) + L0().hashCode();
            }
            if (i1()) {
                iHashCode = (((iHashCode * 37) + 16) * 53) + m0.c(E0());
            }
            if (r1()) {
                iHashCode = (((iHashCode * 37) + 17) * 53) + m0.c(N0());
            }
            if (F1()) {
                iHashCode = (((iHashCode * 37) + 18) * 53) + m0.c(a1());
            }
            if (B1()) {
                iHashCode = (((iHashCode * 37) + 42) * 53) + m0.c(X0());
            }
            if (k1()) {
                iHashCode = (((iHashCode * 37) + 23) * 53) + m0.c(I0());
            }
            if (h1()) {
                iHashCode = (((iHashCode * 37) + 31) * 53) + m0.c(D0());
            }
            if (y1()) {
                iHashCode = (((iHashCode * 37) + 36) * 53) + U0().hashCode();
            }
            if (j1()) {
                iHashCode = (((iHashCode * 37) + 37) * 53) + F0().hashCode();
            }
            if (I1()) {
                iHashCode = (((iHashCode * 37) + 39) * 53) + d1().hashCode();
            }
            if (A1()) {
                iHashCode = (((iHashCode * 37) + 40) * 53) + W0().hashCode();
            }
            if (D1()) {
                iHashCode = (((iHashCode * 37) + 41) * 53) + Z0().hashCode();
            }
            if (C1()) {
                iHashCode = (((iHashCode * 37) + 44) * 53) + Y0().hashCode();
            }
            if (G1()) {
                iHashCode = (((iHashCode * 37) + 45) * 53) + b1().hashCode();
            }
            if (l1()) {
                iHashCode = (((iHashCode * 37) + 50) * 53) + J0().hashCode();
            }
            if (f1() > 0) {
                iHashCode = (((iHashCode * 37) + c.EDITION_PROTO3_VALUE) * 53) + g1().hashCode();
            }
            int iE = (com.google.protobuf.a.e(iHashCode, O()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iE;
            return iE;
        }

        public boolean i1() {
            return (this.c & Gestures.TYPE_LONG_PRESS) != 0;
        }

        @Override // com.google.protobuf.k0.e, com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.z;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            if (l1() && !J0().isInitialized()) {
                this.z = (byte) 0;
                return false;
            }
            for (int i = 0; i < f1(); i++) {
                if (!e1(i).isInitialized()) {
                    this.z = (byte) 0;
                    return false;
                }
            }
            if (M()) {
                this.z = (byte) 1;
                return true;
            }
            this.z = (byte) 0;
            return false;
        }

        public boolean j1() {
            return (this.c & 16384) != 0;
        }

        public boolean k1() {
            return (this.c & 2048) != 0;
        }

        public boolean l1() {
            return (this.c & 1048576) != 0;
        }

        public boolean o1() {
            return (this.c & 64) != 0;
        }

        @Deprecated
        public boolean q1() {
            return (this.c & 8) != 0;
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.D.d(m.class, b.class);
        }

        public boolean r1() {
            return (this.c & 256) != 0;
        }

        public boolean s1() {
            return (this.c & 4) != 0;
        }

        public boolean u1() {
            return (this.c & 2) != 0;
        }

        public boolean w1() {
            return (this.c & 1) != 0;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            k0.e<MessageT>.a aVarR = R();
            if ((this.c & 1) != 0) {
                k0.J(mVar, 1, this.d);
            }
            if ((this.c & 2) != 0) {
                k0.J(mVar, 8, this.e);
            }
            if ((this.c & 32) != 0) {
                mVar.t0(9, this.i);
            }
            if ((this.c & 4) != 0) {
                mVar.l0(10, this.f);
            }
            if ((this.c & 64) != 0) {
                k0.J(mVar, 11, this.j);
            }
            if ((this.c & Gestures.TYPE_LONG_PRESS) != 0) {
                mVar.l0(16, this.k);
            }
            if ((this.c & 256) != 0) {
                mVar.l0(17, this.l);
            }
            if ((this.c & 512) != 0) {
                mVar.l0(18, this.m);
            }
            if ((this.c & 8) != 0) {
                mVar.l0(20, this.g);
            }
            if ((this.c & 2048) != 0) {
                mVar.l0(23, this.o);
            }
            if ((this.c & 16) != 0) {
                mVar.l0(27, this.h);
            }
            if ((this.c & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
                mVar.l0(31, this.p);
            }
            if ((this.c & 8192) != 0) {
                k0.J(mVar, 36, this.q);
            }
            if ((this.c & 16384) != 0) {
                k0.J(mVar, 37, this.r);
            }
            if ((this.c & MessageValidator.MAX_MESSAGE_LEN) != 0) {
                k0.J(mVar, 39, this.s);
            }
            if ((this.c & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                k0.J(mVar, 40, this.t);
            }
            if ((this.c & 131072) != 0) {
                k0.J(mVar, 41, this.u);
            }
            if ((this.c & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                mVar.l0(42, this.n);
            }
            if ((this.c & 262144) != 0) {
                k0.J(mVar, 44, this.v);
            }
            if ((this.c & 524288) != 0) {
                k0.J(mVar, 45, this.w);
            }
            if ((this.c & 1048576) != 0) {
                mVar.J0(50, J0());
            }
            for (int i = 0; i < this.y.size(); i++) {
                mVar.J0(c.EDITION_PROTO3_VALUE, this.y.get(i));
            }
            aVarR.a(536870912, mVar);
            getUnknownFields().writeTo(mVar);
        }

        public boolean x1() {
            return (this.c & 16) != 0;
        }

        public boolean y1() {
            return (this.c & 8192) != 0;
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new m();
        }

        public boolean z1() {
            return (this.c & 32) != 0;
        }

        public static final class b extends k0.d<m, b> implements k0.f {
            private int b;
            private Object c;
            private Object d;
            private boolean e;
            private boolean f;
            private boolean g;
            private int h;
            private Object i;
            private boolean j;
            private boolean k;
            private boolean l;
            private boolean m;
            private boolean n;
            private boolean o;
            private Object p;
            private Object q;
            private Object r;
            private Object s;
            private Object t;
            private Object u;
            private Object v;
            private i w;
            private l2<i, i.b, Object> x;
            private List<v> y;
            private g2<v, v.b, Object> z;

            private void S(m mVar) {
                int i;
                int i2 = this.b;
                if ((i2 & 1) != 0) {
                    mVar.d = this.c;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 2) != 0) {
                    mVar.e = this.d;
                    i |= 2;
                }
                if ((i2 & 4) != 0) {
                    mVar.f = this.e;
                    i |= 4;
                }
                if ((i2 & 8) != 0) {
                    mVar.g = this.f;
                    i |= 8;
                }
                if ((i2 & 16) != 0) {
                    mVar.h = this.g;
                    i |= 16;
                }
                if ((i2 & 32) != 0) {
                    mVar.i = this.h;
                    i |= 32;
                }
                if ((i2 & 64) != 0) {
                    mVar.j = this.i;
                    i |= 64;
                }
                if ((i2 & Gestures.TYPE_LONG_PRESS) != 0) {
                    mVar.k = this.j;
                    i |= Gestures.TYPE_LONG_PRESS;
                }
                if ((i2 & 256) != 0) {
                    mVar.l = this.k;
                    i |= 256;
                }
                if ((i2 & 512) != 0) {
                    mVar.m = this.l;
                    i |= 512;
                }
                if ((i2 & Defaults.RESPONSE_BODY_LIMIT) != 0) {
                    mVar.n = this.m;
                    i |= Defaults.RESPONSE_BODY_LIMIT;
                }
                if ((i2 & 2048) != 0) {
                    mVar.o = this.n;
                    i |= 2048;
                }
                if ((i2 & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0) {
                    mVar.p = this.o;
                    i |= AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
                }
                if ((i2 & 8192) != 0) {
                    mVar.q = this.p;
                    i |= 8192;
                }
                if ((i2 & 16384) != 0) {
                    mVar.r = this.q;
                    i |= 16384;
                }
                if ((i2 & MessageValidator.MAX_MESSAGE_LEN) != 0) {
                    mVar.s = this.r;
                    i |= MessageValidator.MAX_MESSAGE_LEN;
                }
                if ((i2 & Streams.DEFAULT_BUFFER_SIZE) != 0) {
                    mVar.t = this.s;
                    i |= Streams.DEFAULT_BUFFER_SIZE;
                }
                if ((i2 & 131072) != 0) {
                    mVar.u = this.t;
                    i |= 131072;
                }
                if ((i2 & 262144) != 0) {
                    mVar.v = this.u;
                    i |= 262144;
                }
                if ((i2 & 524288) != 0) {
                    mVar.w = this.v;
                    i |= 524288;
                }
                if ((i2 & 1048576) != 0) {
                    l2<i, i.b, Object> l2Var = this.x;
                    mVar.x = l2Var == null ? this.w : (i) l2Var.b();
                    i |= 1048576;
                }
                m.C0(mVar, i);
            }

            private void T(m mVar) {
                g2<v, v.b, Object> g2Var = this.z;
                if (g2Var != null) {
                    mVar.y = g2Var.g();
                    return;
                }
                if ((this.b & 2097152) != 0) {
                    this.y = Collections.unmodifiableList(this.y);
                    this.b &= -2097153;
                }
                mVar.y = this.y;
            }

            private void Y() {
                if ((this.b & 2097152) == 0) {
                    this.y = new ArrayList(this.y);
                    this.b |= 2097152;
                }
            }

            private l2<i, i.b, Object> d0() {
                if (this.x == null) {
                    this.x = new l2<>(a0(), p(), w());
                    this.w = null;
                }
                return this.x;
            }

            private g2<v, v.b, Object> g0() {
                if (this.z == null) {
                    this.z = new g2<>(this.y, (this.b & 2097152) != 0, p(), w());
                    this.y = null;
                }
                return this.z;
            }

            private void i0() {
                if (k0.alwaysUseFieldBuilders) {
                    d0();
                    g0();
                }
            }

            public b A0(boolean z) {
                this.m = z;
                this.b |= Defaults.RESPONSE_BODY_LIMIT;
                z();
                return this;
            }

            public b B0(boolean z) {
                this.l = z;
                this.b |= 512;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b
            /* JADX INFO: renamed from: C0, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: D0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
            public m build() {
                m mVarBuildPartial = buildPartial();
                if (mVarBuildPartial.isInitialized()) {
                    return mVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(mVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public m buildPartial() {
                m mVar = new m(this);
                T(mVar);
                if (this.b != 0) {
                    S(mVar);
                }
                y();
                return mVar;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.b = 0;
                this.c = "";
                this.d = "";
                this.e = false;
                this.f = false;
                this.g = false;
                this.h = 1;
                this.i = "";
                this.j = false;
                this.k = false;
                this.l = false;
                this.m = false;
                this.n = false;
                this.o = true;
                this.p = "";
                this.q = "";
                this.r = "";
                this.s = "";
                this.t = "";
                this.u = "";
                this.v = "";
                this.w = null;
                l2<i, i.b, Object> l2Var = this.x;
                if (l2Var != null) {
                    l2Var.d();
                    this.x = null;
                }
                g2<v, v.b, Object> g2Var = this.z;
                if (g2Var == null) {
                    this.y = Collections.EMPTY_LIST;
                } else {
                    this.y = null;
                    g2Var.h();
                }
                this.b &= -2097153;
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public m getDefaultInstanceForType() {
                return m.G0();
            }

            public i a0() {
                l2<i, i.b, Object> l2Var = this.x;
                if (l2Var != null) {
                    return (i) l2Var.f();
                }
                i iVar = this.w;
                return iVar == null ? i.b0() : iVar;
            }

            public i.b b0() {
                this.b |= 1048576;
                z();
                return (i.b) d0().e();
            }

            public v e0(int i) {
                g2<v, v.b, Object> g2Var = this.z;
                return g2Var == null ? this.y.get(i) : (v) g2Var.o(i);
            }

            public int f0() {
                g2<v, v.b, Object> g2Var = this.z;
                return g2Var == null ? this.y.size() : g2Var.n();
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.C;
            }

            public boolean h0() {
                return (this.b & 1048576) != 0;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                if (h0() && !a0().isInitialized()) {
                    return false;
                }
                for (int i = 0; i < f0(); i++) {
                    if (!e0(i).isInitialized()) {
                        return false;
                    }
                }
                return K();
            }

            public b j0(i iVar) {
                i iVar2;
                l2<i, i.b, Object> l2Var = this.x;
                if (l2Var != null) {
                    l2Var.h(iVar);
                } else if ((this.b & 1048576) == 0 || (iVar2 = this.w) == null || iVar2 == i.b0()) {
                    this.w = iVar;
                } else {
                    b0().Z(iVar);
                }
                if (this.w != null) {
                    this.b |= 1048576;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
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
                                    this.c = kVar.s();
                                    this.b |= 1;
                                    continue;
                                case 66:
                                    this.d = kVar.s();
                                    this.b |= 2;
                                    continue;
                                case 72:
                                    int iU = kVar.u();
                                    if (c.forNumber(iU) == null) {
                                        x(9, iU);
                                    } else {
                                        this.h = iU;
                                        this.b |= 32;
                                        continue;
                                    }
                                    break;
                                case 80:
                                    this.e = kVar.r();
                                    this.b |= 4;
                                    continue;
                                case 90:
                                    this.i = kVar.s();
                                    this.b |= 64;
                                    continue;
                                case Gestures.TYPE_LONG_PRESS /* 128 */:
                                    this.j = kVar.r();
                                    this.b |= Gestures.TYPE_LONG_PRESS;
                                    continue;
                                case 136:
                                    this.k = kVar.r();
                                    this.b |= 256;
                                    continue;
                                case 144:
                                    this.l = kVar.r();
                                    this.b |= 512;
                                    continue;
                                case 160:
                                    this.f = kVar.r();
                                    this.b |= 8;
                                    continue;
                                case 184:
                                    this.n = kVar.r();
                                    this.b |= 2048;
                                    continue;
                                case 216:
                                    this.g = kVar.r();
                                    this.b |= 16;
                                    continue;
                                case 248:
                                    this.o = kVar.r();
                                    this.b |= AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
                                    continue;
                                case 290:
                                    this.p = kVar.s();
                                    this.b |= 8192;
                                    continue;
                                case 298:
                                    this.q = kVar.s();
                                    this.b |= 16384;
                                    continue;
                                case 314:
                                    this.r = kVar.s();
                                    this.b |= MessageValidator.MAX_MESSAGE_LEN;
                                    continue;
                                case 322:
                                    this.s = kVar.s();
                                    this.b |= Streams.DEFAULT_BUFFER_SIZE;
                                    continue;
                                case 330:
                                    this.t = kVar.s();
                                    this.b |= 131072;
                                    continue;
                                case 336:
                                    this.m = kVar.r();
                                    this.b |= Defaults.RESPONSE_BODY_LIMIT;
                                    continue;
                                case 354:
                                    this.u = kVar.s();
                                    this.b |= 262144;
                                    continue;
                                case 362:
                                    this.v = kVar.s();
                                    this.b |= 524288;
                                    continue;
                                case 402:
                                    kVar.C(d0().e(), zVar);
                                    this.b |= 1048576;
                                    continue;
                                case 7994:
                                    v vVar = (v) kVar.B(v.l, zVar);
                                    g2<v, v.b, Object> g2Var = this.z;
                                    if (g2Var == null) {
                                        Y();
                                        this.y.add(vVar);
                                    } else {
                                        g2Var.f(vVar);
                                        continue;
                                    }
                                    break;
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

            public b m0(m mVar) {
                if (mVar == m.G0()) {
                    return this;
                }
                if (mVar.w1()) {
                    this.c = mVar.d;
                    this.b |= 1;
                    z();
                }
                if (mVar.u1()) {
                    this.d = mVar.e;
                    this.b |= 2;
                    z();
                }
                if (mVar.s1()) {
                    x0(mVar.O0());
                }
                if (mVar.q1()) {
                    v0(mVar.M0());
                }
                if (mVar.x1()) {
                    y0(mVar.T0());
                }
                if (mVar.z1()) {
                    z0(mVar.V0());
                }
                if (mVar.o1()) {
                    this.i = mVar.j;
                    this.b |= 64;
                    z();
                }
                if (mVar.i1()) {
                    s0(mVar.E0());
                }
                if (mVar.r1()) {
                    w0(mVar.N0());
                }
                if (mVar.F1()) {
                    B0(mVar.a1());
                }
                if (mVar.B1()) {
                    A0(mVar.X0());
                }
                if (mVar.k1()) {
                    t0(mVar.I0());
                }
                if (mVar.h1()) {
                    r0(mVar.D0());
                }
                if (mVar.y1()) {
                    this.p = mVar.q;
                    this.b |= 8192;
                    z();
                }
                if (mVar.j1()) {
                    this.q = mVar.r;
                    this.b |= 16384;
                    z();
                }
                if (mVar.I1()) {
                    this.r = mVar.s;
                    this.b |= MessageValidator.MAX_MESSAGE_LEN;
                    z();
                }
                if (mVar.A1()) {
                    this.s = mVar.t;
                    this.b |= Streams.DEFAULT_BUFFER_SIZE;
                    z();
                }
                if (mVar.D1()) {
                    this.t = mVar.u;
                    this.b |= 131072;
                    z();
                }
                if (mVar.C1()) {
                    this.u = mVar.v;
                    this.b |= 262144;
                    z();
                }
                if (mVar.G1()) {
                    this.v = mVar.w;
                    this.b |= 524288;
                    z();
                }
                if (mVar.l1()) {
                    j0(mVar.J0());
                }
                if (this.z == null) {
                    if (!mVar.y.isEmpty()) {
                        if (this.y.isEmpty()) {
                            this.y = mVar.y;
                            this.b &= -2097153;
                        } else {
                            Y();
                            this.y.addAll(mVar.y);
                        }
                        z();
                    }
                } else if (!mVar.y.isEmpty()) {
                    if (this.z.u()) {
                        this.z.i();
                        this.z = null;
                        this.y = mVar.y;
                        this.b = (-2097153) & this.b;
                        this.z = k0.alwaysUseFieldBuilders ? g0() : null;
                    } else {
                        this.z.b(mVar.y);
                    }
                }
                L(mVar);
                mo354mergeUnknownFields(mVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof m) {
                    return m0((m) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.D.d(m.class, b.class);
            }

            public b r0(boolean z) {
                this.o = z;
                this.b |= AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH;
                z();
                return this;
            }

            public b s0(boolean z) {
                this.j = z;
                this.b |= Gestures.TYPE_LONG_PRESS;
                z();
                return this;
            }

            public b t0(boolean z) {
                this.n = z;
                this.b |= 2048;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Deprecated
            public b v0(boolean z) {
                this.f = z;
                this.b |= 8;
                z();
                return this;
            }

            public b w0(boolean z) {
                this.k = z;
                this.b |= 256;
                z();
                return this;
            }

            public b x0(boolean z) {
                this.e = z;
                this.b |= 4;
                z();
                return this;
            }

            public b y0(boolean z) {
                this.g = z;
                this.b |= 16;
                z();
                return this;
            }

            public b z0(c cVar) {
                cVar.getClass();
                this.b |= 32;
                this.h = cVar.getNumber();
                z();
                return this;
            }

            private b() {
                this.c = "";
                this.d = "";
                this.h = 1;
                this.i = "";
                this.o = true;
                this.p = "";
                this.q = "";
                this.r = "";
                this.s = "";
                this.t = "";
                this.u = "";
                this.v = "";
                this.y = Collections.EMPTY_LIST;
                i0();
            }

            private b(k0.c cVar) {
                super(cVar);
                this.c = "";
                this.d = "";
                this.h = 1;
                this.i = "";
                this.o = true;
                this.p = "";
                this.q = "";
                this.r = "";
                this.s = "";
                this.t = "";
                this.u = "";
                this.v = "";
                this.y = Collections.EMPTY_LIST;
                i0();
            }
        }

        private m(k0.d<m, ?> dVar) {
            super(dVar);
            this.d = "";
            this.e = "";
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = 1;
            this.j = "";
            this.k = false;
            this.l = false;
            this.m = false;
            this.n = false;
            this.o = false;
            this.p = true;
            this.q = "";
            this.r = "";
            this.s = "";
            this.t = "";
            this.u = "";
            this.v = "";
            this.w = "";
            this.z = (byte) -1;
        }

        private m() {
            this.d = "";
            this.e = "";
            this.f = false;
            this.g = false;
            this.h = false;
            this.i = 1;
            this.j = "";
            this.k = false;
            this.l = false;
            this.m = false;
            this.n = false;
            this.o = false;
            this.p = true;
            this.q = "";
            this.r = "";
            this.s = "";
            this.t = "";
            this.u = "";
            this.v = "";
            this.w = "";
            this.z = (byte) -1;
            this.d = "";
            this.e = "";
            this.i = 1;
            this.j = "";
            this.p = true;
            this.q = "";
            this.r = "";
            this.s = "";
            this.t = "";
            this.u = "";
            this.v = "";
            this.w = "";
            this.y = Collections.EMPTY_LIST;
        }
    }

    public static final class n extends k0.e<n> implements k0.f {
        private static final n l = new n();

        @Deprecated
        public static final y1<n> m = new a();
        private static final long serialVersionUID = 0;
        private int c;
        private boolean d;
        private boolean e;
        private boolean f;
        private boolean g;
        private boolean h;
        private i i;
        private List<v> j;
        private byte k;

        class a extends com.google.protobuf.c<n> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public n j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarV0 = n.v0();
                try {
                    bVarV0.mergeFrom(kVar, zVar);
                    return bVarV0.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarV0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarV0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarV0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        static /* synthetic */ int c0(n nVar, int i) {
            int i2 = i | nVar.c;
            nVar.c = i2;
            return i2;
        }

        public static n e0() {
            return l;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.E;
        }

        public static b v0() {
            return l.toBuilder();
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof n)) {
                return super.equals(obj);
            }
            n nVar = (n) obj;
            if (t0() != nVar.t0()) {
                return false;
            }
            if ((t0() && k0() != nVar.k0()) || u0() != nVar.u0()) {
                return false;
            }
            if ((u0() && l0() != nVar.l0()) || p0() != nVar.p0()) {
                return false;
            }
            if ((p0() && g0() != nVar.g0()) || s0() != nVar.s0()) {
                return false;
            }
            if ((s0() && j0() != nVar.j0()) || q0() != nVar.q0()) {
                return false;
            }
            if ((!q0() || h0() == nVar.h0()) && r0() == nVar.r0()) {
                return (!r0() || i0().equals(nVar.i0())) && o0().equals(nVar.o0()) && getUnknownFields().equals(nVar.getUnknownFields()) && O().equals(nVar.O());
            }
            return false;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
        public n getDefaultInstanceForType() {
            return l;
        }

        public boolean g0() {
            return this.f;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<n> getParserForType() {
            return m;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iE = (this.c & 1) != 0 ? com.google.protobuf.m.e(1, this.d) : 0;
            if ((this.c & 2) != 0) {
                iE += com.google.protobuf.m.e(2, this.e);
            }
            if ((this.c & 4) != 0) {
                iE += com.google.protobuf.m.e(3, this.f);
            }
            if ((this.c & 8) != 0) {
                iE += com.google.protobuf.m.e(7, this.g);
            }
            if ((this.c & 16) != 0) {
                iE += com.google.protobuf.m.e(11, this.h);
            }
            if ((this.c & 32) != 0) {
                iE += com.google.protobuf.m.G(12, i0());
            }
            for (int i2 = 0; i2 < this.j.size(); i2++) {
                iE += com.google.protobuf.m.G(c.EDITION_PROTO3_VALUE, this.j.get(i2));
            }
            int iN = iE + N() + getUnknownFields().getSerializedSize();
            this.memoizedSize = iN;
            return iN;
        }

        @Deprecated
        public boolean h0() {
            return this.h;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (t0()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + m0.c(k0());
            }
            if (u0()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + m0.c(l0());
            }
            if (p0()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + m0.c(g0());
            }
            if (s0()) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + m0.c(j0());
            }
            if (q0()) {
                iHashCode = (((iHashCode * 37) + 11) * 53) + m0.c(h0());
            }
            if (r0()) {
                iHashCode = (((iHashCode * 37) + 12) * 53) + i0().hashCode();
            }
            if (n0() > 0) {
                iHashCode = (((iHashCode * 37) + c.EDITION_PROTO3_VALUE) * 53) + o0().hashCode();
            }
            int iE = (com.google.protobuf.a.e(iHashCode, O()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iE;
            return iE;
        }

        public i i0() {
            i iVar = this.i;
            return iVar == null ? i.b0() : iVar;
        }

        @Override // com.google.protobuf.k0.e, com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.k;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            if (r0() && !i0().isInitialized()) {
                this.k = (byte) 0;
                return false;
            }
            for (int i = 0; i < n0(); i++) {
                if (!m0(i).isInitialized()) {
                    this.k = (byte) 0;
                    return false;
                }
            }
            if (M()) {
                this.k = (byte) 1;
                return true;
            }
            this.k = (byte) 0;
            return false;
        }

        public boolean j0() {
            return this.g;
        }

        public boolean k0() {
            return this.d;
        }

        public boolean l0() {
            return this.e;
        }

        public v m0(int i) {
            return this.j.get(i);
        }

        public int n0() {
            return this.j.size();
        }

        public List<v> o0() {
            return this.j;
        }

        public boolean p0() {
            return (this.c & 4) != 0;
        }

        @Deprecated
        public boolean q0() {
            return (this.c & 16) != 0;
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.F.d(n.class, b.class);
        }

        public boolean r0() {
            return (this.c & 32) != 0;
        }

        public boolean s0() {
            return (this.c & 8) != 0;
        }

        public boolean t0() {
            return (this.c & 1) != 0;
        }

        public boolean u0() {
            return (this.c & 2) != 0;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return v0();
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            k0.e<MessageT>.a aVarR = R();
            if ((this.c & 1) != 0) {
                mVar.l0(1, this.d);
            }
            if ((this.c & 2) != 0) {
                mVar.l0(2, this.e);
            }
            if ((this.c & 4) != 0) {
                mVar.l0(3, this.f);
            }
            if ((this.c & 8) != 0) {
                mVar.l0(7, this.g);
            }
            if ((this.c & 16) != 0) {
                mVar.l0(11, this.h);
            }
            if ((this.c & 32) != 0) {
                mVar.J0(12, i0());
            }
            for (int i = 0; i < this.j.size(); i++) {
                mVar.J0(c.EDITION_PROTO3_VALUE, this.j.get(i));
            }
            aVarR.a(536870912, mVar);
            getUnknownFields().writeTo(mVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == l ? new b() : new b().m0(this);
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new n();
        }

        public static final class b extends k0.d<n, b> implements k0.f {
            private int b;
            private boolean c;
            private boolean d;
            private boolean e;
            private boolean f;
            private boolean g;
            private i h;
            private l2<i, i.b, Object> i;
            private List<v> j;
            private g2<v, v.b, Object> k;

            private void S(n nVar) {
                int i;
                int i2 = this.b;
                if ((i2 & 1) != 0) {
                    nVar.d = this.c;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 2) != 0) {
                    nVar.e = this.d;
                    i |= 2;
                }
                if ((i2 & 4) != 0) {
                    nVar.f = this.e;
                    i |= 4;
                }
                if ((i2 & 8) != 0) {
                    nVar.g = this.f;
                    i |= 8;
                }
                if ((i2 & 16) != 0) {
                    nVar.h = this.g;
                    i |= 16;
                }
                if ((i2 & 32) != 0) {
                    l2<i, i.b, Object> l2Var = this.i;
                    nVar.i = l2Var == null ? this.h : (i) l2Var.b();
                    i |= 32;
                }
                n.c0(nVar, i);
            }

            private void T(n nVar) {
                g2<v, v.b, Object> g2Var = this.k;
                if (g2Var != null) {
                    nVar.j = g2Var.g();
                    return;
                }
                if ((this.b & 64) != 0) {
                    this.j = Collections.unmodifiableList(this.j);
                    this.b &= -65;
                }
                nVar.j = this.j;
            }

            private void Y() {
                if ((this.b & 64) == 0) {
                    this.j = new ArrayList(this.j);
                    this.b |= 64;
                }
            }

            private l2<i, i.b, Object> d0() {
                if (this.i == null) {
                    this.i = new l2<>(a0(), p(), w());
                    this.h = null;
                }
                return this.i;
            }

            private g2<v, v.b, Object> g0() {
                if (this.k == null) {
                    this.k = new g2<>(this.j, (this.b & 64) != 0, p(), w());
                    this.j = null;
                }
                return this.k;
            }

            private void i0() {
                if (k0.alwaysUseFieldBuilders) {
                    d0();
                    g0();
                }
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
            public n build() {
                n nVarBuildPartial = buildPartial();
                if (nVarBuildPartial.isInitialized()) {
                    return nVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(nVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public n buildPartial() {
                n nVar = new n(this);
                T(nVar);
                if (this.b != 0) {
                    S(nVar);
                }
                y();
                return nVar;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.b = 0;
                this.c = false;
                this.d = false;
                this.e = false;
                this.f = false;
                this.g = false;
                this.h = null;
                l2<i, i.b, Object> l2Var = this.i;
                if (l2Var != null) {
                    l2Var.d();
                    this.i = null;
                }
                g2<v, v.b, Object> g2Var = this.k;
                if (g2Var == null) {
                    this.j = Collections.EMPTY_LIST;
                } else {
                    this.j = null;
                    g2Var.h();
                }
                this.b &= -65;
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public n getDefaultInstanceForType() {
                return n.e0();
            }

            public i a0() {
                l2<i, i.b, Object> l2Var = this.i;
                if (l2Var != null) {
                    return (i) l2Var.f();
                }
                i iVar = this.h;
                return iVar == null ? i.b0() : iVar;
            }

            public i.b b0() {
                this.b |= 32;
                z();
                return (i.b) d0().e();
            }

            public v e0(int i) {
                g2<v, v.b, Object> g2Var = this.k;
                return g2Var == null ? this.j.get(i) : (v) g2Var.o(i);
            }

            public int f0() {
                g2<v, v.b, Object> g2Var = this.k;
                return g2Var == null ? this.j.size() : g2Var.n();
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.E;
            }

            public boolean h0() {
                return (this.b & 32) != 0;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                if (h0() && !a0().isInitialized()) {
                    return false;
                }
                for (int i = 0; i < f0(); i++) {
                    if (!e0(i).isInitialized()) {
                        return false;
                    }
                }
                return K();
            }

            public b j0(i iVar) {
                i iVar2;
                l2<i, i.b, Object> l2Var = this.i;
                if (l2Var != null) {
                    l2Var.h(iVar);
                } else if ((this.b & 32) == 0 || (iVar2 = this.h) == null || iVar2 == i.b0()) {
                    this.h = iVar;
                } else {
                    b0().Z(iVar);
                }
                if (this.h != null) {
                    this.b |= 32;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 8) {
                                    this.c = kVar.r();
                                    this.b |= 1;
                                } else if (iL == 16) {
                                    this.d = kVar.r();
                                    this.b |= 2;
                                } else if (iL == 24) {
                                    this.e = kVar.r();
                                    this.b |= 4;
                                } else if (iL == 56) {
                                    this.f = kVar.r();
                                    this.b |= 8;
                                } else if (iL == 88) {
                                    this.g = kVar.r();
                                    this.b |= 16;
                                } else if (iL == 98) {
                                    kVar.C(d0().e(), zVar);
                                    this.b |= 32;
                                } else if (iL == 7994) {
                                    v vVar = (v) kVar.B(v.l, zVar);
                                    g2<v, v.b, Object> g2Var = this.k;
                                    if (g2Var == null) {
                                        Y();
                                        this.j.add(vVar);
                                    } else {
                                        g2Var.f(vVar);
                                    }
                                } else if (!super.A(kVar, zVar, iL)) {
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

            public b m0(n nVar) {
                if (nVar == n.e0()) {
                    return this;
                }
                if (nVar.t0()) {
                    v0(nVar.k0());
                }
                if (nVar.u0()) {
                    w0(nVar.l0());
                }
                if (nVar.p0()) {
                    r0(nVar.g0());
                }
                if (nVar.s0()) {
                    u0(nVar.j0());
                }
                if (nVar.q0()) {
                    s0(nVar.h0());
                }
                if (nVar.r0()) {
                    j0(nVar.i0());
                }
                if (this.k == null) {
                    if (!nVar.j.isEmpty()) {
                        if (this.j.isEmpty()) {
                            this.j = nVar.j;
                            this.b &= -65;
                        } else {
                            Y();
                            this.j.addAll(nVar.j);
                        }
                        z();
                    }
                } else if (!nVar.j.isEmpty()) {
                    if (this.k.u()) {
                        this.k.i();
                        this.k = null;
                        this.j = nVar.j;
                        this.b &= -65;
                        this.k = k0.alwaysUseFieldBuilders ? g0() : null;
                    } else {
                        this.k.b(nVar.j);
                    }
                }
                L(nVar);
                mo354mergeUnknownFields(nVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof n) {
                    return m0((n) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.F.d(n.class, b.class);
            }

            public b r0(boolean z) {
                this.e = z;
                this.b |= 4;
                z();
                return this;
            }

            @Deprecated
            public b s0(boolean z) {
                this.g = z;
                this.b |= 16;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            public b u0(boolean z) {
                this.f = z;
                this.b |= 8;
                z();
                return this;
            }

            public b v0(boolean z) {
                this.c = z;
                this.b |= 1;
                z();
                return this;
            }

            public b w0(boolean z) {
                this.d = z;
                this.b |= 2;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b
            /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            private b() {
                this.j = Collections.EMPTY_LIST;
                i0();
            }

            private b(k0.c cVar) {
                super(cVar);
                this.j = Collections.EMPTY_LIST;
                i0();
            }
        }

        private n(k0.d<n, ?> dVar) {
            super(dVar);
            this.d = false;
            this.e = false;
            this.f = false;
            this.g = false;
            this.h = false;
            this.k = (byte) -1;
        }

        private n() {
            this.d = false;
            this.e = false;
            this.f = false;
            this.g = false;
            this.h = false;
            this.k = (byte) -1;
            this.j = Collections.EMPTY_LIST;
        }
    }

    public static final class o extends k0 implements n1 {
        private static final o j = new o();

        @Deprecated
        public static final y1<o> k = new a();
        private static final long serialVersionUID = 0;
        private int b;
        private volatile Object c;
        private volatile Object d;
        private volatile Object e;
        private C0015p f;
        private boolean g;
        private boolean h;
        private byte i;

        class a extends com.google.protobuf.c<o> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public o j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarM0 = o.m0();
                try {
                    bVarM0.mergeFrom(kVar, zVar);
                    return bVarM0.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarM0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarM0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarM0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        static /* synthetic */ int W(o oVar, int i) {
            int i2 = i | oVar.b;
            oVar.b = i2;
            return i2;
        }

        public static o Z() {
            return j;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.A;
        }

        public static b m0() {
            return j.toBuilder();
        }

        public boolean X() {
            return this.g;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public o getDefaultInstanceForType() {
            return j;
        }

        public String b0() {
            Object obj = this.d;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.d = strM;
            }
            return strM;
        }

        public C0015p c0() {
            C0015p c0015p = this.f;
            return c0015p == null ? C0015p.a0() : c0015p;
        }

        public String e0() {
            Object obj = this.e;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.e = strM;
            }
            return strM;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof o)) {
                return super.equals(obj);
            }
            o oVar = (o) obj;
            if (i0() != oVar.i0()) {
                return false;
            }
            if ((i0() && !getName().equals(oVar.getName())) || h0() != oVar.h0()) {
                return false;
            }
            if ((h0() && !b0().equals(oVar.b0())) || k0() != oVar.k0()) {
                return false;
            }
            if ((k0() && !e0().equals(oVar.e0())) || j0() != oVar.j0()) {
                return false;
            }
            if ((j0() && !c0().equals(oVar.c0())) || g0() != oVar.g0()) {
                return false;
            }
            if ((!g0() || X() == oVar.X()) && l0() == oVar.l0()) {
                return (!l0() || f0() == oVar.f0()) && getUnknownFields().equals(oVar.getUnknownFields());
            }
            return false;
        }

        public boolean f0() {
            return this.h;
        }

        public boolean g0() {
            return (this.b & 16) != 0;
        }

        public String getName() {
            Object obj = this.c;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.c = strM;
            }
            return strM;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<o> getParserForType() {
            return k;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.b & 1) != 0 ? k0.l(1, this.c) : 0;
            if ((this.b & 2) != 0) {
                iL += k0.l(2, this.d);
            }
            if ((this.b & 4) != 0) {
                iL += k0.l(3, this.e);
            }
            if ((this.b & 8) != 0) {
                iL += com.google.protobuf.m.G(4, c0());
            }
            if ((this.b & 16) != 0) {
                iL += com.google.protobuf.m.e(5, this.g);
            }
            if ((this.b & 32) != 0) {
                iL += com.google.protobuf.m.e(6, this.h);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        public boolean h0() {
            return (this.b & 2) != 0;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (i0()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (h0()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + b0().hashCode();
            }
            if (k0()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + e0().hashCode();
            }
            if (j0()) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + c0().hashCode();
            }
            if (g0()) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + m0.c(X());
            }
            if (l0()) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + m0.c(f0());
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public boolean i0() {
            return (this.b & 1) != 0;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.i;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            if (!j0() || c0().isInitialized()) {
                this.i = (byte) 1;
                return true;
            }
            this.i = (byte) 0;
            return false;
        }

        public boolean j0() {
            return (this.b & 8) != 0;
        }

        public boolean k0() {
            return (this.b & 4) != 0;
        }

        public boolean l0() {
            return (this.b & 32) != 0;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return m0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == j ? new b() : new b().T(this);
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.B.d(o.class, b.class);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if ((this.b & 1) != 0) {
                k0.J(mVar, 1, this.c);
            }
            if ((this.b & 2) != 0) {
                k0.J(mVar, 2, this.d);
            }
            if ((this.b & 4) != 0) {
                k0.J(mVar, 3, this.e);
            }
            if ((this.b & 8) != 0) {
                mVar.J0(4, c0());
            }
            if ((this.b & 16) != 0) {
                mVar.l0(5, this.g);
            }
            if ((this.b & 32) != 0) {
                mVar.l0(6, this.h);
            }
            getUnknownFields().writeTo(mVar);
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new o();
        }

        public static final class b extends k0.b<b> implements n1 {
            private int a;
            private Object b;
            private Object c;
            private Object d;
            private C0015p e;
            private l2<C0015p, C0015p.b, Object> f;
            private boolean g;
            private boolean h;

            private void G(o oVar) {
                int i;
                int i2 = this.a;
                if ((i2 & 1) != 0) {
                    oVar.c = this.b;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 2) != 0) {
                    oVar.d = this.c;
                    i |= 2;
                }
                if ((i2 & 4) != 0) {
                    oVar.e = this.d;
                    i |= 4;
                }
                if ((i2 & 8) != 0) {
                    l2<C0015p, C0015p.b, Object> l2Var = this.f;
                    oVar.f = l2Var == null ? this.e : (C0015p) l2Var.b();
                    i |= 8;
                }
                if ((i2 & 16) != 0) {
                    oVar.g = this.g;
                    i |= 16;
                }
                if ((i2 & 32) != 0) {
                    oVar.h = this.h;
                    i |= 32;
                }
                o.W(oVar, i);
            }

            private l2<C0015p, C0015p.b, Object> P() {
                if (this.f == null) {
                    this.f = new l2<>(N(), p(), w());
                    this.e = null;
                }
                return this.f;
            }

            private void R() {
                if (k0.alwaysUseFieldBuilders) {
                    P();
                }
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public o build() {
                o oVarBuildPartial = buildPartial();
                if (oVarBuildPartial.isInitialized()) {
                    return oVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(oVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
            public o buildPartial() {
                o oVar = new o(this);
                if (this.a != 0) {
                    G(oVar);
                }
                y();
                return oVar;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.a = 0;
                this.b = "";
                this.c = "";
                this.d = "";
                this.e = null;
                l2<C0015p, C0015p.b, Object> l2Var = this.f;
                if (l2Var != null) {
                    l2Var.d();
                    this.f = null;
                }
                this.g = false;
                this.h = false;
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public o getDefaultInstanceForType() {
                return o.Z();
            }

            public C0015p N() {
                l2<C0015p, C0015p.b, Object> l2Var = this.f;
                if (l2Var != null) {
                    return (C0015p) l2Var.f();
                }
                C0015p c0015p = this.e;
                return c0015p == null ? C0015p.a0() : c0015p;
            }

            public C0015p.b O() {
                this.a |= 8;
                z();
                return (C0015p.b) P().e();
            }

            public boolean Q() {
                return (this.a & 8) != 0;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.b = kVar.s();
                                    this.a |= 1;
                                } else if (iL == 18) {
                                    this.c = kVar.s();
                                    this.a |= 2;
                                } else if (iL == 26) {
                                    this.d = kVar.s();
                                    this.a |= 4;
                                } else if (iL == 34) {
                                    kVar.C(P().e(), zVar);
                                    this.a |= 8;
                                } else if (iL == 40) {
                                    this.g = kVar.r();
                                    this.a |= 16;
                                } else if (iL == 48) {
                                    this.h = kVar.r();
                                    this.a |= 32;
                                } else if (!super.A(kVar, zVar, iL)) {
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

            public b T(o oVar) {
                if (oVar == o.Z()) {
                    return this;
                }
                if (oVar.i0()) {
                    this.b = oVar.c;
                    this.a |= 1;
                    z();
                }
                if (oVar.h0()) {
                    this.c = oVar.d;
                    this.a |= 2;
                    z();
                }
                if (oVar.k0()) {
                    this.d = oVar.e;
                    this.a |= 4;
                    z();
                }
                if (oVar.j0()) {
                    V(oVar.c0());
                }
                if (oVar.g0()) {
                    X(oVar.X());
                }
                if (oVar.l0()) {
                    a0(oVar.f0());
                }
                mo354mergeUnknownFields(oVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof o) {
                    return T((o) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            public b V(C0015p c0015p) {
                C0015p c0015p2;
                l2<C0015p, C0015p.b, Object> l2Var = this.f;
                if (l2Var != null) {
                    l2Var.h(c0015p);
                } else if ((this.a & 8) == 0 || (c0015p2 = this.e) == null || c0015p2 == C0015p.a0()) {
                    this.e = c0015p;
                } else {
                    O().m0(c0015p);
                }
                if (this.e != null) {
                    this.a |= 8;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            public b X(boolean z) {
                this.g = z;
                this.a |= 16;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.k0.b
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            public b a0(boolean z) {
                this.h = z;
                this.a |= 32;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.A;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                return !Q() || N().isInitialized();
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.B.d(o.class, b.class);
            }

            private b() {
                this.b = "";
                this.c = "";
                this.d = "";
                R();
            }

            private b(k0.c cVar) {
                super(cVar);
                this.b = "";
                this.c = "";
                this.d = "";
                R();
            }
        }

        private o(k0.b<?> bVar) {
            super(bVar);
            this.c = "";
            this.d = "";
            this.e = "";
            this.g = false;
            this.h = false;
            this.i = (byte) -1;
        }

        private o() {
            this.c = "";
            this.d = "";
            this.e = "";
            this.g = false;
            this.h = false;
            this.i = (byte) -1;
            this.c = "";
            this.d = "";
            this.e = "";
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.p$p, reason: collision with other inner class name */
    public static final class C0015p extends k0.e<C0015p> implements k0.f {
        private static final C0015p i = new C0015p();

        @Deprecated
        public static final y1<C0015p> j = new a();
        private static final long serialVersionUID = 0;
        private int c;
        private boolean d;
        private int e;
        private i f;
        private List<v> g;
        private byte h;

        /* JADX INFO: renamed from: com.google.protobuf.p$p$a */
        class a extends com.google.protobuf.c<C0015p> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public C0015p j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarM0 = C0015p.m0();
                try {
                    bVarM0.mergeFrom(kVar, zVar);
                    return bVarM0.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarM0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarM0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarM0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$p$c */
        public enum c implements m0.c {
            IDEMPOTENCY_UNKNOWN(0),
            NO_SIDE_EFFECTS(1),
            IDEMPOTENT(2);

            public static final int IDEMPOTENCY_UNKNOWN_VALUE = 0;
            public static final int IDEMPOTENT_VALUE = 2;
            public static final int NO_SIDE_EFFECTS_VALUE = 1;
            private final int value;
            private static final m0.d<c> internalValueMap = new a();
            private static final c[] VALUES = values();

            /* JADX INFO: renamed from: com.google.protobuf.p$p$c$a */
            class a implements m0.d<c> {
                a() {
                }

                @Override // com.google.protobuf.m0.d
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public c findValueByNumber(int i) {
                    return c.forNumber(i);
                }
            }

            c(int i) {
                this.value = i;
            }

            public static c forNumber(int i) {
                if (i == 0) {
                    return IDEMPOTENCY_UNKNOWN;
                }
                if (i == 1) {
                    return NO_SIDE_EFFECTS;
                }
                if (i != 2) {
                    return null;
                }
                return IDEMPOTENT;
            }

            public static final com.google.protobuf.q.e getDescriptor() {
                return C0015p.getDescriptor().j().get(0);
            }

            public static m0.d<c> internalGetValueMap() {
                return internalValueMap;
            }

            public final com.google.protobuf.q.e getDescriptorForType() {
                return getDescriptor();
            }

            @Override // com.google.protobuf.m0.c
            public final int getNumber() {
                return this.value;
            }

            public final com.google.protobuf.q.f getValueDescriptor() {
                return getDescriptor().j().get(ordinal());
            }

            @Deprecated
            public static c valueOf(int i) {
                return forNumber(i);
            }

            public static c valueOf(com.google.protobuf.q.f fVar) {
                if (fVar.g() == getDescriptor()) {
                    return VALUES[fVar.f()];
                }
                throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
        }

        static /* synthetic */ int Z(C0015p c0015p, int i2) {
            int i3 = i2 | c0015p.c;
            c0015p.c = i3;
            return i3;
        }

        public static C0015p a0() {
            return i;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.S;
        }

        public static b m0() {
            return i.toBuilder();
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public C0015p getDefaultInstanceForType() {
            return i;
        }

        public boolean c0() {
            return this.d;
        }

        public i e0() {
            i iVar = this.f;
            return iVar == null ? i.b0() : iVar;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C0015p)) {
                return super.equals(obj);
            }
            C0015p c0015p = (C0015p) obj;
            if (j0() != c0015p.j0()) {
                return false;
            }
            if ((j0() && c0() != c0015p.c0()) || l0() != c0015p.l0()) {
                return false;
            }
            if ((!l0() || this.e == c0015p.e) && k0() == c0015p.k0()) {
                return (!k0() || e0().equals(c0015p.e0())) && i0().equals(c0015p.i0()) && getUnknownFields().equals(c0015p.getUnknownFields()) && O().equals(c0015p.O());
            }
            return false;
        }

        public c f0() {
            c cVarForNumber = c.forNumber(this.e);
            return cVarForNumber == null ? c.IDEMPOTENCY_UNKNOWN : cVarForNumber;
        }

        public v g0(int i2) {
            return this.g.get(i2);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<C0015p> getParserForType() {
            return j;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iE = (this.c & 1) != 0 ? com.google.protobuf.m.e(33, this.d) : 0;
            if ((this.c & 2) != 0) {
                iE += com.google.protobuf.m.l(34, this.e);
            }
            if ((this.c & 4) != 0) {
                iE += com.google.protobuf.m.G(35, e0());
            }
            for (int i3 = 0; i3 < this.g.size(); i3++) {
                iE += com.google.protobuf.m.G(c.EDITION_PROTO3_VALUE, this.g.get(i3));
            }
            int iN = iE + N() + getUnknownFields().getSerializedSize();
            this.memoizedSize = iN;
            return iN;
        }

        public int h0() {
            return this.g.size();
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (j0()) {
                iHashCode = (((iHashCode * 37) + 33) * 53) + m0.c(c0());
            }
            if (l0()) {
                iHashCode = (((iHashCode * 37) + 34) * 53) + this.e;
            }
            if (k0()) {
                iHashCode = (((iHashCode * 37) + 35) * 53) + e0().hashCode();
            }
            if (h0() > 0) {
                iHashCode = (((iHashCode * 37) + c.EDITION_PROTO3_VALUE) * 53) + i0().hashCode();
            }
            int iE = (com.google.protobuf.a.e(iHashCode, O()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iE;
            return iE;
        }

        public List<v> i0() {
            return this.g;
        }

        @Override // com.google.protobuf.k0.e, com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.h;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            if (k0() && !e0().isInitialized()) {
                this.h = (byte) 0;
                return false;
            }
            for (int i2 = 0; i2 < h0(); i2++) {
                if (!g0(i2).isInitialized()) {
                    this.h = (byte) 0;
                    return false;
                }
            }
            if (M()) {
                this.h = (byte) 1;
                return true;
            }
            this.h = (byte) 0;
            return false;
        }

        public boolean j0() {
            return (this.c & 1) != 0;
        }

        public boolean k0() {
            return (this.c & 4) != 0;
        }

        public boolean l0() {
            return (this.c & 2) != 0;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return m0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == i ? new b() : new b().m0(this);
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.T.d(C0015p.class, b.class);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            k0.e<MessageT>.a aVarR = R();
            if ((this.c & 1) != 0) {
                mVar.l0(33, this.d);
            }
            if ((this.c & 2) != 0) {
                mVar.t0(34, this.e);
            }
            if ((this.c & 4) != 0) {
                mVar.J0(35, e0());
            }
            for (int i2 = 0; i2 < this.g.size(); i2++) {
                mVar.J0(c.EDITION_PROTO3_VALUE, this.g.get(i2));
            }
            aVarR.a(536870912, mVar);
            getUnknownFields().writeTo(mVar);
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new C0015p();
        }

        /* JADX INFO: renamed from: com.google.protobuf.p$p$b */
        public static final class b extends k0.d<C0015p, b> implements k0.f {
            private int b;
            private boolean c;
            private int d;
            private i e;
            private l2<i, i.b, Object> f;
            private List<v> g;
            private g2<v, v.b, Object> h;

            private void S(C0015p c0015p) {
                int i;
                int i2 = this.b;
                if ((i2 & 1) != 0) {
                    c0015p.d = this.c;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 2) != 0) {
                    c0015p.e = this.d;
                    i |= 2;
                }
                if ((i2 & 4) != 0) {
                    l2<i, i.b, Object> l2Var = this.f;
                    c0015p.f = l2Var == null ? this.e : (i) l2Var.b();
                    i |= 4;
                }
                C0015p.Z(c0015p, i);
            }

            private void T(C0015p c0015p) {
                g2<v, v.b, Object> g2Var = this.h;
                if (g2Var != null) {
                    c0015p.g = g2Var.g();
                    return;
                }
                if ((this.b & 8) != 0) {
                    this.g = Collections.unmodifiableList(this.g);
                    this.b &= -9;
                }
                c0015p.g = this.g;
            }

            private void Y() {
                if ((this.b & 8) == 0) {
                    this.g = new ArrayList(this.g);
                    this.b |= 8;
                }
            }

            private l2<i, i.b, Object> d0() {
                if (this.f == null) {
                    this.f = new l2<>(a0(), p(), w());
                    this.e = null;
                }
                return this.f;
            }

            private g2<v, v.b, Object> g0() {
                if (this.h == null) {
                    this.h = new g2<>(this.g, (this.b & 8) != 0, p(), w());
                    this.g = null;
                }
                return this.h;
            }

            private void i0() {
                if (k0.alwaysUseFieldBuilders) {
                    d0();
                    g0();
                }
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
            public C0015p build() {
                C0015p c0015pBuildPartial = buildPartial();
                if (c0015pBuildPartial.isInitialized()) {
                    return c0015pBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(c0015pBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public C0015p buildPartial() {
                C0015p c0015p = new C0015p(this);
                T(c0015p);
                if (this.b != 0) {
                    S(c0015p);
                }
                y();
                return c0015p;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.b = 0;
                this.c = false;
                this.d = 0;
                this.e = null;
                l2<i, i.b, Object> l2Var = this.f;
                if (l2Var != null) {
                    l2Var.d();
                    this.f = null;
                }
                g2<v, v.b, Object> g2Var = this.h;
                if (g2Var == null) {
                    this.g = Collections.EMPTY_LIST;
                } else {
                    this.g = null;
                    g2Var.h();
                }
                this.b &= -9;
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public C0015p getDefaultInstanceForType() {
                return C0015p.a0();
            }

            public i a0() {
                l2<i, i.b, Object> l2Var = this.f;
                if (l2Var != null) {
                    return (i) l2Var.f();
                }
                i iVar = this.e;
                return iVar == null ? i.b0() : iVar;
            }

            public i.b b0() {
                this.b |= 4;
                z();
                return (i.b) d0().e();
            }

            public v e0(int i) {
                g2<v, v.b, Object> g2Var = this.h;
                return g2Var == null ? this.g.get(i) : (v) g2Var.o(i);
            }

            public int f0() {
                g2<v, v.b, Object> g2Var = this.h;
                return g2Var == null ? this.g.size() : g2Var.n();
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.S;
            }

            public boolean h0() {
                return (this.b & 4) != 0;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                if (h0() && !a0().isInitialized()) {
                    return false;
                }
                for (int i = 0; i < f0(); i++) {
                    if (!e0(i).isInitialized()) {
                        return false;
                    }
                }
                return K();
            }

            public b j0(i iVar) {
                i iVar2;
                l2<i, i.b, Object> l2Var = this.f;
                if (l2Var != null) {
                    l2Var.h(iVar);
                } else if ((this.b & 4) == 0 || (iVar2 = this.e) == null || iVar2 == i.b0()) {
                    this.e = iVar;
                } else {
                    b0().Z(iVar);
                }
                if (this.e != null) {
                    this.b |= 4;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 264) {
                                    this.c = kVar.r();
                                    this.b |= 1;
                                } else if (iL == 272) {
                                    int iU = kVar.u();
                                    if (c.forNumber(iU) == null) {
                                        x(34, iU);
                                    } else {
                                        this.d = iU;
                                        this.b |= 2;
                                    }
                                } else if (iL == 282) {
                                    kVar.C(d0().e(), zVar);
                                    this.b |= 4;
                                } else if (iL == 7994) {
                                    v vVar = (v) kVar.B(v.l, zVar);
                                    g2<v, v.b, Object> g2Var = this.h;
                                    if (g2Var == null) {
                                        Y();
                                        this.g.add(vVar);
                                    } else {
                                        g2Var.f(vVar);
                                    }
                                } else if (!super.A(kVar, zVar, iL)) {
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

            public b m0(C0015p c0015p) {
                if (c0015p == C0015p.a0()) {
                    return this;
                }
                if (c0015p.j0()) {
                    r0(c0015p.c0());
                }
                if (c0015p.l0()) {
                    t0(c0015p.f0());
                }
                if (c0015p.k0()) {
                    j0(c0015p.e0());
                }
                if (this.h == null) {
                    if (!c0015p.g.isEmpty()) {
                        if (this.g.isEmpty()) {
                            this.g = c0015p.g;
                            this.b &= -9;
                        } else {
                            Y();
                            this.g.addAll(c0015p.g);
                        }
                        z();
                    }
                } else if (!c0015p.g.isEmpty()) {
                    if (this.h.u()) {
                        this.h.i();
                        this.h = null;
                        this.g = c0015p.g;
                        this.b &= -9;
                        this.h = k0.alwaysUseFieldBuilders ? g0() : null;
                    } else {
                        this.h.b(c0015p.g);
                    }
                }
                L(c0015p);
                mo354mergeUnknownFields(c0015p.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof C0015p) {
                    return m0((C0015p) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.T.d(C0015p.class, b.class);
            }

            public b r0(boolean z) {
                this.c = z;
                this.b |= 1;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            public b t0(c cVar) {
                cVar.getClass();
                this.b |= 2;
                this.d = cVar.getNumber();
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b
            /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: v0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            private b() {
                this.d = 0;
                this.g = Collections.EMPTY_LIST;
                i0();
            }

            private b(k0.c cVar) {
                super(cVar);
                this.d = 0;
                this.g = Collections.EMPTY_LIST;
                i0();
            }
        }

        private C0015p(k0.d<C0015p, ?> dVar) {
            super(dVar);
            this.d = false;
            this.e = 0;
            this.h = (byte) -1;
        }

        private C0015p() {
            this.d = false;
            this.h = (byte) -1;
            this.e = 0;
            this.g = Collections.EMPTY_LIST;
        }
    }

    public static final class q extends k0 implements n1 {
        private static final q f = new q();

        @Deprecated
        public static final y1<q> g = new a();
        private static final long serialVersionUID = 0;
        private int b;
        private volatile Object c;
        private r d;
        private byte e;

        class a extends com.google.protobuf.c<q> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public q j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarW = q.W();
                try {
                    bVarW.mergeFrom(kVar, zVar);
                    return bVarW.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarW.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarW.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarW.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        static /* synthetic */ int O(q qVar, int i) {
            int i2 = i | qVar.b;
            qVar.b = i2;
            return i2;
        }

        public static q R() {
            return f;
        }

        public static b W() {
            return f.toBuilder();
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.q;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
        public q getDefaultInstanceForType() {
            return f;
        }

        public r T() {
            r rVar = this.d;
            return rVar == null ? r.X() : rVar;
        }

        public boolean U() {
            return (this.b & 1) != 0;
        }

        public boolean V() {
            return (this.b & 2) != 0;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return W();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == f ? new b() : new b().T(this);
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof q)) {
                return super.equals(obj);
            }
            q qVar = (q) obj;
            if (U() != qVar.U()) {
                return false;
            }
            if ((!U() || getName().equals(qVar.getName())) && V() == qVar.V()) {
                return (!V() || T().equals(qVar.T())) && getUnknownFields().equals(qVar.getUnknownFields());
            }
            return false;
        }

        public String getName() {
            Object obj = this.c;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.c = strM;
            }
            return strM;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<q> getParserForType() {
            return g;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.b & 1) != 0 ? k0.l(1, this.c) : 0;
            if ((this.b & 2) != 0) {
                iL += com.google.protobuf.m.G(2, T());
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (U()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (V()) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + T().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.e;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            if (!V() || T().isInitialized()) {
                this.e = (byte) 1;
                return true;
            }
            this.e = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.r.d(q.class, b.class);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if ((this.b & 1) != 0) {
                k0.J(mVar, 1, this.c);
            }
            if ((this.b & 2) != 0) {
                mVar.J0(2, T());
            }
            getUnknownFields().writeTo(mVar);
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new q();
        }

        public static final class b extends k0.b<b> implements n1 {
            private int a;
            private Object b;
            private r c;
            private l2<r, r.b, Object> d;

            private void G(q qVar) {
                int i;
                int i2 = this.a;
                if ((i2 & 1) != 0) {
                    qVar.c = this.b;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 2) != 0) {
                    l2<r, r.b, Object> l2Var = this.d;
                    qVar.d = l2Var == null ? this.c : (r) l2Var.b();
                    i |= 2;
                }
                q.O(qVar, i);
            }

            private l2<r, r.b, Object> P() {
                if (this.d == null) {
                    this.d = new l2<>(N(), p(), w());
                    this.c = null;
                }
                return this.d;
            }

            private void R() {
                if (k0.alwaysUseFieldBuilders) {
                    P();
                }
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public q build() {
                q qVarBuildPartial = buildPartial();
                if (qVarBuildPartial.isInitialized()) {
                    return qVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(qVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
            public q buildPartial() {
                q qVar = new q(this);
                if (this.a != 0) {
                    G(qVar);
                }
                y();
                return qVar;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.a = 0;
                this.b = "";
                this.c = null;
                l2<r, r.b, Object> l2Var = this.d;
                if (l2Var != null) {
                    l2Var.d();
                    this.d = null;
                }
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public q getDefaultInstanceForType() {
                return q.R();
            }

            public r N() {
                l2<r, r.b, Object> l2Var = this.d;
                if (l2Var != null) {
                    return (r) l2Var.f();
                }
                r rVar = this.c;
                return rVar == null ? r.X() : rVar;
            }

            public r.b O() {
                this.a |= 2;
                z();
                return (r.b) P().e();
            }

            public boolean Q() {
                return (this.a & 2) != 0;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.b = kVar.s();
                                    this.a |= 1;
                                } else if (iL == 18) {
                                    kVar.C(P().e(), zVar);
                                    this.a |= 2;
                                } else if (!super.A(kVar, zVar, iL)) {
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

            public b T(q qVar) {
                if (qVar == q.R()) {
                    return this;
                }
                if (qVar.U()) {
                    this.b = qVar.c;
                    this.a |= 1;
                    z();
                }
                if (qVar.V()) {
                    V(qVar.T());
                }
                mo354mergeUnknownFields(qVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof q) {
                    return T((q) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            public b V(r rVar) {
                r rVar2;
                l2<r, r.b, Object> l2Var = this.d;
                if (l2Var != null) {
                    l2Var.h(rVar);
                } else if ((this.a & 2) == 0 || (rVar2 = this.c) == null || rVar2 == r.X()) {
                    this.c = rVar;
                } else {
                    O().m0(rVar);
                }
                if (this.c != null) {
                    this.a |= 2;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.k0.b
            /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.q;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                return !Q() || N().isInitialized();
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.r.d(q.class, b.class);
            }

            private b() {
                this.b = "";
                R();
            }

            private b(k0.c cVar) {
                super(cVar);
                this.b = "";
                R();
            }
        }

        private q(k0.b<?> bVar) {
            super(bVar);
            this.c = "";
            this.e = (byte) -1;
        }

        private q() {
            this.c = "";
            this.e = (byte) -1;
            this.c = "";
        }
    }

    public static final class r extends k0.e<r> implements k0.f {
        private static final r g = new r();

        @Deprecated
        public static final y1<r> h = new a();
        private static final long serialVersionUID = 0;
        private int c;
        private i d;
        private List<v> e;
        private byte f;

        class a extends com.google.protobuf.c<r> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public r j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarG0 = r.g0();
                try {
                    bVarG0.mergeFrom(kVar, zVar);
                    return bVarG0.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarG0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarG0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarG0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        static /* synthetic */ int W(r rVar, int i) {
            int i2 = i | rVar.c;
            rVar.c = i2;
            return i2;
        }

        public static r X() {
            return g;
        }

        public static b g0() {
            return g.toBuilder();
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.K;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
        public r getDefaultInstanceForType() {
            return g;
        }

        public i a0() {
            i iVar = this.d;
            return iVar == null ? i.b0() : iVar;
        }

        public v b0(int i) {
            return this.e.get(i);
        }

        public int c0() {
            return this.e.size();
        }

        public List<v> e0() {
            return this.e;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof r)) {
                return super.equals(obj);
            }
            r rVar = (r) obj;
            if (f0() != rVar.f0()) {
                return false;
            }
            return (!f0() || a0().equals(rVar.a0())) && e0().equals(rVar.e0()) && getUnknownFields().equals(rVar.getUnknownFields()) && O().equals(rVar.O());
        }

        public boolean f0() {
            return (this.c & 1) != 0;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<r> getParserForType() {
            return h;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = (this.c & 1) != 0 ? com.google.protobuf.m.G(1, a0()) : 0;
            for (int i2 = 0; i2 < this.e.size(); i2++) {
                iG += com.google.protobuf.m.G(c.EDITION_PROTO3_VALUE, this.e.get(i2));
            }
            int iN = iG + N() + getUnknownFields().getSerializedSize();
            this.memoizedSize = iN;
            return iN;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return g0();
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (f0()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + a0().hashCode();
            }
            if (c0() > 0) {
                iHashCode = (((iHashCode * 37) + c.EDITION_PROTO3_VALUE) * 53) + e0().hashCode();
            }
            int iE = (com.google.protobuf.a.e(iHashCode, O()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iE;
            return iE;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k0.e, com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.f;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            if (f0() && !a0().isInitialized()) {
                this.f = (byte) 0;
                return false;
            }
            for (int i = 0; i < c0(); i++) {
                if (!b0(i).isInitialized()) {
                    this.f = (byte) 0;
                    return false;
                }
            }
            if (M()) {
                this.f = (byte) 1;
                return true;
            }
            this.f = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == g ? new b() : new b().m0(this);
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.L.d(r.class, b.class);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            k0.e<MessageT>.a aVarR = R();
            if ((this.c & 1) != 0) {
                mVar.J0(1, a0());
            }
            for (int i = 0; i < this.e.size(); i++) {
                mVar.J0(c.EDITION_PROTO3_VALUE, this.e.get(i));
            }
            aVarR.a(536870912, mVar);
            getUnknownFields().writeTo(mVar);
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new r();
        }

        public static final class b extends k0.d<r, b> implements k0.f {
            private int b;
            private i c;
            private l2<i, i.b, Object> d;
            private List<v> e;
            private g2<v, v.b, Object> f;

            private void S(r rVar) {
                int i = 1;
                if ((this.b & 1) != 0) {
                    l2<i, i.b, Object> l2Var = this.d;
                    rVar.d = l2Var == null ? this.c : (i) l2Var.b();
                } else {
                    i = 0;
                }
                r.W(rVar, i);
            }

            private void T(r rVar) {
                g2<v, v.b, Object> g2Var = this.f;
                if (g2Var != null) {
                    rVar.e = g2Var.g();
                    return;
                }
                if ((this.b & 2) != 0) {
                    this.e = Collections.unmodifiableList(this.e);
                    this.b &= -3;
                }
                rVar.e = this.e;
            }

            private void Y() {
                if ((this.b & 2) == 0) {
                    this.e = new ArrayList(this.e);
                    this.b |= 2;
                }
            }

            private l2<i, i.b, Object> d0() {
                if (this.d == null) {
                    this.d = new l2<>(a0(), p(), w());
                    this.c = null;
                }
                return this.d;
            }

            private g2<v, v.b, Object> g0() {
                if (this.f == null) {
                    this.f = new g2<>(this.e, (this.b & 2) != 0, p(), w());
                    this.e = null;
                }
                return this.f;
            }

            private void i0() {
                if (k0.alwaysUseFieldBuilders) {
                    d0();
                    g0();
                }
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
            public r build() {
                r rVarBuildPartial = buildPartial();
                if (rVarBuildPartial.isInitialized()) {
                    return rVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(rVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public r buildPartial() {
                r rVar = new r(this);
                T(rVar);
                if (this.b != 0) {
                    S(rVar);
                }
                y();
                return rVar;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.b = 0;
                this.c = null;
                l2<i, i.b, Object> l2Var = this.d;
                if (l2Var != null) {
                    l2Var.d();
                    this.d = null;
                }
                g2<v, v.b, Object> g2Var = this.f;
                if (g2Var == null) {
                    this.e = Collections.EMPTY_LIST;
                } else {
                    this.e = null;
                    g2Var.h();
                }
                this.b &= -3;
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public r getDefaultInstanceForType() {
                return r.X();
            }

            public i a0() {
                l2<i, i.b, Object> l2Var = this.d;
                if (l2Var != null) {
                    return (i) l2Var.f();
                }
                i iVar = this.c;
                return iVar == null ? i.b0() : iVar;
            }

            public i.b b0() {
                this.b |= 1;
                z();
                return (i.b) d0().e();
            }

            public v e0(int i) {
                g2<v, v.b, Object> g2Var = this.f;
                return g2Var == null ? this.e.get(i) : (v) g2Var.o(i);
            }

            public int f0() {
                g2<v, v.b, Object> g2Var = this.f;
                return g2Var == null ? this.e.size() : g2Var.n();
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.K;
            }

            public boolean h0() {
                return (this.b & 1) != 0;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                if (h0() && !a0().isInitialized()) {
                    return false;
                }
                for (int i = 0; i < f0(); i++) {
                    if (!e0(i).isInitialized()) {
                        return false;
                    }
                }
                return K();
            }

            public b j0(i iVar) {
                i iVar2;
                l2<i, i.b, Object> l2Var = this.d;
                if (l2Var != null) {
                    l2Var.h(iVar);
                } else if ((this.b & 1) == 0 || (iVar2 = this.c) == null || iVar2 == i.b0()) {
                    this.c = iVar;
                } else {
                    b0().Z(iVar);
                }
                if (this.c != null) {
                    this.b |= 1;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    kVar.C(d0().e(), zVar);
                                    this.b |= 1;
                                } else if (iL == 7994) {
                                    v vVar = (v) kVar.B(v.l, zVar);
                                    g2<v, v.b, Object> g2Var = this.f;
                                    if (g2Var == null) {
                                        Y();
                                        this.e.add(vVar);
                                    } else {
                                        g2Var.f(vVar);
                                    }
                                } else if (!super.A(kVar, zVar, iL)) {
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

            public b m0(r rVar) {
                if (rVar == r.X()) {
                    return this;
                }
                if (rVar.f0()) {
                    j0(rVar.a0());
                }
                if (this.f == null) {
                    if (!rVar.e.isEmpty()) {
                        if (this.e.isEmpty()) {
                            this.e = rVar.e;
                            this.b &= -3;
                        } else {
                            Y();
                            this.e.addAll(rVar.e);
                        }
                        z();
                    }
                } else if (!rVar.e.isEmpty()) {
                    if (this.f.u()) {
                        this.f.i();
                        this.f = null;
                        this.e = rVar.e;
                        this.b &= -3;
                        this.f = k0.alwaysUseFieldBuilders ? g0() : null;
                    } else {
                        this.f.b(rVar.e);
                    }
                }
                L(rVar);
                mo354mergeUnknownFields(rVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof r) {
                    return m0((r) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.L.d(r.class, b.class);
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b
            /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            private b() {
                this.e = Collections.EMPTY_LIST;
                i0();
            }

            private b(k0.c cVar) {
                super(cVar);
                this.e = Collections.EMPTY_LIST;
                i0();
            }
        }

        private r(k0.d<r, ?> dVar) {
            super(dVar);
            this.f = (byte) -1;
        }

        private r() {
            this.f = (byte) -1;
            this.e = Collections.EMPTY_LIST;
        }
    }

    public static final class s extends k0 implements n1 {
        private static final s g = new s();

        @Deprecated
        public static final y1<s> h = new a();
        private static final long serialVersionUID = 0;
        private int b;
        private volatile Object c;
        private List<o> d;
        private t e;
        private byte f;

        class a extends com.google.protobuf.c<s> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public s j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarC0 = s.c0();
                try {
                    bVarC0.mergeFrom(kVar, zVar);
                    return bVarC0.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarC0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarC0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarC0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        static /* synthetic */ int S(s sVar, int i) {
            int i2 = i | sVar.b;
            sVar.b = i2;
            return i2;
        }

        public static s T() {
            return g;
        }

        public static b c0() {
            return g.toBuilder();
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.y;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public s getDefaultInstanceForType() {
            return g;
        }

        public o V(int i) {
            return this.d.get(i);
        }

        public int W() {
            return this.d.size();
        }

        public List<o> X() {
            return this.d;
        }

        public t Z() {
            t tVar = this.e;
            return tVar == null ? t.Z() : tVar;
        }

        public boolean a0() {
            return (this.b & 1) != 0;
        }

        public boolean b0() {
            return (this.b & 2) != 0;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return c0();
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof s)) {
                return super.equals(obj);
            }
            s sVar = (s) obj;
            if (a0() != sVar.a0()) {
                return false;
            }
            if ((!a0() || getName().equals(sVar.getName())) && X().equals(sVar.X()) && b0() == sVar.b0()) {
                return (!b0() || Z().equals(sVar.Z())) && getUnknownFields().equals(sVar.getUnknownFields());
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == g ? new b() : new b().Y(this);
        }

        public String getName() {
            Object obj = this.c;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.c = strM;
            }
            return strM;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<s> getParserForType() {
            return h;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = (this.b & 1) != 0 ? k0.l(1, this.c) : 0;
            for (int i2 = 0; i2 < this.d.size(); i2++) {
                iL += com.google.protobuf.m.G(2, this.d.get(i2));
            }
            if ((this.b & 2) != 0) {
                iL += com.google.protobuf.m.G(3, Z());
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (a0()) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + getName().hashCode();
            }
            if (W() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + X().hashCode();
            }
            if (b0()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + Z().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.f;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            for (int i = 0; i < W(); i++) {
                if (!V(i).isInitialized()) {
                    this.f = (byte) 0;
                    return false;
                }
            }
            if (!b0() || Z().isInitialized()) {
                this.f = (byte) 1;
                return true;
            }
            this.f = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.z.d(s.class, b.class);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            if ((this.b & 1) != 0) {
                k0.J(mVar, 1, this.c);
            }
            for (int i = 0; i < this.d.size(); i++) {
                mVar.J0(2, this.d.get(i));
            }
            if ((this.b & 2) != 0) {
                mVar.J0(3, Z());
            }
            getUnknownFields().writeTo(mVar);
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new s();
        }

        public static final class b extends k0.b<b> implements n1 {
            private int a;
            private Object b;
            private List<o> c;
            private g2<o, o.b, Object> d;
            private t e;
            private l2<t, t.b, Object> f;

            private void G(s sVar) {
                int i;
                int i2 = this.a;
                if ((i2 & 1) != 0) {
                    sVar.c = this.b;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 4) != 0) {
                    l2<t, t.b, Object> l2Var = this.f;
                    sVar.e = l2Var == null ? this.e : (t) l2Var.b();
                    i |= 2;
                }
                s.S(sVar, i);
            }

            private void I(s sVar) {
                g2<o, o.b, Object> g2Var = this.d;
                if (g2Var != null) {
                    sVar.d = g2Var.g();
                    return;
                }
                if ((this.a & 2) != 0) {
                    this.c = Collections.unmodifiableList(this.c);
                    this.a &= -3;
                }
                sVar.d = this.c;
            }

            private void N() {
                if ((this.a & 2) == 0) {
                    this.c = new ArrayList(this.c);
                    this.a |= 2;
                }
            }

            private g2<o, o.b, Object> R() {
                if (this.d == null) {
                    this.d = new g2<>(this.c, (this.a & 2) != 0, p(), w());
                    this.c = null;
                }
                return this.d;
            }

            private l2<t, t.b, Object> U() {
                if (this.f == null) {
                    this.f = new l2<>(S(), p(), w());
                    this.e = null;
                }
                return this.f;
            }

            private void W() {
                if (k0.alwaysUseFieldBuilders) {
                    R();
                    U();
                }
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public s build() {
                s sVarBuildPartial = buildPartial();
                if (sVarBuildPartial.isInitialized()) {
                    return sVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(sVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
            public s buildPartial() {
                s sVar = new s(this);
                I(sVar);
                if (this.a != 0) {
                    G(sVar);
                }
                y();
                return sVar;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.a = 0;
                this.b = "";
                g2<o, o.b, Object> g2Var = this.d;
                if (g2Var == null) {
                    this.c = Collections.EMPTY_LIST;
                } else {
                    this.c = null;
                    g2Var.h();
                }
                this.a &= -3;
                this.e = null;
                l2<t, t.b, Object> l2Var = this.f;
                if (l2Var != null) {
                    l2Var.d();
                    this.f = null;
                }
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
            public s getDefaultInstanceForType() {
                return s.T();
            }

            public o P(int i) {
                g2<o, o.b, Object> g2Var = this.d;
                return g2Var == null ? this.c.get(i) : (o) g2Var.o(i);
            }

            public int Q() {
                g2<o, o.b, Object> g2Var = this.d;
                return g2Var == null ? this.c.size() : g2Var.n();
            }

            public t S() {
                l2<t, t.b, Object> l2Var = this.f;
                if (l2Var != null) {
                    return (t) l2Var.f();
                }
                t tVar = this.e;
                return tVar == null ? t.Z() : tVar;
            }

            public t.b T() {
                this.a |= 4;
                z();
                return (t.b) U().e();
            }

            public boolean V() {
                return (this.a & 4) != 0;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    this.b = kVar.s();
                                    this.a |= 1;
                                } else if (iL == 18) {
                                    o oVar = (o) kVar.B(o.k, zVar);
                                    g2<o, o.b, Object> g2Var = this.d;
                                    if (g2Var == null) {
                                        N();
                                        this.c.add(oVar);
                                    } else {
                                        g2Var.f(oVar);
                                    }
                                } else if (iL == 26) {
                                    kVar.C(U().e(), zVar);
                                    this.a |= 4;
                                } else if (!super.A(kVar, zVar, iL)) {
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

            public b Y(s sVar) {
                if (sVar == s.T()) {
                    return this;
                }
                if (sVar.a0()) {
                    this.b = sVar.c;
                    this.a |= 1;
                    z();
                }
                if (this.d == null) {
                    if (!sVar.d.isEmpty()) {
                        if (this.c.isEmpty()) {
                            this.c = sVar.d;
                            this.a &= -3;
                        } else {
                            N();
                            this.c.addAll(sVar.d);
                        }
                        z();
                    }
                } else if (!sVar.d.isEmpty()) {
                    if (this.d.u()) {
                        this.d.i();
                        this.d = null;
                        this.c = sVar.d;
                        this.a &= -3;
                        this.d = k0.alwaysUseFieldBuilders ? R() : null;
                    } else {
                        this.d.b(sVar.d);
                    }
                }
                if (sVar.b0()) {
                    a0(sVar.Z());
                }
                mo354mergeUnknownFields(sVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof s) {
                    return Y((s) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            public b a0(t tVar) {
                t tVar2;
                l2<t, t.b, Object> l2Var = this.f;
                if (l2Var != null) {
                    l2Var.h(tVar);
                } else if ((this.a & 4) == 0 || (tVar2 = this.e) == null || tVar2 == t.Z()) {
                    this.e = tVar;
                } else {
                    T().m0(tVar);
                }
                if (this.e != null) {
                    this.a |= 4;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.k0.b
            /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.y;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                for (int i = 0; i < Q(); i++) {
                    if (!P(i).isInitialized()) {
                        return false;
                    }
                }
                return !V() || S().isInitialized();
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.z.d(s.class, b.class);
            }

            private b() {
                this.b = "";
                this.c = Collections.EMPTY_LIST;
                W();
            }

            private b(k0.c cVar) {
                super(cVar);
                this.b = "";
                this.c = Collections.EMPTY_LIST;
                W();
            }
        }

        private s(k0.b<?> bVar) {
            super(bVar);
            this.c = "";
            this.f = (byte) -1;
        }

        private s() {
            this.c = "";
            this.f = (byte) -1;
            this.c = "";
            this.d = Collections.EMPTY_LIST;
        }
    }

    public static final class t extends k0.e<t> implements k0.f {
        private static final t h = new t();

        @Deprecated
        public static final y1<t> i = new a();
        private static final long serialVersionUID = 0;
        private int c;
        private i d;
        private boolean e;
        private List<v> f;
        private byte g;

        class a extends com.google.protobuf.c<t> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public t j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarJ0 = t.j0();
                try {
                    bVarJ0.mergeFrom(kVar, zVar);
                    return bVarJ0.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarJ0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarJ0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarJ0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        static /* synthetic */ int X(t tVar, int i2) {
            int i3 = i2 | tVar.c;
            tVar.c = i3;
            return i3;
        }

        public static t Z() {
            return h;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.Q;
        }

        public static b j0() {
            return h.toBuilder();
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public t getDefaultInstanceForType() {
            return h;
        }

        public boolean b0() {
            return this.e;
        }

        public i c0() {
            i iVar = this.d;
            return iVar == null ? i.b0() : iVar;
        }

        public v e0(int i2) {
            return this.f.get(i2);
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof t)) {
                return super.equals(obj);
            }
            t tVar = (t) obj;
            if (i0() != tVar.i0()) {
                return false;
            }
            if ((!i0() || c0().equals(tVar.c0())) && h0() == tVar.h0()) {
                return (!h0() || b0() == tVar.b0()) && g0().equals(tVar.g0()) && getUnknownFields().equals(tVar.getUnknownFields()) && O().equals(tVar.O());
            }
            return false;
        }

        public int f0() {
            return this.f.size();
        }

        public List<v> g0() {
            return this.f;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<t> getParserForType() {
            return i;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i2 = this.memoizedSize;
            if (i2 != -1) {
                return i2;
            }
            int iE = (this.c & 2) != 0 ? com.google.protobuf.m.e(33, this.e) : 0;
            if ((this.c & 1) != 0) {
                iE += com.google.protobuf.m.G(34, c0());
            }
            for (int i3 = 0; i3 < this.f.size(); i3++) {
                iE += com.google.protobuf.m.G(c.EDITION_PROTO3_VALUE, this.f.get(i3));
            }
            int iN = iE + N() + getUnknownFields().getSerializedSize();
            this.memoizedSize = iN;
            return iN;
        }

        public boolean h0() {
            return (this.c & 2) != 0;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i2 = this.memoizedHashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (i0()) {
                iHashCode = (((iHashCode * 37) + 34) * 53) + c0().hashCode();
            }
            if (h0()) {
                iHashCode = (((iHashCode * 37) + 33) * 53) + m0.c(b0());
            }
            if (f0() > 0) {
                iHashCode = (((iHashCode * 37) + c.EDITION_PROTO3_VALUE) * 53) + g0().hashCode();
            }
            int iE = (com.google.protobuf.a.e(iHashCode, O()) * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iE;
            return iE;
        }

        public boolean i0() {
            return (this.c & 1) != 0;
        }

        @Override // com.google.protobuf.k0.e, com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.g;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            if (i0() && !c0().isInitialized()) {
                this.g = (byte) 0;
                return false;
            }
            for (int i2 = 0; i2 < f0(); i2++) {
                if (!e0(i2).isInitialized()) {
                    this.g = (byte) 0;
                    return false;
                }
            }
            if (M()) {
                this.g = (byte) 1;
                return true;
            }
            this.g = (byte) 0;
            return false;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return j0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == h ? new b() : new b().m0(this);
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.R.d(t.class, b.class);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            k0.e<MessageT>.a aVarR = R();
            if ((this.c & 2) != 0) {
                mVar.l0(33, this.e);
            }
            if ((this.c & 1) != 0) {
                mVar.J0(34, c0());
            }
            for (int i2 = 0; i2 < this.f.size(); i2++) {
                mVar.J0(c.EDITION_PROTO3_VALUE, this.f.get(i2));
            }
            aVarR.a(536870912, mVar);
            getUnknownFields().writeTo(mVar);
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new t();
        }

        public static final class b extends k0.d<t, b> implements k0.f {
            private int b;
            private i c;
            private l2<i, i.b, Object> d;
            private boolean e;
            private List<v> f;
            private g2<v, v.b, Object> g;

            private void S(t tVar) {
                int i;
                int i2 = this.b;
                if ((i2 & 1) != 0) {
                    l2<i, i.b, Object> l2Var = this.d;
                    tVar.d = l2Var == null ? this.c : (i) l2Var.b();
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 2) != 0) {
                    tVar.e = this.e;
                    i |= 2;
                }
                t.X(tVar, i);
            }

            private void T(t tVar) {
                g2<v, v.b, Object> g2Var = this.g;
                if (g2Var != null) {
                    tVar.f = g2Var.g();
                    return;
                }
                if ((this.b & 4) != 0) {
                    this.f = Collections.unmodifiableList(this.f);
                    this.b &= -5;
                }
                tVar.f = this.f;
            }

            private void Y() {
                if ((this.b & 4) == 0) {
                    this.f = new ArrayList(this.f);
                    this.b |= 4;
                }
            }

            private l2<i, i.b, Object> d0() {
                if (this.d == null) {
                    this.d = new l2<>(a0(), p(), w());
                    this.c = null;
                }
                return this.d;
            }

            private g2<v, v.b, Object> g0() {
                if (this.g == null) {
                    this.g = new g2<>(this.f, (this.b & 4) != 0, p(), w());
                    this.f = null;
                }
                return this.g;
            }

            private void i0() {
                if (k0.alwaysUseFieldBuilders) {
                    d0();
                    g0();
                }
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
            public t build() {
                t tVarBuildPartial = buildPartial();
                if (tVarBuildPartial.isInitialized()) {
                    return tVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(tVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
            public t buildPartial() {
                t tVar = new t(this);
                T(tVar);
                if (this.b != 0) {
                    S(tVar);
                }
                y();
                return tVar;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.b = 0;
                this.c = null;
                l2<i, i.b, Object> l2Var = this.d;
                if (l2Var != null) {
                    l2Var.d();
                    this.d = null;
                }
                this.e = false;
                g2<v, v.b, Object> g2Var = this.g;
                if (g2Var == null) {
                    this.f = Collections.EMPTY_LIST;
                } else {
                    this.f = null;
                    g2Var.h();
                }
                this.b &= -5;
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public t getDefaultInstanceForType() {
                return t.Z();
            }

            public i a0() {
                l2<i, i.b, Object> l2Var = this.d;
                if (l2Var != null) {
                    return (i) l2Var.f();
                }
                i iVar = this.c;
                return iVar == null ? i.b0() : iVar;
            }

            public i.b b0() {
                this.b |= 1;
                z();
                return (i.b) d0().e();
            }

            public v e0(int i) {
                g2<v, v.b, Object> g2Var = this.g;
                return g2Var == null ? this.f.get(i) : (v) g2Var.o(i);
            }

            public int f0() {
                g2<v, v.b, Object> g2Var = this.g;
                return g2Var == null ? this.f.size() : g2Var.n();
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.Q;
            }

            public boolean h0() {
                return (this.b & 1) != 0;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                if (h0() && !a0().isInitialized()) {
                    return false;
                }
                for (int i = 0; i < f0(); i++) {
                    if (!e0(i).isInitialized()) {
                        return false;
                    }
                }
                return K();
            }

            public b j0(i iVar) {
                i iVar2;
                l2<i, i.b, Object> l2Var = this.d;
                if (l2Var != null) {
                    l2Var.h(iVar);
                } else if ((this.b & 1) == 0 || (iVar2 = this.c) == null || iVar2 == i.b0()) {
                    this.c = iVar;
                } else {
                    b0().Z(iVar);
                }
                if (this.c != null) {
                    this.b |= 1;
                    z();
                }
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 264) {
                                    this.e = kVar.r();
                                    this.b |= 2;
                                } else if (iL == 274) {
                                    kVar.C(d0().e(), zVar);
                                    this.b |= 1;
                                } else if (iL == 7994) {
                                    v vVar = (v) kVar.B(v.l, zVar);
                                    g2<v, v.b, Object> g2Var = this.g;
                                    if (g2Var == null) {
                                        Y();
                                        this.f.add(vVar);
                                    } else {
                                        g2Var.f(vVar);
                                    }
                                } else if (!super.A(kVar, zVar, iL)) {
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

            public b m0(t tVar) {
                if (tVar == t.Z()) {
                    return this;
                }
                if (tVar.i0()) {
                    j0(tVar.c0());
                }
                if (tVar.h0()) {
                    r0(tVar.b0());
                }
                if (this.g == null) {
                    if (!tVar.f.isEmpty()) {
                        if (this.f.isEmpty()) {
                            this.f = tVar.f;
                            this.b &= -5;
                        } else {
                            Y();
                            this.f.addAll(tVar.f);
                        }
                        z();
                    }
                } else if (!tVar.f.isEmpty()) {
                    if (this.g.u()) {
                        this.g.i();
                        this.g = null;
                        this.f = tVar.f;
                        this.b &= -5;
                        this.g = k0.alwaysUseFieldBuilders ? g0() : null;
                    } else {
                        this.g.b(tVar.f);
                    }
                }
                L(tVar);
                mo354mergeUnknownFields(tVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof t) {
                    return m0((t) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.R.d(t.class, b.class);
            }

            public b r0(boolean z) {
                this.e = z;
                this.b |= 2;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.k0.d, com.google.protobuf.k0.b
            /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            private b() {
                this.f = Collections.EMPTY_LIST;
                i0();
            }

            private b(k0.c cVar) {
                super(cVar);
                this.f = Collections.EMPTY_LIST;
                i0();
            }
        }

        private t(k0.d<t, ?> dVar) {
            super(dVar);
            this.e = false;
            this.g = (byte) -1;
        }

        private t() {
            this.e = false;
            this.g = (byte) -1;
            this.f = Collections.EMPTY_LIST;
        }
    }

    public static final class u extends k0 implements n1 {
        private static final u d = new u();

        @Deprecated
        public static final y1<u> e = new a();
        private static final long serialVersionUID = 0;
        private List<c> b;
        private byte c;

        class a extends com.google.protobuf.c<u> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public u j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarT = u.T();
                try {
                    bVarT.mergeFrom(kVar, zVar);
                    return bVarT.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarT.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarT.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarT.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        public static final class c extends k0 implements n1 {
            private static final c k = new c();

            @Deprecated
            public static final y1<c> l = new a();
            private static final long serialVersionUID = 0;
            private int b;
            private m0.g c;
            private int d;
            private m0.g e;
            private int f;
            private volatile Object g;
            private volatile Object h;
            private t0 i;
            private byte j;

            class a extends com.google.protobuf.c<c> {
                a() {
                }

                @Override // com.google.protobuf.y1
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public c j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    b bVarM0 = c.m0();
                    try {
                        bVarM0.mergeFrom(kVar, zVar);
                        return bVarM0.buildPartial();
                    } catch (n0 e) {
                        throw e.k(bVarM0.buildPartial());
                    } catch (v2 e2) {
                        throw e2.a().k(bVarM0.buildPartial());
                    } catch (IOException e3) {
                        throw new n0(e3).k(bVarM0.buildPartial());
                    }
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                    return super.a(bArr);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                    return super.b(jVar, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                    return super.c(jVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                    return super.d(kVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                    return super.e(inputStream, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                    return super.f(kVar, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                    return super.g(inputStream);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                    return super.h(inputStream, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                    return super.i(byteBuffer);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                    return super.k(inputStream);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                    return super.l(byteBuffer, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                    return super.m(bArr, zVar);
                }
            }

            static /* synthetic */ int X(c cVar, int i) {
                int i2 = i | cVar.b;
                cVar.b = i2;
                return i2;
            }

            public static c Z() {
                return k;
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return p.g0;
            }

            public static b m0() {
                return k.toBuilder();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
            public c getDefaultInstanceForType() {
                return k;
            }

            public String b0() {
                Object obj = this.g;
                if (obj instanceof String) {
                    return (String) obj;
                }
                com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
                String strM = jVar.M();
                if (jVar.y()) {
                    this.g = strM;
                }
                return strM;
            }

            public int c0() {
                return this.i.size();
            }

            public d2 e0() {
                return this.i;
            }

            @Override // com.google.protobuf.a
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return super.equals(obj);
                }
                c cVar = (c) obj;
                if (!g0().equals(cVar.g0()) || !i0().equals(cVar.i0()) || k0() != cVar.k0()) {
                    return false;
                }
                if ((!k0() || b0().equals(cVar.b0())) && l0() == cVar.l0()) {
                    return (!l0() || j0().equals(cVar.j0())) && e0().equals(cVar.e0()) && getUnknownFields().equals(cVar.getUnknownFields());
                }
                return false;
            }

            public int f0() {
                return this.c.size();
            }

            public List<Integer> g0() {
                return this.c;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.k1
            public y1<c> getParserForType() {
                return l;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iY = 0;
                for (int i2 = 0; i2 < this.c.size(); i2++) {
                    iY += com.google.protobuf.m.y(this.c.getInt(i2));
                }
                int iY2 = !g0().isEmpty() ? iY + 1 + com.google.protobuf.m.y(iY) : iY;
                this.d = iY;
                int iY3 = 0;
                for (int i3 = 0; i3 < this.e.size(); i3++) {
                    iY3 += com.google.protobuf.m.y(this.e.getInt(i3));
                }
                int iL = iY2 + iY3;
                if (!i0().isEmpty()) {
                    iL = iL + 1 + com.google.protobuf.m.y(iY3);
                }
                this.f = iY3;
                if ((this.b & 1) != 0) {
                    iL += k0.l(3, this.g);
                }
                if ((this.b & 2) != 0) {
                    iL += k0.l(4, this.h);
                }
                int iM = 0;
                for (int i4 = 0; i4 < this.i.size(); i4++) {
                    iM += k0.m(this.i.getRaw(i4));
                }
                int size = iL + iM + e0().size() + getUnknownFields().getSerializedSize();
                this.memoizedSize = size;
                return size;
            }

            public int h0() {
                return this.e.size();
            }

            @Override // com.google.protobuf.a
            public int hashCode() {
                int i = this.memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (f0() > 0) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + g0().hashCode();
                }
                if (h0() > 0) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + i0().hashCode();
                }
                if (k0()) {
                    iHashCode = (((iHashCode * 37) + 3) * 53) + b0().hashCode();
                }
                if (l0()) {
                    iHashCode = (((iHashCode * 37) + 4) * 53) + j0().hashCode();
                }
                if (c0() > 0) {
                    iHashCode = (((iHashCode * 37) + 6) * 53) + e0().hashCode();
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            public List<Integer> i0() {
                return this.e;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
            public final boolean isInitialized() {
                byte b2 = this.j;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                this.j = (byte) 1;
                return true;
            }

            public String j0() {
                Object obj = this.h;
                if (obj instanceof String) {
                    return (String) obj;
                }
                com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
                String strM = jVar.M();
                if (jVar.y()) {
                    this.h = strM;
                }
                return strM;
            }

            public boolean k0() {
                return (this.b & 1) != 0;
            }

            public boolean l0() {
                return (this.b & 2) != 0;
            }

            @Override // com.google.protobuf.k1
            /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
            public b newBuilderForType() {
                return m0();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.k0
            /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
            public b y(k0.c cVar) {
                return new b(cVar);
            }

            @Override // com.google.protobuf.k1
            /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
            public b toBuilder() {
                return this == k ? new b() : new b().R(this);
            }

            @Override // com.google.protobuf.k0
            protected k0.g r() {
                return p.h0.d(c.class, b.class);
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                getSerializedSize();
                if (g0().size() > 0) {
                    mVar.a1(10);
                    mVar.a1(this.d);
                }
                for (int i = 0; i < this.c.size(); i++) {
                    mVar.G0(this.c.getInt(i));
                }
                if (i0().size() > 0) {
                    mVar.a1(18);
                    mVar.a1(this.f);
                }
                for (int i2 = 0; i2 < this.e.size(); i2++) {
                    mVar.G0(this.e.getInt(i2));
                }
                if ((this.b & 1) != 0) {
                    k0.J(mVar, 3, this.g);
                }
                if ((this.b & 2) != 0) {
                    k0.J(mVar, 4, this.h);
                }
                for (int i3 = 0; i3 < this.i.size(); i3++) {
                    k0.J(mVar, 6, this.i.getRaw(i3));
                }
                getUnknownFields().writeTo(mVar);
            }

            @Override // com.google.protobuf.k0
            protected Object z(k0.h hVar) {
                return new c();
            }

            public static final class b extends k0.b<b> implements n1 {
                private int a;
                private m0.g b;
                private m0.g c;
                private Object d;
                private Object e;
                private t0 f;

                private void G(c cVar) {
                    int i;
                    int i2 = this.a;
                    if ((i2 & 1) != 0) {
                        this.b.n();
                        cVar.c = this.b;
                    }
                    if ((i2 & 2) != 0) {
                        this.c.n();
                        cVar.e = this.c;
                    }
                    if ((i2 & 4) != 0) {
                        cVar.g = this.d;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if ((i2 & 8) != 0) {
                        cVar.h = this.e;
                        i |= 2;
                    }
                    if ((i2 & 16) != 0) {
                        this.f.n();
                        cVar.i = this.f;
                    }
                    c.X(cVar, i);
                }

                private void M() {
                    if (!this.f.isModifiable()) {
                        this.f = new t0(this.f);
                    }
                    this.a |= 16;
                }

                private void N() {
                    if (!this.b.isModifiable()) {
                        this.b = (m0.g) k0.w(this.b);
                    }
                    this.a |= 1;
                }

                private void O() {
                    if (!this.c.isModifiable()) {
                        this.c = (m0.g) k0.w(this.c);
                    }
                    this.a |= 2;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
                public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (b) super.addRepeatedField(gVar, obj);
                }

                @Override // com.google.protobuf.k1.a
                /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
                public c build() {
                    c cVarBuildPartial = buildPartial();
                    if (cVarBuildPartial.isInitialized()) {
                        return cVarBuildPartial;
                    }
                    throw com.google.protobuf.a.AbstractC0006a.k(cVarBuildPartial);
                }

                @Override // com.google.protobuf.k1.a
                /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
                public c buildPartial() {
                    c cVar = new c(this);
                    if (this.a != 0) {
                        G(cVar);
                    }
                    y();
                    return cVar;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
                public b mo352clear() {
                    super.mo352clear();
                    this.a = 0;
                    this.b = k0.emptyIntList();
                    this.c = k0.emptyIntList();
                    this.d = "";
                    this.e = "";
                    this.f = t0.g();
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
                public b clearField(com.google.protobuf.q.g gVar) {
                    return (b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
                public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                    return (b) super.mo353clearOneof(lVar);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
                /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
                public b mo348clone() {
                    return (b) super.mo348clone();
                }

                @Override // com.google.protobuf.l1
                /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
                public c getDefaultInstanceForType() {
                    return c.Z();
                }

                @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
                /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
                public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 8) {
                                        int iZ = kVar.z();
                                        N();
                                        this.b.addInt(iZ);
                                    } else if (iL == 10) {
                                        int iQ = kVar.q(kVar.D());
                                        N();
                                        while (kVar.e() > 0) {
                                            this.b.addInt(kVar.z());
                                        }
                                        kVar.p(iQ);
                                    } else if (iL == 16) {
                                        int iZ2 = kVar.z();
                                        O();
                                        this.c.addInt(iZ2);
                                    } else if (iL == 18) {
                                        int iQ2 = kVar.q(kVar.D());
                                        O();
                                        while (kVar.e() > 0) {
                                            this.c.addInt(kVar.z());
                                        }
                                        kVar.p(iQ2);
                                    } else if (iL == 26) {
                                        this.d = kVar.s();
                                        this.a |= 4;
                                    } else if (iL == 34) {
                                        this.e = kVar.s();
                                        this.a |= 8;
                                    } else if (iL == 50) {
                                        com.google.protobuf.j jVarS = kVar.s();
                                        M();
                                        this.f.w(jVarS);
                                    } else if (!super.A(kVar, zVar, iL)) {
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

                public b R(c cVar) {
                    if (cVar == c.Z()) {
                        return this;
                    }
                    if (!cVar.c.isEmpty()) {
                        if (this.b.isEmpty()) {
                            m0.g gVar = cVar.c;
                            this.b = gVar;
                            gVar.n();
                            this.a |= 1;
                        } else {
                            N();
                            this.b.addAll(cVar.c);
                        }
                        z();
                    }
                    if (!cVar.e.isEmpty()) {
                        if (this.c.isEmpty()) {
                            m0.g gVar2 = cVar.e;
                            this.c = gVar2;
                            gVar2.n();
                            this.a |= 2;
                        } else {
                            O();
                            this.c.addAll(cVar.e);
                        }
                        z();
                    }
                    if (cVar.k0()) {
                        this.d = cVar.g;
                        this.a |= 4;
                        z();
                    }
                    if (cVar.l0()) {
                        this.e = cVar.h;
                        this.a |= 8;
                        z();
                    }
                    if (!cVar.i.isEmpty()) {
                        if (this.f.isEmpty()) {
                            this.f = cVar.i;
                            this.a |= 16;
                        } else {
                            M();
                            this.f.addAll(cVar.i);
                        }
                        z();
                    }
                    mo354mergeUnknownFields(cVar.getUnknownFields());
                    z();
                    return this;
                }

                @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
                public b mergeFrom(h1 h1Var) {
                    if (h1Var instanceof c) {
                        return R((c) h1Var);
                    }
                    super.mergeFrom(h1Var);
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
                public final b mo354mergeUnknownFields(x2 x2Var) {
                    return (b) super.mo354mergeUnknownFields(x2Var);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
                public b setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (b) super.setField(gVar, obj);
                }

                @Override // com.google.protobuf.k0.b
                /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
                public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (b) super.setRepeatedField(gVar, i, obj);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
                public final b setUnknownFields(x2 x2Var) {
                    return (b) super.setUnknownFields(x2Var);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
                public com.google.protobuf.q.b getDescriptorForType() {
                    return p.g0;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
                public final boolean isInitialized() {
                    return true;
                }

                @Override // com.google.protobuf.k0.b
                protected k0.g r() {
                    return p.h0.d(c.class, b.class);
                }

                private b() {
                    this.b = k0.emptyIntList();
                    this.c = k0.emptyIntList();
                    this.d = "";
                    this.e = "";
                    this.f = t0.g();
                }

                private b(k0.c cVar) {
                    super(cVar);
                    this.b = k0.emptyIntList();
                    this.c = k0.emptyIntList();
                    this.d = "";
                    this.e = "";
                    this.f = t0.g();
                }
            }

            private c(k0.b<?> bVar) {
                super(bVar);
                this.c = k0.emptyIntList();
                this.d = -1;
                this.e = k0.emptyIntList();
                this.f = -1;
                this.g = "";
                this.h = "";
                this.i = t0.g();
                this.j = (byte) -1;
            }

            private c() {
                this.c = k0.emptyIntList();
                this.d = -1;
                this.e = k0.emptyIntList();
                this.f = -1;
                this.g = "";
                this.h = "";
                this.i = t0.g();
                this.j = (byte) -1;
                this.c = k0.emptyIntList();
                this.e = k0.emptyIntList();
                this.g = "";
                this.h = "";
                this.i = t0.g();
            }
        }

        public static u N() {
            return d;
        }

        public static b T() {
            return d.toBuilder();
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.e0;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public u getDefaultInstanceForType() {
            return d;
        }

        public int R() {
            return this.b.size();
        }

        public List<c> S() {
            return this.b;
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return T();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == d ? new b() : new b().R(this);
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof u)) {
                return super.equals(obj);
            }
            u uVar = (u) obj;
            return S().equals(uVar.S()) && getUnknownFields().equals(uVar.getUnknownFields());
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<u> getParserForType() {
            return e;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iG = 0;
            for (int i2 = 0; i2 < this.b.size(); i2++) {
                iG += com.google.protobuf.m.G(1, this.b.get(i2));
            }
            int serializedSize = iG + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (R() > 0) {
                iHashCode = (((iHashCode * 37) + 1) * 53) + S().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.c;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            this.c = (byte) 1;
            return true;
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.f0.d(u.class, b.class);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            for (int i = 0; i < this.b.size(); i++) {
                mVar.J0(1, this.b.get(i));
            }
            getUnknownFields().writeTo(mVar);
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new u();
        }

        public static final class b extends k0.b<b> implements n1 {
            private int a;
            private List<c> b;
            private g2<c, c.b, Object> c;

            private void G(u uVar) {
            }

            private void I(u uVar) {
                g2<c, c.b, Object> g2Var = this.c;
                if (g2Var != null) {
                    uVar.b = g2Var.g();
                    return;
                }
                if ((this.a & 1) != 0) {
                    this.b = Collections.unmodifiableList(this.b);
                    this.a &= -2;
                }
                uVar.b = this.b;
            }

            private void N() {
                if ((this.a & 1) == 0) {
                    this.b = new ArrayList(this.b);
                    this.a |= 1;
                }
            }

            private g2<c, c.b, Object> P() {
                if (this.c == null) {
                    this.c = new g2<>(this.b, (this.a & 1) != 0, p(), w());
                    this.b = null;
                }
                return this.c;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public u build() {
                u uVarBuildPartial = buildPartial();
                if (uVarBuildPartial.isInitialized()) {
                    return uVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(uVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
            public u buildPartial() {
                u uVar = new u(this);
                I(uVar);
                if (this.a != 0) {
                    G(uVar);
                }
                y();
                return uVar;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.a = 0;
                g2<c, c.b, Object> g2Var = this.c;
                if (g2Var == null) {
                    this.b = Collections.EMPTY_LIST;
                } else {
                    this.b = null;
                    g2Var.h();
                }
                this.a &= -2;
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
            public u getDefaultInstanceForType() {
                return u.N();
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 10) {
                                    c cVar = (c) kVar.B(c.l, zVar);
                                    g2<c, c.b, Object> g2Var = this.c;
                                    if (g2Var == null) {
                                        N();
                                        this.b.add(cVar);
                                    } else {
                                        g2Var.f(cVar);
                                    }
                                } else if (!super.A(kVar, zVar, iL)) {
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

            public b R(u uVar) {
                if (uVar == u.N()) {
                    return this;
                }
                if (this.c == null) {
                    if (!uVar.b.isEmpty()) {
                        if (this.b.isEmpty()) {
                            this.b = uVar.b;
                            this.a &= -2;
                        } else {
                            N();
                            this.b.addAll(uVar.b);
                        }
                        z();
                    }
                } else if (!uVar.b.isEmpty()) {
                    if (this.c.u()) {
                        this.c.i();
                        this.c = null;
                        this.b = uVar.b;
                        this.a &= -2;
                        this.c = k0.alwaysUseFieldBuilders ? P() : null;
                    } else {
                        this.c.b(uVar.b);
                    }
                }
                mo354mergeUnknownFields(uVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof u) {
                    return R((u) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            @Override // com.google.protobuf.k0.b
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.e0;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                return true;
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.f0.d(u.class, b.class);
            }

            private b() {
                this.b = Collections.EMPTY_LIST;
            }

            private b(k0.c cVar) {
                super(cVar);
                this.b = Collections.EMPTY_LIST;
            }
        }

        private u(k0.b<?> bVar) {
            super(bVar);
            this.c = (byte) -1;
        }

        private u() {
            this.c = (byte) -1;
            this.b = Collections.EMPTY_LIST;
        }
    }

    public static final class v extends k0 implements n1 {
        private static final v k = new v();

        @Deprecated
        public static final y1<v> l = new a();
        private static final long serialVersionUID = 0;
        private int b;
        private List<c> c;
        private volatile Object d;
        private long e;
        private long f;
        private double g;
        private com.google.protobuf.j h;
        private volatile Object i;
        private byte j;

        class a extends com.google.protobuf.c<v> {
            a() {
            }

            @Override // com.google.protobuf.y1
            /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
            public v j(com.google.protobuf.k kVar, z zVar) throws n0 {
                b bVarR0 = v.r0();
                try {
                    bVarR0.mergeFrom(kVar, zVar);
                    return bVarR0.buildPartial();
                } catch (n0 e) {
                    throw e.k(bVarR0.buildPartial());
                } catch (v2 e2) {
                    throw e2.a().k(bVarR0.buildPartial());
                } catch (IOException e3) {
                    throw new n0(e3).k(bVarR0.buildPartial());
                }
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                return super.a(bArr);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                return super.b(jVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                return super.c(jVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                return super.d(kVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                return super.e(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                return super.f(kVar, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                return super.g(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                return super.h(inputStream, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                return super.i(byteBuffer);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                return super.k(inputStream);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                return super.l(byteBuffer, zVar);
            }

            @Override // com.google.protobuf.c, com.google.protobuf.y1
            public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                return super.m(bArr, zVar);
            }
        }

        public static final class c extends k0 implements n1 {
            private static final c f = new c();

            @Deprecated
            public static final y1<c> g = new a();
            private static final long serialVersionUID = 0;
            private int b;
            private volatile Object c;
            private boolean d;
            private byte e;

            class a extends com.google.protobuf.c<c> {
                a() {
                }

                @Override // com.google.protobuf.y1
                /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
                public c j(com.google.protobuf.k kVar, z zVar) throws n0 {
                    b bVarX = c.X();
                    try {
                        bVarX.mergeFrom(kVar, zVar);
                        return bVarX.buildPartial();
                    } catch (n0 e) {
                        throw e.k(bVarX.buildPartial());
                    } catch (v2 e2) {
                        throw e2.a().k(bVarX.buildPartial());
                    } catch (IOException e3) {
                        throw new n0(e3).k(bVarX.buildPartial());
                    }
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object a(byte[] bArr) throws n0 {
                    return super.a(bArr);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object b(com.google.protobuf.j jVar, z zVar) throws n0 {
                    return super.b(jVar, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object c(com.google.protobuf.j jVar) throws n0 {
                    return super.c(jVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object d(com.google.protobuf.k kVar) throws n0 {
                    return super.d(kVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object e(InputStream inputStream, z zVar) throws n0 {
                    return super.e(inputStream, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object f(com.google.protobuf.k kVar, z zVar) throws n0 {
                    return super.f(kVar, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object g(InputStream inputStream) throws n0 {
                    return super.g(inputStream);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object h(InputStream inputStream, z zVar) throws n0 {
                    return super.h(inputStream, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object i(ByteBuffer byteBuffer) throws n0 {
                    return super.i(byteBuffer);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object k(InputStream inputStream) throws n0 {
                    return super.k(inputStream);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object l(ByteBuffer byteBuffer, z zVar) throws n0 {
                    return super.l(byteBuffer, zVar);
                }

                @Override // com.google.protobuf.c, com.google.protobuf.y1
                public /* bridge */ /* synthetic */ Object m(byte[] bArr, z zVar) throws n0 {
                    return super.m(bArr, zVar);
                }
            }

            static /* synthetic */ int O(c cVar, int i) {
                int i2 = i | cVar.b;
                cVar.b = i2;
                return i2;
            }

            public static c R() {
                return f;
            }

            public static b X() {
                return f.toBuilder();
            }

            public static final com.google.protobuf.q.b getDescriptor() {
                return p.W;
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
            public c getDefaultInstanceForType() {
                return f;
            }

            public boolean T() {
                return this.d;
            }

            public String U() {
                Object obj = this.c;
                if (obj instanceof String) {
                    return (String) obj;
                }
                com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
                String strM = jVar.M();
                if (jVar.y()) {
                    this.c = strM;
                }
                return strM;
            }

            public boolean V() {
                return (this.b & 2) != 0;
            }

            public boolean W() {
                return (this.b & 1) != 0;
            }

            @Override // com.google.protobuf.k1
            /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
            public b newBuilderForType() {
                return X();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.google.protobuf.k0
            /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
            public b y(k0.c cVar) {
                return new b(cVar);
            }

            @Override // com.google.protobuf.k1
            /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
            public b toBuilder() {
                return this == f ? new b() : new b().Q(this);
            }

            @Override // com.google.protobuf.a
            public boolean equals(Object obj) {
                if (obj == this) {
                    return true;
                }
                if (!(obj instanceof c)) {
                    return super.equals(obj);
                }
                c cVar = (c) obj;
                if (W() != cVar.W()) {
                    return false;
                }
                if ((!W() || U().equals(cVar.U())) && V() == cVar.V()) {
                    return (!V() || T() == cVar.T()) && getUnknownFields().equals(cVar.getUnknownFields());
                }
                return false;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.k1
            public y1<c> getParserForType() {
                return g;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
            public int getSerializedSize() {
                int i = this.memoizedSize;
                if (i != -1) {
                    return i;
                }
                int iL = (this.b & 1) != 0 ? k0.l(1, this.c) : 0;
                if ((this.b & 2) != 0) {
                    iL += com.google.protobuf.m.e(2, this.d);
                }
                int serializedSize = iL + getUnknownFields().getSerializedSize();
                this.memoizedSize = serializedSize;
                return serializedSize;
            }

            @Override // com.google.protobuf.a
            public int hashCode() {
                int i = this.memoizedHashCode;
                if (i != 0) {
                    return i;
                }
                int iHashCode = 779 + getDescriptor().hashCode();
                if (W()) {
                    iHashCode = (((iHashCode * 37) + 1) * 53) + U().hashCode();
                }
                if (V()) {
                    iHashCode = (((iHashCode * 37) + 2) * 53) + m0.c(T());
                }
                int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
                this.memoizedHashCode = iHashCode2;
                return iHashCode2;
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
            public final boolean isInitialized() {
                byte b2 = this.e;
                if (b2 == 1) {
                    return true;
                }
                if (b2 == 0) {
                    return false;
                }
                if (!W()) {
                    this.e = (byte) 0;
                    return false;
                }
                if (V()) {
                    this.e = (byte) 1;
                    return true;
                }
                this.e = (byte) 0;
                return false;
            }

            @Override // com.google.protobuf.k0
            protected k0.g r() {
                return p.X.d(c.class, b.class);
            }

            @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
            public void writeTo(com.google.protobuf.m mVar) throws IOException {
                if ((this.b & 1) != 0) {
                    k0.J(mVar, 1, this.c);
                }
                if ((this.b & 2) != 0) {
                    mVar.l0(2, this.d);
                }
                getUnknownFields().writeTo(mVar);
            }

            @Override // com.google.protobuf.k0
            protected Object z(k0.h hVar) {
                return new c();
            }

            public static final class b extends k0.b<b> implements n1 {
                private int a;
                private Object b;
                private boolean c;

                private void G(c cVar) {
                    int i;
                    int i2 = this.a;
                    if ((i2 & 1) != 0) {
                        cVar.c = this.b;
                        i = 1;
                    } else {
                        i = 0;
                    }
                    if ((i2 & 2) != 0) {
                        cVar.d = this.c;
                        i |= 2;
                    }
                    c.O(cVar, i);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
                public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                    return (b) super.addRepeatedField(gVar, obj);
                }

                @Override // com.google.protobuf.k1.a
                /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
                public c build() {
                    c cVarBuildPartial = buildPartial();
                    if (cVarBuildPartial.isInitialized()) {
                        return cVarBuildPartial;
                    }
                    throw com.google.protobuf.a.AbstractC0006a.k(cVarBuildPartial);
                }

                @Override // com.google.protobuf.k1.a
                /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
                public c buildPartial() {
                    c cVar = new c(this);
                    if (this.a != 0) {
                        G(cVar);
                    }
                    y();
                    return cVar;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
                public b mo352clear() {
                    super.mo352clear();
                    this.a = 0;
                    this.b = "";
                    this.c = false;
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
                public b clearField(com.google.protobuf.q.g gVar) {
                    return (b) super.clearField(gVar);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
                public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                    return (b) super.mo353clearOneof(lVar);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
                /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
                public b mo348clone() {
                    return (b) super.mo348clone();
                }

                @Override // com.google.protobuf.l1
                /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
                public c getDefaultInstanceForType() {
                    return c.R();
                }

                public boolean N() {
                    return (this.a & 2) != 0;
                }

                public boolean O() {
                    return (this.a & 1) != 0;
                }

                @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
                /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
                public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                    zVar.getClass();
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int iL = kVar.L();
                                if (iL != 0) {
                                    if (iL == 10) {
                                        this.b = kVar.s();
                                        this.a |= 1;
                                    } else if (iL == 16) {
                                        this.c = kVar.r();
                                        this.a |= 2;
                                    } else if (!super.A(kVar, zVar, iL)) {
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

                public b Q(c cVar) {
                    if (cVar == c.R()) {
                        return this;
                    }
                    if (cVar.W()) {
                        this.b = cVar.c;
                        this.a |= 1;
                        z();
                    }
                    if (cVar.V()) {
                        U(cVar.T());
                    }
                    mo354mergeUnknownFields(cVar.getUnknownFields());
                    z();
                    return this;
                }

                @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
                public b mergeFrom(h1 h1Var) {
                    if (h1Var instanceof c) {
                        return Q((c) h1Var);
                    }
                    super.mergeFrom(h1Var);
                    return this;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
                /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
                public final b mo354mergeUnknownFields(x2 x2Var) {
                    return (b) super.mo354mergeUnknownFields(x2Var);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
                public b setField(com.google.protobuf.q.g gVar, Object obj) {
                    return (b) super.setField(gVar, obj);
                }

                public b U(boolean z) {
                    this.c = z;
                    this.a |= 2;
                    z();
                    return this;
                }

                @Override // com.google.protobuf.k0.b
                /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
                public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                    return (b) super.setRepeatedField(gVar, i, obj);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
                /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
                public final b setUnknownFields(x2 x2Var) {
                    return (b) super.setUnknownFields(x2Var);
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
                public com.google.protobuf.q.b getDescriptorForType() {
                    return p.W;
                }

                @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
                public final boolean isInitialized() {
                    return O() && N();
                }

                @Override // com.google.protobuf.k0.b
                protected k0.g r() {
                    return p.X.d(c.class, b.class);
                }

                private b() {
                    this.b = "";
                }

                private b(k0.c cVar) {
                    super(cVar);
                    this.b = "";
                }
            }

            private c(k0.b<?> bVar) {
                super(bVar);
                this.c = "";
                this.d = false;
                this.e = (byte) -1;
            }

            private c() {
                this.c = "";
                this.d = false;
                this.e = (byte) -1;
                this.c = "";
            }
        }

        static /* synthetic */ int X(v vVar, int i) {
            int i2 = i | vVar.b;
            vVar.b = i2;
            return i2;
        }

        public static v a0() {
            return k;
        }

        public static final com.google.protobuf.q.b getDescriptor() {
            return p.U;
        }

        public static b r0() {
            return k.toBuilder();
        }

        public String Z() {
            Object obj = this.i;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.i = strM;
            }
            return strM;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public v getDefaultInstanceForType() {
            return k;
        }

        public double c0() {
            return this.g;
        }

        public String e0() {
            Object obj = this.d;
            if (obj instanceof String) {
                return (String) obj;
            }
            com.google.protobuf.j jVar = (com.google.protobuf.j) obj;
            String strM = jVar.M();
            if (jVar.y()) {
                this.d = strM;
            }
            return strM;
        }

        @Override // com.google.protobuf.a
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof v)) {
                return super.equals(obj);
            }
            v vVar = (v) obj;
            if (!h0().equals(vVar.h0()) || n0() != vVar.n0()) {
                return false;
            }
            if ((n0() && !e0().equals(vVar.e0())) || p0() != vVar.p0()) {
                return false;
            }
            if ((p0() && j0() != vVar.j0()) || o0() != vVar.o0()) {
                return false;
            }
            if ((o0() && i0() != vVar.i0()) || m0() != vVar.m0()) {
                return false;
            }
            if ((m0() && Double.doubleToLongBits(c0()) != Double.doubleToLongBits(vVar.c0())) || q0() != vVar.q0()) {
                return false;
            }
            if ((!q0() || k0().equals(vVar.k0())) && l0() == vVar.l0()) {
                return (!l0() || Z().equals(vVar.Z())) && getUnknownFields().equals(vVar.getUnknownFields());
            }
            return false;
        }

        public c f0(int i) {
            return this.c.get(i);
        }

        public int g0() {
            return this.c.size();
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.k1
        public y1<v> getParserForType() {
            return l;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public int getSerializedSize() {
            int i = this.memoizedSize;
            if (i != -1) {
                return i;
            }
            int iL = 0;
            for (int i2 = 0; i2 < this.c.size(); i2++) {
                iL += com.google.protobuf.m.G(2, this.c.get(i2));
            }
            if ((this.b & 1) != 0) {
                iL += k0.l(3, this.d);
            }
            if ((this.b & 2) != 0) {
                iL += com.google.protobuf.m.Z(4, this.e);
            }
            if ((this.b & 4) != 0) {
                iL += com.google.protobuf.m.z(5, this.f);
            }
            if ((this.b & 8) != 0) {
                iL += com.google.protobuf.m.j(6, this.g);
            }
            if ((this.b & 16) != 0) {
                iL += com.google.protobuf.m.h(7, this.h);
            }
            if ((this.b & 32) != 0) {
                iL += k0.l(8, this.i);
            }
            int serializedSize = iL + getUnknownFields().getSerializedSize();
            this.memoizedSize = serializedSize;
            return serializedSize;
        }

        public List<c> h0() {
            return this.c;
        }

        @Override // com.google.protobuf.a
        public int hashCode() {
            int i = this.memoizedHashCode;
            if (i != 0) {
                return i;
            }
            int iHashCode = 779 + getDescriptor().hashCode();
            if (g0() > 0) {
                iHashCode = (((iHashCode * 37) + 2) * 53) + h0().hashCode();
            }
            if (n0()) {
                iHashCode = (((iHashCode * 37) + 3) * 53) + e0().hashCode();
            }
            if (p0()) {
                iHashCode = (((iHashCode * 37) + 4) * 53) + m0.h(j0());
            }
            if (o0()) {
                iHashCode = (((iHashCode * 37) + 5) * 53) + m0.h(i0());
            }
            if (m0()) {
                iHashCode = (((iHashCode * 37) + 6) * 53) + m0.h(Double.doubleToLongBits(c0()));
            }
            if (q0()) {
                iHashCode = (((iHashCode * 37) + 7) * 53) + k0().hashCode();
            }
            if (l0()) {
                iHashCode = (((iHashCode * 37) + 8) * 53) + Z().hashCode();
            }
            int iHashCode2 = (iHashCode * 29) + getUnknownFields().hashCode();
            this.memoizedHashCode = iHashCode2;
            return iHashCode2;
        }

        public long i0() {
            return this.f;
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.l1
        public final boolean isInitialized() {
            byte b2 = this.j;
            if (b2 == 1) {
                return true;
            }
            if (b2 == 0) {
                return false;
            }
            for (int i = 0; i < g0(); i++) {
                if (!f0(i).isInitialized()) {
                    this.j = (byte) 0;
                    return false;
                }
            }
            this.j = (byte) 1;
            return true;
        }

        public long j0() {
            return this.e;
        }

        public com.google.protobuf.j k0() {
            return this.h;
        }

        public boolean l0() {
            return (this.b & 32) != 0;
        }

        public boolean m0() {
            return (this.b & 8) != 0;
        }

        public boolean n0() {
            return (this.b & 1) != 0;
        }

        public boolean o0() {
            return (this.b & 4) != 0;
        }

        public boolean p0() {
            return (this.b & 2) != 0;
        }

        public boolean q0() {
            return (this.b & 16) != 0;
        }

        @Override // com.google.protobuf.k0
        protected k0.g r() {
            return p.V.d(v.class, b.class);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
        public b newBuilderForType() {
            return r0();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.k0
        /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
        public b y(k0.c cVar) {
            return new b(cVar);
        }

        @Override // com.google.protobuf.k1
        /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
        public b toBuilder() {
            return this == k ? new b() : new b().T(this);
        }

        @Override // com.google.protobuf.k0, com.google.protobuf.a, com.google.protobuf.k1
        public void writeTo(com.google.protobuf.m mVar) throws IOException {
            for (int i = 0; i < this.c.size(); i++) {
                mVar.J0(2, this.c.get(i));
            }
            if ((this.b & 1) != 0) {
                k0.J(mVar, 3, this.d);
            }
            if ((this.b & 2) != 0) {
                mVar.b1(4, this.e);
            }
            if ((this.b & 4) != 0) {
                mVar.H0(5, this.f);
            }
            if ((this.b & 8) != 0) {
                mVar.r0(6, this.g);
            }
            if ((this.b & 16) != 0) {
                mVar.p0(7, this.h);
            }
            if ((this.b & 32) != 0) {
                k0.J(mVar, 8, this.i);
            }
            getUnknownFields().writeTo(mVar);
        }

        @Override // com.google.protobuf.k0
        protected Object z(k0.h hVar) {
            return new v();
        }

        public static final class b extends k0.b<b> implements n1 {
            private int a;
            private List<c> b;
            private g2<c, c.b, Object> c;
            private Object d;
            private long e;
            private long f;
            private double g;
            private com.google.protobuf.j h;
            private Object i;

            private void G(v vVar) {
                int i;
                int i2 = this.a;
                if ((i2 & 2) != 0) {
                    vVar.d = this.d;
                    i = 1;
                } else {
                    i = 0;
                }
                if ((i2 & 4) != 0) {
                    vVar.e = this.e;
                    i |= 2;
                }
                if ((i2 & 8) != 0) {
                    vVar.f = this.f;
                    i |= 4;
                }
                if ((i2 & 16) != 0) {
                    vVar.g = this.g;
                    i |= 8;
                }
                if ((i2 & 32) != 0) {
                    vVar.h = this.h;
                    i |= 16;
                }
                if ((i2 & 64) != 0) {
                    vVar.i = this.i;
                    i |= 32;
                }
                v.X(vVar, i);
            }

            private void I(v vVar) {
                g2<c, c.b, Object> g2Var = this.c;
                if (g2Var != null) {
                    vVar.c = g2Var.g();
                    return;
                }
                if ((this.a & 1) != 0) {
                    this.b = Collections.unmodifiableList(this.b);
                    this.a &= -2;
                }
                vVar.c = this.b;
            }

            private void N() {
                if ((this.a & 1) == 0) {
                    this.b = new ArrayList(this.b);
                    this.a |= 1;
                }
            }

            private g2<c, c.b, Object> R() {
                if (this.c == null) {
                    this.c = new g2<>(this.b, (this.a & 1) != 0, p(), w());
                    this.b = null;
                }
                return this.c;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public b addRepeatedField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.addRepeatedField(gVar, obj);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
            public v build() {
                v vVarBuildPartial = buildPartial();
                if (vVarBuildPartial.isInitialized()) {
                    return vVarBuildPartial;
                }
                throw com.google.protobuf.a.AbstractC0006a.k(vVarBuildPartial);
            }

            @Override // com.google.protobuf.k1.a
            /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
            public v buildPartial() {
                v vVar = new v(this);
                I(vVar);
                if (this.a != 0) {
                    G(vVar);
                }
                y();
                return vVar;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
            public b mo352clear() {
                super.mo352clear();
                this.a = 0;
                g2<c, c.b, Object> g2Var = this.c;
                if (g2Var == null) {
                    this.b = Collections.EMPTY_LIST;
                } else {
                    this.b = null;
                    g2Var.h();
                }
                this.a &= -2;
                this.d = "";
                this.e = 0L;
                this.f = 0L;
                this.g = 0.0d;
                this.h = com.google.protobuf.j.b;
                this.i = "";
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
            public b clearField(com.google.protobuf.q.g gVar) {
                return (b) super.clearField(gVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
            public b mo353clearOneof(com.google.protobuf.q.l lVar) {
                return (b) super.mo353clearOneof(lVar);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public b mo348clone() {
                return (b) super.mo348clone();
            }

            @Override // com.google.protobuf.l1
            /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
            public v getDefaultInstanceForType() {
                return v.a0();
            }

            public c P(int i) {
                g2<c, c.b, Object> g2Var = this.c;
                return g2Var == null ? this.b.get(i) : (c) g2Var.o(i);
            }

            public int Q() {
                g2<c, c.b, Object> g2Var = this.c;
                return g2Var == null ? this.b.size() : g2Var.n();
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.b.a, com.google.protobuf.k1.a
            /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(com.google.protobuf.k kVar, z zVar) throws IOException {
                zVar.getClass();
                boolean z = false;
                while (!z) {
                    try {
                        try {
                            int iL = kVar.L();
                            if (iL != 0) {
                                if (iL == 18) {
                                    c cVar = (c) kVar.B(c.g, zVar);
                                    g2<c, c.b, Object> g2Var = this.c;
                                    if (g2Var == null) {
                                        N();
                                        this.b.add(cVar);
                                    } else {
                                        g2Var.f(cVar);
                                    }
                                } else if (iL == 26) {
                                    this.d = kVar.s();
                                    this.a |= 2;
                                } else if (iL == 32) {
                                    this.e = kVar.N();
                                    this.a |= 4;
                                } else if (iL == 40) {
                                    this.f = kVar.A();
                                    this.a |= 8;
                                } else if (iL == 49) {
                                    this.g = kVar.t();
                                    this.a |= 16;
                                } else if (iL == 58) {
                                    this.h = kVar.s();
                                    this.a |= 32;
                                } else if (iL == 66) {
                                    this.i = kVar.s();
                                    this.a |= 64;
                                } else if (!super.A(kVar, zVar, iL)) {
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

            public b T(v vVar) {
                if (vVar == v.a0()) {
                    return this;
                }
                if (this.c == null) {
                    if (!vVar.c.isEmpty()) {
                        if (this.b.isEmpty()) {
                            this.b = vVar.c;
                            this.a &= -2;
                        } else {
                            N();
                            this.b.addAll(vVar.c);
                        }
                        z();
                    }
                } else if (!vVar.c.isEmpty()) {
                    if (this.c.u()) {
                        this.c.i();
                        this.c = null;
                        this.b = vVar.c;
                        this.a &= -2;
                        this.c = k0.alwaysUseFieldBuilders ? R() : null;
                    } else {
                        this.c.b(vVar.c);
                    }
                }
                if (vVar.n0()) {
                    this.d = vVar.d;
                    this.a |= 2;
                    z();
                }
                if (vVar.p0()) {
                    Z(vVar.j0());
                }
                if (vVar.o0()) {
                    Y(vVar.i0());
                }
                if (vVar.m0()) {
                    W(vVar.c0());
                }
                if (vVar.q0()) {
                    b0(vVar.k0());
                }
                if (vVar.l0()) {
                    this.i = vVar.i;
                    this.a |= 64;
                    z();
                }
                mo354mergeUnknownFields(vVar.getUnknownFields());
                z();
                return this;
            }

            @Override // com.google.protobuf.a.AbstractC0006a, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b mergeFrom(h1 h1Var) {
                if (h1Var instanceof v) {
                    return T((v) h1Var);
                }
                super.mergeFrom(h1Var);
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.a.AbstractC0006a
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public final b mo354mergeUnknownFields(x2 x2Var) {
                return (b) super.mo354mergeUnknownFields(x2Var);
            }

            public b W(double d) {
                this.g = d;
                this.a |= 16;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
            public b setField(com.google.protobuf.q.g gVar, Object obj) {
                return (b) super.setField(gVar, obj);
            }

            public b Y(long j) {
                this.f = j;
                this.a |= 8;
                z();
                return this;
            }

            public b Z(long j) {
                this.e = j;
                this.a |= 4;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.b
            /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
            public b setRepeatedField(com.google.protobuf.q.g gVar, int i, Object obj) {
                return (b) super.setRepeatedField(gVar, i, obj);
            }

            public b b0(com.google.protobuf.j jVar) {
                jVar.getClass();
                this.h = jVar;
                this.a |= 32;
                z();
                return this;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a
            /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
            public final b setUnknownFields(x2 x2Var) {
                return (b) super.setUnknownFields(x2Var);
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.h1.a, com.google.protobuf.n1
            public com.google.protobuf.q.b getDescriptorForType() {
                return p.U;
            }

            @Override // com.google.protobuf.k0.b, com.google.protobuf.l1
            public final boolean isInitialized() {
                for (int i = 0; i < Q(); i++) {
                    if (!P(i).isInitialized()) {
                        return false;
                    }
                }
                return true;
            }

            @Override // com.google.protobuf.k0.b
            protected k0.g r() {
                return p.V.d(v.class, b.class);
            }

            private b() {
                this.b = Collections.EMPTY_LIST;
                this.d = "";
                this.h = com.google.protobuf.j.b;
                this.i = "";
            }

            private b(k0.c cVar) {
                super(cVar);
                this.b = Collections.EMPTY_LIST;
                this.d = "";
                this.h = com.google.protobuf.j.b;
                this.i = "";
            }
        }

        private v(k0.b<?> bVar) {
            super(bVar);
            this.d = "";
            this.e = 0L;
            this.f = 0L;
            this.g = 0.0d;
            this.h = com.google.protobuf.j.b;
            this.i = "";
            this.j = (byte) -1;
        }

        private v() {
            this.d = "";
            this.e = 0L;
            this.f = 0L;
            this.g = 0.0d;
            com.google.protobuf.j jVar = com.google.protobuf.j.b;
            this.h = jVar;
            this.i = "";
            this.j = (byte) -1;
            this.c = Collections.EMPTY_LIST;
            this.d = "";
            this.h = jVar;
            this.i = "";
        }
    }

    static {
        com.google.protobuf.q.b bVar = c0().j().get(0);
        a = bVar;
        b = new k0.g(bVar, new String[]{"File"});
        com.google.protobuf.q.b bVar2 = c0().j().get(1);
        c = bVar2;
        d = new k0.g(bVar2, new String[]{"Name", "Package", "Dependency", "PublicDependency", "WeakDependency", "MessageType", "EnumType", "Service", "Extension", "Options", "SourceCodeInfo", "Syntax", "Edition"});
        com.google.protobuf.q.b bVar3 = c0().j().get(2);
        e = bVar3;
        f = new k0.g(bVar3, new String[]{"Name", "Field", "Extension", "NestedType", "EnumType", "ExtensionRange", "OneofDecl", "Options", "ReservedRange", "ReservedName"});
        com.google.protobuf.q.b bVar4 = bVar3.l().get(0);
        g = bVar4;
        h = new k0.g(bVar4, new String[]{"Start", "End", "Options"});
        com.google.protobuf.q.b bVar5 = bVar3.l().get(1);
        i = bVar5;
        j = new k0.g(bVar5, new String[]{"Start", "End"});
        com.google.protobuf.q.b bVar6 = c0().j().get(3);
        k = bVar6;
        l = new k0.g(bVar6, new String[]{"UninterpretedOption", "Declaration", "Features", "Verification"});
        com.google.protobuf.q.b bVar7 = bVar6.l().get(0);
        m = bVar7;
        n = new k0.g(bVar7, new String[]{LensTextInputConstants.KEYBOARD_TYPE_NUMBER, "FullName", "Type", "Reserved", "Repeated"});
        com.google.protobuf.q.b bVar8 = c0().j().get(4);
        o = bVar8;
        p = new k0.g(bVar8, new String[]{"Name", LensTextInputConstants.KEYBOARD_TYPE_NUMBER, "Label", "Type", "TypeName", "Extendee", "DefaultValue", "OneofIndex", "JsonName", "Options", "Proto3Optional"});
        com.google.protobuf.q.b bVar9 = c0().j().get(5);
        q = bVar9;
        r = new k0.g(bVar9, new String[]{"Name", "Options"});
        com.google.protobuf.q.b bVar10 = c0().j().get(6);
        s = bVar10;
        t = new k0.g(bVar10, new String[]{"Name", "Value", "Options", "ReservedRange", "ReservedName"});
        com.google.protobuf.q.b bVar11 = bVar10.l().get(0);
        u = bVar11;
        v = new k0.g(bVar11, new String[]{"Start", "End"});
        com.google.protobuf.q.b bVar12 = c0().j().get(7);
        w = bVar12;
        x = new k0.g(bVar12, new String[]{"Name", LensTextInputConstants.KEYBOARD_TYPE_NUMBER, "Options"});
        com.google.protobuf.q.b bVar13 = c0().j().get(8);
        y = bVar13;
        z = new k0.g(bVar13, new String[]{"Name", "Method", "Options"});
        com.google.protobuf.q.b bVar14 = c0().j().get(9);
        A = bVar14;
        B = new k0.g(bVar14, new String[]{"Name", "InputType", "OutputType", "Options", "ClientStreaming", "ServerStreaming"});
        com.google.protobuf.q.b bVar15 = c0().j().get(10);
        C = bVar15;
        D = new k0.g(bVar15, new String[]{"JavaPackage", "JavaOuterClassname", "JavaMultipleFiles", "JavaGenerateEqualsAndHash", "JavaStringCheckUtf8", "OptimizeFor", "GoPackage", "CcGenericServices", "JavaGenericServices", "PyGenericServices", "PhpGenericServices", "Deprecated", "CcEnableArenas", "ObjcClassPrefix", "CsharpNamespace", "SwiftPrefix", "PhpClassPrefix", "PhpNamespace", "PhpMetadataNamespace", "RubyPackage", "Features", "UninterpretedOption"});
        com.google.protobuf.q.b bVar16 = c0().j().get(11);
        E = bVar16;
        F = new k0.g(bVar16, new String[]{"MessageSetWireFormat", "NoStandardDescriptorAccessor", "Deprecated", "MapEntry", "DeprecatedLegacyJsonFieldConflicts", "Features", "UninterpretedOption"});
        com.google.protobuf.q.b bVar17 = c0().j().get(12);
        G = bVar17;
        H = new k0.g(bVar17, new String[]{"Ctype", "Packed", "Jstype", "Lazy", "UnverifiedLazy", "Deprecated", "Weak", "DebugRedact", "Retention", "Targets", "EditionDefaults", "Features", "UninterpretedOption"});
        com.google.protobuf.q.b bVar18 = bVar17.l().get(0);
        I = bVar18;
        J = new k0.g(bVar18, new String[]{"Edition", "Value"});
        com.google.protobuf.q.b bVar19 = c0().j().get(13);
        K = bVar19;
        L = new k0.g(bVar19, new String[]{"Features", "UninterpretedOption"});
        com.google.protobuf.q.b bVar20 = c0().j().get(14);
        M = bVar20;
        N = new k0.g(bVar20, new String[]{"AllowAlias", "Deprecated", "DeprecatedLegacyJsonFieldConflicts", "Features", "UninterpretedOption"});
        com.google.protobuf.q.b bVar21 = c0().j().get(15);
        O = bVar21;
        P = new k0.g(bVar21, new String[]{"Deprecated", "Features", "DebugRedact", "UninterpretedOption"});
        com.google.protobuf.q.b bVar22 = c0().j().get(16);
        Q = bVar22;
        R = new k0.g(bVar22, new String[]{"Features", "Deprecated", "UninterpretedOption"});
        com.google.protobuf.q.b bVar23 = c0().j().get(17);
        S = bVar23;
        T = new k0.g(bVar23, new String[]{"Deprecated", "IdempotencyLevel", "Features", "UninterpretedOption"});
        com.google.protobuf.q.b bVar24 = c0().j().get(18);
        U = bVar24;
        V = new k0.g(bVar24, new String[]{"Name", "IdentifierValue", "PositiveIntValue", "NegativeIntValue", "DoubleValue", "StringValue", "AggregateValue"});
        com.google.protobuf.q.b bVar25 = bVar24.l().get(0);
        W = bVar25;
        X = new k0.g(bVar25, new String[]{"NamePart", "IsExtension"});
        com.google.protobuf.q.b bVar26 = c0().j().get(19);
        Y = bVar26;
        Z = new k0.g(bVar26, new String[]{"FieldPresence", "EnumType", "RepeatedFieldEncoding", "Utf8Validation", "MessageEncoding", "JsonFormat"});
        com.google.protobuf.q.b bVar27 = c0().j().get(20);
        a0 = bVar27;
        b0 = new k0.g(bVar27, new String[]{"Defaults", "MinimumEdition", "MaximumEdition"});
        com.google.protobuf.q.b bVar28 = bVar27.l().get(0);
        c0 = bVar28;
        d0 = new k0.g(bVar28, new String[]{"Edition", "Features"});
        com.google.protobuf.q.b bVar29 = c0().j().get(21);
        e0 = bVar29;
        f0 = new k0.g(bVar29, new String[]{"Location"});
        com.google.protobuf.q.b bVar30 = bVar29.l().get(0);
        g0 = bVar30;
        h0 = new k0.g(bVar30, new String[]{"Path", "Span", "LeadingComments", "TrailingComments", "LeadingDetachedComments"});
        com.google.protobuf.q.b bVar31 = c0().j().get(22);
        i0 = bVar31;
        j0 = new k0.g(bVar31, new String[]{"Annotation"});
        com.google.protobuf.q.b bVar32 = bVar31.l().get(0);
        k0 = bVar32;
        l0 = new k0.g(bVar32, new String[]{"Path", "SourceFile", "Begin", "End", "Semantic"});
    }

    public static com.google.protobuf.q.h c0() {
        return m0;
    }
}
